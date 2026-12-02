package j$.util.stream;

import j$.util.C1209g;

/* loaded from: classes2.dex */
public final class P extends S implements C2 {

    /* renamed from: c, reason: collision with root package name */
    public static final L f11014c;

    /* renamed from: d, reason: collision with root package name */
    public static final L f11015d;

    @Override // j$.util.stream.D2, java.util.function.LongConsumer
    public final void accept(long j) {
        n(Long.valueOf(j));
    }

    @Override // java.util.function.Supplier
    public final Object get() {
        if (this.f11038a) {
            return new C1209g(((Long) this.f11039b).longValue());
        }
        return null;
    }

    static {
        EnumC1329v3 enumC1329v3 = EnumC1329v3.LONG_VALUE;
        M m6 = new M(2);
        C1276l c1276l = new C1276l(8);
        C1209g c1209g = C1209g.f10887c;
        f11014c = new L(true, enumC1329v3, c1209g, m6, c1276l);
        f11015d = new L(false, enumC1329v3, c1209g, new M(2), new C1276l(8));
    }
}
