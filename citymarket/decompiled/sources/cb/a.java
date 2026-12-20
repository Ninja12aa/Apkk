package cb;

import aa.g;
import aa.k;
import kb.h;
import va.u;

/* loaded from: classes3.dex */
public final class a {

    /* renamed from: c, reason: collision with root package name */
    public static final C0105a f5889c = new C0105a(null);

    /* renamed from: a, reason: collision with root package name */
    private long f5890a;

    /* renamed from: b, reason: collision with root package name */
    private final h f5891b;

    /* renamed from: cb.a$a, reason: collision with other inner class name */
    public static final class C0105a {
        private C0105a() {
        }

        public /* synthetic */ C0105a(g gVar) {
            this();
        }
    }

    public a(h hVar) {
        k.f(hVar, "source");
        this.f5891b = hVar;
        this.f5890a = 262144;
    }

    public final u a() {
        u.a aVar = new u.a();
        while (true) {
            String b10 = b();
            if (b10.length() == 0) {
                return aVar.d();
            }
            aVar.b(b10);
        }
    }

    public final String b() {
        String S = this.f5891b.S(this.f5890a);
        this.f5890a -= S.length();
        return S;
    }
}
