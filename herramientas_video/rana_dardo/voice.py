import os, json, asyncio, subprocess, wave, certifi
os.environ['SSL_CERT_FILE'] = '/root/.ccr/ca-bundle.crt'; certifi.where = lambda: '/root/.ccr/ca-bundle.crt'
import edge_tts
import scenes as SC
WD = os.path.dirname(os.path.abspath(__file__)); SR = 44100
LEAD, GAP, TAIL = 0.45, 0.18, 0.55
os.makedirs(f'{WD}/aud', exist_ok=True)
def dur(p):
    with wave.open(p) as w: return w.getnframes() / w.getframerate()
tl = []; t0 = 0.0
for si, sc in enumerate(SC.SCENES):
    t = LEAD; sents = []
    for ji, s in enumerate(sc['sents']):
        mp3 = f'{WD}/aud/s{si}_{ji}.mp3'; raw = f'{WD}/aud/r{si}_{ji}.wav'; wav = f'{WD}/aud/s{si}_{ji}.wav'
        asyncio.run(edge_tts.Communicate(s, 'es-MX-JorgeNeural').save(mp3))
        subprocess.run(['ffmpeg', '-y', '-loglevel', 'error', '-i', mp3, '-ac', '1', '-ar', str(SR), '-af',
                        'silenceremove=start_periods=1:start_threshold=-45dB:start_silence=0.03,areverse,silenceremove=start_periods=1:start_threshold=-45dB:start_silence=0.05,areverse', wav], check=True)
        d = dur(wav); sents.append(dict(text=s, start=t, dur=d, wav=wav)); t += d + GAP
    T = t + TAIL - GAP
    tl.append(dict(key=sc['key'], start=t0, dur=T, sents=sents)); t0 += T
json.dump(dict(scenes=tl, total=t0), open(f'{WD}/timeline.json', 'w'), indent=1)
print('total', round(t0, 1))
for s in tl: print(s['key'], round(s['start'], 1), round(s['dur'], 1), [round(x['dur'], 1) for x in s['sents']])
