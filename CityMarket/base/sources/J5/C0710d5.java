package J5;

import java.util.Arrays;

/* JADX INFO: renamed from: J5.d5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:vision-common@@17.3.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C0710d5 extends A3 {
    public C0710d5() {
        super(4);
    }

    public final void a(String str) {
        str.getClass();
        int i10 = this.f3401b;
        int i11 = i10 + 1;
        Object[] objArr = this.f3400a;
        int length = objArr.length;
        if (length < i11) {
            int i12 = length + (length >> 1) + 1;
            if (i12 < i11) {
                int iHighestOneBit = Integer.highestOneBit(i10);
                i12 = iHighestOneBit + iHighestOneBit;
            }
            if (i12 < 0) {
                i12 = Integer.MAX_VALUE;
            }
            this.f3400a = Arrays.copyOf(objArr, i12);
            this.f3402c = false;
        } else if (this.f3402c) {
            this.f3400a = (Object[]) objArr.clone();
            this.f3402c = false;
        }
        Object[] objArr2 = this.f3400a;
        int i13 = this.f3401b;
        this.f3401b = i13 + 1;
        objArr2[i13] = str;
    }
}
