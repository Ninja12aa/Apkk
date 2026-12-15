#!/usr/bin/env python3
"""Servidor de videos para tu red WiFi.
Uso:  python3 servidor.py /ruta/a/mis/videos [puerto]
Sirve /catalogo.json y los videos (con soporte de adelantar/retroceder)."""
import json, mimetypes, os, socket, sys, re
from http.server import ThreadingHTTPServer, BaseHTTPRequestHandler
from urllib.parse import quote, unquote

EXT = {'.mp4', '.m4v', '.webm', '.mkv', '.mov', '.ts'}
ROOT = os.path.abspath(sys.argv[1] if len(sys.argv) > 1 else '.')
PORT = int(sys.argv[2]) if len(sys.argv) > 2 else 8000
mimetypes.add_type('video/x-matroska', '.mkv')

def catalogo():
    out = []
    for d, _, fs in os.walk(ROOT):
        for f in sorted(fs):
            if os.path.splitext(f)[1].lower() in EXT:
                rel = os.path.relpath(os.path.join(d, f), ROOT).replace(os.sep, '/')
                base = os.path.splitext(rel)[0]
                poster = next((base + e for e in ('.jpg', '.png') if os.path.exists(os.path.join(ROOT, base + e))), None)
                out.append({'id': rel, 'titulo': os.path.splitext(f)[0],
                            'carpeta': os.path.dirname(rel) or 'Videos',
                            'url': '/v/' + quote(rel),
                            'poster': ('/v/' + quote(poster)) if poster else None})
    return out

class H(BaseHTTPRequestHandler):
    def cors(self):
        self.send_header('Access-Control-Allow-Origin', '*')
        self.send_header('Access-Control-Allow-Headers', 'Range')
    def do_OPTIONS(self):
        self.send_response(204); self.cors(); self.end_headers()
    def do_GET(self):
        p = unquote(self.path.split('?')[0])
        if p == '/catalogo.json':
            b = json.dumps(catalogo(), ensure_ascii=False).encode()
            self.send_response(200); self.cors()
            self.send_header('Content-Type', 'application/json; charset=utf-8')
            self.send_header('Content-Length', str(len(b))); self.end_headers(); self.wfile.write(b); return
        if not p.startswith('/v/'):
            self.send_error(404); return
        fp = os.path.abspath(os.path.join(ROOT, p[3:]))
        if not fp.startswith(ROOT + os.sep) or not os.path.isfile(fp):
            self.send_error(404); return
        size = os.path.getsize(fp); start, end = 0, size - 1
        m = re.match(r'bytes=(\d*)-(\d*)', self.headers.get('Range', ''))
        code = 200
        if m and (m.group(1) or m.group(2)):
            if m.group(1):
                start = int(m.group(1))
                if m.group(2): end = min(int(m.group(2)), size - 1)
            else:
                start = max(0, size - int(m.group(2)))
            if start > end:
                self.send_error(416); return
            code = 206
        self.send_response(code); self.cors()
        self.send_header('Content-Type', mimetypes.guess_type(fp)[0] or 'application/octet-stream')
        self.send_header('Accept-Ranges', 'bytes')
        self.send_header('Content-Length', str(end - start + 1))
        if code == 206: self.send_header('Content-Range', f'bytes {start}-{end}/{size}')
        self.end_headers()
        try:
            with open(fp, 'rb') as f:
                f.seek(start); left = end - start + 1
                while left > 0:
                    c = f.read(min(1 << 20, left))
                    if not c: break
                    self.wfile.write(c); left -= len(c)
        except (BrokenPipeError, ConnectionResetError):
            pass
    def log_message(self, *a): pass

def ip():
    s = socket.socket(socket.AF_INET, socket.SOCK_DGRAM)
    try: s.connect(('10.255.255.255', 1)); return s.getsockname()[0]
    except OSError: return '127.0.0.1'
    finally: s.close()

if __name__ == '__main__':
    print(f'Carpeta: {ROOT}\nVideos encontrados: {len(catalogo())}')
    print(f'\nEn la TV escribe esta direccion:  http://{ip()}:{PORT}\n(Ctrl+C para parar)')
    ThreadingHTTPServer(('0.0.0.0', PORT), H).serve_forever()
