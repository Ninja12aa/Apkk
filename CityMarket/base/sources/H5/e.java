package H5;

import java.util.Arrays;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.9.0 */
/* JADX INFO: loaded from: classes.dex */
public final class e extends b {
    public e() {
        super(4);
    }

    public e(int i10) {
        super(4);
    }

    public final void a(Object obj) {
        int i10;
        obj.getClass();
        int length = this.f2809a.length;
        int i11 = this.f2810b;
        int i12 = i11 + 1;
        if (i12 < 0) {
            throw new IllegalArgumentException("cannot store more than Integer.MAX_VALUE elements");
        }
        if (i12 <= length) {
            i10 = length;
        } else {
            i10 = (length >> 1) + length + 1;
            if (i10 < i12) {
                int iHighestOneBit = Integer.highestOneBit(i11);
                i10 = iHighestOneBit + iHighestOneBit;
            }
            if (i10 < 0) {
                i10 = Integer.MAX_VALUE;
            }
        }
        if (i10 > length || this.f2811c) {
            this.f2809a = Arrays.copyOf(this.f2809a, i10);
            this.f2811c = false;
        }
        Object[] objArr = this.f2809a;
        int i13 = this.f2810b;
        this.f2810b = i13 + 1;
        objArr[i13] = obj;
    }
}
