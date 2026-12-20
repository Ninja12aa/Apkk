package androidx.media;

import A1.d;
import android.util.SparseIntArray;

/* JADX INFO: loaded from: classes.dex */
public class AudioAttributesCompat implements d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f15350b = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public AudioAttributesImpl f15351a;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final AudioAttributesImplApi26.a f15352a;

        public a() {
            int i10 = AudioAttributesCompat.f15350b;
            this.f15352a = new AudioAttributesImplApi26.a();
        }

        public a(AudioAttributesCompat audioAttributesCompat) {
            int i10 = AudioAttributesCompat.f15350b;
            this.f15352a = new AudioAttributesImplApi26.a(audioAttributesCompat.f15351a.a());
        }
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sparseIntArray.put(5, 1);
        sparseIntArray.put(6, 2);
        sparseIntArray.put(7, 2);
        sparseIntArray.put(8, 1);
        sparseIntArray.put(9, 1);
        sparseIntArray.put(10, 1);
    }

    public AudioAttributesCompat() {
    }

    public AudioAttributesCompat(AudioAttributesImpl audioAttributesImpl) {
        this.f15351a = audioAttributesImpl;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof AudioAttributesCompat)) {
            return false;
        }
        AudioAttributesCompat audioAttributesCompat = (AudioAttributesCompat) obj;
        AudioAttributesImpl audioAttributesImpl = this.f15351a;
        if (audioAttributesImpl == null) {
            return audioAttributesCompat.f15351a == null;
        }
        return audioAttributesImpl.equals(audioAttributesCompat.f15351a);
    }

    public final int hashCode() {
        return this.f15351a.hashCode();
    }

    public final String toString() {
        return this.f15351a.toString();
    }
}
