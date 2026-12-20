package com.google.android.gms.internal.measurement;

import java.util.Arrays;
import java.util.Random;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.logging.Level;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1583c implements InterfaceC1735l, E {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final String f17920h = new String();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Level f17921a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f17922b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public zg f17923c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public AbstractC1634f f17924d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public AbstractC1870t f17925e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public C1652g0 f17926f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Object[] f17927g;

    public AbstractC1583c(Level level, boolean z10) {
        C1584c0.f17928a.getClass();
        long nanos = TimeUnit.MILLISECONDS.toNanos(System.currentTimeMillis());
        this.f17923c = null;
        this.f17924d = null;
        this.f17925e = null;
        this.f17926f = null;
        this.f17927g = null;
        R0.a(level, "level");
        this.f17921a = level;
        this.f17922b = nanos;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1735l
    public final void a(String str, Object[] objArr) {
        zg zgVar;
        if (this.f17924d == null) {
            C1584c0.f17928a.a().getClass();
            this.f17924d = AbstractC1634f.f17995a;
        }
        InterfaceC1651g interfaceC1651gB = this.f17924d;
        if (interfaceC1651gB != AbstractC1634f.f17995a) {
            zg zgVar2 = this.f17923c;
            if (zgVar2 != null && zgVar2.f18556b > 0) {
                R0.a(interfaceC1651gB, "logSiteKey");
                int i10 = zgVar2.f18556b;
                for (int i11 = 0; i11 < i10; i11++) {
                    if (yg.f18513f.equals(zgVar2.b(i11))) {
                        Object objC = zgVar2.c(i11);
                        interfaceC1651gB = objC instanceof AbstractC1752m ? ((AbstractC1752m) objC).b() : C1938x.a(interfaceC1651gB, objC);
                    }
                }
            }
        } else {
            interfaceC1651gB = null;
        }
        boolean zD = d(interfaceC1651gB);
        AbstractC1870t abstractC1870t = this.f17925e;
        if (abstractC1870t != null) {
            C1853s c1853s = (C1853s) C1853s.f18317c.b(interfaceC1651gB, this.f17923c);
            AtomicInteger atomicInteger = c1853s.f18319b;
            int iIncrementAndGet = atomicInteger.incrementAndGet();
            int i12 = -1;
            if (abstractC1870t != AbstractC1870t.f18367a) {
                AtomicBoolean atomicBoolean = c1853s.f18318a;
                if (atomicBoolean.compareAndSet(false, true)) {
                    try {
                        abstractC1870t.a();
                        atomicBoolean.set(false);
                        atomicInteger.addAndGet(-iIncrementAndGet);
                        i12 = (-1) + iIncrementAndGet;
                    } catch (Throwable th) {
                        atomicBoolean.set(false);
                        throw th;
                    }
                }
            }
            if (zD && i12 > 0 && (zgVar = this.f17923c) != null) {
                zgVar.e(yg.f18512e, Integer.valueOf(i12));
            }
            zD &= i12 >= 0;
        }
        if (zD) {
            Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
            this.f17927g = objArrCopyOf;
            for (int i13 = 0; i13 < objArrCopyOf.length; i13++) {
                Object obj = objArrCopyOf[i13];
                if (obj instanceof vg) {
                    objArrCopyOf[i13] = ((vg) obj).zza();
                }
            }
            if (str != f17920h) {
                this.f17926f = new C1652g0(c(), str);
            }
            G0 g0B = C1584c0.f17928a.c().b();
            if (!g0B.f17418a.isEmpty()) {
                I iH = h();
                C1786o c1786o = yg.f18515h;
                G0 g10 = (G0) iH.d(c1786o);
                if (g10 != null) {
                    g0B = g0B.a(g10);
                }
                i(c1786o, g0B);
            }
            F f10 = e().f18108a;
            try {
                T0 t10 = (T0) T0.f17703b.get();
                int i14 = t10.f17704a + 1;
                t10.f17704a = i14;
                if (i14 == 0) {
                    throw new AssertionError("Overflow of RecursionDepth (possible error in core library)");
                }
                try {
                    if (i14 <= 100) {
                        f10.c(this);
                    } else {
                        jg.a("unbounded recursion in log statement", this);
                    }
                    t10.close();
                } catch (Throwable th2) {
                    try {
                        t10.close();
                    } catch (Throwable th3) {
                        th2.addSuppressed(th3);
                    }
                    throw th2;
                }
            } catch (RuntimeException e10) {
                try {
                    f10.d(e10, this);
                } catch (RuntimeException e11) {
                    String name = e11.getClass().getName();
                    String message = e11.getMessage();
                    StringBuilder sb2 = new StringBuilder(name.length() + 2 + String.valueOf(message).length());
                    sb2.append(name);
                    sb2.append(": ");
                    sb2.append(message);
                    jg.a(sb2.toString(), this);
                    try {
                        e11.printStackTrace(System.err);
                    } catch (RuntimeException unused) {
                    }
                }
            }
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1735l
    public final InterfaceC1735l b(Throwable th) {
        C1786o c1786o = yg.f18508a;
        R0.a(c1786o, "metadata key");
        if (th != null) {
            i(c1786o, th);
        }
        return g();
    }

    public abstract L0 c();

    /* JADX WARN: Code duplicated, block: B:25:0x0066  */
    /* JADX WARN: Code duplicated, block: B:51:0x00c2  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [com.google.android.gms.internal.measurement.t] */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v12, types: [com.google.android.gms.internal.measurement.t] */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v14, types: [com.google.android.gms.internal.measurement.t] */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v17 */
    /* JADX WARN: Type inference failed for: r0v18 */
    /* JADX WARN: Type inference failed for: r12v10, types: [com.google.android.gms.internal.measurement.w] */
    /* JADX WARN: Type inference failed for: r12v11, types: [com.google.android.gms.internal.measurement.p] */
    /* JADX WARN: Type inference failed for: r12v6 */
    /* JADX WARN: Type inference failed for: r12v7, types: [com.google.android.gms.internal.measurement.t] */
    public boolean d(InterfaceC1651g interfaceC1651g) {
        int iF;
        int i10;
        ?? c1820q;
        lg lgVar;
        AbstractC1870t abstractC1870t;
        C1803p c1803p;
        C1803p c1803p2;
        ?? r12;
        C1803p c1803p3;
        C1803p c1803p4;
        zg zgVar = this.f17923c;
        if (zgVar != null) {
            if (interfaceC1651g != null) {
                mg mgVar = og.f18216d;
                if (((ng) zgVar.d(yg.f18511d)) == null) {
                    c1820q = 0;
                } else {
                    og ogVar = (og) og.f18216d.b(interfaceC1651g, zgVar);
                    long j10 = this.f17922b;
                    if (!(j10 >= 0)) {
                        throw new IllegalArgumentException("timestamp cannot be negative");
                    }
                    AtomicLong atomicLong = ogVar.f18217c;
                    long j11 = atomicLong.get();
                    if (j11 >= 0) {
                        throw null;
                    }
                    atomicLong.compareAndSet(j11, -j10);
                    c1820q = ogVar;
                }
                zg zgVar2 = this.f17923c;
                kg kgVar = lg.f18149d;
                Integer num = (Integer) zgVar2.d(yg.f18509b);
                if (num == null) {
                    abstractC1870t = null;
                } else {
                    lgVar = (lg) lg.f18149d.b(interfaceC1651g, zgVar2);
                    if (lgVar.f18150c.incrementAndGet() < num.intValue()) {
                        abstractC1870t = lgVar;
                        abstractC1870t = AbstractC1870t.f18367a;
                    }
                }
                if (c1820q == 0) {
                    c1820q = abstractC1870t;
                } else if (abstractC1870t != null && c1820q != (c1803p = AbstractC1870t.f18367a) && abstractC1870t != (c1803p2 = AbstractC1870t.f18368b)) {
                    if (abstractC1870t == c1803p || c1820q == c1803p2) {
                        c1820q = abstractC1870t;
                    } else {
                        c1820q = new C1820q(c1820q, abstractC1870t);
                    }
                }
                zg zgVar3 = this.f17923c;
                C1887u c1887u = C1921w.f18435d;
                Integer num2 = (Integer) zgVar3.d(yg.f18510c);
                if (num2 == null || num2.intValue() <= 0) {
                    r12 = 0;
                } else {
                    r12 = (C1921w) C1921w.f18435d.b(interfaceC1651g, zgVar3);
                    int iNextInt = ((Random) C1921w.f18436e.get()).nextInt(num2.intValue());
                    AtomicInteger atomicInteger = r12.f18437c;
                    if ((iNextInt == 0 ? atomicInteger.incrementAndGet() : atomicInteger.get()) <= 0) {
                        r12 = AbstractC1870t.f18367a;
                    }
                }
                if (c1820q == 0) {
                    c1820q = r12;
                } else if (r12 != 0 && c1820q != (c1803p3 = AbstractC1870t.f18367a) && r12 != (c1803p4 = AbstractC1870t.f18368b)) {
                    if (r12 == c1803p3 || c1820q == c1803p4) {
                        c1820q = r12;
                    } else {
                        c1820q = new C1820q(c1820q, r12);
                    }
                }
                this.f17925e = c1820q;
                if (c1820q == AbstractC1870t.f18367a) {
                    return false;
                }
            }
            zg zgVar4 = this.f17923c;
            C1786o c1786o = yg.f18516i;
            zzaaw zzaawVar = (zzaaw) zgVar4.d(c1786o);
            if (zzaawVar != null) {
                zg zgVar5 = this.f17923c;
                if (zgVar5 != null && (iF = zgVar5.f(c1786o)) >= 0) {
                    int i11 = iF + iF;
                    int i12 = i11 + 2;
                    while (true) {
                        i10 = zgVar5.f18556b;
                        if (i12 >= i10 + i10) {
                            break;
                        }
                        Object obj = zgVar5.f18555a[i12];
                        if (!obj.equals(c1786o)) {
                            Object[] objArr = zgVar5.f18555a;
                            objArr[i11] = obj;
                            objArr[i11 + 1] = objArr[i12 + 1];
                            i11 += 2;
                        }
                        i12 += 2;
                    }
                    zgVar5.f18556b = i10 - ((i12 - i11) >> 1);
                    while (i11 < i12) {
                        zgVar5.f18555a[i11] = null;
                        i11++;
                    }
                }
                I iH = h();
                C1786o c1786o2 = yg.f18508a;
                Throwable th = (Throwable) iH.d(c1786o2);
                int iZza = zzaawVar.zza();
                String[] strArr = Q0.f17644a;
                if (iZza <= 0 && iZza != -1) {
                    throw new IllegalArgumentException("invalid maximum depth: 0");
                }
                i(c1786o2, new C1701j(th, zzaawVar, Q0.f17645b.a(iZza)));
            }
        }
        return true;
    }

    public abstract tg e();

    @Override // com.google.android.gms.internal.measurement.InterfaceC1735l
    public final InterfaceC1735l f() {
        C1600d c1600d = AbstractC1634f.f17995a;
        C1617e c1617e = new C1617e("com/google/android/libraries/phenotype/client/Phlogger", "logInternal", 44, "Phlogger.java", null);
        if (this.f17924d == null) {
            this.f17924d = c1617e;
        }
        return g();
    }

    public abstract rg g();

    public final I h() {
        zg zgVar = this.f17923c;
        return zgVar != null ? zgVar : H.f17452a;
    }

    public final void i(C1786o c1786o, Object obj) {
        if (this.f17923c == null) {
            this.f17923c = new zg();
        }
        this.f17923c.e(c1786o, obj);
    }
}
