package androidx.media;

import android.media.AudioAttributes;

/* JADX INFO: loaded from: classes.dex */
public class AudioAttributesImplApi21 implements AudioAttributesImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public AudioAttributes f15353a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f15354b;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final AudioAttributes.Builder f15355a;

        public a() {
            this.f15355a = new AudioAttributes.Builder();
        }

        public a(Object obj) {
            this.f15355a = new AudioAttributes.Builder((AudioAttributes) obj);
        }
    }

    public AudioAttributesImplApi21() {
        this.f15354b = -1;
    }

    public AudioAttributesImplApi21(AudioAttributes audioAttributes) {
        this(audioAttributes, -1);
    }

    public AudioAttributesImplApi21(AudioAttributes audioAttributes, int i10) {
        this.f15353a = audioAttributes;
        this.f15354b = i10;
    }

    @Override // androidx.media.AudioAttributesImpl
    public final Object a() {
        return this.f15353a;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof AudioAttributesImplApi21) {
            return this.f15353a.equals(((AudioAttributesImplApi21) obj).f15353a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f15353a.hashCode();
    }

    public final String toString() {
        return "AudioAttributesCompat: audioattributes=" + this.f15353a;
    }
}
