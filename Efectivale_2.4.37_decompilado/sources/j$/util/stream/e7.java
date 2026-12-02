package j$.util.stream;

import java.util.function.LongConsumer;

/* loaded from: classes2.dex */
public final class e7 extends f7 implements LongConsumer {

    /* renamed from: c, reason: collision with root package name */
    public final long[] f12612c;

    public final /* synthetic */ LongConsumer andThen(LongConsumer longConsumer) {
        return j$.com.android.tools.r8.a.h(this, longConsumer);
    }

    public e7(int i6) {
        this.f12612c = new long[i6];
    }

    @Override // j$.util.stream.f7
    public final void a(Object obj, long j6) {
        LongConsumer longConsumer = (LongConsumer) obj;
        for (int i6 = 0; i6 < j6; i6++) {
            longConsumer.accept(this.f12612c[i6]);
        }
    }

    @Override // java.util.function.LongConsumer
    public final void accept(long j6) {
        int i6 = this.f12625b;
        this.f12625b = i6 + 1;
        this.f12612c[i6] = j6;
    }
}
