package androidx.media;

import androidx.annotation.RestrictTo;
import androidx.versionedparcelable.a;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
@RestrictTo
/* loaded from: classes.dex */
public final class AudioAttributesImplBaseParcelizer {
    public static AudioAttributesImplBase read(a aVar) {
        AudioAttributesImplBase audioAttributesImplBase = new AudioAttributesImplBase();
        audioAttributesImplBase.f3861a = aVar.p(audioAttributesImplBase.f3861a, 1);
        audioAttributesImplBase.f3862b = aVar.p(audioAttributesImplBase.f3862b, 2);
        audioAttributesImplBase.f3863c = aVar.p(audioAttributesImplBase.f3863c, 3);
        audioAttributesImplBase.f3864d = aVar.p(audioAttributesImplBase.f3864d, 4);
        return audioAttributesImplBase;
    }

    public static void write(AudioAttributesImplBase audioAttributesImplBase, a aVar) {
        aVar.x(false, false);
        aVar.F(audioAttributesImplBase.f3861a, 1);
        aVar.F(audioAttributesImplBase.f3862b, 2);
        aVar.F(audioAttributesImplBase.f3863c, 3);
        aVar.F(audioAttributesImplBase.f3864d, 4);
    }
}
