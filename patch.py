from pathlib import Path
import struct,zipfile,re,shutil,os
package_name=os.environ.get('MAINCHICKTVOS_PACKAGE_NAME','com.ansub.tvnext')
assert package_name in ('com.ansub.tvtest','com.ansub.tvnext'), 'Unsupported package name'
package_path=package_name.replace('.','/')
root=Path(__file__).resolve().parent
base=root/'MainChickTVOS-base-1.5.7.apk'
original=root/'smali-original'
patched=root/'smali-v4'
shutil.copytree(original,patched,dirs_exist_ok=True)
main=patched/'com/ansub/tvhome/MainActivity.smali'
smali=main.read_text(encoding='utf-8')
pattern=r'(?ms)^\.method private showControlCenter\(\)V\n.*?^\.end method'
replacement=""".method private showControlCenter()V
    .locals 0

    invoke-static {p0}, Lcom/ansub/tvhome/GlassControlCenter;->show(Landroid/app/Activity;)V

    return-void
.end method"""
out,n=re.subn(pattern,lambda _:replacement,smali)
assert n==1
call="    invoke-direct/range {p0 .. p0}, Lcom/ansub/tvhome/MainActivity;->buildPill()V"
assert out.count(call)==1
out=out.replace(call,call+"\n\n    invoke-static/range {p0 .. p0}, Lcom/ansub/tvhome/GlassControlCenter;->installButton(Landroid/app/Activity;)V")
caption_start="    invoke-virtual {v10, v7}, Landroid/widget/FrameLayout;->setTag(Ljava/lang/Object;)V"
start=out.index(caption_start, out.index(".method private addTile("))
end=out.index("    :cond_100",start)
assert "    :cond_e8" in out[start:end] and "    :goto_f4" in out[start:end]
out=out[:start]+caption_start+"\n\n    invoke-virtual {v10, v0}, Landroid/widget/FrameLayout;->setContentDescription(Ljava/lang/CharSequence;)V\n\n    const/4 v11, 0x0\n\n    const/4 v12, 0x0\n\n"+out[end:]
wallnames="    sput-object v1, Lcom/ansub/tvhome/MainActivity;->WALLPAPER_NAMES:[Ljava/lang/String;"
wallpal="    sput-object v1, Lcom/ansub/tvhome/MainActivity;->WALLPAPERS:[[I"
assert out.count(wallnames)==1 and out.count(wallpal)==1
out=out.replace(wallnames,"    invoke-static {v1}, Lcom/ansub/tvhome/LiveWallpaper;->extendNames([Ljava/lang/String;)[Ljava/lang/String;\n\n    move-result-object v1\n\n"+wallnames)
out=out.replace(wallpal,"    invoke-static {v1}, Lcom/ansub/tvhome/LiveWallpaper;->extendPalettes([[I)[[I\n\n    move-result-object v1\n\n"+wallpal)
wallmethod=".method private showWallpaper(I)V\n    .registers 4"
assert out.count(wallmethod)==1
out=out.replace(wallmethod,wallmethod+"\n\n    invoke-static {p0,p1}, Lcom/ansub/tvhome/LiveWallpaper;->apply(Landroid/app/Activity;I)Z\n\n    move-result v0\n\n    if-eqz v0, :wallpaper_static\n\n    return-void\n\n    :wallpaper_static")
for event in ("onResume","onPause","onDestroy"):
    supercall="    invoke-super {p0}, Landroid/app/Activity;->"+event+"()V"
    assert out.count(supercall)==1
    method={"onResume":"resume","onPause":"pause","onDestroy":"destroy"}[event]
    out=out.replace(supercall,supercall+"\n\n    invoke-static {p0}, Lcom/ansub/tvhome/LiveWallpaper;->"+method+"(Landroid/app/Activity;)V")
