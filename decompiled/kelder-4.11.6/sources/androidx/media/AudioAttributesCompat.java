package androidx.media;

import android.util.SparseIntArray;
import g1.InterfaceC1345c;

/* loaded from: classes.dex */
public class AudioAttributesCompat implements InterfaceC1345c {

    /* renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f6205b = 0;

    /* renamed from: a, reason: collision with root package name */
    public AudioAttributesImpl f6206a;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sparseIntArray.put(5, 1);
        sparseIntArray.put(6, 2);
        sparseIntArray.put(7, 2);
        sparseIntArray.put(8, 1);
        sparseIntArray.put(9, 1);
        sparseIntArray.put(10, 1);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof AudioAttributesCompat)) {
            return false;
        }
        AudioAttributesCompat audioAttributesCompat = (AudioAttributesCompat) obj;
        AudioAttributesImpl audioAttributesImpl = this.f6206a;
        return audioAttributesImpl == null ? audioAttributesCompat.f6206a == null : audioAttributesImpl.equals(audioAttributesCompat.f6206a);
    }

    public final int hashCode() {
        return this.f6206a.hashCode();
    }

    public final String toString() {
        return this.f6206a.toString();
    }
}
