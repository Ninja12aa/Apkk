import sys, os, json, math, subprocess, wave, random, shutil
import numpy as np
from PIL import Image, ImageDraw
from lib import *
import scenes as SC
import overlays as OVL

WD = os.path.dirname(os.path.abspath(__file__))
AUD = os.path.join(WD, 'aud'); os.makedirs(AUD, exist_ok=True)
SR = 44100
LEAD, GAP, TAIL = 0.45, 0.18, 0.55


def sh(cmd):
    subprocess.run(cmd, check=True, stdout=subprocess.DEVNULL, stderr=subprocess.DEVNULL)


def read_wav(p):
    with wave.open(p) as w:
        d = np.frombuffer(w.readframes(w.getnframes()), dtype=np.int16).astype(np.float32) / 32768
    return d


# ------------------------------------------------------------------ audio / timeline
def make_voice():
    from gtts import gTTS
    tl = []; t0 = 0.0
    for si, sc in enumerate(SC.SCENES):
        t = LEAD; sents = []
        for ji, s in enumerate(sc['sents']):
            mp3 = f'{AUD}/s{si}_{ji}.mp3'; wav = f'{AUD}/s{si}_{ji}.wav'
            if not os.path.exists(wav):
                import json as _j, base64 as _b
                ok = False
                for _try in range(4):
                    r = subprocess.run(['curl', '-s', '-m', '40', '-X', 'POST', 'https://ottsy.weilbyte.dev/api/generation',
                                        '-H', 'Content-Type: application/json',
                                        '-d', _j.dumps({'text': s, 'voice': 'es_002'})], capture_output=True, text=True).stdout
                    try:
                        open(mp3, 'wb').write(_b.b64decode(_j.loads(r)['data'])); ok = True; break
                    except Exception as e:
                        print('tts retry', e)
                assert ok
                sh(['ffmpeg', '-y', '-i', mp3, '-ac', '1', '-ar', str(SR), '-af',
                    'silenceremove=start_periods=1:start_threshold=-45dB:start_silence=0.03,'
                    'areverse,silenceremove=start_periods=1:start_threshold=-45dB:start_silence=0.05,areverse,atempo=1.0',
                    wav])
            dur = len(read_wav(wav)) / SR
            sents.append(dict(text=s, start=t, dur=dur, wav=wav))
            t += dur + GAP
        T = t + TAIL - GAP
        tl.append(dict(key=sc['key'], start=t0, dur=T, sents=sents))
        t0 += T
    json.dump(dict(scenes=tl, total=t0), open(f'{WD}/timeline.json', 'w'), indent=1)
    return tl, t0


