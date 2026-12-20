package x2;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import com.genexus.android.core.activities.ActivityHelper;
import com.genexus.android.core.controls.r1;
import java.util.ArrayList;
import java.util.Arrays;
import n5.p;
import x2.b;
import y3.x1;

/* loaded from: classes.dex */
public class d {

    /* renamed from: c, reason: collision with root package name */
    private static d f35906c;

    /* renamed from: d, reason: collision with root package name */
    private static final ArrayList f35907d = new ArrayList();

    /* renamed from: a, reason: collision with root package name */
    private final x2.b f35908a;

    /* renamed from: b, reason: collision with root package name */
    private i f35909b = null;

    class a extends p.a {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f35910b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ String[] f35911c;

        /* renamed from: d, reason: collision with root package name */
        final /* synthetic */ int[] f35912d;

        /* renamed from: e, reason: collision with root package name */
        final /* synthetic */ Activity f35913e;

        a(int i10, String[] strArr, int[] iArr, Activity activity) {
            this.f35910b = i10;
            this.f35911c = strArr;
            this.f35912d = iArr;
            this.f35913e = activity;
        }

        @Override // n5.p.a
        /* renamed from: j, reason: merged with bridge method [inline-methods] */
        public i d() {
            return d.this.f35908a.g(this.f35910b, this.f35911c, this.f35912d);
        }

        @Override // n5.p.a
        /* renamed from: k, reason: merged with bridge method [inline-methods] */
        public void h(i iVar) {
            if (iVar != i.SUCCESS_WAIT) {
                d.this.m(this.f35910b, -1, null, this.f35913e, true);
            }
        }
    }

    class b extends p.a {
        b() {
        }

        @Override // n5.p.a
        public void i() {
            d.this.f();
        }

        @Override // n5.p.a
        /* renamed from: j, reason: merged with bridge method [inline-methods] */
        public Void d() {
            d.this.f35908a.d();
            return null;
        }

        @Override // n5.p.a
        /* renamed from: k, reason: merged with bridge method [inline-methods] */
        public void h(Void r12) {
            d.this.e();
        }
    }

    public d(x2.b bVar) {
        this.f35908a = bVar;
        f0 H = H();
        if (H != null && !H.equals(bVar) && (!H.W() || H.h())) {
            ArrayList arrayList = f35907d;
            if (!arrayList.contains(H)) {
                arrayList.add(H);
            }
        }
        f35906c = this;
    }

    private void A(int i10, int i11, Intent intent, Activity activity, f0 f0Var) {
        u3.g0.f34465j.h("continueExecNextActionFromPendings", "continue from pendings action " + f0Var.p().getName());
        if (intent != null && f0Var.h()) {
            u3.g0.f34465j.b("continueExecNextActionFromPendings result" + intent.toString());
            this.f35909b = f0Var.f(i10, i11, intent);
        }
        f0Var.f35877d = activity;
        d dVar = new d(f0Var);
        S(dVar);
        dVar.C();
    }

    public static boolean B() {
        f0 H = H();
        if (H != null) {
            return H.h();
        }
        return false;
    }

    private void D(x2.b bVar, f0 f0Var, int i10, int i11, Intent intent, Activity activity) {
        if (bVar instanceof m) {
            m mVar = (m) bVar;
            if (mVar.V() && mVar.f35980r) {
                E(f0Var, i10, i11, intent, activity);
                return;
            }
            if (mVar.V()) {
                mVar.f35980r = true;
                mVar.f35982t = i10;
                mVar.f35983u = i11;
                mVar.f35981s = intent;
                mVar.f35984v = activity;
            }
        }
    }

    private void E(f0 f0Var, int i10, int i11, Intent intent, Activity activity) {
        u3.g0.f34465j.v("finishCurrentEventAndSetPreviousAsCurrent", "call next event after return ");
        f0Var.c0();
        boolean Z = f0Var.Z();
        if (f0Var.W() && !Z) {
            P(f0Var, !f0Var.U());
        }
        if (Z) {
            S(null);
            R();
            if (f0Var.a0()) {
                u3.g0.f34465j.b("finishing2 sub " + f0Var.p().getName());
            }
        }
        if (f0Var.U()) {
            return;
        }
        x(i10, i11, intent, activity);
    }

