package j$.util.stream;

import java.util.function.LongConsumer;

/* loaded from: classes2.dex */
public final class g0 extends i0 implements j5 {

    /* renamed from: c, reason: collision with root package name */
    public static final c0 f12626c;

    /* renamed from: d, reason: collision with root package name */
    public static final c0 f12627d;

    public final /* synthetic */ LongConsumer andThen(LongConsumer longConsumer) {
        return j$.com.android.tools.r8.a.h(this, longConsumer);
    }

    @Override // j$.util.stream.i0, j$.util.stream.k5, java.util.function.LongConsumer
    public final void accept(long j6) {
        n(Long.valueOf(j6));
    }

    @Override // java.util.function.Supplier
    public final Object get() {
        if (this.f12650a) {
            return new j$.util.f0(((Long) this.f12651b).longValue());
        }
        return null;
    }

    static {
        a7 a7Var = a7.LONG_VALUE;
        e0 e0Var = new e0(2);
        e0 e0Var2 = new e0(3);
        j$.util.f0 f0Var = j$.util.f0.f12460c;
        f12626c = new c0(true, a7Var, f0Var, e0Var, e0Var2);
        f12627d = new c0(false, a7Var, f0Var, new e0(2), new e0(3));
    }
}
