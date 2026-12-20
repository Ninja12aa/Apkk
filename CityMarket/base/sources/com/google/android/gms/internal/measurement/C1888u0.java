package com.google.android.gms.internal.measurement;

import android.util.Log;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.logging.Level;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.u0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1888u0 extends AbstractC1669h0 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Set f18396f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final M f18397g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final C1854s0 f18398h;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f18399b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Level f18400c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Set f18401d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final P f18402e;

    static {
        Set setUnmodifiableSet = Collections.unmodifiableSet(new HashSet(Arrays.asList(yg.f18508a, InterfaceC1955y.f18484a, C1972z.f18517a)));
        f18396f = setUnmodifiableSet;
        f18397g = new M(T.a(setUnmodifiableSet), null);
        f18398h = new C1854s0(null);
    }

    public /* synthetic */ C1888u0(String str, String str2, boolean z10, int i10, Level level, Set set, P p10, byte[] bArr) {
        super(str2);
        this.f18399b = C1770n0.a(str2);
        this.f18400c = level;
        this.f18401d = set;
        this.f18402e = p10;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0191  */
    /* JADX WARN: Code duplicated, block: B:103:0x0197  */
    /* JADX WARN: Code duplicated, block: B:105:0x019d  */
    /* JADX WARN: Code duplicated, block: B:37:0x0091  */
    /* JADX WARN: Code duplicated, block: B:39:0x009a  */
    /* JADX WARN: Code duplicated, block: B:41:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:46:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:48:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:50:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:52:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:54:0x00da  */
    /* JADX WARN: Code duplicated, block: B:71:0x012c  */
    /* JADX WARN: Code duplicated, block: B:73:0x0132  */
    /* JADX WARN: Code duplicated, block: B:75:0x0138 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:76:0x013a  */
    /* JADX WARN: Code duplicated, block: B:78:0x013e  */
    /* JADX WARN: Code duplicated, block: B:81:0x0159  */
    public static void e(E e10, String str, Level level, Set set, P p10) {
        AbstractC1567b0 y10;
        StringBuilder sb2;
        AbstractC1634f abstractC1634f;
        C1652g0 c1652g0;
        Object[] objArr;
        D d10;
        Object[] objArr2;
        C1652g0 c1652g1;
        int i10;
        String string;
        AbstractC1583c abstractC1583c = (AbstractC1583c) e10;
        Boolean bool = (Boolean) abstractC1583c.h().d(C1972z.f18517a);
        if (bool == null || !bool.booleanValue()) {
            I iC = C1584c0.f17928a.c().c();
            I iH = abstractC1583c.h();
            U u10 = AbstractC1567b0.f17891a;
            int iA = iH.a();
            if (iA == 0) {
                y10 = AbstractC1567b0.f17891a;
            } else {
                y10 = iA <= 28 ? new Y(iC, iH, null) : new C1550a0(iC, iH, null);
            }
            Level level2 = abstractC1583c.f17921a;
            boolean z10 = level2.intValue() < level.intValue();
            if (z10) {
                sb2 = new StringBuilder();
                abstractC1634f = abstractC1583c.f17924d;
                if (abstractC1634f != null) {
                    throw new IllegalStateException("cannot request log site information prior to postProcess()");
                }
                if (B8.h.A(2, abstractC1634f, sb2)) {
                    sb2.append(' ');
                }
                if (z10) {
                    c1652g0 = abstractC1583c.f17926f;
                    if (c1652g0 != null) {
                        if (c1652g0 == null) {
                            throw new IllegalStateException("cannot get arguments unless a template context exists");
                        }
                        objArr2 = abstractC1583c.f17927g;
                        if (objArr2 == null) {
                            throw new IllegalStateException("cannot get arguments before calling log()");
                        }
                        A a10 = new A(c1652g0, objArr2, sb2);
                        c1652g1 = a10.f17557a;
                        c1652g1.f18017a.a(a10);
                        i10 = a10.f17558b;
                        if (((i10 + 1) & i10) == 0) {
                        }
                        throw O0.d(String.format("unreferenced arguments [first missing index=%d]", Integer.valueOf(Integer.numberOfTrailingZeros(~i10))), c1652g1.f18018b);
                    }
                    if (c1652g0 != null) {
                        throw new IllegalStateException("cannot get literal argument if a template context exists");
                    }
                    objArr = abstractC1583c.f17927g;
                    if (objArr == null) {
                        throw new IllegalStateException("cannot get literal argument before calling log()");
                    }
                    sb2.append(G.a(objArr[0]));
                    int i11 = C1635f0.f17996a;
                    d10 = new D("[CONTEXT ", " ]", sb2);
                    y10.a(p10, d10);
                    if (d10.f17336b) {
                        d10.f17335a.append(" ]");
                    }
                } else {
                    c1652g0 = abstractC1583c.f17926f;
                    if (c1652g0 != null) {
                        if (c1652g0 == null) {
                            throw new IllegalStateException("cannot get arguments unless a template context exists");
                        }
                        objArr2 = abstractC1583c.f17927g;
                        if (objArr2 == null) {
                            throw new IllegalStateException("cannot get arguments before calling log()");
                        }
                        A a11 = new A(c1652g0, objArr2, sb2);
                        c1652g1 = a11.f17557a;
                        c1652g1.f18017a.a(a11);
                        i10 = a11.f17558b;
                        if (((i10 + 1) & i10) == 0) {
                        }
                        throw O0.d(String.format("unreferenced arguments [first missing index=%d]", Integer.valueOf(Integer.numberOfTrailingZeros(~i10))), c1652g1.f18018b);
                    }
                    if (c1652g0 != null) {
                        throw new IllegalStateException("cannot get literal argument if a template context exists");
                    }
                    objArr = abstractC1583c.f17927g;
                    if (objArr == null) {
                        throw new IllegalStateException("cannot get literal argument before calling log()");
                    }
                    sb2.append(G.a(objArr[0]));
                    int i12 = C1635f0.f17996a;
                    d10 = new D("[CONTEXT ", " ]", sb2);
                    y10.a(p10, d10);
                    if (d10.f17336b) {
                        d10.f17335a.append(" ]");
                    }
                }
                string = sb2.toString();
            } else {
                int i13 = C1635f0.f17996a;
                if (abstractC1583c.f17926f != null || y10.b() > set.size() || !set.containsAll(y10.c())) {
                    sb2 = new StringBuilder();
                    abstractC1634f = abstractC1583c.f17924d;
                    if (abstractC1634f != null) {
                        throw new IllegalStateException("cannot request log site information prior to postProcess()");
                    }
                    if (B8.h.A(2, abstractC1634f, sb2)) {
                        sb2.append(' ');
                    }
                    if (z10 || abstractC1583c.f17926f == null) {
                        c1652g0 = abstractC1583c.f17926f;
                        if (c1652g0 != null) {
                            if (c1652g0 == null) {
                                throw new IllegalStateException("cannot get arguments unless a template context exists");
                            }
                            objArr2 = abstractC1583c.f17927g;
                            if (objArr2 == null) {
                                throw new IllegalStateException("cannot get arguments before calling log()");
                            }
                            A a12 = new A(c1652g0, objArr2, sb2);
                            c1652g1 = a12.f17557a;
                            c1652g1.f18017a.a(a12);
                            i10 = a12.f17558b;
                            if (((i10 + 1) & i10) == 0 || (a12.f17559c > 31 && i10 != -1)) {
                                throw O0.d(String.format("unreferenced arguments [first missing index=%d]", Integer.valueOf(Integer.numberOfTrailingZeros(~i10))), c1652g1.f18018b);
                            }
                            N0 n10 = c1652g1.f18017a;
                            int i14 = a12.f17264f;
                            String str2 = c1652g1.f18018b;
                            int length = str2.length();
                            StringBuilder sb3 = a12.f17263e;
                            n10.b(i14, length, str2, sb3);
                            if (abstractC1583c.f17926f == null) {
                                throw new IllegalStateException("cannot get arguments unless a template context exists");
                            }
                            Object[] objArr3 = abstractC1583c.f17927g;
                            if (objArr3 == null) {
                                throw new IllegalStateException("cannot get arguments before calling log()");
                            }
                            if (objArr3.length > a12.f17559c + 1) {
                                sb3.append(" [ERROR: UNUSED LOG ARGUMENTS]");
                            }
                        } else {
                            if (c1652g0 != null) {
                                throw new IllegalStateException("cannot get literal argument if a template context exists");
                            }
                            objArr = abstractC1583c.f17927g;
                            if (objArr == null) {
                                throw new IllegalStateException("cannot get literal argument before calling log()");
                            }
                            sb2.append(G.a(objArr[0]));
                        }
                        int i15 = C1635f0.f17996a;
                        d10 = new D("[CONTEXT ", " ]", sb2);
                        y10.a(p10, d10);
                        if (d10.f17336b) {
                            d10.f17335a.append(" ]");
                        }
                    } else {
                        sb2.append("(REDACTED) ");
                        sb2.append(abstractC1583c.f17926f.f18018b);
                    }
                    string = sb2.toString();
                } else {
                    if (abstractC1583c.f17926f != null) {
                        throw new IllegalStateException("cannot get literal argument if a template context exists");
                    }
                    Object[] objArr4 = abstractC1583c.f17927g;
                    if (objArr4 == null) {
                        throw new IllegalStateException("cannot get literal argument before calling log()");
                    }
                    string = G.a(objArr4[0]);
                }
            }
            Throwable th = (Throwable) abstractC1583c.h().d(yg.f18508a);
            int iB = C1770n0.b(level2);
            if (iB == 2) {
                Log.v(str, string, th);
                return;
            }
            if (iB == 3) {
                Log.d(str, string, th);
                return;
            }
            if (iB == 4) {
                Log.i(str, string, th);
            } else if (iB != 5) {
                Log.e(str, string, th);
            } else {
                Log.w(str, string, th);
            }
        }
    }

    @Override // com.google.android.gms.internal.measurement.F
    public final boolean b(Level level) {
        int iB = C1770n0.b(level);
        return Log.isLoggable(this.f18399b, iB) || Log.isLoggable("all", iB);
    }

    @Override // com.google.android.gms.internal.measurement.F
    public final void c(E e10) {
        e(e10, this.f18399b, this.f18400c, this.f18401d, this.f18402e);
    }
}
