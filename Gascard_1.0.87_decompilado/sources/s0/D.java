package s0;

import O2.H7;
import O2.I7;
import O2.J7;
import P5.AbstractC0603x;
import P5.C0592l;
import P5.C0594n;
import P5.C0596p;
import P5.C0598s;
import P5.InterfaceC0599t;
import P5.h0;
import P5.o0;
import java.io.File;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$ObjectRef;
import p4.C1546a;
import s5.AbstractC1680h;
import s5.C1678f;
import s5.C1682j;
import s5.C1686n;
import t5.AbstractC1729h;
import w5.EnumC1877a;
import x5.AbstractC1903c;
import x5.AbstractC1907g;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class D implements InterfaceC1650h {

    /* renamed from: H, reason: collision with root package name */
    public final G f12601H;

    /* renamed from: L, reason: collision with root package name */
    public final InterfaceC0599t f12602L;

    /* renamed from: X, reason: collision with root package name */
    public int f12605X;

    /* renamed from: Y, reason: collision with root package name */
    public h0 f12606Y;

    /* renamed from: a0, reason: collision with root package name */
    public final O3.y f12608a0;

    /* renamed from: b0, reason: collision with root package name */
    public final C1682j f12609b0;

    /* renamed from: c0, reason: collision with root package name */
    public final C1682j f12610c0;

    /* renamed from: d0, reason: collision with root package name */
    public final O3.y f12611d0;

    /* renamed from: M, reason: collision with root package name */
    public final A.j f12603M = new A.j(new T5.c(this, null));

    /* renamed from: Q, reason: collision with root package name */
    public final X5.c f12604Q = new X5.c();

    /* renamed from: Z, reason: collision with root package name */
    public final io.flutter.plugins.googlemaps.r f12607Z = new io.flutter.plugins.googlemaps.r(13);

    /* JADX WARN: Type inference failed for: r4v4, types: [java.lang.Object, O3.y] */
    /* JADX WARN: Type inference failed for: r4v9, types: [java.lang.Object, O3.y] */
    public D(G g6, List list, C1546a c1546a, InterfaceC0599t interfaceC0599t) {
        this.f12601H = g6;
        this.f12602L = interfaceC0599t;
        ?? obj = new Object();
        obj.f3287Q = this;
        obj.f3284H = new X5.c();
        P5.a0 a0Var = new P5.a0(true);
        a0Var.B(null);
        obj.f3285L = a0Var;
        obj.f3286M = AbstractC1729h.x(list);
        this.f12608a0 = obj;
        final int i6 = 0;
        this.f12609b0 = I7.b(new Function0(this) { // from class: s0.i

            /* renamed from: L, reason: collision with root package name */
            public final /* synthetic */ D f12685L;

            {
                this.f12685L = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i6) {
                    case 0:
                        G g7 = this.f12685L.f12601H;
                        File canonicalFile = ((File) g7.f12618b.invoke()).getCanonicalFile();
                        synchronized (G.f12616d) {
                            String absolutePath = canonicalFile.getAbsolutePath();
                            LinkedHashSet linkedHashSet = G.f12615c;
                            if (!linkedHashSet.contains(absolutePath)) {
                                G5.i.c(absolutePath);
                                linkedHashSet.add(absolutePath);
                            } else {
                                throw new IllegalStateException(("There are multiple DataStores active for the same file: " + absolutePath + ". You should either maintain your DataStore as a singleton or confirm that there is no two DataStore's active on the same file (by confirming that the scope is cancelled).").toString());
                            }
                        }
                        return new J(canonicalFile, (W) g7.f12617a.invoke(canonicalFile), new C.a(4, canonicalFile));
                    default:
                        return ((J) this.f12685L.f12609b0.getValue()).f12631b;
                }
            }
        });
        final int i7 = 1;
        this.f12610c0 = I7.b(new Function0(this) { // from class: s0.i

            /* renamed from: L, reason: collision with root package name */
            public final /* synthetic */ D f12685L;

            {
                this.f12685L = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i7) {
                    case 0:
                        G g7 = this.f12685L.f12601H;
                        File canonicalFile = ((File) g7.f12618b.invoke()).getCanonicalFile();
                        synchronized (G.f12616d) {
                            String absolutePath = canonicalFile.getAbsolutePath();
                            LinkedHashSet linkedHashSet = G.f12615c;
                            if (!linkedHashSet.contains(absolutePath)) {
                                G5.i.c(absolutePath);
                                linkedHashSet.add(absolutePath);
                            } else {
                                throw new IllegalStateException(("There are multiple DataStores active for the same file: " + absolutePath + ". You should either maintain your DataStore as a singleton or confirm that there is no two DataStore's active on the same file (by confirming that the scope is cancelled).").toString());
                            }
                        }
                        return new J(canonicalFile, (W) g7.f12617a.invoke(canonicalFile), new C.a(4, canonicalFile));
                    default:
                        return ((J) this.f12685L.f12609b0.getValue()).f12631b;
                }
            }
        });
        final I.g gVar = new I.g(6, this);
        final C0596p c0596p = new C0596p(7);
        T5.d dVar = new T5.d(this, (v5.e) null, 7);
        final ?? obj2 = new Object();
        obj2.f3284H = interfaceC0599t;
        obj2.f3285L = dVar;
        obj2.f3286M = R5.j.a(Integer.MAX_VALUE, null, 6);
        obj2.f3287Q = new C1643a();
        P5.S s6 = (P5.S) interfaceC0599t.e().c(C0598s.f3816L);
        if (s6 != null) {
            s6.o(new Function1() { // from class: s0.S
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj3) {
                    Object hVar;
                    o0 o0Var;
                    Throwable th = (Throwable) obj3;
                    I.g.this.invoke(th);
                    R5.c cVar = (R5.c) obj2.f3286M;
                    cVar.f(th, false);
                    while (true) {
                        cVar.getClass();
                        AtomicLongFieldUpdater atomicLongFieldUpdater = R5.c.f4001M;
                        long j = atomicLongFieldUpdater.get(cVar);
                        AtomicLongFieldUpdater atomicLongFieldUpdater2 = R5.c.f4000L;
                        long j6 = atomicLongFieldUpdater2.get(cVar);
                        if (cVar.r(j6, true)) {
                            hVar = new R5.h(cVar.m());
                        } else {
                            long j7 = j6 & 1152921504606846975L;
                            R5.i iVar = R5.j.f4033a;
                            if (j < j7) {
                                Object obj4 = R5.e.f4020k;
                                R5.k kVar = (R5.k) R5.c.f4005Z.get(cVar);
                                while (true) {
                                    if (cVar.r(atomicLongFieldUpdater2.get(cVar), true)) {
                                        hVar = new R5.h(cVar.m());
                                        break;
                                    }
                                    long andIncrement = atomicLongFieldUpdater.getAndIncrement(cVar);
                                    long j8 = R5.e.f4012b;
                                    long j9 = andIncrement / j8;
                                    int i8 = (int) (andIncrement % j8);
                                    if (kVar.f4530c != j9) {
                                        R5.k l4 = cVar.l(j9, kVar);
                                        if (l4 == null) {
                                            continue;
                                        } else {
                                            kVar = l4;
                                        }
                                    }
                                    Object A6 = cVar.A(kVar, i8, andIncrement, obj4);
                                    if (A6 == R5.e.f4022m) {
                                        if (obj4 instanceof o0) {
                                            o0Var = (o0) obj4;
                                        } else {
                                            o0Var = null;
                                        }
                                        if (o0Var != null) {
                                            o0Var.a(kVar, i8);
                                        }
                                        cVar.C(andIncrement);
                                        kVar.h();
                                    } else if (A6 == R5.e.f4024o) {
                                        if (andIncrement < cVar.p()) {
                                            kVar.a();
                                        }
                                    } else if (A6 != R5.e.f4023n) {
                                        kVar.a();
                                        hVar = A6;
                                    } else {
                                        throw new IllegalStateException("unexpected");
                                    }
                                }
                            }
                            hVar = iVar;
                        }
                        if (hVar instanceof R5.i) {
                            hVar = null;
                        }
                        if (hVar != null) {
                            c0596p.invoke(hVar, th);
                        } else {
                            return C1686n.f12852a;
                        }
                    }
                }
            });
        }
        this.f12611d0 = obj2;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x004b A[Catch: all -> 0x0053, TryCatch #0 {all -> 0x0053, blocks: (B:12:0x0043, B:14:0x004b, B:16:0x004f, B:17:0x0055), top: B:11:0x0043 }] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(D d6, AbstractC1903c abstractC1903c) {
        r rVar;
        int i6;
        X5.c cVar;
        int i7;
        try {
            if (abstractC1903c instanceof r) {
                rVar = (r) abstractC1903c;
                int i8 = rVar.f12723Z;
                if ((i8 & Integer.MIN_VALUE) != 0) {
                    rVar.f12723Z = i8 - Integer.MIN_VALUE;
                    Object obj = rVar.f12721X;
                    EnumC1877a enumC1877a = EnumC1877a.COROUTINE_SUSPENDED;
                    i6 = rVar.f12723Z;
                    if (i6 == 0) {
                        if (i6 == 1) {
                            cVar = rVar.f12720Q;
                            J7.b(obj);
                        } else {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                    } else {
                        J7.b(obj);
                        X5.c cVar2 = d6.f12604Q;
                        rVar.f12720Q = cVar2;
                        rVar.f12723Z = 1;
                        if (cVar2.c(rVar) == enumC1877a) {
                            return enumC1877a;
                        }
                        cVar = cVar2;
                    }
                    i7 = d6.f12605X - 1;
                    d6.f12605X = i7;
                    if (i7 == 0) {
                        h0 h0Var = d6.f12606Y;
                        if (h0Var != null) {
                            h0Var.b(null);
                        }
                        d6.f12606Y = null;
                    }
                    cVar.e(null);
                    return C1686n.f12852a;
                }
            }
            i7 = d6.f12605X - 1;
            d6.f12605X = i7;
            if (i7 == 0) {
            }
            cVar.e(null);
            return C1686n.f12852a;
        } catch (Throwable th) {
            cVar.e(null);
            throw th;
        }
        rVar = new r(d6, abstractC1903c);
        Object obj2 = rVar.f12721X;
        EnumC1877a enumC1877a2 = EnumC1877a.COROUTINE_SUSPENDED;
        i6 = rVar.f12723Z;
        if (i6 == 0) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object b(D d6, N n6, AbstractC1903c abstractC1903c) {
        C1661t c1661t;
        int i6;
        C0592l c0592l;
        v5.j jVar;
        Throwable a6;
        if (abstractC1903c instanceof C1661t) {
            c1661t = (C1661t) abstractC1903c;
            int i7 = c1661t.f12729Z;
            if ((i7 & Integer.MIN_VALUE) != 0) {
                c1661t.f12729Z = i7 - Integer.MIN_VALUE;
                Object obj = c1661t.f12727X;
                EnumC1877a enumC1877a = EnumC1877a.COROUTINE_SUSPENDED;
                i6 = c1661t.f12729Z;
                if (i6 == 0) {
                    if (i6 == 1) {
                        c0592l = c1661t.f12726Q;
                        try {
                            J7.b(obj);
                        } catch (Throwable th) {
                            th = th;
                            obj = J7.a(th);
                            a6 = AbstractC1680h.a(obj);
                            if (a6 != null) {
                            }
                            return C1686n.f12852a;
                        }
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    J7.b(obj);
                    C0592l c0592l2 = n6.f12640b;
                    try {
                        jVar = n6.f12642d;
                    } catch (Throwable th2) {
                        th = th2;
                    }
                    try {
                        v5.j jVar2 = c1661t.f14082L;
                        G5.i.c(jVar2);
                        v5.j H6 = jVar.H(jVar2);
                        T5.d dVar = new T5.d(d6, n6, null, 5);
                        c1661t.f12726Q = c0592l2;
                        c1661t.f12729Z = 1;
                        Object o6 = AbstractC0603x.o(H6, dVar, c1661t);
                        if (o6 == enumC1877a) {
                            return enumC1877a;
                        }
                        obj = o6;
                        c0592l = c0592l2;
                    } catch (Throwable th3) {
                        th = th3;
                        c0592l = c0592l2;
                        obj = J7.a(th);
                        a6 = AbstractC1680h.a(obj);
                        if (a6 != null) {
                        }
                        return C1686n.f12852a;
                    }
                }
                a6 = AbstractC1680h.a(obj);
                if (a6 != null) {
                    c0592l.G(obj);
                } else {
                    c0592l.getClass();
                    c0592l.G(new C0594n(a6, false));
                }
                return C1686n.f12852a;
            }
        }
        c1661t = new C1661t(d6, abstractC1903c);
        Object obj2 = c1661t.f12727X;
        EnumC1877a enumC1877a2 = EnumC1877a.COROUTINE_SUSPENDED;
        i6 = c1661t.f12729Z;
        if (i6 == 0) {
        }
        a6 = AbstractC1680h.a(obj2);
        if (a6 != null) {
        }
        return C1686n.f12852a;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x004a A[Catch: all -> 0x0059, TRY_LEAVE, TryCatch #0 {all -> 0x0059, blocks: (B:12:0x0043, B:14:0x004a), top: B:11:0x0043 }] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object c(D d6, AbstractC1903c abstractC1903c) {
        C1662u c1662u;
        int i6;
        X5.c cVar;
        int i7;
        try {
            if (abstractC1903c instanceof C1662u) {
                c1662u = (C1662u) abstractC1903c;
                int i8 = c1662u.f12733Z;
                if ((i8 & Integer.MIN_VALUE) != 0) {
                    c1662u.f12733Z = i8 - Integer.MIN_VALUE;
                    Object obj = c1662u.f12731X;
                    EnumC1877a enumC1877a = EnumC1877a.COROUTINE_SUSPENDED;
                    i6 = c1662u.f12733Z;
                    if (i6 == 0) {
                        if (i6 == 1) {
                            cVar = c1662u.f12730Q;
                            J7.b(obj);
                        } else {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                    } else {
                        J7.b(obj);
                        X5.c cVar2 = d6.f12604Q;
                        c1662u.f12730Q = cVar2;
                        c1662u.f12733Z = 1;
                        if (cVar2.c(c1662u) == enumC1877a) {
                            return enumC1877a;
                        }
                        cVar = cVar2;
                    }
                    v5.e eVar = null;
                    i7 = d6.f12605X + 1;
                    d6.f12605X = i7;
                    if (i7 == 1) {
                        d6.f12606Y = AbstractC0603x.h(d6.f12602L, new C1656n(d6, eVar, 1));
                    }
                    cVar.e(null);
                    return C1686n.f12852a;
                }
            }
            i7 = d6.f12605X + 1;
            d6.f12605X = i7;
            if (i7 == 1) {
            }
            cVar.e(null);
            return C1686n.f12852a;
        } catch (Throwable th) {
            cVar.e(null);
            throw th;
        }
        c1662u = new C1662u(d6, abstractC1903c);
        Object obj2 = c1662u.f12731X;
        EnumC1877a enumC1877a2 = EnumC1877a.COROUTINE_SUSPENDED;
        i6 = c1662u.f12733Z;
        if (i6 == 0) {
        }
        v5.e eVar2 = null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x005a, code lost:
    
        if (r2.G(r0) != r1) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x005c, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0047, code lost:
    
        if (r7 == r1) goto L26;
     */
    /* JADX WARN: Removed duplicated region for block: B:31:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object d(D d6, AbstractC1903c abstractC1903c) {
        C1663v c1663v;
        int i6;
        int intValue;
        int i7;
        Throwable th;
        try {
            if (abstractC1903c instanceof C1663v) {
                c1663v = (C1663v) abstractC1903c;
                int i8 = c1663v.f12737Z;
                if ((i8 & Integer.MIN_VALUE) != 0) {
                    c1663v.f12737Z = i8 - Integer.MIN_VALUE;
                    Object obj = c1663v.f12735X;
                    Object obj2 = EnumC1877a.COROUTINE_SUSPENDED;
                    i6 = c1663v.f12737Z;
                    if (i6 == 0) {
                        if (i6 != 1) {
                            if (i6 == 2) {
                                i7 = c1663v.f12734Q;
                                try {
                                    J7.b(obj);
                                    return C1686n.f12852a;
                                } catch (Throwable th2) {
                                    th = th2;
                                    d6.f12607Z.Q(new P(i7, th));
                                    throw th;
                                }
                            }
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        J7.b(obj);
                    } else {
                        J7.b(obj);
                        W h6 = d6.h();
                        c1663v.f12737Z = 1;
                        obj = h6.a();
                    }
                    intValue = ((Number) obj).intValue();
                    O3.y yVar = d6.f12608a0;
                    c1663v.f12734Q = intValue;
                    c1663v.f12737Z = 2;
                }
            }
            O3.y yVar2 = d6.f12608a0;
            c1663v.f12734Q = intValue;
            c1663v.f12737Z = 2;
        } catch (Throwable th3) {
            i7 = intValue;
            th = th3;
            d6.f12607Z.Q(new P(i7, th));
            throw th;
        }
        c1663v = new C1663v(d6, abstractC1903c);
        Object obj3 = c1663v.f12735X;
        Object obj22 = EnumC1877a.COROUTINE_SUSPENDED;
        i6 = c1663v.f12737Z;
        if (i6 == 0) {
        }
        intValue = ((Number) obj3).intValue();
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x008b, code lost:
    
        if (r10 == r2) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00a3, code lost:
    
        if (r10 == r2) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x005d, code lost:
    
        if (r10 == r2) goto L38;
     */
    /* JADX WARN: Removed duplicated region for block: B:15:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object e(D d6, boolean z3, v5.e eVar) {
        C1664w c1664w;
        int i6;
        X q6;
        boolean z4;
        int i7;
        C1678f c1678f;
        io.flutter.plugins.googlemaps.r rVar = d6.f12607Z;
        if (eVar instanceof C1664w) {
            c1664w = (C1664w) eVar;
            int i8 = c1664w.f12742a0;
            if ((i8 & Integer.MIN_VALUE) != 0) {
                c1664w.f12742a0 = i8 - Integer.MIN_VALUE;
                Object obj = c1664w.f12740Y;
                EnumC1877a enumC1877a = EnumC1877a.COROUTINE_SUSPENDED;
                i6 = c1664w.f12742a0;
                if (i6 == 0) {
                    if (i6 != 1) {
                        if (i6 != 2) {
                            if (i6 == 3) {
                                J7.b(obj);
                                c1678f = (C1678f) obj;
                                X x6 = (X) c1678f.f12839H;
                                if (((Boolean) c1678f.f12840L).booleanValue()) {
                                    rVar.Q(x6);
                                }
                                return x6;
                            }
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        J7.b(obj);
                        c1678f = (C1678f) obj;
                        X x62 = (X) c1678f.f12839H;
                        if (((Boolean) c1678f.f12840L).booleanValue()) {
                        }
                        return x62;
                    }
                    z3 = c1664w.f12738Q;
                    q6 = c1664w.f12739X;
                    J7.b(obj);
                } else {
                    J7.b(obj);
                    q6 = rVar.q();
                    if (!(q6 instanceof Y)) {
                        W h6 = d6.h();
                        c1664w.f12739X = q6;
                        c1664w.f12738Q = z3;
                        c1664w.f12742a0 = 1;
                        obj = h6.a();
                    } else {
                        throw new IllegalStateException("This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542");
                    }
                }
                int intValue = ((Number) obj).intValue();
                z4 = q6 instanceof C1646d;
                if (!z4) {
                    i7 = ((C1646d) q6).f12664a;
                } else {
                    i7 = -1;
                }
                if (!z4 && intValue == i7) {
                    return q6;
                }
                v5.e eVar2 = null;
                if (!z3) {
                    W h7 = d6.h();
                    C1665x c1665x = new C1665x(d6, eVar2, 0);
                    c1664w.f12739X = null;
                    c1664w.f12742a0 = 2;
                    obj = h7.b(c1665x, c1664w);
                } else {
                    W h8 = d6.h();
                    C1666y c1666y = new C1666y(d6, i7, eVar2, 0);
                    c1664w.f12739X = null;
                    c1664w.f12742a0 = 3;
                    obj = h8.c(c1666y, c1664w);
                }
                return enumC1877a;
            }
        }
        c1664w = new C1664w(d6, eVar);
        Object obj2 = c1664w.f12740Y;
        EnumC1877a enumC1877a2 = EnumC1877a.COROUTINE_SUSPENDED;
        i6 = c1664w.f12742a0;
        if (i6 == 0) {
        }
        int intValue2 = ((Number) obj2).intValue();
        z4 = q6 instanceof C1646d;
        if (!z4) {
        }
        if (!z4) {
        }
        v5.e eVar22 = null;
        if (!z3) {
        }
        return enumC1877a2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:42:0x0114, code lost:
    
        if (r10 != r1) goto L68;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:8:0x0020. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:12:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00c4 A[Catch: c -> 0x0098, TryCatch #0 {c -> 0x0098, blocks: (B:36:0x0093, B:37:0x0117, B:40:0x009d, B:41:0x00fb, B:44:0x00a7, B:45:0x00df, B:48:0x00ad, B:50:0x00c4, B:51:0x00c8, B:57:0x00b6, B:60:0x00eb), top: B:7:0x0020 }] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    /* JADX WARN: Type inference failed for: r10v18, types: [G5.p, java.lang.Object, java.io.Serializable] */
    /* JADX WARN: Type inference failed for: r10v2, types: [java.lang.Object, kotlin.jvm.internal.Ref$ObjectRef, java.io.Serializable] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object f(D d6, boolean z3, AbstractC1903c abstractC1903c) {
        C1667z c1667z;
        Object a6;
        Object obj;
        int i6;
        C1645c c1645c;
        Object b6;
        G5.p pVar;
        Ref$ObjectRef ref$ObjectRef;
        Object obj2;
        try {
            if (abstractC1903c instanceof C1667z) {
                c1667z = (C1667z) abstractC1903c;
                int i7 = c1667z.f12760d0;
                if ((i7 & Integer.MIN_VALUE) != 0) {
                    c1667z.f12760d0 = i7 - Integer.MIN_VALUE;
                    Object obj3 = c1667z.f12758b0;
                    Object obj4 = EnumC1877a.COROUTINE_SUSPENDED;
                    int i8 = 0;
                    v5.e eVar = null;
                    switch (c1667z.f12760d0) {
                        case 0:
                            J7.b(obj3);
                            if (z3) {
                                c1667z.f12753Q = z3;
                                c1667z.f12760d0 = 1;
                                obj3 = d6.i(c1667z);
                                if (obj3 == obj4) {
                                }
                                if (obj3 != null) {
                                    i8 = obj3.hashCode();
                                }
                                W h6 = d6.h();
                                c1667z.f12754X = obj3;
                                c1667z.f12753Q = z3;
                                c1667z.f12757a0 = i8;
                                c1667z.f12760d0 = 2;
                                a6 = h6.a();
                                if (a6 == obj4) {
                                    obj = obj3;
                                    obj3 = a6;
                                    i6 = i8;
                                    return new C1646d(obj, i6, ((Number) obj3).intValue());
                                }
                            } else {
                                W h7 = d6.h();
                                c1667z.f12753Q = z3;
                                c1667z.f12760d0 = 3;
                                obj3 = h7.a();
                                if (obj3 == obj4) {
                                }
                                int intValue = ((Number) obj3).intValue();
                                W h8 = d6.h();
                                Function2 c1666y = new C1666y(d6, intValue, eVar, 1);
                                c1667z.f12753Q = z3;
                                c1667z.f12760d0 = 4;
                                obj3 = h8.c(c1666y, c1667z);
                                break;
                            }
                            return obj4;
                        case 1:
                            z3 = c1667z.f12753Q;
                            J7.b(obj3);
                            if (obj3 != null) {
                            }
                            W h62 = d6.h();
                            c1667z.f12754X = obj3;
                            c1667z.f12753Q = z3;
                            c1667z.f12757a0 = i8;
                            c1667z.f12760d0 = 2;
                            a6 = h62.a();
                            if (a6 == obj4) {
                            }
                            break;
                        case 2:
                            i6 = c1667z.f12757a0;
                            boolean z4 = c1667z.f12753Q;
                            obj = c1667z.f12754X;
                            J7.b(obj3);
                            return new C1646d(obj, i6, ((Number) obj3).intValue());
                        case 3:
                            z3 = c1667z.f12753Q;
                            J7.b(obj3);
                            int intValue2 = ((Number) obj3).intValue();
                            W h82 = d6.h();
                            Function2 c1666y2 = new C1666y(d6, intValue2, eVar, 1);
                            c1667z.f12753Q = z3;
                            c1667z.f12760d0 = 4;
                            obj3 = h82.c(c1666y2, c1667z);
                            break;
                        case 4:
                            boolean z6 = c1667z.f12753Q;
                            J7.b(obj3);
                            return (C1646d) obj3;
                        case 5:
                            boolean z7 = c1667z.f12753Q;
                            Ref$ObjectRef ref$ObjectRef2 = (Ref$ObjectRef) c1667z.f12756Z;
                            Ref$ObjectRef ref$ObjectRef3 = c1667z.f12755Y;
                            C1645c c1645c2 = (C1645c) c1667z.f12754X;
                            J7.b(obj3);
                            ref$ObjectRef2.f11428H = obj3;
                            ?? obj5 = new Object();
                            try {
                                C1641A c1641a = new C1641A(ref$ObjectRef3, d6, (G5.p) obj5, (v5.e) null);
                                c1667z.f12754X = c1645c2;
                                c1667z.f12755Y = ref$ObjectRef3;
                                c1667z.f12756Z = obj5;
                                c1667z.f12760d0 = 6;
                                if (z7) {
                                    b6 = c1641a.invoke(c1667z);
                                } else {
                                    b6 = d6.h().b(new C1660s(c1641a, null), c1667z);
                                }
                                if (b6 != obj4) {
                                    pVar = obj5;
                                    ref$ObjectRef = ref$ObjectRef3;
                                    obj2 = ref$ObjectRef.f11428H;
                                    if (obj2 != null) {
                                        i8 = obj2.hashCode();
                                    }
                                    return new C1646d(obj2, i8, pVar.f1131H);
                                }
                                return obj4;
                            } catch (Throwable th) {
                                th = th;
                                c1645c = c1645c2;
                                H7.a(c1645c, th);
                                throw c1645c;
                            }
                        case u0.j.STRING_SET_FIELD_NUMBER /* 6 */:
                            pVar = (G5.p) c1667z.f12756Z;
                            ref$ObjectRef = c1667z.f12755Y;
                            c1645c = (C1645c) c1667z.f12754X;
                            try {
                                J7.b(obj3);
                                obj2 = ref$ObjectRef.f11428H;
                                if (obj2 != null) {
                                }
                                return new C1646d(obj2, i8, pVar.f1131H);
                            } catch (Throwable th2) {
                                th = th2;
                                H7.a(c1645c, th);
                                throw c1645c;
                            }
                        default:
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                }
            }
            switch (c1667z.f12760d0) {
            }
        } catch (C1645c e5) {
            ?? obj6 = new Object();
            c1667z.f12754X = e5;
            c1667z.f12755Y = obj6;
            c1667z.f12756Z = obj6;
            c1667z.f12753Q = z3;
            c1667z.f12760d0 = 5;
            throw e5;
        }
        c1667z = new C1667z(d6, abstractC1903c);
        Object obj32 = c1667z.f12758b0;
        Object obj42 = EnumC1877a.COROUTINE_SUSPENDED;
        int i82 = 0;
        v5.e eVar2 = null;
    }

    @Override // s0.InterfaceC1650h
    public final S5.d M() {
        return this.f12603M;
    }

    @Override // s0.InterfaceC1650h
    public final Object g(Function2 function2, AbstractC1907g abstractC1907g) {
        v5.j jVar = abstractC1907g.f14082L;
        G5.i.c(jVar);
        b0 b0Var = (b0) jVar.c(a0.f12668H);
        if (b0Var != null) {
            b0Var.d(this);
        }
        return AbstractC0603x.o(new b0(b0Var, this), new T5.c(this, function2, null), abstractC1907g);
    }

    public final W h() {
        return (W) this.f12610c0.getValue();
    }

    public final Object i(AbstractC1903c abstractC1903c) {
        return ((J) this.f12609b0.getValue()).a(new C1658p(3, (v5.e) null), abstractC1903c);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /* JADX WARN: Type inference failed for: r5v0, types: [G5.p, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object j(Object obj, boolean z3, AbstractC1903c abstractC1903c) {
        C1642B c1642b;
        int i6;
        G5.p pVar;
        if (abstractC1903c instanceof C1642B) {
            c1642b = (C1642B) abstractC1903c;
            int i7 = c1642b.f12593Z;
            if ((i7 & Integer.MIN_VALUE) != 0) {
                c1642b.f12593Z = i7 - Integer.MIN_VALUE;
                Object obj2 = c1642b.f12591X;
                EnumC1877a enumC1877a = EnumC1877a.COROUTINE_SUSPENDED;
                i6 = c1642b.f12593Z;
                if (i6 == 0) {
                    if (i6 == 1) {
                        pVar = c1642b.f12590Q;
                        J7.b(obj2);
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    J7.b(obj2);
                    ?? obj3 = new Object();
                    J j = (J) this.f12609b0.getValue();
                    C c6 = new C(obj3, this, obj, z3, null);
                    c1642b.f12590Q = obj3;
                    c1642b.f12593Z = 1;
                    if (j.b(c6, c1642b) == enumC1877a) {
                        return enumC1877a;
                    }
                    pVar = obj3;
                }
                return new Integer(pVar.f1131H);
            }
        }
        c1642b = new C1642B(this, abstractC1903c);
        Object obj22 = c1642b.f12591X;
        EnumC1877a enumC1877a2 = EnumC1877a.COROUTINE_SUSPENDED;
        i6 = c1642b.f12593Z;
        if (i6 == 0) {
        }
        return new Integer(pVar.f1131H);
    }
}
