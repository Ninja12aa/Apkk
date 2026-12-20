package androidx.media;

import A1.d;

/* JADX INFO: loaded from: classes.dex */
public class AudioAttributesCompatParcelizer {
    public static AudioAttributesCompat read(A1.b bVar) {
        AudioAttributesCompat audioAttributesCompat = new AudioAttributesCompat();
        d dVarM = audioAttributesCompat.f15351a;
        if (bVar.h(1)) {
            dVarM = bVar.m();
        }
        audioAttributesCompat.f15351a = (AudioAttributesImpl) dVarM;
        return audioAttributesCompat;
    }

    public static void write(AudioAttributesCompat audioAttributesCompat, A1.b bVar) {
        bVar.getClass();
        AudioAttributesImpl audioAttributesImpl = audioAttributesCompat.f15351a;
        bVar.n(1);
        bVar.v(audioAttributesImpl);
    }
}
