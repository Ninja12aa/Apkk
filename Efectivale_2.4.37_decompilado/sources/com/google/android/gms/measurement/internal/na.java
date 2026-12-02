package com.google.android.gms.measurement.internal;

import com.google.android.gms.internal.measurement.zzex;
import j$.util.DesugarCollections;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;
import java.util.regex.PatternSyntaxException;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class na {

    /* renamed from: a, reason: collision with root package name */
    final String f8497a;

    /* renamed from: b, reason: collision with root package name */
    final int f8498b;

    /* renamed from: c, reason: collision with root package name */
    Boolean f8499c;

    /* renamed from: d, reason: collision with root package name */
    Boolean f8500d;

    /* renamed from: e, reason: collision with root package name */
    Long f8501e;

    /* renamed from: f, reason: collision with root package name */
    Long f8502f;

    /* JADX INFO: Access modifiers changed from: package-private */
    public na(String str, int i6) {
        this.f8497a = str;
        this.f8498b = i6;
    }

    private static Boolean d(String str, int i6, boolean z6, String str2, List list, String str3, m3 m3Var) {
        int i7;
        if (i6 == 7) {
            if (list == null || list.isEmpty()) {
                return null;
            }
        } else if (str2 == null) {
            return null;
        }
        if (!z6 && i6 != 2) {
            str = str.toUpperCase(Locale.ENGLISH);
        }
        switch (i6 - 1) {
            case 1:
                if (str3 == null) {
                    return null;
                }
                if (true != z6) {
                    i7 = 66;
                } else {
                    i7 = 0;
                }
                try {
                    return Boolean.valueOf(Pattern.compile(str3, i7).matcher(str).matches());
                } catch (PatternSyntaxException unused) {
                    if (m3Var != null) {
                        m3Var.w().b("Invalid regular expression in REGEXP audience filter. expression", str3);
                    }
                    return null;
                }
            case 2:
                return Boolean.valueOf(str.startsWith(str2));
            case 3:
                return Boolean.valueOf(str.endsWith(str2));
            case 4:
                return Boolean.valueOf(str.contains(str2));
            case 5:
                return Boolean.valueOf(str.equals(str2));
            case 6:
                if (list == null) {
                    return null;
                }
                return Boolean.valueOf(list.contains(str));
            default:
                return null;
        }
    }

    static Boolean e(BigDecimal bigDecimal, com.google.android.gms.internal.measurement.zzeq zzeqVar, double d6) {
        BigDecimal bigDecimal2;
        BigDecimal bigDecimal3;
        BigDecimal bigDecimal4;
        t1.e.m(zzeqVar);
        if (zzeqVar.zzg()) {
            boolean z6 = true;
            if (zzeqVar.zzm() != 1) {
                if (zzeqVar.zzm() == 5) {
                    if (!zzeqVar.zzk() || !zzeqVar.zzj()) {
                        return null;
                    }
                } else if (!zzeqVar.zzh()) {
                    return null;
                }
                int zzm = zzeqVar.zzm();
                if (zzeqVar.zzm() == 5) {
                    if (x9.N(zzeqVar.zze()) && x9.N(zzeqVar.zzd())) {
                        try {
                            BigDecimal bigDecimal5 = new BigDecimal(zzeqVar.zze());
                            bigDecimal4 = new BigDecimal(zzeqVar.zzd());
                            bigDecimal3 = bigDecimal5;
                            bigDecimal2 = null;
                        } catch (NumberFormatException unused) {
                        }
                    }
                    return null;
                }
                if (!x9.N(zzeqVar.zzc())) {
                    return null;
                }
                try {
                    bigDecimal2 = new BigDecimal(zzeqVar.zzc());
                    bigDecimal3 = null;
                    bigDecimal4 = null;
                } catch (NumberFormatException unused2) {
                }
                if (zzm == 5) {
                    if (bigDecimal3 == null) {
                        return null;
                    }
                } else if (bigDecimal2 == null) {
                    return null;
                }
                int i6 = zzm - 1;
                if (i6 != 1) {
                    if (i6 != 2) {
                        if (i6 != 3) {
                            if (i6 != 4 || bigDecimal3 == null) {
                                return null;
                            }
                            if (bigDecimal.compareTo(bigDecimal3) < 0 || bigDecimal.compareTo(bigDecimal4) > 0) {
                                z6 = false;
                            }
                            return Boolean.valueOf(z6);
                        }
                        if (bigDecimal2 == null) {
                            return null;
                        }
                        if (d6 != 0.0d) {
                            if (bigDecimal.compareTo(bigDecimal2.subtract(new BigDecimal(d6).multiply(new BigDecimal(2)))) <= 0 || bigDecimal.compareTo(bigDecimal2.add(new BigDecimal(d6).multiply(new BigDecimal(2)))) >= 0) {
                                z6 = false;
                            }
                            return Boolean.valueOf(z6);
                        }
                        if (bigDecimal.compareTo(bigDecimal2) != 0) {
                            z6 = false;
                        }
                        return Boolean.valueOf(z6);
                    }
                    if (bigDecimal2 == null) {
                        return null;
                    }
                    if (bigDecimal.compareTo(bigDecimal2) <= 0) {
                        z6 = false;
                    }
                    return Boolean.valueOf(z6);
                }
                if (bigDecimal2 == null) {
                    return null;
                }
                if (bigDecimal.compareTo(bigDecimal2) >= 0) {
                    z6 = false;
                }
                return Boolean.valueOf(z6);
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Boolean f(String str, zzex zzexVar, m3 m3Var) {
        String zzd;
        List list;
        String str2;
        t1.e.m(zzexVar);
        if (str == null || !zzexVar.zzi() || zzexVar.zzj() == 1) {
            return null;
        }
        if (zzexVar.zzj() == 7) {
            if (zzexVar.zza() == 0) {
                return null;
            }
        } else if (!zzexVar.zzh()) {
            return null;
        }
        int zzj = zzexVar.zzj();
        boolean zzf = zzexVar.zzf();
        if (!zzf && zzj != 2 && zzj != 7) {
            zzd = zzexVar.zzd().toUpperCase(Locale.ENGLISH);
        } else {
            zzd = zzexVar.zzd();
        }
        String str3 = zzd;
        if (zzexVar.zza() == 0) {
            list = null;
        } else {
            List zze = zzexVar.zze();
            if (!zzf) {
                ArrayList arrayList = new ArrayList(zze.size());
                Iterator it = zze.iterator();
                while (it.hasNext()) {
                    arrayList.add(((String) it.next()).toUpperCase(Locale.ENGLISH));
                }
                zze = DesugarCollections.unmodifiableList(arrayList);
            }
            list = zze;
        }
        if (zzj == 2) {
            str2 = str3;
        } else {
            str2 = null;
        }
        return d(str, zzj, zzf, str3, list, str2, m3Var);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Boolean g(double d6, com.google.android.gms.internal.measurement.zzeq zzeqVar) {
        try {
            return e(new BigDecimal(d6), zzeqVar, Math.ulp(d6));
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Boolean h(long j6, com.google.android.gms.internal.measurement.zzeq zzeqVar) {
        try {
            return e(new BigDecimal(j6), zzeqVar, 0.0d);
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Boolean i(String str, com.google.android.gms.internal.measurement.zzeq zzeqVar) {
        if (!x9.N(str)) {
            return null;
        }
        try {
            return e(new BigDecimal(str), zzeqVar, 0.0d);
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Boolean j(Boolean bool, boolean z6) {
        boolean z7;
        if (bool == null) {
            return null;
        }
        if (bool.booleanValue() != z6) {
            z7 = true;
        } else {
            z7 = false;
        }
        return Boolean.valueOf(z7);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract int a();

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract boolean b();

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract boolean c();
}
