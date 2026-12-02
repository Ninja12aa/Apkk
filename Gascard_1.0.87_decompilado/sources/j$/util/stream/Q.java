package j$.util.stream;

import j$.util.C1206d;

/* loaded from: classes2.dex */
public final class Q extends S {

    /* renamed from: c, reason: collision with root package name */
    public static final L f11021c;

    /* renamed from: d, reason: collision with root package name */
    public static final L f11022d;

    @Override // java.util.function.Supplier
    public final Object get() {
        if (this.f11038a) {
            return new C1206d(this.f11039b);
        }
        return null;
    }

    static {
        EnumC1329v3 enumC1329v3 = EnumC1329v3.REFERENCE;
        M m6 = new M(3);
        C1276l c1276l = new C1276l(9);
        C1206d c1206d = C1206d.f10879b;
        f11021c = new L(true, enumC1329v3, c1206d, m6, c1276l);
        f11022d = new L(false, enumC1329v3, c1206d, new M(3), new C1276l(9));
    }
}