    private static void F(boolean z10, x2.b bVar, boolean z11) {
        if (f35906c == null && z10) {
            u3.g0.f34465j.c("ActionExecution , sCurrent = null, continueCurrent not called and continueFromPendings = true");
        }
        if (f35906c == null && !z10) {
            u3.g0.f34465j.d("ActionExecution , sCurrent = null, continueCurrent not called and continueFromPendings = false");
        }
        d dVar = f35906c;
        if (dVar == null && bVar != null) {
            u3.g0.f34465j.g("ActionExecution , sCurrent = null, and has actionToContinue. Put actionToContinue as sCurrent");
            f0 y10 = bVar.y();
            ArrayList arrayList = f35907d;
            if (arrayList.contains(y10)) {
                u3.g0.f34465j.g("ActionExecution , find actionToCancel in StackPending. Set as sCurrent");
                arrayList.remove(y10);
                S(new d(y10));
                return;
            }
            return;
        }
        if (dVar == null || !z11 || bVar == null) {
            return;
        }
        u3.g0.f34465j.g("ActionExecution , sCurrent  not null , and has actionToContinue with forceActionToContune. Put actionToContinue as sCurrent if possible");
        f0 H = H();
        f0 y11 = bVar.y();
        if (H != null && H.equals(y11)) {
            u3.g0.f34465j.b("ActionExecution, sCurrent currentComposite same action as actionToContinue. Do not change");
            return;
        }
        u3.g0.f34465j.g("ActionExecution , sCurrent replace with forceActionToContune, and has actionToContinue. Put actionToContinue as sCurrent");
        ArrayList arrayList2 = f35907d;
        if (arrayList2.contains(y11)) {
            u3.g0.f34465j.g("ActionExecution , find actionToCancel with forceActionToContune in StackPending. Set as sCurrent");
            arrayList2.remove(y11);
            S(new d(y11));
        }
    }

    private x2.b G() {
        return this.f35908a;
    }

    public static f0 H() {
        d dVar = f35906c;
        if (dVar != null) {
            return (f0) n5.d.a(f0.class, dVar.G());
        }
        return null;
    }

    private static f0 I(e3.a aVar) {
        int size = f35907d.size();
        if (size <= 0) {
            return null;
        }
        for (int i10 = size - 1; i10 >= 0; i10--) {
            f0 f0Var = (f0) f35907d.get(i10);
            if (f0Var.p() == aVar) {
                return f0Var;
            }
        }
        return null;
    }

