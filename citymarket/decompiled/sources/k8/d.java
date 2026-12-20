package k8;

import aa.k;
import android.content.Context;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import k8.a;
import n9.u;
import z9.l;

/* loaded from: classes3.dex */
public class d {

    /* renamed from: a, reason: collision with root package name */
    private l f30181a;

    /* renamed from: b, reason: collision with root package name */
    private final l f30182b;

    /* renamed from: c, reason: collision with root package name */
    private e f30183c;

    /* renamed from: d, reason: collision with root package name */
    private final g f30184d;

    /* renamed from: e, reason: collision with root package name */
    private final i8.c f30185e;

    static final class a extends aa.l implements l {
        a() {
            super(1);
        }

        public final void a(int i10) {
            e eVar = new e(b.a(f.a(i10)), d.this.f30185e.j());
            if (!k.a(eVar, d.this.c())) {
                d.this.d(eVar);
                d.b(d.this).j(eVar);
            }
        }

        @Override // z9.l
        public /* bridge */ /* synthetic */ Object j(Object obj) {
            a(((Number) obj).intValue());
            return u.f31761a;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public d(Context context, i8.c cVar) {
        this(new g(context), cVar);
        k.g(context, "context");
        k.g(cVar, "device");
    }

    public static final /* synthetic */ l b(d dVar) {
        l lVar = dVar.f30181a;
        if (lVar == null) {
            k.s(ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        }
        return lVar;
    }

    public e c() {
        return this.f30183c;
    }

    public void d(e eVar) {
        k.g(eVar, "<set-?>");
        this.f30183c = eVar;
    }

    public void e(l lVar) {
        k.g(lVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.f30181a = lVar;
        this.f30184d.enable();
    }

    public void f() {
        this.f30184d.disable();
    }

    public d(g gVar, i8.c cVar) {
        k.g(gVar, "rotationListener");
        k.g(cVar, "device");
        this.f30184d = gVar;
        this.f30185e = cVar;
        a aVar = new a();
        this.f30182b = aVar;
        this.f30183c = new e(a.b.C0244a.f30179b, cVar.j());
        gVar.a(aVar);
    }
}
