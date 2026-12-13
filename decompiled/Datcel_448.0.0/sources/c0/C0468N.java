package c0;

import Q7.C0240t;
import Q7.InterfaceC0239s;
import Q7.z0;
import a1.C0355g;
import a7.C0363a;
import java.util.List;
import o4.AbstractC1032b;
import x7.C1496e;
import x7.C1498g;
import x7.C1499h;
import x7.C1502k;
import z7.InterfaceC1572f;

/* renamed from: c0.N, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0468N implements InterfaceC0494h {

    /* renamed from: a, reason: collision with root package name */
    public final C0472S f9544a;

    /* renamed from: b, reason: collision with root package name */
    public final C0355g f9545b;

    /* renamed from: c, reason: collision with root package name */
    public final Q7.C f9546c;

    /* renamed from: f, reason: collision with root package name */
    public int f9549f;

    /* renamed from: t, reason: collision with root package name */
    public z0 f9550t;

    /* renamed from: v, reason: collision with root package name */
    public final J5.B f9552v;

    /* renamed from: y, reason: collision with root package name */
    public final J5.B f9555y;

    /* renamed from: d, reason: collision with root package name */
    public final L5.c f9547d = new L5.c((I7.p) new C0511t(this, null));

    /* renamed from: e, reason: collision with root package name */
    public final Z7.d f9548e = new Z7.d();

    /* renamed from: u, reason: collision with root package name */
    public final C0363a f9551u = new C0363a(2);

    /* renamed from: w, reason: collision with root package name */
    public final C1499h f9553w = AbstractC1032b.D(new C0504m(this, 1));

    /* renamed from: x, reason: collision with root package name */
    public final C1499h f9554x = AbstractC1032b.D(new C0504m(this, 0));

    public C0468N(C0472S c0472s, List list, C0355g c0355g, Q7.C c3) {
        this.f9544a = c0472s;
        this.f9545b = c0355g;
        this.f9546c = c3;
        this.f9552v = new J5.B(this, list);
        this.f9555y = new J5.B(c3, new S7.p(this, 2), new C0465K(this, null));
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0053 A[Catch: all -> 0x005d, TryCatch #0 {all -> 0x005d, blocks: (B:12:0x004b, B:14:0x0053, B:16:0x0057, B:17:0x005a), top: B:11:0x004b }] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(C0468N c0468n, B7.c cVar) {
        C0512u c0512u;
        int i9;
        Z7.d dVar;
        int i10;
        c0468n.getClass();
        try {
            if (cVar instanceof C0512u) {
                c0512u = (C0512u) cVar;
                int i11 = c0512u.f9688e;
                if ((i11 & Integer.MIN_VALUE) != 0) {
                    c0512u.f9688e = i11 - Integer.MIN_VALUE;
                    Object obj = c0512u.f9686c;
                    A7.a aVar = A7.a.f168a;
                    i9 = c0512u.f9688e;
                    if (i9 != 0) {
                        p8.a.B(obj);
                        c0512u.f9684a = c0468n;
                        dVar = c0468n.f9548e;
                        c0512u.f9685b = dVar;
                        c0512u.f9688e = 1;
                        if (dVar.c(c0512u) == aVar) {
                            return aVar;
                        }
                    } else {
                        if (i9 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        Z7.d dVar2 = c0512u.f9685b;
                        C0468N c0468n2 = c0512u.f9684a;
                        p8.a.B(obj);
                        dVar = dVar2;
                        c0468n = c0468n2;
                    }
                    i10 = c0468n.f9549f - 1;
                    c0468n.f9549f = i10;
                    if (i10 == 0) {
                        z0 z0Var = c0468n.f9550t;
                        if (z0Var != null) {
                            z0Var.cancel(null);
                        }
                        c0468n.f9550t = null;
                    }
                    dVar.e(null);
                    return C1502k.f17666a;
                }
            }
            i10 = c0468n.f9549f - 1;
            c0468n.f9549f = i10;
            if (i10 == 0) {
            }
            dVar.e(null);
            return C1502k.f17666a;
        } catch (Throwable th) {
            dVar.e(null);
            throw th;
        }
        c0512u = new C0512u(c0468n, cVar);
        Object obj2 = c0512u.f9686c;
        A7.a aVar2 = A7.a.f168a;
        i9 = c0512u.f9688e;
        if (i9 != 0) {
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:0|1|(2:3|(6:5|6|(7:55|(1:(1:(1:59)(2:61|62))(3:63|64|65))(1:66)|60|17|(1:19)(1:23)|20|21)(5:8|9|10|(3:12|13|14)(3:30|(1:32)(1:53)|(2:34|(2:36|(1:38))(2:45|46))(2:47|(2:49|50)(2:51|52)))|24)|39|40|41))|68|6|(0)(0)|39|40|41|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0079, code lost:
    
        if (r9 == r1) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x007c, code lost:
    
        r8 = r11;
        r11 = r9;
        r9 = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00bd, code lost:
    
        if (r9 != r1) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00c0, code lost:
    
        r9 = th;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0027 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0055  */
    /* JADX WARN: Type inference failed for: r2v3, types: [B7.i, I7.p] */
    /* JADX WARN: Type inference failed for: r2v9, types: [B7.i, I7.p] */
    /* JADX WARN: Type inference failed for: r9v12 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object b(C0468N c0468n, C0479Z c0479z, B7.c cVar) {
        C0514w c0514w;
        int i9;
        InterfaceC0239s interfaceC0239s;
        C0240t c0240t;
        C0468N c0468n2;
        Object b9;
        InterfaceC0239s interfaceC0239s2;
        Throwable a2;
        c0468n.getClass();
        if (cVar instanceof C0514w) {
            c0514w = (C0514w) cVar;
            int i10 = c0514w.f9696f;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c0514w.f9696f = i10 - Integer.MIN_VALUE;
                Object obj = c0514w.f9694d;
                A7.a aVar = A7.a.f168a;
                i9 = c0514w.f9696f;
                boolean z8 = true;
                if (i9 == 0) {
                    try {
                        if (i9 == 1) {
                            interfaceC0239s = (InterfaceC0239s) c0514w.f9691a;
                        } else if (i9 == 2) {
                            C0240t c0240t2 = c0514w.f9693c;
                            C0468N c0468n3 = c0514w.f9692b;
                            C0479Z c0479z2 = (C0479Z) c0514w.f9691a;
                            p8.a.B(obj);
                            c0240t = c0240t2;
                            c0468n2 = c0468n3;
                            c0479z = c0479z2;
                        } else {
                            if (i9 != 3) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            interfaceC0239s = (InterfaceC0239s) c0514w.f9691a;
                        }
                        p8.a.B(obj);
                        interfaceC0239s2 = interfaceC0239s;
                    } catch (Throwable th) {
                        th = th;
                        obj = p8.a.e(th);
                        interfaceC0239s2 = c0468n;
                        a2 = C1498g.a(obj);
                        C0240t c0240t3 = (C0240t) interfaceC0239s2;
                        if (a2 == null) {
                        }
                        return C1502k.f17666a;
                    }
                    a2 = C1498g.a(obj);
                    C0240t c0240t32 = (C0240t) interfaceC0239s2;
                    if (a2 == null) {
                        c0240t32.C(obj);
                    } else {
                        c0240t32.O(a2);
                    }
                    return C1502k.f17666a;
                }
                p8.a.B(obj);
                c0240t = c0479z.f9593b;
                try {
                    AbstractC0495h0 t5 = c0468n.f9551u.t();
                    if (t5 instanceof C0484c) {
                        ?? r22 = c0479z.f9592a;
                        z7.k kVar = c0479z.f9595d;
                        c0514w.f9691a = c0240t;
                        c0514w.f9696f = 1;
                        try {
                            b9 = c0468n.g().b(new C0463I(c0468n, kVar, r22, null), c0514w);
                        } catch (Throwable th2) {
                            th = th2;
                            th = th;
                            c0468n = c0240t;
                            obj = p8.a.e(th);
                            interfaceC0239s2 = c0468n;
                            a2 = C1498g.a(obj);
                            C0240t c0240t322 = (C0240t) interfaceC0239s2;
                            if (a2 == null) {
                            }
                            return C1502k.f17666a;
                        }
                    } else {
                        if (!(t5 instanceof C0481a0)) {
                            z8 = t5 instanceof C0497i0;
                        }
                        if (!z8) {
                            if (t5 instanceof C0478Y) {
                                throw ((C0478Y) t5).f9591b;
                            }
                            throw new B6.b();
                        }
                        if (t5 != c0479z.f9594c) {
                            kotlin.jvm.internal.k.d(t5, "null cannot be cast to non-null type androidx.datastore.core.ReadException<T of androidx.datastore.core.DataStoreImpl.handleUpdate$lambda$2>");
                            throw ((C0481a0) t5).f9596b;
                        }
                        c0514w.f9691a = c0479z;
                        c0514w.f9692b = c0468n;
                        c0514w.f9693c = c0240t;
                        c0514w.f9696f = 2;
                        Object h9 = c0468n.h(c0514w);
                        c0468n2 = c0468n;
                        if (h9 == aVar) {
                        }
                    }
                    return aVar;
                } catch (Throwable th3) {
                    th = th3;
                    c0468n = c0240t;
                    obj = p8.a.e(th);
                    interfaceC0239s2 = c0468n;
                    a2 = C1498g.a(obj);
                    C0240t c0240t3222 = (C0240t) interfaceC0239s2;
                    if (a2 == null) {
                    }
                    return C1502k.f17666a;
                }
                ?? r23 = c0479z.f9592a;
                z7.k kVar2 = c0479z.f9595d;
                c0514w.f9691a = c0240t;
                c0514w.f9692b = null;
                c0514w.f9693c = null;
                c0514w.f9696f = 3;
                b9 = c0468n2.g().b(new C0463I(c0468n2, kVar2, r23, null), c0514w);
            }
        }
        c0514w = new C0514w(c0468n, cVar);
        Object obj2 = c0514w.f9694d;
        A7.a aVar2 = A7.a.f168a;
        i9 = c0514w.f9696f;
        boolean z82 = true;
        if (i9 == 0) {
        }
        ?? r232 = c0479z.f9592a;
        z7.k kVar22 = c0479z.f9595d;
        c0514w.f9691a = c0240t;
        c0514w.f9692b = null;
        c0514w.f9693c = null;
        c0514w.f9696f = 3;
        b9 = c0468n2.g().b(new C0463I(c0468n2, kVar22, r232, null), c0514w);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0052 A[Catch: all -> 0x0060, TRY_LEAVE, TryCatch #0 {all -> 0x0060, blocks: (B:12:0x004b, B:14:0x0052), top: B:11:0x004b }] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object d(C0468N c0468n, B7.c cVar) {
        C0515x c0515x;
        int i9;
        Z7.d dVar;
        int i10;
        c0468n.getClass();
        try {
            if (cVar instanceof C0515x) {
                c0515x = (C0515x) cVar;
                int i11 = c0515x.f9701e;
                if ((i11 & Integer.MIN_VALUE) != 0) {
                    c0515x.f9701e = i11 - Integer.MIN_VALUE;
                    Object obj = c0515x.f9699c;
                    A7.a aVar = A7.a.f168a;
                    i9 = c0515x.f9701e;
                    if (i9 != 0) {
                        p8.a.B(obj);
                        c0515x.f9697a = c0468n;
                        dVar = c0468n.f9548e;
                        c0515x.f9698b = dVar;
                        c0515x.f9701e = 1;
                        if (dVar.c(c0515x) == aVar) {
                            return aVar;
                        }
                    } else {
                        if (i9 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        Z7.d dVar2 = c0515x.f9698b;
                        C0468N c0468n2 = c0515x.f9697a;
                        p8.a.B(obj);
                        dVar = dVar2;
                        c0468n = c0468n2;
                    }
                    i10 = c0468n.f9549f + 1;
                    c0468n.f9549f = i10;
                    if (i10 == 1) {
                        c0468n.f9550t = Q7.E.p(c0468n.f9546c, new C0516y(c0468n, null));
                    }
                    dVar.e(null);
                    return C1502k.f17666a;
                }
            }
            i10 = c0468n.f9549f + 1;
            c0468n.f9549f = i10;
            if (i10 == 1) {
            }
            dVar.e(null);
            return C1502k.f17666a;
        } catch (Throwable th) {
            dVar.e(null);
            throw th;
        }
        c0515x = new C0515x(c0468n, cVar);
        Object obj2 = c0515x.f9699c;
        A7.a aVar2 = A7.a.f168a;
        i9 = c0515x.f9701e;
        if (i9 != 0) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object e(C0468N c0468n, boolean z8, InterfaceC1572f interfaceC1572f) {
        C0455A c0455a;
        A7.a aVar;
        int i9;
        C0468N c0468n2;
        AbstractC0495h0 abstractC0495h0;
        boolean z9;
        C0468N c0468n3;
        C1496e c1496e;
        c0468n.getClass();
        if (interfaceC1572f instanceof C0455A) {
            c0455a = (C0455A) interfaceC1572f;
            int i10 = c0455a.f9488f;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c0455a.f9488f = i10 - Integer.MIN_VALUE;
                Object obj = c0455a.f9486d;
                aVar = A7.a.f168a;
                i9 = c0455a.f9488f;
                if (i9 != 0) {
                    p8.a.B(obj);
                    AbstractC0495h0 t5 = c0468n.f9551u.t();
                    if (t5 instanceof C0497i0) {
                        throw new IllegalStateException("This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542");
                    }
                    C0493g0 g2 = c0468n.g();
                    c0455a.f9483a = c0468n;
                    c0455a.f9484b = t5;
                    c0455a.f9485c = z8;
                    c0455a.f9488f = 1;
                    Integer a2 = g2.a();
                    if (a2 != aVar) {
                        c0468n2 = c0468n;
                        abstractC0495h0 = t5;
                        obj = a2;
                    }
                    return aVar;
                }
                if (i9 != 1) {
                    if (i9 == 2) {
                        c0468n3 = c0455a.f9483a;
                        p8.a.B(obj);
                        c1496e = (C1496e) obj;
                        AbstractC0495h0 abstractC0495h02 = (AbstractC0495h0) c1496e.f17658a;
                        if (((Boolean) c1496e.f17659b).booleanValue()) {
                        }
                        return abstractC0495h02;
                    }
                    if (i9 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    c0468n3 = c0455a.f9483a;
                    p8.a.B(obj);
                    c1496e = (C1496e) obj;
                    AbstractC0495h0 abstractC0495h022 = (AbstractC0495h0) c1496e.f17658a;
                    if (((Boolean) c1496e.f17659b).booleanValue()) {
                        c0468n3.f9551u.A(abstractC0495h022);
                    }
                    return abstractC0495h022;
                }
                z8 = c0455a.f9485c;
                abstractC0495h0 = c0455a.f9484b;
                c0468n2 = c0455a.f9483a;
                p8.a.B(obj);
                int intValue = ((Number) obj).intValue();
                z9 = abstractC0495h0 instanceof C0484c;
                int i11 = !z9 ? abstractC0495h0.f9634a : -1;
                if (!z9 && intValue == i11) {
                    return abstractC0495h0;
                }
                if (z8) {
                    C0493g0 g9 = c0468n2.g();
                    C0457C c0457c = new C0457C(c0468n2, i11, null);
                    c0455a.f9483a = c0468n2;
                    c0455a.f9484b = null;
                    c0455a.f9488f = 3;
                    obj = g9.c(c0457c, c0455a);
                    if (obj != aVar) {
                        c0468n3 = c0468n2;
                        c1496e = (C1496e) obj;
                        AbstractC0495h0 abstractC0495h0222 = (AbstractC0495h0) c1496e.f17658a;
                        if (((Boolean) c1496e.f17659b).booleanValue()) {
                        }
                        return abstractC0495h0222;
                    }
                } else {
                    C0493g0 g10 = c0468n2.g();
                    C0456B c0456b = new C0456B(c0468n2, null);
                    c0455a.f9483a = c0468n2;
                    c0455a.f9484b = null;
                    c0455a.f9488f = 2;
                    obj = g10.b(c0456b, c0455a);
                    if (obj != aVar) {
                        c0468n3 = c0468n2;
                        c1496e = (C1496e) obj;
                        AbstractC0495h0 abstractC0495h02222 = (AbstractC0495h0) c1496e.f17658a;
                        if (((Boolean) c1496e.f17659b).booleanValue()) {
                        }
                        return abstractC0495h02222;
                    }
                }
                return aVar;
            }
        }
        c0455a = new C0455A(c0468n, interfaceC1572f);
        Object obj2 = c0455a.f9486d;
        aVar = A7.a.f168a;
        i9 = c0455a.f9488f;
        if (i9 != 0) {
        }
        int intValue2 = ((Number) obj2).intValue();
        z9 = abstractC0495h0 instanceof C0484c;
        if (!z9) {
        }
        if (!z9) {
        }
        if (z8) {
        }
        return aVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:42:0x013f, code lost:
    
        if (r10 != r1) goto L70;
     */
    /* JADX WARN: Removed duplicated region for block: B:12:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00e9 A[Catch: b -> 0x00aa, TryCatch #0 {b -> 0x00aa, blocks: (B:36:0x00a5, B:37:0x0142, B:40:0x00b3, B:41:0x0125, B:54:0x00d0, B:56:0x00e9, B:57:0x00ed, B:62:0x00d9, B:65:0x0113), top: B:7:0x0023 }] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object f(C0468N c0468n, boolean z8, B7.c cVar) {
        C0458D c0458d;
        Integer a2;
        Object obj;
        C0468N c0468n2;
        int i9;
        C0482b c0482b;
        Object b9;
        kotlin.jvm.internal.q qVar;
        kotlin.jvm.internal.r rVar;
        c0468n.getClass();
        try {
            if (cVar instanceof C0458D) {
                c0458d = (C0458D) cVar;
                int i10 = c0458d.f9505v;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    c0458d.f9505v = i10 - Integer.MIN_VALUE;
                    Object obj2 = c0458d.f9503t;
                    A7.a aVar = A7.a.f168a;
                    switch (c0458d.f9505v) {
                        case 0:
                            p8.a.B(obj2);
                            if (!z8) {
                                C0493g0 g2 = c0468n.g();
                                c0458d.f9497a = c0468n;
                                c0458d.f9501e = z8;
                                c0458d.f9505v = 3;
                                obj2 = g2.a();
                                if (obj2 == aVar) {
                                }
                                int intValue = ((Number) obj2).intValue();
                                C0493g0 g9 = c0468n.g();
                                C0459E c0459e = new C0459E(c0468n, intValue, null);
                                c0458d.f9497a = c0468n;
                                c0458d.f9501e = z8;
                                c0458d.f9505v = 4;
                                obj2 = g9.c(c0459e, c0458d);
                                break;
                            } else {
                                c0458d.f9497a = c0468n;
                                c0458d.f9501e = z8;
                                c0458d.f9505v = 1;
                                obj2 = c0468n.i(c0458d);
                                if (obj2 == aVar) {
                                }
                                int hashCode = obj2 != null ? obj2.hashCode() : 0;
                                C0493g0 g10 = c0468n.g();
                                c0458d.f9497a = c0468n;
                                c0458d.f9498b = obj2;
                                c0458d.f9501e = z8;
                                c0458d.f9502f = hashCode;
                                c0458d.f9505v = 2;
                                a2 = g10.a();
                                if (a2 != aVar) {
                                    obj = obj2;
                                    obj2 = a2;
                                    c0468n2 = c0468n;
                                    i9 = hashCode;
                                    return new C0484c(obj, i9, ((Number) obj2).intValue());
                                }
                            }
                            return aVar;
                        case 1:
                            z8 = c0458d.f9501e;
                            c0468n = (C0468N) c0458d.f9497a;
                            p8.a.B(obj2);
                            if (obj2 != null) {
                            }
                            C0493g0 g102 = c0468n.g();
                            c0458d.f9497a = c0468n;
                            c0458d.f9498b = obj2;
                            c0458d.f9501e = z8;
                            c0458d.f9502f = hashCode;
                            c0458d.f9505v = 2;
                            a2 = g102.a();
                            if (a2 != aVar) {
                            }
                            return aVar;
                        case 2:
                            i9 = c0458d.f9502f;
                            z8 = c0458d.f9501e;
                            obj = c0458d.f9498b;
                            c0468n2 = (C0468N) c0458d.f9497a;
                            try {
                                p8.a.B(obj2);
                                return new C0484c(obj, i9, ((Number) obj2).intValue());
                            } catch (C0482b e9) {
                                e = e9;
                                c0468n = c0468n2;
                                kotlin.jvm.internal.r rVar2 = new kotlin.jvm.internal.r();
                                C0355g c0355g = c0468n.f9545b;
                                c0458d.f9497a = c0468n;
                                c0458d.f9498b = e;
                                c0458d.f9499c = rVar2;
                                c0458d.f9500d = rVar2;
                                c0458d.f9501e = z8;
                                c0458d.f9505v = 5;
                                throw e;
                            }
                        case 3:
                            z8 = c0458d.f9501e;
                            c0468n = (C0468N) c0458d.f9497a;
                            p8.a.B(obj2);
                            int intValue2 = ((Number) obj2).intValue();
                            C0493g0 g92 = c0468n.g();
                            C0459E c0459e2 = new C0459E(c0468n, intValue2, null);
                            c0458d.f9497a = c0468n;
                            c0458d.f9501e = z8;
                            c0458d.f9505v = 4;
                            obj2 = g92.c(c0459e2, c0458d);
                            break;
                        case 4:
                            boolean z9 = c0458d.f9501e;
                            p8.a.B(obj2);
                            return (C0484c) obj2;
                        case 5:
                            boolean z10 = c0458d.f9501e;
                            kotlin.jvm.internal.r rVar3 = c0458d.f9500d;
                            kotlin.jvm.internal.r rVar4 = (kotlin.jvm.internal.r) c0458d.f9499c;
                            C0482b c0482b2 = (C0482b) c0458d.f9498b;
                            C0468N c0468n3 = (C0468N) c0458d.f9497a;
                            p8.a.B(obj2);
                            rVar3.f13730a = obj2;
                            kotlin.jvm.internal.q qVar2 = new kotlin.jvm.internal.q();
                            try {
                                C0460F c0460f = new C0460F(rVar4, c0468n3, qVar2, null);
                                c0458d.f9497a = c0482b2;
                                c0458d.f9498b = rVar4;
                                c0458d.f9499c = qVar2;
                                c0458d.f9500d = null;
                                c0458d.f9505v = 6;
                                if (z10) {
                                    c0468n3.getClass();
                                    b9 = c0460f.invoke(c0458d);
                                } else {
                                    b9 = c0468n3.g().b(new C0513v(c0460f, null), c0458d);
                                }
                                if (b9 != aVar) {
                                    qVar = qVar2;
                                    rVar = rVar4;
                                    Object obj3 = rVar.f13730a;
                                    return new C0484c(obj3, obj3 != null ? obj3.hashCode() : 0, qVar.f13729a);
                                }
                                return aVar;
                            } catch (Throwable th) {
                                th = th;
                                c0482b = c0482b2;
                                android.support.v4.media.session.b.a(c0482b, th);
                                throw c0482b;
                            }
                        case 6:
                            qVar = (kotlin.jvm.internal.q) c0458d.f9499c;
                            rVar = (kotlin.jvm.internal.r) c0458d.f9498b;
                            c0482b = (C0482b) c0458d.f9497a;
                            try {
                                p8.a.B(obj2);
                                Object obj32 = rVar.f13730a;
                                return new C0484c(obj32, obj32 != null ? obj32.hashCode() : 0, qVar.f13729a);
                            } catch (Throwable th2) {
                                th = th2;
                                android.support.v4.media.session.b.a(c0482b, th);
                                throw c0482b;
                            }
                        default:
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                }
            }
            switch (c0458d.f9505v) {
            }
        } catch (C0482b e10) {
            e = e10;
        }
        c0458d = new C0458D(c0468n, cVar);
        Object obj22 = c0458d.f9503t;
        A7.a aVar2 = A7.a.f168a;
    }

    @Override // c0.InterfaceC0494h
    public final Object c(I7.p pVar, B7.i iVar) {
        C0503l0 c0503l0 = (C0503l0) iVar.getContext().get(C0501k0.f9653a);
        if (c0503l0 != null) {
            c0503l0.a(this);
        }
        return Q7.E.x(new C0503l0(c0503l0, this), new C0464J(this, pVar, null), iVar);
    }

    public final C0493g0 g() {
        return (C0493g0) this.f9554x.getValue();
    }

    @Override // c0.InterfaceC0494h
    public final T7.d getData() {
        return this.f9547d;
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0063, code lost:
    
        if (r4.B(r0) != r1) goto L28;
     */
    /* JADX WARN: Removed duplicated region for block: B:31:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object h(B7.c cVar) {
        C0517z c0517z;
        int i9;
        C0468N c0468n;
        int intValue;
        int i10;
        Throwable th;
        C0468N c0468n2;
        try {
            if (cVar instanceof C0517z) {
                c0517z = (C0517z) cVar;
                int i11 = c0517z.f9708e;
                if ((i11 & Integer.MIN_VALUE) != 0) {
                    c0517z.f9708e = i11 - Integer.MIN_VALUE;
                    Object obj = c0517z.f9706c;
                    Object obj2 = A7.a.f168a;
                    i9 = c0517z.f9708e;
                    if (i9 != 0) {
                        p8.a.B(obj);
                        C0493g0 g2 = g();
                        c0517z.f9704a = this;
                        c0517z.f9708e = 1;
                        obj = g2.a();
                        if (obj != obj2) {
                            c0468n = this;
                        }
                        return obj2;
                    }
                    if (i9 != 1) {
                        if (i9 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        i10 = c0517z.f9705b;
                        c0468n2 = c0517z.f9704a;
                        try {
                            p8.a.B(obj);
                            return C1502k.f17666a;
                        } catch (Throwable th2) {
                            th = th2;
                            c0468n2.f9551u.A(new C0481a0(th, i10));
                            throw th;
                        }
                    }
                    c0468n = c0517z.f9704a;
                    p8.a.B(obj);
                    intValue = ((Number) obj).intValue();
                    J5.B b9 = c0468n.f9552v;
                    c0517z.f9704a = c0468n;
                    c0517z.f9705b = intValue;
                    c0517z.f9708e = 2;
                }
            }
            J5.B b92 = c0468n.f9552v;
            c0517z.f9704a = c0468n;
            c0517z.f9705b = intValue;
            c0517z.f9708e = 2;
        } catch (Throwable th3) {
            i10 = intValue;
            th = th3;
            c0468n2 = c0468n;
            c0468n2.f9551u.A(new C0481a0(th, i10));
            throw th;
        }
        c0517z = new C0517z(this, cVar);
        Object obj3 = c0517z.f9706c;
        Object obj22 = A7.a.f168a;
        i9 = c0517z.f9708e;
        if (i9 != 0) {
        }
        intValue = ((Number) obj3).intValue();
    }

    public final Object i(B7.c cVar) {
        return ((C0475V) this.f9553w.getValue()).a(new C0508q(3, (InterfaceC1572f) null), cVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object j(Object obj, boolean z8, B7.c cVar) {
        C0466L c0466l;
        int i9;
        kotlin.jvm.internal.q qVar;
        if (cVar instanceof C0466L) {
            c0466l = (C0466L) cVar;
            int i10 = c0466l.f9536d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c0466l.f9536d = i10 - Integer.MIN_VALUE;
                Object obj2 = c0466l.f9534b;
                A7.a aVar = A7.a.f168a;
                i9 = c0466l.f9536d;
                if (i9 != 0) {
                    p8.a.B(obj2);
                    kotlin.jvm.internal.q qVar2 = new kotlin.jvm.internal.q();
                    C0475V c0475v = (C0475V) this.f9553w.getValue();
                    C0467M c0467m = new C0467M(qVar2, this, obj, z8, null);
                    c0466l.f9533a = qVar2;
                    c0466l.f9536d = 1;
                    if (c0475v.b(c0467m, c0466l) == aVar) {
                        return aVar;
                    }
                    qVar = qVar2;
                } else {
                    if (i9 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    qVar = c0466l.f9533a;
                    p8.a.B(obj2);
                }
                return new Integer(qVar.f13729a);
            }
        }
        c0466l = new C0466L(this, cVar);
        Object obj22 = c0466l.f9534b;
        A7.a aVar2 = A7.a.f168a;
        i9 = c0466l.f9536d;
        if (i9 != 0) {
        }
        return new Integer(qVar.f13729a);
    }
}
