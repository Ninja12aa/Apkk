package Q;

import B.G0;
import D.C0091l;
import D.O0;
import D.Q0;
import D.a1;
import X2.AbstractC0294o;
import java.util.Iterator;

/* loaded from: classes.dex */
public final /* synthetic */ class c implements O0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d f2890a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f2891b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f2892c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a1 f2893d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ C0091l f2894e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ C0091l f2895f;

    public /* synthetic */ c(d dVar, String str, String str2, a1 a1Var, C0091l c0091l, C0091l c0091l2) {
        this.f2890a = dVar;
        this.f2891b = str;
        this.f2892c = str2;
        this.f2893d = a1Var;
        this.f2894e = c0091l;
        this.f2895f = c0091l2;
    }

    @Override // D.O0
    public final void a(Q0 q0) {
        d dVar = this.f2890a;
        if (dVar.d() == null) {
            return;
        }
        dVar.E();
        dVar.D(dVar.F(this.f2891b, this.f2892c, this.f2893d, this.f2894e, this.f2895f));
        dVar.p();
        g gVar = dVar.f2898p;
        gVar.getClass();
        AbstractC0294o.a();
        Iterator it = gVar.f2914S.iterator();
        while (it.hasNext()) {
            gVar.o((G0) it.next());
        }
    }
}