    private static f0 J() {
        ArrayList arrayList = f35907d;
        if (arrayList.size() > 0) {
            return (f0) arrayList.get(arrayList.size() - 1);
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static boolean K(u0 u0Var) {
        c3.g a10 = u0Var.a();
        if (a10 != null) {
            if (ActivityHelper.j() == null) {
                return !a10.f();
            }
            if (u3.g0.f34456a.get().A().r(u0Var.getContext(), a10.d(), a10.b(), null) != x1.b.NOT_HANDLED) {
                return true;
            }
            x2.b bVar = (x2.b) u0Var;
            if (bVar.y().P() && !bVar.y().T()) {
                int i10 = 0;
                for (c3.e eVar : a10.c()) {
                    if (eVar.a() != c3.d.ERROR || u0Var.b() == null || u0Var.b().isFinishing() || u0Var.b().isDestroyed()) {
                        u3.g0.f34468m.c(u0Var.b(), eVar.b());
                    } else {
                        u3.g0.f34468m.b(u0Var.b(), eVar.b());
                    }
                    i10++;
                    if (i10 > 50) {
                        break;
                    }
                }
            }
        }
        return false;
    }

    private static void L(Context context, String str) {
        if (context == null || !u3.g0.f34473r.i(str)) {
            return;
        }
        u3.g0.f34468m.b(context, str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private boolean M(x2.b bVar) {
        if (!bVar.h()) {
            if (bVar instanceof u0) {
                K((u0) bVar);
            }
            if (bVar instanceof s) {
                L(bVar.getContext(), ((s) bVar).r());
            }
            if (bVar instanceof c0) {
                L(bVar.getContext(), ((c0) bVar).r());
            }
            if ((bVar instanceof m) && ((m) bVar).V() && (this.f35908a instanceof f0)) {
                return false;
            }
        }
        if (!bVar.A()) {
            return true;
        }
        S(null);
        return true;
    }

    public static boolean N(e3.a aVar, h1 h1Var, g gVar) {
        f0 H = H();
        if (H == null) {
            u3.g0.f34465j.b("isEventRunning current=null");
            return false;
        }
        if (H.a0()) {
            u3.g0.f34465j.b("isEventRunning. Event running is sub: " + H.p().getName());
            H = I(aVar);
            if (H == null) {
                u3.g0.f34465j.b("isEventRunning sub parent not found null");
                return false;
            }
            u3.g0.f34465j.b("isEventRunning. Event running sub parent: " + H.p().getName());
        }
        if (H.p() != aVar) {
            u3.g0.f34465j.b(String.format("isEventRunning. different Action %s %s", H.p().getName(), aVar.getName()));
            return false;
        }
        u3.g0.f34465j.b("isEventRunning. Event is already running: " + aVar.getName() + " .");
        if (H.Y()) {
            u3.g0.f34465j.b("isEventRunning. isEventRunning isEnded");
            return false;
        }
        if (H.getContext().e() != h1Var.e()) {
            u3.g0.f34465j.b("isEventRunning. different Activity");
            return false;
        }
        if (H.t() == gVar.b()) {
            return true;
        }
        if (H.t() == null || gVar.b() == null) {
            u3.g0.f34465j.b("isEventRunning. different Entity and null");
            return false;
        }
        if (H.t().D() == null || H.t().D().c() != null) {
            u3.g0.f34465j.b("isEventRunning. different grid/line Entity");
            return false;
        }
        u3.g0.f34465j.b("isEventRunning.  different Entity but parent null");
        return true;
    }

    public static boolean O(String str) {
        f0 H = H();
        u3.g0.f34465j.b("isEventRunning by name" + str);
        if (H == null) {
            return false;
        }
        u3.g0.f34465j.b("isEventRunning by name current " + H.p().getName());
        return H.p().getName().equalsIgnoreCase(str) && !H.Y();
    }

    private static void P(f0 f0Var, boolean z10) {
        u3.q qVar;
        String str;
        if (f0Var.p() != null) {
            qVar = u3.g0.f34465j;
            str = "onEndEvent  , " + f0Var.p().getName();
        } else {
            qVar = u3.g0.f34465j;
            str = "onEndEvent";
        }
        qVar.h("ActionExecution", str);
        f0Var.d0();
        r1.g(f0Var, z10);
        com.genexus.android.layout.u.n(f0Var.b(), "GX::RunningEvent");
        S(null);
        if (f0Var.O() != null) {
            f0Var.O().a(f0Var, z10);
        }
    }

    public static void Q(f0 f0Var, boolean z10) {
        x2.b N;
        if (f0Var.Z() && f35906c != null && (N = f0Var.N()) != null && (N instanceof m) && ((m) N).W()) {
            f35906c.w(f0Var, 20, -1, null, null, false);
        } else {
            P(f0Var, z10);
        }
    }

    private static void R() {
        ArrayList arrayList = f35907d;
        if (arrayList.size() > 0) {
            f0 f0Var = (f0) arrayList.get(arrayList.size() - 1);
            arrayList.remove(f0Var);
            u3.g0.f34465j.h("ActionExecution", "cleanCurrentOrLastPendingAction cancel action remove from pending ");
            f0Var.e0(true);
            P(f0Var, false);
        }
    }

    private static void S(d dVar) {
        f35906c = dVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e() {
        if (!this.f35908a.h()) {
            x2.b bVar = this.f35908a;
            if (bVar instanceof f0) {
                f0 f0Var = (f0) bVar;
                if (f0Var.N() == null || M(f0Var.N())) {
                    w(f0Var, 20, -1, null, null, false);
                    return;
                }
                x2.b N = f0Var.N();
                if (N instanceof m) {
                    m mVar = (m) N;
                    if (mVar.V()) {
                        D(N, f0Var, mVar.f35982t, mVar.f35983u, mVar.f35981s, mVar.f35984v);
                        return;
                    }
                    return;
                }
                return;
            }
        }
        M(this.f35908a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f() {
        Activity activity;
        x2.b bVar = this.f35908a;
        if (bVar instanceof f0) {
            f0 f0Var = (f0) bVar;
            x2.b Q = f0Var == null ? null : f0Var.Q();
            if (Q == null || (activity = f0Var.f35877d) == null) {
                return;
            }
            Q.f35877d = activity;
        }
    }

    public static void g(x2.b bVar) {
        if (f35906c == null && bVar != null) {
            u3.g0.f34465j.g("ActionExecution , sCurrent = null, and has actionToCancel. Put actionToCancel as sCurrent");
            f0 y10 = bVar.y();
            ArrayList arrayList = f35907d;
            if (arrayList.contains(y10)) {
                u3.g0.f34465j.g("ActionExecution , find actionToCancel in StackPending. Set as sCurrent");
                arrayList.remove(y10);
                S(new d(y10));
            }
        }
        if (f35906c != null) {
            i();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:31:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x004b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void h(int i10, int i11, Intent intent, Activity activity) {
        m mVar;
        i iVar;
        d dVar;
        f0 J;
        d dVar2;
        f0 H = H();
        if (H != null) {
            x2.b N = H.N();
            if (N instanceof m) {
                mVar = (m) N;
                if (mVar.V() && (dVar2 = f35906c) != null) {
                    dVar2.D(N, H, mVar.f35982t, mVar.f35983u, mVar.f35981s, mVar.f35984v);
                }
                iVar = i.SUCCESS_CONTINUE;
                dVar = f35906c;
                if (dVar == null) {
                    iVar = dVar.G().f(i10, i11, intent);
                    if (mVar != null && mVar.R() && (J = J()) != null) {
                        iVar = J.f(i10, i11, intent);
                    }
                } else {
                    u3.g0.f34465j.d("ActionExecution , sCurrent = null, action afterActivityResult not called");
                    f0 J2 = J();
                    if (J2 != null) {
                        iVar = J2.f(i10, i11, intent);
                    }
                }
                if (iVar == i.SUCCESS_WAIT) {
                    i();
                    if (H == null || (mVar != null && mVar.R())) {
                        R();
                        return;
                    }
                    return;
                }
                return;
            }
        }
        mVar = null;
        iVar = i.SUCCESS_CONTINUE;
        dVar = f35906c;
        if (dVar == null) {
        }
        if (iVar == i.SUCCESS_WAIT) {
        }
    }

    public static void i() {
        f0 H = H();
        if (H != null) {
            H.e0(true);
            P(H, false);
        }
    }

    public static void j(int i10, int i11, Intent intent, Activity activity) {
        u3.g0.f34465j.b("cleanLastPendingActionFromActivityResult");
        i iVar = i.SUCCESS_CONTINUE;
        f0 J = J();
        if (J != null) {
            iVar = J.f(i10, i11, intent);
        }
        if (iVar != i.SUCCESS_WAIT) {
            R();
        }
    }

    public static void k() {
        f35907d.clear();
    }

    private i l(int i10, int i11, Intent intent, Activity activity, boolean z10) {
        i f10 = this.f35908a.f(i10, i11, intent);
        if (f10 != i.SUCCESS_WAIT) {
            m(i10, i11, intent, activity, z10);
            i iVar = this.f35909b;
            i iVar2 = i.SUCCESS_CONTINUE_NO_REFRESH;
            if (iVar == iVar2) {
                f10 = iVar2;
            }
        }
        this.f35909b = null;
        return f10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m(int i10, int i11, Intent intent, Activity activity, boolean z10) {
        x2.b bVar = this.f35908a;
        if (!(bVar instanceof f0)) {
            if (f35907d.size() <= 0 || !z10) {
                return;
            }
            x(i10, i11, intent, activity);
            return;
        }
        f0 f0Var = (f0) bVar;
        if (f0Var.h()) {
            w(f0Var, i10, i11, intent, activity, z10);
            return;
        }
        this.f35908a.f35877d = activity;
        if (f0Var.N() != null) {
            D(f0Var.N(), f0Var, i10, i11, intent, activity);
        }
    }

    private static i n(int i10, int i11, Intent intent, Activity activity, boolean z10, x2.b bVar, boolean z11) {
        F(z10, bVar, z11);
        d dVar = f35906c;
        return dVar != null ? dVar.l(i10, i11, intent, activity, z10) : i.SUCCESS_CONTINUE;
    }

    public static i o(Activity activity, boolean z10, x2.b bVar) {
        return q(activity, z10, bVar, false);
    }

    public static i p(Activity activity, boolean z10, x2.b bVar, int i10) {
        return r(activity, z10, bVar, false, i10);
    }

    public static i q(Activity activity, boolean z10, x2.b bVar, boolean z11) {
        return r(activity, z10, bVar, z11, -1);
    }

    private static i r(Activity activity, boolean z10, x2.b bVar, boolean z11, int i10) {
        return n(20, i10, null, activity, z10, bVar, z11);
    }

    public static i s(Activity activity, int i10, int i11, Intent intent) {
        return n(i10, i11, intent, activity, true, null, false);
    }

    public static i t(Activity activity, int i10, int i11, Intent intent, boolean z10) {
        return n(i10, i11, intent, activity, z10, null, false);
    }

    public static i u(Activity activity, int i10, int i11, Intent intent) {
        d dVar = f35906c;
        if (dVar != null) {
            x2.b N = ((f0) dVar.G()).N();
            if (J().b().equals(N instanceof m ? ((m) N).b() : null)) {
                return n(i10, i11, intent, activity, true, null, false);
            }
        }
        h(i10, i11, intent, activity);
        return i.SUCCESS_CONTINUE;
    }

    public static void v(Activity activity, int i10, String[] strArr, int[] iArr, x2.b bVar) {
        F(true, bVar, false);
        d dVar = f35906c;
        if (dVar != null) {
            dVar.z(activity, i10, strArr, iArr);
            return;
        }
        u3.g0.f34465j.d("ActionExecution Received onRequestPermissionsResult (" + Arrays.toString(strArr) + "), but we didn't know what to continue!");
    }

    /* JADX WARN: Code restructure failed: missing block: B:44:0x00d1, code lost:
    
        if (r15 != null) goto L7;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v19, types: [x2.b] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void w(f0 f0Var, int i10, int i11, Intent intent, Activity activity, boolean z10) {
        boolean z11;
        d dVar;
        f0 f0Var2;
        if (!f0Var.W()) {
            dVar = new d(this.f35908a);
            S(dVar);
            if (activity != null) {
                f0Var2 = this.f35908a;
                f0Var2.f35877d = activity;
            }
            dVar.C();
            return;
        }
        boolean Z = f0Var.Z();
        if (!f0Var.U()) {
            if (Z) {
                S(null);
            } else {
                P(f0Var, !f0Var.U());
            }
        }
        if (Z) {
            if (f0Var.a0()) {
                u3.g0.f34465j.b("finishing sub " + f0Var.p().getName());
            }
            z11 = true;
        } else {
            z11 = z10;
        }
        if (!f0Var.U() && z11) {
            if (Z) {
                y(i10, i11, intent, activity, f0Var);
                return;
            } else {
                x(i10, i11, intent, activity);
                return;
            }
        }
        if (!f0Var.U() || !Z) {
            ArrayList arrayList = f35907d;
            if (!arrayList.contains(f0Var) || !f0Var.W() || Z || f0Var.U() || f0Var.h()) {
                return;
            }
            arrayList.remove(f0Var);
            return;
        }
        if (!g0.L(f0Var.p()) && !f0Var.a0()) {
            R();
            return;
        }
        ArrayList arrayList2 = f35907d;
        if (arrayList2.size() <= 0) {
            return;
        }
        f0 f0Var3 = (f0) arrayList2.get(arrayList2.size() - 1);
        arrayList2.remove(f0Var3);
        if (f0Var3.P()) {
            f0Var3.e0(true);
            w(f0Var3, i10, i11, intent, activity, true);
        } else {
            dVar = new d(f0Var3);
            S(dVar);
            f0Var2 = f0Var3;
        }
    }

    private void x(int i10, int i11, Intent intent, Activity activity) {
        ArrayList arrayList = f35907d;
        if (arrayList.size() > 0) {
            f0 f0Var = (f0) arrayList.get(arrayList.size() - 1);
            arrayList.remove(f0Var);
            A(i10, i11, intent, activity, f0Var);
        }
    }

    private void y(int i10, int i11, Intent intent, Activity activity, f0 f0Var) {
        f0 n10 = f0Var.n();
        if (n10 != null) {
            ArrayList arrayList = f35907d;
            if (arrayList.contains(n10)) {
                u3.g0.f34465j.g("ActionExecution, find actionToContinue in StackPending. " + n10.p().getName());
                if (arrayList.size() > 0) {
                    f0 f0Var2 = (f0) arrayList.get(arrayList.size() - 1);
                    if (!f0Var2.p().getName().equalsIgnoreCase(n10.p().getName())) {
                        u3.g0.f34465j.d("wrong event to continue from sub : " + f0Var.p().getName() + " to  " + f0Var2.p().getName() + " should be " + n10.p().getName());
                    }
                }
                arrayList.remove(n10);
                A(i10, i11, intent, activity, n10);
                return;
            }
        }
        x(i10, i11, intent, activity);
    }

    private void z(Activity activity, int i10, String[] strArr, int[] iArr) {
        n5.p.f(new a(i10, strArr, iArr, activity));
    }

    public void C() {
        if (this.f35908a.z() != b.c.MAIN_THREAD) {
            n5.p.f(new b());
            return;
        }
        f();
        this.f35908a.d();
        e();
    }
}