installcall="    invoke-static/range {p0 .. p0}, Lcom/ansub/tvhome/GlassControlCenter;->installButton(Landroid/app/Activity;)V"
assert out.count(installcall)==1
out=out.replace(installcall,installcall+"\n\n    invoke-static/range {p0 .. p0}, Lcom/ansub/tvhome/HomeGlass;->install(Landroid/app/Activity;)V")
for ev in ("resume","pause","destroy"):
    call="    invoke-static {p0}, Lcom/ansub/tvhome/LiveWallpaper;->"+ev+"(Landroid/app/Activity;)V"
    assert out.count(call)==1
    out=out.replace(call,call+"\n\n    invoke-static {p0}, Lcom/ansub/tvhome/HomeGlass;->"+ev+"(Landroid/app/Activity;)V")
settings="    sput-object v1, Lcom/ansub/tvhome/MainActivity;->SETTINGS_ITEMS:[Ljava/lang/String;"
assert out.count(settings)==1
out=out.replace(settings,"    invoke-static {v1}, Lcom/ansub/tvhome/WallpaperPicker;->homeSettings([Ljava/lang/String;)[Ljava/lang/String;\n\n    move-result-object v1\n\n"+settings)
old_picker=r"(?ms)^\.method private showWallpapers\(\)V\n.*?^\.end method"
replacement_picker=".method private showWallpapers()V\n    .locals 0\n\n    invoke-static {p0}, Lcom/ansub/tvhome/WallpaperPicker;->show(Landroid/app/Activity;)V\n\n    return-void\n.end method"
out,num=re.subn(old_picker,lambda _:replacement_picker,out)
assert num==1
# Anchor the application grid lower for one/two rows; let larger grids begin higher.
grid_old="    const/16 v3, 0x190\n\n    .line 760"
grid_base="    const/16 v4, 0x25c\n\n    invoke-direct {v11, v4}"
assert out.count(grid_old)==1 and out.count(grid_base)==1
out=out.replace(grid_old,"    const/16 v3, 0x140\n\n    .line 760").replace(grid_base,"    const/16 v4, 0x354\n\n    invoke-direct {v11, v4}")
# Apply the standard quick dialog animation to the original launcher dialogs.
out,n=re.subn(r'invoke-virtual \{(v\d+)\}, Landroid/app/(?:AlertDialog|Dialog);->show\(\)V',r'invoke-static {\1}, Lcom/ansub/tvhome/PopupMotion;->show(Landroid/app/Dialog;)V',out)
assert n==3,n
# Only actual app launch from Home; trigger before the startActivity binder call.
open_start=out.index(".method private open(Ljava/lang/String;)V")
open_end=out.index(".end method",open_start)
open_body=out[open_start:open_end]
launch_call="    invoke-virtual {p0, p1}, Lcom/ansub/tvhome/MainActivity;->startActivity(Landroid/content/Intent;)V"
assert open_body.count(launch_call)==1
out=out[:open_start]+open_body.replace(launch_call,"    invoke-static {p0}, Lcom/ansub/tvhome/UiSound;->launch(Landroid/app/Activity;)V\n\n"+launch_call)+out[open_end:]
from app_popup_patch import patch_app_popup
out=patch_app_popup(out)
from home_redirect_patch import patch_main_handoff, patch_home_redirect
out=patch_main_handoff(out)
from airplay_patch import patch_airplay
out=patch_airplay(out)
main.write_text(out,encoding='utf-8')
from volume_patch import patch_home_button, patch_accessibility_xml
patch_home_button(patched/'com/ansub/tvhome/HomeButton.smali')
patch_home_redirect(patched/'com/ansub/tvhome/HomeButton.smali')
for f in patched.rglob('*.smali'):
    t=f.read_text(encoding='utf-8'); n=t.replace('com/ansub/tvhome',package_path).replace('com.ansub.tvhome',package_name)
    if n!=t:f.write_text(n,encoding='utf-8')
