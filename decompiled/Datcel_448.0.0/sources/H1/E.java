package H1;

import C0.B0;
import I.AbstractC0058g;
import I.C0062k;
import I.C0068q;
import I.C0072v;
import I.J;
import I.K;
import I.L;
import I.M;
import I.N;
import I.U;
import I.W;
import O6.ComponentCallbacks2C0210k;
import U.r0;
import U.s0;
import U.t0;
import U.u0;
import android.app.Activity;
import android.app.Notification;
import android.app.PendingIntent;
import android.app.RemoteInput;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import android.view.Window;
import android.view.WindowInsetsController;
import androidx.core.graphics.drawable.IconCompat;
import com.linn.datcel.R;
import g5.AbstractC0760c;
import g5.C0764g;
import g5.C0771n;
import g5.CallableC0757B;
import j5.AbstractC0876n;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executor;
import l0.AbstractActivityC0918A;
import l5.C0978a;
import o4.AbstractC1032b;
import org.apache.tika.utils.StringUtils;
import r2.AbstractC1195i;
import r2.AbstractC1198l;
import u7.AbstractC1330t;
import x.C1428f;
import x4.C1452M;
import y0.AbstractC1527v;
import y0.C1521p;
import y0.C1526u;

/* loaded from: classes.dex */
public final class E implements C {

    /* renamed from: t, reason: collision with root package name */
    public static long f2517t;

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2518a;

    /* renamed from: b, reason: collision with root package name */
    public int f2519b;

    /* renamed from: c, reason: collision with root package name */
    public Object f2520c;

    /* renamed from: d, reason: collision with root package name */
    public Object f2521d;

    /* renamed from: e, reason: collision with root package name */
    public Object f2522e;

    /* renamed from: f, reason: collision with root package name */
    public Object f2523f;

    public /* synthetic */ E() {
        this.f2518a = 5;
    }

    public void a(C0062k c0062k) {
        IconCompat a2 = c0062k.a();
        Notification.Action.Builder builder = new Notification.Action.Builder(a2 != null ? a2.j(null) : null, c0062k.f2963h, c0062k.f2964i);
        W[] wArr = c0062k.f2958c;
        if (wArr != null) {
            RemoteInput[] remoteInputArr = new RemoteInput[wArr.length];
            for (int i9 = 0; i9 < wArr.length; i9++) {
                W w9 = wArr[i9];
                w9.getClass();
                RemoteInput.Builder addExtras = new RemoteInput.Builder("FlutterLocalNotificationsPluginInputResult").setLabel(w9.f2924a).setChoices(w9.f2925b).setAllowFreeFormInput(w9.f2926c).addExtras(w9.f2927d);
                if (Build.VERSION.SDK_INT >= 26) {
                    Iterator it = w9.f2928e.iterator();
                    while (it.hasNext()) {
                        K.c(addExtras, (String) it.next());
                    }
                }
                if (Build.VERSION.SDK_INT >= 29) {
                    AbstractC0058g.e(addExtras);
                }
                remoteInputArr[i9] = addExtras.build();
            }
            for (RemoteInput remoteInput : remoteInputArr) {
                builder.addRemoteInput(remoteInput);
            }
        }
        Bundle bundle = c0062k.f2956a;
        Bundle bundle2 = bundle != null ? new Bundle(bundle) : new Bundle();
        boolean z8 = c0062k.f2959d;
        bundle2.putBoolean("android.support.allowGeneratedReplies", z8);
        int i10 = Build.VERSION.SDK_INT;
        builder.setAllowGeneratedReplies(z8);
        bundle2.putInt("android.support.action.semanticAction", 0);
        if (i10 >= 28) {
            L.c(builder);
        }
        if (i10 >= 29) {
            AbstractC0058g.d(builder, c0062k.f2961f);
        }
        if (i10 >= 31) {
            M.a(builder);
        }
        bundle2.putBoolean("android.support.action.showsUserInterface", c0062k.f2960e);
        builder.addExtras(bundle2);
        ((Notification.Builder) this.f2521d).addAction(builder.build());
    }

