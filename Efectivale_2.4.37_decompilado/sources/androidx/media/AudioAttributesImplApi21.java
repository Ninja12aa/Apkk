package androidx.media;

import android.annotation.TargetApi;
import android.media.AudioAttributes;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@TargetApi(21)
/* loaded from: classes.dex */
class AudioAttributesImplApi21 implements AudioAttributesImpl {

    /* renamed from: a, reason: collision with root package name */
    AudioAttributes f3859a;

    /* renamed from: b, reason: collision with root package name */
    int f3860b = -1;

    public boolean equals(Object obj) {
        if (!(obj instanceof AudioAttributesImplApi21)) {
            return false;
        }
        return this.f3859a.equals(((AudioAttributesImplApi21) obj).f3859a);
    }

    public int hashCode() {
        return this.f3859a.hashCode();
    }

    public String toString() {
        return "AudioAttributesCompat: audioattributes=" + this.f3859a;
    }
}
