package com.google.android.gms.internal.measurement;

import androidx.camera.video.AudioStats;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: com.google.android.gms:play-services-measurement@@22.0.2 */
/* loaded from: classes3.dex */
public final class zzas implements zzaq, Iterable<zzaq> {
    private final String zza;

    public final int hashCode() {
        return this.zza.hashCode();
    }

    @Override // com.google.android.gms.internal.measurement.zzaq
    public final String zzf() {
        return this.zza;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:111:0x042d  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x04be  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0508  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x051c  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0532  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0594  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x05a8  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x05f9  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0610  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0649  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x068f  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x06a5  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x06af  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x01af  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x01c2  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x01d3  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x01e5  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x01f7  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x020d  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0215  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x026e  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0302  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x037c  */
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
        int i;
        String zzf;
        String zzf2;
        double min;
        double min2;
        int i2;
        int length;
        zzh zzhVar2;
        String zzf3;
        if ("charAt".equals(str) || "concat".equals(str) || "hasOwnProperty".equals(str) || "indexOf".equals(str) || "lastIndexOf".equals(str) || "match".equals(str) || "replace".equals(str) || FirebaseAnalytics.Event.SEARCH.equals(str) || "slice".equals(str) || "split".equals(str) || "substring".equals(str) || "toLowerCase".equals(str) || "toLocaleLowerCase".equals(str) || "toString".equals(str)) {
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
                        str7 = "toString";
                        str8 = "toLocaleLowerCase";
                        if (str.equals(str6)) {
                            c = 0;
                            break;
                        }
                        break;
                    case -1776922004:
                        str5 = "charAt";
                        str7 = "toString";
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
                            str7 = "toString";
                            c = 2;
                            str8 = "toLocaleLowerCase";
                            break;
                        }
                        str6 = str4;
                        str7 = "toString";
                        str8 = "toLocaleLowerCase";
                    case -1361633751:
                        str5 = "charAt";
                        if (str.equals(str5)) {
                            str6 = str4;
                            str7 = "toString";
                            c = 3;
                            str8 = "toLocaleLowerCase";
                            break;
                        }
                        str6 = str4;
                        str7 = "toString";
                        str8 = "toLocaleLowerCase";
                    case -1354795244:
                        if (str.equals("concat")) {
                            str5 = "charAt";
                            str6 = str4;
                            str7 = "toString";
                            c = 4;
                            str8 = "toLocaleLowerCase";
                            break;
                        }
                        str5 = "charAt";
                        str6 = str4;
                        str7 = "toString";
                        str8 = "toLocaleLowerCase";
                    case -1137582698:
                        if (str.equals("toLowerCase")) {
                            str5 = "charAt";
                            str6 = str4;
                            str7 = "toString";
                            c = 5;
                            str8 = "toLocaleLowerCase";
                            break;
                        }
                        str5 = "charAt";
                        str6 = str4;
                        str7 = "toString";
                        str8 = "toLocaleLowerCase";
                    case -906336856:
                        if (str.equals(FirebaseAnalytics.Event.SEARCH)) {
                            str5 = "charAt";
                            str6 = str4;
                            str7 = "toString";
                            c = 6;
                            str8 = "toLocaleLowerCase";
                            break;
                        }
                        str5 = "charAt";
                        str6 = str4;
                        str7 = "toString";
                        str8 = "toLocaleLowerCase";
                    case -726908483:
                        if (str.equals(str2)) {
                            str5 = "charAt";
                            str6 = str4;
                            str7 = "toString";
                            c = 7;
                            str8 = "toLocaleLowerCase";
                            break;
                        }
                        str5 = "charAt";
                        str6 = str4;
                        str7 = "toString";
                        str8 = "toLocaleLowerCase";
                    case -467511597:
                        if (str.equals("lastIndexOf")) {
                            str5 = "charAt";
                            str6 = str4;
                            str7 = "toString";
                            c = '\b';
                            str8 = "toLocaleLowerCase";
                            break;
                        }
                        str5 = "charAt";
                        str6 = str4;
                        str7 = "toString";
                        str8 = "toLocaleLowerCase";
                    case -399551817:
                        if (str.equals(str3)) {
                            str5 = "charAt";
                            str6 = str4;
                            str7 = "toString";
                            c = '\t';
                            str8 = "toLocaleLowerCase";
                            break;
                        }
                        str5 = "charAt";
                        str6 = str4;
                        str7 = "toString";
                        str8 = "toLocaleLowerCase";
                    case 3568674:
                        if (str.equals("trim")) {
                            str5 = "charAt";
                            str6 = str4;
                            str7 = "toString";
                            c = '\n';
                            str8 = "toLocaleLowerCase";
                            break;
                        }
                        str5 = "charAt";
                        str6 = str4;
                        str7 = "toString";
                        str8 = "toLocaleLowerCase";
                    case 103668165:
                        if (str.equals("match")) {
                            str5 = "charAt";
                            str6 = str4;
                            str7 = "toString";
                            c = 11;
                            str8 = "toLocaleLowerCase";
                            break;
                        }
                        str5 = "charAt";
                        str6 = str4;
                        str7 = "toString";
                        str8 = "toLocaleLowerCase";
                    case 109526418:
                        if (str.equals("slice")) {
                            str5 = "charAt";
                            str6 = str4;
                            str7 = "toString";
                            c = '\f';
                            str8 = "toLocaleLowerCase";
                            break;
                        }
                        str5 = "charAt";
                        str6 = str4;
                        str7 = "toString";
                        str8 = "toLocaleLowerCase";
                    case 109648666:
                        if (str.equals("split")) {
                            str5 = "charAt";
                            str6 = str4;
                            str7 = "toString";
                            c = '\r';
                            str8 = "toLocaleLowerCase";
                            break;
                        }
                        str5 = "charAt";
                        str6 = str4;
                        str7 = "toString";
                        str8 = "toLocaleLowerCase";
                    case 530542161:
                        if (str.equals("substring")) {
                            str5 = "charAt";
                            str6 = str4;
                            str7 = "toString";
                            c = 14;
                            str8 = "toLocaleLowerCase";
                            break;
                        }
                        str5 = "charAt";
                        str6 = str4;
                        str7 = "toString";
                        str8 = "toLocaleLowerCase";
                    case 1094496948:
                        if (str.equals("replace")) {
                            str5 = "charAt";
                            str6 = str4;
                            str7 = "toString";
                            c = 15;
                            str8 = "toLocaleLowerCase";
                            break;
                        }
                        str5 = "charAt";
                        str6 = str4;
                        str7 = "toString";
                        str8 = "toLocaleLowerCase";
                    case 1943291465:
                        if (str.equals("indexOf")) {
                            str5 = "charAt";
                            str6 = str4;
                            str7 = "toString";
                            c = 16;
                            str8 = "toLocaleLowerCase";
                            break;
                        }
                        str5 = "charAt";
                        str6 = str4;
                        str7 = "toString";
                        str8 = "toLocaleLowerCase";
                    default:
                        str5 = "charAt";
                        str6 = str4;
                        str7 = "toString";
                        str8 = "toLocaleLowerCase";
                        break;
                }
                double d = AudioStats.AUDIO_AMPLITUDE_NONE;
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
                        if (zza3 < AudioStats.AUDIO_AMPLITUDE_NONE) {
                            min = Math.max(str12.length() + zza3, AudioStats.AUDIO_AMPLITUDE_NONE);
                        } else {
                            min = Math.min(zza3, str12.length());
                        }
                        int i4 = (int) min;
                        double zza4 = zzg.zza(list.size() > 1 ? zzhVar.zza(list.get(1)).zze().doubleValue() : str12.length());
                        if (zza4 < AudioStats.AUDIO_AMPLITUDE_NONE) {
                            min2 = Math.max(str12.length() + zza4, AudioStats.AUDIO_AMPLITUDE_NONE);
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
                        if (list.size() >= 2) {
                            d = zzhVar2.zza(list.get(1)).zze().doubleValue();
                        }
                        return new zzai(Double.valueOf(str16.indexOf(zzf3, (int) zzg.zza(d))));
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
        double d2 = AudioStats.AUDIO_AMPLITUDE_NONE;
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
            return Double.valueOf(AudioStats.AUDIO_AMPLITUDE_NONE);
        }
        try {
            return Double.valueOf(this.zza);
        } catch (NumberFormatException unused) {
            return Double.valueOf(Double.NaN);
        }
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
