package androidx.media;

import U1.a;

/* loaded from: classes.dex */
public class AudioAttributesImplBaseParcelizer {
    public static AudioAttributesImplBase read(a aVar) {
        AudioAttributesImplBase audioAttributesImplBase = new AudioAttributesImplBase();
        audioAttributesImplBase.f9134a = aVar.f(audioAttributesImplBase.f9134a, 1);
        audioAttributesImplBase.f9135b = aVar.f(audioAttributesImplBase.f9135b, 2);
        audioAttributesImplBase.f9136c = aVar.f(audioAttributesImplBase.f9136c, 3);
        audioAttributesImplBase.f9137d = aVar.f(audioAttributesImplBase.f9137d, 4);
        return audioAttributesImplBase;
    }

    public static void write(AudioAttributesImplBase audioAttributesImplBase, a aVar) {
        aVar.getClass();
        aVar.j(audioAttributesImplBase.f9134a, 1);
        aVar.j(audioAttributesImplBase.f9135b, 2);
        aVar.j(audioAttributesImplBase.f9136c, 3);
        aVar.j(audioAttributesImplBase.f9137d, 4);
    }
}
