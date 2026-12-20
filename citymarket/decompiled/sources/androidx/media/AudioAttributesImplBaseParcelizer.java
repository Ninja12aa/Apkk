package androidx.media;

import androidx.versionedparcelable.a;

/* loaded from: classes.dex */
public final class AudioAttributesImplBaseParcelizer {
    public static AudioAttributesImplBase read(a aVar) {
        AudioAttributesImplBase audioAttributesImplBase = new AudioAttributesImplBase();
        audioAttributesImplBase.f4004a = aVar.p(audioAttributesImplBase.f4004a, 1);
        audioAttributesImplBase.f4005b = aVar.p(audioAttributesImplBase.f4005b, 2);
        audioAttributesImplBase.f4006c = aVar.p(audioAttributesImplBase.f4006c, 3);
        audioAttributesImplBase.f4007d = aVar.p(audioAttributesImplBase.f4007d, 4);
        return audioAttributesImplBase;
    }

    public static void write(AudioAttributesImplBase audioAttributesImplBase, a aVar) {
        aVar.x(false, false);
        aVar.F(audioAttributesImplBase.f4004a, 1);
        aVar.F(audioAttributesImplBase.f4005b, 2);
        aVar.F(audioAttributesImplBase.f4006c, 3);
        aVar.F(audioAttributesImplBase.f4007d, 4);
    }
}
