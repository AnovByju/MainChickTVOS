import struct

def extend_dream(data):
    U=0xffffffff
    get=lambda fmt,b,o:struct.unpack_from(fmt,b,o)
    pack=struct.pack
    typ,head,sz=get('<HHI',data,8)
    count,styles,flags,strings,styleoff=get('<IIIII',data,16)
    assert typ==1 and head==28 and not styles and not flags and not styleoff
    oldpool=data[8:8+sz]; offsets=list(get('<'+'I'*count,oldpool,head)); words=[]
    for pos in offsets:
        n=get('<H',oldpool,strings+pos)[0];assert n<0x8000
        words.append(oldpool[strings+pos+2:strings+pos+2+n*2].decode('utf-16-le'))
    blob=bytearray(oldpool[strings:])
    if 'Home' in words:
        n=words.index('Home'); value='MainChickTVOS'; enc=value.encode('utf-16-le');offsets[n]=len(blob);blob.extend(pack('<H',len(enc)//2)+enc+b'\0\0');words[n]=value
    def ix(value):
        if value in words:return words.index(value)
        words.append(value);offsets.append(len(blob));enc=value.encode('utf-16-le');blob.extend(pack('<H',len(enc)//2)+enc+b'\0\0');return len(words)-1
    ns=ix('http://schemas.android.com/apk/res/android');service=ix('service');application=ix('application');label=ix('label');name=ix('name');perm=ix('permission');exported=ix('exported');intent=ix('intent-filter');action=ix('action');category=ix('category')
    def string_attr(k,v):
        i=ix(v);return pack('<IIIHBBI',ns,k,i,8,0,3,i)
    def bool_attr(k,v):return pack('<IIIHBBI',ns,k,U,8,0,0x12,U if v else 0)
    def start(k,attrs=()):
        size=36+20*len(attrs);return pack('<HHIII',0x0102,16,size,99,U)+pack('<IIHHHHHH',U,k,20,20,len(attrs),0,0,0)+b''.join(attrs)
    def end(k):return pack('<HHIIIII',0x0103,16,24,99,U,U,k)
    addition=(start(service,[string_attr(label,'MainChickTVOS Ambient Clock'),string_attr(name,'.StandbyDream'),string_attr(perm,'android.permission.BIND_DREAM_SERVICE'),bool_attr(exported,True)])+start(intent)+start(action,[string_attr(name,'android.service.dreams.DreamService')])+end(action)+start(category,[string_attr(name,'android.intent.category.DEFAULT')])+end(category)+end(intent)+end(service))
    addition+=(start(service,[string_attr(label,'MainChickTVOS Now Playing'),string_attr(name,'.MediaAccessService'),string_attr(perm,'android.permission.BIND_NOTIFICATION_LISTENER_SERVICE'),bool_attr(exported,True)])+start(intent)+start(action,[string_attr(name,'android.service.notification.NotificationListenerService')])+end(action)+end(intent)+end(service))
    # Narrow route for this TV's missing native AirPlay passthrough handler.
    activity=ix('activity');data_tag=ix('data');scheme=ix('scheme');host=ix('host');path=ix('path');mime=ix('mimeType')
    addition+=(start(activity,[string_attr(label,'AirPlay input bridge'),string_attr(name,'.AirPlayShortcut'),bool_attr(exported,True)])+start(intent)+start(action,[string_attr(name,'android.intent.action.VIEW')])+end(action)+start(category,[string_attr(name,'android.intent.category.DEFAULT')])+end(category)+start(data_tag,[string_attr(scheme,'content'),string_attr(host,'android.media.tv'),string_attr(path,'/passthrough/com.mediatek.AirplayAPK/.AirPlayTvInputService')])+end(data_tag)+end(intent)+start(intent)+start(action,[string_attr(name,'android.intent.action.VIEW')])+end(action)+start(category,[string_attr(name,'android.intent.category.DEFAULT')])+end(category)+start(data_tag,[string_attr(mime,'vnd.android.cursor.item/channel'),string_attr(scheme,'content'),string_attr(host,'android.media.tv'),string_attr(path,'/passthrough/com.mediatek.AirplayAPK/.AirPlayTvInputService')])+end(data_tag)+end(intent)+end(activity))
    addition+=start(activity,[string_attr(label,'Favorite Videos'),string_attr(name,'.FavoritesActivity'),bool_attr(exported,False)])+end(activity)
    uses=ix('uses-permission')
    normal_permissions=b''.join(start(uses,[string_attr(name,p)])+end(uses) for p in ('android.permission.INTERNET','android.permission.WRITE_SETTINGS'))
    # network_selection_permissions: read-only network lists; dangerous permissions are requested by explicit UI action.
    max_sdk=ix('maxSdkVersion')
    network_selection_permissions=('android.permission.ACCESS_COARSE_LOCATION','android.permission.ACCESS_FINE_LOCATION','android.permission.BLUETOOTH_CONNECT')
    normal_permissions+=b''.join(start(uses,[string_attr(name,p)])+end(uses) for p in network_selection_permissions)
    normal_permissions+=start(uses,[string_attr(name,'android.permission.BLUETOOTH'),pack('<IIIHBBI',ns,max_sdk,U,8,0,0x10,30)])+end(uses)
    while len(blob)%4:blob.append(0)
    startoff=28+4*len(offsets);newpool=pack('<HHIIIIII',1,28,startoff+len(blob),len(offsets),0,0,startoff,0)+pack('<'+'I'*len(offsets),*offsets)+blob
    tail=data[8+sz:];pos=0;insert=None;app_start=None
    while pos<len(tail):
        t,h,s=get('<HHI',tail,pos);assert s>=8
        if t==0x0102 and get('<I',tail,pos+20)[0]==application:app_start=pos
        if t==0x0103 and get('<I',tail,pos+20)[0]==application:insert=pos;break
        pos+=s
    assert insert is not None and app_start is not None
    # Expand the resource map for newly introduced Android attribute names.
    t,h,mapsz=get('<HHI',tail,0);assert t==0x0180 and h==8
    ids=list(get('<'+'I'*((mapsz-8)//4),tail,8))
    for idx,resid in ((scheme,0x01010027),(host,0x01010028),(path,0x0101002a),(mime,0x01010026),(max_sdk,0x01010271)):
        if idx>=len(ids):ids.extend([0]*(idx+1-len(ids)))
        assert ids[idx] in (0,resid),(idx,ids[idx],resid)
        ids[idx]=resid
    newmap=pack('<HHI',0x0180,8,8+4*len(ids))+pack('<'+'I'*len(ids),*ids)
    body=newpool+newmap+tail[mapsz:app_start]+normal_permissions+tail[app_start:insert]+addition+tail[insert:];return pack('<HHI',3,8,len(body)+8)+body
