package androidx.media;

import g1.AbstractC1343a;

/* loaded from: classes.dex */
public class AudioAttributesImplBaseParcelizer {
    public static AudioAttributesImplBase read(AbstractC1343a abstractC1343a) {
        AudioAttributesImplBase audioAttributesImplBase = new AudioAttributesImplBase();
        audioAttributesImplBase.f6209a = abstractC1343a.f(audioAttributesImplBase.f6209a, 1);
        audioAttributesImplBase.f6210b = abstractC1343a.f(audioAttributesImplBase.f6210b, 2);
        audioAttributesImplBase.f6211c = abstractC1343a.f(audioAttributesImplBase.f6211c, 3);
        audioAttributesImplBase.f6212d = abstractC1343a.f(audioAttributesImplBase.f6212d, 4);
        return audioAttributesImplBase;
    }

    public static void write(AudioAttributesImplBase audioAttributesImplBase, AbstractC1343a abstractC1343a) {
        abstractC1343a.getClass();
        abstractC1343a.j(audioAttributesImplBase.f6209a, 1);
        abstractC1343a.j(audioAttributesImplBase.f6210b, 2);
        abstractC1343a.j(audioAttributesImplBase.f6211c, 3);
        abstractC1343a.j(audioAttributesImplBase.f6212d, 4);
    }
}
