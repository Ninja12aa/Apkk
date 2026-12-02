package F3;

import B.AbstractC0025m0;
import H.C0075g;
import H.C0090n0;
import H.C0097r0;
import L.l;
import M1.Q;
import M1.T;
import N2.r;
import O2.AbstractC0206f1;
import O2.AbstractC0216g1;
import O2.X0;
import O3.A;
import U3.p;
import android.util.Base64;
import androidx.lifecycle.V;
import androidx.lifecycle.Y;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.lang.reflect.Array;
import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import java.security.Provider;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.Iterator;
import java.util.List;
import java.util.TreeMap;
import java.util.UUID;
import javax.crypto.Cipher;
import k2.InterfaceC1369a;
import l3.q;
import o4.C1503d;
import org.json.JSONArray;
import r3.k;
import t1.C1704j;
import t1.s;
import t5.AbstractC1729h;
import y4.EnumC1927a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class f implements Y, y4.f, p, InterfaceC1369a, w3.c, k {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ int f993H;

    public /* synthetic */ f(int i6) {
        this.f993H = i6;
    }

    public static B4.b b(byte[][] bArr, int i6) {
        int i7 = i6 * 2;
        int length = bArr[0].length + i7;
        int length2 = bArr.length + i7;
        B4.b bVar = new B4.b(length, length2);
        int[] iArr = bVar.f668Q;
        int length3 = iArr.length;
        for (int i8 = 0; i8 < length3; i8++) {
            iArr[i8] = 0;
        }
        int i9 = (length2 - i6) - 1;
        int i10 = 0;
        while (i10 < bArr.length) {
            byte[] bArr2 = bArr[i10];
            for (int i11 = 0; i11 < bArr[0].length; i11++) {
                if (bArr2[i11] == 1) {
                    bVar.b(i11 + i6, i9);
                }
            }
            i10++;
            i9--;
        }
        return bVar;
    }

    public static byte[][] g(byte[][] bArr) {
        byte[][] bArr2 = (byte[][]) Array.newInstance((Class<?>) Byte.TYPE, bArr[0].length, bArr.length);
        for (int i6 = 0; i6 < bArr.length; i6++) {
            int length = (bArr.length - i6) - 1;
            for (int i7 = 0; i7 < bArr[0].length; i7++) {
                bArr2[i7][length] = bArr[i6][i7];
            }
        }
        return bArr2;
    }

    public static void h() {
        File[] listFiles;
        if (T.w()) {
            return;
        }
        File b6 = AbstractC0216g1.b();
        if (b6 == null) {
            listFiles = new File[0];
        } else {
            listFiles = b6.listFiles(new Q(1));
            if (listFiles == null) {
                listFiles = new File[0];
            }
        }
        ArrayList arrayList = new ArrayList(listFiles.length);
        for (File file : listFiles) {
            arrayList.add(AbstractC0206f1.c(file));
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (((O1.e) next).a()) {
                arrayList2.add(next);
            }
        }
        List v6 = AbstractC1729h.v(arrayList2, new C0097r0(2));
        JSONArray jSONArray = new JSONArray();
        Iterator it2 = X0.a(0, Math.min(v6.size(), 5)).iterator();
        while (true) {
            L5.b bVar = (L5.b) it2;
            if (bVar.f1941Q) {
                jSONArray.put(v6.get(bVar.nextInt()));
            } else {
                AbstractC0216g1.f("crash_reports", jSONArray, new P1.b(1, v6));
                return;
            }
        }
    }

    @Override // androidx.lifecycle.Y
    public V a(Class cls) {
        return new E0.c();
    }

    @Override // r3.k
    public Object c(String str, Provider provider) {
        if (provider == null) {
            return Cipher.getInstance(str);
        }
        return Cipher.getInstance(str, provider);
    }

    @Override // k2.InterfaceC1369a
    public long d() {
        return System.currentTimeMillis();
    }

    public String e(List list) {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            ObjectOutputStream objectOutputStream = new ObjectOutputStream(byteArrayOutputStream);
            objectOutputStream.writeObject(list);
            objectOutputStream.flush();
            return Base64.encodeToString(byteArrayOutputStream.toByteArray(), 0);
        } catch (IOException e5) {
            throw new RuntimeException(e5);
        }
    }

    public synchronized C1704j f() {
        C1704j c1704j;
        try {
            if (C1704j.f12977g == null) {
                G0.c a6 = G0.c.a(s.a());
                G5.i.e("getInstance(applicationContext)", a6);
                C1704j.f12977g = new C1704j(a6, new A(2));
            }
            c1704j = C1704j.f12977g;
            if (c1704j == null) {
                G5.i.i("instance");
                throw null;
            }
        } catch (Throwable th) {
            throw th;
        }
        return c1704j;
    }

    /* JADX WARN: Code restructure failed: missing block: B:130:0x0180, code lost:
    
        r11 = (r11 - r14) - r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x01a8, code lost:
    
        r11 = r11 - r14;
     */
    /* JADX WARN: Removed duplicated region for block: B:169:0x02ef  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x03f3 A[LOOP:13: B:206:0x03f1->B:207:0x03f3, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:211:0x040c  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x0415  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x0496  */
    @Override // y4.f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public B4.b i(String str, EnumC1927a enumC1927a, EnumMap enumMap) {
        boolean z3;
        int i6;
        int i7;
        Charset charset;
        B4.c a6;
        boolean z4;
        String str2;
        char c6;
        char c7;
        boolean z6;
        boolean z7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        boolean z8;
        String str3;
        int i14;
        int i15;
        int i16;
        if (enumC1927a == EnumC1927a.PDF_417) {
            H4.b bVar = H4.b.AUTO;
            y4.b bVar2 = y4.b.PDF417_COMPACT;
            if (enumMap.containsKey(bVar2)) {
                z3 = Boolean.valueOf(enumMap.get(bVar2).toString()).booleanValue();
            } else {
                z3 = false;
            }
            y4.b bVar3 = y4.b.PDF417_COMPACTION;
            if (enumMap.containsKey(bVar3)) {
                bVar = H4.b.valueOf(enumMap.get(bVar3).toString());
            }
            y4.b bVar4 = y4.b.PDF417_DIMENSIONS;
            if (!enumMap.containsKey(bVar4)) {
                y4.b bVar5 = y4.b.MARGIN;
                if (enumMap.containsKey(bVar5)) {
                    i6 = Integer.parseInt(enumMap.get(bVar5).toString());
                } else {
                    i6 = 30;
                }
                y4.b bVar6 = y4.b.ERROR_CORRECTION;
                if (enumMap.containsKey(bVar6)) {
                    i7 = Integer.parseInt(enumMap.get(bVar6).toString());
                } else {
                    i7 = 2;
                }
                y4.b bVar7 = y4.b.CHARACTER_SET;
                if (enumMap.containsKey(bVar7)) {
                    charset = Charset.forName(enumMap.get(bVar7).toString());
                } else {
                    charset = null;
                }
                String str4 = "Error correction level must be between 0 and 8!";
                if (i7 >= 0 && i7 <= 8) {
                    int i17 = 1 << (i7 + 1);
                    Charset charset2 = H4.e.f1432e;
                    StringBuilder sb = new StringBuilder(str.length());
                    if (charset == null) {
                        charset = charset2;
                    } else if (!charset2.equals(charset) && (a6 = B4.c.a(charset.name())) != null) {
                        int b6 = a6.b();
                        if (b6 >= 0 && b6 < 900) {
                            sb.append((char) 927);
                            sb.append((char) b6);
                        } else if (b6 < 810900) {
                            sb.append((char) 926);
                            sb.append((char) ((b6 / 900) - 1));
                            sb.append((char) (b6 % 900));
                        } else if (b6 < 811800) {
                            sb.append((char) 925);
                            sb.append((char) (810900 - b6));
                        } else {
                            throw new Exception("ECI number not in valid range from 0..811799, but was ".concat(String.valueOf(b6)));
                        }
                    }
                    int length = str.length();
                    int i18 = H4.d.f1427a[bVar.ordinal()];
                    if (i18 != 1) {
                        if (i18 != 2) {
                            if (i18 != 3) {
                                int i19 = 0;
                                int i20 = 0;
                                loop0: while (true) {
                                    int i21 = 0;
                                    while (i20 < length) {
                                        int length2 = str.length();
                                        char c8 = '0';
                                        if (i20 < length2) {
                                            int i22 = i20;
                                            char charAt = str.charAt(i20);
                                            int i23 = 0;
                                            while (charAt >= '0' && charAt <= '9' && i22 < length2) {
                                                i23++;
                                                i22++;
                                                if (i22 < length2) {
                                                    charAt = str.charAt(i22);
                                                }
                                            }
                                            i13 = i23;
                                        } else {
                                            i13 = 0;
                                        }
                                        if (i13 >= 13) {
                                            break;
                                        }
                                        int length3 = str.length();
                                        int i24 = i20;
                                        while (true) {
                                            if (i24 < length3) {
                                                str3 = str4;
                                                char charAt2 = str.charAt(i24);
                                                z8 = z3;
                                                int i25 = 0;
                                                while (i25 < 13 && charAt2 >= c8 && charAt2 <= '9' && i24 < length3) {
                                                    i25++;
                                                    i24++;
                                                    if (i24 < length3) {
                                                        charAt2 = str.charAt(i24);
                                                    }
                                                    c8 = '0';
                                                }
                                                if (i25 <= 0) {
                                                    char charAt3 = str.charAt(i24);
                                                    if (charAt3 != '\t' && charAt3 != '\n' && charAt3 != '\r' && (charAt3 < ' ' || charAt3 > '~')) {
                                                        break;
                                                    }
                                                    i24++;
                                                }
                                                z3 = z8;
                                                str4 = str3;
                                                c8 = '0';
                                            } else {
                                                z8 = z3;
                                                str3 = str4;
                                                break;
                                            }
                                        }
                                        if (i14 < 5 && i13 != length) {
                                            CharsetEncoder newEncoder = charset.newEncoder();
                                            int length4 = str.length();
                                            int i26 = i20;
                                            while (i26 < length4) {
                                                char charAt4 = str.charAt(i26);
                                                int i27 = 0;
                                                while (i27 < 13 && charAt4 >= '0') {
                                                    if (charAt4 > '9' || (i16 = i26 + (i27 = i27 + 1)) >= length4) {
                                                        break;
                                                    }
                                                    charAt4 = str.charAt(i16);
                                                }
                                                if (i27 >= 13) {
                                                    break;
                                                }
                                                char charAt5 = str.charAt(i26);
                                                if (newEncoder.canEncode(charAt5)) {
                                                    i26++;
                                                } else {
                                                    throw new Exception("Non-encodable character detected: " + charAt5 + " (Unicode: " + ((int) charAt5) + ')');
                                                }
                                            }
                                            int i28 = i26 - i20;
                                            if (i28 == 0) {
                                                i28 = 1;
                                            }
                                            int i29 = i20 + i28;
                                            byte[] bytes = str.substring(i20, i29).getBytes(charset);
                                            if (bytes.length == 1 && i19 == 0) {
                                                H4.e.a(bytes, 1, 0, sb);
                                            } else {
                                                H4.e.a(bytes, bytes.length, i19, sb);
                                                i19 = 1;
                                                i21 = 0;
                                            }
                                            i20 = i29;
                                        } else {
                                            if (i19 != 0) {
                                                sb.append((char) 900);
                                                i19 = 0;
                                                i15 = 0;
                                            } else {
                                                i15 = i21;
                                            }
                                            i21 = H4.e.c(str, i20, i14, sb, i15);
                                            i20 += i14;
                                        }
                                        z3 = z8;
                                        str4 = str3;
                                    }
                                    z4 = z3;
                                    str2 = str4;
                                    sb.append((char) 902);
                                    H4.e.b(i20, i13, str, sb);
                                    i20 += i13;
                                    i19 = 2;
                                }
                            } else {
                                z4 = z3;
                                str2 = "Error correction level must be between 0 and 8!";
                                sb.append((char) 902);
                                H4.e.b(0, length, str, sb);
                            }
                        } else {
                            z4 = z3;
                            str2 = "Error correction level must be between 0 and 8!";
                            byte[] bytes2 = str.getBytes(charset);
                            H4.e.a(bytes2, bytes2.length, 1, sb);
                        }
                    } else {
                        z4 = z3;
                        str2 = "Error correction level must be between 0 and 8!";
                        H4.e.c(str, 0, length, sb, 0);
                    }
                    String sb2 = sb.toString();
                    int length5 = sb2.length();
                    float f2 = 0.0f;
                    int[] iArr = null;
                    for (int i30 = 2; i30 <= 30; i30++) {
                        int i31 = length5 + 1 + i17;
                        int i32 = i31 / i30;
                        int i33 = i32 + 1;
                        if (i30 * i33 < i31 + i30) {
                            i32 = i33;
                        }
                        if (i32 < 2) {
                            break;
                        }
                        if (i32 <= 30) {
                            float f6 = (((i30 * 17) + 69) * 0.357f) / (i32 * 2.0f);
                            if (iArr == null || Math.abs(f6 - 3.0f) <= Math.abs(f2 - 3.0f)) {
                                f2 = f6;
                                iArr = new int[]{i30, i32};
                            }
                        }
                    }
                    if (iArr == null) {
                        int i34 = length5 + 1 + i17;
                        int i35 = i34 / 2;
                        int i36 = i35 + 1;
                        if (2 * i36 < i34 + 2) {
                            i35 = i36;
                        }
                        if (i35 < 2) {
                            c6 = 0;
                            c7 = 1;
                            iArr = new int[]{2, 2};
                            if (iArr == null) {
                                int i37 = iArr[c6];
                                int i38 = iArr[c7];
                                int i39 = (i37 * i38) - i17;
                                int i40 = i39 > length5 + 1 ? (i39 - length5) - 1 : 0;
                                if (length5 + i17 + 1 <= 929) {
                                    int i41 = length5 + i40 + 1;
                                    StringBuilder sb3 = new StringBuilder(i41);
                                    sb3.append((char) i41);
                                    sb3.append(sb2);
                                    for (int i42 = 0; i42 < i40; i42++) {
                                        sb3.append((char) 900);
                                    }
                                    String sb4 = sb3.toString();
                                    int[][] iArr2 = H4.c.f1426b;
                                    if (i7 >= 0 && i7 <= 8) {
                                        char[] cArr = new char[i17];
                                        int length6 = sb4.length();
                                        for (int i43 = 0; i43 < length6; i43++) {
                                            int i44 = i17 - 1;
                                            int charAt6 = (sb4.charAt(i43) + cArr[i44]) % 929;
                                            while (i44 > 0) {
                                                cArr[i44] = (char) ((cArr[i44 - 1] + (929 - ((iArr2[i7][i44] * charAt6) % 929))) % 929);
                                                i44--;
                                            }
                                            cArr[0] = (char) ((929 - ((charAt6 * iArr2[i7][0]) % 929)) % 929);
                                        }
                                        StringBuilder sb5 = new StringBuilder(i17);
                                        for (int i45 = i17 - 1; i45 >= 0; i45--) {
                                            char c9 = cArr[i45];
                                            if (c9 != 0) {
                                                cArr[i45] = (char) (929 - c9);
                                            }
                                            sb5.append(cArr[i45]);
                                        }
                                        String sb6 = sb5.toString();
                                        H4.a aVar = new H4.a(i38, i37);
                                        String l4 = AbstractC0025m0.l(sb4, sb6);
                                        int[][] iArr3 = H4.c.f1425a;
                                        int i46 = 0;
                                        int i47 = 0;
                                        while (i46 < i38) {
                                            int i48 = i46 % 3;
                                            aVar.f1422b++;
                                            H4.c.a(130728, 17, aVar.a());
                                            if (i48 == 0) {
                                                i10 = (i46 / 3) * 30;
                                                i8 = ((i38 - 1) / 3) + i10;
                                                i11 = i37 - 1;
                                            } else if (i48 == 1) {
                                                i10 = (i46 / 3) * 30;
                                                int i49 = i38 - 1;
                                                i8 = (i7 * 3) + i10 + (i49 % 3);
                                                i11 = i49 / 3;
                                            } else {
                                                int i50 = (i46 / 3) * 30;
                                                i8 = (i37 - 1) + i50;
                                                i9 = (i7 * 3) + i50 + ((i38 - 1) % 3);
                                                H4.c.a(iArr3[i48][i8], 17, aVar.a());
                                                int i51 = i47;
                                                for (i12 = 0; i12 < i37; i12++) {
                                                    H4.c.a(iArr3[i48][l4.charAt(i51)], 17, aVar.a());
                                                    i51++;
                                                }
                                                if (!z4) {
                                                    H4.c.a(260649, 1, aVar.a());
                                                } else {
                                                    H4.c.a(iArr3[i48][i9], 17, aVar.a());
                                                    H4.c.a(260649, 18, aVar.a());
                                                }
                                                i46++;
                                                i47 = i51;
                                            }
                                            i9 = i11 + i10;
                                            H4.c.a(iArr3[i48][i8], 17, aVar.a());
                                            int i512 = i47;
                                            while (i12 < i37) {
                                            }
                                            if (!z4) {
                                            }
                                            i46++;
                                            i47 = i512;
                                        }
                                        byte[][] b7 = aVar.b(1, 4);
                                        if (b7[0].length < b7.length) {
                                            z6 = true;
                                        } else {
                                            z6 = false;
                                        }
                                        if (z6) {
                                            b7 = g(b7);
                                            z7 = true;
                                        } else {
                                            z7 = false;
                                        }
                                        int length7 = 200 / b7[0].length;
                                        int length8 = 200 / b7.length;
                                        if (length7 >= length8) {
                                            length7 = length8;
                                        }
                                        if (length7 > 1) {
                                            byte[][] b8 = aVar.b(length7, length7 << 2);
                                            if (z7) {
                                                b8 = g(b8);
                                            }
                                            return b(b8, i6);
                                        }
                                        return b(b7, i6);
                                    }
                                    throw new IllegalArgumentException(str2);
                                }
                                throw new Exception("Encoded message contains too many code words, message too big (" + str.length() + " bytes)");
                            }
                            throw new Exception("Unable to fit message in columns");
                        }
                    }
                    c6 = 0;
                    c7 = 1;
                    if (iArr == null) {
                    }
                } else {
                    throw new IllegalArgumentException("Error correction level must be between 0 and 8!");
                }
            } else {
                enumMap.get(bVar4).getClass();
                throw new ClassCastException();
            }
        } else {
            throw new IllegalArgumentException("Can only encode PDF_417, but got ".concat(String.valueOf(enumC1927a)));
        }
    }

    @Override // w3.c
    public Object j(q qVar) {
        switch (this.f993H) {
            case 13:
                synchronized (N2.s.class) {
                    byte b6 = (byte) (((byte) 1) | 2);
                    if (b6 == 3) {
                        Object obj = new Object();
                        synchronized (N2.s.class) {
                            try {
                                if (N2.s.f2242a == null) {
                                    N2.s.f2242a = new r(0);
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                        return new Object();
                    }
                    StringBuilder sb = new StringBuilder();
                    if ((b6 & 1) == 0) {
                        sb.append(" enableFirelog");
                    }
                    if ((b6 & 2) == 0) {
                        sb.append(" firelogEventType");
                    }
                    throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
                }
                return new Object();
            default:
                return new u4.b((u4.d) qVar.a(u4.d.class), (C1503d) qVar.a(C1503d.class), (o4.f) qVar.a(o4.f.class));
        }
    }

    @Override // U3.p
    public Object n() {
        return new TreeMap();
    }

    public f() {
        this.f993H = 6;
        new Y.k(0);
        new Y.h();
    }

    public f(C0090n0 c0090n0) {
        this.f993H = 1;
        C0075g c0075g = l.f1742N;
        Class cls = (Class) c0090n0.h(c0075g, null);
        if (cls != null && !cls.equals(B.A.class)) {
            throw new IllegalArgumentException("Invalid target class configuration for " + this + ": " + cls);
        }
        c0090n0.r(c0075g, B.A.class);
        C0075g c0075g2 = l.f1741K;
        if (c0090n0.h(c0075g2, null) == null) {
            c0090n0.r(c0075g2, B.A.class.getCanonicalName() + "-" + UUID.randomUUID());
        }
    }
}
