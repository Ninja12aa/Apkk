package j$.util.stream;

import java.util.Arrays;

/* loaded from: classes2.dex */
public final class U2 extends Q2 {

    /* renamed from: c, reason: collision with root package name */
    public C1280l3 f11054c;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [j$.util.stream.l3] */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8 */
    @Override // j$.util.stream.AbstractC1343y2, j$.util.stream.D2
    public final void f(long j) {
        ?? r02;
        if (j >= 2147483639) {
            throw new IllegalArgumentException("Stream size exceeds max array size");
        }
        if (j <= 0) {
            r02 = new AbstractC1290n3();
        } else {
            r02 = new AbstractC1290n3((int) j);
        }
        this.f11054c = r02;
    }

    @Override // j$.util.stream.AbstractC1343y2, j$.util.stream.D2
    public final void end() {
        long[] jArr = (long[]) this.f11054c.e();
        Arrays.sort(jArr);
        this.f11336a.f(jArr.length);
        int i6 = 0;
        if (!this.f11025b) {
            int length = jArr.length;
            while (i6 < length) {
                this.f11336a.accept(jArr[i6]);
                i6++;
            }
        } else {
            int length2 = jArr.length;
            while (i6 < length2) {
                long j = jArr[i6];
                if (this.f11336a.h()) {
                    break;
                }
                this.f11336a.accept(j);
                i6++;
            }
        }
        this.f11336a.end();
    }

    @Override // j$.util.stream.C2, j$.util.stream.D2, java.util.function.LongConsumer
    public final void accept(long j) {
        this.f11054c.accept(j);
    }
}
