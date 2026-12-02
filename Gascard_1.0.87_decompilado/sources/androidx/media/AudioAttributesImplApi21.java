package androidx.media;

import android.media.AudioAttributes;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public class AudioAttributesImplApi21 implements AudioAttributesImpl {

    /* renamed from: a, reason: collision with root package name */
    public AudioAttributes f6069a;

    /* renamed from: b, reason: collision with root package name */
    public int f6070b = -1;

    public final boolean equals(Object obj) {
        if (!(obj instanceof AudioAttributesImplApi21)) {
            return false;
        }
        return this.f6069a.equals(((AudioAttributesImplApi21) obj).f6069a);
    }

    public final int hashCode() {
        return this.f6069a.hashCode();
    }

    public final String toString() {
        return "AudioAttributesCompat: audioattributes=" + this.f6069a;
    }
}
