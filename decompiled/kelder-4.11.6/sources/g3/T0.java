package g3;

import U2.C0184d;
import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.text.TextUtils;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.messaging.Constants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.PriorityQueue;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class T0 extends I {

    /* renamed from: U, reason: collision with root package name */
    public Q0 f9309U;

    /* renamed from: V, reason: collision with root package name */
    public E0 f9310V;

    /* renamed from: W, reason: collision with root package name */
    public final CopyOnWriteArraySet f9311W;

    /* renamed from: X, reason: collision with root package name */
    public boolean f9312X;

    /* renamed from: Y, reason: collision with root package name */
    public final AtomicReference f9313Y;

    /* renamed from: Z, reason: collision with root package name */
    public final Object f9314Z;

    /* renamed from: a0, reason: collision with root package name */
    public boolean f9315a0;

    /* renamed from: b0, reason: collision with root package name */
    public int f9316b0;

    /* renamed from: c0, reason: collision with root package name */
    public I0 f9317c0;

    /* renamed from: d0, reason: collision with root package name */
    public I0 f9318d0;

    /* renamed from: e0, reason: collision with root package name */
    public PriorityQueue f9319e0;

    /* renamed from: f0, reason: collision with root package name */
    public C0 f9320f0;

    /* renamed from: g0, reason: collision with root package name */
    public final AtomicLong f9321g0;

    /* renamed from: h0, reason: collision with root package name */
    public long f9322h0;

    /* renamed from: i0, reason: collision with root package name */
    public final C1369h0 f9323i0;

    /* renamed from: j0, reason: collision with root package name */
    public boolean f9324j0;

    /* renamed from: k0, reason: collision with root package name */
    public I0 f9325k0;

    /* renamed from: l0, reason: collision with root package name */
    public S0 f9326l0;
    public I0 m0;

    /* renamed from: n0, reason: collision with root package name */
    public final C0184d f9327n0;

    public T0(C1396q0 c1396q0) {
        super(c1396q0);
        this.f9311W = new CopyOnWriteArraySet();
        this.f9314Z = new Object();
        this.f9315a0 = false;
        this.f9316b0 = 1;
        this.f9324j0 = true;
        this.f9327n0 = new C0184d(this);
        this.f9313Y = new AtomicReference();
        this.f9320f0 = C0.f9016c;
        this.f9322h0 = -1L;
        this.f9321g0 = new AtomicLong(0L);
        this.f9323i0 = new C1369h0(c1396q0, 3);
    }

    @Override // g3.I
    public final boolean F() {
        return false;
    }

    public final void G(String str, String str2, Bundle bundle) {
        long j;
        C1396q0 c1396q0 = (C1396q0) this.f2277S;
        c1396q0.f9718c0.getClass();
        long currentTimeMillis = System.currentTimeMillis();
        if (c1396q0.f9711V.N(null, G.f9124e1)) {
            c1396q0.f9718c0.getClass();
            j = SystemClock.elapsedRealtime();
        } else {
            j = 0;
        }
        H(str, str2, bundle, true, true, currentTimeMillis, j);
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x006c, code lost:
    
        if (r6 > 500) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00a3, code lost:
    
        if (r7 > 500) goto L36;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void H(java.lang.String r19, java.lang.String r20, android.os.Bundle r21, boolean r22, boolean r23, long r24, long r26) {
        /*
            Method dump skipped, instructions count: 521
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: g3.T0.H(java.lang.String, java.lang.String, android.os.Bundle, boolean, boolean, long, long):void");
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.SSAVar.getPhiList()" because "resultVar" is null
        	at jadx.core.dex.visitors.InitCodeVariables.collectConnectedVars(InitCodeVariables.java:119)
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVar(InitCodeVariables.java:82)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVar(InitCodeVariables.java:74)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVars(InitCodeVariables.java:48)
        	at jadx.core.dex.visitors.InitCodeVariables.visit(InitCodeVariables.java:29)
        */
    public final void I() {
        /*
            Method dump skipped, instructions count: 1414
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: g3.T0.I():void");
    }

    public final void J(String str, String str2, Bundle bundle) {
        long j;
        C();
        C1396q0 c1396q0 = (C1396q0) this.f2277S;
        c1396q0.f9718c0.getClass();
        long currentTimeMillis = System.currentTimeMillis();
        if (c1396q0.f9711V.N(null, G.f9124e1)) {
            c1396q0.f9718c0.getClass();
            j = SystemClock.elapsedRealtime();
        } else {
            j = 0;
        }
        K(str, str2, bundle, currentTimeMillis, j);
    }

    public final void K(String str, String str2, Bundle bundle, long j, long j6) {
        C();
        boolean z2 = true;
        if (this.f9310V != null && !T1.g0(str2)) {
            z2 = false;
        }
        L(str, str2, j, j6, bundle, true, z2, true);
    }

    public final void L(String str, String str2, long j, long j6, Bundle bundle, boolean z2, boolean z6, boolean z7) {
        T0 t02;
        L2.c cVar;
        C0184d c0184d;
        boolean z8;
        X x6;
        boolean z9;
        long j7;
        boolean a3;
        String str3;
        String str4;
        X x7;
        int i5;
        long j8;
        boolean J5;
        ArrayList arrayList;
        Bundle[] bundleArr;
        String str5 = str;
        F2.C.e(str5);
        F2.C.h(bundle);
        C();
        D();
        C1396q0 c1396q0 = (C1396q0) this.f2277S;
        boolean a6 = c1396q0.a();
        X x8 = c1396q0.f9713X;
        if (!a6) {
            C1396q0.i(x8);
            x8.f9402e0.a("Event not sent since app measurement is disabled");
            return;
        }
        List list = c1396q0.q().f9257c0;
        if (list != null && !list.contains(str2)) {
            C1396q0.i(x8);
            x8.f9402e0.c(str2, "Dropping non-safelisted event. event name, origin", str5);
            return;
        }
        if (!this.f9312X) {
            this.f9312X = true;
            try {
                boolean z10 = c1396q0.f9709T;
                Context context = c1396q0.f9708S;
                try {
                    (!z10 ? Class.forName("com.google.android.gms.tagmanager.TagManagerService", true, context.getClassLoader()) : Class.forName("com.google.android.gms.tagmanager.TagManagerService")).getDeclaredMethod("initialize", Context.class).invoke(null, context);
                } catch (Exception e6) {
                    C1396q0.i(x8);
                    x8.f9398a0.b(e6, "Failed to invoke Tag Manager's initialize() method");
                }
            } catch (ClassNotFoundException unused) {
                C1396q0.i(x8);
                x8.f9401d0.a("Tag Manager is not found and thus will not be used");
            }
        }
        F f6 = G.f9109Z0;
        C1365g c1365g = c1396q0.f9711V;
        boolean N5 = c1365g.N(null, f6);
        L2.c cVar2 = c1396q0.f9718c0;
        if (!N5 && Constants.ScionAnalytics.EVENT_FIREBASE_CAMPAIGN.equals(str2) && bundle.containsKey("gclid")) {
            String string = bundle.getString("gclid");
            cVar2.getClass();
            cVar = cVar2;
            N(System.currentTimeMillis(), string, "auto", "_lgclid");
            t02 = this;
        } else {
            t02 = this;
            cVar = cVar2;
        }
        T1 t12 = c1396q0.f9716a0;
        C1366g0 c1366g0 = c1396q0.f9712W;
        if (z2 && !T1.f9329b0[0].equals(str2)) {
            C1396q0.g(t12);
            C1396q0.g(c1366g0);
            t12.P(bundle, c1366g0.q0.x());
        }
        C0184d c0184d2 = t02.f9327n0;
        S s6 = c1396q0.f9717b0;
        if (z7 || "_iap".equals(str2)) {
            c0184d = c0184d2;
        } else {
            C1396q0.g(t12);
            int i6 = 2;
            if (t12.F0("event", str2)) {
                c0184d = c0184d2;
                if (!t12.H0("event", D0.f9032a, ((C1396q0) t12.f2277S).f9711V.N(null, G.f9127f1) ? D0.f9034c : D0.f9033b, str2)) {
                    i6 = 13;
                } else if (t12.I0(40, "event", str2)) {
                    i6 = 0;
                }
            } else {
                c0184d = c0184d2;
            }
            if (i6 != 0) {
                C1396q0.i(x8);
                x8.f9397Z.b(s6.a(str2), "Invalid public event name. Event will not be logged (FE)");
                C1396q0.g(t12);
                T1.U(c0184d, null, i6, "_ev", T1.J(40, str2, true), str2 != null ? str2.length() : 0);
                return;
            }
        }
        C1361e1 c1361e1 = c1396q0.f9719d0;
        C1396q0.h(c1361e1);
        C1352b1 G5 = c1361e1.G(false);
        if (G5 != null && !bundle.containsKey("_sc")) {
            G5.f9448d = true;
        }
        T1.y0(G5, bundle, z2 && !z7);
        boolean equals = "am".equals(str5);
        boolean g02 = T1.g0(str2);
        if (!z2 || t02.f9310V == null || g02) {
            z8 = equals;
        } else {
            if (!equals) {
                C1396q0.i(x8);
                x8.f9402e0.c(s6.a(str2), "Passing event to registered event handler (FE)", s6.e(bundle));
                F2.C.h(t02.f9310V);
                ((U.g) t02.f9310V).j(str5, str2, bundle, j);
                return;
            }
            z8 = true;
        }
        if (c1396q0.d()) {
            C1396q0.g(t12);
            int J02 = t12.J0(str2);
            if (J02 != 0) {
                C1396q0.i(x8);
                x8.f9397Z.b(s6.a(str2), "Invalid event name. Event will not be logged (FE)");
                String J6 = T1.J(40, str2, true);
                int length = str2 != null ? str2.length() : 0;
                C1396q0.g(t12);
                T1.U(c0184d, null, J02, "_ev", J6, length);
                return;
            }
            Bundle M5 = t12.M(str2, bundle, L2.d.g("_o", "_sn", "_sc", "_si"), z7);
            F2.C.h(M5);
            C1396q0.h(c1361e1);
            C1352b1 G6 = c1361e1.G(false);
            C1414w1 c1414w1 = c1396q0.f9715Z;
            if (G6 == null || !io.flutter.plugins.firebase.crashlytics.Constants.FIREBASE_APPLICATION_EXCEPTION.equals(str2)) {
                x6 = x8;
                z9 = z8;
                j7 = 0;
            } else {
                C1396q0.h(c1414w1);
                C1411v1 c1411v1 = c1414w1.f9800X;
                ((C1396q0) c1411v1.f9793d.f2277S).f9718c0.getClass();
                j7 = 0;
                long elapsedRealtime = SystemClock.elapsedRealtime();
                x6 = x8;
                z9 = z8;
                long j9 = elapsedRealtime - c1411v1.f9791b;
                c1411v1.f9791b = elapsedRealtime;
                if (j9 > 0) {
                    t12.o0(M5, j9);
                }
            }
            boolean equals2 = "auto".equals(str5);
            C1396q0 c1396q02 = (C1396q0) t12.f2277S;
            if (!equals2 && "_ssr".equals(str2)) {
                String string2 = M5.getString("_ffr");
                int i7 = L2.e.f2344a;
                if (string2 == null || string2.trim().isEmpty()) {
                    string2 = null;
                } else if (string2 != null) {
                    string2 = string2.trim();
                }
                C1366g0 c1366g02 = c1396q02.f9712W;
                C1396q0.g(c1366g02);
                if (Objects.equals(string2, c1366g02.f9576n0.e())) {
                    X x9 = c1396q02.f9713X;
                    C1396q0.i(x9);
                    x9.f9402e0.a("Not logging duplicate session_start_with_rollout event");
                    return;
                } else {
                    C1366g0 c1366g03 = c1396q02.f9712W;
                    C1396q0.g(c1366g03);
                    c1366g03.f9576n0.f(string2);
                }
            } else if (io.flutter.plugins.firebase.crashlytics.Constants.FIREBASE_APPLICATION_EXCEPTION.equals(str2)) {
                C1366g0 c1366g04 = c1396q02.f9712W;
                C1396q0.g(c1366g04);
                String e7 = c1366g04.f9576n0.e();
                if (!TextUtils.isEmpty(e7)) {
                    M5.putString("_ffr", e7);
                }
            }
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(M5);
            if (c1365g.N(null, G.f9096S0)) {
                C1396q0.h(c1414w1);
                c1414w1.C();
                a3 = c1414w1.f9798V;
            } else {
                C1396q0.g(c1366g0);
                a3 = c1366g0.f9574k0.a();
            }
            C1396q0.g(c1366g0);
            long j10 = j;
            if (c1366g0.f9571h0.a() > j7 && c1366g0.L(j10) && a3) {
                C1396q0.i(x6);
                x7 = x6;
                x7.f9403f0.a("Current session is expired, remove the session number, ID, and engagement time");
                cVar.getClass();
                long currentTimeMillis = System.currentTimeMillis();
                i5 = 0;
                str3 = "_o";
                str4 = io.flutter.plugins.firebase.crashlytics.Constants.FIREBASE_APPLICATION_EXCEPTION;
                N(currentTimeMillis, null, "auto", "_sid");
                cVar.getClass();
                N(System.currentTimeMillis(), null, "auto", "_sno");
                cVar.getClass();
                N(System.currentTimeMillis(), null, "auto", "_se");
                C1363f0 c1363f0 = c1366g0.f9572i0;
                j8 = j7;
                c1363f0.b(j8);
            } else {
                str3 = "_o";
                str4 = io.flutter.plugins.firebase.crashlytics.Constants.FIREBASE_APPLICATION_EXCEPTION;
                x7 = x6;
                i5 = 0;
                j8 = j7;
            }
            if (M5.getLong(FirebaseAnalytics.Param.EXTEND_SESSION, j8) == 1) {
                C1396q0.i(x7);
                x7.f9403f0.a("EXTEND_SESSION param attached: initiate a new session or extend the current active session");
                C1396q0.h(c1414w1);
                c1414w1.f9799W.i(j10, j6);
            }
            ArrayList arrayList3 = new ArrayList(M5.keySet());
            Collections.sort(arrayList3);
            int size = arrayList3.size();
            int i8 = i5;
            while (i8 < size) {
                String str6 = (String) arrayList3.get(i8);
                if (str6 != null) {
                    C1396q0.g(t12);
                    Object obj = M5.get(str6);
                    if (obj instanceof Bundle) {
                        arrayList = arrayList3;
                        bundleArr = new Bundle[1];
                        bundleArr[i5] = (Bundle) obj;
                    } else {
                        arrayList = arrayList3;
                        if (obj instanceof Parcelable[]) {
                            Parcelable[] parcelableArr = (Parcelable[]) obj;
                            bundleArr = (Bundle[]) Arrays.copyOf(parcelableArr, parcelableArr.length, Bundle[].class);
                        } else if (obj instanceof ArrayList) {
                            ArrayList arrayList4 = (ArrayList) obj;
                            bundleArr = (Bundle[]) arrayList4.toArray(new Bundle[arrayList4.size()]);
                        } else {
                            bundleArr = null;
                        }
                    }
                    if (bundleArr != null) {
                        M5.putParcelableArray(str6, bundleArr);
                    }
                } else {
                    arrayList = arrayList3;
                }
                i8++;
                arrayList3 = arrayList;
            }
            int i9 = i5;
            while (i9 < arrayList2.size()) {
                Bundle bundle2 = (Bundle) arrayList2.get(i9);
                String str7 = i9 != 0 ? "_ep" : str2;
                bundle2.putString(str3, str5);
                if (z6) {
                    bundle2 = t12.i0(bundle2);
                }
                Bundle bundle3 = bundle2;
                T1 t13 = t12;
                C1406u c1406u = new C1406u(str7, new C1403t(bundle3), str5, j10, j6);
                C1391o1 m6 = c1396q0.m();
                m6.getClass();
                m6.C();
                m6.D();
                m6.O();
                Q l6 = ((C1396q0) m6.f2277S).l();
                l6.getClass();
                Parcel obtain = Parcel.obtain();
                C1409v.a(c1406u, obtain, i5);
                byte[] marshall = obtain.marshall();
                obtain.recycle();
                if (marshall.length > 131072) {
                    X x10 = ((C1396q0) l6.f2277S).f9713X;
                    C1396q0.i(x10);
                    x10.f9396Y.a("Event is too long for local database. Sending event directly to service");
                    J5 = false;
                } else {
                    J5 = l6.J(marshall, 0);
                }
                m6.Q(new RunnableC1373i1(m6, m6.S(true), J5, c1406u, 1));
                if (!z9) {
                    Iterator it = this.f9311W.iterator();
                    while (it.hasNext()) {
                        ((F0) it.next()).onEvent(str, str2, new Bundle(bundle3), j);
                    }
                }
                i9++;
                str5 = str;
                t12 = t13;
                i5 = 0;
                j10 = j;
            }
            C1396q0.h(c1361e1);
            if (c1361e1.G(false) == null || !str4.equals(str2)) {
                return;
            }
            C1396q0.h(c1414w1);
            cVar.getClass();
            c1414w1.f9800X.a(SystemClock.elapsedRealtime(), true, true);
        }
    }

    public final void M(String str, String str2, Object obj, boolean z2, long j) {
        int i5;
        int length;
        C1396q0 c1396q0 = (C1396q0) this.f2277S;
        if (z2) {
            T1 t12 = c1396q0.f9716a0;
            C1396q0.g(t12);
            i5 = t12.L0(str2);
        } else {
            T1 t13 = c1396q0.f9716a0;
            C1396q0.g(t13);
            if (t13.F0("user property", str2)) {
                if (t13.H0("user property", D0.f9042l, null, str2)) {
                    ((C1396q0) t13.f2277S).getClass();
                    if (t13.I0(24, "user property", str2)) {
                        i5 = 0;
                    }
                } else {
                    i5 = 15;
                }
            }
            i5 = 6;
        }
        C0184d c0184d = this.f9327n0;
        if (i5 != 0) {
            C1396q0.g(c1396q0.f9716a0);
            String J5 = T1.J(24, str2, true);
            length = str2 != null ? str2.length() : 0;
            C1396q0.g(c1396q0.f9716a0);
            T1.U(c0184d, null, i5, "_ev", J5, length);
            return;
        }
        String str3 = str == null ? "app" : str;
        if (obj == null) {
            String str4 = str3;
            C1390o0 c1390o0 = c1396q0.f9714Y;
            C1396q0.i(c1390o0);
            c1390o0.L(new RunnableC1404t0(this, str4, str2, (Object) null, j));
            return;
        }
        T1 t14 = c1396q0.f9716a0;
        C1396q0.g(t14);
        int R5 = t14.R(obj, str2);
        T1 t15 = c1396q0.f9716a0;
        if (R5 != 0) {
            C1396q0.g(t15);
            String J6 = T1.J(24, str2, true);
            length = ((obj instanceof String) || (obj instanceof CharSequence)) ? obj.toString().length() : 0;
            C1396q0.g(t15);
            T1.U(c0184d, null, R5, "_ev", J6, length);
            return;
        }
        C1396q0.g(t15);
        Object S5 = t15.S(obj, str2);
        if (S5 != null) {
            C1390o0 c1390o02 = c1396q0.f9714Y;
            C1396q0.i(c1390o02);
            c1390o02.L(new RunnableC1404t0(this, str3, str2, S5, j));
        }
    }

    public final void N(long j, Object obj, String str, String str2) {
        String str3;
        boolean J5;
        Object obj2 = obj;
        F2.C.e(str);
        F2.C.e(str2);
        C();
        D();
        boolean equals = FirebaseAnalytics.UserProperty.ALLOW_AD_PERSONALIZATION_SIGNALS.equals(str2);
        C1396q0 c1396q0 = (C1396q0) this.f2277S;
        if (equals) {
            String str4 = "_npa";
            if (obj2 instanceof String) {
                String str5 = (String) obj2;
                if (!TextUtils.isEmpty(str5)) {
                    long j6 = true != "false".equals(str5.toLowerCase(Locale.ENGLISH)) ? 0L : 1L;
                    obj2 = Long.valueOf(j6);
                    C1366g0 c1366g0 = c1396q0.f9712W;
                    C1396q0.g(c1366g0);
                    c1366g0.f9568e0.f(j6 == 1 ? "true" : "false");
                    X x6 = c1396q0.f9713X;
                    C1396q0.i(x6);
                    x6.f9403f0.c("non_personalized_ads(_npa)", "Setting user property(FE)", obj2);
                    str3 = str4;
                }
            }
            if (obj2 == null) {
                C1366g0 c1366g02 = c1396q0.f9712W;
                C1396q0.g(c1366g02);
                c1366g02.f9568e0.f("unset");
            } else {
                str4 = str2;
            }
            X x62 = c1396q0.f9713X;
            C1396q0.i(x62);
            x62.f9403f0.c("non_personalized_ads(_npa)", "Setting user property(FE)", obj2);
            str3 = str4;
        } else {
            str3 = str2;
        }
        Object obj3 = obj2;
        if (!c1396q0.a()) {
            X x7 = c1396q0.f9713X;
            C1396q0.i(x7);
            x7.f9403f0.a("User property not set since app measurement is disabled");
            return;
        }
        if (c1396q0.d()) {
            Q1 q12 = new Q1(j, obj3, str3, str);
            C1391o1 m6 = c1396q0.m();
            m6.C();
            m6.D();
            m6.O();
            Q l6 = ((C1396q0) m6.f2277S).l();
            l6.getClass();
            Parcel obtain = Parcel.obtain();
            C1409v.b(q12, obtain);
            byte[] marshall = obtain.marshall();
            obtain.recycle();
            if (marshall.length > 131072) {
                X x8 = ((C1396q0) l6.f2277S).f9713X;
                C1396q0.i(x8);
                x8.f9396Y.a("User property too long for local database. Sending directly to service");
                J5 = false;
            } else {
                J5 = l6.J(marshall, 1);
            }
            m6.Q(new RunnableC1373i1(m6, m6.S(true), J5, q12, 0));
        }
    }

    public final void O() {
        C();
        D();
        C1396q0 c1396q0 = (C1396q0) this.f2277S;
        if (c1396q0.d()) {
            C1365g c1365g = c1396q0.f9711V;
            ((C1396q0) c1365g.f2277S).getClass();
            Boolean P5 = c1365g.P("google_analytics_deferred_deep_link_enabled");
            if (P5 != null && P5.booleanValue()) {
                X x6 = c1396q0.f9713X;
                C1396q0.i(x6);
                x6.f9402e0.a("Deferred Deep Link feature enabled.");
                C1390o0 c1390o0 = c1396q0.f9714Y;
                C1396q0.i(c1390o0);
                c1390o0.L(new H0(this, 2));
            }
            C1391o1 m6 = c1396q0.m();
            m6.C();
            m6.D();
            V1 S5 = m6.S(true);
            m6.O();
            C1396q0 c1396q02 = (C1396q0) m6.f2277S;
            c1396q02.f9711V.N(null, G.f9103W0);
            c1396q02.l().J(new byte[0], 3);
            m6.Q(new RunnableC1379k1(m6, S5, 0));
            this.f9324j0 = false;
            C1366g0 c1366g0 = c1396q0.f9712W;
            C1396q0.g(c1366g0);
            c1366g0.C();
            String string = c1366g0.G().getString("previous_os_version", null);
            ((C1396q0) c1366g0.f2277S).p().E();
            String str = Build.VERSION.RELEASE;
            if (!TextUtils.isEmpty(str) && !str.equals(string)) {
                SharedPreferences.Editor edit = c1366g0.G().edit();
                edit.putString("previous_os_version", str);
                edit.apply();
            }
            if (TextUtils.isEmpty(string)) {
                return;
            }
            c1396q0.p().E();
            if (string.equals(str)) {
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putString("_po", string);
            J("auto", "_ou", bundle);
        }
    }

    public final void P(Bundle bundle, long j) {
        F2.C.h(bundle);
        Bundle bundle2 = new Bundle(bundle);
        boolean isEmpty = TextUtils.isEmpty(bundle2.getString("app_id"));
        C1396q0 c1396q0 = (C1396q0) this.f2277S;
        if (!isEmpty) {
            X x6 = c1396q0.f9713X;
            C1396q0.i(x6);
            x6.f9398a0.a("Package name should be null when calling setConditionalUserProperty");
        }
        bundle2.remove("app_id");
        D0.e(bundle2, "app_id", String.class, null);
        D0.e(bundle2, FirebaseAnalytics.Param.ORIGIN, String.class, null);
        D0.e(bundle2, io.flutter.plugins.firebase.analytics.Constants.NAME, String.class, null);
        D0.e(bundle2, "value", Object.class, null);
        D0.e(bundle2, "trigger_event_name", String.class, null);
        D0.e(bundle2, "trigger_timeout", Long.class, 0L);
        D0.e(bundle2, "timed_out_event_name", String.class, null);
        D0.e(bundle2, "timed_out_event_params", Bundle.class, null);
        D0.e(bundle2, "triggered_event_name", String.class, null);
        D0.e(bundle2, "triggered_event_params", Bundle.class, null);
        D0.e(bundle2, "time_to_live", Long.class, 0L);
        D0.e(bundle2, "expired_event_name", String.class, null);
        D0.e(bundle2, "expired_event_params", Bundle.class, null);
        F2.C.e(bundle2.getString(io.flutter.plugins.firebase.analytics.Constants.NAME));
        F2.C.e(bundle2.getString(FirebaseAnalytics.Param.ORIGIN));
        F2.C.h(bundle2.get("value"));
        bundle2.putLong("creation_timestamp", j);
        String string = bundle2.getString(io.flutter.plugins.firebase.analytics.Constants.NAME);
        Object obj = bundle2.get("value");
        T1 t12 = c1396q0.f9716a0;
        C1396q0.g(t12);
        int L02 = t12.L0(string);
        S s6 = c1396q0.f9717b0;
        X x7 = c1396q0.f9713X;
        if (L02 != 0) {
            C1396q0.i(x7);
            x7.f9395X.b(s6.c(string), "Invalid conditional user property name");
            return;
        }
        T1 t13 = c1396q0.f9716a0;
        C1396q0.g(t13);
        if (t13.R(obj, string) != 0) {
            C1396q0.i(x7);
            x7.f9395X.c(s6.c(string), "Invalid conditional user property value", obj);
            return;
        }
        Object S5 = t13.S(obj, string);
        if (S5 == null) {
            C1396q0.i(x7);
            x7.f9395X.c(s6.c(string), "Unable to normalize conditional user property value", obj);
            return;
        }
        D0.c(bundle2, S5);
        long j6 = bundle2.getLong("trigger_timeout");
        if (!TextUtils.isEmpty(bundle2.getString("trigger_event_name")) && (j6 > 15552000000L || j6 < 1)) {
            C1396q0.i(x7);
            x7.f9395X.c(s6.c(string), "Invalid conditional user property timeout", Long.valueOf(j6));
            return;
        }
        long j7 = bundle2.getLong("time_to_live");
        if (j7 <= 15552000000L && j7 >= 1) {
            C1390o0 c1390o0 = c1396q0.f9714Y;
            C1396q0.i(c1390o0);
            c1390o0.L(new N0(this, bundle2, 0));
        } else {
            C1396q0.i(x7);
            x7.f9395X.c(s6.c(string), "Invalid conditional user property time to live", Long.valueOf(j7));
        }
    }

    public final void Q(String str, String str2, Bundle bundle) {
        C1396q0 c1396q0 = (C1396q0) this.f2277S;
        c1396q0.f9718c0.getClass();
        long currentTimeMillis = System.currentTimeMillis();
        F2.C.e(str);
        Bundle bundle2 = new Bundle();
        bundle2.putString(io.flutter.plugins.firebase.analytics.Constants.NAME, str);
        bundle2.putLong("creation_timestamp", currentTimeMillis);
        if (str2 != null) {
            bundle2.putString("expired_event_name", str2);
            bundle2.putBundle("expired_event_params", bundle);
        }
        C1390o0 c1390o0 = c1396q0.f9714Y;
        C1396q0.i(c1390o0);
        c1390o0.L(new H.k(this, bundle2));
    }

    public final String R() {
        C1396q0 c1396q0 = (C1396q0) this.f2277S;
        try {
            return D0.b(c1396q0.f9708S, c1396q0.f9723h0);
        } catch (IllegalStateException e6) {
            X x6 = c1396q0.f9713X;
            C1396q0.i(x6);
            x6.f9395X.b(e6, "getGoogleAppId failed with exception");
            return null;
        }
    }

    public final void S(C0 c02, long j, boolean z2) {
        C();
        D();
        C1396q0 c1396q0 = (C1396q0) this.f2277S;
        C1366g0 c1366g0 = c1396q0.f9712W;
        C1396q0.g(c1366g0);
        C0 J5 = c1366g0.J();
        long j6 = this.f9322h0;
        int i5 = c02.f9018b;
        X x6 = c1396q0.f9713X;
        if (j <= j6 && C0.l(J5.f9018b, i5)) {
            C1396q0.i(x6);
            x6.f9401d0.b(c02, "Dropped out-of-date consent setting, proposed settings");
            return;
        }
        C1366g0 c1366g02 = c1396q0.f9712W;
        C1396q0.g(c1366g02);
        c1366g02.C();
        if (!C0.l(i5, c1366g02.G().getInt("consent_source", 100))) {
            C1396q0.i(x6);
            x6.f9401d0.b(Integer.valueOf(i5), "Lower precedence consent source ignored, proposed source");
            return;
        }
        SharedPreferences.Editor edit = c1366g02.G().edit();
        edit.putString("consent_settings", c02.g());
        edit.putInt("consent_source", i5);
        edit.apply();
        C1396q0.i(x6);
        x6.f9403f0.b(c02, "Setting storage consent(FE)");
        this.f9322h0 = j;
        if (c1396q0.m().M()) {
            C1391o1 m6 = c1396q0.m();
            m6.C();
            m6.D();
            m6.Q(new RunnableC1385m1(m6, 2));
        } else {
            C1391o1 m7 = c1396q0.m();
            m7.C();
            m7.D();
            if (m7.L()) {
                m7.Q(new RunnableC1379k1(m7, m7.S(false), 1));
            }
        }
        if (z2) {
            c1396q0.m().G(new AtomicReference());
        }
    }

    public final void T(Boolean bool, boolean z2) {
        C();
        D();
        C1396q0 c1396q0 = (C1396q0) this.f2277S;
        X x6 = c1396q0.f9713X;
        C1396q0.i(x6);
        x6.f9402e0.b(bool, "Setting app measurement enabled (FE)");
        C1366g0 c1366g0 = c1396q0.f9712W;
        C1396q0.g(c1366g0);
        c1366g0.C();
        SharedPreferences.Editor edit = c1366g0.G().edit();
        if (bool != null) {
            edit.putBoolean("measurement_enabled", bool.booleanValue());
        } else {
            edit.remove("measurement_enabled");
        }
        edit.apply();
        if (z2) {
            c1366g0.C();
            SharedPreferences.Editor edit2 = c1366g0.G().edit();
            if (bool != null) {
                edit2.putBoolean("measurement_enabled_from_api", bool.booleanValue());
            } else {
                edit2.remove("measurement_enabled_from_api");
            }
            edit2.apply();
        }
        C1390o0 c1390o0 = c1396q0.f9714Y;
        C1396q0.i(c1390o0);
        c1390o0.C();
        if (c1396q0.f9730r0 || !(bool == null || bool.booleanValue())) {
            U();
        }
    }

    public final void U() {
        C();
        C1396q0 c1396q0 = (C1396q0) this.f2277S;
        C1366g0 c1366g0 = c1396q0.f9712W;
        C1396q0.g(c1366g0);
        String e6 = c1366g0.f9568e0.e();
        if (e6 != null) {
            boolean equals = "unset".equals(e6);
            L2.c cVar = c1396q0.f9718c0;
            if (equals) {
                cVar.getClass();
                N(System.currentTimeMillis(), null, "app", "_npa");
            } else {
                Long valueOf = Long.valueOf(true != "true".equals(e6) ? 0L : 1L);
                cVar.getClass();
                N(System.currentTimeMillis(), valueOf, "app", "_npa");
            }
        }
        boolean a3 = c1396q0.a();
        X x6 = c1396q0.f9713X;
        if (!a3 || !this.f9324j0) {
            C1396q0.i(x6);
            x6.f9402e0.a("Updating Scion state (FE)");
            C1391o1 m6 = c1396q0.m();
            m6.C();
            m6.D();
            m6.Q(new RunnableC1376j1(m6, m6.S(true), 2));
            return;
        }
        C1396q0.i(x6);
        x6.f9402e0.a("Recording app launch after enabling measurement for the first time (FE)");
        O();
        C1414w1 c1414w1 = c1396q0.f9715Z;
        C1396q0.h(c1414w1);
        c1414w1.f9799W.g();
        C1390o0 c1390o0 = c1396q0.f9714Y;
        C1396q0.i(c1390o0);
        c1390o0.L(new H0(this));
    }

    public final void V() {
        C1396q0 c1396q0 = (C1396q0) this.f2277S;
        if (!(c1396q0.f9708S.getApplicationContext() instanceof Application) || this.f9309U == null) {
            return;
        }
        ((Application) c1396q0.f9708S.getApplicationContext()).unregisterActivityLifecycleCallbacks(this.f9309U);
    }

    public final void W(Bundle bundle, int i5, long j) {
        Boolean bool;
        String str;
        EnumC1420z0 enumC1420z0;
        D();
        C0 c02 = C0.f9016c;
        B0[] b0Arr = A0.STORAGE.f8977S;
        int length = b0Arr.length;
        int i6 = 0;
        while (true) {
            bool = null;
            if (i6 >= length) {
                str = null;
                break;
            }
            String str2 = b0Arr[i6].f8999S;
            if (bundle.containsKey(str2) && (str = bundle.getString(str2)) != null) {
                if ((str.equals("granted") ? Boolean.TRUE : str.equals("denied") ? Boolean.FALSE : null) == null) {
                    break;
                }
            }
            i6++;
        }
        C1396q0 c1396q0 = (C1396q0) this.f2277S;
        if (str != null) {
            X x6 = c1396q0.f9713X;
            C1396q0.i(x6);
            x6.f9400c0.b(str, "Ignoring invalid consent setting");
            X x7 = c1396q0.f9713X;
            C1396q0.i(x7);
            x7.f9400c0.a("Valid consent values are 'granted', 'denied'");
        }
        C1390o0 c1390o0 = c1396q0.f9714Y;
        C1396q0.i(c1390o0);
        boolean I5 = c1390o0.I();
        C0 b2 = C0.b(i5, bundle);
        Iterator it = b2.f9017a.values().iterator();
        while (true) {
            boolean hasNext = it.hasNext();
            enumC1420z0 = EnumC1420z0.UNINITIALIZED;
            if (!hasNext) {
                break;
            } else if (((EnumC1420z0) it.next()) != enumC1420z0) {
                Y(b2, I5);
                break;
            }
        }
        C1389o c6 = C1389o.c(i5, bundle);
        Iterator it2 = c6.f9674e.values().iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            } else if (((EnumC1420z0) it2.next()) != enumC1420z0) {
                X(c6, I5);
                break;
            }
        }
        if (bundle != null) {
            int ordinal = C0.d(bundle.getString("ad_personalization")).ordinal();
            if (ordinal == 2) {
                bool = Boolean.FALSE;
            } else if (ordinal == 3) {
                bool = Boolean.TRUE;
            }
        }
        if (bool != null) {
            String str3 = i5 == -30 ? "tcf" : "app";
            if (I5) {
                N(j, bool.toString(), str3, FirebaseAnalytics.UserProperty.ALLOW_AD_PERSONALIZATION_SIGNALS);
            } else {
                M(str3, FirebaseAnalytics.UserProperty.ALLOW_AD_PERSONALIZATION_SIGNALS, bool.toString(), false, j);
            }
        }
    }

    public final void X(C1389o c1389o, boolean z2) {
        r3.I i5 = new r3.I(this, c1389o);
        if (z2) {
            C();
            i5.run();
        } else {
            C1390o0 c1390o0 = ((C1396q0) this.f2277S).f9714Y;
            C1396q0.i(c1390o0);
            c1390o0.L(i5);
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't find top splitter block for handler:B:75:0x0115
        	at jadx.core.utils.BlockUtils.getTopSplitterForHandler(BlockUtils.java:1179)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.collectHandlerRegions(ExcHandlersRegionMaker.java:53)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.process(ExcHandlersRegionMaker.java:38)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:27)
        */
    public final void Y(g3.C0 r14, boolean r15) {
        /*
            Method dump skipped, instructions count: 279
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: g3.T0.Y(g3.C0, boolean):void");
    }

    public final void Z() {
        com.google.android.gms.internal.measurement.U1.a();
        C1396q0 c1396q0 = (C1396q0) this.f2277S;
        if (c1396q0.f9711V.N(null, G.f9090P0)) {
            C1390o0 c1390o0 = c1396q0.f9714Y;
            C1396q0.i(c1390o0);
            boolean I5 = c1390o0.I();
            X x6 = c1396q0.f9713X;
            if (I5) {
                C1396q0.i(x6);
                x6.f9395X.a("Cannot get trigger URIs from analytics worker thread");
                return;
            }
            if (I3.a.k()) {
                C1396q0.i(x6);
                x6.f9395X.a("Cannot get trigger URIs from main thread");
                return;
            }
            D();
            C1396q0.i(x6);
            x6.f9403f0.a("Getting trigger URIs (FE)");
            AtomicReference atomicReference = new AtomicReference();
            C1396q0.i(c1390o0);
            c1390o0.M(atomicReference, 10000L, "get trigger URIs", new O0(this, atomicReference, 2, false));
            List list = (List) atomicReference.get();
            if (list == null) {
                C1396q0.i(x6);
                x6.f9397Z.a("Timed out waiting for get trigger URIs");
            } else {
                C1396q0.i(c1390o0);
                c1390o0.L(new H.k(13, this, list));
            }
        }
    }

    public final PriorityQueue a0() {
        if (this.f9319e0 == null) {
            this.f9319e0 = new PriorityQueue(Comparator.comparing(R0.f9298a, J2.b.f2161U));
        }
        return this.f9319e0;
    }

    public final void b0() {
        A1 a12;
        C();
        if (a0().isEmpty() || this.f9315a0 || (a12 = (A1) a0().poll()) == null) {
            return;
        }
        C1396q0 c1396q0 = (C1396q0) this.f2277S;
        T1 t12 = c1396q0.f9716a0;
        C1396q0.g(t12);
        W0.d Y3 = t12.Y();
        if (Y3 != null) {
            this.f9315a0 = true;
            X x6 = c1396q0.f9713X;
            C1396q0.i(x6);
            V v3 = x6.f9403f0;
            String str = a12.f8978S;
            v3.b(str, "Registering trigger URI");
            ListenableFuture e6 = Y3.e(Uri.parse(str));
            if (e6 != null) {
                e6.addListener(new r3.I(0, e6, new U.g(this, a12)), new G.h(this));
            } else {
                this.f9315a0 = false;
                a0().add(a12);
            }
        }
    }

    public final void c0(C0 c02) {
        C();
        boolean z2 = (c02.i(B0.ANALYTICS_STORAGE) && c02.i(B0.AD_STORAGE)) || ((C1396q0) this.f2277S).m().L();
        C1396q0 c1396q0 = (C1396q0) this.f2277S;
        C1390o0 c1390o0 = c1396q0.f9714Y;
        C1396q0.i(c1390o0);
        c1390o0.C();
        if (z2 != c1396q0.f9730r0) {
            C1390o0 c1390o02 = c1396q0.f9714Y;
            C1396q0.i(c1390o02);
            c1390o02.C();
            c1396q0.f9730r0 = z2;
            C1366g0 c1366g0 = ((C1396q0) this.f2277S).f9712W;
            C1396q0.g(c1366g0);
            c1366g0.C();
            Boolean valueOf = c1366g0.G().contains("measurement_enabled_from_api") ? Boolean.valueOf(c1366g0.G().getBoolean("measurement_enabled_from_api", true)) : null;
            if (!z2 || valueOf == null || valueOf.booleanValue()) {
                T(Boolean.valueOf(z2), false);
            }
        }
    }
}
