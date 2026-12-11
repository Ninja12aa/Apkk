package g3;

import com.google.android.gms.internal.measurement.AbstractC0863j0;
import com.google.android.gms.internal.measurement.M3;
import com.google.android.gms.internal.measurement.O3;
import com.google.android.gms.internal.measurement.P4;
import com.google.android.gms.internal.measurement.Q3;
import com.google.android.gms.internal.measurement.S3;
import com.google.android.gms.internal.measurement.T3;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.regex.Pattern;
import java.util.regex.PatternSyntaxException;

/* renamed from: g3.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1350b {

    /* renamed from: a, reason: collision with root package name */
    public final String f9435a;

    /* renamed from: b, reason: collision with root package name */
    public final int f9436b;

    /* renamed from: c, reason: collision with root package name */
    public Boolean f9437c;

    /* renamed from: d, reason: collision with root package name */
    public Boolean f9438d;

    /* renamed from: e, reason: collision with root package name */
    public Long f9439e;

    /* renamed from: f, reason: collision with root package name */
    public Long f9440f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f9441g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ C1353c f9442h;

    /* renamed from: i, reason: collision with root package name */
    public final AbstractC0863j0 f9443i;

    public C1350b(String str, int i5) {
        this.f9435a = str;
        this.f9436b = i5;
    }

    public static Boolean c(Boolean bool, boolean z2) {
        if (bool == null) {
            return null;
        }
        return Boolean.valueOf(bool.booleanValue() != z2);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static Boolean d(String str, T3 t3, X x6) {
        List y6;
        F2.C.h(t3);
        if (str != null && t3.t() && t3.B() != 1 && (t3.B() != 7 ? t3.u() : t3.z() != 0)) {
            int B6 = t3.B();
            boolean x7 = t3.x();
            String v3 = (x7 || B6 == 2 || B6 == 7) ? t3.v() : t3.v().toUpperCase(Locale.ENGLISH);
            if (t3.z() == 0) {
                y6 = null;
            } else {
                y6 = t3.y();
                if (!x7) {
                    ArrayList arrayList = new ArrayList(y6.size());
                    Iterator it = y6.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((String) it.next()).toUpperCase(Locale.ENGLISH));
                    }
                    y6 = Collections.unmodifiableList(arrayList);
                }
            }
            String str2 = B6 == 2 ? v3 : null;
            if (B6 != 7 ? v3 != null : y6 != null && !y6.isEmpty()) {
                if (!x7 && B6 != 2) {
                    str = str.toUpperCase(Locale.ENGLISH);
                }
                switch (B6 - 1) {
                    case 1:
                        if (str2 != null) {
                            try {
                                return Boolean.valueOf(Pattern.compile(str2, true != x7 ? 66 : 0).matcher(str).matches());
                            } catch (PatternSyntaxException unused) {
                                if (x6 != null) {
                                    x6.f9398a0.b(str2, "Invalid regular expression in REGEXP audience filter. expression");
                                    break;
                                }
                            }
                        }
                        break;
                    case 2:
                        return Boolean.valueOf(str.startsWith(v3));
                    case 3:
                        return Boolean.valueOf(str.endsWith(v3));
                    case 4:
                        return Boolean.valueOf(str.contains(v3));
                    case 5:
                        return Boolean.valueOf(str.equals(v3));
                    case 6:
                        if (y6 != null) {
                            return Boolean.valueOf(y6.contains(str));
                        }
                        break;
                }
            }
        }
        return null;
    }

    public static Boolean e(long j, Q3 q32) {
        try {
            return f(new BigDecimal(j), q32, 0.0d);
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    public static Boolean f(BigDecimal bigDecimal, Q3 q32, double d4) {
        BigDecimal bigDecimal2;
        BigDecimal bigDecimal3;
        BigDecimal bigDecimal4;
        F2.C.h(q32);
        if (q32.t()) {
            if (q32.D() != 1 && (q32.D() != 5 ? q32.w() : q32.y() && q32.A())) {
                int D5 = q32.D();
                try {
                    if (q32.D() == 5) {
                        if (P1.g0(q32.z()) && P1.g0(q32.B())) {
                            BigDecimal bigDecimal5 = new BigDecimal(q32.z());
                            bigDecimal4 = new BigDecimal(q32.B());
                            bigDecimal3 = bigDecimal5;
                            bigDecimal2 = null;
                        }
                    } else if (P1.g0(q32.x())) {
                        bigDecimal2 = new BigDecimal(q32.x());
                        bigDecimal3 = null;
                        bigDecimal4 = null;
                    }
                    if (D5 != 5 ? bigDecimal2 != null : bigDecimal3 != null) {
                        int i5 = D5 - 1;
                        if (i5 != 1) {
                            if (i5 != 2) {
                                if (i5 != 3) {
                                    if (i5 == 4 && bigDecimal3 != null) {
                                        return Boolean.valueOf(bigDecimal.compareTo(bigDecimal3) >= 0 && bigDecimal.compareTo(bigDecimal4) <= 0);
                                    }
                                } else if (bigDecimal2 != null) {
                                    if (d4 != 0.0d) {
                                        return Boolean.valueOf(bigDecimal.compareTo(bigDecimal2.subtract(new BigDecimal(d4).multiply(new BigDecimal(2)))) > 0 && bigDecimal.compareTo(bigDecimal2.add(new BigDecimal(d4).multiply(new BigDecimal(2)))) < 0);
                                    }
                                    return Boolean.valueOf(bigDecimal.compareTo(bigDecimal2) == 0);
                                }
                            } else if (bigDecimal2 != null) {
                                return Boolean.valueOf(bigDecimal.compareTo(bigDecimal2) > 0);
                            }
                        } else if (bigDecimal2 != null) {
                            return Boolean.valueOf(bigDecimal.compareTo(bigDecimal2) < 0);
                        }
                    }
                } catch (NumberFormatException unused) {
                }
            }
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:197:0x02b1, code lost:
    
        r16 = r3;
        r17 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:199:0x0292, code lost:
    
        r16 = r3;
        r17 = r4;
     */
    /* JADX WARN: Removed duplicated region for block: B:53:0x03bd  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x03c8 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x03c9  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x03c0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean a(java.lang.Long r19, java.lang.Long r20, com.google.android.gms.internal.measurement.C1005y4 r21, long r22, g3.r r24, boolean r25) {
        /*
            Method dump skipped, instructions count: 1067
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: g3.C1350b.a(java.lang.Long, java.lang.Long, com.google.android.gms.internal.measurement.y4, long, g3.r, boolean):boolean");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean b(Long l6, Long l7, P4 p42, boolean z2) {
        com.google.android.gms.internal.measurement.B1.a();
        C1396q0 c1396q0 = (C1396q0) this.f9442h.f2277S;
        boolean N5 = c1396q0.f9711V.N(this.f9435a, G.f9066D0);
        S3 s32 = (S3) this.f9443i;
        boolean x6 = s32.x();
        boolean y6 = s32.y();
        boolean A6 = s32.A();
        Object[] objArr = x6 || y6 || A6;
        Boolean bool = null;
        r4 = null;
        Boolean bool2 = null;
        bool = null;
        bool = null;
        bool = null;
        Boolean f6 = null;
        bool = null;
        X x7 = c1396q0.f9713X;
        if (z2 && objArr != true) {
            C1396q0.i(x7);
            x7.f9403f0.c(Integer.valueOf(this.f9436b), "Property filter already evaluated true and it is not associated with an enhanced audience. audience ID, filter ID", s32.t() ? Integer.valueOf(s32.u()) : null);
            return true;
        }
        O3 w3 = s32.w();
        boolean y7 = w3.y();
        boolean y8 = p42.y();
        S s6 = c1396q0.f9717b0;
        if (y8) {
            if (w3.v()) {
                bool = c(e(p42.z(), w3.w()), y7);
            } else {
                C1396q0.i(x7);
                x7.f9398a0.b(s6.c(p42.v()), "No number filter for long property. property");
            }
        } else if (p42.C()) {
            if (w3.v()) {
                double D5 = p42.D();
                try {
                    bool2 = f(new BigDecimal(D5), w3.w(), Math.ulp(D5));
                } catch (NumberFormatException unused) {
                }
                bool = c(bool2, y7);
            } else {
                C1396q0.i(x7);
                x7.f9398a0.b(s6.c(p42.v()), "No number filter for double property. property");
            }
        } else if (!p42.w()) {
            C1396q0.i(x7);
            x7.f9398a0.b(s6.c(p42.v()), "User property has no value, property");
        } else if (w3.t()) {
            String x8 = p42.x();
            T3 u3 = w3.u();
            C1396q0.i(x7);
            bool = c(d(x8, u3, x7), y7);
        } else if (!w3.v()) {
            C1396q0.i(x7);
            x7.f9398a0.b(s6.c(p42.v()), "No string or number filter defined. property");
        } else if (P1.g0(p42.x())) {
            String x9 = p42.x();
            Q3 w6 = w3.w();
            if (P1.g0(x9)) {
                try {
                    f6 = f(new BigDecimal(x9), w6, 0.0d);
                } catch (NumberFormatException unused2) {
                }
            }
            bool = c(f6, y7);
        } else {
            C1396q0.i(x7);
            x7.f9398a0.c(s6.c(p42.v()), "Invalid user property value for Numeric number filter. property, value", p42.x());
        }
        C1396q0.i(x7);
        x7.f9403f0.b(bool == null ? "null" : bool, "Property filter result");
        if (bool == null) {
            return false;
        }
        this.f9437c = Boolean.TRUE;
        if (!A6 || bool.booleanValue()) {
            if (!z2 || s32.x()) {
                this.f9438d = bool;
            }
            if (bool.booleanValue() && objArr != false && p42.t()) {
                long u5 = p42.u();
                if (l6 != null) {
                    u5 = l6.longValue();
                }
                if (N5 && s32.x() && !s32.y() && l7 != null) {
                    u5 = l7.longValue();
                }
                if (s32.y()) {
                    this.f9440f = Long.valueOf(u5);
                } else {
                    this.f9439e = Long.valueOf(u5);
                }
            }
        }
        return true;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C1350b(C1353c c1353c, String str, int i5, M3 m32) {
        this(str, i5);
        this.f9441g = 0;
        Objects.requireNonNull(c1353c);
        this.f9442h = c1353c;
        this.f9443i = m32;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C1350b(C1353c c1353c, String str, int i5, S3 s32) {
        this(str, i5);
        this.f9441g = 1;
        Objects.requireNonNull(c1353c);
        this.f9442h = c1353c;
        this.f9443i = s32;
    }
}
