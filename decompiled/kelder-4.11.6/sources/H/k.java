package H;

import B.C0009c0;
import E2.C0120a;
import E2.C0123d;
import E2.z;
import F2.AbstractBinderC0125a;
import F2.AbstractC0129e;
import F2.AbstractC0133i;
import F2.C;
import F2.InterfaceC0134j;
import F2.Q;
import F2.w;
import U2.C0184d;
import W2.t;
import Y2.A0;
import Y2.B5;
import Y2.C0365a;
import Y2.C0401e;
import Y2.C0419g;
import Y2.C0425g5;
import Y2.C0446j;
import Y2.C0590z0;
import Y2.EnumC0595z5;
import Y2.M;
import Y2.P7;
import Y2.T7;
import android.app.Service;
import android.app.job.JobParameters;
import android.graphics.Typeface;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.util.Log;
import android.util.SparseArray;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.C0644a0;
import com.google.android.gms.measurement.internal.AppMeasurementDynamiteService;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import g3.A1;
import g3.AbstractC1386n;
import g3.BinderC1413w0;
import g3.C1359e;
import g3.C1366g0;
import g3.C1391o1;
import g3.C1396q0;
import g3.E0;
import g3.G;
import g3.InterfaceC1399r1;
import g3.InterfaceC1418y0;
import g3.J;
import g3.N1;
import g3.O;
import g3.Q1;
import g3.ServiceConnectionC1388n1;
import g3.T0;
import g3.T1;
import g3.V1;
import g3.X;
import io.flutter.Build;
import io.flutter.plugins.firebase.analytics.Constants;
import java.lang.ref.ReferenceQueue;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.RandomAccess;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import k3.AbstractC1497j;
import k3.C1495h;
import k3.C1498k;
import k3.C1501n;
import k3.C1502o;
import k3.C1504q;
import k3.InterfaceC1491d;
import k3.InterfaceC1493f;
import m.MenuC1570i;
import n.C1599f;
import n.C1605i;
import n.t0;
import u.o0;
import w0.InterfaceC1827l;

/* loaded from: classes.dex */
public final class k implements Runnable {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f1753S;

    /* renamed from: T, reason: collision with root package name */
    public final Object f1754T;

    /* renamed from: U, reason: collision with root package name */
    public final Object f1755U;

    public /* synthetic */ k(int i5, Object obj, Object obj2) {
        this.f1753S = i5;
        this.f1754T = obj;
        this.f1755U = obj2;
    }

