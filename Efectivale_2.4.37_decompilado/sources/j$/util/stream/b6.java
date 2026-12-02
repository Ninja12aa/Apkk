package j$.util.stream;

import java.util.Arrays;

/* loaded from: classes2.dex */
public final class b6 extends x5 {

    /* renamed from: c, reason: collision with root package name */
    public r6 f12556c;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [j$.util.stream.r6] */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8 */
    @Override // j$.util.stream.f5, j$.util.stream.k5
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
        this.f12556c = r02;
    }

    @Override // j$.util.stream.f5, j$.util.stream.k5
    public final void end() {
        long[] jArr = (long[]) this.f12556c.b();
        Arrays.sort(jArr);
        long length = jArr.length;
        k5 k5Var = this.f12622a;
        k5Var.c(length);
        int i6 = 0;
        if (!this.f12883b) {
            int length2 = jArr.length;
            while (i6 < length2) {
                k5Var.accept(jArr[i6]);
                i6++;
            }
        } else {
            int length3 = jArr.length;
            while (i6 < length3) {
                long j6 = jArr[i6];
                if (k5Var.e()) {
                    break;
                }
                k5Var.accept(j6);
                i6++;
            }
        }
        k5Var.end();
    }

    @Override // j$.util.stream.j5, j$.util.stream.k5, java.util.function.LongConsumer
    public final void accept(long j6) {
        this.f12556c.accept(j6);
    }
}
