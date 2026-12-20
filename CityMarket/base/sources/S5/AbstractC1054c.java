package S5;

import com.google.android.gms.internal.measurement.E7;
import com.google.android.gms.internal.measurement.J7;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;
import java.util.regex.PatternSyntaxException;
import p275r5.C3247p;

/* JADX INFO: renamed from: S5.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1054c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f7234a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f7235b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Boolean f7236c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Boolean f7237d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Long f7238e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Long f7239f;

    public AbstractC1054c(String str, int i10) {
        this.f7234a = str;
        this.f7235b = i10;
    }

    public static Boolean d(Boolean bool, boolean z10) {
        if (bool == null) {
            return null;
        }
        return Boolean.valueOf(bool.booleanValue() != z10);
    }

    public static Boolean e(String str, J7 j10, N2 n10) {
        List listD;
        C3247p.h(j10);
        if (str == null || !j10.y() || j10.H() == 1) {
            return null;
        }
        if (j10.H() == 7) {
            if (j10.E() == 0) {
                return null;
            }
        } else if (!j10.z()) {
            return null;
        }
        int iH = j10.H();
        boolean zC = j10.C();
        String strA = (zC || iH == 2 || iH == 7) ? j10.A() : j10.A().toUpperCase(Locale.ENGLISH);
        if (j10.E() == 0) {
            listD = null;
        } else {
            listD = j10.D();
            if (!zC) {
                ArrayList arrayList = new ArrayList(listD.size());
                Iterator it = listD.iterator();
                while (it.hasNext()) {
                    arrayList.add(((String) it.next()).toUpperCase(Locale.ENGLISH));
                }
                listD = Collections.unmodifiableList(arrayList);
            }
        }
        String str2 = iH == 2 ? strA : null;
        if (iH == 7) {
            if (listD == null || listD.isEmpty()) {
                return null;
            }
        } else if (strA == null) {
            return null;
        }
        if (!zC && iH != 2) {
            str = str.toUpperCase(Locale.ENGLISH);
        }
        switch (iH - 1) {
            case 1:
                if (str2 == null) {
                    return null;
                }
                try {
                    return Boolean.valueOf(Pattern.compile(str2, true != zC ? 66 : 0).matcher(str).matches());
                } catch (PatternSyntaxException unused) {
                    if (n10 == null) {
                        return null;
                    }
                    n10.f6998i.b(str2, "Invalid regular expression in REGEXP audience filter. expression");
                    return null;
                }
            case 2:
                return Boolean.valueOf(str.startsWith(strA));
            case 3:
                return Boolean.valueOf(str.endsWith(strA));
            case 4:
                return Boolean.valueOf(str.contains(strA));
            case 5:
                return Boolean.valueOf(str.equals(strA));
            case 6:
                if (listD == null) {
                    return null;
                }
                return Boolean.valueOf(listD.contains(str));
            default:
                return null;
        }
    }

    public static Boolean f(long j10, E7 e10) {
        try {
            return g(new BigDecimal(j10), e10, 0.0d);
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    public static Boolean g(BigDecimal bigDecimal, E7 e10, double d10) {
        BigDecimal bigDecimal2;
        BigDecimal bigDecimal3;
        BigDecimal bigDecimal4;
        C3247p.h(e10);
        if (e10.y()) {
            if (e10.J() != 1) {
                if (e10.J() == 5) {
                    if (!e10.D() || !e10.F()) {
                        return null;
                    }
                } else if (!e10.B()) {
                    return null;
                }
                int iJ = e10.J();
                if (e10.J() == 5) {
                    if (t6.M(e10.E()) && t6.M(e10.G())) {
                        try {
                            BigDecimal bigDecimal5 = new BigDecimal(e10.E());
                            bigDecimal4 = new BigDecimal(e10.G());
                            bigDecimal3 = bigDecimal5;
                            bigDecimal2 = null;
                        } catch (NumberFormatException unused) {
                        }
                    }
                    return null;
                }
                if (!t6.M(e10.C())) {
                    return null;
                }
                try {
                    bigDecimal2 = new BigDecimal(e10.C());
                    bigDecimal3 = null;
                    bigDecimal4 = null;
                } catch (NumberFormatException unused2) {
                }
                if (iJ == 5) {
                    if (bigDecimal3 == null) {
                        return null;
                    }
                } else if (bigDecimal2 == null) {
                    return null;
                }
                int i10 = iJ - 1;
                if (i10 == 1) {
                    if (bigDecimal2 == null) {
                        return null;
                    }
                    return Boolean.valueOf(bigDecimal.compareTo(bigDecimal2) < 0);
                }
                if (i10 == 2) {
                    if (bigDecimal2 == null) {
                        return null;
                    }
                    return Boolean.valueOf(bigDecimal.compareTo(bigDecimal2) > 0);
                }
                if (i10 != 3) {
                    if (i10 == 4 && bigDecimal3 != null) {
                        return Boolean.valueOf(bigDecimal.compareTo(bigDecimal3) >= 0 && bigDecimal.compareTo(bigDecimal4) <= 0);
                    }
                    return null;
                }
                if (bigDecimal2 == null) {
                    return null;
                }
                if (d10 != 0.0d) {
                    return Boolean.valueOf(bigDecimal.compareTo(bigDecimal2.subtract(new BigDecimal(d10).multiply(new BigDecimal(2)))) > 0 && bigDecimal.compareTo(bigDecimal2.add(new BigDecimal(d10).multiply(new BigDecimal(2)))) < 0);
                }
                return Boolean.valueOf(bigDecimal.compareTo(bigDecimal2) == 0);
            }
        }
        return null;
    }

    public abstract int a();

    public abstract boolean b();

    public abstract boolean c();
}
