package A;

import B.A;
import B.C0024m;
import B.E;
import B.G;
import B.H0;
import B.RunnableC0035x;
import B.w0;
import B0.RunnableC0042e;
import G1.l;
import H.C0111y0;
import H.InterfaceC0078h0;
import H.InterfaceC0080i0;
import M1.K;
import M1.T;
import O2.O6;
import O3.AbstractServiceC0419g;
import O3.C0421i;
import U1.n;
import U1.o;
import U1.s;
import U1.x;
import U1.y;
import a0.k;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.os.Trace;
import android.text.TextUtils;
import android.view.View;
import b3.InterfaceC0734a;
import com.google.android.libraries.barhopper.RecognitionOptions;
import com.google.firebase.FirebaseCommonRegistrar;
import d3.InterfaceFutureC0908a;
import e2.EnumC0921c;
import g5.InterfaceC1009c;
import i2.C1046a;
import i2.C1047b;
import i2.InterfaceC1048c;
import i2.InterfaceC1049d;
import io.flutter.plugins.googlemaps.C0;
import io.flutter.plugins.googlemaps.C1097y;
import io.flutter.plugins.googlemaps.x0;
import io.sentry.C1141b;
import io.sentry.IScope;
import io.sentry.ITransaction;
import io.sentry.JsonObjectReader;
import io.sentry.L;
import io.sentry.PropagationContext;
import io.sentry.Scope;
import io.sentry.ScopeCallback;
import io.sentry.Sentry;
import io.sentry.SentryBaseEvent;
import io.sentry.SentryOptions;
import io.sentry.android.core.ActivityLifecycleIntegration;
import io.sentry.android.core.C1110e;
import io.sentry.android.core.E0;
import io.sentry.android.core.y0;
import io.sentry.flutter.SentryFlutterPlugin;
import io.sentry.protocol.SentryId;
import io.sentry.s1;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;
import l3.q;
import o0.C1492b;
import q2.C1567k;
import t5.p;
import t5.r;
import u.Z;
import u.f0;
import w3.C1870a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final /* synthetic */ class h implements k, InterfaceC0078h0, l, b3.d, InterfaceC0734a, w3.c, K, j2.b, i2.f, InterfaceC1009c, L, Scope.IWithTransaction, ScopeCallback, y0, Scope.IWithPropagationContext, K.a {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ int f18H;

    /* renamed from: L, reason: collision with root package name */
    public final /* synthetic */ Object f19L;

    /* renamed from: M, reason: collision with root package name */
    public final /* synthetic */ Object f20M;

    public /* synthetic */ h(P.c cVar, E e5) {
        this.f18H = 8;
        Map map = Collections.EMPTY_MAP;
        this.f19L = cVar;
        this.f20M = e5;
    }

    @Override // g5.InterfaceC1009c
    public void K(Object obj) {
        C0 c02 = (C0) this.f19L;
        String str = (String) this.f20M;
        if (obj instanceof List) {
            List list = (List) obj;
            if (list.size() > 1) {
                c02.b(new C1097y((String) list.get(0), (String) list.get(1), list.get(2)));
                return;
            } else if (list.get(0) == null) {
                c02.b(new C1097y("null-error", "Flutter api returned null value for non-null return value.", ""));
                return;
            } else {
                c02.a((x0) list.get(0));
                return;
            }
        }
        c02.b(O6.a(str));
    }

    @Override // io.sentry.android.core.y0
    public void a() {
        Activity activity;
        E0 e02 = (E0) this.f19L;
        WeakReference weakReference = (WeakReference) this.f20M;
        if (!Sentry.getCurrentScopes().getOptions().getFeedbackOptions().f8689x.isOnShakeEnabled() && (activity = (Activity) weakReference.get()) != null && !activity.isFinishing() && !activity.isDestroyed()) {
            activity.runOnUiThread(new y(e02, 12, activity));
        }
    }

    @Override // io.sentry.Scope.IWithPropagationContext
    public void accept(PropagationContext propagationContext) {
        IScope iScope = (IScope) this.f19L;
        SentryOptions sentryOptions = (SentryOptions) this.f20M;
        C1141b c1141b = propagationContext.f8649e;
        if (c1141b.f9789f) {
            PropagationContext propagationContext2 = iScope.getPropagationContext();
            SentryId replayId = iScope.getReplayId();
            c1141b.d("sentry-trace_id", propagationContext2.f8645a.toString());
            c1141b.d("sentry-public_key", sentryOptions.retrieveParsedDsn().f8501b);
            c1141b.d("sentry-release", sentryOptions.getRelease());
            c1141b.d("sentry-environment", sentryOptions.getEnvironment());
            if (!SentryId.EMPTY_ID.equals(replayId)) {
                c1141b.d("sentry-replay_id", replayId.toString());
            }
            c1141b.d("sentry-org_id", sentryOptions.getEffectiveOrgId());
            c1141b.d("sentry-transaction", null);
            if (c1141b.f9789f) {
                c1141b.f9786c = null;
            }
            c1141b.d("sentry-sampled", null);
            c1141b.f9789f = false;
        }
    }

    @Override // i2.f, K.a
    public Object apply(Object obj) {
        i2.h hVar = (i2.h) this.f19L;
        b2.i iVar = (b2.i) this.f20M;
        SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
        C1046a c1046a = hVar.f7731Q;
        ArrayList o6 = hVar.o(sQLiteDatabase, iVar, c1046a.f7716b);
        for (Y1.d dVar : Y1.d.values()) {
            if (dVar != iVar.f6208c) {
                int size = c1046a.f7716b - o6.size();
                if (size <= 0) {
                    break;
                }
                C1567k a6 = b2.i.a();
                a6.G(iVar.f6206a);
                if (dVar != null) {
                    a6.f12440Q = dVar;
                    a6.f12439M = iVar.f6207b;
                    o6.addAll(hVar.o(sQLiteDatabase, a6.g(), size));
                } else {
                    throw new NullPointerException("Null priority");
                }
            }
        }
        HashMap hashMap = new HashMap();
        StringBuilder sb = new StringBuilder("event_id IN (");
        for (int i6 = 0; i6 < o6.size(); i6++) {
            sb.append(((C1047b) o6.get(i6)).f7720a);
            if (i6 < o6.size() - 1) {
                sb.append(',');
            }
        }
        sb.append(')');
        Cursor query = sQLiteDatabase.query("event_metadata", new String[]{SentryBaseEvent.JsonKeys.EVENT_ID, "name", "value"}, sb.toString(), null, null, null, null);
        while (query.moveToNext()) {
            try {
                long j = query.getLong(0);
                Set set = (Set) hashMap.get(Long.valueOf(j));
                if (set == null) {
                    set = new HashSet();
                    hashMap.put(Long.valueOf(j), set);
                }
                set.add(new i2.g(query.getString(1), query.getString(2)));
            } catch (Throwable th) {
                query.close();
                throw th;
            }
        }
        query.close();
        ListIterator listIterator = o6.listIterator();
        while (listIterator.hasNext()) {
            C1047b c1047b = (C1047b) listIterator.next();
            long j6 = c1047b.f7720a;
            if (hashMap.containsKey(Long.valueOf(j6))) {
                f0 c6 = c1047b.f7722c.c();
                for (i2.g gVar : (Set) hashMap.get(Long.valueOf(j6))) {
                    c6.a(gVar.f7725a, gVar.f7726b);
                }
                listIterator.set(new C1047b(j6, c1047b.f7721b, c6.d()));
            }
        }
        return o6;
    }

    @Override // H.InterfaceC0078h0
    public void b(InterfaceC0080i0 interfaceC0080i0) {
        switch (this.f18H) {
            case 2:
                w0 w0Var = (w0) this.f19L;
                InterfaceC0078h0 interfaceC0078h0 = (InterfaceC0078h0) this.f20M;
                w0Var.getClass();
                interfaceC0078h0.b(w0Var);
                return;
            default:
                j jVar = (j) this.f19L;
                InterfaceC0078h0 interfaceC0078h02 = (InterfaceC0078h0) this.f20M;
                jVar.getClass();
                interfaceC0078h02.b(jVar);
                return;
        }
    }

    @Override // M1.K
    public void c(Bundle bundle) {
        o oVar = (o) this.f19L;
        s sVar = (s) this.f20M;
        G5.i.f("$request", sVar);
        n nVar = oVar.f4368M;
        if (nVar != null) {
            nVar.f2012c = null;
        }
        oVar.f4368M = null;
        j jVar = oVar.d().f4402X;
        if (jVar != null) {
            View view = ((x) jVar.f24L).f4417T0;
            if (view != null) {
                view.setVisibility(8);
            } else {
                G5.i.i("progressBar");
                throw null;
            }
        }
        if (bundle != null) {
            List stringArrayList = bundle.getStringArrayList("com.facebook.platform.extra.PERMISSIONS");
            if (stringArrayList == null) {
                stringArrayList = p.f13078H;
            }
            Set<String> set = sVar.f4374L;
            if (set == null) {
                set = r.f13080H;
            }
            String string = bundle.getString("com.facebook.platform.extra.ID_TOKEN");
            if (set.contains("openid") && (string == null || string.length() == 0)) {
                oVar.d().j();
                return;
            }
            if (stringArrayList.containsAll(set)) {
                String string2 = bundle.getString("com.facebook.platform.extra.USER_ID");
                if (string2 != null && string2.length() != 0) {
                    oVar.l(sVar, bundle);
                    return;
                }
                j jVar2 = oVar.d().f4402X;
                if (jVar2 != null) {
                    View view2 = ((x) jVar2.f24L).f4417T0;
                    if (view2 != null) {
                        view2.setVisibility(0);
                    } else {
                        G5.i.i("progressBar");
                        throw null;
                    }
                }
                String string3 = bundle.getString("com.facebook.platform.extra.ACCESS_TOKEN");
                if (string3 != null) {
                    T.p(new C1567k(bundle, oVar, sVar, 15), string3);
                    return;
                }
                throw new IllegalStateException("Required value was null.");
            }
            HashSet hashSet = new HashSet();
            for (String str : set) {
                if (!stringArrayList.contains(str)) {
                    hashSet.add(str);
                }
            }
            if (!hashSet.isEmpty()) {
                oVar.a("new_permissions", TextUtils.join(",", hashSet));
            }
            sVar.f4374L = hashSet;
        }
        oVar.d().j();
    }

    @Override // a0.k
    public Object d(a0.i iVar) {
        switch (this.f18H) {
            case 1:
                A a6 = (A) this.f19L;
                Context context = (Context) this.f20M;
                Executor executor = a6.f65d;
                executor.execute(new RunnableC0035x(a6, context, executor, 1, iVar, SystemClock.elapsedRealtime()));
                return "CameraX initInternal";
            case 3:
                H0 h0 = (H0) this.f19L;
                ((AtomicReference) this.f20M).set(iVar);
                return "SurfaceRequest-surface-recreation(" + h0.hashCode() + ")";
            case 8:
                P.c cVar = (P.c) this.f19L;
                E e5 = (E) this.f20M;
                Map map = Collections.EMPTY_MAP;
                cVar.b(new RunnableC0042e(cVar, e5, iVar), new E1.c(13));
                return "Init GlRenderer";
            case 10:
                Q.e eVar = (Q.e) this.f19L;
                E e6 = (E) this.f20M;
                Map map2 = Collections.EMPTY_MAP;
                eVar.b(new RunnableC0042e(eVar, e6, iVar), new E1.c(13));
                return "Init GlRenderer";
            default:
                Z z3 = (Z) this.f19L;
                z3.f13184b.execute(new RunnableC0042e(z3, iVar, (G) this.f20M, 17));
                return "startFocusAndMetering";
        }
    }

    @Override // j2.b
    public Object e() {
        switch (this.f18H) {
            case 14:
                L4.a aVar = (L4.a) this.f19L;
                Iterable iterable = (Iterable) this.f20M;
                i2.h hVar = (i2.h) ((InterfaceC1049d) aVar.f1919c);
                hVar.getClass();
                if (iterable.iterator().hasNext()) {
                    hVar.a().compileStatement("DELETE FROM events WHERE _id in " + i2.h.C(iterable)).execute();
                    return null;
                }
                return null;
            default:
                L4.a aVar2 = (L4.a) this.f19L;
                Iterator it = ((HashMap) this.f20M).entrySet().iterator();
                while (it.hasNext()) {
                    ((i2.h) ((InterfaceC1048c) aVar2.f1925i)).q(((Integer) r2.getValue()).intValue(), EnumC0921c.INVALID_PAYLOD, (String) ((Map.Entry) it.next()).getKey());
                }
                return null;
        }
    }

    @Override // G1.l
    public void f(File file) {
        H1.e eVar = (H1.e) this.f19L;
        H1.b bVar = (H1.b) this.f20M;
        G5.i.f("$slave", eVar);
        G5.i.f("file", file);
        eVar.f1406g = bVar;
        eVar.f1405f = file;
        Runnable runnable = eVar.f1407h;
        if (runnable != null) {
            runnable.run();
        }
    }

    @Override // io.sentry.L
    public Object g() {
        C0111y0 c0111y0 = (C0111y0) this.f19L;
        JsonObjectReader jsonObjectReader = (JsonObjectReader) this.f20M;
        c0111y0.getClass();
        double nextDouble = jsonObjectReader.nextDouble();
        int i6 = (int) nextDouble;
        if (i6 == nextDouble) {
            return Integer.valueOf(i6);
        }
        return Double.valueOf(nextDouble);
    }

    @Override // b3.d
    public void h(b3.i iVar) {
        ((AbstractServiceC0419g) this.f19L).a((Intent) this.f20M);
    }

    @Override // b3.InterfaceC0734a
    public Object i(b3.i iVar) {
        C0421i c0421i = (C0421i) this.f19L;
        String str = (String) this.f20M;
        synchronized (c0421i) {
            ((Y.f) c0421i.f3236b).remove(str);
        }
        return iVar;
    }

    @Override // w3.c
    public Object j(q qVar) {
        String valueOf;
        switch (this.f18H) {
            case 11:
                String str = (String) this.f19L;
                C1492b c1492b = (C1492b) this.f20M;
                Context context = (Context) qVar.a(Context.class);
                switch (c1492b.f12171H) {
                    case RecognitionOptions.DATA_MATRIX /* 16 */:
                        ApplicationInfo applicationInfo = context.getApplicationInfo();
                        if (applicationInfo != null) {
                            valueOf = String.valueOf(applicationInfo.targetSdkVersion);
                            break;
                        }
                        valueOf = "";
                        break;
                    case 17:
                        ApplicationInfo applicationInfo2 = context.getApplicationInfo();
                        if (applicationInfo2 != null) {
                            valueOf = String.valueOf(applicationInfo2.minSdkVersion);
                            break;
                        }
                        valueOf = "";
                        break;
                    case 18:
                        int i6 = Build.VERSION.SDK_INT;
                        if (context.getPackageManager().hasSystemFeature("android.hardware.type.television")) {
                            valueOf = "tv";
                            break;
                        } else if (context.getPackageManager().hasSystemFeature("android.hardware.type.watch")) {
                            valueOf = "watch";
                            break;
                        } else if (context.getPackageManager().hasSystemFeature("android.hardware.type.automotive")) {
                            valueOf = "auto";
                            break;
                        } else {
                            if (i6 >= 26 && context.getPackageManager().hasSystemFeature("android.hardware.type.embedded")) {
                                valueOf = "embedded";
                                break;
                            }
                            valueOf = "";
                            break;
                        }
                    default:
                        String installerPackageName = context.getPackageManager().getInstallerPackageName(context.getPackageName());
                        if (installerPackageName != null) {
                            valueOf = FirebaseCommonRegistrar.a(installerPackageName);
                            break;
                        }
                        valueOf = "";
                        break;
                }
                return new Q3.a(str, valueOf);
            default:
                String str2 = (String) this.f19L;
                C1870a c1870a = (C1870a) this.f20M;
                try {
                    Trace.beginSection(str2);
                    return c1870a.f13949f.j(qVar);
                } finally {
                    Trace.endSection();
                }
        }
    }

    public void k(C0024m c0024m) {
        P.c cVar = (P.c) this.f19L;
        H0 h0 = (H0) this.f20M;
        cVar.getClass();
        R.f fVar = R.f.DEFAULT;
        if (h0.f128c.a() && c0024m.f269d) {
            fVar = R.f.YUV;
        }
        P.e eVar = cVar.f3327a;
        R.i.d(eVar.f3339a, true);
        R.i.c(eVar.f3341c);
        if (eVar.f3349l != fVar) {
            eVar.f3349l = fVar;
            eVar.k(eVar.f3350m);
        }
    }

    @Override // io.sentry.ScopeCallback
    public void run(IScope iScope) {
        int i6 = this.f18H;
        Object obj = this.f20M;
        Object obj2 = this.f19L;
        switch (i6) {
            case 20:
                int i7 = ActivityLifecycleIntegration.f8825p0;
                iScope.withTransaction(new C1110e((ActivityLifecycleIntegration) obj2, iScope, (ITransaction) obj));
                return;
            case 23:
                iScope.withTransaction(new H.Z((io.sentry.android.core.internal.gestures.g) obj2, iScope, (ITransaction) obj, 8));
                return;
            default:
                SentryFlutterPlugin.Companion.b((String) obj2, obj, iScope);
                return;
        }
    }

    public /* synthetic */ h(Q.e eVar, E e5) {
        this.f18H = 10;
        Map map = Collections.EMPTY_MAP;
        this.f19L = eVar;
        this.f20M = e5;
    }

    public /* synthetic */ h(Object obj, int i6, Object obj2) {
        this.f18H = i6;
        this.f19L = obj;
        this.f20M = obj2;
    }

    @Override // io.sentry.Scope.IWithTransaction
    public void accept(ITransaction iTransaction) {
        int i6 = this.f18H;
        Object obj = this.f20M;
        Object obj2 = this.f19L;
        switch (i6) {
            case 19:
                s1 s1Var = (s1) obj2;
                IScope iScope = (IScope) obj;
                s1Var.getClass();
                if (iTransaction == s1Var) {
                    iScope.clearTransaction();
                    return;
                }
                return;
            case 20:
            default:
                IScope iScope2 = (IScope) obj;
                if (iTransaction == ((io.sentry.android.core.internal.gestures.g) obj2).f9176e) {
                    iScope2.clearTransaction();
                    return;
                }
                return;
            case 21:
                ITransaction iTransaction2 = (ITransaction) obj2;
                IScope iScope3 = (IScope) obj;
                int i7 = ActivityLifecycleIntegration.f8825p0;
                if (iTransaction == iTransaction2) {
                    iScope3.clearTransaction();
                    return;
                }
                return;
        }
    }

    @Override // i2.f, K.a
    public InterfaceFutureC0908a apply(Object obj) {
        u.T t6 = (u.T) this.f19L;
        B.E0 e02 = (B.E0) this.f20M;
        t6.b();
        e02.a();
        return t6.n();
    }
}
