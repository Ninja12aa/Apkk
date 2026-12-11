package com.google.android.gms.internal.measurement;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import io.flutter.embedding.android.KeyboardMap;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import u.AbstractC1781v;

/* loaded from: classes.dex */
public final class D2 implements Iterable, A2 {

    /* renamed from: S, reason: collision with root package name */
    public final String f6784S;

    public D2(String str) {
        if (str == null) {
            throw new IllegalArgumentException("StringValue cannot be null.");
        }
        this.f6784S = str;
    }

    @Override // com.google.android.gms.internal.measurement.A2
    public final Boolean a() {
        return Boolean.valueOf(!this.f6784S.isEmpty());
    }

    @Override // com.google.android.gms.internal.measurement.A2
    public final Iterator b() {
        return new C2(this);
    }

    @Override // com.google.android.gms.internal.measurement.A2
    public final Double c() {
        String str = this.f6784S;
        if (str.isEmpty()) {
            return Double.valueOf(0.0d);
        }
        try {
            return Double.valueOf(str);
        } catch (NumberFormatException unused) {
            return Double.valueOf(Double.NaN);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof D2) {
            return this.f6784S.equals(((D2) obj).f6784S);
        }
        return false;
    }

    public final int hashCode() {
        return this.f6784S.hashCode();
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new C2(1, this);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.measurement.A2
    public final A2 j(String str, G3 g32, ArrayList arrayList) {
        String str2;
        String str3;
        String str4;
        String str5;
        char c6;
        int i5;
        String str6;
        int i6;
        int i7;
        int i8;
        G3 g33;
        int i9;
        if ("charAt".equals(str) || "concat".equals(str) || "hasOwnProperty".equals(str) || "indexOf".equals(str) || "lastIndexOf".equals(str) || "match".equals(str) || "replace".equals(str) || FirebaseAnalytics.Event.SEARCH.equals(str) || "slice".equals(str) || "split".equals(str) || "substring".equals(str) || "toLowerCase".equals(str) || "toLocaleLowerCase".equals(str) || InAppPurchaseConstants.METHOD_TO_STRING.equals(str) || "toUpperCase".equals(str) || "toLocaleUpperCase".equals(str)) {
            str2 = "hasOwnProperty";
            str3 = "trim";
        } else {
            str2 = "hasOwnProperty";
            str3 = "trim";
            if (!str3.equals(str)) {
                throw new IllegalArgumentException(str.concat(" is not a String function"));
            }
        }
        switch (str.hashCode()) {
            case -1789698943:
                str4 = str2;
                str5 = "charAt";
                if (str.equals(str4)) {
                    c6 = 2;
                    break;
                }
                c6 = 65535;
                break;
            case -1776922004:
                str5 = "charAt";
                if (str.equals(InAppPurchaseConstants.METHOD_TO_STRING)) {
                    c6 = 14;
                    str4 = str2;
                    break;
                }
                str4 = str2;
                c6 = 65535;
                break;
            case -1464939364:
                str5 = "charAt";
                if (str.equals("toLocaleLowerCase")) {
                    c6 = '\f';
                    str4 = str2;
                    break;
                }
                str4 = str2;
                c6 = 65535;
                break;
            case -1361633751:
                str5 = "charAt";
                if (str.equals(str5)) {
                    str4 = str2;
                    c6 = 0;
                    break;
                }
                str4 = str2;
                c6 = 65535;
                break;
            case -1354795244:
                if (str.equals("concat")) {
                    str4 = str2;
                    str5 = "charAt";
                    c6 = 1;
                    break;
                }
                str4 = str2;
                str5 = "charAt";
                c6 = 65535;
                break;
            case -1137582698:
                if (str.equals("toLowerCase")) {
                    c6 = '\r';
                    str4 = str2;
                    str5 = "charAt";
                    break;
                }
                str4 = str2;
                str5 = "charAt";
                c6 = 65535;
                break;
            case -906336856:
                if (str.equals(FirebaseAnalytics.Event.SEARCH)) {
                    c6 = 7;
                    str4 = str2;
                    str5 = "charAt";
                    break;
                }
                str4 = str2;
                str5 = "charAt";
                c6 = 65535;
                break;
            case -726908483:
                if (str.equals("toLocaleUpperCase")) {
                    c6 = 11;
                    str4 = str2;
                    str5 = "charAt";
                    break;
                }
                str4 = str2;
                str5 = "charAt";
                c6 = 65535;
                break;
            case -467511597:
                if (str.equals("lastIndexOf")) {
                    c6 = 4;
                    str4 = str2;
                    str5 = "charAt";
                    break;
                }
                str4 = str2;
                str5 = "charAt";
                c6 = 65535;
                break;
            case -399551817:
                if (str.equals("toUpperCase")) {
                    c6 = 15;
                    str4 = str2;
                    str5 = "charAt";
                    break;
                }
                str4 = str2;
                str5 = "charAt";
                c6 = 65535;
                break;
            case 3568674:
                if (str.equals(str3)) {
                    c6 = 16;
                    str4 = str2;
                    str5 = "charAt";
                    break;
                }
                str4 = str2;
                str5 = "charAt";
                c6 = 65535;
                break;
            case 103668165:
                if (str.equals("match")) {
                    c6 = 5;
                    str4 = str2;
                    str5 = "charAt";
                    break;
                }
                str4 = str2;
                str5 = "charAt";
                c6 = 65535;
                break;
            case 109526418:
                if (str.equals("slice")) {
                    c6 = '\b';
                    str4 = str2;
                    str5 = "charAt";
                    break;
                }
                str4 = str2;
                str5 = "charAt";
                c6 = 65535;
                break;
            case 109648666:
                if (str.equals("split")) {
                    c6 = '\t';
                    str4 = str2;
                    str5 = "charAt";
                    break;
                }
                str4 = str2;
                str5 = "charAt";
                c6 = 65535;
                break;
            case 530542161:
                if (str.equals("substring")) {
                    c6 = '\n';
                    str4 = str2;
                    str5 = "charAt";
                    break;
                }
                str4 = str2;
                str5 = "charAt";
                c6 = 65535;
                break;
            case 1094496948:
                if (str.equals("replace")) {
                    c6 = 6;
                    str4 = str2;
                    str5 = "charAt";
                    break;
                }
                str4 = str2;
                str5 = "charAt";
                c6 = 65535;
                break;
            case 1943291465:
                if (str.equals("indexOf")) {
                    str4 = str2;
                    str5 = "charAt";
                    c6 = 3;
                    break;
                }
                str4 = str2;
                str5 = "charAt";
                c6 = 65535;
                break;
            default:
                str4 = str2;
                str5 = "charAt";
                c6 = 65535;
                break;
        }
        char c7 = c6;
        String str7 = this.f6784S;
        switch (c7) {
            case 0:
                AbstractC0801c8.g(str5, 1, arrayList);
                int l6 = !arrayList.isEmpty() ? (int) AbstractC0801c8.l(((G2) g32.f6848U).e(g32, (A2) arrayList.get(0)).c().doubleValue()) : 0;
                return (l6 < 0 || l6 >= str7.length()) ? A2.f6735P : new D2(String.valueOf(str7.charAt(l6)));
            case 1:
                if (!arrayList.isEmpty()) {
                    StringBuilder sb = new StringBuilder(str7);
                    for (int i10 = 0; i10 < arrayList.size(); i10++) {
                        sb.append(((G2) g32.f6848U).e(g32, (A2) arrayList.get(i10)).zzc());
                    }
                    return new D2(sb.toString());
                }
                return this;
            case 2:
                AbstractC0801c8.c(str4, 1, arrayList);
                A2 e6 = ((G2) g32.f6848U).e(g32, (A2) arrayList.get(0));
                boolean equals = "length".equals(e6.zzc());
                C0 c02 = A2.f6733N;
                if (equals) {
                    return c02;
                }
                double doubleValue = e6.c().doubleValue();
                return (doubleValue != Math.floor(doubleValue) || (i5 = (int) doubleValue) < 0 || i5 >= str7.length()) ? A2.f6734O : c02;
            case 3:
                AbstractC0801c8.g("indexOf", 2, arrayList);
                return new C0904n1(Double.valueOf(str7.indexOf(arrayList.size() > 0 ? ((G2) g32.f6848U).e(g32, (A2) arrayList.get(0)).zzc() : "undefined", (int) AbstractC0801c8.l(arrayList.size() < 2 ? 0.0d : ((G2) g32.f6848U).e(g32, (A2) arrayList.get(1)).c().doubleValue()))));
            case 4:
                AbstractC0801c8.g("lastIndexOf", 2, arrayList);
                String zzc = arrayList.size() > 0 ? ((G2) g32.f6848U).e(g32, (A2) arrayList.get(0)).zzc() : "undefined";
                return new C0904n1(Double.valueOf(str7.lastIndexOf(zzc, (int) (Double.isNaN(arrayList.size() < 2 ? Double.NaN : ((G2) g32.f6848U).e(g32, (A2) arrayList.get(1)).c().doubleValue()) ? Double.POSITIVE_INFINITY : AbstractC0801c8.l(r3)))));
            case 5:
                AbstractC0801c8.g("match", 1, arrayList);
                Matcher matcher = Pattern.compile(arrayList.size() <= 0 ? FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING : ((G2) g32.f6848U).e(g32, (A2) arrayList.get(0)).zzc()).matcher(str7);
                return matcher.find() ? new C0903n0(Arrays.asList(new D2(matcher.group()))) : A2.f6729J;
            case 6:
                AbstractC0801c8.g("replace", 2, arrayList);
                A2 a22 = A2.f6728I;
                if (!arrayList.isEmpty()) {
                    str6 = ((G2) g32.f6848U).e(g32, (A2) arrayList.get(0)).zzc();
                    if (arrayList.size() > 1) {
                        a22 = ((G2) g32.f6848U).e(g32, (A2) arrayList.get(1));
                    }
                }
                String str8 = str6;
                int indexOf = str7.indexOf(str8);
                if (indexOf >= 0) {
                    if (a22 instanceof O1) {
                        i6 = 0;
                        a22 = ((O1) a22).d(g32, Arrays.asList(new D2(str8), new C0904n1(Double.valueOf(indexOf)), this));
                    } else {
                        i6 = 0;
                    }
                    String substring = str7.substring(i6, indexOf);
                    String zzc2 = a22.zzc();
                    String substring2 = str7.substring(str8.length() + indexOf);
                    return new D2(AbstractC1781v.f(new StringBuilder(String.valueOf(substring).length() + String.valueOf(zzc2).length() + String.valueOf(substring2).length()), substring, zzc2, substring2));
                }
                return this;
            case 7:
                AbstractC0801c8.g(FirebaseAnalytics.Event.SEARCH, 1, arrayList);
                return Pattern.compile(arrayList.isEmpty() ? "undefined" : ((G2) g32.f6848U).e(g32, (A2) arrayList.get(0)).zzc()).matcher(str7).find() ? new C0904n1(Double.valueOf(r1.start())) : new C0904n1(Double.valueOf(-1.0d));
            case '\b':
                AbstractC0801c8.g("slice", 2, arrayList);
                double l7 = AbstractC0801c8.l(!arrayList.isEmpty() ? ((G2) g32.f6848U).e(g32, (A2) arrayList.get(0)).c().doubleValue() : 0.0d);
                double max = l7 < 0.0d ? Math.max(str7.length() + l7, 0.0d) : Math.min(l7, str7.length());
                double l8 = AbstractC0801c8.l(arrayList.size() > 1 ? ((G2) g32.f6848U).e(g32, (A2) arrayList.get(1)).c().doubleValue() : str7.length());
                int i11 = (int) max;
                return new D2(str7.substring(i11, Math.max(0, ((int) (l8 < 0.0d ? Math.max(str7.length() + l8, 0.0d) : Math.min(l8, str7.length()))) - i11) + i11));
            case '\t':
                AbstractC0801c8.g("split", 2, arrayList);
                if (str7.length() == 0) {
                    return new C0903n0(Arrays.asList(this));
                }
                ArrayList arrayList2 = new ArrayList();
                if (arrayList.isEmpty()) {
                    arrayList2.add(this);
                } else {
                    String zzc3 = ((G2) g32.f6848U).e(g32, (A2) arrayList.get(0)).zzc();
                    long k6 = arrayList.size() > 1 ? AbstractC0801c8.k(((G2) g32.f6848U).e(g32, (A2) arrayList.get(1)).c().doubleValue()) & KeyboardMap.kValueMask : 2147483647L;
                    if (k6 == 0) {
                        return new C0903n0();
                    }
                    String[] split = str7.split(Pattern.quote(zzc3), ((int) k6) + 1);
                    int length = split.length;
                    if (!zzc3.isEmpty() || length <= 0) {
                        i7 = length;
                        i8 = 0;
                    } else {
                        boolean isEmpty = split[0].isEmpty();
                        i7 = length - 1;
                        i8 = isEmpty;
                        if (!split[i7].isEmpty()) {
                            i7 = length;
                            i8 = isEmpty;
                        }
                    }
                    if (length > k6) {
                        i7--;
                    }
                    while (i8 < i7) {
                        arrayList2.add(new D2(split[i8]));
                        i8++;
                    }
                }
                return new C0903n0(arrayList2);
            case '\n':
                AbstractC0801c8.g("substring", 2, arrayList);
                if (arrayList.isEmpty()) {
                    g33 = g32;
                    i9 = 0;
                } else {
                    g33 = g32;
                    i9 = (int) AbstractC0801c8.l(((G2) g33.f6848U).e(g33, (A2) arrayList.get(0)).c().doubleValue());
                }
                int l9 = arrayList.size() > 1 ? (int) AbstractC0801c8.l(((G2) g33.f6848U).e(g33, (A2) arrayList.get(1)).c().doubleValue()) : str7.length();
                int min = Math.min(Math.max(i9, 0), str7.length());
                int min2 = Math.min(Math.max(l9, 0), str7.length());
                return new D2(str7.substring(Math.min(min, min2), Math.max(min, min2)));
            case 11:
                AbstractC0801c8.c("toLocaleUpperCase", 0, arrayList);
                return new D2(str7.toUpperCase());
            case '\f':
                AbstractC0801c8.c("toLocaleLowerCase", 0, arrayList);
                return new D2(str7.toLowerCase());
            case '\r':
                AbstractC0801c8.c("toLowerCase", 0, arrayList);
                return new D2(str7.toLowerCase(Locale.ENGLISH));
            case 14:
                AbstractC0801c8.c(InAppPurchaseConstants.METHOD_TO_STRING, 0, arrayList);
                return this;
            case 15:
                AbstractC0801c8.c("toUpperCase", 0, arrayList);
                return new D2(str7.toUpperCase(Locale.ENGLISH));
            case 16:
                AbstractC0801c8.c("toUpperCase", 0, arrayList);
                return new D2(str7.trim());
            default:
                throw new IllegalArgumentException("Command not supported");
        }
    }

    @Override // com.google.android.gms.internal.measurement.A2
    public final A2 p() {
        return new D2(this.f6784S);
    }

    public final String toString() {
        String str = this.f6784S;
        return AbstractC1781v.f(new StringBuilder(str.length() + 2), "\"", str, "\"");
    }

    @Override // com.google.android.gms.internal.measurement.A2
    public final String zzc() {
        return this.f6784S;
    }
}
