package com.google.android.gms.measurement.internal;

import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.measurement.zzff$zzd;
import com.google.android.gms.internal.measurement.zzff$zzf;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;
import java.util.regex.PatternSyntaxException;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public abstract class zzz {
    String zza;
    int zzb;
    Boolean zzc;
    Boolean zzd;
    Long zze;
    Long zzf;

    /* JADX WARN: Code restructure failed: missing block: B:68:0x0080, code lost:
    
        if (r3 != null) goto L36;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static Boolean zza(BigDecimal bigDecimal, zzff$zzd zzff_zzd, double d) {
        BigDecimal bigDecimal2;
        BigDecimal bigDecimal3;
        BigDecimal bigDecimal4;
        Preconditions.checkNotNull(zzff_zzd);
        if (zzff_zzd.zzh() && zzff_zzd.zza() != zzff$zzd.zza.UNKNOWN_COMPARISON_TYPE) {
            zzff$zzd.zza zza = zzff_zzd.zza();
            zzff$zzd.zza zzaVar = zzff$zzd.zza.BETWEEN;
            if (zza == zzaVar) {
                if (!zzff_zzd.zzl() || !zzff_zzd.zzk()) {
                    return null;
                }
            } else if (!zzff_zzd.zzi()) {
                return null;
            }
            zzff$zzd.zza zza2 = zzff_zzd.zza();
            if (zzff_zzd.zza() == zzaVar) {
                if (zznl.zzb(zzff_zzd.zzf()) && zznl.zzb(zzff_zzd.zze())) {
                    try {
                        BigDecimal bigDecimal5 = new BigDecimal(zzff_zzd.zzf());
                        bigDecimal4 = new BigDecimal(zzff_zzd.zze());
                        bigDecimal3 = bigDecimal5;
                        bigDecimal2 = null;
                    } catch (NumberFormatException unused) {
                    }
                }
                return null;
            }
            if (!zznl.zzb(zzff_zzd.zzd())) {
                return null;
            }
            try {
                bigDecimal2 = new BigDecimal(zzff_zzd.zzd());
                bigDecimal3 = null;
                bigDecimal4 = null;
            } catch (NumberFormatException unused2) {
            }
            if (zza2 == zzaVar) {
                if (bigDecimal3 == null) {
                    return null;
                }
            }
            int i = zzt.zzb[zza2.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4 || bigDecimal3 == null) {
                            return null;
                        }
                        if (bigDecimal.compareTo(bigDecimal3) >= 0 && bigDecimal.compareTo(bigDecimal4) <= 0) {
                            r2 = true;
                        }
                        return Boolean.valueOf(r2);
                    }
                    if (bigDecimal2 != null) {
                        if (d == 0.0d) {
                            return Boolean.valueOf(bigDecimal.compareTo(bigDecimal2) == 0);
                        }
                        if (bigDecimal.compareTo(bigDecimal2.subtract(new BigDecimal(d).multiply(new BigDecimal(2)))) > 0 && bigDecimal.compareTo(bigDecimal2.add(new BigDecimal(d).multiply(new BigDecimal(2)))) < 0) {
                            r2 = true;
                        }
                        return Boolean.valueOf(r2);
                    }
                } else if (bigDecimal2 != null) {
                    return Boolean.valueOf(bigDecimal.compareTo(bigDecimal2) > 0);
                }
            } else if (bigDecimal2 != null) {
                return Boolean.valueOf(bigDecimal.compareTo(bigDecimal2) < 0);
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract int zza();

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract boolean zzb();

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract boolean zzc();

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Boolean zza(String str, zzff$zzf zzff_zzf, zzfw zzfwVar) {
        String zze;
        List list;
        Preconditions.checkNotNull(zzff_zzf);
        if (str == null || !zzff_zzf.zzj() || zzff_zzf.zzb() == zzff$zzf.zza.UNKNOWN_MATCH_TYPE) {
            return null;
        }
        zzff$zzf.zza zzb = zzff_zzf.zzb();
        zzff$zzf.zza zzaVar = zzff$zzf.zza.IN_LIST;
        if (zzb == zzaVar) {
            if (zzff_zzf.zza() == 0) {
                return null;
            }
        } else if (!zzff_zzf.zzi()) {
            return null;
        }
        zzff$zzf.zza zzb2 = zzff_zzf.zzb();
        boolean zzg = zzff_zzf.zzg();
        if (zzg || zzb2 == zzff$zzf.zza.REGEXP || zzb2 == zzaVar) {
            zze = zzff_zzf.zze();
        } else {
            zze = zzff_zzf.zze().toUpperCase(Locale.ENGLISH);
        }
        String str2 = zze;
        if (zzff_zzf.zza() == 0) {
            list = null;
        } else {
            List zzf = zzff_zzf.zzf();
            if (!zzg) {
                ArrayList arrayList = new ArrayList(zzf.size());
                Iterator it = zzf.iterator();
                while (it.hasNext()) {
                    arrayList.add(((String) it.next()).toUpperCase(Locale.ENGLISH));
                }
                zzf = Collections.unmodifiableList(arrayList);
            }
            list = zzf;
        }
        return zza(str, zzb2, zzg, str2, list, zzb2 == zzff$zzf.zza.REGEXP ? str2 : null, zzfwVar);
    }

    private static Boolean zza(String str, zzff$zzf.zza zzaVar, boolean z, String str2, List list, String str3, zzfw zzfwVar) {
        if (str == null) {
            return null;
        }
        if (zzaVar == zzff$zzf.zza.IN_LIST) {
            if (list == null || list.isEmpty()) {
                return null;
            }
        } else if (str2 == null) {
            return null;
        }
        if (!z && zzaVar != zzff$zzf.zza.REGEXP) {
            str = str.toUpperCase(Locale.ENGLISH);
        }
        switch (zzt.zza[zzaVar.ordinal()]) {
            case 1:
                if (str3 == null) {
                    return null;
                }
                try {
                    return Boolean.valueOf(Pattern.compile(str3, z ? 0 : 66).matcher(str).matches());
                } catch (PatternSyntaxException unused) {
                    if (zzfwVar != null) {
                        zzfwVar.zzu().zza("Invalid regular expression in REGEXP audience filter. expression", str3);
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

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Boolean zza(double d, zzff$zzd zzff_zzd) {
        try {
            return zza(new BigDecimal(d), zzff_zzd, Math.ulp(d));
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Boolean zza(long j, zzff$zzd zzff_zzd) {
        try {
            return zza(new BigDecimal(j), zzff_zzd, 0.0d);
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Boolean zza(String str, zzff$zzd zzff_zzd) {
        if (!zznl.zzb(str)) {
            return null;
        }
        try {
            return zza(new BigDecimal(str), zzff_zzd, 0.0d);
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Boolean zza(Boolean bool, boolean z) {
        if (bool == null) {
            return null;
        }
        return Boolean.valueOf(bool.booleanValue() != z);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzz(String str, int i) {
        this.zza = str;
        this.zzb = i;
    }
}
