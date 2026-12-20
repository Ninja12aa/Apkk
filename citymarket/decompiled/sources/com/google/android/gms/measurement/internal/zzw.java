package com.google.android.gms.measurement.internal;

import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.VisibleForTesting;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;
import java.util.regex.PatternSyntaxException;

/* loaded from: classes2.dex */
abstract class zzw {
    final String zzb;
    final int zzc;
    Boolean zzd;
    Boolean zze;
    Long zzf;
    Long zzg;

    zzw(String str, int i10) {
        this.zzb = str;
        this.zzc = i10;
    }

    private static Boolean zzd(String str, com.google.android.gms.internal.measurement.zzck zzckVar, boolean z10, String str2, List<String> list, String str3, zzem zzemVar) {
        boolean startsWith;
        if (zzckVar == com.google.android.gms.internal.measurement.zzck.IN_LIST) {
            if (list == null || list.size() == 0) {
                return null;
            }
        } else if (str2 == null) {
            return null;
        }
        if (!z10 && zzckVar != com.google.android.gms.internal.measurement.zzck.REGEXP) {
            str = str.toUpperCase(Locale.ENGLISH);
        }
        com.google.android.gms.internal.measurement.zzcd zzcdVar = com.google.android.gms.internal.measurement.zzcd.UNKNOWN_COMPARISON_TYPE;
        switch (zzckVar.ordinal()) {
            case 1:
                if (str3 == null) {
                    return null;
                }
                try {
                    return Boolean.valueOf(Pattern.compile(str3, true != z10 ? 66 : 0).matcher(str).matches());
                } catch (PatternSyntaxException unused) {
                    if (zzemVar != null) {
                        zzemVar.zze().zzb("Invalid regular expression in REGEXP audience filter. expression", str3);
                    }
                    return null;
                }
            case 2:
                startsWith = str.startsWith(str2);
                break;
            case 3:
                startsWith = str.endsWith(str2);
                break;
            case 4:
                startsWith = str.contains(str2);
                break;
            case 5:
                startsWith = str.equals(str2);
                break;
            case 6:
                if (list != null) {
                    startsWith = list.contains(str);
                    break;
                } else {
                    return null;
                }
            default:
                return null;
        }
        return Boolean.valueOf(startsWith);
    }

    @VisibleForTesting
    static Boolean zze(Boolean bool, boolean z10) {
        if (bool == null) {
            return null;
        }
        return Boolean.valueOf(bool.booleanValue() != z10);
    }

    @VisibleForTesting
    static Boolean zzf(String str, com.google.android.gms.internal.measurement.zzcl zzclVar, zzem zzemVar) {
        List<String> list;
        Preconditions.checkNotNull(zzclVar);
        if (str == null || !zzclVar.zza() || zzclVar.zzb() == com.google.android.gms.internal.measurement.zzck.UNKNOWN_MATCH_TYPE) {
            return null;
        }
        com.google.android.gms.internal.measurement.zzck zzb = zzclVar.zzb();
        com.google.android.gms.internal.measurement.zzck zzckVar = com.google.android.gms.internal.measurement.zzck.IN_LIST;
        if (zzb == zzckVar) {
            if (zzclVar.zzh() == 0) {
                return null;
            }
        } else if (!zzclVar.zzc()) {
            return null;
        }
        com.google.android.gms.internal.measurement.zzck zzb2 = zzclVar.zzb();
        boolean zzf = zzclVar.zzf();
        String zzd = (zzf || zzb2 == com.google.android.gms.internal.measurement.zzck.REGEXP || zzb2 == zzckVar) ? zzclVar.zzd() : zzclVar.zzd().toUpperCase(Locale.ENGLISH);
        if (zzclVar.zzh() == 0) {
            list = null;
        } else {
            List<String> zzg = zzclVar.zzg();
            if (!zzf) {
                ArrayList arrayList = new ArrayList(zzg.size());
                Iterator<String> it = zzg.iterator();
                while (it.hasNext()) {
                    arrayList.add(it.next().toUpperCase(Locale.ENGLISH));
                }
                zzg = Collections.unmodifiableList(arrayList);
            }
            list = zzg;
        }
        return zzd(str, zzb2, zzf, zzd, list, zzb2 == com.google.android.gms.internal.measurement.zzck.REGEXP ? zzd : null, zzemVar);
    }

