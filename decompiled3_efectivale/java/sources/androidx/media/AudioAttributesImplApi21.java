package androidx.media;

import android.annotation.TargetApi;
import android.media.AudioAttributes;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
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
