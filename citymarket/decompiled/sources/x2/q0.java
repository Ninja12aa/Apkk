package x2;

import android.app.Activity;
import android.content.Intent;
import e3.a;
import java.util.ArrayList;
import java.util.Iterator;
import x2.f0;

/* loaded from: classes.dex */
class q0 extends b {

    /* renamed from: h, reason: collision with root package name */
    private final boolean f36000h;

    /* renamed from: i, reason: collision with root package name */
    private final a.b f36001i;

    /* renamed from: j, reason: collision with root package name */
    private boolean f36002j;

    /* renamed from: k, reason: collision with root package name */
    private String f36003k;

    q0(h1 h1Var, e3.a aVar, g gVar, boolean z10) {
        super(h1Var, aVar, gVar);
        this.f36000h = z10;
        this.f36001i = aVar.Y0();
    }

    public static boolean N(e3.a aVar) {
        return "foreachline".equals(aVar.k("@statementName"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean P(g gVar, r3.f fVar, final com.genexus.android.core.controls.e1 e1Var) {
        if (gVar.a().isEmpty()) {
            return false;
        }
        gVar.a().remove(0);
        if (gVar.b() != null) {
            fVar.y(gVar.b());
            return true;
        }
        this.f36002j = false;
        u3.g0.f34458c.h(new Runnable() { // from class: x2.p0
            @Override // java.lang.Runnable
            public final void run() {
                com.genexus.android.core.controls.e1.this.d(false, null);
            }
        });
        return false;
    }

    @Override // x2.b, x2.u0
    public Activity b() {
        return super.b();
    }

    @Override // x2.b
    public boolean d() {
        final com.genexus.android.core.controls.e1 e1Var = (com.genexus.android.core.controls.e1) n5.d.a(com.genexus.android.core.controls.e1.class, i(this.f36001i.a()));
        if (e1Var == null) {
            String format = String.format("Grid '%s' not found on UI context.", this.f36001i.a());
            this.f36003k = format;
            u3.g0.f34465j.c(format);
            return false;
        }
        final r3.f data = e1Var.getData();
        ArrayList arrayList = new ArrayList();
        Iterator<E> it = data.iterator();
        while (it.hasNext()) {
            r3.b bVar = (r3.b) it.next();
            if (!this.f36001i.b() || bVar.S()) {
                arrayList.add(bVar);
            }
        }
        final g gVar = new g(arrayList);
        if (gVar.b() != null) {
            f0 c10 = e.c(getContext(), p(), gVar, this.f36000h);
            c10.h0(new f0.b() { // from class: x2.o0
                @Override // x2.f0.b
                public final boolean a() {
                    boolean P;
                    P = q0.this.P(gVar, data, e1Var);
                    return P;
                }
            });
            this.f36002j = true;
            data.y(gVar.b());
            new d(c10).C();
        }
        this.f36003k = "";
        return true;
    }

    @Override // x2.b
    public i f(int i10, int i11, Intent intent) {
        return i.SUCCESS_CONTINUE;
    }

    @Override // x2.b
    public boolean h() {
        return this.f36002j;
    }

    @Override // x2.b
    public String r() {
        return this.f36003k;
    }
}