def synth_audio(tl, total):
    n = int((total + 1) * SR)
    voice = np.zeros(n, dtype=np.float32)
    for sc in tl:
        for s in sc['sents']:
            w = read_wav(s['wav']); i0 = int((sc['start'] + s['start']) * SR)
            voice[i0:i0 + len(w)] += w
    voice /= max(1e-6, np.abs(voice).max()); voice *= 0.92
    # music
    bpm = 112; beat = 60 / bpm
    music = np.zeros(n, dtype=np.float32)
    def add(buf, start, sig):
        i = int(start * SR); e = min(len(buf), i + len(sig))
        if i < len(buf): buf[i:e] += sig[:e - i]
    def tone(f, d, kind='saw', dec=6.0, amp=.3):
        t = np.arange(int(d * SR)) / SR
        if kind == 'saw': w = 2 * ((t * f) % 1) - 1
        elif kind == 'sq': w = np.sign(np.sin(2 * np.pi * f * t))
        else: w = np.sin(2 * np.pi * f * t)
        env = np.minimum(1, t / 0.006) * np.exp(-t * dec)
        return (w * env * amp).astype(np.float32)
    def lp(x, k=8): return np.convolve(x, np.ones(k) / k, mode='same')
    kick_t = np.arange(int(.22 * SR)) / SR
    kick = (np.sin(2 * np.pi * (45 * kick_t + 90 * (1 - np.exp(-kick_t * 25)) / 25 * 1.0)) * np.exp(-kick_t * 14) * .9).astype(np.float32)
    rnd = np.random.RandomState(1)
    hat = (np.diff(rnd.randn(int(.06 * SR) + 1)) * np.exp(-np.arange(int(.06 * SR)) / SR * 70) * .12).astype(np.float32)
    notes = {'A': 55.0, 'F': 43.65, 'G': 49.0, 'E': 41.2}
    prog = ['A', 'A', 'F', 'G']
    arp_scale = [1, 1.2, 1.5, 1.2, 1.78, 1.5, 1.2, 1.5]  # A minor-ish intervals relative to root*4
    nb = int(total / beat) + 8
    for b in range(nb):
        t0 = b * beat
        root = notes[prog[(b // 4) % 4]]
        add(music, t0, kick)
        if b % 4 in (1, 3): add(music, t0 + beat / 2, hat)
        add(music, t0 + beat / 2, hat * .6)
        add(music, t0, lp(tone(root * 2, beat * .9, 'saw', 3.5, .22), 12))
        for k in range(2):
            fr = root * 8 * arp_scale[(b * 2 + k) % 8]
            add(music, t0 + k * beat / 2, lp(tone(fr, beat / 2, 'sq', 7, .045), 3))
    music = music[:n]
    fade = np.minimum(1, np.minimum(np.arange(n) / (SR * 1.0), (n - np.arange(n)) / (SR * 1.5)))
    music *= fade.astype(np.float32)
    music /= max(1e-6, np.abs(music).max()); music *= 0.20
    # impact boom
    ast = [s for s in tl if s['key'] == 'aster'][0]
    ti = ast['start'] + ast['sents'][1]['start'] - 0.35
    bt = np.arange(int(2.6 * SR)) / SR
    boom = (np.sin(2 * np.pi * (28 * bt + 70 * (1 - np.exp(-bt * 3)) / 3)) * np.exp(-bt * 1.6) * 0.9 +
            rnd.randn(len(bt)) * np.exp(-bt * 3.5) * .5).astype(np.float32)
    boom = lp(boom, 5)
    sfx = np.zeros(n, dtype=np.float32); add(sfx, ti, boom)
    # whoosh for incoming asteroid
    wt = np.arange(int(2.0 * SR)) / SR
    wh = (rnd.randn(len(wt)) * np.minimum(1, wt / 1.8) ** 2 * .25).astype(np.float32); wh = lp(wh, 20)
    add(sfx, ti - 2.0, wh)
    mix = voice + music + sfx * .8
    mix = np.clip(mix / max(1.0, np.abs(mix).max()) * 0.95, -1, 1)
    out = f'{WD}/audio.wav'
    with wave.open(out, 'wb') as w:
        w.setnchannels(1); w.setsampwidth(2); w.setframerate(SR)
        w.writeframes((mix * 32767).astype(np.int16).tobytes())
    return ti


# ------------------------------------------------------------------ subtitles
def build_subs(tl):
    chunks = []
    for sc in tl:
        for s in sc['sents']:
            words = s['text'].split()
            wt = [len(w.strip('.,;:!?¡¿')) + (3 if w[-1] in '.,;:!?…' else 0) + 1 for w in words]
            tot = sum(wt); st = sc['start'] + s['start']; acc = 0; times = []
            for w, x in zip(words, wt):
                times.append(st + s['dur'] * acc / tot); acc += x
            # group: one line, <=4 words, measured width
            gf = font(84, 'ExtraBold')
            grp = []; cur = []
            for i, w in enumerate(words):
                if cur and (len(cur) >= 4 or gf.getlength(' '.join(words[j] for j in cur + [i])) > 930):
                    grp.append(cur); cur = []
                cur.append(i)
                if w[-1] in '.,;:!?…': grp.append(cur); cur = []
            if cur:
                if grp and len(cur) == 1 and len(grp[-1]) < 4 and gf.getlength(' '.join(words[j] for j in grp[-1] + cur)) <= 930: grp[-1] += cur
                else: grp.append(cur)
            for gi, g in enumerate(grp):
                gs = times[g[0]]
                ge = times[grp[gi + 1][0]] if gi + 1 < len(grp) else st + s['dur'] + GAP * .8
                chunks.append(dict(words=[words[j] for j in g], wt=[times[j] for j in g], start=gs, end=ge))
    return chunks


SUBF = None
def render_chunk(words, active, size=84):
    f = font(size, 'ExtraBold')
    lines = []; cur = []; cw = 0
    for i, w in enumerate(words):
        wd = f.getlength(w + ' ')
        if cur and cw + wd > 940: lines.append(cur); cur = []; cw = 0
        cur.append(i); cw += wd
    lines.append(cur)
    lh = size * 1.18
    lay = Image.new('RGBA', (1060, int(lh * len(lines)) + 40), (0, 0, 0, 0))
    d = ImageDraw.Draw(lay)
    for li, ln in enumerate(lines):
        tw = sum(f.getlength(words[i] + ' ') for i in ln) - f.getlength(' ')
        x = 530 - tw / 2; y = 20 + li * lh
        for i in ln:
            col = (255, 226, 40) if i == active else (255, 255, 255)
            d.text((x, y), words[i], font=f, fill=col, stroke_width=11, stroke_fill=(10, 10, 20))
            x += f.getlength(words[i] + ' ')
    return lay


_subcache = {}
def draw_subs(c, chunks, T):
    for ch in chunks:
        if ch['start'] <= T < ch['end']:
            active = 0
            for i, tt in enumerate(ch['wt']):
                if T >= tt: active = i
            key = (id(ch), active)
            if key not in _subcache: _subcache[key] = render_chunk(ch['words'], active)
            lay = _subcache[key]
            k = ease_back((T - ch['start']) / 0.14)
            s = 0.8 + 0.2 * min(1.0, k)
            if s != 1:
                lay = lay.resize((int(lay.width * s), int(lay.height * s)), Image.LANCZOS)
            c.paste(lay, (int(540 - lay.width / 2), int(1400 - lay.height / 2)), lay)
            return


def chip(c, sc, t):
    a = ease_back(t / .45)
    if a <= 0: return
    pill(c, 540, 230, 760, 150, (12, 12, 30), 190)
    text(c, sc['chip'][0], 540, 205, 62, (255, 226, 60), stroke=0, scale=min(a, 1))
    text(c, sc['chip'][1], 540, 262, 36, (255, 255, 255), stroke=0, weight='SemiBold', scale=min(a, 1))


# ------------------------------------------------------------------ frame render
def load_tl():
    return json.load(open(f'{WD}/timeline.json'))


def frame(T, tl, chunks, ctx):
    sc = None
    for s in tl['scenes']:
        if s['start'] <= T < s['start'] + s['dur']: sc = s; break
    if sc is None: sc = tl['scenes'][-1]
    i = tl['scenes'].index(sc)
    t = T - sc['start']
    M = {}
    if sc['key'] == 'aster': M['impact'] = sc['sents'][1]['start'] - 0.35
    bgdir = f"{WD}/f3d/{sc['key']}"
    fi = int(round(t * FPS)); 
    while fi > 0 and not os.path.exists(f"{bgdir}/{fi:05d}.png"): fi -= 1
    c = Image.open(f"{bgdir}/{fi:05d}.png").convert('RGBA').resize((W, H), Image.LANCZOS)
    OVL.OV[sc['key']](c, t, sc['dur'], M)
    chip(c, SC.SCENES[i], t)
    draw_subs(c, chunks, T)
    # progress bar
    d = ImageDraw.Draw(c)
    d.rectangle([0, 0, W, 14], fill=(0, 0, 0, 120))
    d.rectangle([0, 0, int(W * T / tl['total']), 14], fill=(255, 226, 60))
    # fade in
    if t < 0.25:
        ov = Image.new('RGBA', (W, H), (0, 0, 0, int(255 * (1 - t / 0.25)))); c.alpha_composite(ov)
    return c.convert('RGB')


def render_range(args):
    a, b, out = args
    tl = load_tl(); chunks = build_subs(tl['scenes'])
    p = subprocess.Popen(['ffmpeg', '-y', '-f', 'rawvideo', '-pix_fmt', 'rgb24', '-s', f'{W}x{H}', '-r', str(FPS), '-i', '-',
                          '-c:v', 'libx264', '-preset', 'veryfast', '-crf', '19', '-pix_fmt', 'yuv420p', out],
                         stdin=subprocess.PIPE, stderr=subprocess.DEVNULL)
    for f in range(a, b):
        p.stdin.write(frame(f / FPS, tl, chunks, None).tobytes())
    p.stdin.close(); p.wait()
    return out


if __name__ == '__main__':
    mode = sys.argv[1]
    if mode == 'audio':
        tl, total = make_voice()
        ti = synth_audio(tl, total)
        print('total', round(total, 1), 's  impact at', round(ti, 2))
        for s in tl: print(s['key'], round(s['start'], 1), round(s['dur'], 1))
    elif mode == 'preview':
        tl = load_tl(); chunks = build_subs(tl['scenes'])
        times = [float(x) for x in sys.argv[2:]]
        ims = [frame(T, tl, chunks, None).resize((360, 640)) for T in times]
        sheet = Image.new('RGB', (360 * len(ims), 640))
        for i, im in enumerate(ims): sheet.paste(im, (360 * i, 0))
        sheet.save(f'{WD}/preview.png')
    elif mode == 'render':
        from multiprocessing import Pool
        tl = load_tl(); nf = int(tl['total'] * FPS)
        N = 4; step = math.ceil(nf / N)
        jobs = [(i * step, min(nf, (i + 1) * step), f'{WD}/part{i}.mp4') for i in range(N)]
        with Pool(N) as pl: parts = pl.map(render_range, jobs)
        open(f'{WD}/list.txt', 'w').write(''.join(f"file '{p}'\n" for p in parts))
        sh(['ffmpeg', '-y', '-f', 'concat', '-safe', '0', '-i', f'{WD}/list.txt', '-i', f'{WD}/audio.wav',
            '-c:v', 'copy', '-c:a', 'aac', '-b:a', '160k', '-shortest', '-movflags', '+faststart', sys.argv[2]])
        print('done', sys.argv[2])
