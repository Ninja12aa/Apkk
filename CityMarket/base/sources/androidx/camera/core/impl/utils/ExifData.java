package androidx.camera.core.impl.utils;

import D0.f;
import Q.h;
import Q.i;
import Q.l;
import android.util.Pair;
import androidx.camera.camera2.pipe.internal.j;
import androidx.camera.core.h0;
import androidx.camera.core.impl.CameraCaptureMetaData$FlashState;
import com.medallia.digital.mobilesdk.W0;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import okhttp3.internal.ws.WebSocketProtocol;

/* JADX INFO: loaded from: classes.dex */
public class ExifData {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final i[] f13789c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final i[][] f13790d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final HashSet<String> f13791e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final String f13792f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List<Map<String, h>> f13793a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ByteOrder f13794b;

    public enum WhiteBalanceMode {
        AUTO,
        MANUAL
    }

    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f13795a;

        static {
            int[] iArr = new int[CameraCaptureMetaData$FlashState.values().length];
            f13795a = iArr;
            try {
                iArr[CameraCaptureMetaData$FlashState.READY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f13795a[CameraCaptureMetaData$FlashState.NONE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f13795a[CameraCaptureMetaData$FlashState.FIRED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final Pattern f13796c = Pattern.compile("^(\\d{2}):(\\d{2}):(\\d{2})$");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final Pattern f13797d = Pattern.compile("^(\\d{4}):(\\d{2}):(\\d{2})\\s(\\d{2}):(\\d{2}):(\\d{2})$");

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final Pattern f13798e = Pattern.compile("^(\\d{4})-(\\d{2})-(\\d{2})\\s(\\d{2}):(\\d{2}):(\\d{2})$");

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final ArrayList f13799f = Collections.list(new a());

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ArrayList f13800a = Collections.list(new C0181b(this));

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final ByteOrder f13801b;

        public class a implements Enumeration<HashMap<String, i>> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f13802a = 0;

            @Override // java.util.Enumeration
            public final boolean hasMoreElements() {
                return this.f13802a < ExifData.f13790d.length;
            }

            @Override // java.util.Enumeration
            public final HashMap<String, i> nextElement() {
                HashMap<String, i> map = new HashMap<>();
                for (i iVar : ExifData.f13790d[this.f13802a]) {
                    map.put(iVar.f6090b, iVar);
                }
                this.f13802a++;
                return map;
            }
        }

        /* JADX INFO: renamed from: androidx.camera.core.impl.utils.ExifData$b$b, reason: collision with other inner class name */
        public class C0181b implements Enumeration<Map<String, h>> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f13803a = 0;

            public C0181b(b bVar) {
            }

            @Override // java.util.Enumeration
            public final boolean hasMoreElements() {
                return this.f13803a < ExifData.f13790d.length;
            }

            @Override // java.util.Enumeration
            public final Map<String, h> nextElement() {
                this.f13803a++;
                return new HashMap();
            }
        }

        public b(ByteOrder byteOrder) {
            this.f13801b = byteOrder;
        }

        public static Pair<Integer, Integer> a(String str) {
            if (str.contains(",")) {
                String[] strArrSplit = str.split(",", -1);
                Pair<Integer, Integer> pairA = a(strArrSplit[0]);
                if (((Integer) pairA.first).intValue() == 2) {
                    return pairA;
                }
                for (int i10 = 1; i10 < strArrSplit.length; i10++) {
                    Pair<Integer, Integer> pairA2 = a(strArrSplit[i10]);
                    int iIntValue = (((Integer) pairA2.first).equals(pairA.first) || ((Integer) pairA2.second).equals(pairA.first)) ? ((Integer) pairA.first).intValue() : -1;
                    int iIntValue2 = (((Integer) pairA.second).intValue() == -1 || !(((Integer) pairA2.first).equals(pairA.second) || ((Integer) pairA2.second).equals(pairA.second))) ? -1 : ((Integer) pairA.second).intValue();
                    if (iIntValue == -1 && iIntValue2 == -1) {
                        return new Pair<>(2, -1);
                    }
                    if (iIntValue == -1) {
                        pairA = new Pair<>(Integer.valueOf(iIntValue2), -1);
                    } else if (iIntValue2 == -1) {
                        pairA = new Pair<>(Integer.valueOf(iIntValue), -1);
                    }
                }
                return pairA;
            }
            if (!str.contains(W0.f24417c)) {
                try {
                    try {
                        long j10 = Long.parseLong(str);
                        if (j10 < 0 || j10 > WebSocketProtocol.PAYLOAD_SHORT_MAX) {
                            return j10 < 0 ? new Pair<>(9, -1) : new Pair<>(4, -1);
                        }
                        return new Pair<>(3, 4);
                    } catch (NumberFormatException unused) {
                        return new Pair<>(2, -1);
                    }
                } catch (NumberFormatException unused2) {
                    Double.parseDouble(str);
                    return new Pair<>(12, -1);
                }
            }
            String[] strArrSplit2 = str.split(W0.f24417c, -1);
            if (strArrSplit2.length == 2) {
                try {
                    long j11 = (long) Double.parseDouble(strArrSplit2[0]);
                    long j12 = (long) Double.parseDouble(strArrSplit2[1]);
                    if (j11 >= 0 && j12 >= 0) {
                        if (j11 <= 2147483647L && j12 <= 2147483647L) {
                            return new Pair<>(10, 5);
                        }
                        return new Pair<>(5, -1);
                    }
                    return new Pair<>(10, -1);
                } catch (NumberFormatException unused3) {
                }
            }
            return new Pair<>(2, -1);
        }

        public final void b(String str, String str2, ArrayList arrayList) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                if (((Map) it.next()).containsKey(str)) {
                    return;
                }
            }
            c(str, str2, arrayList);
        }

        /* JADX WARN: Code duplicated, block: B:101:0x02e9 A[LOOP:9: B:99:0x02e6->B:101:0x02e9, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:103:0x0303  */
        /* JADX WARN: Code duplicated, block: B:106:0x030f A[LOOP:10: B:104:0x030c->B:106:0x030f, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:109:0x0332 A[LOOP:11: B:108:0x0330->B:109:0x0332, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:111:0x034c  */
        /* JADX WARN: Code duplicated, block: B:112:0x036e  */
        /* JADX WARN: Code duplicated, block: B:114:0x037e  */
        /* JADX WARN: Code duplicated, block: B:119:0x039f  */
        /* JADX WARN: Code duplicated, block: B:64:0x0170  */
        /* JADX WARN: Code duplicated, block: B:67:0x017b A[LOOP:1: B:65:0x0178->B:67:0x017b, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:70:0x019e A[LOOP:2: B:69:0x019c->B:70:0x019e, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:72:0x01bd  */
        /* JADX WARN: Code duplicated, block: B:75:0x01c8 A[LOOP:3: B:73:0x01c5->B:75:0x01c8, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:78:0x020c A[LOOP:4: B:77:0x020a->B:78:0x020c, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:82:0x022f  */
        /* JADX WARN: Code duplicated, block: B:85:0x023b A[LOOP:5: B:83:0x0238->B:85:0x023b, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:88:0x025f A[LOOP:6: B:87:0x025d->B:88:0x025f, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:90:0x0274  */
        /* JADX WARN: Code duplicated, block: B:93:0x0280 A[LOOP:7: B:91:0x027d->B:93:0x0280, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:96:0x02be A[LOOP:8: B:95:0x02bc->B:96:0x02be, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:98:0x02dd  */
        public final void c(String str, String str2, List<Map<String, h>> list) {
            char c10;
            String str3;
            ByteOrder byteOrder;
            h hVar;
            String[] strArrSplit;
            int length;
            int[] iArr;
            int i10;
            ByteBuffer byteBufferWrap;
            int i11;
            String[] strArrSplit2;
            long[] jArr;
            int i12;
            int i13;
            String[] strArrSplit3;
            int length2;
            l[] lVarArr;
            int i14;
            ByteBuffer byteBufferWrap2;
            int i15;
            String[] strArrSplit4;
            int length3;
            int[] iArr2;
            int i16;
            ByteBuffer byteBufferWrap3;
            int i17;
            String[] strArrSplit5;
            int length4;
            l[] lVarArr2;
            int i18;
            int i19;
            ByteBuffer byteBufferWrap4;
            int i20;
            String[] strArrSplit6;
            int length5;
            double[] dArr;
            int i21;
            ByteBuffer byteBufferWrap5;
            int i22;
            String str4 = str;
            String strReplaceAll = str2;
            int i23 = 0;
            int i24 = 1;
            if (("DateTime".equals(str4) || "DateTimeOriginal".equals(str4) || "DateTimeDigitized".equals(str4)) && strReplaceAll != null) {
                boolean zFind = f13797d.matcher(strReplaceAll).find();
                boolean zFind2 = f13798e.matcher(strReplaceAll).find();
                if (str2.length() != 19 || (!zFind && !zFind2)) {
                    h0.f("ExifData", "Invalid value for " + str4 + " : " + strReplaceAll);
                    return;
                }
                if (zFind2) {
                    strReplaceAll = strReplaceAll.replaceAll("-", ":");
                }
            }
            if ("ISOSpeedRatings".equals(str4)) {
                str4 = "PhotographicSensitivity";
            }
            String str5 = str4;
            char c11 = 3;
            int i25 = 2;
            if (strReplaceAll != null && ExifData.f13791e.contains(str5)) {
                if (str5.equals("GPSTimeStamp")) {
                    Matcher matcher = f13796c.matcher(strReplaceAll);
                    if (!matcher.find()) {
                        h0.f("ExifData", "Invalid value for " + str5 + " : " + strReplaceAll);
                        return;
                    }
                    StringBuilder sb2 = new StringBuilder();
                    String strGroup = matcher.group(1);
                    strGroup.getClass();
                    sb2.append(Integer.parseInt(strGroup));
                    sb2.append("/1,");
                    String strGroup2 = matcher.group(2);
                    strGroup2.getClass();
                    sb2.append(Integer.parseInt(strGroup2));
                    sb2.append("/1,");
                    String strGroup3 = matcher.group(3);
                    strGroup3.getClass();
                    sb2.append(Integer.parseInt(strGroup3));
                    sb2.append("/1");
                    strReplaceAll = sb2.toString();
                } else {
                    try {
                        strReplaceAll = new l(Double.parseDouble(strReplaceAll)).toString();
                    } catch (NumberFormatException e10) {
                        h0.g("ExifData", j.m("Invalid value for ", str5, " : ", strReplaceAll), e10);
                        return;
                    }
                }
            }
            int i26 = 0;
            while (i26 < ExifData.f13790d.length) {
                i iVar = (i) ((HashMap) f13799f.get(i26)).get(str5);
                if (iVar == null) {
                    c10 = c11;
                } else {
                    if (strReplaceAll != null) {
                        Pair<Integer, Integer> pairA = a(strReplaceAll);
                        int iIntValue = ((Integer) pairA.first).intValue();
                        int i27 = -1;
                        int i28 = iVar.f6091c;
                        if (i28 != iIntValue && i28 != ((Integer) pairA.second).intValue()) {
                            int i29 = iVar.f6092d;
                            if (i29 != -1 && (i29 == ((Integer) pairA.first).intValue() || i29 == ((Integer) pairA.second).intValue())) {
                                i28 = i29;
                            } else if (i28 == i24 || i28 == 7 || i28 == i25) {
                            }
                            str3 = W0.f24417c;
                            byteOrder = this.f13801b;
                            switch (i28) {
                                case 1:
                                    c10 = c11;
                                    Map<String, h> map = list.get(i26);
                                    Charset charset = h.f6083d;
                                    i24 = 1;
                                    if (strReplaceAll.length() == 1) {
                                        i23 = 0;
                                        if (strReplaceAll.charAt(0) < '0') {
                                        }
                                        map.put(str5, hVar);
                                    } else {
                                        i23 = 0;
                                    }
                                    byte[] bytes = strReplaceAll.getBytes(h.f6083d);
                                    hVar = new h(1, bytes.length, bytes);
                                    map.put(str5, hVar);
                                    break;
                                case 2:
                                case 7:
                                    c10 = c11;
                                    Map<String, h> map2 = list.get(i26);
                                    Charset charset2 = h.f6083d;
                                    byte[] bytes2 = strReplaceAll.concat("\u0000").getBytes(h.f6083d);
                                    i25 = 2;
                                    map2.put(str5, new h(2, bytes2.length, bytes2));
                                    i23 = 0;
                                    i24 = 1;
                                    break;
                                case 3:
                                    strArrSplit = strReplaceAll.split(",", -1);
                                    length = strArrSplit.length;
                                    iArr = new int[length];
                                    for (i10 = 0; i10 < strArrSplit.length; i10++) {
                                        iArr[i10] = Integer.parseInt(strArrSplit[i10]);
                                    }
                                    Map<String, h> map3 = list.get(i26);
                                    byteBufferWrap = ByteBuffer.wrap(new byte[h.f6085f[3] * length]);
                                    byteBufferWrap.order(byteOrder);
                                    for (i11 = 0; i11 < length; i11++) {
                                        byteBufferWrap.putShort((short) iArr[i11]);
                                    }
                                    c10 = 3;
                                    map3.put(str5, new h(3, length, byteBufferWrap.array()));
                                    i23 = 0;
                                    i24 = 1;
                                    i25 = 2;
                                    break;
                                case 4:
                                    strArrSplit2 = strReplaceAll.split(",", -1);
                                    jArr = new long[strArrSplit2.length];
                                    for (i12 = 0; i12 < strArrSplit2.length; i12++) {
                                        jArr[i12] = Long.parseLong(strArrSplit2[i12]);
                                    }
                                    list.get(i26).put(str5, h.b(jArr, byteOrder));
                                    i23 = 0;
                                    i24 = 1;
                                    c10 = 3;
                                    i25 = 2;
                                    break;
                                case 5:
                                    i13 = -1;
                                    strArrSplit3 = strReplaceAll.split(",", -1);
                                    length2 = strArrSplit3.length;
                                    lVarArr = new l[length2];
                                    i14 = 0;
                                    while (i14 < strArrSplit3.length) {
                                        String[] strArrSplit7 = strArrSplit3[i14].split(str3, i13);
                                        lVarArr[i14] = new l((long) Double.parseDouble(strArrSplit7[0]), (long) Double.parseDouble(strArrSplit7[1]));
                                        i14++;
                                        i13 = -1;
                                        str3 = str3;
                                    }
                                    Map<String, h> map4 = list.get(i26);
                                    byteBufferWrap2 = ByteBuffer.wrap(new byte[h.f6085f[5] * length2]);
                                    byteBufferWrap2.order(byteOrder);
                                    for (i15 = 0; i15 < length2; i15++) {
                                        l lVar = lVarArr[i15];
                                        byteBufferWrap2.putInt((int) lVar.f6094a);
                                        byteBufferWrap2.putInt((int) lVar.f6095b);
                                    }
                                    map4.put(str5, new h(5, length2, byteBufferWrap2.array()));
                                    i23 = 0;
                                    i24 = 1;
                                    c10 = 3;
                                    i25 = 2;
                                    break;
                                case 9:
                                    strArrSplit4 = strReplaceAll.split(",", -1);
                                    length3 = strArrSplit4.length;
                                    iArr2 = new int[length3];
                                    for (i16 = 0; i16 < strArrSplit4.length; i16++) {
                                        iArr2[i16] = Integer.parseInt(strArrSplit4[i16]);
                                    }
                                    Map<String, h> map5 = list.get(i26);
                                    byteBufferWrap3 = ByteBuffer.wrap(new byte[h.f6085f[9] * length3]);
                                    byteBufferWrap3.order(byteOrder);
                                    for (i17 = 0; i17 < length3; i17++) {
                                        byteBufferWrap3.putInt(iArr2[i17]);
                                    }
                                    map5.put(str5, new h(9, length3, byteBufferWrap3.array()));
                                    i23 = 0;
                                    i24 = 1;
                                    c10 = 3;
                                    i25 = 2;
                                    break;
                                case 10:
                                    strArrSplit5 = strReplaceAll.split(",", -1);
                                    length4 = strArrSplit5.length;
                                    lVarArr2 = new l[length4];
                                    i18 = i23;
                                    while (i18 < strArrSplit5.length) {
                                        String[] strArrSplit8 = strArrSplit5[i18].split(W0.f24417c, i27);
                                        lVarArr2[i18] = new l((long) Double.parseDouble(strArrSplit8[i23]), (long) Double.parseDouble(strArrSplit8[i24]));
                                        i18++;
                                        i24 = 1;
                                        length4 = length4;
                                        i23 = 0;
                                        i27 = -1;
                                    }
                                    i19 = length4;
                                    Map<String, h> map6 = list.get(i26);
                                    byteBufferWrap4 = ByteBuffer.wrap(new byte[h.f6085f[10] * i19]);
                                    byteBufferWrap4.order(byteOrder);
                                    for (i20 = 0; i20 < i19; i20++) {
                                        l lVar2 = lVarArr2[i20];
                                        byteBufferWrap4.putInt((int) lVar2.f6094a);
                                        byteBufferWrap4.putInt((int) lVar2.f6095b);
                                    }
                                    map6.put(str5, new h(10, i19, byteBufferWrap4.array()));
                                    i23 = 0;
                                    i24 = 1;
                                    c10 = 3;
                                    i25 = 2;
                                    break;
                                case 12:
                                    strArrSplit6 = strReplaceAll.split(",", -1);
                                    length5 = strArrSplit6.length;
                                    dArr = new double[length5];
                                    for (i21 = i23; i21 < strArrSplit6.length; i21 += i24) {
                                        dArr[i21] = Double.parseDouble(strArrSplit6[i21]);
                                    }
                                    Map<String, h> map7 = list.get(i26);
                                    byteBufferWrap5 = ByteBuffer.wrap(new byte[h.f6085f[12] * length5]);
                                    byteBufferWrap5.order(byteOrder);
                                    i22 = i23;
                                    while (i22 < length5) {
                                        byteBufferWrap5.putDouble(dArr[i22]);
                                        i22 += i24;
                                        strReplaceAll = strReplaceAll;
                                    }
                                    map7.put(str5, new h(12, length5, byteBufferWrap5.array()));
                                    strReplaceAll = strReplaceAll;
                                    c10 = 3;
                                    break;
                            }
                        } else {
                            str3 = W0.f24417c;
                            byteOrder = this.f13801b;
                            switch (i28) {
                                case 1:
                                    c10 = c11;
                                    Map<String, h> map8 = list.get(i26);
                                    Charset charset3 = h.f6083d;
                                    i24 = 1;
                                    if (strReplaceAll.length() == 1) {
                                        i23 = 0;
                                        if (strReplaceAll.charAt(0) < '0' && strReplaceAll.charAt(0) <= '1') {
                                            hVar = new h(1, 1, new byte[]{(byte) (strReplaceAll.charAt(0) - '0')});
                                        }
                                        map8.put(str5, hVar);
                                    } else {
                                        i23 = 0;
                                    }
                                    byte[] bytes3 = strReplaceAll.getBytes(h.f6083d);
                                    hVar = new h(1, bytes3.length, bytes3);
                                    map8.put(str5, hVar);
                                    break;
                                case 2:
                                case 7:
                                    c10 = c11;
                                    Map<String, h> map9 = list.get(i26);
                                    Charset charset4 = h.f6083d;
                                    byte[] bytes4 = strReplaceAll.concat("\u0000").getBytes(h.f6083d);
                                    i25 = 2;
                                    map9.put(str5, new h(2, bytes4.length, bytes4));
                                    i23 = 0;
                                    i24 = 1;
                                    break;
                                case 3:
                                    strArrSplit = strReplaceAll.split(",", -1);
                                    length = strArrSplit.length;
                                    iArr = new int[length];
                                    while (i10 < strArrSplit.length) {
                                        iArr[i10] = Integer.parseInt(strArrSplit[i10]);
                                    }
                                    Map<String, h> map10 = list.get(i26);
                                    byteBufferWrap = ByteBuffer.wrap(new byte[h.f6085f[3] * length]);
                                    byteBufferWrap.order(byteOrder);
                                    while (i11 < length) {
                                        byteBufferWrap.putShort((short) iArr[i11]);
                                    }
                                    c10 = 3;
                                    map10.put(str5, new h(3, length, byteBufferWrap.array()));
                                    i23 = 0;
                                    i24 = 1;
                                    i25 = 2;
                                    break;
                                case 4:
                                    strArrSplit2 = strReplaceAll.split(",", -1);
                                    jArr = new long[strArrSplit2.length];
                                    while (i12 < strArrSplit2.length) {
                                        jArr[i12] = Long.parseLong(strArrSplit2[i12]);
                                    }
                                    list.get(i26).put(str5, h.b(jArr, byteOrder));
                                    i23 = 0;
                                    i24 = 1;
                                    c10 = 3;
                                    i25 = 2;
                                    break;
                                case 5:
                                    i13 = -1;
                                    strArrSplit3 = strReplaceAll.split(",", -1);
                                    length2 = strArrSplit3.length;
                                    lVarArr = new l[length2];
                                    i14 = 0;
                                    while (i14 < strArrSplit3.length) {
                                        String[] strArrSplit9 = strArrSplit3[i14].split(str3, i13);
                                        lVarArr[i14] = new l((long) Double.parseDouble(strArrSplit9[0]), (long) Double.parseDouble(strArrSplit9[1]));
                                        i14++;
                                        i13 = -1;
                                        str3 = str3;
                                    }
                                    Map<String, h> map11 = list.get(i26);
                                    byteBufferWrap2 = ByteBuffer.wrap(new byte[h.f6085f[5] * length2]);
                                    byteBufferWrap2.order(byteOrder);
                                    while (i15 < length2) {
                                        l lVar3 = lVarArr[i15];
                                        byteBufferWrap2.putInt((int) lVar3.f6094a);
                                        byteBufferWrap2.putInt((int) lVar3.f6095b);
                                    }
                                    map11.put(str5, new h(5, length2, byteBufferWrap2.array()));
                                    i23 = 0;
                                    i24 = 1;
                                    c10 = 3;
                                    i25 = 2;
                                    break;
                                case 9:
                                    strArrSplit4 = strReplaceAll.split(",", -1);
                                    length3 = strArrSplit4.length;
                                    iArr2 = new int[length3];
                                    while (i16 < strArrSplit4.length) {
                                        iArr2[i16] = Integer.parseInt(strArrSplit4[i16]);
                                    }
                                    Map<String, h> map12 = list.get(i26);
                                    byteBufferWrap3 = ByteBuffer.wrap(new byte[h.f6085f[9] * length3]);
                                    byteBufferWrap3.order(byteOrder);
                                    while (i17 < length3) {
                                        byteBufferWrap3.putInt(iArr2[i17]);
                                    }
                                    map12.put(str5, new h(9, length3, byteBufferWrap3.array()));
                                    i23 = 0;
                                    i24 = 1;
                                    c10 = 3;
                                    i25 = 2;
                                    break;
                                case 10:
                                    strArrSplit5 = strReplaceAll.split(",", -1);
                                    length4 = strArrSplit5.length;
                                    lVarArr2 = new l[length4];
                                    i18 = i23;
                                    while (i18 < strArrSplit5.length) {
                                        String[] strArrSplit10 = strArrSplit5[i18].split(W0.f24417c, i27);
                                        lVarArr2[i18] = new l((long) Double.parseDouble(strArrSplit10[i23]), (long) Double.parseDouble(strArrSplit10[i24]));
                                        i18++;
                                        i24 = 1;
                                        length4 = length4;
                                        i23 = 0;
                                        i27 = -1;
                                    }
                                    i19 = length4;
                                    Map<String, h> map13 = list.get(i26);
                                    byteBufferWrap4 = ByteBuffer.wrap(new byte[h.f6085f[10] * i19]);
                                    byteBufferWrap4.order(byteOrder);
                                    while (i20 < i19) {
                                        l lVar4 = lVarArr2[i20];
                                        byteBufferWrap4.putInt((int) lVar4.f6094a);
                                        byteBufferWrap4.putInt((int) lVar4.f6095b);
                                    }
                                    map13.put(str5, new h(10, i19, byteBufferWrap4.array()));
                                    i23 = 0;
                                    i24 = 1;
                                    c10 = 3;
                                    i25 = 2;
                                    break;
                                case 12:
                                    strArrSplit6 = strReplaceAll.split(",", -1);
                                    length5 = strArrSplit6.length;
                                    dArr = new double[length5];
                                    while (i21 < strArrSplit6.length) {
                                        dArr[i21] = Double.parseDouble(strArrSplit6[i21]);
                                    }
                                    Map<String, h> map14 = list.get(i26);
                                    byteBufferWrap5 = ByteBuffer.wrap(new byte[h.f6085f[12] * length5]);
                                    byteBufferWrap5.order(byteOrder);
                                    i22 = i23;
                                    while (i22 < length5) {
                                        byteBufferWrap5.putDouble(dArr[i22]);
                                        i22 += i24;
                                        strReplaceAll = strReplaceAll;
                                    }
                                    map14.put(str5, new h(12, length5, byteBufferWrap5.array()));
                                    strReplaceAll = strReplaceAll;
                                    c10 = 3;
                                    break;
                            }
                        }
                    } else {
                        list.get(i26).remove(str5);
                    }
                    c10 = c11;
                }
                i26 += i24;
                c11 = c10;
            }
        }

        public final void d(int i10) {
            int i11;
            if (i10 == 0) {
                i11 = 1;
            } else if (i10 == 90) {
                i11 = 6;
            } else if (i10 == 180) {
                i11 = 3;
            } else if (i10 != 270) {
                h0.f("ExifData", "Unexpected orientation value: " + i10 + ". Must be one of 0, 90, 180, 270.");
                i11 = 0;
            } else {
                i11 = 8;
            }
            c("Orientation", String.valueOf(i11), this.f13800a);
        }
    }

