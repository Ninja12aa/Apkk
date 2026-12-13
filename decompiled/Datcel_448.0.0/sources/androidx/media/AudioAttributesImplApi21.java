package androidx.media;

import android.media.AudioAttributes;

/* loaded from: classes.dex */
public class AudioAttributesImplApi21 implements AudioAttributesImpl {

    /* renamed from: a, reason: collision with root package name */
    public AudioAttributes f9132a;

    /* renamed from: b, reason: collision with root package name */
    public int f9133b = -1;

    public AudioAttributesImplApi21() {
    }

    @Override // androidx.media.AudioAttributesImpl
    public final int a() {
        int i9 = this.f9133b;
        return i9 != -1 ? i9 : AudioAttributesCompat.c(this.f9132a.getFlags(), this.f9132a.getUsage());
    }

    @Override // androidx.media.AudioAttributesImpl
    public final Object b() {
        return this.f9132a;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof AudioAttributesImplApi21) {
            return this.f9132a.equals(((AudioAttributesImplApi21) obj).f9132a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f9132a.hashCode();
    }

    public final String toString() {
        return "AudioAttributesCompat: audioattributes=" + this.f9132a;
    }

    public AudioAttributesImplApi21(AudioAttributes audioAttributes) {
        this.f9132a = audioAttributes;
    }
}
