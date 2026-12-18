package j$.util.stream;

import j$.util.Optional;

/* loaded from: classes2.dex */
public final class h0 extends i0 {

    /* renamed from: c, reason: collision with root package name */
    public static final c0 f12634c;

    /* renamed from: d, reason: collision with root package name */
    public static final c0 f12635d;

    @Override // java.util.function.Supplier
    public final Object get() {
        if (this.f12647a) {
            return new Optional(this.f12648b);
        }
        return null;
    }

    static {
        a7 a7Var = a7.REFERENCE;
        e0 e0Var = new e0(4);
        e0 e0Var2 = new e0(5);
        Optional optional = Optional.f12362b;
        f12634c = new c0(true, a7Var, optional, e0Var, e0Var2);
        f12635d = new c0(false, a7Var, optional, new e0(4), new e0(5));
    }
}
