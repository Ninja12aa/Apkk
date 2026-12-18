import json, wave, math, os
import numpy as np
WD = os.path.dirname(os.path.abspath(__file__)); SR = 44100
tl = json.load(open(f'{WD}/timeline.json')); total = tl['total']; scs = tl['scenes']
n = int((total + 1) * SR)
def rw(p):
    with wave.open(p) as w: return np.frombuffer(w.readframes(w.getnframes()), dtype=np.int16).astype(np.float32) / 32768
voice = np.zeros(n, np.float32)
for sc in scs:
    for s in sc['sents']:
        w = rw(s['wav']); i0 = int((sc['start'] + s['start']) * SR); voice[i0:i0 + len(w)] += w
voice /= np.abs(voice).max(); voice *= .92
rnd = np.random.RandomState(7)
def add(buf, start, sig, g=1.0):
    i = int(start * SR)
    if i < 0 or i >= len(buf): return
    e = min(len(buf), i + len(sig)); buf[i:e] += sig[:e - i] * g
def lp(x, k): return np.convolve(x, np.ones(k) / k, mode='same')
def tone(f, d, kind='saw', dec=6., att=.004):
    t = np.arange(int(d * SR)) / SR
    ph = (t * f) % 1
    w = {'saw': 2 * ph - 1, 'sq': np.sign(np.sin(2 * np.pi * f * t)), 'sin': np.sin(2 * np.pi * f * t),
         'tri': 2 * np.abs(2 * ph - 1) - 1}[kind]
    return (w * np.minimum(1, t / att) * np.exp(-t * dec)).astype(np.float32)
def hz(note): return 440 * 2 ** ((note - 69) / 12)
KICK = (lambda t: np.sin(2 * np.pi * (48 * t + 70 * (1 - np.exp(-t * 28)) / 28)) * np.exp(-t * 11) * 1.0)(np.arange(int(.25 * SR)) / SR).astype(np.float32)
SNARE = ((rnd.randn(int(.2 * SR)) * .6 + np.sin(2 * np.pi * 190 * np.arange(int(.2 * SR)) / SR) * .5) * np.exp(-np.arange(int(.2 * SR)) / SR * 22)).astype(np.float32)
CLAP = (lp(rnd.randn(int(.18 * SR)), 3) * np.exp(-np.arange(int(.18 * SR)) / SR * 28)).astype(np.float32)
HAT = (np.diff(rnd.randn(int(.05 * SR) + 1)) * np.exp(-np.arange(int(.05 * SR)) / SR * 80) * .5).astype(np.float32)
OHAT = (np.diff(rnd.randn(int(.18 * SR) + 1)) * np.exp(-np.arange(int(.18 * SR)) / SR * 18) * .4).astype(np.float32)
TOM = lambda f: (np.sin(2 * np.pi * (f * np.arange(int(.3 * SR)) / SR)) * np.exp(-np.arange(int(.3 * SR)) / SR * 9)).astype(np.float32)
bpm = 124; beat = 60 / bpm; st = beat / 4
roots = [45, 41, 48, 43]  # A2 F2 C3 G2
triads = [[57, 60, 64], [53, 57, 60], [60, 64, 67], [55, 59, 62]]
leads = [[69, 72, 76, 72, 69, 72, 76, 79], [65, 69, 72, 69, 65, 69, 72, 76], [76, 79, 84, 79, 76, 79, 84, 83], [74, 79, 83, 79, 74, 79, 83, 81]]
leads_hi = [[81, 84, 88, 84, 81, 84, 88, 91], [77, 81, 84, 81, 77, 81, 84, 88], [88, 91, 96, 91, 88, 91, 96, 95], [86, 91, 95, 91, 86, 91, 95, 93]]
# per-scene layer config: drums, bass, chords, lead, gain
cfg = {'hook': dict(d=0, b=1, c=1, l=0, g=.8), 'steel': dict(d=1, b=1, c=1, l=1, g=.8),
       'forge': dict(d=1, b=1, c=1, l=0, g=.9), 'fold': dict(d=2, b=1, c=0, l=1, g=1),
       'twist': dict(d=1, b=1, c=1, l=1, g=.9), 'quench': dict(d=0, b=1, c=0, l=0, g=.8),
       'acid': dict(d=0, b=1, c=1, l=0, g=.8), 'end': dict(d=2, b=1, c=1, l=2, g=1.1)}
