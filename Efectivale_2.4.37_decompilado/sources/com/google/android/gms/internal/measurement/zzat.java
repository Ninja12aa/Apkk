package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class zzat implements Iterable, zzap {
    private final String zza;

    public zzat(String str) {
        if (str != null) {
            this.zza = str;
            return;
        }
        throw new IllegalArgumentException("StringValue cannot be null.");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzat)) {
            return false;
        }
        return this.zza.equals(((zzat) obj).zza);
    }

    public final int hashCode() {
        return this.zza.hashCode();
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new zzas(this);
    }

    public final String toString() {
        return "\"" + this.zza + "\"";
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:39:0x00c3. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:118:0x02f7  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0392  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x03e6  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0401  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x041e  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0481  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x049b  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x04eb  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0507  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x0546  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x0594  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x05b0  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x05c2  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00c6 A[FALL_THROUGH] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01bc  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x023c  */
    @Override // com.google.android.gms.internal.measurement.zzap
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final zzap zzbN(String str, zzg zzgVar, List list) {
        String str2;
        int i6;
        String str3;
        String str4;
        String str5;
        int i7;
        zzat zzatVar;
        double min;
        double min2;
        int i8;
        int i9;
        int length;
        int i10;
        zzg zzgVar2;
        if ("charAt".equals(str) || "concat".equals(str) || "hasOwnProperty".equals(str) || "indexOf".equals(str) || "lastIndexOf".equals(str) || "match".equals(str) || "replace".equals(str) || "search".equals(str) || "slice".equals(str) || "split".equals(str) || "substring".equals(str) || "toLowerCase".equals(str) || "toLocaleLowerCase".equals(str) || "toString".equals(str) || "toUpperCase".equals(str)) {
            str2 = "toLocaleUpperCase";
            i6 = 0;
        } else {
            str2 = "toLocaleUpperCase";
            i6 = 0;
            if (!str2.equals(str)) {
                str3 = "hasOwnProperty";
                str4 = "trim";
                if (!str4.equals(str)) {
                    throw new IllegalArgumentException(String.format("%s is not a String function", str));
                }
                str5 = "undefined";
                switch (str.hashCode()) {
                    case -1789698943:
                        int i11 = i6;
                        String str6 = str3;
                        if (str.equals(str6)) {
                            zzh.zzh(str6, 1, list);
                            String str7 = this.zza;
                            zzap zzb = zzgVar.zzb((zzap) list.get(i11));
                            if ("length".equals(zzb.zzi())) {
                                return zzap.zzk;
                            }
                            double doubleValue = zzb.zzh().doubleValue();
                            return (doubleValue != Math.floor(doubleValue) || (i7 = (int) doubleValue) < 0 || i7 >= str7.length()) ? zzap.zzl : zzap.zzk;
                        }
                        throw new IllegalArgumentException("Command not supported");
                    case -1776922004:
                        int i12 = i6;
                        if (str.equals("toString")) {
                            zzh.zzh("toString", i12, list);
                            return this;
                        }
                        throw new IllegalArgumentException("Command not supported");
                    case -1464939364:
                        if (str.equals("toLocaleLowerCase")) {
                            zzh.zzh("toLocaleLowerCase", 0, list);
                            return new zzat(this.zza.toLowerCase());
                        }
                        throw new IllegalArgumentException("Command not supported");
                    case -1361633751:
                        if (str.equals("charAt")) {
                            zzh.zzj("charAt", 1, list);
                            int zza = !list.isEmpty() ? (int) zzh.zza(zzgVar.zzb((zzap) list.get(0)).zzh().doubleValue()) : 0;
                            String str8 = this.zza;
                            if (zza >= 0 && zza < str8.length()) {
                                return new zzat(String.valueOf(str8.charAt(zza)));
                            }
                            return zzap.zzm;
                        }
                        throw new IllegalArgumentException("Command not supported");
                    case -1354795244:
                        zzatVar = this;
                        if (str.equals("concat")) {
                            if (!list.isEmpty()) {
                                StringBuilder sb = new StringBuilder(zzatVar.zza);
                                for (int i13 = 0; i13 < list.size(); i13++) {
                                    sb.append(zzgVar.zzb((zzap) list.get(i13)).zzi());
                                }
                                return new zzat(sb.toString());
                            }
                            return zzatVar;
                        }
                        throw new IllegalArgumentException("Command not supported");
                    case -1137582698:
                        if (str.equals("toLowerCase")) {
                            zzh.zzh("toLowerCase", 0, list);
                            return new zzat(this.zza.toLowerCase(Locale.ENGLISH));
                        }
                        throw new IllegalArgumentException("Command not supported");
                    case -906336856:
                        if (str.equals("search")) {
                            zzh.zzj("search", 1, list);
                            if (Pattern.compile(list.isEmpty() ? "undefined" : zzgVar.zzb((zzap) list.get(0)).zzi()).matcher(this.zza).find()) {
                                return new zzah(Double.valueOf(r1.start()));
                            }
                            return new zzah(Double.valueOf(-1.0d));
                        }
                        throw new IllegalArgumentException("Command not supported");
                    case -726908483:
                        if (str.equals(str2)) {
                            zzh.zzh(str2, 0, list);
                            return new zzat(this.zza.toUpperCase());
                        }
                        throw new IllegalArgumentException("Command not supported");
                    case -467511597:
                        if (str.equals("lastIndexOf")) {
                            zzh.zzj("lastIndexOf", 2, list);
                            String str9 = this.zza;
                            String zzi = list.size() > 0 ? zzgVar.zzb((zzap) list.get(0)).zzi() : "undefined";
                            return new zzah(Double.valueOf(str9.lastIndexOf(zzi, (int) (Double.isNaN(list.size() < 2 ? Double.NaN : zzgVar.zzb((zzap) list.get(1)).zzh().doubleValue()) ? Double.POSITIVE_INFINITY : zzh.zza(r3)))));
                        }
                        throw new IllegalArgumentException("Command not supported");
                    case -399551817:
                        int i14 = i6;
                        if (str.equals("toUpperCase")) {
                            zzh.zzh("toUpperCase", i14, list);
                            return new zzat(this.zza.toUpperCase(Locale.ENGLISH));
                        }
                        throw new IllegalArgumentException("Command not supported");
                    case 3568674:
                        int i15 = i6;
                        if (str.equals(str4)) {
                            zzh.zzh("toUpperCase", i15, list);
                            return new zzat(this.zza.trim());
                        }
                        throw new IllegalArgumentException("Command not supported");
                    case 103668165:
                        if (str.equals("match")) {
                            zzh.zzj("match", 1, list);
                            Matcher matcher = Pattern.compile(list.size() <= 0 ? "" : zzgVar.zzb((zzap) list.get(0)).zzi()).matcher(this.zza);
                            return matcher.find() ? new zzae(Arrays.asList(new zzat(matcher.group()))) : zzap.zzg;
                        }
                        throw new IllegalArgumentException("Command not supported");
                    case 109526418:
                        if (str.equals("slice")) {
                            zzh.zzj("slice", 2, list);
                            String str10 = this.zza;
                            double zza2 = zzh.zza(!list.isEmpty() ? zzgVar.zzb((zzap) list.get(0)).zzh().doubleValue() : 0.0d);
                            if (zza2 < 0.0d) {
                                min = Math.max(str10.length() + zza2, 0.0d);
                            } else {
                                min = Math.min(zza2, str10.length());
                            }
                            int i16 = (int) min;
                            double zza3 = zzh.zza(list.size() > 1 ? zzgVar.zzb((zzap) list.get(1)).zzh().doubleValue() : str10.length());
                            if (zza3 < 0.0d) {
                                min2 = Math.max(str10.length() + zza3, 0.0d);
                            } else {
                                min2 = Math.min(zza3, str10.length());
                            }
                            return new zzat(str10.substring(i16, Math.max(0, ((int) min2) - i16) + i16));
                        }
                        throw new IllegalArgumentException("Command not supported");
                    case 109648666:
                        if (str.equals("split")) {
                            zzh.zzj("split", 2, list);
                            String str11 = this.zza;
                            if (str11.length() == 0) {
                                return new zzae(Arrays.asList(this));
                            }
                            ArrayList arrayList = new ArrayList();
                            if (list.isEmpty()) {
                                arrayList.add(this);
                            } else {
                                String zzi2 = zzgVar.zzb((zzap) list.get(0)).zzi();
                                long zzd = list.size() > 1 ? zzh.zzd(zzgVar.zzb((zzap) list.get(1)).zzh().doubleValue()) : 2147483647L;
                                if (zzd == 0) {
                                    return new zzae();
                                }
                                String[] split = str11.split(Pattern.quote(zzi2), ((int) zzd) + 1);
                                int length2 = split.length;
                                if (!zzi2.isEmpty() || length2 <= 0) {
                                    i8 = length2;
                                    i9 = 0;
                                } else {
                                    boolean isEmpty = split[0].isEmpty();
                                    i8 = length2 - 1;
                                    i9 = isEmpty;
                                    if (!split[i8].isEmpty()) {
                                        i8 = length2;
                                        i9 = isEmpty;
                                    }
                                }
                                if (length2 > zzd) {
                                    i8--;
                                }
                                while (i9 < i8) {
                                    arrayList.add(new zzat(split[i9]));
                                    i9++;
                                }
                            }
                            return new zzae(arrayList);
                        }
                        throw new IllegalArgumentException("Command not supported");
                    case 530542161:
                        if (str.equals("substring")) {
                            zzh.zzj("substring", 2, list);
                            String str12 = this.zza;
                            int zza4 = !list.isEmpty() ? (int) zzh.zza(zzgVar.zzb((zzap) list.get(0)).zzh().doubleValue()) : 0;
                            if (list.size() > 1) {
                                length = (int) zzh.zza(zzgVar.zzb((zzap) list.get(1)).zzh().doubleValue());
                            } else {
                                length = str12.length();
                            }
                            int min3 = Math.min(Math.max(zza4, 0), str12.length());
                            int min4 = Math.min(Math.max(length, 0), str12.length());
                            return new zzat(str12.substring(Math.min(min3, min4), Math.max(min3, min4)));
                        }
                        throw new IllegalArgumentException("Command not supported");
                    case 1094496948:
                        zzatVar = this;
                        if (str.equals("replace")) {
                            zzh.zzj("replace", 2, list);
                            zzap zzapVar = zzap.zzf;
                            if (!list.isEmpty()) {
                                str5 = zzgVar.zzb((zzap) list.get(0)).zzi();
                                if (list.size() > 1) {
                                    zzapVar = zzgVar.zzb((zzap) list.get(1));
                                }
                            }
                            String str13 = str5;
                            String str14 = zzatVar.zza;
                            int indexOf = str14.indexOf(str13);
                            if (indexOf >= 0) {
                                if (zzapVar instanceof zzai) {
                                    i10 = 0;
                                    zzapVar = ((zzai) zzapVar).zza(zzgVar, Arrays.asList(new zzat(str13), new zzah(Double.valueOf(indexOf)), zzatVar));
                                } else {
                                    i10 = 0;
                                }
                                return new zzat(str14.substring(i10, indexOf) + zzapVar.zzi() + str14.substring(indexOf + str13.length()));
                            }
                            return zzatVar;
                        }
                        throw new IllegalArgumentException("Command not supported");
                    case 1943291465:
                        if (str.equals("indexOf")) {
                            zzh.zzj("indexOf", 2, list);
                            String str15 = this.zza;
                            if (list.size() <= 0) {
                                zzgVar2 = zzgVar;
                            } else {
                                zzgVar2 = zzgVar;
                                str5 = zzgVar2.zzb((zzap) list.get(i6)).zzi();
                            }
                            return new zzah(Double.valueOf(str15.indexOf(str5, (int) zzh.zza(list.size() < 2 ? 0.0d : zzgVar2.zzb((zzap) list.get(1)).zzh().doubleValue()))));
                        }
                    default:
                        throw new IllegalArgumentException("Command not supported");
                }
            }
        }
        str3 = "hasOwnProperty";
        str4 = "trim";
        str5 = "undefined";
        switch (str.hashCode()) {
            case -1789698943:
                break;
            case -1776922004:
                break;
            case -1464939364:
                break;
            case -1361633751:
                break;
            case -1354795244:
                break;
            case -1137582698:
                break;
            case -906336856:
                break;
            case -726908483:
                break;
            case -467511597:
                break;
            case -399551817:
                break;
            case 3568674:
                break;
            case 103668165:
                break;
            case 109526418:
                break;
            case 109648666:
                break;
            case 530542161:
                break;
            case 1094496948:
                break;
            case 1943291465:
                break;
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzap
    public final zzap zzd() {
        return new zzat(this.zza);
    }

    @Override // com.google.android.gms.internal.measurement.zzap
    public final Boolean zzg() {
        return Boolean.valueOf(!this.zza.isEmpty());
    }

    @Override // com.google.android.gms.internal.measurement.zzap
    public final Double zzh() {
        if (this.zza.isEmpty()) {
            return Double.valueOf(0.0d);
        }
        try {
            return Double.valueOf(this.zza);
        } catch (NumberFormatException unused) {
            return Double.valueOf(Double.NaN);
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzap
    public final String zzi() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.measurement.zzap
    public final Iterator zzl() {
        return new zzar(this);
    }
}
