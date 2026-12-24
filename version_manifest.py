"""Update equal-length versionName and integer versionCode in compiled Android XML."""
import struct
def set_version(data,code=23,name="4.2.3"):
    buf=bytearray(data)
    typ,hdr,total=struct.unpack_from("<HHI",buf)
    assert typ==3 and total==len(buf)
    off=hdr
    st,header,size=struct.unpack_from("<HHI",buf,off)
    assert st==1
    count,styles,flags,strings,styleoff=struct.unpack_from("<IIIII",buf,off+8)
    utf8=bool(flags&0x100)
    def len8(p):
        n=buf[p];p+=1
        if n&0x80:n=((n&0x7f)<<8)|buf[p];p+=1
        return n,p
    def len16(p):
        n=struct.unpack_from("<H",buf,p)[0];p+=2
        if n&0x8000:n=((n&0x7fff)<<16)|struct.unpack_from("<H",buf,p)[0];p+=2
        return n,p
    def string(i):
        p=off+strings+struct.unpack_from("<I",buf,off+header+4*i)[0]
        if utf8:
            _,p=len8(p);n,p=len8(p);enc="utf-8"
        else:n,p=len16(p);n*=2;enc="utf-16le"
        return buf[p:p+n].decode(enc),p,n,enc
    cursor=off+size;found=set()
    while cursor<len(buf):
        t,h,z=struct.unpack_from("<HHI",buf,cursor)
        assert z>=h>0
        if t==0x102:
            ext=cursor+h
            ns,tag,astart,asz,anum=struct.unpack_from("<IIHHH",buf,ext)
            if string(tag)[0]=="manifest":
                for j in range(anum):
                    ar=ext+astart+j*asz
                    ns,nm,raw,vs,res0,dt,value=struct.unpack_from("<IIIHBBI",buf,ar)
                    key=string(nm)[0]
                    if key=="versionCode":
                        assert dt in (0x10,0x11)
                        struct.pack_into("<I",buf,ar+16,code);found.add(key)
                    elif key=="versionName":
                        assert dt==3
                        old,p,n,enc=string(value)
                        new=name.encode(enc);assert len(new)==n,(old,name)
                        buf[p:p+n]=new;found.add(key)
                break
        cursor+=z
    assert found=={"versionCode","versionName"},found
    return bytes(buf)
