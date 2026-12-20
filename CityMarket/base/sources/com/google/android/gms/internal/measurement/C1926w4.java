package com.google.android.gms.internal.measurement;

import io.flutter.embedding.android.KeyboardMap;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.w4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1926w4 implements Iterable, InterfaceC1858s4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f18440a;

    public C1926w4(String str) {
        if (str == null) {
            throw new IllegalArgumentException("StringValue cannot be null.");
        }
        this.f18440a = str;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x017a  */
    /* JADX WARN: Code duplicated, block: B:103:0x0182  */
    /* JADX WARN: Code duplicated, block: B:104:0x0193  */
    /* JADX WARN: Code duplicated, block: B:105:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:106:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:107:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:108:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:109:0x01e3  */
    /* JADX WARN: Code duplicated, block: B:111:0x01f0  */
    /* JADX WARN: Code duplicated, block: B:112:0x020c  */
    /* JADX WARN: Code duplicated, block: B:115:0x0216  */
    /* JADX WARN: Code duplicated, block: B:117:0x0231  */
    /* JADX WARN: Code duplicated, block: B:120:0x0262  */
    /* JADX WARN: Code duplicated, block: B:122:0x0270  */
    /* JADX WARN: Code duplicated, block: B:123:0x0281  */
    /* JADX WARN: Code duplicated, block: B:125:0x028d  */
    /* JADX WARN: Code duplicated, block: B:126:0x0292  */
    /* JADX WARN: Code duplicated, block: B:128:0x02a9  */
    /* JADX WARN: Code duplicated, block: B:129:0x02c9  */
    /* JADX WARN: Code duplicated, block: B:132:0x02d2  */
    /* JADX WARN: Code duplicated, block: B:133:0x02d9  */
    /* JADX WARN: Code duplicated, block: B:139:0x0301  */
    /* JADX WARN: Code duplicated, block: B:142:0x0309  */
    /* JADX WARN: Code duplicated, block: B:144:0x030c A[LOOP:0: B:143:0x030a->B:144:0x030c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:146:0x0320  */
    /* JADX WARN: Code duplicated, block: B:148:0x032e  */
    /* JADX WARN: Code duplicated, block: B:149:0x0344  */
    /* JADX WARN: Code duplicated, block: B:152:0x0350  */
    /* JADX WARN: Code duplicated, block: B:153:0x035b  */
    /* JADX WARN: Code duplicated, block: B:156:0x036b  */
    /* JADX WARN: Code duplicated, block: B:157:0x0380  */
    /* JADX WARN: Code duplicated, block: B:160:0x038f  */
    /* JADX WARN: Code duplicated, block: B:161:0x039a  */
    /* JADX WARN: Code duplicated, block: B:164:0x03b8  */
    /* JADX WARN: Code duplicated, block: B:166:0x03c7  */
    /* JADX WARN: Code duplicated, block: B:169:0x03e5  */
    /* JADX WARN: Code duplicated, block: B:171:0x03f6  */
    /* JADX WARN: Code duplicated, block: B:172:0x0403  */
    /* JADX WARN: Code duplicated, block: B:174:0x0415  */
    /* JADX WARN: Code duplicated, block: B:176:0x042d  */
    /* JADX WARN: Code duplicated, block: B:179:0x0441  */
    /* JADX WARN: Code duplicated, block: B:181:0x0445  */
    /* JADX WARN: Code duplicated, block: B:182:0x046b  */
    /* JADX WARN: Code duplicated, block: B:184:0x04a7  */
    /* JADX WARN: Code duplicated, block: B:186:0x04b7  */
    /* JADX WARN: Code duplicated, block: B:187:0x04ba  */
    /* JADX WARN: Code duplicated, block: B:190:0x04d9  */
    /* JADX WARN: Code duplicated, block: B:191:0x04f3  */
    /* JADX WARN: Code duplicated, block: B:192:0x04f7  */
    /* JADX WARN: Code duplicated, block: B:195:0x050b  */
    /* JADX WARN: Code duplicated, block: B:198:0x0523  */
    /* JADX WARN: Code duplicated, block: B:199:0x0526  */
    /* JADX WARN: Code duplicated, block: B:202:0x0541  */
    /* JADX WARN: Code duplicated, block: B:203:0x0544  */
    /* JADX WARN: Code duplicated, block: B:205:0x0559  */
    /* JADX WARN: Code duplicated, block: B:208:0x056c  */
    /* JADX WARN: Code duplicated, block: B:211:0x0585  */
    /* JADX WARN: Code duplicated, block: B:212:0x0587  */
    /* JADX WARN: Code duplicated, block: B:214:0x05b1  */
    /* JADX WARN: Code duplicated, block: B:217:0x05d6  */
    /* JADX WARN: Code duplicated, block: B:225:0x05f4  */
    /* JADX WARN: Code duplicated, block: B:227:0x05fe  */
    /* JADX WARN: Code duplicated, block: B:230:0x060a A[LOOP:1: B:228:0x0604->B:230:0x060a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:233:0x062d  */
    /* JADX WARN: Code duplicated, block: B:235:0x063b  */
    /* JADX WARN: Code duplicated, block: B:236:0x0656  */
    /* JADX WARN: Code duplicated, block: B:247:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:248:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:249:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:250:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:251:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:252:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:253:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:254:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:255:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:256:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:257:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:258:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:259:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:43:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:44:0x00ba A[PHI: r11
      0x00ba: PHI (r11v27 java.lang.String) = 
      (r11v5 java.lang.String)
      (r11v6 java.lang.String)
      (r11v7 java.lang.String)
      (r11v8 java.lang.String)
      (r11v10 java.lang.String)
      (r11v11 java.lang.String)
      (r11v12 java.lang.String)
      (r11v13 java.lang.String)
      (r11v14 java.lang.String)
      (r11v15 java.lang.String)
      (r11v16 java.lang.String)
      (r11v17 java.lang.String)
      (r11v18 java.lang.String)
      (r11v19 java.lang.String)
      (r11v22 java.lang.String)
      (r11v23 java.lang.String)
      (r11v28 java.lang.String)
     binds: [B:93:0x0158, B:90:0x014d, B:87:0x0141, B:259:?, B:258:?, B:257:?, B:256:?, B:255:?, B:254:?, B:253:?, B:252:?, B:251:?, B:250:?, B:249:?, B:248:?, B:247:?, B:43:0x00b8] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:45:0x00be  */
    /* JADX WARN: Code duplicated, block: B:47:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:48:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:50:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:53:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:55:0x00de  */
    /* JADX WARN: Code duplicated, block: B:56:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:58:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:59:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:61:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:62:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:64:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:65:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:67:0x0101  */
    /* JADX WARN: Code duplicated, block: B:68:0x0104  */
    /* JADX WARN: Code duplicated, block: B:70:0x010a  */
    /* JADX WARN: Code duplicated, block: B:71:0x010d  */
    /* JADX WARN: Code duplicated, block: B:73:0x0113  */
    /* JADX WARN: Code duplicated, block: B:74:0x0115  */
    /* JADX WARN: Code duplicated, block: B:76:0x011b  */
    /* JADX WARN: Code duplicated, block: B:77:0x011e  */
    /* JADX WARN: Code duplicated, block: B:79:0x0124  */
    /* JADX WARN: Code duplicated, block: B:80:0x0126  */
    /* JADX WARN: Code duplicated, block: B:82:0x012c  */
    /* JADX WARN: Code duplicated, block: B:83:0x012f  */
    /* JADX WARN: Code duplicated, block: B:85:0x0135  */
    /* JADX WARN: Code duplicated, block: B:86:0x013b  */
    /* JADX WARN: Code duplicated, block: B:88:0x0143  */
    /* JADX WARN: Code duplicated, block: B:89:0x0147  */
    /* JADX WARN: Code duplicated, block: B:91:0x014f  */
    /* JADX WARN: Code duplicated, block: B:92:0x0152  */
    /* JADX WARN: Code duplicated, block: B:94:0x015a  */
    /* JADX WARN: Code duplicated, block: B:95:0x015e  */
    /* JADX WARN: Code duplicated, block: B:97:0x0168  */
    /* JADX WARN: Code duplicated, block: B:98:0x016a A[PHI: r11 r12
      0x016a: PHI (r11v26 java.lang.String) = (r11v4 java.lang.String), (r11v27 java.lang.String) binds: [B:96:0x0166, B:44:0x00ba] A[DONT_GENERATE, DONT_INLINE]
      0x016a: PHI (r12v7 java.lang.String) = (r12v1 java.lang.String), (r12v8 java.lang.String) binds: [B:96:0x0166, B:44:0x00ba] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.measurement.InterfaceC1858s4
    public final InterfaceC1858s4 d(String str, P6 p10, ArrayList arrayList) {
        String str2;
        String str3;
        String str4;
        String str5;
        byte b10;
        String strZzc;
        String str6;
        int iH;
        StringBuilder sb2;
        int i10;
        InterfaceC1858s4 c1926w4;
        InterfaceC1858s4 interfaceC1858s4B;
        boolean zEquals;
        InterfaceC1858s4 c1926w5;
        double dDoubleValue;
        int i11;
        double dDoubleValue2;
        InterfaceC1858s4 c1839r2;
        double dDoubleValue3;
        double dH;
        String strZzc2;
        Matcher matcher;
        boolean zIsEmpty;
        InterfaceC1858s4 interfaceC1858s4A;
        String str7;
        int iIndexOf;
        int i12;
        Matcher matcher2;
        double dDoubleValue4;
        double dH2;
        double dMin;
        double length;
        double dH3;
        double dMin2;
        ArrayList arrayList2;
        String strZzc3;
        long jG;
        String[] strArrSplit;
        int length2;
        int i13;
        int i14;
        int i15;
        boolean zIsEmpty2;
        P6 p11;
        int iH2;
        int length3;
        if (!"charAt".equals(str) && !"concat".equals(str) && !"hasOwnProperty".equals(str) && !"indexOf".equals(str) && !"lastIndexOf".equals(str) && !"match".equals(str) && !"replace".equals(str) && !"search".equals(str) && !"slice".equals(str) && !"split".equals(str) && !"substring".equals(str) && !"toLowerCase".equals(str) && !"toLocaleLowerCase".equals(str) && !"toString".equals(str) && !"toUpperCase".equals(str)) {
            str2 = "toLocaleUpperCase";
            if (!str2.equals(str)) {
                str3 = "trim";
                if (!str3.equals(str)) {
                    throw new IllegalArgumentException(str.concat(" is not a String function"));
                }
            }
            switch (str.hashCode()) {
                case -1789698943:
                    str4 = "charAt";
                    str5 = r11;
                    if (str.equals(str5)) {
                        b10 = 2;
                    } else {
                        b10 = -1;
                    }
                    break;
                case -1776922004:
                    str4 = "charAt";
                    if (str.equals("toString")) {
                        b10 = 14;
                        str5 = r11;
                    }
                    str5 = "hasOwnProperty";
                    b10 = -1;
                    break;
                case -1464939364:
                    str4 = "charAt";
                    if (str.equals("toLocaleLowerCase")) {
                        b10 = 12;
                        str5 = r11;
                    }
                    str5 = "hasOwnProperty";
                    b10 = -1;
                    break;
                case -1361633751:
                    str4 = "charAt";
                    if (str.equals(str4)) {
                        str5 = r11;
                        b10 = 0;
                    } else {
                        str5 = "hasOwnProperty";
                        b10 = -1;
                    }
                    break;
                case -1354795244:
                    if (str.equals("concat")) {
                        str4 = "charAt";
                        str5 = r11;
                        b10 = 1;
                    } else {
                        str4 = "charAt";
                        str5 = "hasOwnProperty";
                        b10 = -1;
                    }
                    break;
                case -1137582698:
                    if (str.equals("toLowerCase")) {
                        b10 = 13;
                        str4 = "charAt";
                        str5 = r11;
                    } else {
                        str4 = "charAt";
                        str5 = "hasOwnProperty";
                        b10 = -1;
                    }
                    break;
                case -906336856:
                    if (str.equals("search")) {
                        b10 = 7;
                        str4 = "charAt";
                        str5 = r11;
                    } else {
                        str4 = "charAt";
                        str5 = "hasOwnProperty";
                        b10 = -1;
                    }
                    break;
                case -726908483:
                    if (str.equals(str2)) {
                        b10 = 11;
                        str4 = "charAt";
                        str5 = r11;
                    } else {
                        str4 = "charAt";
                        str5 = "hasOwnProperty";
                        b10 = -1;
                    }
                    break;
                case -467511597:
                    if (str.equals("lastIndexOf")) {
                        b10 = 4;
                        str4 = "charAt";
                        str5 = r11;
                    } else {
                        str4 = "charAt";
                        str5 = "hasOwnProperty";
                        b10 = -1;
                    }
                    break;
                case -399551817:
                    if (str.equals("toUpperCase")) {
                        b10 = 15;
                        str4 = "charAt";
                        str5 = r11;
                    } else {
                        str4 = "charAt";
                        str5 = "hasOwnProperty";
                        b10 = -1;
                    }
                    break;
                case 3568674:
                    if (str.equals(str3)) {
                        b10 = 16;
                        str4 = "charAt";
                        str5 = r11;
                    } else {
                        str4 = "charAt";
                        str5 = "hasOwnProperty";
                        b10 = -1;
                    }
                    break;
                case 103668165:
                    if (str.equals("match")) {
                        b10 = 5;
                        str4 = "charAt";
                        str5 = r11;
                    } else {
                        str4 = "charAt";
                        str5 = "hasOwnProperty";
                        b10 = -1;
                    }
                    break;
                case 109526418:
                    if (str.equals("slice")) {
                        b10 = 8;
                        str4 = "charAt";
                        str5 = r11;
                    } else {
                        str4 = "charAt";
                        str5 = "hasOwnProperty";
                        b10 = -1;
                    }
                    break;
                case 109648666:
                    if (str.equals("split")) {
                        b10 = 9;
                        str4 = "charAt";
                        str5 = r11;
                    } else {
                        str4 = "charAt";
                        str5 = "hasOwnProperty";
                        b10 = -1;
                    }
                    break;
                case 530542161:
                    if (str.equals("substring")) {
                        b10 = 10;
                        str4 = "charAt";
                        str5 = r11;
                    } else {
                        str4 = "charAt";
                        str5 = "hasOwnProperty";
                        b10 = -1;
                    }
                    break;
                case 1094496948:
                    if (str.equals("replace")) {
                        b10 = 6;
                        str4 = "charAt";
                        str5 = r11;
                    } else {
                        str4 = "charAt";
                        str5 = "hasOwnProperty";
                        b10 = -1;
                    }
                    break;
                case 1943291465:
                    if (str.equals("indexOf")) {
                        str4 = "charAt";
                        str5 = r11;
                        b10 = 3;
                    } else {
                        str4 = "charAt";
                        str5 = "hasOwnProperty";
                        b10 = -1;
                    }
                    break;
                default:
                    str4 = "charAt";
                    str5 = "hasOwnProperty";
                    b10 = -1;
                    break;
            }
            strZzc = "undefined";
            str6 = this.f18440a;
            switch (b10) {
                case 0:
                    C1828q7.c(str4, 1, arrayList);
                    if (arrayList.isEmpty()) {
                        iH = 0;
                    } else {
                        iH = (int) C1828q7.h(p10.f17634b.b(p10, (InterfaceC1858s4) arrayList.get(0)).zzd().doubleValue());
                    }
                    return (iH >= 0 || iH >= str6.length()) ? InterfaceC1858s4.f18334e3 : new C1926w4(String.valueOf(str6.charAt(iH)));
                case 1:
                    if (!arrayList.isEmpty()) {
                        sb2 = new StringBuilder(str6);
                        for (i10 = 0; i10 < arrayList.size(); i10++) {
                            sb2.append(p10.f17634b.b(p10, (InterfaceC1858s4) arrayList.get(i10)).zzc());
                        }
                        c1926w4 = new C1926w4(sb2.toString());
                        return c1926w4;
                    }
                    return this;
                case 2:
                    C1828q7.a(str5, 1, arrayList);
                    interfaceC1858s4B = p10.f17634b.b(p10, (InterfaceC1858s4) arrayList.get(0));
                    zEquals = "length".equals(interfaceC1858s4B.zzc());
                    c1926w5 = InterfaceC1858s4.f18332c3;
                    if (!zEquals) {
                        dDoubleValue = interfaceC1858s4B.zzd().doubleValue();
                        if (dDoubleValue == Math.floor(dDoubleValue) || (i11 = (int) dDoubleValue) < 0 || i11 >= str6.length()) {
                            return InterfaceC1858s4.f18333d3;
                        }
                    }
                    return c1926w5;
                case 3:
                    C1828q7.c("indexOf", 2, arrayList);
                    String strZzc4 = arrayList.size() > 0 ? p10.f17634b.b(p10, (InterfaceC1858s4) arrayList.get(0)).zzc() : "undefined";
                    if (arrayList.size() < 2) {
                        dDoubleValue2 = 0.0d;
                    } else {
                        dDoubleValue2 = p10.f17634b.b(p10, (InterfaceC1858s4) arrayList.get(1)).zzd().doubleValue();
                    }
                    c1839r2 = new C1839r2(Double.valueOf(str6.indexOf(strZzc4, (int) C1828q7.h(dDoubleValue2))));
                    return c1839r2;
                case 4:
                    C1828q7.c("lastIndexOf", 2, arrayList);
                    String strZzc5 = arrayList.size() > 0 ? p10.f17634b.b(p10, (InterfaceC1858s4) arrayList.get(0)).zzc() : "undefined";
                    if (arrayList.size() < 2) {
                        dDoubleValue3 = Double.NaN;
                    } else {
                        dDoubleValue3 = p10.f17634b.b(p10, (InterfaceC1858s4) arrayList.get(1)).zzd().doubleValue();
                    }
                    if (Double.isNaN(dDoubleValue3)) {
                        dH = Double.POSITIVE_INFINITY;
                    } else {
                        dH = C1828q7.h(dDoubleValue3);
                    }
                    c1839r2 = new C1839r2(Double.valueOf(str6.lastIndexOf(strZzc5, (int) dH)));
                    return c1839r2;
                case 5:
                    C1828q7.c("match", 1, arrayList);
                    if (arrayList.size() <= 0) {
                        strZzc2 = "";
                    } else {
                        strZzc2 = p10.f17634b.b(p10, (InterfaceC1858s4) arrayList.get(0)).zzc();
                    }
                    matcher = Pattern.compile(strZzc2).matcher(str6);
                    if (matcher.find()) {
                        return InterfaceC1858s4.f18328Y2;
                    }
                    c1926w4 = new X0(Arrays.asList(new C1926w4(matcher.group())));
                    return c1926w4;
                case 6:
                    C1828q7.c("replace", 2, arrayList);
                    zIsEmpty = arrayList.isEmpty();
                    interfaceC1858s4A = InterfaceC1858s4.f18327X2;
                    if (!zIsEmpty) {
                        strZzc = p10.f17634b.b(p10, (InterfaceC1858s4) arrayList.get(0)).zzc();
                        if (arrayList.size() > 1) {
                            interfaceC1858s4A = p10.f17634b.b(p10, (InterfaceC1858s4) arrayList.get(1));
                        }
                    }
                    str7 = strZzc;
                    iIndexOf = str6.indexOf(str7);
                    if (iIndexOf >= 0) {
                        if (interfaceC1858s4A instanceof S2) {
                            i12 = 0;
                            interfaceC1858s4A = ((S2) interfaceC1858s4A).a(p10, Arrays.asList(new C1926w4(str7), new C1839r2(Double.valueOf(iIndexOf)), this));
                        } else {
                            i12 = 0;
                        }
                        String strSubstring = str6.substring(i12, iIndexOf);
                        String strZzc6 = interfaceC1858s4A.zzc();
                        String strSubstring2 = str6.substring(str7.length() + iIndexOf);
                        c1839r2 = new C1926w4(Dc.a.m(new StringBuilder(String.valueOf(strSubstring).length() + String.valueOf(strZzc6).length() + String.valueOf(strSubstring2).length()), strSubstring, strZzc6, strSubstring2));
                        return c1839r2;
                    }
                    return this;
                case 7:
                    C1828q7.c("search", 1, arrayList);
                    matcher2 = Pattern.compile(arrayList.isEmpty() ? "undefined" : p10.f17634b.b(p10, (InterfaceC1858s4) arrayList.get(0)).zzc()).matcher(str6);
                    if (matcher2.find()) {
                        return new C1839r2(Double.valueOf(-1.0d));
                    }
                    c1926w4 = new C1839r2(Double.valueOf(matcher2.start()));
                    return c1926w4;
                case 8:
                    C1828q7.c("slice", 2, arrayList);
                    if (arrayList.isEmpty()) {
                        dDoubleValue4 = 0.0d;
                    } else {
                        dDoubleValue4 = p10.f17634b.b(p10, (InterfaceC1858s4) arrayList.get(0)).zzd().doubleValue();
                    }
                    dH2 = C1828q7.h(dDoubleValue4);
                    if (dH2 < 0.0d) {
                        dMin = Math.max(((double) str6.length()) + dH2, 0.0d);
                    } else {
                        dMin = Math.min(dH2, str6.length());
                    }
                    if (arrayList.size() > 1) {
                        length = p10.f17634b.b(p10, (InterfaceC1858s4) arrayList.get(1)).zzd().doubleValue();
                    } else {
                        length = str6.length();
                    }
                    dH3 = C1828q7.h(length);
                    if (dH3 < 0.0d) {
                        dMin2 = Math.max(((double) str6.length()) + dH3, 0.0d);
                    } else {
                        dMin2 = Math.min(dH3, str6.length());
                    }
                    int i16 = (int) dMin;
                    c1926w5 = new C1926w4(str6.substring(i16, Math.max(0, ((int) dMin2) - i16) + i16));
                    return c1926w5;
                case 9:
                    C1828q7.c("split", 2, arrayList);
                    if (str6.length() == 0) {
                        return new X0(Arrays.asList(this));
                    }
                    arrayList2 = new ArrayList();
                    if (arrayList.isEmpty()) {
                        arrayList2.add(this);
                    } else {
                        strZzc3 = p10.f17634b.b(p10, (InterfaceC1858s4) arrayList.get(0)).zzc();
                        if (arrayList.size() > 1) {
                            jG = ((long) C1828q7.g(p10.f17634b.b(p10, (InterfaceC1858s4) arrayList.get(1)).zzd().doubleValue())) & KeyboardMap.kValueMask;
                        } else {
                            jG = 2147483647L;
                        }
                        if (jG == 0) {
                            return new X0();
                        }
                        strArrSplit = str6.split(Pattern.quote(strZzc3), ((int) jG) + 1);
                        length2 = strArrSplit.length;
                        if (strZzc3.isEmpty() || length2 <= 0) {
                            i13 = -1;
                            i14 = length2;
                            i15 = 0;
                        } else {
                            zIsEmpty2 = strArrSplit[0].isEmpty();
                            i13 = -1;
                            i14 = length2 - 1;
                            if (!strArrSplit[i14].isEmpty()) {
                                i15 = zIsEmpty2;
                                i14 = length2;
                                i15 = zIsEmpty2;
                            }
                        }
                        i15 = zIsEmpty2;
                        if (length2 > jG) {
                            i14 += i13;
                        }
                        while (i15 < i14) {
                            arrayList2.add(new C1926w4(strArrSplit[i15]));
                            i15++;
                        }
                    }
                    return new X0(arrayList2);
                case 10:
                    C1828q7.c("substring", 2, arrayList);
                    if (arrayList.isEmpty()) {
                        p11 = p10;
                        iH2 = 0;
                    } else {
                        p11 = p10;
                        iH2 = (int) C1828q7.h(p11.f17634b.b(p11, (InterfaceC1858s4) arrayList.get(0)).zzd().doubleValue());
                    }
                    if (arrayList.size() > 1) {
                        length3 = (int) C1828q7.h(p11.f17634b.b(p11, (InterfaceC1858s4) arrayList.get(1)).zzd().doubleValue());
                    } else {
                        length3 = str6.length();
                    }
                    int iMin = Math.min(Math.max(iH2, 0), str6.length());
                    int iMin2 = Math.min(Math.max(length3, 0), str6.length());
                    c1839r2 = new C1926w4(str6.substring(Math.min(iMin, iMin2), Math.max(iMin, iMin2)));
                    return c1839r2;
                case 11:
                    C1828q7.a(str2, 0, arrayList);
                    return new C1926w4(str6.toUpperCase());
                case 12:
                    C1828q7.a("toLocaleLowerCase", 0, arrayList);
                    return new C1926w4(str6.toLowerCase());
                case 13:
                    C1828q7.a("toLowerCase", 0, arrayList);
                    return new C1926w4(str6.toLowerCase(Locale.ENGLISH));
                case 14:
                    C1828q7.a("toString", 0, arrayList);
                    return this;
                case 15:
                    C1828q7.a("toUpperCase", 0, arrayList);
                    return new C1926w4(str6.toUpperCase(Locale.ENGLISH));
                case 16:
                    C1828q7.a("toUpperCase", 0, arrayList);
                    return new C1926w4(str6.trim());
                default:
                    throw new IllegalArgumentException("Command not supported");
            }
        }
        str2 = "toLocaleUpperCase";
        str3 = "trim";
        switch (str.hashCode()) {
            case -1789698943:
                str4 = "charAt";
                str5 = r11;
                if (str.equals(str5)) {
                    b10 = 2;
                } else {
                    b10 = -1;
                }
                break;
            case -1776922004:
                str4 = "charAt";
                if (str.equals("toString")) {
                    b10 = 14;
                    str5 = r11;
                }
                str5 = "hasOwnProperty";
                b10 = -1;
                break;
            case -1464939364:
                str4 = "charAt";
                if (str.equals("toLocaleLowerCase")) {
                    b10 = 12;
                    str5 = r11;
                }
                str5 = "hasOwnProperty";
                b10 = -1;
                break;
            case -1361633751:
                str4 = "charAt";
                if (str.equals(str4)) {
                    str5 = r11;
                    b10 = 0;
                } else {
                    str5 = "hasOwnProperty";
                    b10 = -1;
                }
                break;
            case -1354795244:
                if (str.equals("concat")) {
                    str4 = "charAt";
                    str5 = r11;
                    b10 = 1;
                } else {
                    str4 = "charAt";
                    str5 = "hasOwnProperty";
                    b10 = -1;
                }
                break;
            case -1137582698:
                if (str.equals("toLowerCase")) {
                    b10 = 13;
                    str4 = "charAt";
                    str5 = r11;
                } else {
                    str4 = "charAt";
                    str5 = "hasOwnProperty";
                    b10 = -1;
                }
                break;
            case -906336856:
                if (str.equals("search")) {
                    b10 = 7;
                    str4 = "charAt";
                    str5 = r11;
                } else {
                    str4 = "charAt";
                    str5 = "hasOwnProperty";
                    b10 = -1;
                }
                break;
            case -726908483:
                if (str.equals(str2)) {
                    b10 = 11;
                    str4 = "charAt";
                    str5 = r11;
                } else {
                    str4 = "charAt";
                    str5 = "hasOwnProperty";
                    b10 = -1;
                }
                break;
            case -467511597:
                if (str.equals("lastIndexOf")) {
                    b10 = 4;
                    str4 = "charAt";
                    str5 = r11;
                } else {
                    str4 = "charAt";
                    str5 = "hasOwnProperty";
                    b10 = -1;
                }
                break;
            case -399551817:
                if (str.equals("toUpperCase")) {
                    b10 = 15;
                    str4 = "charAt";
                    str5 = r11;
                } else {
                    str4 = "charAt";
                    str5 = "hasOwnProperty";
                    b10 = -1;
                }
                break;
            case 3568674:
                if (str.equals(str3)) {
                    b10 = 16;
                    str4 = "charAt";
                    str5 = r11;
                } else {
                    str4 = "charAt";
                    str5 = "hasOwnProperty";
                    b10 = -1;
                }
                break;
            case 103668165:
                if (str.equals("match")) {
                    b10 = 5;
                    str4 = "charAt";
                    str5 = r11;
                } else {
                    str4 = "charAt";
                    str5 = "hasOwnProperty";
                    b10 = -1;
                }
                break;
            case 109526418:
                if (str.equals("slice")) {
                    b10 = 8;
                    str4 = "charAt";
                    str5 = r11;
                } else {
                    str4 = "charAt";
                    str5 = "hasOwnProperty";
                    b10 = -1;
                }
                break;
            case 109648666:
                if (str.equals("split")) {
                    b10 = 9;
                    str4 = "charAt";
                    str5 = r11;
                } else {
                    str4 = "charAt";
                    str5 = "hasOwnProperty";
                    b10 = -1;
                }
                break;
            case 530542161:
                if (str.equals("substring")) {
                    b10 = 10;
                    str4 = "charAt";
                    str5 = r11;
                } else {
                    str4 = "charAt";
                    str5 = "hasOwnProperty";
                    b10 = -1;
                }
                break;
            case 1094496948:
                if (str.equals("replace")) {
                    b10 = 6;
                    str4 = "charAt";
                    str5 = r11;
                } else {
                    str4 = "charAt";
                    str5 = "hasOwnProperty";
                    b10 = -1;
                }
                break;
            case 1943291465:
                if (str.equals("indexOf")) {
                    str4 = "charAt";
                    str5 = r11;
                    b10 = 3;
                } else {
                    str4 = "charAt";
                    str5 = "hasOwnProperty";
                    b10 = -1;
                }
                break;
            default:
                str4 = "charAt";
                str5 = "hasOwnProperty";
                b10 = -1;
                break;
        }
        strZzc = "undefined";
        str6 = this.f18440a;
        switch (b10) {
            case 0:
                C1828q7.c(str4, 1, arrayList);
                if (arrayList.isEmpty()) {
                    iH = (int) C1828q7.h(p10.f17634b.b(p10, (InterfaceC1858s4) arrayList.get(0)).zzd().doubleValue());
                } else {
                    iH = 0;
                }
                if (iH >= 0) {
                }
                break;
            case 1:
                if (!arrayList.isEmpty()) {
                    sb2 = new StringBuilder(str6);
                    while (i10 < arrayList.size()) {
                        sb2.append(p10.f17634b.b(p10, (InterfaceC1858s4) arrayList.get(i10)).zzc());
                    }
                    c1926w4 = new C1926w4(sb2.toString());
                    return c1926w4;
                }
                return this;
            case 2:
                C1828q7.a(str5, 1, arrayList);
                interfaceC1858s4B = p10.f17634b.b(p10, (InterfaceC1858s4) arrayList.get(0));
                zEquals = "length".equals(interfaceC1858s4B.zzc());
                c1926w5 = InterfaceC1858s4.f18332c3;
                if (!zEquals) {
                    dDoubleValue = interfaceC1858s4B.zzd().doubleValue();
                    if (dDoubleValue == Math.floor(dDoubleValue)) {
                        break;
                    }
                    return InterfaceC1858s4.f18333d3;
                }
                return c1926w5;
            case 3:
                C1828q7.c("indexOf", 2, arrayList);
                String strZzc7 = arrayList.size() > 0 ? p10.f17634b.b(p10, (InterfaceC1858s4) arrayList.get(0)).zzc() : "undefined";
                if (arrayList.size() < 2) {
                    dDoubleValue2 = 0.0d;
                } else {
                    dDoubleValue2 = p10.f17634b.b(p10, (InterfaceC1858s4) arrayList.get(1)).zzd().doubleValue();
                }
                c1839r2 = new C1839r2(Double.valueOf(str6.indexOf(strZzc7, (int) C1828q7.h(dDoubleValue2))));
                return c1839r2;
            case 4:
                C1828q7.c("lastIndexOf", 2, arrayList);
                String strZzc8 = arrayList.size() > 0 ? p10.f17634b.b(p10, (InterfaceC1858s4) arrayList.get(0)).zzc() : "undefined";
                if (arrayList.size() < 2) {
                    dDoubleValue3 = Double.NaN;
                } else {
                    dDoubleValue3 = p10.f17634b.b(p10, (InterfaceC1858s4) arrayList.get(1)).zzd().doubleValue();
                }
                if (Double.isNaN(dDoubleValue3)) {
                    dH = Double.POSITIVE_INFINITY;
                } else {
                    dH = C1828q7.h(dDoubleValue3);
                }
                c1839r2 = new C1839r2(Double.valueOf(str6.lastIndexOf(strZzc8, (int) dH)));
                return c1839r2;
            case 5:
                C1828q7.c("match", 1, arrayList);
                if (arrayList.size() <= 0) {
                    strZzc2 = "";
                } else {
                    strZzc2 = p10.f17634b.b(p10, (InterfaceC1858s4) arrayList.get(0)).zzc();
                }
                matcher = Pattern.compile(strZzc2).matcher(str6);
                if (matcher.find()) {
                    return InterfaceC1858s4.f18328Y2;
                }
                c1926w4 = new X0(Arrays.asList(new C1926w4(matcher.group())));
                return c1926w4;
            case 6:
                C1828q7.c("replace", 2, arrayList);
                zIsEmpty = arrayList.isEmpty();
                interfaceC1858s4A = InterfaceC1858s4.f18327X2;
                if (!zIsEmpty) {
                    strZzc = p10.f17634b.b(p10, (InterfaceC1858s4) arrayList.get(0)).zzc();
                    if (arrayList.size() > 1) {
                        interfaceC1858s4A = p10.f17634b.b(p10, (InterfaceC1858s4) arrayList.get(1));
                    }
                }
                str7 = strZzc;
                iIndexOf = str6.indexOf(str7);
                if (iIndexOf >= 0) {
                    if (interfaceC1858s4A instanceof S2) {
                        i12 = 0;
                        interfaceC1858s4A = ((S2) interfaceC1858s4A).a(p10, Arrays.asList(new C1926w4(str7), new C1839r2(Double.valueOf(iIndexOf)), this));
                    } else {
                        i12 = 0;
                    }
                    String strSubstring3 = str6.substring(i12, iIndexOf);
                    String strZzc9 = interfaceC1858s4A.zzc();
                    String strSubstring4 = str6.substring(str7.length() + iIndexOf);
                    c1839r2 = new C1926w4(Dc.a.m(new StringBuilder(String.valueOf(strSubstring3).length() + String.valueOf(strZzc9).length() + String.valueOf(strSubstring4).length()), strSubstring3, strZzc9, strSubstring4));
                    return c1839r2;
                }
                return this;
            case 7:
                C1828q7.c("search", 1, arrayList);
                matcher2 = Pattern.compile(arrayList.isEmpty() ? "undefined" : p10.f17634b.b(p10, (InterfaceC1858s4) arrayList.get(0)).zzc()).matcher(str6);
                if (matcher2.find()) {
                    return new C1839r2(Double.valueOf(-1.0d));
                }
                c1926w4 = new C1839r2(Double.valueOf(matcher2.start()));
                return c1926w4;
            case 8:
                C1828q7.c("slice", 2, arrayList);
                if (arrayList.isEmpty()) {
                    dDoubleValue4 = p10.f17634b.b(p10, (InterfaceC1858s4) arrayList.get(0)).zzd().doubleValue();
                } else {
                    dDoubleValue4 = 0.0d;
                }
                dH2 = C1828q7.h(dDoubleValue4);
                if (dH2 < 0.0d) {
                    dMin = Math.max(((double) str6.length()) + dH2, 0.0d);
                } else {
                    dMin = Math.min(dH2, str6.length());
                }
                if (arrayList.size() > 1) {
                    length = p10.f17634b.b(p10, (InterfaceC1858s4) arrayList.get(1)).zzd().doubleValue();
                } else {
                    length = str6.length();
                }
                dH3 = C1828q7.h(length);
                if (dH3 < 0.0d) {
                    dMin2 = Math.max(((double) str6.length()) + dH3, 0.0d);
                } else {
                    dMin2 = Math.min(dH3, str6.length());
                }
                int i17 = (int) dMin;
                c1926w5 = new C1926w4(str6.substring(i17, Math.max(0, ((int) dMin2) - i17) + i17));
                return c1926w5;
            case 9:
                C1828q7.c("split", 2, arrayList);
                if (str6.length() == 0) {
                    return new X0(Arrays.asList(this));
                }
                arrayList2 = new ArrayList();
                if (arrayList.isEmpty()) {
                    arrayList2.add(this);
                } else {
                    strZzc3 = p10.f17634b.b(p10, (InterfaceC1858s4) arrayList.get(0)).zzc();
                    if (arrayList.size() > 1) {
                        jG = ((long) C1828q7.g(p10.f17634b.b(p10, (InterfaceC1858s4) arrayList.get(1)).zzd().doubleValue())) & KeyboardMap.kValueMask;
                    } else {
                        jG = 2147483647L;
                    }
                    if (jG == 0) {
                        return new X0();
                    }
                    strArrSplit = str6.split(Pattern.quote(strZzc3), ((int) jG) + 1);
                    length2 = strArrSplit.length;
                    if (strZzc3.isEmpty()) {
                        i13 = -1;
                        i14 = length2;
                        i15 = 0;
                    } else {
                        i13 = -1;
                        i14 = length2;
                        i15 = 0;
                    }
                    i15 = zIsEmpty2;
                    if (length2 > jG) {
                        i14 += i13;
                    }
                    while (i15 < i14) {
                        arrayList2.add(new C1926w4(strArrSplit[i15]));
                        i15++;
                    }
                }
                return new X0(arrayList2);
            case 10:
                C1828q7.c("substring", 2, arrayList);
                if (arrayList.isEmpty()) {
                    p11 = p10;
                    iH2 = (int) C1828q7.h(p11.f17634b.b(p11, (InterfaceC1858s4) arrayList.get(0)).zzd().doubleValue());
                } else {
                    p11 = p10;
                    iH2 = 0;
                }
                if (arrayList.size() > 1) {
                    length3 = (int) C1828q7.h(p11.f17634b.b(p11, (InterfaceC1858s4) arrayList.get(1)).zzd().doubleValue());
                } else {
                    length3 = str6.length();
                }
                int iMin3 = Math.min(Math.max(iH2, 0), str6.length());
                int iMin4 = Math.min(Math.max(length3, 0), str6.length());
                c1839r2 = new C1926w4(str6.substring(Math.min(iMin3, iMin4), Math.max(iMin3, iMin4)));
                return c1839r2;
            case 11:
                C1828q7.a(str2, 0, arrayList);
                return new C1926w4(str6.toUpperCase());
            case 12:
                C1828q7.a("toLocaleLowerCase", 0, arrayList);
                return new C1926w4(str6.toLowerCase());
            case 13:
                C1828q7.a("toLowerCase", 0, arrayList);
                return new C1926w4(str6.toLowerCase(Locale.ENGLISH));
            case 14:
                C1828q7.a("toString", 0, arrayList);
                return this;
            case 15:
                C1828q7.a("toUpperCase", 0, arrayList);
                return new C1926w4(str6.toUpperCase(Locale.ENGLISH));
            case 16:
                C1828q7.a("toUpperCase", 0, arrayList);
                return new C1926w4(str6.trim());
            default:
                throw new IllegalArgumentException("Command not supported");
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1926w4) {
            return this.f18440a.equals(((C1926w4) obj).f18440a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f18440a.hashCode();
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new C1909v4(this);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1858s4
    public final InterfaceC1858s4 t() {
        return new C1926w4(this.f18440a);
    }

    public final String toString() {
        String str = this.f18440a;
        StringBuilder sb2 = new StringBuilder(str.length() + 2);
        sb2.append('\"');
        sb2.append(str);
        sb2.append('\"');
        return sb2.toString();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1858s4
    public final String zzc() {
        return this.f18440a;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1858s4
    public final Double zzd() {
        String str = this.f18440a;
        if (str.isEmpty()) {
            return Double.valueOf(0.0d);
        }
        try {
            return Double.valueOf(str);
        } catch (NumberFormatException unused) {
            return Double.valueOf(Double.NaN);
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1858s4
    public final Boolean zze() {
        return Boolean.valueOf(!this.f18440a.isEmpty());
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1858s4
    public final Iterator zzf() {
        return new C1892u4(this);
    }
}