    @Override // H1.C
    public void c(C1521p c1521p) {
        C1526u c1526u;
        SparseBooleanArray sparseBooleanArray;
        SparseArray sparseArray;
        C1526u c1526u2;
        int i9;
        int i10;
        char c3;
        C1526u c1526u3;
        int i11;
        int i12;
        if (c1521p.x() != 2) {
            return;
        }
        F f9 = (F) this.f2523f;
        int i13 = f9.f2524a;
        int i14 = 0;
        List list = f9.f2526c;
        if (i13 == 1 || i13 == 2 || f9.f2535n == 1) {
            c1526u = (C1526u) list.get(0);
        } else {
            c1526u = new C1526u(((C1526u) list.get(0)).d());
            list.add(c1526u);
        }
        if ((c1521p.x() & 128) == 0) {
            return;
        }
        c1521p.K(1);
        int D8 = c1521p.D();
        int i15 = 3;
        c1521p.K(3);
        a1.K k2 = (a1.K) this.f2520c;
        c1521p.i(k2.f8279b, 0, 2);
        k2.q(0);
        k2.t(3);
        f9.f2541t = k2.i(13);
        c1521p.i(k2.f8279b, 0, 2);
        k2.q(0);
        k2.t(4);
        c1521p.K(k2.i(12));
        C0048f c0048f = f9.f2529f;
        int i16 = f9.f2524a;
        if (i16 == 2 && f9.f2539r == null) {
            I a2 = c0048f.a(21, new t3.o(21, null, 0, null, AbstractC1527v.f17732b));
            f9.f2539r = a2;
            if (a2 != null) {
                a2.b(c1526u, f9.m, new H(D8, 21, 8192));
            }
        }
        SparseArray sparseArray2 = (SparseArray) this.f2521d;
        sparseArray2.clear();
        SparseIntArray sparseIntArray = (SparseIntArray) this.f2522e;
        sparseIntArray.clear();
        int a4 = c1521p.a();
        while (true) {
            sparseBooleanArray = f9.f2532i;
            if (a4 <= 0) {
                break;
            }
            c1521p.i(k2.f8279b, i14, 5);
            k2.q(i14);
            int i17 = k2.i(8);
            k2.t(i15);
            int i18 = k2.i(13);
            k2.t(4);
            int i19 = k2.i(12);
            int i20 = c1521p.f17718b;
            int i21 = i20 + i19;
            String str = null;
            ArrayList arrayList = null;
            int i22 = -1;
            int i23 = 0;
            a1.K k8 = k2;
            while (true) {
                if (c1521p.f17718b >= i21) {
                    i10 = a4;
                    break;
                }
                int x8 = c1521p.x();
                i10 = a4;
                int x9 = c1521p.f17718b + c1521p.x();
                if (x9 > i21) {
                    break;
                }
                if (x8 == 5) {
                    long z8 = c1521p.z();
                    if (z8 == 1094921523) {
                        i22 = 129;
                    } else if (z8 == 1161904947) {
                        i22 = 135;
                    } else {
                        if (z8 != 1094921524) {
                            if (z8 == 1212503619) {
                                i22 = 36;
                            }
                        }
                        i22 = 172;
                    }
                    c1526u3 = c1526u;
                    i11 = D8;
                    i12 = x9;
                } else if (x8 == 106) {
                    c1526u3 = c1526u;
                    i11 = D8;
                    i12 = x9;
                    i22 = 129;
                } else if (x8 == 122) {
                    c1526u3 = c1526u;
                    i11 = D8;
                    i22 = 135;
                    i12 = x9;
                } else {
                    if (x8 == 127) {
                        int x10 = c1521p.x();
                        if (x10 != 21) {
                            if (x10 == 14) {
                                i22 = 136;
                            } else if (x10 == 33) {
                                i22 = 139;
                            }
                        }
                        i22 = 172;
                    } else if (x8 == 123) {
                        i22 = 138;
                    } else if (x8 == 10) {
                        String trim = c1521p.v(3, StandardCharsets.UTF_8).trim();
                        i23 = c1521p.x();
                        str = trim;
                    } else {
                        if (x8 == 89) {
                            ArrayList arrayList2 = new ArrayList();
                            while (c1521p.f17718b < x9) {
                                String trim2 = c1521p.v(3, StandardCharsets.UTF_8).trim();
                                c1521p.x();
                                C1526u c1526u4 = c1526u;
                                byte[] bArr = new byte[4];
                                c1521p.i(bArr, 0, 4);
                                arrayList2.add(new G(trim2, bArr));
                                c1526u = c1526u4;
                                x9 = x9;
                                D8 = D8;
                            }
                            c1526u3 = c1526u;
                            i11 = D8;
                            i12 = x9;
                            arrayList = arrayList2;
                            i22 = 89;
                        } else {
                            c1526u3 = c1526u;
                            i11 = D8;
                            i12 = x9;
                            if (x8 == 111) {
                                i22 = 257;
                            }
                        }
                        c1521p.K(i12 - c1521p.f17718b);
                        c1526u = c1526u3;
                        a4 = i10;
                        D8 = i11;
                    }
                    c1526u3 = c1526u;
                    i11 = D8;
                    i12 = x9;
                }
                c1521p.K(i12 - c1521p.f17718b);
                c1526u = c1526u3;
                a4 = i10;
                D8 = i11;
            }
            C1526u c1526u5 = c1526u;
            int i24 = D8;
            c1521p.J(i21);
            t3.o oVar = new t3.o(i22, str, i23, arrayList, Arrays.copyOfRange(c1521p.f17717a, i20, i21));
            if (i17 == 6 || i17 == 5) {
                i17 = i22;
            }
            int i25 = i10 - (i19 + 5);
            int i26 = i16 == 2 ? i17 : i18;
            if (sparseBooleanArray.get(i26)) {
                c3 = 21;
            } else {
                c3 = 21;
                I a6 = (i16 == 2 && i17 == 21) ? f9.f2539r : c0048f.a(i17, oVar);
                if (i16 != 2 || i18 < sparseIntArray.get(i26, 8192)) {
                    sparseIntArray.put(i26, i18);
                    sparseArray2.put(i26, a6);
                }
            }
            a4 = i25;
            c1526u = c1526u5;
            k2 = k8;
            D8 = i24;
            i14 = 0;
            i15 = 3;
        }
        C1526u c1526u6 = c1526u;
        int i27 = D8;
        int size = sparseIntArray.size();
        int i28 = 0;
        while (true) {
            sparseArray = f9.f2531h;
            if (i28 >= size) {
                break;
            }
            int keyAt = sparseIntArray.keyAt(i28);
            int valueAt = sparseIntArray.valueAt(i28);
            sparseBooleanArray.put(keyAt, true);
            f9.f2533j.put(valueAt, true);
            I i29 = (I) sparseArray2.valueAt(i28);
            if (i29 != null) {
                if (i29 != f9.f2539r) {
                    a1.s sVar = f9.m;
                    i9 = i27;
                    H h9 = new H(i9, keyAt, 8192);
                    c1526u2 = c1526u6;
                    i29.b(c1526u2, sVar, h9);
                } else {
                    c1526u2 = c1526u6;
                    i9 = i27;
                }
                sparseArray.put(valueAt, i29);
            } else {
                c1526u2 = c1526u6;
                i9 = i27;
            }
            i28++;
            c1526u6 = c1526u2;
            i27 = i9;
        }
        if (i16 == 2) {
            if (f9.f2536o) {
                return;
            }
            f9.m.j();
            f9.f2535n = 0;
            f9.f2536o = true;
            return;
        }
        sparseArray.remove(this.f2519b);
        int i30 = i16 == 1 ? 0 : f9.f2535n - 1;
        f9.f2535n = i30;
        if (i30 == 0) {
            f9.m.j();
            f9.f2536o = true;
        }
    }