    static {
        i[] iVarArr = {new i("ImageWidth", 256, 3, 4), new i("ImageLength", 257, 3, 4), new i("Make", 271, 2), new i("Model", 272, 2), new i("Orientation", 274, 3), new i("XResolution", 282, 5), new i("YResolution", 283, 5), new i("ResolutionUnit", 296, 3), new i("Software", 305, 2), new i("DateTime", 306, 2), new i("YCbCrPositioning", 531, 3), new i("SubIFDPointer", 330, 4), new i("ExifIFDPointer", 34665, 4), new i("GPSInfoIFDPointer", 34853, 4)};
        i[] iVarArr2 = {new i("ExposureTime", 33434, 5), new i("FNumber", 33437, 5), new i("ExposureProgram", 34850, 3), new i("PhotographicSensitivity", 34855, 3), new i("SensitivityType", 34864, 3), new i("ExifVersion", 36864, 2), new i("DateTimeOriginal", 36867, 2), new i("DateTimeDigitized", 36868, 2), new i("ComponentsConfiguration", 37121, 7), new i("ShutterSpeedValue", 37377, 10), new i("ApertureValue", 37378, 5), new i("BrightnessValue", 37379, 10), new i("ExposureBiasValue", 37380, 10), new i("MaxApertureValue", 37381, 5), new i("MeteringMode", 37383, 3), new i("LightSource", 37384, 3), new i("Flash", 37385, 3), new i("FocalLength", 37386, 5), new i("SubSecTime", 37520, 2), new i("SubSecTimeOriginal", 37521, 2), new i("SubSecTimeDigitized", 37522, 2), new i("FlashpixVersion", 40960, 7), new i("ColorSpace", 40961, 3), new i("PixelXDimension", 40962, 3, 4), new i("PixelYDimension", 40963, 3, 4), new i("InteroperabilityIFDPointer", 40965, 4), new i("FocalPlaneResolutionUnit", 41488, 3), new i("SensingMethod", 41495, 3), new i("FileSource", 41728, 7), new i("SceneType", 41729, 7), new i("CustomRendered", 41985, 3), new i("ExposureMode", 41986, 3), new i("WhiteBalance", 41987, 3), new i("SceneCaptureType", 41990, 3), new i("Contrast", 41992, 3), new i("Saturation", 41993, 3), new i("Sharpness", 41994, 3)};
        i[] iVarArr3 = {new i("GPSVersionID", 0, 1), new i("GPSLatitudeRef", 1, 2), new i("GPSLatitude", 2, 5, 10), new i("GPSLongitudeRef", 3, 2), new i("GPSLongitude", 4, 5, 10), new i("GPSAltitudeRef", 5, 1), new i("GPSAltitude", 6, 5), new i("GPSTimeStamp", 7, 5), new i("GPSSpeedRef", 12, 2), new i("GPSTrackRef", 14, 2), new i("GPSImgDirectionRef", 16, 2), new i("GPSDestBearingRef", 23, 2), new i("GPSDestDistanceRef", 25, 2)};
        f13789c = new i[]{new i("SubIFDPointer", 330, 4), new i("ExifIFDPointer", 34665, 4), new i("GPSInfoIFDPointer", 34853, 4), new i("InteroperabilityIFDPointer", 40965, 4)};
        f13790d = new i[][]{iVarArr, iVarArr2, iVarArr3, new i[]{new i("InteroperabilityIndex", 1, 2)}};
        f13791e = new HashSet<>(Arrays.asList("FNumber", "ExposureTime", "GPSTimeStamp"));
        f13792f = new String(new byte[]{1, 2, 3, 0}, StandardCharsets.UTF_8);
    }

    public ExifData(ByteOrder byteOrder, List<Map<String, h>> list) {
        f.g("Malformed attributes list. Number of IFDs mismatch.", list.size() == f13790d.length);
        this.f13794b = byteOrder;
        this.f13793a = list;
    }

    public final Map<String, h> a(int i10) {
        f.c(i10, 0, f13790d.length, p183l7.i.h("Invalid IFD index: ", i10, ". Index should be between [0, EXIF_TAGS.length] "));
        return this.f13793a.get(i10);
    }
}
