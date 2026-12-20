import sys,zipfile,struct
src,dst=sys.argv[1],sys.argv[2]
extra=dict(a.split('=',1) for a in sys.argv[3:])  # name=path to add
zi=zipfile.ZipFile(src)
out=zipfile.ZipFile(dst,'w')
def put(info,data):
    name=info.filename
    stored=info.compress_type==zipfile.ZIP_STORED
    if stored and not name.endswith('/'):
        al=16384 if name.endswith('.so') else 4
        hl=30+len(name.encode())
        pos=out.fp.tell()+hl
        pad=(-pos)%al
        if pad:
            if pad<4: pad+=al
            info.extra=struct.pack('<HH',0xD935,pad-4)+b'\0'*(pad-4)
        else: info.extra=b''
    else: info.extra=b''
    out.writestr(info,data)
for i in zi.infolist():
    if i.filename.startswith('META-INF/') and i.filename.upper().endswith(('.SF','.RSA','.DSA','.EC','MANIFEST.MF')): continue
    ni=zipfile.ZipInfo(i.filename,(1981,1,1,1,1,1)); ni.compress_type=i.compress_type; ni.external_attr=i.external_attr
    put(ni,zi.read(i))
for n,p in extra.items():
    ni=zipfile.ZipInfo(n,(1981,1,1,1,1,1)); ni.compress_type=zipfile.ZIP_DEFLATED
    put(ni,open(p,'rb').read())
out.close()
