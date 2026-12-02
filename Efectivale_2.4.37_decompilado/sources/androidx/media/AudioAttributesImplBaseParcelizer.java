package androidx.media;

import androidx.annotation.RestrictTo;
import androidx.versionedparcelable.a;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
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
