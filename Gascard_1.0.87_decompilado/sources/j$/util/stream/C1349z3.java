package j$.util.stream;

import java.util.function.LongConsumer;

/* renamed from: j$.util.stream.z3, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C1349z3 extends A3 implements LongConsumer {

    /* renamed from: c, reason: collision with root package name */
    public final long[] f11344c;

    public C1349z3(int i6) {
        this.f11344c = new long[i6];
    }

    @Override // j$.util.stream.A3
    public final void a(Object obj, long j) {
        LongConsumer longConsumer = (LongConsumer) obj;
        for (int i6 = 0; i6 < j; i6++) {
            longConsumer.accept(this.f11344c[i6]);
        }
    }

    @Override // java.util.function.LongConsumer
    public final void accept(long j) {
        long[] jArr = this.f11344c;
        int i6 = this.f10905b;
        this.f10905b = i6 + 1;
        jArr[i6] = j;
    }
}