music = np.zeros(n, np.float32)
import timing
def sc_of(k): return [s for s in scs if s['key'] == k][0]
ast = sc_of('acid')
ti = ast['start'] + timing.marks('acid', ast['sents'])['reveal'] - .05
nbars = int(total / (beat * 4)) + 2
for bar in range(nbars):
    t0 = bar * beat * 4
    sc = next((s for s in scs if s['start'] <= t0 + 0.01 < s['start'] + s['dur']), scs[-1])
    c = cfg[sc['key']]; ch = bar % 4; r = roots[ch]
    if c['d']:
        for b in range(4):
            add(music, t0 + b * beat, KICK, .9)
            add(music, t0 + b * beat + beat / 2, HAT, .25 + .1 * (c['d'] - 1))
            if b in (1, 3): add(music, t0 + b * beat, SNARE, .45); add(music, t0 + b * beat, CLAP, .35)
            for k in (1, 3): add(music, t0 + b * beat + k * st, HAT, .12)
        if c['d'] == 2:
            add(music, t0 + 3.5 * beat, OHAT, .35)
            if bar % 4 == 3:
                for i, f in enumerate((220, 180, 150, 120)): add(music, t0 + 3 * beat + i * st, TOM(f), .45)
    if c['b']:
        for i in range(8):
            note = r + (12 if i in (3, 7) else 0); dr = beat / 2 * .9
            add(music, t0 + i * beat / 2, lp(tone(hz(note), dr, 'saw', 4.5), 14), .42 * c['g'] * (0.6 if c['d'] == 0 else 1))
    if c['c']:
        for b in (0.5, 1.5, 2.5, 3.0, 3.5):
            for nt in triads[ch]:
                add(music, t0 + b * beat, lp(tone(hz(nt), beat * .4, 'saw', 7), 6), .07 * (0.7 if c['d'] == 0 else 1))
    if c['l']:
        pat = (leads_hi if c['l'] == 2 else leads)[ch]
        for i, nt in enumerate(pat):
            add(music, t0 + i * beat / 2, lp(tone(hz(nt), beat * .45, 'sq', 6.5), 3) + .5 * tone(hz(nt + 12), beat * .45, 'sin', 9), .09 * c['g'])
# hunt: riser into the shot + whoosh
a0 = ti - 1.6
rt = np.arange(int(1.5 * SR)) / SR
rs = (rnd.randn(len(rt)) * (rt / rt[-1]) ** 2.0 * .45).astype(np.float32)
add(music, a0, lp(rs, 6), 1.0)
wt = np.arange(int(.7 * SR)) / SR
wh = (lp(rnd.randn(len(wt)), 8) * np.sin(np.pi * wt / .7) * .9).astype(np.float32)
bt = np.arange(int(2.4 * SR)) / SR
boom = (np.sin(2 * np.pi * (30 * bt + 70 * (1 - np.exp(-bt * 3)) / 3)) * np.exp(-bt * 1.5) + lp(rnd.randn(len(bt)), 5) * np.exp(-bt * 3.5) * .6).astype(np.float32)
add(music, ti, boom, 1.0); add(music, ti, CLAP, .6)
# golpes de yunque sincronizados con el martillo
fs = sc_of('fold'); sk = timing.marks('fold', fs['sents'])['strikes']
def clang(f0):
    tt = np.arange(int(.9 * SR)) / SR
    return ((np.sin(2 * np.pi * f0 * tt) * .6 + np.sin(2 * np.pi * f0 * 2.76 * tt) * .35 + np.sin(2 * np.pi * f0 * 5.4 * tt) * .2) * np.exp(-tt * 7.5) + lp(rnd.randn(len(tt)), 3) * np.exp(-tt * 60) * .8).astype(np.float32)
for i, x in enumerate(sk): add(music, fs['start'] + x + .01, clang(980 + 60 * (i % 3)), .55)
# corte de la seda (silbido) y vapor del temple
hk = sc_of('hook'); add(music, hk['start'] + timing.marks('hook', hk['sents'])['cut'], (lp(rnd.randn(int(.5 * SR)), 5) * np.sin(np.pi * np.arange(int(.5 * SR)) / (.5 * SR)) * .8).astype(np.float32), .9)
qs = sc_of('quench'); tq = qs['start'] + timing.marks('quench', qs['sents'])['dip']
hiss = (np.diff(rnd.randn(int(2.2 * SR) + 1)) * np.exp(-np.arange(int(2.2 * SR)) / SR * 1.6) * .6).astype(np.float32)
add(music, tq, hiss, 1.1)
# end crash
crash = (np.diff(rnd.randn(int(1.6 * SR) + 1)) * np.exp(-np.arange(int(1.6 * SR)) / SR * 2.8) * .5).astype(np.float32)
add(music, scs[-1]['start'], crash, .8)
# sidechain duck from voice
env = lp(np.abs(voice), int(.12 * SR)); env = np.clip(env * 5, 0, 1)
music *= (1 - .5 * env)
fade = np.minimum(1, np.minimum(np.arange(n) / (SR * .6), (n - np.arange(n)) / (SR * 1.5))).astype(np.float32)
music *= fade
music = np.tanh(music * 1.4) / 1.4
music *= .62 / max(1e-6, np.abs(music).max())
mix = voice + music
mix = np.tanh(mix * 1.1) / np.tanh(1.1) * .93
mix = np.clip(mix / max(1, np.abs(mix).max()), -1, 1)
with wave.open(f'{WD}/audio.wav', 'wb') as w:
    w.setnchannels(1); w.setsampwidth(2); w.setframerate(SR); w.writeframes((mix * 32767).astype(np.int16).tobytes())
print('audio ok', total, ti)
