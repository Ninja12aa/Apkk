package j$.util.stream;

import java.util.function.IntConsumer;

/* loaded from: classes2.dex */
public final class f0 extends i0 implements i5 {

    /* renamed from: c, reason: collision with root package name */
    public static final c0 f12616c;

    /* renamed from: d, reason: collision with root package name */
    public static final c0 f12617d;

    public final /* synthetic */ IntConsumer andThen(IntConsumer intConsumer) {
        return j$.com.android.tools.r8.a.g(this, intConsumer);
    }

    @Override // j$.util.stream.i0, j$.util.stream.k5
    public final void accept(int i6) {
        n(Integer.valueOf(i6));
    }

    @Override // java.util.function.Supplier
    public final Object get() {
        if (this.f12650a) {
            return new j$.util.e0(((Integer) this.f12651b).intValue());
        }
        return null;
    }

    static {
        a7 a7Var = a7.INT_VALUE;
        e0 e0Var = new e0(0);
        e0 e0Var2 = new e0(1);
        j$.util.e0 e0Var3 = j$.util.e0.f12453c;
        f12616c = new c0(true, a7Var, e0Var3, e0Var, e0Var2);
        f12617d = new c0(false, a7Var, e0Var3, new e0(0), new e0(1));
    }
}
