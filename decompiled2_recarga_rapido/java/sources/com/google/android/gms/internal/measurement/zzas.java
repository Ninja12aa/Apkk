package com.google.android.gms.internal.measurement;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: com.google.android.gms:play-services-measurement@@22.2.0 */
/* loaded from: classes3.dex */
public final class zzas implements zzaq, Iterable<zzaq> {
    private final String zza;

    public final int hashCode() {
        return this.zza.hashCode();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:111:0x03c1  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0452  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x049c  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x04b0  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x04c6  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0528  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x053c  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x058d  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x05a4  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x05dd  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0623  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x0639  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x0643  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00c3 A[PHI: r20
      0x00c3: PHI (r20v9 char) = 
      (r20v0 char)
      (r20v0 char)
      (r20v0 char)
      (r20v0 char)
      (r20v0 char)
      (r20v0 char)
      (r20v0 char)
      (r20v0 char)
      (r20v0 char)
      (r20v0 char)
      (r20v0 char)
      (r20v0 char)
      (r20v0 char)
      (r20v5 char)
      (r20v0 char)
     binds: [B:39:0x00c0, B:249:0x014d, B:246:0x0143, B:243:0x013a, B:240:0x0131, B:237:0x0127, B:234:0x011d, B:231:0x0113, B:228:0x0107, B:225:0x00fd, B:222:0x00f2, B:219:0x00e7, B:216:0x00dc, B:214:0x0152, B:212:0x00d1] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x01a1  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x01a9  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0202  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0296  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0310  */
    @Override // com.google.android.gms.internal.measurement.zzaq
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final zzaq zza(String str, zzh zzhVar, List<zzaq> list) {
        String str2;
        String str3;
        String str4;
        char c;
        String str5;
        String str6;
        String str7;
        String str8;
        char c2;
        int i;
        String zzf;
        String zzf2;
        double min;
        double min2;
        int i2;
        int length;
        zzh zzhVar2;
        String zzf3;
        if ("charAt".equals(str) || "concat".equals(str) || "hasOwnProperty".equals(str) || "indexOf".equals(str) || "lastIndexOf".equals(str) || "match".equals(str) || "replace".equals(str) || FirebaseAnalytics.Event.SEARCH.equals(str) || "slice".equals(str) || "split".equals(str) || "substring".equals(str) || "toLowerCase".equals(str) || "toLocaleLowerCase".equals(str) || InAppPurchaseConstants.METHOD_TO_STRING.equals(str)) {
            str2 = "toLocaleUpperCase";
            str3 = "toUpperCase";
        } else {
            str3 = "toUpperCase";
            str2 = "toLocaleUpperCase";
            if (!str3.equals(str) && !str2.equals(str)) {
                str4 = "hasOwnProperty";
                if (!"trim".equals(str)) {
                    throw new IllegalArgumentException(String.format("%s is not a String function", str));
                }
                str.hashCode();
                c = 65535;
                switch (str.hashCode()) {
                    case -1789698943:
                        str5 = "charAt";
                        str6 = str4;
                        str7 = InAppPurchaseConstants.METHOD_TO_STRING;
                        str8 = "toLocaleLowerCase";
                        if (str.equals(str6)) {
                            c = 0;
                            break;
                        }
                        break;
                    case -1776922004:
                        str5 = "charAt";
                        str7 = InAppPurchaseConstants.METHOD_TO_STRING;
                        str6 = str4;
                        if (str.equals(str7)) {
                            c = 1;
                        }
                        str8 = "toLocaleLowerCase";
                        break;
                    case -1464939364:
                        str5 = "charAt";
                        if (str.equals("toLocaleLowerCase")) {
                            str6 = str4;
                            str7 = InAppPurchaseConstants.METHOD_TO_STRING;
                            c = 2;
                            str8 = "toLocaleLowerCase";
                            break;
                        }
                        str6 = str4;
                        str7 = InAppPurchaseConstants.METHOD_TO_STRING;
                        str8 = "toLocaleLowerCase";
                    case -1361633751:
                        str5 = "charAt";
                        if (str.equals(str5)) {
                            str6 = str4;
                            str7 = InAppPurchaseConstants.METHOD_TO_STRING;
                            c = 3;
                            str8 = "toLocaleLowerCase";
                            break;
                        }
                        str6 = str4;
                        str7 = InAppPurchaseConstants.METHOD_TO_STRING;
                        str8 = "toLocaleLowerCase";
                    case -1354795244:
                        if (str.equals("concat")) {
                            c2 = 4;
                            c = c2;
                        }
                        str5 = "charAt";
                        str6 = str4;
                        str7 = InAppPurchaseConstants.METHOD_TO_STRING;
                        str8 = "toLocaleLowerCase";
                        break;
                    case -1137582698:
                        if (str.equals("toLowerCase")) {
                            c2 = 5;
                            c = c2;
                        }
                        str5 = "charAt";
                        str6 = str4;
                        str7 = InAppPurchaseConstants.METHOD_TO_STRING;
                        str8 = "toLocaleLowerCase";
                        break;
                    case -906336856:
                        if (str.equals(FirebaseAnalytics.Event.SEARCH)) {
                            c2 = 6;
                            c = c2;
                        }
                        str5 = "charAt";
                        str6 = str4;
                        str7 = InAppPurchaseConstants.METHOD_TO_STRING;
                        str8 = "toLocaleLowerCase";
                        break;
                    case -726908483:
                        if (str.equals(str2)) {
                            c2 = 7;
                            c = c2;
                        }
                        str5 = "charAt";
                        str6 = str4;
                        str7 = InAppPurchaseConstants.METHOD_TO_STRING;
                        str8 = "toLocaleLowerCase";
                        break;
                    case -467511597:
                        if (str.equals("lastIndexOf")) {
                            c2 = '\b';
                            c = c2;
                        }
                        str5 = "charAt";
                        str6 = str4;
                        str7 = InAppPurchaseConstants.METHOD_TO_STRING;
                        str8 = "toLocaleLowerCase";
                        break;
                    case -399551817:
                        if (str.equals(str3)) {
                            c2 = '\t';
                            c = c2;
                        }
                        str5 = "charAt";
                        str6 = str4;
                        str7 = InAppPurchaseConstants.METHOD_TO_STRING;
                        str8 = "toLocaleLowerCase";
                        break;
                    case 3568674:
                        if (str.equals("trim")) {
                            c2 = '\n';
                            c = c2;
                        }
                        str5 = "charAt";
                        str6 = str4;
                        str7 = InAppPurchaseConstants.METHOD_TO_STRING;
                        str8 = "toLocaleLowerCase";
                        break;
                    case 103668165:
                        if (str.equals("match")) {
                            c2 = 11;
                            c = c2;
                        }
                        str5 = "charAt";
                        str6 = str4;
                        str7 = InAppPurchaseConstants.METHOD_TO_STRING;
                        str8 = "toLocaleLowerCase";
                        break;
                    case 109526418:
                        if (str.equals("slice")) {
                            c2 = '\f';
                            c = c2;
                        }
                        str5 = "charAt";
                        str6 = str4;
                        str7 = InAppPurchaseConstants.METHOD_TO_STRING;
                        str8 = "toLocaleLowerCase";
                        break;
                    case 109648666:
                        if (str.equals("split")) {
                            c2 = '\r';
                            c = c2;
                        }
                        str5 = "charAt";
                        str6 = str4;
                        str7 = InAppPurchaseConstants.METHOD_TO_STRING;
                        str8 = "toLocaleLowerCase";
                        break;
                    case 530542161:
                        if (str.equals("substring")) {
                            c2 = 14;
                            c = c2;
                        }
                        str5 = "charAt";
                        str6 = str4;
                        str7 = InAppPurchaseConstants.METHOD_TO_STRING;
                        str8 = "toLocaleLowerCase";
                        break;
                    case 1094496948:
                        if (str.equals("replace")) {
                            c2 = 15;
                            c = c2;
                        }
                        str5 = "charAt";
                        str6 = str4;
                        str7 = InAppPurchaseConstants.METHOD_TO_STRING;
                        str8 = "toLocaleLowerCase";
                        break;
                    case 1943291465:
                        if (str.equals("indexOf")) {
                            c2 = 16;
                            c = c2;
                        }
                        str5 = "charAt";
                        str6 = str4;
                        str7 = InAppPurchaseConstants.METHOD_TO_STRING;
                        str8 = "toLocaleLowerCase";
                        break;
                    default:
                        str5 = "charAt";
                        str6 = str4;
                        str7 = InAppPurchaseConstants.METHOD_TO_STRING;
                        str8 = "toLocaleLowerCase";
                        break;
                }
                switch (c) {
                    case 0:
                        zzg.zza(str6, 1, list);
                        String str9 = this.zza;
                        zzaq zza = zzhVar.zza(list.get(0));
                        if ("length".equals(zza.zzf())) {
                            return zzag.zzh;
                        }
                        double doubleValue = zza.zze().doubleValue();
                        if (doubleValue == Math.floor(doubleValue) && (i = (int) doubleValue) >= 0 && i < str9.length()) {
                            return zzag.zzh;
                        }
                        return zzag.zzi;
                    case 1:
                        zzg.zza(str7, 0, list);
                        return this;
                    case 2:
                        zzg.zza(str8, 0, list);
                        return new zzas(this.zza.toLowerCase());
                    case 3:
                        zzg.zzc(str5, 1, list);
                        int zza2 = !list.isEmpty() ? (int) zzg.zza(zzhVar.zza(list.get(0)).zze().doubleValue()) : 0;
                        String str10 = this.zza;
                        if (zza2 < 0 || zza2 >= str10.length()) {
                            return zzaq.zzj;
                        }
                        return new zzas(String.valueOf(str10.charAt(zza2)));
                    case 4:
                        if (list.isEmpty()) {
                            return this;
                        }
                        StringBuilder sb = new StringBuilder(this.zza);
                        for (int i3 = 0; i3 < list.size(); i3++) {
                            sb.append(zzhVar.zza(list.get(i3)).zzf());
                        }
                        return new zzas(sb.toString());
                    case 5:
                        zzg.zza("toLowerCase", 0, list);
                        return new zzas(this.zza.toLowerCase(Locale.ENGLISH));
                    case 6:
                        zzg.zzc(FirebaseAnalytics.Event.SEARCH, 1, list);
                        if (!list.isEmpty()) {
                            zzf = zzhVar.zza(list.get(0)).zzf();
                        } else {
                            zzf = zzaq.zzc.zzf();
                        }
                        if (Pattern.compile(zzf).matcher(this.zza).find()) {
                            return new zzai(Double.valueOf(r0.start()));
                        }
                        return new zzai(Double.valueOf(-1.0d));
                    case 7:
                        zzg.zza(str2, 0, list);
                        return new zzas(this.zza.toUpperCase());
                    case '\b':
                        zzg.zzc("lastIndexOf", 2, list);
                        String str11 = this.zza;
                        if (list.size() <= 0) {
                            zzf2 = zzaq.zzc.zzf();
                        } else {
                            zzf2 = zzhVar.zza(list.get(0)).zzf();
                        }
                        return new zzai(Double.valueOf(str11.lastIndexOf(zzf2, (int) (Double.isNaN(list.size() < 2 ? Double.NaN : zzhVar.zza(list.get(1)).zze().doubleValue()) ? Double.POSITIVE_INFINITY : zzg.zza(r2)))));
                    case '\t':
                        zzg.zza(str3, 0, list);
                        return new zzas(this.zza.toUpperCase(Locale.ENGLISH));
                    case '\n':
                        zzg.zza(str3, 0, list);
                        return new zzas(this.zza.trim());
                    case 11:
                        zzg.zzc("match", 1, list);
                        Matcher matcher = Pattern.compile(list.size() <= 0 ? "" : zzhVar.zza(list.get(0)).zzf()).matcher(this.zza);
                        if (matcher.find()) {
                            return new zzaf(new zzas(matcher.group()));
                        }
                        return zzaq.zzd;
                    case '\f':
                        zzg.zzc("slice", 2, list);
                        String str12 = this.zza;
                        double zza3 = zzg.zza(!list.isEmpty() ? zzhVar.zza(list.get(0)).zze().doubleValue() : 0.0d);
                        if (zza3 < 0.0d) {
                            min = Math.max(str12.length() + zza3, 0.0d);
                        } else {
                            min = Math.min(zza3, str12.length());
                        }
                        int i4 = (int) min;
                        double zza4 = zzg.zza(list.size() > 1 ? zzhVar.zza(list.get(1)).zze().doubleValue() : str12.length());
                        if (zza4 < 0.0d) {
                            min2 = Math.max(str12.length() + zza4, 0.0d);
                        } else {
                            min2 = Math.min(zza4, str12.length());
                        }
                        return new zzas(str12.substring(i4, Math.max(0, ((int) min2) - i4) + i4));
                    case '\r':
                        zzg.zzc("split", 2, list);
                        String str13 = this.zza;
                        if (str13.length() == 0) {
                            return new zzaf(this);
                        }
                        ArrayList arrayList = new ArrayList();
                        if (list.isEmpty()) {
                            arrayList.add(this);
                        } else {
                            String zzf4 = zzhVar.zza(list.get(0)).zzf();
                            long zzc = list.size() > 1 ? zzg.zzc(zzhVar.zza(list.get(1)).zze().doubleValue()) : 2147483647L;
                            if (zzc == 0) {
                                return new zzaf();
                            }
                            String[] split = str13.split(Pattern.quote(zzf4), ((int) zzc) + 1);
                            int length2 = split.length;
                            if (!zzf4.isEmpty() || split.length <= 0) {
                                i2 = 0;
                            } else {
                                boolean isEmpty = split[0].isEmpty();
                                i2 = isEmpty;
                                if (split[split.length - 1].isEmpty()) {
                                    length2 = split.length - 1;
                                    i2 = isEmpty;
                                }
                            }
                            if (split.length > zzc) {
                                length2--;
                            }
                            while (i2 < length2) {
                                arrayList.add(new zzas(split[i2]));
                                i2++;
                            }
                        }
                        return new zzaf(arrayList);
                    case 14:
                        zzg.zzc("substring", 2, list);
                        String str14 = this.zza;
                        int zza5 = !list.isEmpty() ? (int) zzg.zza(zzhVar.zza(list.get(0)).zze().doubleValue()) : 0;
                        if (list.size() > 1) {
                            length = (int) zzg.zza(zzhVar.zza(list.get(1)).zze().doubleValue());
                        } else {
                            length = str14.length();
                        }
                        int min3 = Math.min(Math.max(zza5, 0), str14.length());
                        int min4 = Math.min(Math.max(length, 0), str14.length());
                        return new zzas(str14.substring(Math.min(min3, min4), Math.max(min3, min4)));
                    case 15:
                        zzg.zzc("replace", 2, list);
                        String zzf5 = zzaq.zzc.zzf();
                        zzaq zzaqVar = zzaq.zzc;
                        if (!list.isEmpty()) {
                            zzf5 = zzhVar.zza(list.get(0)).zzf();
                            if (list.size() > 1) {
                                zzaqVar = zzhVar.zza(list.get(1));
                            }
                        }
                        String str15 = this.zza;
                        int indexOf = str15.indexOf(zzf5);
                        if (indexOf < 0) {
                            return this;
                        }
                        if (zzaqVar instanceof zzal) {
                            zzaqVar = ((zzal) zzaqVar).zza(zzhVar, Arrays.asList(new zzas(zzf5), new zzai(Double.valueOf(indexOf)), this));
                        }
                        return new zzas(str15.substring(0, indexOf) + zzaqVar.zzf() + str15.substring(indexOf + zzf5.length()));
                    case 16:
                        zzg.zzc("indexOf", 2, list);
                        String str16 = this.zza;
                        if (list.size() <= 0) {
                            zzf3 = zzaq.zzc.zzf();
                            zzhVar2 = zzhVar;
                        } else {
                            zzhVar2 = zzhVar;
                            zzf3 = zzhVar2.zza(list.get(0)).zzf();
                        }
                        return new zzai(Double.valueOf(str16.indexOf(zzf3, (int) zzg.zza(list.size() >= 2 ? zzhVar2.zza(list.get(1)).zze().doubleValue() : 0.0d))));
                    default:
                        throw new IllegalArgumentException("Command not supported");
                }
            }
        }
        str4 = "hasOwnProperty";
        str.hashCode();
        c = 65535;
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
        switch (c) {
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzaq
    public final zzaq zzc() {
        return new zzas(this.zza);
    }

    @Override // com.google.android.gms.internal.measurement.zzaq
    public final Boolean zzd() {
        return Boolean.valueOf(!this.zza.isEmpty());
    }

    @Override // com.google.android.gms.internal.measurement.zzaq
    public final Double zze() {
        if (this.zza.isEmpty()) {
            return Double.valueOf(0.0d);
        }
        try {
            return Double.valueOf(this.zza);
        } catch (NumberFormatException unused) {
            return Double.valueOf(Double.NaN);
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzaq
    public final String zzf() {
        return this.zza;
    }

    public final String toString() {
        return "\"" + this.zza + "\"";
    }

    @Override // com.google.android.gms.internal.measurement.zzaq
    public final Iterator<zzaq> zzh() {
        return new zzav(this);
    }

    @Override // java.lang.Iterable
    public final Iterator<zzaq> iterator() {
        return new zzau(this);
    }

    public zzas(String str) {
        if (str == null) {
            throw new IllegalArgumentException("StringValue cannot be null.");
        }
        this.zza = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof zzas) {
            return this.zza.equals(((zzas) obj).zza);
        }
        return false;
    }
}
