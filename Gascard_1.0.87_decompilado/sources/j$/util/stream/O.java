package j$.util.stream;

import j$.util.C1208f;

/* loaded from: classes2.dex */
public final class O extends S implements B2 {

    /* renamed from: c, reason: collision with root package name */
    public static final L f11009c;

    /* renamed from: d, reason: collision with root package name */
    public static final L f11010d;

    @Override // j$.util.stream.D2, java.util.function.IntConsumer
    public final void accept(int i6) {
        n(Integer.valueOf(i6));
    }

    @Override // java.util.function.Supplier
    public final Object get() {
        if (this.f11038a) {
            return new C1208f(((Integer) this.f11039b).intValue());
        }
        return null;
    }

    static {
        EnumC1329v3 enumC1329v3 = EnumC1329v3.INT_VALUE;
        M m6 = new M(1);
        C1276l c1276l = new C1276l(7);
        C1208f c1208f = C1208f.f10884c;
        f11009c = new L(true, enumC1329v3, c1208f, m6, c1276l);
        f11010d = new L(false, enumC1329v3, c1208f, new M(1), new C1276l(7));
    }
}
