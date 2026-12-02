package j$.util.stream;

import java.util.Arrays;

/* loaded from: classes2.dex */
public final class T2 extends P2 {

    /* renamed from: c, reason: collision with root package name */
    public C1270j3 f11050c;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [j$.util.stream.j3] */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8 */
    @Override // j$.util.stream.AbstractC1338x2, j$.util.stream.D2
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
        this.f11050c = r02;
    }

    @Override // j$.util.stream.AbstractC1338x2, j$.util.stream.D2
    public final void end() {
        int[] iArr = (int[]) this.f11050c.e();
        Arrays.sort(iArr);
        this.f11327a.f(iArr.length);
        int i6 = 0;
        if (!this.f11020b) {
            int length = iArr.length;
            while (i6 < length) {
                this.f11327a.accept(iArr[i6]);
                i6++;
            }
        } else {
            int length2 = iArr.length;
            while (i6 < length2) {
                int i7 = iArr[i6];
                if (this.f11327a.h()) {
                    break;
                }
                this.f11327a.accept(i7);
                i6++;
            }
        }
        this.f11327a.end();
    }

    @Override // j$.util.stream.B2, j$.util.stream.D2, java.util.function.IntConsumer
    public final void accept(int i6) {
        this.f11050c.accept(i6);
    }
}
