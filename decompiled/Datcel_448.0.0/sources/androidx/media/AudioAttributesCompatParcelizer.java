package androidx.media;

import U1.a;
import U1.c;

/* loaded from: classes.dex */
public class AudioAttributesCompatParcelizer {
    public static AudioAttributesCompat read(a aVar) {
        AudioAttributesCompat audioAttributesCompat = new AudioAttributesCompat();
        c cVar = audioAttributesCompat.f9131a;
        if (aVar.e(1)) {
            cVar = aVar.h();
        }
        audioAttributesCompat.f9131a = (AudioAttributesImpl) cVar;
        return audioAttributesCompat;
    }

    public static void write(AudioAttributesCompat audioAttributesCompat, a aVar) {
        aVar.getClass();
        AudioAttributesImpl audioAttributesImpl = audioAttributesCompat.f9131a;
        aVar.i(1);
        aVar.l(audioAttributesImpl);
    }
}
