package j$.util.stream;

import j$.util.C1207e;

/* loaded from: classes2.dex */
public final class N extends S implements A2 {

    /* renamed from: c, reason: collision with root package name */
    public static final L f10995c;

    /* renamed from: d, reason: collision with root package name */
    public static final L f10996d;

    @Override // j$.util.stream.D2, java.util.function.DoubleConsumer
    public final void accept(double d6) {
        n(Double.valueOf(d6));
    }

    @Override // java.util.function.Supplier
    public final Object get() {
        if (this.f11038a) {
            return new C1207e(((Double) this.f11039b).doubleValue());
        }
        return null;
    }

    static {
        EnumC1329v3 enumC1329v3 = EnumC1329v3.DOUBLE_VALUE;
        M m6 = new M(0);
        C1276l c1276l = new C1276l(6);
        C1207e c1207e = C1207e.f10881c;
        f10995c = new L(true, enumC1329v3, c1207e, m6, c1276l);
        f10996d = new L(false, enumC1329v3, c1207e, new M(0), new C1276l(6));
    }
}
