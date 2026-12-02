package androidx.media;

import R0.a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public class AudioAttributesImplBaseParcelizer {
    public static AudioAttributesImplBase read(a aVar) {
        AudioAttributesImplBase audioAttributesImplBase = new AudioAttributesImplBase();
        audioAttributesImplBase.f6071a = aVar.f(audioAttributesImplBase.f6071a, 1);
        audioAttributesImplBase.f6072b = aVar.f(audioAttributesImplBase.f6072b, 2);
        audioAttributesImplBase.f6073c = aVar.f(audioAttributesImplBase.f6073c, 3);
        audioAttributesImplBase.f6074d = aVar.f(audioAttributesImplBase.f6074d, 4);
        return audioAttributesImplBase;
    }

    public static void write(AudioAttributesImplBase audioAttributesImplBase, a aVar) {
        aVar.getClass();
        aVar.j(audioAttributesImplBase.f6071a, 1);
        aVar.j(audioAttributesImplBase.f6072b, 2);
        aVar.j(audioAttributesImplBase.f6073c, 3);
        aVar.j(audioAttributesImplBase.f6074d, 4);
    }
}