    private final void a() {
        C1502o c1502o = (C1502o) this.f1755U;
        synchronized (c1502o.f10512U) {
            try {
                InterfaceC1493f interfaceC1493f = (InterfaceC1493f) c1502o.f10513V;
                if (interfaceC1493f != null) {
                    interfaceC1493f.onSuccess(((AbstractC1497j) this.f1754T).i());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        InterfaceC0134j interfaceC0134j;
        InterfaceC0134j q2;
        Set set;
        boolean z2;
        boolean contains;
        i1.n nVar;
        t0 t0Var;
        C1599f c1599f;
        long j = 0;
        switch (this.f1753S) {
            case 0:
                c cVar = (c) this.f1755U;
                try {
                    cVar.onSuccess(l.c((ListenableFuture) this.f1754T));
                    return;
                } catch (Error e6) {
                    e = e6;
                    cVar.q(e);
                    return;
                } catch (RuntimeException e7) {
                    e = e7;
                    cVar.q(e);
                    return;
                } catch (ExecutionException e8) {
                    Throwable cause = e8.getCause();
                    if (cause == null) {
                        cVar.q(e8);
                        return;
                    } else {
                        cVar.q(cause);
                        return;
                    }
                }
            case 1:
                B2.o oVar = (B2.o) this.f1754T;
                IBinder iBinder = (IBinder) this.f1755U;
                synchronized (oVar) {
                    if (iBinder == null) {
                        oVar.a("Null service connection");
                    } else {
                        try {
                            oVar.f361c = new C0009c0(iBinder);
                            oVar.f359a = 2;
                            ((ScheduledExecutorService) oVar.f364f.f375U).execute(new B2.m(oVar, r8));
                        } catch (RemoteException e9) {
                            oVar.a(e9.getMessage());
                        }
                    }
                }
                return;
            case 2:
                E2.p pVar = (E2.p) this.f1755U;
                E2.n nVar2 = (E2.n) ((C0123d) pVar.f1384f).j.get((C0120a) pVar.f1381c);
                if (nVar2 == null) {
                    return;
                }
                C2.b bVar = (C2.b) this.f1754T;
                if ((bVar.f807T == 0 ? 1 : 0) == 0) {
                    nVar2.o(bVar, null);
                    return;
                }
                pVar.f1379a = true;
                D2.c cVar2 = (D2.c) pVar.f1380b;
                if (cVar2.b()) {
                    if (!pVar.f1379a || (interfaceC0134j = (InterfaceC0134j) pVar.f1382d) == null) {
                        return;
                    }
                    ((AbstractC0129e) cVar2).l(interfaceC0134j, (Set) pVar.f1383e);
                    return;
                }
                try {
                    AbstractC0133i abstractC0133i = (AbstractC0133i) cVar2;
                    ((AbstractC0129e) cVar2).l(null, abstractC0133i.b() ? abstractC0133i.f1580z : Collections.EMPTY_SET);
                    return;
                } catch (SecurityException e10) {
                    Log.e("GoogleApiManager", "Failed to get service from broker. ", e10);
                    ((AbstractC0129e) cVar2).f("Failed to get service from broker.");
                    nVar2.o(new C2.b(10, null, null), null);
                    return;
                }
            case 3:
                z zVar = (z) this.f1755U;
                zVar.getClass();
                i3.g gVar = (i3.g) this.f1754T;
                C2.b bVar2 = gVar.f10008T;
                if (bVar2.f807T == 0) {
                    w wVar = gVar.f10009U;
                    C.h(wVar);
                    C2.b bVar3 = wVar.f1622U;
                    if (bVar3.f807T != 0) {
                        Log.wtf("SignInCoordinator", "Sign-in succeeded with resolve account failure: ".concat(String.valueOf(bVar3)), new Exception());
                        zVar.j.e(bVar3);
                        zVar.f1415i.e();
                        return;
                    }
                    E2.p pVar2 = zVar.j;
                    IBinder iBinder2 = wVar.f1621T;
                    if (iBinder2 == null) {
                        q2 = null;
                    } else {
                        int i5 = AbstractBinderC0125a.f1531d;
                        IInterface queryLocalInterface = iBinder2.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
                        q2 = queryLocalInterface instanceof InterfaceC0134j ? (InterfaceC0134j) queryLocalInterface : new Q(iBinder2, "com.google.android.gms.common.internal.IAccountAccessor", 1);
                    }
                    pVar2.getClass();
                    if (q2 == null || (set = zVar.f1413g) == null) {
                        Log.wtf("GoogleApiManager", "Received null response from onSignInSuccess", new Exception());
                        pVar2.e(new C2.b(4, null, null));
                    } else {
                        pVar2.f1382d = q2;
                        pVar2.f1383e = set;
                        if (pVar2.f1379a) {
                            ((AbstractC0129e) ((D2.c) pVar2.f1380b)).l(q2, set);
                        }
                    }
                } else {
                    zVar.j.e(bVar2);
                }
                zVar.f1415i.e();
                return;
            case 4:
                B4.a aVar = (B4.a) this.f1755U;
                int i6 = aVar.f388b;
                E2.k kVar = (E2.k) this.f1754T;
                if (i6 > 0) {
                    Bundle bundle = (Bundle) aVar.f390d;
                    kVar.b(bundle != null ? bundle.getBundle("ConnectionlessLifecycleHelper") : null);
                }
                if (aVar.f388b >= 2) {
                    kVar.f1355T = true;
                    kVar.d();
                }
                if (aVar.f388b >= 3) {
                    kVar.d();
                }
                if (aVar.f388b >= 4) {
                    kVar.c();
                    return;
                }
                return;
            case 5:
                ReferenceQueue referenceQueue = (ReferenceQueue) this.f1754T;
                while (!((Set) this.f1755U).isEmpty()) {
                    try {
                        K3.m mVar = (K3.m) referenceQueue.remove();
                        if (mVar.f2299a.remove(mVar)) {
                            mVar.clear();
                            mVar.f2300b.getClass();
                        }
                    } catch (InterruptedException unused) {
                    }
                }
                return;
            case 6:
                Q3.a aVar2 = (Q3.a) this.f1754T;
                C1498k c1498k = (C1498k) this.f1755U;
                int decrementAndGet = aVar2.f2279b.decrementAndGet();
                C.j(decrementAndGet >= 0);
                if (decrementAndGet == 0) {
                    synchronized (aVar2) {
                        Q3.a.f2947i = true;
                        aVar2.f2948d.zzc();
                    }
                    aVar2.f2280c.set(false);
                }
                W2.n.f3601S.clear();
                t.f3609a.clear();
                c1498k.b(null);
                return;
            case 7:
                T7 t7 = (T7) this.f1754T;
                HashMap hashMap = t7.j;
                B5 b52 = B5.AGGREGATED_ON_DEVICE_TEXT_DETECTION;
                C0446j c0446j = (C0446j) hashMap.get(b52);
                if (c0446j != null) {
                    C0365a c0365a = c0446j.f4741S;
                    if (c0365a == null) {
                        c0365a = new C0365a(c0446j, c0446j.f4753U);
                        c0446j.f4741S = c0365a;
                    }
                    Iterator it = c0365a.iterator();
                    while (it.hasNext()) {
                        Object next = it.next();
                        Object obj = (Collection) c0446j.f4753U.get(next);
                        if (obj == null) {
                            obj = new ArrayList(3);
                        }
                        List list = (List) obj;
                        ArrayList arrayList = new ArrayList(list instanceof RandomAccess ? new C0401e(c0446j, next, list, null) : new C0419g(c0446j, next, list, null));
                        Collections.sort(arrayList);
                        o0 o0Var = new o0();
                        Iterator it2 = arrayList.iterator();
                        long j6 = j;
                        while (it2.hasNext()) {
                            j6 = ((Long) it2.next()).longValue() + j6;
                        }
                        o0Var.f12063c = Long.valueOf((j6 / arrayList.size()) & Long.MAX_VALUE);
                        o0Var.f12061a = Long.valueOf(T7.a(arrayList, 100.0d) & Long.MAX_VALUE);
                        o0Var.f12066f = Long.valueOf(T7.a(arrayList, 75.0d) & Long.MAX_VALUE);
                        o0Var.f12065e = Long.valueOf(T7.a(arrayList, 50.0d) & Long.MAX_VALUE);
                        o0Var.f12064d = Long.valueOf(T7.a(arrayList, 25.0d) & Long.MAX_VALUE);
                        o0Var.f12062b = Long.valueOf(Long.MAX_VALUE & T7.a(arrayList, 0.0d));
                        C0425g5 c0425g5 = new C0425g5(o0Var);
                        int size = arrayList.size();
                        J3.c cVar3 = (J3.c) this.f1755U;
                        C0590z0 c0590z0 = (C0590z0) next;
                        o0 o0Var2 = new o0();
                        o0Var2.f12063c = ((Q3.a) cVar3.f2167T).f2951g.d() ? EnumC0595z5.TYPE_THICK : EnumC0595z5.TYPE_THIN;
                        M m6 = new M();
                        m6.f4530T = Integer.valueOf(size & Integer.MAX_VALUE);
                        m6.f4529S = c0590z0;
                        m6.f4531U = c0425g5;
                        o0Var2.f12066f = new A0(m6);
                        K3.n.f2301S.execute(new P7(t7, new B4.a(o0Var2, 0), b52, t7.c(), 0));
                        j = 0;
                    }
                    hashMap.remove(b52);
                    return;
                }
                return;
            case 8:
                InterfaceC1418y0 interfaceC1418y0 = (InterfaceC1418y0) this.f1754T;
                interfaceC1418y0.b();
                if (I3.a.k()) {
                    interfaceC1418y0.k().L(this);
                    return;
                }
                AbstractC1386n abstractC1386n = (AbstractC1386n) this.f1755U;
                z2 = abstractC1386n.f9661c != 0;
                abstractC1386n.f9661c = 0L;
                if (z2) {
                    abstractC1386n.a();
                    return;
                }
                return;
            case 9:
                BinderC1413w0 binderC1413w0 = (BinderC1413w0) this.f1755U;
                binderC1413w0.f9794c.V();
                C1359e c1359e = (C1359e) this.f1754T;
                Object a3 = c1359e.f9517U.a();
                N1 n12 = binderC1413w0.f9794c;
                if (a3 == null) {
                    n12.getClass();
                    String str = c1359e.f9515S;
                    C.h(str);
                    V1 Q4 = n12.Q(str);
                    if (Q4 != null) {
                        n12.a0(c1359e, Q4);
                        return;
                    }
                    return;
                }
                n12.getClass();
                String str2 = c1359e.f9515S;
                C.h(str2);
                V1 Q5 = n12.Q(str2);
                if (Q5 != null) {
                    n12.Z(c1359e, Q5);
                    return;
                }
                return;
            case 10:
                T0 t02 = (T0) this.f1755U;
                t02.C();
                t02.D();
                Bundle bundle2 = (Bundle) this.f1754T;
                String string = bundle2.getString(Constants.NAME);
                C.e(string);
                C1396q0 c1396q0 = (C1396q0) t02.f2277S;
                if (!c1396q0.a()) {
                    X x6 = c1396q0.f9713X;
                    C1396q0.i(x6);
                    x6.f9403f0.a("Conditional property not cleared since app measurement is disabled");
                    return;
                } else {
                    Q1 q12 = new Q1(0L, null, string, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING);
                    try {
                        T1 t12 = c1396q0.f9716a0;
                        C1396q0.g(t12);
                        bundle2.getString("app_id");
                        c1396q0.m().V(new C1359e(bundle2.getString("app_id"), FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING, q12, bundle2.getLong("creation_timestamp"), bundle2.getBoolean("active"), bundle2.getString("trigger_event_name"), null, bundle2.getLong("trigger_timeout"), null, bundle2.getLong("time_to_live"), t12.j0(bundle2.getString("expired_event_name"), bundle2.getBundle("expired_event_params"), FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING, bundle2.getLong("creation_timestamp"), 0L, true)));
                        return;
                    } catch (IllegalArgumentException unused2) {
                        return;
                    }
                }
            case 11:
                ((T0) this.f1755U).T((Boolean) this.f1754T, true);
                return;
            case 12:
                T0 t03 = ((AppMeasurementDynamiteService) this.f1755U).f8023c.f9720e0;
                C1396q0.h(t03);
                U.g gVar2 = (U.g) this.f1754T;
                t03.C();
                t03.D();
                E0 e02 = t03.f9310V;
                if (gVar2 != e02) {
                    C.k(e02 == null, "EventInterceptor already set.");
                }
                t03.f9310V = gVar2;
                return;
            case 13:
                T0 t04 = (T0) this.f1754T;
                t04.C();
                if (Build.VERSION.SDK_INT < 30) {
                    return;
                }
                C1366g0 c1366g0 = ((C1396q0) t04.f2277S).f9712W;
                C1396q0.g(c1366g0);
                SparseArray I5 = c1366g0.I();
                for (A1 a12 : (List) this.f1755U) {
                    int i7 = a12.f8980U;
                    contains = I5.contains(i7);
                    if (!contains || ((Long) I5.get(i7)).longValue() < a12.f8979T) {
                        t04.a0().add(a12);
                    }
                }
                t04.b0();
                return;
            case 14:
                C1396q0 c1396q02 = (C1396q0) ((T0) this.f1754T).f2277S;
                O q6 = c1396q02.q();
                String str3 = q6.f9264j0;
                String str4 = (String) this.f1755U;
                z2 = (str3 == null || str3.equals(str4)) ? false : true;
                q6.f9264j0 = str4;
                if (z2) {
                    c1396q02.q().H();
                    return;
                }
                return;
            case 15:
                ServiceConnectionC1388n1 serviceConnectionC1388n1 = (ServiceConnectionC1388n1) this.f1755U;
                synchronized (serviceConnectionC1388n1) {
                    try {
                        serviceConnectionC1388n1.f9666a = false;
                        C1391o1 c1391o1 = serviceConnectionC1388n1.f9668c;
                        if (!c1391o1.T()) {
                            X x7 = ((C1396q0) c1391o1.f2277S).f9713X;
                            C1396q0.i(x7);
                            x7.f9403f0.a("Connected to service");
                            J j7 = (J) this.f1754T;
                            c1391o1.C();
                            c1391o1.f9685V = j7;
                            c1391o1.P();
                            c1391o1.R();
                        }
                    } finally {
                    }
                }
                return;
            case 16:
                C1391o1 c1391o12 = ((ServiceConnectionC1388n1) this.f1755U).f9668c;
                c1391o12.f9685V = null;
                if (((C2.b) this.f1754T).f807T != 7777) {
                    c1391o12.R();
                    return;
                }
                if (c1391o12.f9688Y == null) {
                    c1391o12.f9688Y = Executors.newScheduledThreadPool(1);
                }
                c1391o12.f9688Y.schedule(new A3.a(17, this), ((Long) G.f9108Z.a(null)).longValue(), TimeUnit.MILLISECONDS);
                return;
            case 17:
                C0184d c0184d = (C0184d) this.f1754T;
                Log.v("FA", "[sgtm] AppMeasurementJobService processed last Scion upload request.");
                ((InterfaceC1399r1) ((Service) c0184d.f3142T)).c((JobParameters) this.f1755U);
                return;
            case IWLAN_VALUE:
                AbstractC1497j abstractC1497j = (AbstractC1497j) this.f1754T;
                if (((C1504q) abstractC1497j).f10517d) {
                    ((C1501n) this.f1755U).f10509V.r();
                    return;
                }
                try {
                    ((C1501n) this.f1755U).f10509V.o(((C1501n) this.f1755U).f10508U.g(abstractC1497j));
                    return;
                } catch (C1495h e11) {
                    if (e11.getCause() instanceof Exception) {
                        ((C1501n) this.f1755U).f10509V.q((Exception) e11.getCause());
                        return;
                    } else {
                        ((C1501n) this.f1755U).f10509V.q(e11);
                        return;
                    }
                } catch (Exception e12) {
                    ((C1501n) this.f1755U).f10509V.q(e12);
                    return;
                }
            case LTE_CA_VALUE:
                C1502o c1502o = (C1502o) this.f1755U;
                synchronized (c1502o.f10512U) {
                    ((InterfaceC1491d) c1502o.f10513V).onComplete((AbstractC1497j) this.f1754T);
                }
                return;
            case 20:
                a();
                return;
            case Build.API_LEVELS.API_21 /* 21 */:
                C1504q c1504q = (C1504q) this.f1754T;
                try {
                    c1504q.o(((Callable) this.f1755U).call());
                    return;
                } catch (Exception e13) {
                    c1504q.q(e13);
                    return;
                } catch (Throwable th) {
                    c1504q.q(new RuntimeException(th));
                    return;
                }
            case Build.API_LEVELS.API_22 /* 22 */:
                C1605i c1605i = (C1605i) this.f1755U;
                MenuC1570i menuC1570i = c1605i.f11143U;
                if (menuC1570i != null && (nVar = menuC1570i.f10788e) != null && (t0Var = ((ActionMenuView) nVar.f9994T).f5403o0) != null) {
                    Toolbar toolbar = t0Var.f11213a;
                    C1605i c1605i2 = toolbar.f5475S.f5402n0;
                    if (c1605i2 == null || (c1599f = c1605i2.f11158j0) == null || !c1599f.b()) {
                        Iterator it3 = toolbar.B0.f12356b.iterator();
                        while (it3.hasNext()) {
                            ((C0644a0) ((InterfaceC1827l) it3.next())).f5912a.t(menuC1570i);
                        }
                    }
                }
                ActionMenuView actionMenuView = c1605i.f11147Y;
                if (actionMenuView != null && actionMenuView.getWindowToken() != null) {
                    C1599f c1599f2 = (C1599f) this.f1754T;
                    if (!c1599f2.b()) {
                        if (c1599f2.f10836e != null) {
                            c1599f2.d(0, 0, false, false);
                        }
                    }
                    c1605i.f11158j0 = c1599f2;
                }
                c1605i.f11160l0 = null;
                return;
            default:
                Z3.b bVar4 = (Z3.b) ((i1.n) this.f1754T).f9994T;
                if (bVar4 != null) {
                    bVar4.c((Typeface) this.f1755U);
                    return;
                }
                return;
        }
    }

    public String toString() {
        switch (this.f1753S) {
            case 0:
                return k.class.getSimpleName() + "," + ((c) this.f1755U);
            default:
                return super.toString();
        }
    }

    public /* synthetic */ k(int i5, Object obj, Object obj2, boolean z2) {
        this.f1753S = i5;
        this.f1754T = obj2;
        this.f1755U = obj;
    }

    public /* synthetic */ k(T7 t7, J3.c cVar) {
        this.f1753S = 7;
        B5 b52 = B5.UNKNOWN_EVENT;
        this.f1754T = t7;
        this.f1755U = cVar;
    }

    public k(B4.a aVar, E2.k kVar) {
        this.f1753S = 4;
        this.f1754T = kVar;
        Objects.requireNonNull(aVar);
        this.f1755U = aVar;
    }

    public k(E2.p pVar, C2.b bVar) {
        this.f1753S = 2;
        this.f1754T = bVar;
        Objects.requireNonNull(pVar);
        this.f1755U = pVar;
    }

    public k(z zVar, i3.g gVar) {
        this.f1753S = 3;
        this.f1754T = gVar;
        Objects.requireNonNull(zVar);
        this.f1755U = zVar;
    }

    public k(AbstractC1386n abstractC1386n, InterfaceC1418y0 interfaceC1418y0) {
        this.f1753S = 8;
        this.f1754T = interfaceC1418y0;
        Objects.requireNonNull(abstractC1386n);
        this.f1755U = abstractC1386n;
    }

    public k(BinderC1413w0 binderC1413w0, C1359e c1359e) {
        this.f1753S = 9;
        this.f1754T = c1359e;
        Objects.requireNonNull(binderC1413w0);
        this.f1755U = binderC1413w0;
    }

    public k(T0 t02, Bundle bundle) {
        this.f1753S = 10;
        this.f1754T = bundle;
        Objects.requireNonNull(t02);
        this.f1755U = t02;
    }

    public k(T0 t02, Boolean bool) {
        this.f1753S = 11;
        this.f1754T = bool;
        Objects.requireNonNull(t02);
        this.f1755U = t02;
    }

    public k(ServiceConnectionC1388n1 serviceConnectionC1388n1, C2.b bVar) {
        this.f1753S = 16;
        this.f1754T = bVar;
        Objects.requireNonNull(serviceConnectionC1388n1);
        this.f1755U = serviceConnectionC1388n1;
    }

    public k(C1501n c1501n, AbstractC1497j abstractC1497j) {
        this.f1753S = 18;
        this.f1754T = abstractC1497j;
        Objects.requireNonNull(c1501n);
        this.f1755U = c1501n;
    }

    public k(C1502o c1502o, AbstractC1497j abstractC1497j) {
        this.f1753S = 19;
        this.f1754T = abstractC1497j;
        Objects.requireNonNull(c1502o);
        this.f1755U = c1502o;
    }

    public k(C1502o c1502o, AbstractC1497j abstractC1497j, byte b2) {
        this.f1753S = 20;
        this.f1754T = abstractC1497j;
        Objects.requireNonNull(c1502o);
        this.f1755U = c1502o;
    }
}
