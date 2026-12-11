package com.google.android.gms.internal.measurement;

import a1.C0611j;
import android.content.Context;
import android.net.Uri;
import android.os.StrictMode;
import android.util.Pair;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.regex.Pattern;
import n3.C1646C;
import n3.C1653d;
import r3.C1697a;
import r3.C1714s;
import r3.C1715t;

/* renamed from: com.google.android.gms.internal.measurement.t6, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0962t6 {

    /* renamed from: i, reason: collision with root package name */
    public static final P2 f7572i = new P2(15);
    public static final C0889l6 j;

    /* renamed from: a, reason: collision with root package name */
    public volatile L6 f7573a;

    /* renamed from: b, reason: collision with root package name */
    public final C0952s5 f7574b;

    /* renamed from: c, reason: collision with root package name */
    public final String f7575c;

    /* renamed from: d, reason: collision with root package name */
    public final String f7576d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f7577e;

    /* renamed from: f, reason: collision with root package name */
    public final C1646C f7578f;

    /* renamed from: g, reason: collision with root package name */
    public final P2 f7579g;

    /* renamed from: h, reason: collision with root package name */
    public final B.B0 f7580h;

    static {
        C0804d1 c0804d1 = C0804d1.f7290U;
        int i5 = n3.m.f11365U;
        j = new C0889l6(c0804d1, false, C1646C.f11334b0);
    }

    public C0962t6(C0952s5 c0952s5, C0889l6 c0889l6) {
        this.f7574b = c0952s5;
        String a3 = c0889l6.a(c0952s5.f7551b);
        this.f7575c = a3;
        this.f7576d = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
        this.f7577e = c0889l6.f7432b;
        this.f7578f = c0889l6.f7433c;
        this.f7573a = null;
        this.f7579g = new P2(16);
        this.f7580h = new B.B0(c0952s5, a3);
    }

    public final L6 a() {
        L6 l6;
        L6 l62 = this.f7573a;
        if (l62 != null) {
            return l62;
        }
        synchronized (this) {
            try {
                l6 = this.f7573a;
                if (l6 == null) {
                    StrictMode.ThreadPolicy allowThreadDiskWrites = StrictMode.allowThreadDiskWrites();
                    try {
                        L6 H5 = this.f7580h.H();
                        StrictMode.setThreadPolicy(allowThreadDiskWrites);
                        int i5 = H5.f7027e.f5209c - 2;
                        if (i5 != 15 && i5 != 16) {
                            C0952s5 c0952s5 = this.f7574b;
                            c0952s5.f7556g.a();
                            if (this.f7577e || this.f7580h.L() || !H5.f7024b.isEmpty()) {
                                final int i6 = 3;
                                ((r3.W) c0952s5.a()).execute(new Runnable(this) { // from class: com.google.android.gms.internal.measurement.n6

                                    /* renamed from: T, reason: collision with root package name */
                                    public final /* synthetic */ C0962t6 f7466T;

                                    {
                                        this.f7466T = this;
                                    }

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        boolean z2;
                                        C0952s5 c0952s52;
                                        C0833g0 c0833g0;
                                        r3.F f6;
                                        C1697a b2;
                                        int i7 = 2;
                                        int i8 = 0;
                                        int i9 = 1;
                                        switch (i6) {
                                            case 0:
                                                this.f7466T.b();
                                                return;
                                            case 1:
                                                C0962t6 c0962t6 = this.f7466T;
                                                C0952s5 c0952s53 = c0962t6.f7574b;
                                                String str = c0962t6.f7575c;
                                                C0999x7 c0999x7 = AbstractC1007y6.f7679a;
                                                C0833g0 c0833g02 = C0833g0.f7332U;
                                                byte b4 = (byte) (((byte) 2) | 1);
                                                Context context = c0952s53.f7551b;
                                                Pattern pattern = AbstractC0800c7.f7279a;
                                                u.o0 o0Var = new u.o0(context);
                                                o0Var.k("phenotype");
                                                o0Var.l("all_accounts.pb");
                                                Uri m6 = o0Var.m();
                                                if (m6 == null) {
                                                    throw new NullPointerException("Null uri");
                                                }
                                                C0799c6 u3 = C0799c6.u();
                                                if (u3 == null) {
                                                    throw new NullPointerException("Null schema");
                                                }
                                                C0999x7 c0999x72 = AbstractC1007y6.f7679a;
                                                c0999x72.getClass();
                                                m3.g gVar = new m3.g(c0999x72);
                                                byte b6 = (byte) (b4 | 2);
                                                C1653d c1653d = n3.h.f11355T;
                                                n3.w wVar = n3.w.f11380W;
                                                if (b6 != 3) {
                                                    StringBuilder sb = new StringBuilder();
                                                    if ((b6 & 1) == 0) {
                                                        sb.append(" useGeneratedExtensionRegistry");
                                                    }
                                                    if ((2 & b6) == 0) {
                                                        sb.append(" enableTracing");
                                                    }
                                                    throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
                                                }
                                                C0919o7 c0919o7 = new C0919o7(m6, u3, gVar, wVar);
                                                C.l lVar = AbstractC1007y6.f7681c;
                                                if (lVar == null) {
                                                    synchronized (AbstractC1007y6.f7680b) {
                                                        try {
                                                            lVar = AbstractC1007y6.f7681c;
                                                            if (lVar == null) {
                                                                HashMap hashMap = new HashMap();
                                                                r3.S a3 = c0952s53.a();
                                                                z2 = true;
                                                                Y6 y6 = (Y6) c0952s53.f7555f.get();
                                                                C0945r7 c0945r7 = C0945r7.f7536a;
                                                                c0952s52 = c0952s53;
                                                                X2.E4.c(!hashMap.containsKey("singleproc"), "There is already a factory registered for the ID %s", "singleproc");
                                                                hashMap.put("singleproc", c0945r7);
                                                                C.l lVar2 = new C.l();
                                                                lVar2.f430T = new ConcurrentHashMap();
                                                                a3.getClass();
                                                                lVar2.f431U = a3;
                                                                y6.getClass();
                                                                lVar2.f432V = y6;
                                                                lVar2.f433W = hashMap;
                                                                X2.E4.b(!hashMap.isEmpty());
                                                                lVar2.f429S = H5.f6875c;
                                                                AbstractC1007y6.f7681c = lVar2;
                                                                lVar = lVar2;
                                                            } else {
                                                                z2 = true;
                                                                c0952s52 = c0952s53;
                                                            }
                                                        } finally {
                                                        }
                                                    }
                                                } else {
                                                    z2 = true;
                                                    c0952s52 = c0952s53;
                                                }
                                                ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) lVar.f430T;
                                                Pair pair = (Pair) concurrentHashMap.get(m6);
                                                if (pair == null) {
                                                    X2.E4.c(m6.isHierarchical(), "Uri must be hierarchical: %s", m6);
                                                    String lastPathSegment = m6.getLastPathSegment();
                                                    String str2 = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
                                                    if (lastPathSegment == null) {
                                                        lastPathSegment = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
                                                    }
                                                    int lastIndexOf = lastPathSegment.lastIndexOf(46);
                                                    X2.E4.c((lastIndexOf == -1 ? FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING : lastPathSegment.substring(lastIndexOf + 1)).equals("pb"), "Uri extension must be .pb: %s", m6);
                                                    C0945r7 c0945r72 = (C0945r7) ((HashMap) lVar.f433W).get("singleproc");
                                                    X2.E4.c(c0945r72 != null ? z2 : false, "No XDataStoreVariantFactory registered for ID %s", "singleproc");
                                                    String lastPathSegment2 = m6.getLastPathSegment();
                                                    if (lastPathSegment2 != null) {
                                                        str2 = lastPathSegment2;
                                                    }
                                                    int lastIndexOf2 = str2.lastIndexOf(46);
                                                    if (lastIndexOf2 != -1) {
                                                        str2 = str2.substring(0, lastIndexOf2);
                                                    }
                                                    C1714s g2 = r3.K.g(r3.K.d(m6), (H5) lVar.f429S, r3.C.f11609S);
                                                    c0945r72.getClass();
                                                    C1008y7 c1008y7 = new C1008y7(u3, C0783b0.a());
                                                    r3.N d4 = r3.K.d(m6);
                                                    C0833g0 c0833g03 = new C0833g0(19);
                                                    r3.S s6 = (r3.S) lVar.f431U;
                                                    Y6 y62 = (Y6) lVar.f432V;
                                                    C0981v7 c0981v7 = new C0981v7();
                                                    c0833g0 = c0833g02;
                                                    c0981v7.f7623i = new Object();
                                                    c0981v7.j = new n2.g();
                                                    c0981v7.f7617c = null;
                                                    c0981v7.f7615a = str2;
                                                    c0981v7.f7616b = r3.K.e(d4);
                                                    c0981v7.f7618d = c1008y7;
                                                    c0981v7.f7619e = new r3.X(s6);
                                                    c0981v7.f7620f = y62;
                                                    c0981v7.f7621g = gVar;
                                                    c0981v7.f7622h = c0833g03;
                                                    C0937q7 c0937q7 = new C0937q7(c0981v7, g2);
                                                    if (!wVar.isEmpty()) {
                                                        B6 b62 = new B6(z2 ? 1 : 0, wVar, s6);
                                                        synchronized (c0937q7.f7523g) {
                                                            c0937q7.f7525i.add(b62);
                                                        }
                                                    }
                                                    pair = Pair.create(c0937q7, c0919o7);
                                                    Pair pair2 = (Pair) concurrentHashMap.putIfAbsent(m6, pair);
                                                    if (pair2 != null) {
                                                        pair = pair2;
                                                    }
                                                } else {
                                                    c0833g0 = c0833g02;
                                                }
                                                C0937q7 c0937q72 = (C0937q7) pair.first;
                                                C0919o7 c0919o72 = (C0919o7) pair.second;
                                                if (c0919o7.equals(c0919o72)) {
                                                    C1715t a6 = c0937q72.a(new C0944r6(1, str), c0952s52.a());
                                                    a6.addListener(new RunnableC0927p6(c0962t6, a6, 0), c0952s52.a());
                                                    return;
                                                }
                                                String a7 = X2.F4.a("ProtoDataStoreConfig<%s> doesn't match previous call [uri=%s] [%s]", C0799c6.class.getSimpleName(), m6);
                                                X2.E4.c(m6.equals(c0919o72.f7479a), a7, "uri");
                                                X2.E4.c(u3.equals(c0919o72.f7480b), a7, "schema");
                                                X2.E4.c(gVar.equals(c0919o72.f7481c), a7, "handler");
                                                X2.E4.c(wVar.equals(c0919o72.f7482d), a7, "migrations");
                                                Object obj = c0833g0;
                                                X2.E4.c(obj.equals(obj), a7, "variantConfig");
                                                throw new IllegalArgumentException(X2.F4.a(a7, "unknown"));
                                            case 2:
                                                C0962t6 c0962t62 = this.f7466T;
                                                E6 e6 = c0962t62.f7574b.f7558i;
                                                boolean z6 = c0962t62.f7577e;
                                                C0936q6 c0936q6 = C0936q6.f7516a;
                                                I6 i62 = (I6) e6.f6804c.get();
                                                if (i62 == null && !z6) {
                                                    r3.N n4 = r3.N.f11627T;
                                                    return;
                                                }
                                                if ((e6.f6806e & 64) == 0) {
                                                    CopyOnWriteArrayList copyOnWriteArrayList = e6.f6807f;
                                                    synchronized (copyOnWriteArrayList) {
                                                        try {
                                                            int i10 = e6.f6806e;
                                                            if ((i10 & 64) == 0) {
                                                                copyOnWriteArrayList.add(c0936q6);
                                                                e6.f6806e = i10 | 64;
                                                            }
                                                        } finally {
                                                        }
                                                    }
                                                }
                                                if (e6.f6809h == null) {
                                                    synchronized (e6.f6808g) {
                                                        try {
                                                            if (e6.f6809h == null) {
                                                                if (i62 == null) {
                                                                    i62 = C6.f6769a;
                                                                }
                                                                Context context2 = e6.f6802a;
                                                                if (AbstractC0868j5.i(context2)) {
                                                                    r3.F a8 = ((I5) e6.f6805d.get()).a(new D6(e6, i62));
                                                                    e6.f6809h = a8;
                                                                    f6 = a8;
                                                                } else {
                                                                    A6 a62 = A6.f6740T;
                                                                    m3.j jVar = e6.f6803b;
                                                                    r3.F g6 = r3.K.g(AbstractC0868j5.h(context2, Executors.callable(a62, null), (Executor) jVar.get()), new B6(i8, e6, i62), (Executor) jVar.get());
                                                                    e6.f6809h = g6;
                                                                    f6 = g6;
                                                                }
                                                                f6.addListener(new RunnableC1016z6(i7, f6), (Executor) e6.f6803b.get());
                                                            }
                                                        } finally {
                                                        }
                                                    }
                                                    return;
                                                }
                                                return;
                                            default:
                                                C0962t6 c0962t63 = this.f7466T;
                                                L6 a9 = c0962t63.a();
                                                C0952s5 c0952s54 = c0962t63.f7574b;
                                                J6 b7 = c0952s54.f7556g.b();
                                                m3.j jVar2 = c0952s54.f7553d;
                                                boolean z7 = b7.j;
                                                String str3 = a9.f7024b;
                                                if (z7) {
                                                    boolean a10 = X2.D4.a(str3);
                                                    boolean z8 = b7.f6987i;
                                                    if (a10 && !z8) {
                                                        r3.N n5 = r3.N.f11627T;
                                                        return;
                                                    }
                                                    C1006y5 u5 = B5.u();
                                                    C0611j c0611j = a9.f7027e;
                                                    c0611j.getClass();
                                                    C1015z5 t3 = A5.t();
                                                    t3.e();
                                                    ((A5) t3.f7348T).u(c0611j.f5208b);
                                                    t3.e();
                                                    ((A5) t3.f7348T).v(c0611j.f5209c);
                                                    A5 a52 = (A5) t3.h();
                                                    u5.e();
                                                    ((B5) u5.f7348T).w(a52);
                                                    if (!X2.D4.a(str3)) {
                                                        u5.e();
                                                        ((B5) u5.f7348T).v(str3);
                                                    }
                                                    if (z8) {
                                                        u5.e();
                                                        ((B5) u5.f7348T).x(c0962t63.f7575c);
                                                    }
                                                    I5 i52 = (I5) jVar2.get();
                                                    B5 b52 = (B5) u5.h();
                                                    C0818e5 c0818e5 = i52.f6890a;
                                                    E2.j b8 = E2.j.b();
                                                    b8.f1353d = new P2(7, b52);
                                                    b8.f1350a = new C2.d[]{AbstractC0842h.f7343a};
                                                    b8.f1351b = false;
                                                    b2 = I5.b(c0818e5.d(0, b8.a()).g(r3.C.f11609S, new G2(i9, c0818e5, b52)));
                                                } else {
                                                    if (X2.D4.a(str3)) {
                                                        r3.N n6 = r3.N.f11627T;
                                                        return;
                                                    }
                                                    I5 i53 = (I5) jVar2.get();
                                                    i53.getClass();
                                                    str3.getClass();
                                                    b2 = I5.b(i53.f6890a.e(str3));
                                                }
                                                r3.K.a(b2, G5.class, new C0918o6(i8, c0962t63), c0952s54.a());
                                                return;
                                        }
                                    }
                                });
                                c0952s5.f7550a.J(H5.f7025c, this.f7578f, this.f7575c);
                                if (!this.f7576d.equals(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING)) {
                                    final int i7 = 1;
                                    ((r3.W) c0952s5.a()).execute(new Runnable(this) { // from class: com.google.android.gms.internal.measurement.n6

                                        /* renamed from: T, reason: collision with root package name */
                                        public final /* synthetic */ C0962t6 f7466T;

                                        {
                                            this.f7466T = this;
                                        }

                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            boolean z2;
                                            C0952s5 c0952s52;
                                            C0833g0 c0833g0;
                                            r3.F f6;
                                            C1697a b2;
                                            int i72 = 2;
                                            int i8 = 0;
                                            int i9 = 1;
                                            switch (i7) {
                                                case 0:
                                                    this.f7466T.b();
                                                    return;
                                                case 1:
                                                    C0962t6 c0962t6 = this.f7466T;
                                                    C0952s5 c0952s53 = c0962t6.f7574b;
                                                    String str = c0962t6.f7575c;
                                                    C0999x7 c0999x7 = AbstractC1007y6.f7679a;
                                                    C0833g0 c0833g02 = C0833g0.f7332U;
                                                    byte b4 = (byte) (((byte) 2) | 1);
                                                    Context context = c0952s53.f7551b;
                                                    Pattern pattern = AbstractC0800c7.f7279a;
                                                    u.o0 o0Var = new u.o0(context);
                                                    o0Var.k("phenotype");
                                                    o0Var.l("all_accounts.pb");
                                                    Uri m6 = o0Var.m();
                                                    if (m6 == null) {
                                                        throw new NullPointerException("Null uri");
                                                    }
                                                    C0799c6 u3 = C0799c6.u();
                                                    if (u3 == null) {
                                                        throw new NullPointerException("Null schema");
                                                    }
                                                    C0999x7 c0999x72 = AbstractC1007y6.f7679a;
                                                    c0999x72.getClass();
                                                    m3.g gVar = new m3.g(c0999x72);
                                                    byte b6 = (byte) (b4 | 2);
                                                    C1653d c1653d = n3.h.f11355T;
                                                    n3.w wVar = n3.w.f11380W;
                                                    if (b6 != 3) {
                                                        StringBuilder sb = new StringBuilder();
                                                        if ((b6 & 1) == 0) {
                                                            sb.append(" useGeneratedExtensionRegistry");
                                                        }
                                                        if ((2 & b6) == 0) {
                                                            sb.append(" enableTracing");
                                                        }
                                                        throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
                                                    }
                                                    C0919o7 c0919o7 = new C0919o7(m6, u3, gVar, wVar);
                                                    C.l lVar = AbstractC1007y6.f7681c;
                                                    if (lVar == null) {
                                                        synchronized (AbstractC1007y6.f7680b) {
                                                            try {
                                                                lVar = AbstractC1007y6.f7681c;
                                                                if (lVar == null) {
                                                                    HashMap hashMap = new HashMap();
                                                                    r3.S a3 = c0952s53.a();
                                                                    z2 = true;
                                                                    Y6 y6 = (Y6) c0952s53.f7555f.get();
                                                                    C0945r7 c0945r7 = C0945r7.f7536a;
                                                                    c0952s52 = c0952s53;
                                                                    X2.E4.c(!hashMap.containsKey("singleproc"), "There is already a factory registered for the ID %s", "singleproc");
                                                                    hashMap.put("singleproc", c0945r7);
                                                                    C.l lVar2 = new C.l();
                                                                    lVar2.f430T = new ConcurrentHashMap();
                                                                    a3.getClass();
                                                                    lVar2.f431U = a3;
                                                                    y6.getClass();
                                                                    lVar2.f432V = y6;
                                                                    lVar2.f433W = hashMap;
                                                                    X2.E4.b(!hashMap.isEmpty());
                                                                    lVar2.f429S = H5.f6875c;
                                                                    AbstractC1007y6.f7681c = lVar2;
                                                                    lVar = lVar2;
                                                                } else {
                                                                    z2 = true;
                                                                    c0952s52 = c0952s53;
                                                                }
                                                            } finally {
                                                            }
                                                        }
                                                    } else {
                                                        z2 = true;
                                                        c0952s52 = c0952s53;
                                                    }
                                                    ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) lVar.f430T;
                                                    Pair pair = (Pair) concurrentHashMap.get(m6);
                                                    if (pair == null) {
                                                        X2.E4.c(m6.isHierarchical(), "Uri must be hierarchical: %s", m6);
                                                        String lastPathSegment = m6.getLastPathSegment();
                                                        String str2 = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
                                                        if (lastPathSegment == null) {
                                                            lastPathSegment = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
                                                        }
                                                        int lastIndexOf = lastPathSegment.lastIndexOf(46);
                                                        X2.E4.c((lastIndexOf == -1 ? FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING : lastPathSegment.substring(lastIndexOf + 1)).equals("pb"), "Uri extension must be .pb: %s", m6);
                                                        C0945r7 c0945r72 = (C0945r7) ((HashMap) lVar.f433W).get("singleproc");
                                                        X2.E4.c(c0945r72 != null ? z2 : false, "No XDataStoreVariantFactory registered for ID %s", "singleproc");
                                                        String lastPathSegment2 = m6.getLastPathSegment();
                                                        if (lastPathSegment2 != null) {
                                                            str2 = lastPathSegment2;
                                                        }
                                                        int lastIndexOf2 = str2.lastIndexOf(46);
                                                        if (lastIndexOf2 != -1) {
                                                            str2 = str2.substring(0, lastIndexOf2);
                                                        }
                                                        C1714s g2 = r3.K.g(r3.K.d(m6), (H5) lVar.f429S, r3.C.f11609S);
                                                        c0945r72.getClass();
                                                        C1008y7 c1008y7 = new C1008y7(u3, C0783b0.a());
                                                        r3.N d4 = r3.K.d(m6);
                                                        C0833g0 c0833g03 = new C0833g0(19);
                                                        r3.S s6 = (r3.S) lVar.f431U;
                                                        Y6 y62 = (Y6) lVar.f432V;
                                                        C0981v7 c0981v7 = new C0981v7();
                                                        c0833g0 = c0833g02;
                                                        c0981v7.f7623i = new Object();
                                                        c0981v7.j = new n2.g();
                                                        c0981v7.f7617c = null;
                                                        c0981v7.f7615a = str2;
                                                        c0981v7.f7616b = r3.K.e(d4);
                                                        c0981v7.f7618d = c1008y7;
                                                        c0981v7.f7619e = new r3.X(s6);
                                                        c0981v7.f7620f = y62;
                                                        c0981v7.f7621g = gVar;
                                                        c0981v7.f7622h = c0833g03;
                                                        C0937q7 c0937q7 = new C0937q7(c0981v7, g2);
                                                        if (!wVar.isEmpty()) {
                                                            B6 b62 = new B6(z2 ? 1 : 0, wVar, s6);
                                                            synchronized (c0937q7.f7523g) {
                                                                c0937q7.f7525i.add(b62);
                                                            }
                                                        }
                                                        pair = Pair.create(c0937q7, c0919o7);
                                                        Pair pair2 = (Pair) concurrentHashMap.putIfAbsent(m6, pair);
                                                        if (pair2 != null) {
                                                            pair = pair2;
                                                        }
                                                    } else {
                                                        c0833g0 = c0833g02;
                                                    }
                                                    C0937q7 c0937q72 = (C0937q7) pair.first;
                                                    C0919o7 c0919o72 = (C0919o7) pair.second;
                                                    if (c0919o7.equals(c0919o72)) {
                                                        C1715t a6 = c0937q72.a(new C0944r6(1, str), c0952s52.a());
                                                        a6.addListener(new RunnableC0927p6(c0962t6, a6, 0), c0952s52.a());
                                                        return;
                                                    }
                                                    String a7 = X2.F4.a("ProtoDataStoreConfig<%s> doesn't match previous call [uri=%s] [%s]", C0799c6.class.getSimpleName(), m6);
                                                    X2.E4.c(m6.equals(c0919o72.f7479a), a7, "uri");
                                                    X2.E4.c(u3.equals(c0919o72.f7480b), a7, "schema");
                                                    X2.E4.c(gVar.equals(c0919o72.f7481c), a7, "handler");
                                                    X2.E4.c(wVar.equals(c0919o72.f7482d), a7, "migrations");
                                                    Object obj = c0833g0;
                                                    X2.E4.c(obj.equals(obj), a7, "variantConfig");
                                                    throw new IllegalArgumentException(X2.F4.a(a7, "unknown"));
                                                case 2:
                                                    C0962t6 c0962t62 = this.f7466T;
                                                    E6 e6 = c0962t62.f7574b.f7558i;
                                                    boolean z6 = c0962t62.f7577e;
                                                    C0936q6 c0936q6 = C0936q6.f7516a;
                                                    I6 i62 = (I6) e6.f6804c.get();
                                                    if (i62 == null && !z6) {
                                                        r3.N n4 = r3.N.f11627T;
                                                        return;
                                                    }
                                                    if ((e6.f6806e & 64) == 0) {
                                                        CopyOnWriteArrayList copyOnWriteArrayList = e6.f6807f;
                                                        synchronized (copyOnWriteArrayList) {
                                                            try {
                                                                int i10 = e6.f6806e;
                                                                if ((i10 & 64) == 0) {
                                                                    copyOnWriteArrayList.add(c0936q6);
                                                                    e6.f6806e = i10 | 64;
                                                                }
                                                            } finally {
                                                            }
                                                        }
                                                    }
                                                    if (e6.f6809h == null) {
                                                        synchronized (e6.f6808g) {
                                                            try {
                                                                if (e6.f6809h == null) {
                                                                    if (i62 == null) {
                                                                        i62 = C6.f6769a;
                                                                    }
                                                                    Context context2 = e6.f6802a;
                                                                    if (AbstractC0868j5.i(context2)) {
                                                                        r3.F a8 = ((I5) e6.f6805d.get()).a(new D6(e6, i62));
                                                                        e6.f6809h = a8;
                                                                        f6 = a8;
                                                                    } else {
                                                                        A6 a62 = A6.f6740T;
                                                                        m3.j jVar = e6.f6803b;
                                                                        r3.F g6 = r3.K.g(AbstractC0868j5.h(context2, Executors.callable(a62, null), (Executor) jVar.get()), new B6(i8, e6, i62), (Executor) jVar.get());
                                                                        e6.f6809h = g6;
                                                                        f6 = g6;
                                                                    }
                                                                    f6.addListener(new RunnableC1016z6(i72, f6), (Executor) e6.f6803b.get());
                                                                }
                                                            } finally {
                                                            }
                                                        }
                                                        return;
                                                    }
                                                    return;
                                                default:
                                                    C0962t6 c0962t63 = this.f7466T;
                                                    L6 a9 = c0962t63.a();
                                                    C0952s5 c0952s54 = c0962t63.f7574b;
                                                    J6 b7 = c0952s54.f7556g.b();
                                                    m3.j jVar2 = c0952s54.f7553d;
                                                    boolean z7 = b7.j;
                                                    String str3 = a9.f7024b;
                                                    if (z7) {
                                                        boolean a10 = X2.D4.a(str3);
                                                        boolean z8 = b7.f6987i;
                                                        if (a10 && !z8) {
                                                            r3.N n5 = r3.N.f11627T;
                                                            return;
                                                        }
                                                        C1006y5 u5 = B5.u();
                                                        C0611j c0611j = a9.f7027e;
                                                        c0611j.getClass();
                                                        C1015z5 t3 = A5.t();
                                                        t3.e();
                                                        ((A5) t3.f7348T).u(c0611j.f5208b);
                                                        t3.e();
                                                        ((A5) t3.f7348T).v(c0611j.f5209c);
                                                        A5 a52 = (A5) t3.h();
                                                        u5.e();
                                                        ((B5) u5.f7348T).w(a52);
                                                        if (!X2.D4.a(str3)) {
                                                            u5.e();
                                                            ((B5) u5.f7348T).v(str3);
                                                        }
                                                        if (z8) {
                                                            u5.e();
                                                            ((B5) u5.f7348T).x(c0962t63.f7575c);
                                                        }
                                                        I5 i52 = (I5) jVar2.get();
                                                        B5 b52 = (B5) u5.h();
                                                        C0818e5 c0818e5 = i52.f6890a;
                                                        E2.j b8 = E2.j.b();
                                                        b8.f1353d = new P2(7, b52);
                                                        b8.f1350a = new C2.d[]{AbstractC0842h.f7343a};
                                                        b8.f1351b = false;
                                                        b2 = I5.b(c0818e5.d(0, b8.a()).g(r3.C.f11609S, new G2(i9, c0818e5, b52)));
                                                    } else {
                                                        if (X2.D4.a(str3)) {
                                                            r3.N n6 = r3.N.f11627T;
                                                            return;
                                                        }
                                                        I5 i53 = (I5) jVar2.get();
                                                        i53.getClass();
                                                        str3.getClass();
                                                        b2 = I5.b(i53.f6890a.e(str3));
                                                    }
                                                    r3.K.a(b2, G5.class, new C0918o6(i8, c0962t63), c0952s54.a());
                                                    return;
                                            }
                                        }
                                    });
                                }
                                if (this.f7580h.L()) {
                                    final int i8 = 2;
                                    ((r3.W) c0952s5.a()).execute(new Runnable(this) { // from class: com.google.android.gms.internal.measurement.n6

                                        /* renamed from: T, reason: collision with root package name */
                                        public final /* synthetic */ C0962t6 f7466T;

                                        {
                                            this.f7466T = this;
                                        }

                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            boolean z2;
                                            C0952s5 c0952s52;
                                            C0833g0 c0833g0;
                                            r3.F f6;
                                            C1697a b2;
                                            int i72 = 2;
                                            int i82 = 0;
                                            int i9 = 1;
                                            switch (i8) {
                                                case 0:
                                                    this.f7466T.b();
                                                    return;
                                                case 1:
                                                    C0962t6 c0962t6 = this.f7466T;
                                                    C0952s5 c0952s53 = c0962t6.f7574b;
                                                    String str = c0962t6.f7575c;
                                                    C0999x7 c0999x7 = AbstractC1007y6.f7679a;
                                                    C0833g0 c0833g02 = C0833g0.f7332U;
                                                    byte b4 = (byte) (((byte) 2) | 1);
                                                    Context context = c0952s53.f7551b;
                                                    Pattern pattern = AbstractC0800c7.f7279a;
                                                    u.o0 o0Var = new u.o0(context);
                                                    o0Var.k("phenotype");
                                                    o0Var.l("all_accounts.pb");
                                                    Uri m6 = o0Var.m();
                                                    if (m6 == null) {
                                                        throw new NullPointerException("Null uri");
                                                    }
                                                    C0799c6 u3 = C0799c6.u();
                                                    if (u3 == null) {
                                                        throw new NullPointerException("Null schema");
                                                    }
                                                    C0999x7 c0999x72 = AbstractC1007y6.f7679a;
                                                    c0999x72.getClass();
                                                    m3.g gVar = new m3.g(c0999x72);
                                                    byte b6 = (byte) (b4 | 2);
                                                    C1653d c1653d = n3.h.f11355T;
                                                    n3.w wVar = n3.w.f11380W;
                                                    if (b6 != 3) {
                                                        StringBuilder sb = new StringBuilder();
                                                        if ((b6 & 1) == 0) {
                                                            sb.append(" useGeneratedExtensionRegistry");
                                                        }
                                                        if ((2 & b6) == 0) {
                                                            sb.append(" enableTracing");
                                                        }
                                                        throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
                                                    }
                                                    C0919o7 c0919o7 = new C0919o7(m6, u3, gVar, wVar);
                                                    C.l lVar = AbstractC1007y6.f7681c;
                                                    if (lVar == null) {
                                                        synchronized (AbstractC1007y6.f7680b) {
                                                            try {
                                                                lVar = AbstractC1007y6.f7681c;
                                                                if (lVar == null) {
                                                                    HashMap hashMap = new HashMap();
                                                                    r3.S a3 = c0952s53.a();
                                                                    z2 = true;
                                                                    Y6 y6 = (Y6) c0952s53.f7555f.get();
                                                                    C0945r7 c0945r7 = C0945r7.f7536a;
                                                                    c0952s52 = c0952s53;
                                                                    X2.E4.c(!hashMap.containsKey("singleproc"), "There is already a factory registered for the ID %s", "singleproc");
                                                                    hashMap.put("singleproc", c0945r7);
                                                                    C.l lVar2 = new C.l();
                                                                    lVar2.f430T = new ConcurrentHashMap();
                                                                    a3.getClass();
                                                                    lVar2.f431U = a3;
                                                                    y6.getClass();
                                                                    lVar2.f432V = y6;
                                                                    lVar2.f433W = hashMap;
                                                                    X2.E4.b(!hashMap.isEmpty());
                                                                    lVar2.f429S = H5.f6875c;
                                                                    AbstractC1007y6.f7681c = lVar2;
                                                                    lVar = lVar2;
                                                                } else {
                                                                    z2 = true;
                                                                    c0952s52 = c0952s53;
                                                                }
                                                            } finally {
                                                            }
                                                        }
                                                    } else {
                                                        z2 = true;
                                                        c0952s52 = c0952s53;
                                                    }
                                                    ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) lVar.f430T;
                                                    Pair pair = (Pair) concurrentHashMap.get(m6);
                                                    if (pair == null) {
                                                        X2.E4.c(m6.isHierarchical(), "Uri must be hierarchical: %s", m6);
                                                        String lastPathSegment = m6.getLastPathSegment();
                                                        String str2 = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
                                                        if (lastPathSegment == null) {
                                                            lastPathSegment = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
                                                        }
                                                        int lastIndexOf = lastPathSegment.lastIndexOf(46);
                                                        X2.E4.c((lastIndexOf == -1 ? FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING : lastPathSegment.substring(lastIndexOf + 1)).equals("pb"), "Uri extension must be .pb: %s", m6);
                                                        C0945r7 c0945r72 = (C0945r7) ((HashMap) lVar.f433W).get("singleproc");
                                                        X2.E4.c(c0945r72 != null ? z2 : false, "No XDataStoreVariantFactory registered for ID %s", "singleproc");
                                                        String lastPathSegment2 = m6.getLastPathSegment();
                                                        if (lastPathSegment2 != null) {
                                                            str2 = lastPathSegment2;
                                                        }
                                                        int lastIndexOf2 = str2.lastIndexOf(46);
                                                        if (lastIndexOf2 != -1) {
                                                            str2 = str2.substring(0, lastIndexOf2);
                                                        }
                                                        C1714s g2 = r3.K.g(r3.K.d(m6), (H5) lVar.f429S, r3.C.f11609S);
                                                        c0945r72.getClass();
                                                        C1008y7 c1008y7 = new C1008y7(u3, C0783b0.a());
                                                        r3.N d4 = r3.K.d(m6);
                                                        C0833g0 c0833g03 = new C0833g0(19);
                                                        r3.S s6 = (r3.S) lVar.f431U;
                                                        Y6 y62 = (Y6) lVar.f432V;
                                                        C0981v7 c0981v7 = new C0981v7();
                                                        c0833g0 = c0833g02;
                                                        c0981v7.f7623i = new Object();
                                                        c0981v7.j = new n2.g();
                                                        c0981v7.f7617c = null;
                                                        c0981v7.f7615a = str2;
                                                        c0981v7.f7616b = r3.K.e(d4);
                                                        c0981v7.f7618d = c1008y7;
                                                        c0981v7.f7619e = new r3.X(s6);
                                                        c0981v7.f7620f = y62;
                                                        c0981v7.f7621g = gVar;
                                                        c0981v7.f7622h = c0833g03;
                                                        C0937q7 c0937q7 = new C0937q7(c0981v7, g2);
                                                        if (!wVar.isEmpty()) {
                                                            B6 b62 = new B6(z2 ? 1 : 0, wVar, s6);
                                                            synchronized (c0937q7.f7523g) {
                                                                c0937q7.f7525i.add(b62);
                                                            }
                                                        }
                                                        pair = Pair.create(c0937q7, c0919o7);
                                                        Pair pair2 = (Pair) concurrentHashMap.putIfAbsent(m6, pair);
                                                        if (pair2 != null) {
                                                            pair = pair2;
                                                        }
                                                    } else {
                                                        c0833g0 = c0833g02;
                                                    }
                                                    C0937q7 c0937q72 = (C0937q7) pair.first;
                                                    C0919o7 c0919o72 = (C0919o7) pair.second;
                                                    if (c0919o7.equals(c0919o72)) {
                                                        C1715t a6 = c0937q72.a(new C0944r6(1, str), c0952s52.a());
                                                        a6.addListener(new RunnableC0927p6(c0962t6, a6, 0), c0952s52.a());
                                                        return;
                                                    }
                                                    String a7 = X2.F4.a("ProtoDataStoreConfig<%s> doesn't match previous call [uri=%s] [%s]", C0799c6.class.getSimpleName(), m6);
                                                    X2.E4.c(m6.equals(c0919o72.f7479a), a7, "uri");
                                                    X2.E4.c(u3.equals(c0919o72.f7480b), a7, "schema");
                                                    X2.E4.c(gVar.equals(c0919o72.f7481c), a7, "handler");
                                                    X2.E4.c(wVar.equals(c0919o72.f7482d), a7, "migrations");
                                                    Object obj = c0833g0;
                                                    X2.E4.c(obj.equals(obj), a7, "variantConfig");
                                                    throw new IllegalArgumentException(X2.F4.a(a7, "unknown"));
                                                case 2:
                                                    C0962t6 c0962t62 = this.f7466T;
                                                    E6 e6 = c0962t62.f7574b.f7558i;
                                                    boolean z6 = c0962t62.f7577e;
                                                    C0936q6 c0936q6 = C0936q6.f7516a;
                                                    I6 i62 = (I6) e6.f6804c.get();
                                                    if (i62 == null && !z6) {
                                                        r3.N n4 = r3.N.f11627T;
                                                        return;
                                                    }
                                                    if ((e6.f6806e & 64) == 0) {
                                                        CopyOnWriteArrayList copyOnWriteArrayList = e6.f6807f;
                                                        synchronized (copyOnWriteArrayList) {
                                                            try {
                                                                int i10 = e6.f6806e;
                                                                if ((i10 & 64) == 0) {
                                                                    copyOnWriteArrayList.add(c0936q6);
                                                                    e6.f6806e = i10 | 64;
                                                                }
                                                            } finally {
                                                            }
                                                        }
                                                    }
                                                    if (e6.f6809h == null) {
                                                        synchronized (e6.f6808g) {
                                                            try {
                                                                if (e6.f6809h == null) {
                                                                    if (i62 == null) {
                                                                        i62 = C6.f6769a;
                                                                    }
                                                                    Context context2 = e6.f6802a;
                                                                    if (AbstractC0868j5.i(context2)) {
                                                                        r3.F a8 = ((I5) e6.f6805d.get()).a(new D6(e6, i62));
                                                                        e6.f6809h = a8;
                                                                        f6 = a8;
                                                                    } else {
                                                                        A6 a62 = A6.f6740T;
                                                                        m3.j jVar = e6.f6803b;
                                                                        r3.F g6 = r3.K.g(AbstractC0868j5.h(context2, Executors.callable(a62, null), (Executor) jVar.get()), new B6(i82, e6, i62), (Executor) jVar.get());
                                                                        e6.f6809h = g6;
                                                                        f6 = g6;
                                                                    }
                                                                    f6.addListener(new RunnableC1016z6(i72, f6), (Executor) e6.f6803b.get());
                                                                }
                                                            } finally {
                                                            }
                                                        }
                                                        return;
                                                    }
                                                    return;
                                                default:
                                                    C0962t6 c0962t63 = this.f7466T;
                                                    L6 a9 = c0962t63.a();
                                                    C0952s5 c0952s54 = c0962t63.f7574b;
                                                    J6 b7 = c0952s54.f7556g.b();
                                                    m3.j jVar2 = c0952s54.f7553d;
                                                    boolean z7 = b7.j;
                                                    String str3 = a9.f7024b;
                                                    if (z7) {
                                                        boolean a10 = X2.D4.a(str3);
                                                        boolean z8 = b7.f6987i;
                                                        if (a10 && !z8) {
                                                            r3.N n5 = r3.N.f11627T;
                                                            return;
                                                        }
                                                        C1006y5 u5 = B5.u();
                                                        C0611j c0611j = a9.f7027e;
                                                        c0611j.getClass();
                                                        C1015z5 t3 = A5.t();
                                                        t3.e();
                                                        ((A5) t3.f7348T).u(c0611j.f5208b);
                                                        t3.e();
                                                        ((A5) t3.f7348T).v(c0611j.f5209c);
                                                        A5 a52 = (A5) t3.h();
                                                        u5.e();
                                                        ((B5) u5.f7348T).w(a52);
                                                        if (!X2.D4.a(str3)) {
                                                            u5.e();
                                                            ((B5) u5.f7348T).v(str3);
                                                        }
                                                        if (z8) {
                                                            u5.e();
                                                            ((B5) u5.f7348T).x(c0962t63.f7575c);
                                                        }
                                                        I5 i52 = (I5) jVar2.get();
                                                        B5 b52 = (B5) u5.h();
                                                        C0818e5 c0818e5 = i52.f6890a;
                                                        E2.j b8 = E2.j.b();
                                                        b8.f1353d = new P2(7, b52);
                                                        b8.f1350a = new C2.d[]{AbstractC0842h.f7343a};
                                                        b8.f1351b = false;
                                                        b2 = I5.b(c0818e5.d(0, b8.a()).g(r3.C.f11609S, new G2(i9, c0818e5, b52)));
                                                    } else {
                                                        if (X2.D4.a(str3)) {
                                                            r3.N n6 = r3.N.f11627T;
                                                            return;
                                                        }
                                                        I5 i53 = (I5) jVar2.get();
                                                        i53.getClass();
                                                        str3.getClass();
                                                        b2 = I5.b(i53.f6890a.e(str3));
                                                    }
                                                    r3.K.a(b2, G5.class, new C0918o6(i82, c0962t63), c0952s54.a());
                                                    return;
                                            }
                                        }
                                    });
                                }
                            } else {
                                final int i9 = 0;
                                ((r3.W) c0952s5.a()).execute(new Runnable(this) { // from class: com.google.android.gms.internal.measurement.n6

                                    /* renamed from: T, reason: collision with root package name */
                                    public final /* synthetic */ C0962t6 f7466T;

                                    {
                                        this.f7466T = this;
                                    }

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        boolean z2;
                                        C0952s5 c0952s52;
                                        C0833g0 c0833g0;
                                        r3.F f6;
                                        C1697a b2;
                                        int i72 = 2;
                                        int i82 = 0;
                                        int i92 = 1;
                                        switch (i9) {
                                            case 0:
                                                this.f7466T.b();
                                                return;
                                            case 1:
                                                C0962t6 c0962t6 = this.f7466T;
                                                C0952s5 c0952s53 = c0962t6.f7574b;
                                                String str = c0962t6.f7575c;
                                                C0999x7 c0999x7 = AbstractC1007y6.f7679a;
                                                C0833g0 c0833g02 = C0833g0.f7332U;
                                                byte b4 = (byte) (((byte) 2) | 1);
                                                Context context = c0952s53.f7551b;
                                                Pattern pattern = AbstractC0800c7.f7279a;
                                                u.o0 o0Var = new u.o0(context);
                                                o0Var.k("phenotype");
                                                o0Var.l("all_accounts.pb");
                                                Uri m6 = o0Var.m();
                                                if (m6 == null) {
                                                    throw new NullPointerException("Null uri");
                                                }
                                                C0799c6 u3 = C0799c6.u();
                                                if (u3 == null) {
                                                    throw new NullPointerException("Null schema");
                                                }
                                                C0999x7 c0999x72 = AbstractC1007y6.f7679a;
                                                c0999x72.getClass();
                                                m3.g gVar = new m3.g(c0999x72);
                                                byte b6 = (byte) (b4 | 2);
                                                C1653d c1653d = n3.h.f11355T;
                                                n3.w wVar = n3.w.f11380W;
                                                if (b6 != 3) {
                                                    StringBuilder sb = new StringBuilder();
                                                    if ((b6 & 1) == 0) {
                                                        sb.append(" useGeneratedExtensionRegistry");
                                                    }
                                                    if ((2 & b6) == 0) {
                                                        sb.append(" enableTracing");
                                                    }
                                                    throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
                                                }
                                                C0919o7 c0919o7 = new C0919o7(m6, u3, gVar, wVar);
                                                C.l lVar = AbstractC1007y6.f7681c;
                                                if (lVar == null) {
                                                    synchronized (AbstractC1007y6.f7680b) {
                                                        try {
                                                            lVar = AbstractC1007y6.f7681c;
                                                            if (lVar == null) {
                                                                HashMap hashMap = new HashMap();
                                                                r3.S a3 = c0952s53.a();
                                                                z2 = true;
                                                                Y6 y6 = (Y6) c0952s53.f7555f.get();
                                                                C0945r7 c0945r7 = C0945r7.f7536a;
                                                                c0952s52 = c0952s53;
                                                                X2.E4.c(!hashMap.containsKey("singleproc"), "There is already a factory registered for the ID %s", "singleproc");
                                                                hashMap.put("singleproc", c0945r7);
                                                                C.l lVar2 = new C.l();
                                                                lVar2.f430T = new ConcurrentHashMap();
                                                                a3.getClass();
                                                                lVar2.f431U = a3;
                                                                y6.getClass();
                                                                lVar2.f432V = y6;
                                                                lVar2.f433W = hashMap;
                                                                X2.E4.b(!hashMap.isEmpty());
                                                                lVar2.f429S = H5.f6875c;
                                                                AbstractC1007y6.f7681c = lVar2;
                                                                lVar = lVar2;
                                                            } else {
                                                                z2 = true;
                                                                c0952s52 = c0952s53;
                                                            }
                                                        } finally {
                                                        }
                                                    }
                                                } else {
                                                    z2 = true;
                                                    c0952s52 = c0952s53;
                                                }
                                                ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) lVar.f430T;
                                                Pair pair = (Pair) concurrentHashMap.get(m6);
                                                if (pair == null) {
                                                    X2.E4.c(m6.isHierarchical(), "Uri must be hierarchical: %s", m6);
                                                    String lastPathSegment = m6.getLastPathSegment();
                                                    String str2 = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
                                                    if (lastPathSegment == null) {
                                                        lastPathSegment = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
                                                    }
                                                    int lastIndexOf = lastPathSegment.lastIndexOf(46);
                                                    X2.E4.c((lastIndexOf == -1 ? FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING : lastPathSegment.substring(lastIndexOf + 1)).equals("pb"), "Uri extension must be .pb: %s", m6);
                                                    C0945r7 c0945r72 = (C0945r7) ((HashMap) lVar.f433W).get("singleproc");
                                                    X2.E4.c(c0945r72 != null ? z2 : false, "No XDataStoreVariantFactory registered for ID %s", "singleproc");
                                                    String lastPathSegment2 = m6.getLastPathSegment();
                                                    if (lastPathSegment2 != null) {
                                                        str2 = lastPathSegment2;
                                                    }
                                                    int lastIndexOf2 = str2.lastIndexOf(46);
                                                    if (lastIndexOf2 != -1) {
                                                        str2 = str2.substring(0, lastIndexOf2);
                                                    }
                                                    C1714s g2 = r3.K.g(r3.K.d(m6), (H5) lVar.f429S, r3.C.f11609S);
                                                    c0945r72.getClass();
                                                    C1008y7 c1008y7 = new C1008y7(u3, C0783b0.a());
                                                    r3.N d4 = r3.K.d(m6);
                                                    C0833g0 c0833g03 = new C0833g0(19);
                                                    r3.S s6 = (r3.S) lVar.f431U;
                                                    Y6 y62 = (Y6) lVar.f432V;
                                                    C0981v7 c0981v7 = new C0981v7();
                                                    c0833g0 = c0833g02;
                                                    c0981v7.f7623i = new Object();
                                                    c0981v7.j = new n2.g();
                                                    c0981v7.f7617c = null;
                                                    c0981v7.f7615a = str2;
                                                    c0981v7.f7616b = r3.K.e(d4);
                                                    c0981v7.f7618d = c1008y7;
                                                    c0981v7.f7619e = new r3.X(s6);
                                                    c0981v7.f7620f = y62;
                                                    c0981v7.f7621g = gVar;
                                                    c0981v7.f7622h = c0833g03;
                                                    C0937q7 c0937q7 = new C0937q7(c0981v7, g2);
                                                    if (!wVar.isEmpty()) {
                                                        B6 b62 = new B6(z2 ? 1 : 0, wVar, s6);
                                                        synchronized (c0937q7.f7523g) {
                                                            c0937q7.f7525i.add(b62);
                                                        }
                                                    }
                                                    pair = Pair.create(c0937q7, c0919o7);
                                                    Pair pair2 = (Pair) concurrentHashMap.putIfAbsent(m6, pair);
                                                    if (pair2 != null) {
                                                        pair = pair2;
                                                    }
                                                } else {
                                                    c0833g0 = c0833g02;
                                                }
                                                C0937q7 c0937q72 = (C0937q7) pair.first;
                                                C0919o7 c0919o72 = (C0919o7) pair.second;
                                                if (c0919o7.equals(c0919o72)) {
                                                    C1715t a6 = c0937q72.a(new C0944r6(1, str), c0952s52.a());
                                                    a6.addListener(new RunnableC0927p6(c0962t6, a6, 0), c0952s52.a());
                                                    return;
                                                }
                                                String a7 = X2.F4.a("ProtoDataStoreConfig<%s> doesn't match previous call [uri=%s] [%s]", C0799c6.class.getSimpleName(), m6);
                                                X2.E4.c(m6.equals(c0919o72.f7479a), a7, "uri");
                                                X2.E4.c(u3.equals(c0919o72.f7480b), a7, "schema");
                                                X2.E4.c(gVar.equals(c0919o72.f7481c), a7, "handler");
                                                X2.E4.c(wVar.equals(c0919o72.f7482d), a7, "migrations");
                                                Object obj = c0833g0;
                                                X2.E4.c(obj.equals(obj), a7, "variantConfig");
                                                throw new IllegalArgumentException(X2.F4.a(a7, "unknown"));
                                            case 2:
                                                C0962t6 c0962t62 = this.f7466T;
                                                E6 e6 = c0962t62.f7574b.f7558i;
                                                boolean z6 = c0962t62.f7577e;
                                                C0936q6 c0936q6 = C0936q6.f7516a;
                                                I6 i62 = (I6) e6.f6804c.get();
                                                if (i62 == null && !z6) {
                                                    r3.N n4 = r3.N.f11627T;
                                                    return;
                                                }
                                                if ((e6.f6806e & 64) == 0) {
                                                    CopyOnWriteArrayList copyOnWriteArrayList = e6.f6807f;
                                                    synchronized (copyOnWriteArrayList) {
                                                        try {
                                                            int i10 = e6.f6806e;
                                                            if ((i10 & 64) == 0) {
                                                                copyOnWriteArrayList.add(c0936q6);
                                                                e6.f6806e = i10 | 64;
                                                            }
                                                        } finally {
                                                        }
                                                    }
                                                }
                                                if (e6.f6809h == null) {
                                                    synchronized (e6.f6808g) {
                                                        try {
                                                            if (e6.f6809h == null) {
                                                                if (i62 == null) {
                                                                    i62 = C6.f6769a;
                                                                }
                                                                Context context2 = e6.f6802a;
                                                                if (AbstractC0868j5.i(context2)) {
                                                                    r3.F a8 = ((I5) e6.f6805d.get()).a(new D6(e6, i62));
                                                                    e6.f6809h = a8;
                                                                    f6 = a8;
                                                                } else {
                                                                    A6 a62 = A6.f6740T;
                                                                    m3.j jVar = e6.f6803b;
                                                                    r3.F g6 = r3.K.g(AbstractC0868j5.h(context2, Executors.callable(a62, null), (Executor) jVar.get()), new B6(i82, e6, i62), (Executor) jVar.get());
                                                                    e6.f6809h = g6;
                                                                    f6 = g6;
                                                                }
                                                                f6.addListener(new RunnableC1016z6(i72, f6), (Executor) e6.f6803b.get());
                                                            }
                                                        } finally {
                                                        }
                                                    }
                                                    return;
                                                }
                                                return;
                                            default:
                                                C0962t6 c0962t63 = this.f7466T;
                                                L6 a9 = c0962t63.a();
                                                C0952s5 c0952s54 = c0962t63.f7574b;
                                                J6 b7 = c0952s54.f7556g.b();
                                                m3.j jVar2 = c0952s54.f7553d;
                                                boolean z7 = b7.j;
                                                String str3 = a9.f7024b;
                                                if (z7) {
                                                    boolean a10 = X2.D4.a(str3);
                                                    boolean z8 = b7.f6987i;
                                                    if (a10 && !z8) {
                                                        r3.N n5 = r3.N.f11627T;
                                                        return;
                                                    }
                                                    C1006y5 u5 = B5.u();
                                                    C0611j c0611j = a9.f7027e;
                                                    c0611j.getClass();
                                                    C1015z5 t3 = A5.t();
                                                    t3.e();
                                                    ((A5) t3.f7348T).u(c0611j.f5208b);
                                                    t3.e();
                                                    ((A5) t3.f7348T).v(c0611j.f5209c);
                                                    A5 a52 = (A5) t3.h();
                                                    u5.e();
                                                    ((B5) u5.f7348T).w(a52);
                                                    if (!X2.D4.a(str3)) {
                                                        u5.e();
                                                        ((B5) u5.f7348T).v(str3);
                                                    }
                                                    if (z8) {
                                                        u5.e();
                                                        ((B5) u5.f7348T).x(c0962t63.f7575c);
                                                    }
                                                    I5 i52 = (I5) jVar2.get();
                                                    B5 b52 = (B5) u5.h();
                                                    C0818e5 c0818e5 = i52.f6890a;
                                                    E2.j b8 = E2.j.b();
                                                    b8.f1353d = new P2(7, b52);
                                                    b8.f1350a = new C2.d[]{AbstractC0842h.f7343a};
                                                    b8.f1351b = false;
                                                    b2 = I5.b(c0818e5.d(0, b8.a()).g(r3.C.f11609S, new G2(i92, c0818e5, b52)));
                                                } else {
                                                    if (X2.D4.a(str3)) {
                                                        r3.N n6 = r3.N.f11627T;
                                                        return;
                                                    }
                                                    I5 i53 = (I5) jVar2.get();
                                                    i53.getClass();
                                                    str3.getClass();
                                                    b2 = I5.b(i53.f6890a.e(str3));
                                                }
                                                r3.K.a(b2, G5.class, new C0918o6(i82, c0962t63), c0952s54.a());
                                                return;
                                        }
                                    }
                                });
                                l6 = new L6(N6.A(), H5.f7027e);
                                if (this.f7577e || l6.f7027e.f5209c != 17) {
                                    this.f7573a = l6;
                                }
                            }
                        }
                        l6 = H5;
                        if (this.f7577e) {
                        }
                        this.f7573a = l6;
                    } catch (Throwable th) {
                        StrictMode.setThreadPolicy(allowThreadDiskWrites);
                        throw th;
                    }
                }
            } finally {
            }
        }
        return l6;
    }

    public final void b() {
        B.B0 b02 = this.f7580h;
        C0952s5 c0952s5 = (C0952s5) b02.f63T;
        I5 i5 = (I5) c0952s5.f7553d.get();
        i5.getClass();
        String str = (String) b02.f65V;
        str.getClass();
        C0818e5 c0818e5 = i5.f6890a;
        E2.j b2 = E2.j.b();
        b2.f1353d = new C0989w6(str, 1);
        C1715t f6 = r3.K.f(I5.b(c0818e5.d(0, b2.a()).f(r3.C.f11609S, new C0833g0(13))), C0804d1.f7291V, c0952s5.a());
        C0918o6 c0918o6 = new C0918o6(1, b02);
        C0952s5 c0952s52 = this.f7574b;
        r3.K.g(f6, c0918o6, c0952s52.a()).addListener(new RunnableC0927p6(this, f6, 1), c0952s52.a());
    }
}
