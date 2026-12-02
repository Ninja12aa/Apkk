package j$.util.stream;

import java.util.Arrays;

/* loaded from: classes2.dex */
public final class a6 extends w5 {

    /* renamed from: c, reason: collision with root package name */
    public p6 f12549c;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [j$.util.stream.p6] */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8 */
    @Override // j$.util.stream.e5, j$.util.stream.k5
    public final void c(long j6) {
        ?? r02;
        if (j6 >= 2147483639) {
            throw new IllegalArgumentException("Stream size exceeds max array size");
        }
        if (j6 <= 0) {
            r02 = new t6();
        } else {
            r02 = new t6((int) j6);
        }
        this.f12549c = r02;
    }

    @Override // j$.util.stream.e5, j$.util.stream.k5
    public final void end() {
        int[] iArr = (int[]) this.f12549c.b();
        Arrays.sort(iArr);
        long length = iArr.length;
        k5 k5Var = this.f12610a;
        k5Var.c(length);
        int i6 = 0;
        if (!this.f12871b) {
            int length2 = iArr.length;
            while (i6 < length2) {
                k5Var.accept(iArr[i6]);
                i6++;
            }
        } else {
            int length3 = iArr.length;
            while (i6 < length3) {
                int i7 = iArr[i6];
                if (k5Var.e()) {
                    break;
                }
                k5Var.accept(i7);
                i6++;
            }
        }
        k5Var.end();
    }

    @Override // j$.util.stream.i5, j$.util.stream.k5
    public final void accept(int i6) {
        this.f12549c.accept(i6);
    }
}