    public void d(Activity activity, Executor executor, Object obj) {
        boolean z8;
        M5.f fVar;
        com.google.android.gms.common.internal.D.g(obj);
        synchronized (((com.google.firebase.storage.t) this.f2522e).f11062a) {
            try {
                z8 = (((com.google.firebase.storage.t) this.f2522e).f11069h & this.f2519b) != 0;
                ((ConcurrentLinkedQueue) this.f2520c).add(obj);
                fVar = new M5.f(executor);
                ((HashMap) this.f2521d).put(obj, fVar);
                if (activity != null) {
                    com.google.android.gms.common.internal.D.a("Activity is already destroyed!", !activity.isDestroyed());
                    M5.c.f4385c.b(new Z4.d(8, this, obj), activity, obj);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z8) {
            com.google.firebase.storage.z zVar = new com.google.firebase.storage.z(this, obj, ((com.google.firebase.storage.t) this.f2522e).m(), 1);
            Executor executor2 = fVar.f4402a;
            if (executor2 != null) {
                executor2.execute(zVar);
            } else {
                AbstractC1032b.f14627e.execute(zVar);
            }
        }
    }

    public void e(int i9) {
        String str;
        if (this.f2519b != 3) {
            s3.k kVar = (s3.k) this.f2523f;
            boolean z8 = false;
            if (kVar.N()) {
                kVar.t("closing realtime connection", null, new Object[0]);
            }
            this.f2519b = 3;
            e5.x xVar = (e5.x) this.f2521d;
            if (xVar != null) {
                xVar.c();
                this.f2521d = null;
            }
            e5.s sVar = (e5.s) this.f2522e;
            s3.k kVar2 = sVar.f11654y;
            if (kVar2.N()) {
                if (i9 == 1) {
                    str = "SERVER_RESET";
                } else {
                    if (i9 != 2) {
                        throw null;
                    }
                    str = "OTHER";
                }
                kVar2.t("Got on disconnect due to ".concat(str), null, new Object[0]);
            }
            sVar.f11639h = e5.m.f11601a;
            sVar.f11638g = null;
            sVar.f11631G = false;
            sVar.l.clear();
            ArrayList arrayList = new ArrayList();
            Iterator it = sVar.f11643n.entrySet().iterator();
            while (it.hasNext()) {
                e5.q qVar = (e5.q) ((Map.Entry) it.next()).getValue();
                if (qVar.f11619b.containsKey("h") && qVar.f11621d) {
                    arrayList.add(qVar);
                    it.remove();
                }
            }
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                ((e5.q) it2.next()).f11620c.g("disconnected", null);
            }
            if (sVar.f11635d.size() == 0) {
                long currentTimeMillis = System.currentTimeMillis();
                long j9 = sVar.f11637f;
                long j10 = currentTimeMillis - j9;
                if (j9 > 0 && j10 > 30000) {
                    z8 = true;
                }
                if (i9 == 1 || z8) {
                    f5.a aVar = sVar.f11655z;
                    aVar.f11998j = true;
                    aVar.f11997i = 0L;
                }
                sVar.p();
            }
            sVar.f11637f = 0L;
            C0771n c0771n = sVar.f11632a;
            c0771n.getClass();
            c0771n.t(AbstractC0760c.f12174d, Boolean.FALSE);
            HashMap f9 = AbstractC1198l.f(c0771n.f12228b);
            ArrayList arrayList2 = new ArrayList();
            c0771n.f12231e.a(C0764g.f12192d, new g5.M(c0771n, f9, arrayList2));
            c0771n.f12231e = new g5.s();
            c0771n.m(arrayList2);
        }
    }

    public void f(String str) {
        s3.k kVar = (s3.k) this.f2523f;
        if (kVar.N()) {
            kVar.t("Connection shutdown command received. Shutting down...", null, new Object[0]);
        }
        e5.s sVar = (e5.s) this.f2522e;
        sVar.getClass();
        boolean equals = str.equals("Invalid appcheck token");
        s3.k kVar2 = sVar.f11654y;
        if (equals) {
            int i9 = sVar.f11628D;
            if (i9 < 3) {
                sVar.f11628D = i9 + 1;
                kVar2.X("Detected invalid AppCheck token. Reconnecting (" + (3 - sVar.f11628D) + " attempts remaining)");
                e(2);
            }
        }
        kVar2.X("Firebase Database connection was forcefully killed by the server. Will not attempt reconnect. Reason: ".concat(str));
        sVar.c("server_kill");
        e(2);
    }

    public void g(Map map) {
        s3.k kVar = (s3.k) this.f2523f;
        if (kVar.N()) {
            kVar.t("Got control message: " + map.toString(), null, new Object[0]);
        }
        try {
            String str = (String) map.get("t");
            if (str == null) {
                if (kVar.N()) {
                    kVar.t("Got invalid control message: " + map.toString(), null, new Object[0]);
                }
                e(2);
                return;
            }
            if (str.equals("s")) {
                f((String) map.get("d"));
                return;
            }
            if (str.equals("r")) {
                l((String) map.get("d"));
            } else if (str.equals("h")) {
                i((Map) map.get("d"));
            } else if (kVar.N()) {
                kVar.t("Ignoring unknown control message: ".concat(str), null, new Object[0]);
            }
        } catch (ClassCastException e9) {
            if (kVar.N()) {
                kVar.t("Failed to parse control message: " + e9.toString(), null, new Object[0]);
            }
            e(2);
        }
    }

    public void h(Map map) {
        C0764g c0764g;
        List g2;
        List list;
        s3.k kVar = (s3.k) this.f2523f;
        ArrayList arrayList = null;
        if (kVar.N()) {
            kVar.t("received data message: " + map.toString(), null, new Object[0]);
        }
        e5.s sVar = (e5.s) this.f2522e;
        sVar.getClass();
        if (map.containsKey("r")) {
            e5.l lVar = (e5.l) sVar.l.remove(Long.valueOf(((Integer) map.get("r")).intValue()));
            if (lVar != null) {
                lVar.a((Map) map.get("b"));
                return;
            }
            return;
        }
        if (map.containsKey("error")) {
            return;
        }
        boolean containsKey = map.containsKey("a");
        s3.k kVar2 = sVar.f11654y;
        if (!containsKey) {
            if (kVar2.N()) {
                kVar2.t("Ignoring unknown message: " + map, null, new Object[0]);
                return;
            }
            return;
        }
        String str = (String) map.get("a");
        Map map2 = (Map) map.get("b");
        if (kVar2.N()) {
            kVar2.t("handleServerMessage: " + str + StringUtils.SPACE + map2, null, new Object[0]);
        }
        boolean equals = str.equals("d");
        C0771n c0771n = sVar.f11632a;
        if (equals || str.equals("m")) {
            boolean equals2 = str.equals("m");
            String str2 = (String) map2.get("p");
            Object obj = map2.get("d");
            Object obj2 = map2.get("t");
            Long valueOf = obj2 instanceof Integer ? Long.valueOf(((Integer) obj2).intValue()) : obj2 instanceof Long ? (Long) obj2 : null;
            if (equals2 && (obj instanceof Map) && ((Map) obj).size() == 0) {
                if (kVar2.N()) {
                    kVar2.t(U4.e.h("ignoring empty merge for path ", str2), null, new Object[0]);
                    return;
                }
                return;
            }
            ArrayList t5 = AbstractC1195i.t(str2);
            c0771n.getClass();
            C0764g c0764g2 = new C0764g(t5);
            s3.k kVar3 = c0771n.f12235i;
            if (kVar3.N()) {
                kVar3.t("onDataUpdate: " + c0764g2, null, new Object[0]);
            }
            if (c0771n.f12237k.N()) {
                kVar3.t("onDataUpdate: " + c0764g2 + StringUtils.SPACE + obj, null, new Object[0]);
            }
            try {
                if (valueOf != null) {
                    g5.F f9 = new g5.F(valueOf.longValue());
                    if (equals2) {
                        HashMap hashMap = new HashMap();
                        for (Map.Entry entry : ((Map) obj).entrySet()) {
                            hashMap.put(new C0764g((String) entry.getKey()), AbstractC1195i.a(entry.getValue(), o5.k.f14683e));
                        }
                        g5.E e9 = c0771n.f12238n;
                        e9.getClass();
                        g2 = (List) e9.f12143g.e(new g5.u(e9, f9, c0764g2, hashMap, 0));
                        c0764g = c0764g2;
                    } else {
                        o5.s a2 = AbstractC1195i.a(obj, o5.k.f14683e);
                        g5.E e10 = c0771n.f12238n;
                        e10.getClass();
                        g5.u uVar = new g5.u(e10, f9, c0764g2, a2, 1);
                        c0764g = c0764g2;
                        g2 = (List) e10.f12143g.e(uVar);
                    }
                } else {
                    c0764g = c0764g2;
                    if (equals2) {
                        HashMap hashMap2 = new HashMap();
                        for (Map.Entry entry2 : ((Map) obj).entrySet()) {
                            hashMap2.put(new C0764g((String) entry2.getKey()), AbstractC1195i.a(entry2.getValue(), o5.k.f14683e));
                        }
                        g5.E e11 = c0771n.f12238n;
                        e11.getClass();
                        g2 = (List) e11.f12143g.e(new CallableC0757B(e11, hashMap2, c0764g));
                    } else {
                        g2 = c0771n.f12238n.g(c0764g, AbstractC1195i.a(obj, o5.k.f14683e));
                    }
                }
                if (g2.size() > 0) {
                    c0771n.p(c0764g);
                }
                c0771n.m(g2);
                return;
            } catch (b5.d e12) {
                kVar3.z("FIREBASE INTERNAL ERROR", e12);
                return;
            }
        }
        if (!str.equals("rm")) {
            if (str.equals("c")) {
                ArrayList t6 = AbstractC1195i.t((String) map2.get("p"));
                if (kVar2.N()) {
                    kVar2.t("removing all listens at path " + t6, null, new Object[0]);
                }
                ArrayList arrayList2 = new ArrayList();
                HashMap hashMap3 = sVar.f11645p;
                for (Map.Entry entry3 : hashMap3.entrySet()) {
                    e5.r rVar = (e5.r) entry3.getKey();
                    e5.p pVar = (e5.p) entry3.getValue();
                    if (rVar.f11622a.equals(t6)) {
                        arrayList2.add(pVar);
                    }
                }
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    hashMap3.remove(((e5.p) it.next()).f11615b);
                }
                sVar.b();
                Iterator it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    ((e5.p) it2.next()).f11614a.g("permission_denied", null);
                }
                return;
            }
            if (str.equals("ac")) {
                kVar2.t(B2.v.l("Auth token revoked: ", (String) map2.get("s"), " (", (String) map2.get("d"), ")"), null, new Object[0]);
                sVar.f11646q = null;
                sVar.f11647r = true;
                c0771n.getClass();
                c0771n.t(AbstractC0760c.f12173c, Boolean.FALSE);
                sVar.f11638g.e(2);
                return;
            }
            if (str.equals("apc")) {
                kVar2.t(B2.v.l("App check token revoked: ", (String) map2.get("s"), " (", (String) map2.get("d"), ")"), null, new Object[0]);
                sVar.f11648s = null;
                sVar.f11649t = true;
                return;
            } else if (str.equals("sd")) {
                String V4 = kVar2.V((String) map2.get("msg"), new Object[0]);
                System.currentTimeMillis();
                ((L0.w) kVar2.f16021b).j((String) kVar2.f16022c, 2, V4);
                return;
            } else {
                if (kVar2.N()) {
                    kVar2.t("Unrecognized action from server: ".concat(str), null, new Object[0]);
                    return;
                }
                return;
            }
        }
        String str3 = (String) map2.get("p");
        ArrayList t8 = AbstractC1195i.t(str3);
        Object obj3 = map2.get("d");
        Object obj4 = map2.get("t");
        Long valueOf2 = obj4 instanceof Integer ? Long.valueOf(((Integer) obj4).intValue()) : obj4 instanceof Long ? (Long) obj4 : null;
        ArrayList arrayList3 = new ArrayList();
        for (Map map3 : (List) obj3) {
            String str4 = (String) map3.get("s");
            String str5 = (String) map3.get("e");
            arrayList3.add(new e5.t(str4 != null ? AbstractC1195i.t(str4) : arrayList, str5 != null ? AbstractC1195i.t(str5) : arrayList, map3.get("m")));
            arrayList = null;
        }
        if (arrayList3.isEmpty()) {
            if (kVar2.N()) {
                kVar2.t("Ignoring empty range merge for path ".concat(str3), null, new Object[0]);
                return;
            }
            return;
        }
        c0771n.getClass();
        C0764g c0764g3 = new C0764g(t8);
        s3.k kVar4 = c0771n.f12235i;
        if (kVar4.N()) {
            kVar4.t("onRangeMergeUpdate: " + c0764g3, null, new Object[0]);
        }
        if (c0771n.f12237k.N()) {
            kVar4.t("onRangeMergeUpdate: " + c0764g3 + StringUtils.SPACE + arrayList3, null, new Object[0]);
        }
        ArrayList arrayList4 = new ArrayList(arrayList3.size());
        Iterator it3 = arrayList3.iterator();
        while (it3.hasNext()) {
            arrayList4.add(new o5.v((e5.t) it3.next()));
        }
        if (valueOf2 != null) {
            g5.E e13 = c0771n.f12238n;
            g5.F f10 = new g5.F(valueOf2.longValue());
            l5.i iVar = (l5.i) e13.f12139c.get(f10);
            if (iVar != null) {
                C0764g c0764g4 = iVar.f14189a;
                AbstractC0876n.c(c0764g3.equals(c0764g4));
                g5.t tVar = (g5.t) e13.f12137a.w(c0764g4);
                AbstractC0876n.b("Missing sync point for query tag that we're tracking", tVar != null);
                l5.j h9 = tVar.h(iVar);
                AbstractC0876n.b("Missing view for query tag that we're tracking", h9 != null);
                o5.s sVar2 = ((C0978a) h9.f14193c.f14179c).f14161a.f14685a;
                Iterator it4 = arrayList4.iterator();
                while (it4.hasNext()) {
                    o5.v vVar = (o5.v) it4.next();
                    vVar.getClass();
                    sVar2 = vVar.a(C0764g.f12192d, sVar2, vVar.f14701c);
                }
                list = (List) e13.f12143g.e(new g5.u(e13, f10, c0764g3, sVar2, 1));
            } else {
                list = Collections.EMPTY_LIST;
            }
        } else {
            g5.E e14 = c0771n.f12238n;
            g5.t tVar2 = (g5.t) e14.f12137a.w(c0764g3);
            if (tVar2 == null) {
                list = Collections.EMPTY_LIST;
            } else {
                l5.j d4 = tVar2.d();
                if (d4 != null) {
                    o5.s sVar3 = ((C0978a) d4.f14193c.f14179c).f14161a.f14685a;
                    Iterator it5 = arrayList4.iterator();
                    while (it5.hasNext()) {
                        o5.v vVar2 = (o5.v) it5.next();
                        vVar2.getClass();
                        sVar3 = vVar2.a(C0764g.f12192d, sVar3, vVar2.f14701c);
                    }
                    list = e14.g(c0764g3, sVar3);
                } else {
                    list = Collections.EMPTY_LIST;
                }
            }
        }
        if (list.size() > 0) {
            c0771n.p(c0764g3);
        }
        c0771n.m(list);
    }

    public void i(Map map) {
        long longValue = ((Long) map.get("ts")).longValue();
        String str = (String) map.get("h");
        e5.s sVar = (e5.s) this.f2522e;
        sVar.f11634c = str;
        String str2 = (String) map.get("s");
        if (this.f2519b == 1) {
            ((e5.x) this.f2521d).getClass();
            s3.k kVar = (s3.k) this.f2523f;
            if (kVar.N()) {
                kVar.t("realtime connection established", null, new Object[0]);
            }
            this.f2519b = 2;
            s3.k kVar2 = sVar.f11654y;
            if (kVar2.N()) {
                kVar2.t("onReady", null, new Object[0]);
            }
            sVar.f11637f = System.currentTimeMillis();
            if (kVar2.N()) {
                kVar2.t("handling timestamp", null, new Object[0]);
            }
            long currentTimeMillis = longValue - System.currentTimeMillis();
            HashMap hashMap = new HashMap();
            hashMap.put("serverTimeOffset", Long.valueOf(currentTimeMillis));
            C0771n c0771n = sVar.f11632a;
            c0771n.getClass();
            for (Map.Entry entry : hashMap.entrySet()) {
                c0771n.t(o5.c.b((String) entry.getKey()), entry.getValue());
            }
            if (sVar.f11636e) {
                HashMap hashMap2 = new HashMap();
                if (sVar.f11650u.f4276a) {
                    hashMap2.put("persistence.android.enabled", 1);
                }
                hashMap2.put("sdk.android." + "21.0.0".replace('.', '-'), 1);
                if (kVar2.N()) {
                    kVar2.t("Sending first connection stats", null, new Object[0]);
                }
                if (!hashMap2.isEmpty()) {
                    HashMap hashMap3 = new HashMap();
                    hashMap3.put("c", hashMap2);
                    sVar.o("s", false, hashMap3, new e5.g(sVar, 1));
                } else if (kVar2.N()) {
                    kVar2.t("Not sending stats because stats are empty", null, new Object[0]);
                }
            }
            if (kVar2.N()) {
                kVar2.t("calling restore tokens", null, new Object[0]);
            }
            e5.m mVar = sVar.f11639h;
            AbstractC1195i.k(mVar == e5.m.f11603c, "Wanted to restore tokens, but was in wrong state: %s", mVar);
            if (sVar.f11646q != null) {
                if (kVar2.N()) {
                    kVar2.t("Restoring auth.", null, new Object[0]);
                }
                sVar.f11639h = e5.m.f11604d;
                sVar.j(true);
            } else {
                if (kVar2.N()) {
                    kVar2.t("Not restoring auth because auth token is null.", null, new Object[0]);
                }
                sVar.f11639h = e5.m.f11605e;
                sVar.i(true);
            }
            sVar.f11636e = false;
            sVar.f11625A = str2;
            c0771n.t(AbstractC0760c.f12174d, Boolean.TRUE);
        }
    }

    public void j() {
        if ((((com.google.firebase.storage.t) this.f2522e).f11069h & this.f2519b) != 0) {
            com.google.firebase.storage.s m = ((com.google.firebase.storage.t) this.f2522e).m();
            Iterator it = ((ConcurrentLinkedQueue) this.f2520c).iterator();
            while (it.hasNext()) {
                Object next = it.next();
                M5.f fVar = (M5.f) ((HashMap) this.f2521d).get(next);
                if (fVar != null) {
                    com.google.firebase.storage.z zVar = new com.google.firebase.storage.z(this, next, m, 0);
                    Executor executor = fVar.f4402a;
                    if (executor != null) {
                        executor.execute(zVar);
                    } else {
                        AbstractC1032b.f14627e.execute(zVar);
                    }
                }
            }
        }
    }

    public void k(HashMap hashMap) {
        s3.k kVar = (s3.k) this.f2523f;
        try {
            String str = (String) hashMap.get("t");
            if (str == null) {
                if (kVar.N()) {
                    kVar.t("Failed to parse server message: missing message type:" + hashMap.toString(), null, new Object[0]);
                }
                e(2);
                return;
            }
            if (str.equals("d")) {
                h((Map) hashMap.get("d"));
            } else if (str.equals("c")) {
                g((Map) hashMap.get("d"));
            } else if (kVar.N()) {
                kVar.t("Ignoring unknown server message type: ".concat(str), null, new Object[0]);
            }
        } catch (ClassCastException e9) {
            if (kVar.N()) {
                kVar.t("Failed to parse server message: " + e9.toString(), null, new Object[0]);
            }
            e(2);
        }
    }

    public void l(String str) {
        s3.k kVar = (s3.k) this.f2523f;
        if (kVar.N()) {
            kVar.t("Got a reset; killing connection to " + ((String) ((I0.f) this.f2520c).f3031c) + "; Updating internalHost to " + str, null, new Object[0]);
        }
        ((e5.s) this.f2522e).f11634c = str;
        e(1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v15, types: [U.t0] */
    /* JADX WARN: Type inference failed for: r1v4, types: [U.t0] */
    public void m(D6.i iVar) {
        WindowInsetsController insetsController;
        r0 r0Var;
        WindowInsetsController insetsController2;
        Window window = ((AbstractActivityC0918A) this.f2520c).getWindow();
        i4.e eVar = new i4.e(window.getDecorView());
        int i9 = Build.VERSION.SDK_INT;
        if (i9 >= 35) {
            insetsController2 = window.getInsetsController();
            ?? u0Var = new u0(insetsController2, eVar);
            u0Var.f6716b = window;
            r0Var = u0Var;
        } else if (i9 >= 30) {
            insetsController = window.getInsetsController();
            ?? t0Var = new t0(insetsController, eVar);
            t0Var.f6716b = window;
            r0Var = t0Var;
        } else {
            r0Var = i9 >= 26 ? new s0(window, eVar) : new r0(window, eVar);
        }
        int i10 = Build.VERSION.SDK_INT;
        if (i10 < 30) {
            window.addFlags(Integer.MIN_VALUE);
            window.clearFlags(201326592);
        }
        int i11 = iVar.f1553a;
        if (i11 != 0) {
            int d4 = B.j.d(i11);
            if (d4 == 0) {
                r0Var.q(false);
            } else if (d4 == 1) {
                r0Var.q(true);
            }
        }
        Integer num = (Integer) iVar.f1555c;
        if (num != null) {
            window.setStatusBarColor(num.intValue());
        }
        Boolean bool = (Boolean) iVar.f1556d;
        if (bool != null && i10 >= 29) {
            window.setStatusBarContrastEnforced(bool.booleanValue());
        }
        if (i10 >= 26) {
            int i12 = iVar.f1554b;
            if (i12 != 0) {
                int d7 = B.j.d(i12);
                if (d7 == 0) {
                    r0Var.p(false);
                } else if (d7 == 1) {
                    r0Var.p(true);
                }
            }
            Integer num2 = (Integer) iVar.f1557e;
            if (num2 != null) {
                window.setNavigationBarColor(num2.intValue());
            }
        }
        Integer num3 = (Integer) iVar.f1558f;
        if (num3 != null && i10 >= 28) {
            window.setNavigationBarDividerColor(num3.intValue());
        }
        Boolean bool2 = (Boolean) iVar.f1559t;
        if (bool2 != null && i10 >= 29) {
            window.setNavigationBarContrastEnforced(bool2.booleanValue());
        }
        this.f2523f = iVar;
    }

    public void n() {
        ((AbstractActivityC0918A) this.f2520c).getWindow().getDecorView().setSystemUiVisibility(this.f2519b);
        D6.i iVar = (D6.i) this.f2523f;
        if (iVar != null) {
            m(iVar);
        }
    }

    public String toString() {
        String str;
        switch (this.f2518a) {
            case 5:
                switch (1) {
                    case 1:
                        str = "BLUETOOTH";
                        break;
                    case 2:
                        str = "BLE_BLUETOOTH";
                        break;
                    case 3:
                        str = "USB";
                        break;
                    case 4:
                        str = "WIFI";
                        break;
                    case 5:
                        str = "SERIALPORT";
                        break;
                    case 6:
                        str = "UDP";
                        break;
                    default:
                        throw null;
                }
                String concat = str.concat("\n");
                int d4 = B.j.d(1);
                if (d4 == 0 || d4 == 1) {
                    StringBuilder c3 = B.j.c(concat, "Name:\t");
                    c3.append((String) this.f2522e);
                    c3.append("\nMac:\t");
                    return B2.v.n(c3, (String) this.f2521d, "\n");
                }
                if (d4 == 2) {
                    throw null;
                }
                if (d4 != 3) {
                    if (d4 == 4) {
                        return AbstractC1330t.c(concat, "Path:\tnull\nBaudRate:\t0\n");
                    }
                    if (d4 != 5) {
                        return concat;
                    }
                }
                return AbstractC1330t.c(concat, "ip:\tnull\nport:\t0\n");
            default:
                return super.toString();
        }
    }

    public E(com.google.firebase.storage.t tVar, int i9, com.google.firebase.storage.A a2) {
        this.f2518a = 2;
        this.f2520c = new ConcurrentLinkedQueue();
        this.f2521d = new HashMap();
        this.f2522e = tVar;
        this.f2519b = i9;
        this.f2523f = a2;
    }

    public E(C0068q c0068q) {
        ArrayList arrayList;
        Bundle bundle;
        ArrayList arrayList2;
        ArrayList arrayList3;
        Bundle[] bundleArr;
        ArrayList arrayList4;
        C0062k e9;
        C0062k e10;
        int i9;
        this.f2518a = 1;
        new ArrayList();
        this.f2523f = new Bundle();
        this.f2522e = c0068q;
        Context context = c0068q.f2980a;
        this.f2520c = context;
        if (Build.VERSION.SDK_INT >= 26) {
            this.f2521d = K.a(context, c0068q.f2972B);
        } else {
            this.f2521d = new Notification.Builder(c0068q.f2980a);
        }
        Notification notification = c0068q.f2977G;
        ((Notification.Builder) this.f2521d).setWhen(notification.when).setSmallIcon(notification.icon, notification.iconLevel).setContent(notification.contentView).setTicker(notification.tickerText, null).setVibrate(notification.vibrate).setLights(notification.ledARGB, notification.ledOnMS, notification.ledOffMS).setOngoing((notification.flags & 2) != 0).setOnlyAlertOnce((notification.flags & 8) != 0).setAutoCancel((notification.flags & 16) != 0).setDefaults(notification.defaults).setContentTitle(c0068q.f2984e).setContentText(c0068q.f2985f).setContentInfo(null).setContentIntent(c0068q.f2986g).setDeleteIntent(notification.deleteIntent).setFullScreenIntent(c0068q.f2987h, (notification.flags & 128) != 0).setNumber(c0068q.f2989j).setProgress(c0068q.f2993p, c0068q.f2994q, c0068q.f2995r);
        Notification.Builder builder = (Notification.Builder) this.f2521d;
        IconCompat iconCompat = c0068q.f2988i;
        builder.setLargeIcon(iconCompat == null ? null : iconCompat.j(context));
        ((Notification.Builder) this.f2521d).setSubText(c0068q.f2992o).setUsesChronometer(c0068q.m).setPriority(c0068q.f2990k);
        J j9 = c0068q.f2991n;
        if (j9 instanceof C0072v) {
            C0072v c0072v = (C0072v) j9;
            PendingIntent pendingIntent = c0072v.f3007h;
            if (pendingIntent == null) {
                e9 = c0072v.e(R.drawable.ic_call_decline, R.string.call_notification_hang_up_action, c0072v.l, R.color.call_notification_decline_color, c0072v.f3008i);
            } else {
                e9 = c0072v.e(R.drawable.ic_call_decline, R.string.call_notification_decline_action, c0072v.l, R.color.call_notification_decline_color, pendingIntent);
            }
            PendingIntent pendingIntent2 = c0072v.f3006g;
            if (pendingIntent2 == null) {
                e10 = null;
            } else {
                boolean z8 = c0072v.f3009j;
                e10 = c0072v.e(z8 ? R.drawable.ic_call_answer_video : R.drawable.ic_call_answer, z8 ? R.string.call_notification_answer_video_action : R.string.call_notification_answer_action, c0072v.f3010k, R.color.call_notification_answer_color, pendingIntent2);
            }
            ArrayList arrayList5 = new ArrayList(3);
            arrayList5.add(e9);
            ArrayList arrayList6 = c0072v.f2891a.f2981b;
            if (arrayList6 != null) {
                Iterator it = arrayList6.iterator();
                i9 = 2;
                while (it.hasNext()) {
                    C0062k c0062k = (C0062k) it.next();
                    if (c0062k.f2961f) {
                        arrayList5.add(c0062k);
                    } else if (!c0062k.f2956a.getBoolean("key_action_priority")) {
                        arrayList5.add(c0062k);
                        i9--;
                    }
                    if (e10 != null && i9 == 1) {
                        arrayList5.add(e10);
                        i9--;
                    }
                }
            } else {
                i9 = 2;
            }
            if (e10 != null && i9 >= 1) {
                arrayList5.add(e10);
            }
            Iterator it2 = arrayList5.iterator();
            while (it2.hasNext()) {
                a((C0062k) it2.next());
            }
        } else {
            Iterator it3 = c0068q.f2981b.iterator();
            while (it3.hasNext()) {
                a((C0062k) it3.next());
            }
        }
        Bundle bundle2 = c0068q.f3002y;
        if (bundle2 != null) {
            ((Bundle) this.f2523f).putAll(bundle2);
        }
        int i10 = Build.VERSION.SDK_INT;
        ((Notification.Builder) this.f2521d).setShowWhen(c0068q.l);
        ((Notification.Builder) this.f2521d).setLocalOnly(c0068q.f2998u);
        ((Notification.Builder) this.f2521d).setGroup(c0068q.f2996s);
        ((Notification.Builder) this.f2521d).setSortKey(null);
        ((Notification.Builder) this.f2521d).setGroupSummary(c0068q.f2997t);
        this.f2519b = c0068q.f2975E;
        ((Notification.Builder) this.f2521d).setCategory(c0068q.f3001x);
        ((Notification.Builder) this.f2521d).setColor(c0068q.f3003z);
        ((Notification.Builder) this.f2521d).setVisibility(c0068q.f2971A);
        ((Notification.Builder) this.f2521d).setPublicVersion(null);
        ((Notification.Builder) this.f2521d).setSound(notification.sound, notification.audioAttributes);
        ArrayList arrayList7 = c0068q.f2979I;
        ArrayList arrayList8 = c0068q.f2982c;
        if (i10 < 28) {
            if (arrayList8 == null) {
                arrayList4 = null;
            } else {
                arrayList4 = new ArrayList(arrayList8.size());
                Iterator it4 = arrayList8.iterator();
                while (it4.hasNext()) {
                    U u6 = (U) it4.next();
                    String str = u6.f2919c;
                    if (str == null) {
                        CharSequence charSequence = u6.f2917a;
                        if (charSequence != null) {
                            str = "name:" + ((Object) charSequence);
                        } else {
                            str = StringUtils.EMPTY;
                        }
                    }
                    arrayList4.add(str);
                }
            }
            if (arrayList4 != null) {
                if (arrayList7 == null) {
                    arrayList7 = arrayList4;
                } else {
                    C1428f c1428f = new C1428f(arrayList7.size() + arrayList4.size());
                    c1428f.addAll(arrayList4);
                    c1428f.addAll(arrayList7);
                    arrayList7 = new ArrayList(c1428f);
                }
            }
        }
        if (arrayList7 != null && !arrayList7.isEmpty()) {
            Iterator it5 = arrayList7.iterator();
            while (it5.hasNext()) {
                ((Notification.Builder) this.f2521d).addPerson((String) it5.next());
            }
        }
        ArrayList arrayList9 = c0068q.f2983d;
        if (arrayList9.size() > 0) {
            if (c0068q.f3002y == null) {
                c0068q.f3002y = new Bundle();
            }
            Bundle bundle3 = c0068q.f3002y.getBundle("android.car.EXTENSIONS");
            bundle3 = bundle3 == null ? new Bundle() : bundle3;
            Bundle bundle4 = new Bundle(bundle3);
            Bundle bundle5 = new Bundle();
            int i11 = 0;
            while (i11 < arrayList9.size()) {
                String num = Integer.toString(i11);
                C0062k c0062k2 = (C0062k) arrayList9.get(i11);
                Bundle bundle6 = new Bundle();
                IconCompat a2 = c0062k2.a();
                bundle6.putInt("icon", a2 != null ? a2.h() : 0);
                bundle6.putCharSequence("title", c0062k2.f2963h);
                bundle6.putParcelable("actionIntent", c0062k2.f2964i);
                Bundle bundle7 = c0062k2.f2956a;
                if (bundle7 != null) {
                    bundle = new Bundle(bundle7);
                } else {
                    bundle = new Bundle();
                }
                bundle.putBoolean("android.support.allowGeneratedReplies", c0062k2.f2959d);
                bundle6.putBundle("extras", bundle);
                W[] wArr = c0062k2.f2958c;
                if (wArr == null) {
                    arrayList2 = arrayList9;
                    arrayList3 = arrayList8;
                    bundleArr = null;
                } else {
                    Bundle[] bundleArr2 = new Bundle[wArr.length];
                    arrayList2 = arrayList9;
                    arrayList3 = arrayList8;
                    int i12 = 0;
                    while (i12 < wArr.length) {
                        W w9 = wArr[i12];
                        int i13 = i12;
                        Bundle bundle8 = new Bundle();
                        w9.getClass();
                        W[] wArr2 = wArr;
                        Bundle[] bundleArr3 = bundleArr2;
                        bundle8.putString("resultKey", "FlutterLocalNotificationsPluginInputResult");
                        bundle8.putCharSequence("label", w9.f2924a);
                        bundle8.putCharSequenceArray("choices", w9.f2925b);
                        bundle8.putBoolean("allowFreeFormInput", w9.f2926c);
                        bundle8.putBundle("extras", w9.f2927d);
                        HashSet hashSet = w9.f2928e;
                        if (!hashSet.isEmpty()) {
                            ArrayList<String> arrayList10 = new ArrayList<>(hashSet.size());
                            Iterator it6 = hashSet.iterator();
                            while (it6.hasNext()) {
                                arrayList10.add((String) it6.next());
                            }
                            bundle8.putStringArrayList("allowedDataTypes", arrayList10);
                        }
                        bundleArr3[i13] = bundle8;
                        i12 = i13 + 1;
                        wArr = wArr2;
                        bundleArr2 = bundleArr3;
                    }
                    bundleArr = bundleArr2;
                }
                bundle6.putParcelableArray("remoteInputs", bundleArr);
                bundle6.putBoolean("showsUserInterface", c0062k2.f2960e);
                bundle6.putInt("semanticAction", 0);
                bundle5.putBundle(num, bundle6);
                i11++;
                arrayList9 = arrayList2;
                arrayList8 = arrayList3;
            }
            arrayList = arrayList8;
            bundle3.putBundle("invisible_actions", bundle5);
            bundle4.putBundle("invisible_actions", bundle5);
            if (c0068q.f3002y == null) {
                c0068q.f3002y = new Bundle();
            }
            c0068q.f3002y.putBundle("android.car.EXTENSIONS", bundle3);
            ((Bundle) this.f2523f).putBundle("android.car.EXTENSIONS", bundle4);
        } else {
            arrayList = arrayList8;
        }
        int i14 = Build.VERSION.SDK_INT;
        ((Notification.Builder) this.f2521d).setExtras(c0068q.f3002y);
        ((Notification.Builder) this.f2521d).setRemoteInputHistory(null);
        if (i14 >= 26) {
            K.d((Notification.Builder) this.f2521d);
            K.g((Notification.Builder) this.f2521d);
            K.h((Notification.Builder) this.f2521d, c0068q.f2973C);
            K.i((Notification.Builder) this.f2521d, c0068q.f2974D);
            K.f((Notification.Builder) this.f2521d, c0068q.f2975E);
            if (c0068q.f3000w) {
                K.e((Notification.Builder) this.f2521d, c0068q.f2999v);
            }
            if (!TextUtils.isEmpty(c0068q.f2972B)) {
                ((Notification.Builder) this.f2521d).setSound(null).setDefaults(0).setLights(0, 0, 0).setVibrate(null);
            }
        }
        if (i14 >= 28) {
            Iterator it7 = arrayList.iterator();
            while (it7.hasNext()) {
                U u9 = (U) it7.next();
                Notification.Builder builder2 = (Notification.Builder) this.f2521d;
                u9.getClass();
                L.a(builder2, L.d(u9));
            }
        }
        int i15 = Build.VERSION.SDK_INT;
        if (i15 >= 29) {
            AbstractC0058g.b((Notification.Builder) this.f2521d, c0068q.f2976F);
            AbstractC0058g.c((Notification.Builder) this.f2521d);
        }
        if (i15 >= 36) {
            N.a((Notification.Builder) this.f2521d);
        }
        if (c0068q.f2978H) {
            if (((C0068q) this.f2522e).f2997t) {
                this.f2519b = 2;
            } else {
                this.f2519b = 1;
            }
            ((Notification.Builder) this.f2521d).setVibrate(null);
            ((Notification.Builder) this.f2521d).setSound(null);
            int i16 = notification.defaults & (-4);
            notification.defaults = i16;
            ((Notification.Builder) this.f2521d).setDefaults(i16);
            if (i15 >= 26) {
                if (TextUtils.isEmpty(((C0068q) this.f2522e).f2996s)) {
                    ((Notification.Builder) this.f2521d).setGroup("silent");
                }
                K.f((Notification.Builder) this.f2521d, this.f2519b);
            }
        }
    }

    @Override // H1.C
    public void b(C1526u c1526u, a1.s sVar, H h9) {
    }

    public E(L1.a aVar, I0.f fVar, String str, e5.s sVar, String str2, String str3) {
        this.f2518a = 3;
        long j9 = f2517t;
        f2517t = 1 + j9;
        this.f2520c = fVar;
        this.f2522e = sVar;
        this.f2523f = new s3.k((L0.w) aVar.f4281f, "Connection", "conn_" + j9, 29);
        this.f2519b = 1;
        this.f2521d = new e5.x(aVar, fVar, str, str3, this, str2);
    }

    public E(AbstractActivityC0918A abstractActivityC0918A, R2.C c3, ComponentCallbacks2C0210k componentCallbacks2C0210k) {
        this.f2518a = 4;
        io.flutter.plugin.platform.m mVar = new io.flutter.plugin.platform.m(this, 1);
        this.f2520c = abstractActivityC0918A;
        this.f2521d = c3;
        c3.f5718c = mVar;
        this.f2522e = componentCallbacks2C0210k;
        this.f2519b = 1280;
    }

    public E(E.f fVar, C1452M c1452m, byte[] bArr, B0[] b0Arr, int i9) {
        this.f2518a = 6;
        this.f2520c = fVar;
        this.f2521d = c1452m;
        this.f2522e = bArr;
        this.f2523f = b0Arr;
        this.f2519b = i9;
    }

    public E(F f9, int i9) {
        this.f2518a = 0;
        this.f2523f = f9;
        this.f2520c = new a1.K(new byte[5], 5);
        this.f2521d = new SparseArray();
        this.f2522e = new SparseIntArray();
        this.f2519b = i9;
    }
}
