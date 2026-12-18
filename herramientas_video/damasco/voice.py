# Narración con ElevenLabs v3 (voz Isaac, versión moderada). La clave se lee SOLO de la variable de entorno XI.
import os, json, re, subprocess, wave, urllib.request, urllib.error
import scenes as SC
WD = os.path.dirname(os.path.abspath(__file__)); SR = 44100
LEAD, GAP, TAIL = 0.45, 0.18, 0.55
VOICE = 'QmPfzE500cXXHM9uQKGc'  # Isaac
KEY = os.environ['XI']
os.makedirs(f'{WD}/aud', exist_ok=True)
def dur(p):
    with wave.open(p) as w: return w.getnframes() / w.getframerate()
def tts(text, mp3):
    if os.path.exists(mp3) and os.path.getsize(mp3) > 1000: return
    body = json.dumps({"text": text, "model_id": "eleven_v3", "voice_settings": {"stability": 0.0, "similarity_boost": .75, "style": .75, "use_speaker_boost": True, "speed": 1.05}}).encode()
    r = urllib.request.Request(f"https://api.elevenlabs.io/v1/text-to-speech/{VOICE}?output_format=mp3_44100_128", body, {"xi-api-key": KEY, "Content-Type": "application/json"})
    open(mp3, 'wb').write(urllib.request.urlopen(r, timeout=180).read())
tl = []; t0 = 0.0; used = 0
for si, sc in enumerate(SC.SCENES):
    t = LEAD; sents = []
    for ji, s in enumerate(sc['sents']):
        mp3 = f'{WD}/aud/s{si}_{ji}.mp3'; wav = f'{WD}/aud/s{si}_{ji}.wav'
        tts(s, mp3); used += len(s)
        subprocess.run(['ffmpeg', '-y', '-loglevel', 'error', '-i', mp3, '-ac', '1', '-ar', str(SR), '-af',
                        'silenceremove=start_periods=1:start_threshold=-45dB:start_silence=0.03,areverse,silenceremove=start_periods=1:start_threshold=-45dB:start_silence=0.05,areverse,silenceremove=stop_periods=-1:stop_duration=0.38:stop_threshold=-42dB:stop_silence=0.26,atempo=1.12', wav], check=True)
        d = dur(wav)
        clean = re.sub(r'\s+', ' ', re.sub(r'\[[^\]]*\]', '', s)).strip()
        sents.append(dict(text=clean, start=t, dur=d, wav=wav)); t += d + GAP
    T = t + TAIL - GAP
    tl.append(dict(key=sc['key'], start=t0, dur=T, sents=sents)); t0 += T
json.dump(dict(scenes=tl, total=t0), open(f'{WD}/timeline.json', 'w'), indent=1, ensure_ascii=False)
print('total', round(t0, 1), 'chars', used)
for s in tl: print(s['key'], round(s['start'], 1), round(s['dur'], 1), [round(x['dur'], 1) for x in s['sents']])