print('Patched showControlCenter()V and renamed test-only class namespace.')
def manifest_test(data):
    b=bytearray(data)
    # Binary XML: first child is RES_STRING_POOL_TYPE. Preserve offsets/lengths.
    xml_type,xml_header,xml_size=struct.unpack_from('<HHI',b,0)
    assert xml_type==3 and xml_size==len(b)
    off=xml_header
    st,header,size=struct.unpack_from('<HHI',b,off)
    assert st==1
    cnt,styles,flags,strings,styleoff=struct.unpack_from('<IIIII',b,off+8)
    utf8=bool(flags&0x100)
    def length8(p):
        n=b[p];p+=1
        if n&0x80: n=((n&0x7f)<<8)|b[p];p+=1
        return n,p
    def length16(p):
        n=struct.unpack_from('<H',b,p)[0];p+=2
        if n&0x8000:n=((n&0x7fff)<<16)|struct.unpack_from('<H',b,p)[0];p+=2
        return n,p
    changes={'com.ansub.tvhome':package_name} if 'official' in __import__('sys').argv else {'com.ansub.tvhome':package_name,'Home':'Test','android.intent.category.HOME':'android.intent.category.TEST'}
    count={}
    for i in range(cnt):
        p=off+strings+struct.unpack_from('<I',b,off+header+4*i)[0]
        if utf8:
            _,p=length8(p); n,p=length8(p); enc='utf-8'
        else:
            n,p=length16(p);n*=2;enc='utf-16le'
        old=bytes(b[p:p+n]).decode(enc)
        if old in changes:
            new=changes[old].encode(enc);assert len(new)==n
            b[p:p+n]=new;count[old]=count.get(old,0)+1
    assert count.get('com.ansub.tvhome')==1,count
    print('Manifest:',count)
    from dream_manifest import extend_dream
    updated=extend_dream(bytes(b))
    if package_name=='com.ansub.tvnext':
        from version_manifest import set_version
        updated=set_version(updated)
    return updated
if __import__('sys').argv[-1]=='package':
    with zipfile.ZipFile(base) as inp,zipfile.ZipFile(root/'v4-unsigned.apk','w') as out:
        for ent in inp.infolist():
            if ent.filename.startswith('META-INF/') or ent.filename=='classes.dex':continue
            data=inp.read(ent)
            if ent.filename=='AndroidManifest.xml':data=manifest_test(data)
            if ent.filename=='res/xml/home_button.xml':data=patch_accessibility_xml(data)
            out.writestr(ent,data)
        out.write(root/'classes-patched.dex','classes.dex',compress_type=zipfile.ZIP_DEFLATED)
        out.write(root/'module'/'dex'/'classes.dex','classes2.dex',compress_type=zipfile.ZIP_DEFLATED)
        if (root/'favorites.json').is_file():out.write(root/'favorites.json','assets/favorites.json',compress_type=zipfile.ZIP_DEFLATED)
        for f in ('fjord.jpg','glacier.jpg','island.jpg','dawn.jpg','sunset.jpg','night.jpg','bridge.jpg','newyork.jpg','CREDITS.txt'):
            asset=root/'wallpaper-assets'/f
            assert asset.is_file(),asset
            out.write(asset,'assets/wallpapers/'+f,compress_type=zipfile.ZIP_STORED)
        for snd in (root/'ui-sound-assets').glob('*.wav'):
            out.write(snd,'assets/ui-sounds/'+snd.name,compress_type=zipfile.ZIP_STORED)
        # Public distribution uses the existing online preview fallback.
        out.write(root/'TV-Detox-MIT.txt','assets/licenses/TV-Detox-MIT.txt',compress_type=zipfile.ZIP_DEFLATED)
        for thumb in (root/'wallpaper-assets'/'thumbs').glob('*.jpg'):
            out.write(thumb,'assets/wallpapers/thumbs/'+thumb.name,compress_type=zipfile.ZIP_STORED)
        assert sum((root/'wallpaper-assets'/f).stat().st_size for f in ('fjord.jpg','glacier.jpg','island.jpg','dawn.jpg','sunset.jpg','night.jpg'))<=20*1024*1024

    print('Unsigned test APK created.')