    static Boolean zzg(long j10, com.google.android.gms.internal.measurement.zzce zzceVar) {
        try {
            return zzj(new BigDecimal(j10), zzceVar, 0.0d);
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    static Boolean zzh(double d10, com.google.android.gms.internal.measurement.zzce zzceVar) {
        try {
            return zzj(new BigDecimal(d10), zzceVar, Math.ulp(d10));
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    static Boolean zzi(String str, com.google.android.gms.internal.measurement.zzce zzceVar) {
        if (!zzkk.zzl(str)) {
            return null;
        }
        try {
            return zzj(new BigDecimal(str), zzceVar, 0.0d);
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:36:0x00a6, code lost:
    
        if (r8.compareTo(r4) <= 0) goto L54;
     */
    @VisibleForTesting
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    static Boolean zzj(BigDecimal bigDecimal, com.google.android.gms.internal.measurement.zzce zzceVar, double d10) {
        BigDecimal bigDecimal2;
        BigDecimal bigDecimal3;
        BigDecimal bigDecimal4;
        Preconditions.checkNotNull(zzceVar);
        if (zzceVar.zza() && zzceVar.zzb() != com.google.android.gms.internal.measurement.zzcd.UNKNOWN_COMPARISON_TYPE) {
            com.google.android.gms.internal.measurement.zzcd zzb = zzceVar.zzb();
            com.google.android.gms.internal.measurement.zzcd zzcdVar = com.google.android.gms.internal.measurement.zzcd.BETWEEN;
            if (zzb == zzcdVar) {
                if (!zzceVar.zzg() || !zzceVar.zzi()) {
                    return null;
                }
            } else if (!zzceVar.zze()) {
                return null;
            }
            com.google.android.gms.internal.measurement.zzcd zzb2 = zzceVar.zzb();
            if (zzceVar.zzb() == zzcdVar) {
                if (zzkk.zzl(zzceVar.zzh()) && zzkk.zzl(zzceVar.zzj())) {
                    try {
                        BigDecimal bigDecimal5 = new BigDecimal(zzceVar.zzh());
                        bigDecimal4 = new BigDecimal(zzceVar.zzj());
                        bigDecimal3 = bigDecimal5;
                        bigDecimal2 = null;
                    } catch (NumberFormatException unused) {
                    }
                }
                return null;
            }
            if (!zzkk.zzl(zzceVar.zzf())) {
                return null;
            }
            try {
                bigDecimal2 = new BigDecimal(zzceVar.zzf());
                bigDecimal3 = null;
                bigDecimal4 = null;
            } catch (NumberFormatException unused2) {
            }
            if (zzb2 == zzcdVar) {
                if (bigDecimal3 == null) {
                    return null;
                }
            } else if (bigDecimal2 == null) {
                return null;
            }
            com.google.android.gms.internal.measurement.zzck zzckVar = com.google.android.gms.internal.measurement.zzck.UNKNOWN_MATCH_TYPE;
            int ordinal = zzb2.ordinal();
            if (ordinal == 1) {
                if (bigDecimal2 == null) {
                    return null;
                }
                return Boolean.valueOf(bigDecimal.compareTo(bigDecimal2) < 0);
            }
            if (ordinal == 2) {
                if (bigDecimal2 == null) {
                    return null;
                }
                return Boolean.valueOf(bigDecimal.compareTo(bigDecimal2) > 0);
            }
            if (ordinal != 3) {
                if (ordinal != 4 || bigDecimal3 == null) {
                    return null;
                }
                if (bigDecimal.compareTo(bigDecimal3) >= 0) {
                }
            } else {
                if (bigDecimal2 == null) {
                    return null;
                }
                r2 = d10 == 0.0d ? false : false;
            }
            return Boolean.valueOf(r2);
        }
        return null;
    }

    abstract int zza();

    abstract boolean zzb();

    abstract boolean zzc();
}
