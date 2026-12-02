package n1;

import B.AbstractC0025m0;
import H.G0;
import M1.A;
import M1.C0142n;
import O3.y;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.util.Log;
import androidx.recyclerview.widget.RecyclerView;
import com.google.crypto.tink.shaded.protobuf.D;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.Provider;
import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumMap;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import o4.C1503d;
import org.json.JSONArray;
import org.json.JSONObject;
import s5.C1678f;
import t5.s;
import y4.EnumC1927a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class h implements D.b, G2.c, y4.f, U3.p, io.sentry.hints.i, w3.c, b3.e, D, r3.k {

    /* renamed from: L, reason: collision with root package name */
    public static h f12125L;

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ int f12126H;

    public /* synthetic */ h(int i6) {
        this.f12126H = i6;
    }

    public static void e(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException unused) {
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:277:0x05e7, code lost:
    
        if (r9 != false) goto L322;
     */
    /* JADX WARN: Removed duplicated region for block: B:380:0x074a  */
    /* JADX WARN: Removed duplicated region for block: B:382:0x0330  */
    /* JADX WARN: Removed duplicated region for block: B:386:0x0281  */
    /* JADX WARN: Removed duplicated region for block: B:457:0x01da  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0155 A[LOOP:1: B:57:0x012a->B:64:0x0155, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0164 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0229  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x031d A[LOOP:3: B:87:0x031b->B:88:0x031d, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x032b  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x033e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final B4.b f(String str, EnumC1927a enumC1927a, EnumMap enumMap) {
        String str2;
        byte[] bytes;
        int length;
        int i6;
        J4.b bVar;
        B4.a aVar;
        y4.b bVar2;
        int i7;
        int i8;
        y4.b bVar3;
        int i9;
        J4.d dVar;
        int i10;
        int i11;
        int e5;
        int i12;
        int i13;
        boolean z3;
        boolean z4;
        boolean z6;
        boolean z7;
        char c6;
        int i14;
        B4.c a6;
        int[] iArr = K4.d.f1689a;
        if (!str.isEmpty()) {
            if (enumC1927a == EnumC1927a.QR_CODE) {
                J4.a aVar2 = J4.a.L;
                y4.b bVar4 = y4.b.ERROR_CORRECTION;
                if (enumMap.containsKey(bVar4)) {
                    aVar2 = J4.a.valueOf(enumMap.get(bVar4).toString());
                }
                y4.b bVar5 = y4.b.MARGIN;
                int parseInt = enumMap.containsKey(bVar5) ? Integer.parseInt(enumMap.get(bVar5).toString()) : 4;
                y4.b bVar6 = y4.b.CHARACTER_SET;
                boolean containsKey = enumMap.containsKey(bVar6);
                if (containsKey) {
                    str2 = enumMap.get(bVar6).toString();
                } else {
                    str2 = "ISO-8859-1";
                }
                if ("Shift_JIS".equals(str2)) {
                    try {
                        bytes = str.getBytes("Shift_JIS");
                        length = bytes.length;
                    } catch (UnsupportedEncodingException unused) {
                    }
                    if (length % 2 == 0) {
                        while (i6 < length) {
                            int i15 = bytes[i6] & 255;
                            i6 = ((i15 >= 129 && i15 <= 159) || (i15 >= 224 && i15 <= 235)) ? i6 + 2 : 0;
                        }
                        bVar = J4.b.KANJI;
                        aVar = new B4.a();
                        int i16 = 8;
                        if (bVar == J4.b.BYTE && containsKey && (a6 = B4.c.a(str2)) != null) {
                            aVar.b(J4.b.ECI.a(), 4);
                            aVar.b(a6.b(), 8);
                        }
                        bVar2 = y4.b.GS1_FORMAT;
                        if (enumMap.containsKey(bVar2) || !Boolean.valueOf(enumMap.get(bVar2).toString()).booleanValue()) {
                            i7 = 4;
                        } else {
                            i7 = 4;
                            aVar.b(J4.b.FNC1_FIRST_POSITION.a(), 4);
                        }
                        aVar.b(bVar.a(), i7);
                        B4.a aVar3 = new B4.a();
                        i8 = K4.c.f1688a[bVar.ordinal()];
                        char c7 = 2;
                        int i17 = 10;
                        if (i8 != 1) {
                            int length2 = str.length();
                            int i18 = 0;
                            while (i18 < length2) {
                                int charAt = str.charAt(i18) - '0';
                                int i19 = i18 + 2;
                                if (i19 < length2) {
                                    aVar3.b(((str.charAt(i18 + 1) - '0') * 10) + (charAt * 100) + (str.charAt(i19) - '0'), i17);
                                    i18 += 3;
                                } else {
                                    i18++;
                                    if (i18 < length2) {
                                        aVar3.b((charAt * 10) + (str.charAt(i18) - '0'), 7);
                                        i18 = i19;
                                    } else {
                                        aVar3.b(charAt, 4);
                                    }
                                }
                                i17 = 10;
                            }
                        } else if (i8 == 2) {
                            int length3 = str.length();
                            int i20 = 0;
                            while (i20 < length3) {
                                char charAt2 = str.charAt(i20);
                                int i21 = charAt2 < '`' ? iArr[charAt2] : -1;
                                if (i21 == -1) {
                                    throw new y4.g();
                                }
                                int i22 = i20 + 1;
                                if (i22 < length3) {
                                    char charAt3 = str.charAt(i22);
                                    int i23 = charAt3 < '`' ? iArr[charAt3] : -1;
                                    if (i23 != -1) {
                                        aVar3.b((i21 * 45) + i23, 11);
                                        i20 += 2;
                                    } else {
                                        throw new y4.g();
                                    }
                                } else {
                                    aVar3.b(i21, 6);
                                    i20 = i22;
                                }
                            }
                        } else if (i8 == 3) {
                            try {
                                for (byte b6 : str.getBytes(str2)) {
                                    aVar3.b(b6, 8);
                                }
                            } catch (UnsupportedEncodingException e6) {
                                throw new Exception(e6);
                            }
                        } else if (i8 == 4) {
                            try {
                                byte[] bytes2 = str.getBytes("Shift_JIS");
                                int length4 = bytes2.length;
                                for (int i24 = 0; i24 < length4; i24 += 2) {
                                    int i25 = ((bytes2[i24] & 255) << 8) | (bytes2[i24 + 1] & 255);
                                    int i26 = 33088;
                                    if (i25 < 33088 || i25 > 40956) {
                                        if (i25 < 57408 || i25 > 60351) {
                                            i14 = -1;
                                            if (i14 == -1) {
                                                aVar3.b(((i14 >> 8) * 192) + (i14 & 255), 13);
                                            } else {
                                                throw new Exception("Invalid byte sequence");
                                            }
                                        } else {
                                            i26 = 49472;
                                        }
                                    }
                                    i14 = i25 - i26;
                                    if (i14 == -1) {
                                    }
                                }
                            } catch (UnsupportedEncodingException e7) {
                                throw new Exception(e7);
                            }
                        } else {
                            throw new Exception("Invalid mode: ".concat(String.valueOf(bVar)));
                        }
                        bVar3 = y4.b.QR_VERSION;
                        if (!enumMap.containsKey(bVar3)) {
                            dVar = J4.d.a(Integer.parseInt(enumMap.get(bVar3).toString()));
                            int b7 = bVar.b(dVar) + aVar.f664L + aVar3.f664L;
                            int i27 = dVar.f1589c;
                            D3.b bVar7 = dVar.f1588b[aVar2.ordinal()];
                            int i28 = bVar7.f747a;
                            int i29 = 0;
                            for (J4.c cVar : (J4.c[]) bVar7.f748b) {
                                i29 += cVar.f1584b;
                            }
                            if (!(i27 - (i29 * i28) >= (b7 + 7) / 8)) {
                                throw new Exception("Data too big for requested version");
                            }
                            i9 = 8;
                        } else {
                            int b8 = bVar.b(J4.d.a(1)) + aVar.f664L + aVar3.f664L;
                            int i30 = 1;
                            while (i30 <= 40) {
                                J4.d a7 = J4.d.a(i30);
                                int i31 = a7.f1589c;
                                D3.b bVar8 = a7.f1588b[aVar2.ordinal()];
                                int i32 = bVar8.f747a;
                                char c8 = c7;
                                i9 = i16;
                                int i33 = 0;
                                for (J4.c cVar2 : (J4.c[]) bVar8.f748b) {
                                    i33 += cVar2.f1584b;
                                }
                                if (i31 - (i33 * i32) >= (b8 + 7) / 8) {
                                    int b9 = bVar.b(a7) + aVar.f664L + aVar3.f664L;
                                    int i34 = 1;
                                    while (i34 <= 40) {
                                        J4.d a8 = J4.d.a(i34);
                                        int i35 = a8.f1589c;
                                        D3.b bVar9 = a8.f1588b[aVar2.ordinal()];
                                        int i36 = bVar9.f747a;
                                        int i37 = 0;
                                        for (J4.c cVar3 : (J4.c[]) bVar9.f748b) {
                                            i37 += cVar3.f1584b;
                                        }
                                        if (i35 - (i37 * i36) >= (b9 + 7) / 8) {
                                            dVar = a8;
                                        } else {
                                            i34++;
                                            i9 = 8;
                                        }
                                    }
                                    throw new Exception("Data too big");
                                }
                                i30++;
                                c7 = c8;
                                i16 = 8;
                            }
                            throw new Exception("Data too big");
                        }
                        int i38 = dVar.f1589c;
                        B4.a aVar4 = new B4.a();
                        i10 = aVar.f664L;
                        aVar4.c(i10);
                        for (i11 = 0; i11 < i10; i11++) {
                            aVar4.a(aVar.d(i11));
                        }
                        e5 = bVar != J4.b.BYTE ? aVar3.e() : str.length();
                        int b10 = bVar.b(dVar);
                        i12 = 1 << b10;
                        if (e5 >= i12) {
                            aVar4.b(e5, b10);
                            int i39 = aVar3.f664L;
                            aVar4.c(aVar4.f664L + i39);
                            for (int i40 = 0; i40 < i39; i40++) {
                                aVar4.a(aVar3.d(i40));
                            }
                            D3.b bVar10 = dVar.f1588b[aVar2.ordinal()];
                            int i41 = bVar10.f747a;
                            J4.c[] cVarArr = (J4.c[]) bVar10.f748b;
                            int i42 = 0;
                            for (J4.c cVar4 : cVarArr) {
                                i42 += cVar4.f1584b;
                            }
                            int i43 = i38 - (i42 * i41);
                            int i44 = i43 << 3;
                            if (aVar4.f664L <= i44) {
                                for (int i45 = 0; i45 < 4 && aVar4.f664L < i44; i45++) {
                                    aVar4.a(false);
                                }
                                boolean z8 = false;
                                int i46 = aVar4.f664L & 7;
                                if (i46 > 0) {
                                    for (int i47 = i9; i46 < i47; i47 = 8) {
                                        aVar4.a(z8);
                                        i46++;
                                        z8 = false;
                                    }
                                }
                                int e8 = i43 - aVar4.e();
                                for (int i48 = 0; i48 < e8; i48++) {
                                    aVar4.b((i48 & 1) == 0 ? 236 : 17, 8);
                                }
                                if (aVar4.f664L == i44) {
                                    int i49 = 0;
                                    for (J4.c cVar5 : cVarArr) {
                                        i49 += cVar5.f1584b;
                                    }
                                    if (aVar4.e() == i43) {
                                        ArrayList arrayList = new ArrayList(i49);
                                        int i50 = 0;
                                        int i51 = 0;
                                        int i52 = 0;
                                        int i53 = 0;
                                        while (i50 < i49) {
                                            int[] iArr2 = new int[1];
                                            int[] iArr3 = new int[1];
                                            if (i50 < i49) {
                                                int i54 = i38 % i49;
                                                int i55 = i49 - i54;
                                                int i56 = i38 / i49;
                                                int i57 = i43 / i49;
                                                int i58 = i57 + 1;
                                                int i59 = parseInt;
                                                int i60 = i56 - i57;
                                                int i61 = (i56 + 1) - i58;
                                                if (i60 != i61) {
                                                    throw new Exception("EC bytes mismatch");
                                                }
                                                if (i49 != i55 + i54) {
                                                    throw new Exception("RS blocks mismatch");
                                                }
                                                if (i38 == ((i58 + i61) * i54) + ((i57 + i60) * i55)) {
                                                    if (i50 < i55) {
                                                        c6 = 0;
                                                        iArr2[0] = i57;
                                                        iArr3[0] = i60;
                                                    } else {
                                                        c6 = 0;
                                                        iArr2[0] = i58;
                                                        iArr3[0] = i61;
                                                    }
                                                    int i62 = iArr2[c6];
                                                    byte[] bArr = new byte[i62];
                                                    int i63 = i51 << 3;
                                                    int i64 = 0;
                                                    while (i64 < i62) {
                                                        int i65 = i50;
                                                        int i66 = i49;
                                                        int i67 = i64;
                                                        int i68 = i63;
                                                        int i69 = 0;
                                                        for (int i70 = 0; i70 < 8; i70++) {
                                                            if (aVar4.d(i68)) {
                                                                i69 |= 1 << (7 - i70);
                                                            }
                                                            i68++;
                                                        }
                                                        bArr[i67] = (byte) i69;
                                                        i64 = i67 + 1;
                                                        i63 = i68;
                                                        i50 = i65;
                                                        i49 = i66;
                                                    }
                                                    int i71 = i50;
                                                    int i72 = i49;
                                                    int i73 = iArr3[0];
                                                    int[] iArr4 = new int[i62 + i73];
                                                    for (int i74 = 0; i74 < i62; i74++) {
                                                        iArr4[i74] = bArr[i74] & 255;
                                                    }
                                                    new io.sentry.internal.debugmeta.b(C4.a.f718k).y(iArr4, i73);
                                                    byte[] bArr2 = new byte[i73];
                                                    for (int i75 = 0; i75 < i73; i75++) {
                                                        bArr2[i75] = (byte) iArr4[i62 + i75];
                                                    }
                                                    arrayList.add(new K4.a(bArr, bArr2));
                                                    i52 = Math.max(i52, i62);
                                                    i53 = Math.max(i53, i73);
                                                    i51 += iArr2[0];
                                                    i50 = i71 + 1;
                                                    i49 = i72;
                                                    parseInt = i59;
                                                } else {
                                                    throw new Exception("Total bytes mismatch");
                                                }
                                            } else {
                                                throw new Exception("Block ID too large");
                                            }
                                        }
                                        int i76 = parseInt;
                                        if (i43 == i51) {
                                            B4.a aVar5 = new B4.a();
                                            for (int i77 = 0; i77 < i52; i77++) {
                                                Iterator it = arrayList.iterator();
                                                while (it.hasNext()) {
                                                    byte[] bArr3 = ((K4.a) it.next()).f1682a;
                                                    if (i77 < bArr3.length) {
                                                        aVar5.b(bArr3[i77], 8);
                                                    }
                                                }
                                            }
                                            for (int i78 = 0; i78 < i53; i78++) {
                                                Iterator it2 = arrayList.iterator();
                                                while (it2.hasNext()) {
                                                    byte[] bArr4 = ((K4.a) it2.next()).f1683b;
                                                    if (i78 < bArr4.length) {
                                                        aVar5.b(bArr4[i78], 8);
                                                    }
                                                }
                                            }
                                            if (i38 == aVar5.e()) {
                                                int i79 = (dVar.f1587a * 4) + 17;
                                                K4.b bVar11 = new K4.b(i79, i79);
                                                int i80 = bVar11.f1686M;
                                                int i81 = bVar11.f1685L;
                                                int i82 = Integer.MAX_VALUE;
                                                int i83 = 0;
                                                int i84 = -1;
                                                while (i83 < 8) {
                                                    K4.d.b(aVar5, aVar2, dVar, i83, bVar11);
                                                    int a9 = K4.d.a(bVar11, false) + K4.d.a(bVar11, true);
                                                    byte[][] bArr5 = (byte[][]) bVar11.f1687Q;
                                                    int i85 = 0;
                                                    int i86 = 0;
                                                    while (i85 < i80 - 1) {
                                                        byte[] bArr6 = bArr5[i85];
                                                        int i87 = i86;
                                                        int i88 = 0;
                                                        while (i88 < i81 - 1) {
                                                            byte b11 = bArr6[i88];
                                                            int i89 = i88 + 1;
                                                            int i90 = i85;
                                                            if (b11 == bArr6[i89]) {
                                                                byte[] bArr7 = bArr5[i90 + 1];
                                                                if (b11 == bArr7[i88] && b11 == bArr7[i89]) {
                                                                    i87++;
                                                                }
                                                            }
                                                            i88 = i89;
                                                            i85 = i90;
                                                        }
                                                        i85++;
                                                        i86 = i87;
                                                    }
                                                    int i91 = (i86 * 3) + a9;
                                                    int i92 = 0;
                                                    int i93 = 0;
                                                    while (i92 < i80) {
                                                        int i94 = i93;
                                                        int i95 = 0;
                                                        while (i95 < i81) {
                                                            byte[] bArr8 = bArr5[i92];
                                                            int i96 = i95 + 6;
                                                            int i97 = i83;
                                                            if (i96 < i81) {
                                                                i13 = i91;
                                                                byte b12 = 1;
                                                                if (bArr8[i95] == 1 && bArr8[i95 + 1] == 0 && bArr8[i95 + 2] == 1 && bArr8[i95 + 3] == 1 && bArr8[i95 + 4] == 1 && bArr8[i95 + 5] == 0 && bArr8[i96] == 1) {
                                                                    int max = Math.max(i95 - 4, 0);
                                                                    int min = Math.min(i95, bArr8.length);
                                                                    while (true) {
                                                                        if (max >= min) {
                                                                            z6 = true;
                                                                            break;
                                                                        }
                                                                        int i98 = max;
                                                                        if (bArr8[i98] == b12) {
                                                                            z6 = false;
                                                                            break;
                                                                        }
                                                                        max = i98 + 1;
                                                                        b12 = 1;
                                                                    }
                                                                    if (!z6) {
                                                                        int max2 = Math.max(i95 + 7, 0);
                                                                        int min2 = Math.min(i95 + 11, bArr8.length);
                                                                        while (true) {
                                                                            if (max2 >= min2) {
                                                                                z7 = true;
                                                                                break;
                                                                            }
                                                                            int i99 = max2;
                                                                            if (bArr8[max2] == 1) {
                                                                                z7 = false;
                                                                                break;
                                                                            }
                                                                            max2 = i99 + 1;
                                                                        }
                                                                    }
                                                                    i94++;
                                                                }
                                                            } else {
                                                                i13 = i91;
                                                            }
                                                            int i100 = i92 + 6;
                                                            if (i100 < i80) {
                                                                byte b13 = 1;
                                                                if (bArr5[i92][i95] == 1 && bArr5[i92 + 1][i95] == 0 && bArr5[i92 + 2][i95] == 1 && bArr5[i92 + 3][i95] == 1 && bArr5[i92 + 4][i95] == 1 && bArr5[i92 + 5][i95] == 0 && bArr5[i100][i95] == 1) {
                                                                    int max3 = Math.max(i92 - 4, 0);
                                                                    int min3 = Math.min(i92, bArr5.length);
                                                                    while (true) {
                                                                        if (max3 >= min3) {
                                                                            z3 = true;
                                                                            break;
                                                                        }
                                                                        if (bArr5[max3][i95] == b13) {
                                                                            z3 = false;
                                                                            break;
                                                                        }
                                                                        max3++;
                                                                        b13 = 1;
                                                                    }
                                                                    if (!z3) {
                                                                        int max4 = Math.max(i92 + 7, 0);
                                                                        int min4 = Math.min(i92 + 11, bArr5.length);
                                                                        while (true) {
                                                                            if (max4 >= min4) {
                                                                                z4 = true;
                                                                                break;
                                                                            }
                                                                            if (bArr5[max4][i95] == 1) {
                                                                                z4 = false;
                                                                                break;
                                                                            }
                                                                            max4++;
                                                                        }
                                                                        if (!z4) {
                                                                        }
                                                                    }
                                                                    i94++;
                                                                }
                                                            }
                                                            i95++;
                                                            i91 = i13;
                                                            i83 = i97;
                                                        }
                                                        i92++;
                                                        i93 = i94;
                                                    }
                                                    int i101 = i83;
                                                    int i102 = (i93 * 40) + i91;
                                                    int i103 = 0;
                                                    for (int i104 = 0; i104 < i80; i104++) {
                                                        byte[] bArr9 = bArr5[i104];
                                                        for (int i105 = 0; i105 < i81; i105++) {
                                                            if (bArr9[i105] == 1) {
                                                                i103++;
                                                            }
                                                        }
                                                    }
                                                    int i106 = i80 * i81;
                                                    int abs = (((Math.abs((i103 << 1) - i106) * 10) / i106) * 10) + i102;
                                                    if (abs < i82) {
                                                        i82 = abs;
                                                        i84 = i101;
                                                    }
                                                    i83 = i101 + 1;
                                                }
                                                K4.d.b(aVar5, aVar2, dVar, i84, bVar11);
                                                int i107 = i76 << 1;
                                                int i108 = i81 + i107;
                                                int i109 = i107 + i80;
                                                int max5 = Math.max(200, i108);
                                                int max6 = Math.max(200, i109);
                                                int min5 = Math.min(max5 / i108, max6 / i109);
                                                int i110 = (max5 - (i81 * min5)) / 2;
                                                int i111 = (max6 - (i80 * min5)) / 2;
                                                B4.b bVar12 = new B4.b(max5, max6);
                                                int i112 = 0;
                                                while (i112 < i80) {
                                                    int i113 = i110;
                                                    int i114 = 0;
                                                    while (i114 < i81) {
                                                        if (bVar11.c(i114, i112) == 1) {
                                                            bVar12.c(i113, i111, min5, min5);
                                                        }
                                                        i114++;
                                                        i113 += min5;
                                                    }
                                                    i112++;
                                                    i111 += min5;
                                                }
                                                return bVar12;
                                            }
                                            StringBuilder p6 = AbstractC0025m0.p("Interleaving error: ", i38, " and ");
                                            p6.append(aVar5.e());
                                            p6.append(" differ.");
                                            throw new Exception(p6.toString());
                                        }
                                        throw new Exception("Data bytes does not match offset");
                                    }
                                    throw new Exception("Number of bits and data bytes does not match");
                                }
                                throw new Exception("Bits size does not equal capacity");
                            }
                            throw new Exception("data bits cannot fit in the QR Code" + aVar4.f664L + " > " + i44);
                        }
                        StringBuilder sb = new StringBuilder();
                        sb.append(e5);
                        sb.append(" is bigger than ");
                        sb.append(i12 - 1);
                        throw new Exception(sb.toString());
                    }
                }
                int i115 = 0;
                boolean z9 = false;
                boolean z10 = false;
                while (true) {
                    if (i115 < str.length()) {
                        char charAt4 = str.charAt(i115);
                        if (charAt4 < '0' || charAt4 > '9') {
                            if ((charAt4 < '`' ? iArr[charAt4] : -1) == -1) {
                                bVar = J4.b.BYTE;
                                break;
                            }
                            z9 = true;
                        } else {
                            z10 = true;
                        }
                        i115++;
                    } else if (z9) {
                        bVar = J4.b.ALPHANUMERIC;
                    } else if (z10) {
                        bVar = J4.b.NUMERIC;
                    } else {
                        bVar = J4.b.BYTE;
                    }
                }
                aVar = new B4.a();
                int i162 = 8;
                if (bVar == J4.b.BYTE) {
                    aVar.b(J4.b.ECI.a(), 4);
                    aVar.b(a6.b(), 8);
                }
                bVar2 = y4.b.GS1_FORMAT;
                if (enumMap.containsKey(bVar2)) {
                }
                i7 = 4;
                aVar.b(bVar.a(), i7);
                B4.a aVar32 = new B4.a();
                i8 = K4.c.f1688a[bVar.ordinal()];
                char c72 = 2;
                int i172 = 10;
                if (i8 != 1) {
                }
                bVar3 = y4.b.QR_VERSION;
                if (!enumMap.containsKey(bVar3)) {
                }
                int i382 = dVar.f1589c;
                B4.a aVar42 = new B4.a();
                i10 = aVar.f664L;
                aVar42.c(i10);
                while (i11 < i10) {
                }
                if (bVar != J4.b.BYTE) {
                }
                int b102 = bVar.b(dVar);
                i12 = 1 << b102;
                if (e5 >= i12) {
                }
            } else {
                throw new IllegalArgumentException("Can only encode QR_CODE, but got ".concat(String.valueOf(enumC1927a)));
            }
        } else {
            throw new IllegalArgumentException("Found empty contents");
        }
    }

    public static V0.a g(Context context, String[] strArr, String str, y yVar) {
        String[] p6 = p(context);
        int length = p6.length;
        int i6 = 0;
        while (true) {
            ZipFile zipFile = null;
            if (i6 >= length) {
                return null;
            }
            String str2 = p6[i6];
            int i7 = 0;
            while (true) {
                int i8 = i7 + 1;
                if (i7 >= 5) {
                    break;
                }
                try {
                    zipFile = new ZipFile(new File(str2), 1);
                    break;
                } catch (IOException unused) {
                    i7 = i8;
                }
            }
            if (zipFile != null) {
                int i9 = 0;
                while (true) {
                    int i10 = i9 + 1;
                    if (i9 < 5) {
                        for (String str3 : strArr) {
                            StringBuilder sb = new StringBuilder("lib");
                            char c6 = File.separatorChar;
                            sb.append(c6);
                            sb.append(str3);
                            sb.append(c6);
                            sb.append(str);
                            String sb2 = sb.toString();
                            yVar.z("Looking for %s in APK %s...", sb2, str2);
                            ZipEntry entry = zipFile.getEntry(sb2);
                            if (entry != null) {
                                V0.a aVar = new V0.a(4, false);
                                aVar.f4558L = zipFile;
                                aVar.f4559M = entry;
                                return aVar;
                            }
                        }
                        i9 = i10;
                    } else {
                        try {
                            zipFile.close();
                            break;
                        } catch (IOException unused2) {
                        }
                    }
                }
            }
            i6++;
        }
    }

    public static C0142n k() {
        return new C0142n(null, s.b(new C1678f(2, null), new C1678f(4, null), new C1678f(9, null), new C1678f(17, null), new C1678f(341, null)), s.b(new C1678f(102, null), new C1678f(190, null), new C1678f(412, null)), null, null, null);
    }

    public static String[] m(Context context, String str) {
        StringBuilder sb = new StringBuilder("lib");
        char c6 = File.separatorChar;
        sb.append(c6);
        sb.append("([^\\");
        sb.append(c6);
        sb.append("]*)");
        sb.append(c6);
        sb.append(str);
        Pattern compile = Pattern.compile(sb.toString());
        HashSet hashSet = new HashSet();
        for (String str2 : p(context)) {
            try {
                Enumeration<? extends ZipEntry> entries = new ZipFile(new File(str2), 1).entries();
                while (entries.hasMoreElements()) {
                    Matcher matcher = compile.matcher(entries.nextElement().getName());
                    if (matcher.matches()) {
                        hashSet.add(matcher.group(1));
                    }
                }
            } catch (IOException unused) {
            }
        }
        return (String[]) hashSet.toArray(new String[hashSet.size()]);
    }

    public static HashMap o(JSONObject jSONObject) {
        int optInt;
        HashSet hashSet;
        JSONArray optJSONArray = jSONObject.optJSONArray("items");
        if (optJSONArray == null || optJSONArray.length() == 0) {
            return null;
        }
        HashMap hashMap = new HashMap();
        int length = optJSONArray.length();
        for (int i6 = 0; i6 < length; i6++) {
            JSONObject optJSONObject = optJSONArray.optJSONObject(i6);
            if (optJSONObject != null && (optInt = optJSONObject.optInt("code")) != 0) {
                JSONArray optJSONArray2 = optJSONObject.optJSONArray("subcodes");
                if (optJSONArray2 != null && optJSONArray2.length() > 0) {
                    hashSet = new HashSet();
                    int length2 = optJSONArray2.length();
                    for (int i7 = 0; i7 < length2; i7++) {
                        int optInt2 = optJSONArray2.optInt(i7);
                        if (optInt2 != 0) {
                            hashSet.add(Integer.valueOf(optInt2));
                        }
                    }
                } else {
                    hashSet = null;
                }
                hashMap.put(Integer.valueOf(optInt), hashSet);
            }
        }
        return hashMap;
    }

    public static String[] p(Context context) {
        ApplicationInfo applicationInfo = context.getApplicationInfo();
        String[] strArr = applicationInfo.splitSourceDirs;
        if (strArr != null && strArr.length != 0) {
            String[] strArr2 = new String[strArr.length + 1];
            strArr2[0] = applicationInfo.sourceDir;
            System.arraycopy(strArr, 0, strArr2, 1, strArr.length);
            return strArr2;
        }
        return new String[]{applicationInfo.sourceDir};
    }

    @Override // b3.e
    public void P(Exception exc) {
        Log.e("OptionalModuleUtils", "Failed to request modules install request", exc);
    }

    @Override // G2.c
    public int a(Context context, String str, boolean z3) {
        return G2.f.d(context, str, z3);
    }

    @Override // D.b
    public boolean b(G0 g02) {
        return false;
    }

    @Override // r3.k
    public Object c(String str, Provider provider) {
        if (provider == null) {
            return MessageDigest.getInstance(str);
        }
        return MessageDigest.getInstance(str, provider);
    }

    @Override // G2.c
    public int d(Context context, String str) {
        return G2.f.a(context, str);
    }

    public synchronized C0142n h() {
        C0142n c0142n;
        try {
            if (C0142n.f2084e == null) {
                C0142n.f2084e = k();
            }
            c0142n = C0142n.f2084e;
            G5.i.d("null cannot be cast to non-null type com.facebook.internal.FacebookRequestErrorClassification", c0142n);
        } catch (Throwable th) {
            throw th;
        }
        return c0142n;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00ef  */
    @Override // y4.f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public B4.b i(String str, EnumC1927a enumC1927a, EnumMap enumMap) {
        int i6;
        int i7;
        boolean z3;
        int i8;
        int i9;
        int i10;
        char c6;
        int i11;
        B4.a c7;
        int i12;
        B4.a aVar;
        boolean z4;
        int i13;
        B4.a b6;
        int i14;
        int i15;
        int i16;
        byte b7;
        int i17;
        boolean z6;
        switch (this.f12126H) {
            case 4:
                return f(str, enumC1927a, enumMap);
            default:
                Charset charset = StandardCharsets.ISO_8859_1;
                y4.b bVar = y4.b.CHARACTER_SET;
                if (enumMap.containsKey(bVar)) {
                    charset = Charset.forName(enumMap.get(bVar).toString());
                }
                y4.b bVar2 = y4.b.ERROR_CORRECTION;
                if (enumMap.containsKey(bVar2)) {
                    i6 = Integer.parseInt(enumMap.get(bVar2).toString());
                } else {
                    i6 = 33;
                }
                y4.b bVar3 = y4.b.AZTEC_LAYERS;
                if (enumMap.containsKey(bVar3)) {
                    i7 = Integer.parseInt(enumMap.get(bVar3).toString());
                } else {
                    i7 = 0;
                }
                if (enumC1927a == EnumC1927a.AZTEC) {
                    byte[] bytes = str.getBytes(charset);
                    List<A4.f> singletonList = Collections.singletonList(A4.f.f52e);
                    int i18 = 0;
                    while (true) {
                        int i19 = 4;
                        boolean z7 = true;
                        int i20 = 2;
                        char c8 = '\n';
                        int i21 = 3;
                        int i22 = 32;
                        if (i18 < bytes.length) {
                            int i23 = i18 + 1;
                            if (i23 < bytes.length) {
                                b7 = bytes[i23];
                            } else {
                                b7 = 0;
                            }
                            byte b8 = bytes[i18];
                            if (b8 != 13) {
                                if (b8 != 44) {
                                    if (b8 != 46) {
                                        if (b8 == 58 && b7 == 32) {
                                            i17 = 5;
                                            if (i17 <= 0) {
                                                LinkedList linkedList = new LinkedList();
                                                for (A4.f fVar : singletonList) {
                                                    A4.f b9 = fVar.b(i18);
                                                    linkedList.add(b9.d(4, i17));
                                                    if (fVar.f53a != 4) {
                                                        linkedList.add(b9.e(4, i17));
                                                    }
                                                    if (i17 == 3 || i17 == 4) {
                                                        linkedList.add(b9.d(2, 16 - i17).d(2, 1));
                                                    }
                                                    if (fVar.f55c > 0) {
                                                        linkedList.add(fVar.a(i18).a(i23));
                                                    }
                                                }
                                                singletonList = A4.d.a(linkedList);
                                                i18 = i23;
                                            } else {
                                                LinkedList linkedList2 = new LinkedList();
                                                for (A4.f fVar2 : singletonList) {
                                                    char c9 = (char) (bytes[i18] & 255);
                                                    int[][] iArr = A4.d.f48c;
                                                    int i24 = fVar2.f53a;
                                                    if (iArr[i24][c9] > 0) {
                                                        z6 = z7;
                                                    } else {
                                                        z6 = false;
                                                    }
                                                    int i25 = 0;
                                                    A4.f fVar3 = null;
                                                    while (i25 <= i19) {
                                                        boolean z8 = z7;
                                                        int i26 = iArr[i25][c9];
                                                        if (i26 > 0) {
                                                            if (fVar3 == null) {
                                                                fVar3 = fVar2.b(i18);
                                                            }
                                                            A4.f fVar4 = fVar3;
                                                            if (!z6 || i25 == i24 || i25 == i20) {
                                                                linkedList2.add(fVar4.d(i25, i26));
                                                            }
                                                            if (!z6 && A4.d.f49d[i24][i25] >= 0) {
                                                                linkedList2.add(fVar4.e(i25, i26));
                                                            }
                                                            fVar3 = fVar4;
                                                        }
                                                        i25++;
                                                        z7 = z8;
                                                        i19 = 4;
                                                        i20 = 2;
                                                    }
                                                    boolean z9 = z7;
                                                    if (fVar2.f55c > 0 || iArr[i24][c9] == 0) {
                                                        linkedList2.add(fVar2.a(i18));
                                                    }
                                                    z7 = z9;
                                                    i19 = 4;
                                                    i20 = 2;
                                                }
                                                singletonList = A4.d.a(linkedList2);
                                            }
                                            i18++;
                                        }
                                        i17 = 0;
                                        if (i17 <= 0) {
                                        }
                                        i18++;
                                    } else {
                                        if (b7 == 32) {
                                            i17 = 3;
                                            if (i17 <= 0) {
                                            }
                                            i18++;
                                        }
                                        i17 = 0;
                                        if (i17 <= 0) {
                                        }
                                        i18++;
                                    }
                                } else {
                                    if (b7 == 32) {
                                        i17 = 4;
                                        if (i17 <= 0) {
                                        }
                                        i18++;
                                    }
                                    i17 = 0;
                                    if (i17 <= 0) {
                                    }
                                    i18++;
                                }
                            } else {
                                if (b7 == 10) {
                                    i17 = 2;
                                    if (i17 <= 0) {
                                    }
                                    i18++;
                                }
                                i17 = 0;
                                if (i17 <= 0) {
                                }
                                i18++;
                            }
                        } else {
                            A4.f fVar5 = (A4.f) Collections.min(singletonList, new A4.c(0));
                            fVar5.getClass();
                            LinkedList linkedList3 = new LinkedList();
                            for (A4.g gVar = fVar5.b(bytes.length).f54b; gVar != null; gVar = gVar.f58a) {
                                linkedList3.addFirst(gVar);
                            }
                            B4.a aVar2 = new B4.a();
                            Iterator it = linkedList3.iterator();
                            while (it.hasNext()) {
                                ((A4.g) it.next()).a(aVar2, bytes);
                            }
                            int i27 = aVar2.f664L;
                            int i28 = 11;
                            int i29 = ((i6 * i27) / 100) + 11;
                            int i30 = i27 + i29;
                            int[] iArr2 = A4.b.f44a;
                            if (i7 != 0) {
                                if (i7 < 0) {
                                    z4 = true;
                                } else {
                                    z4 = false;
                                }
                                i13 = Math.abs(i7);
                                if (z4) {
                                    i22 = 4;
                                }
                                if (i13 <= i22) {
                                    if (z4) {
                                        i16 = 88;
                                    } else {
                                        i16 = 112;
                                    }
                                    i10 = (i16 + (i13 << 4)) * i13;
                                    i12 = iArr2[i13];
                                    int i31 = i10 - (i10 % i12);
                                    aVar = A4.b.c(aVar2, i12);
                                    int i32 = aVar.f664L;
                                    if (i29 + i32 <= i31) {
                                        if (z4 && i32 > (i12 << 6)) {
                                            throw new IllegalArgumentException("Data to large for user specified layer");
                                        }
                                    } else {
                                        throw new IllegalArgumentException("Data to large for user specified layer");
                                    }
                                } else {
                                    throw new IllegalArgumentException(AbstractC0025m0.k("Illegal value ", i7, " for layers"));
                                }
                            } else {
                                int i33 = 0;
                                int i34 = 0;
                                B4.a aVar3 = null;
                                while (i33 <= i22) {
                                    if (i33 <= i21) {
                                        z3 = true;
                                    } else {
                                        z3 = false;
                                    }
                                    if (z3) {
                                        i8 = i33 + 1;
                                    } else {
                                        i8 = i33;
                                    }
                                    if (z3) {
                                        i9 = 88;
                                    } else {
                                        i9 = 112;
                                    }
                                    i10 = (i9 + (i8 << 4)) * i8;
                                    if (i30 <= i10) {
                                        if (aVar3 != null && i34 == iArr2[i8]) {
                                            i11 = i34;
                                            c7 = aVar3;
                                        } else {
                                            i11 = iArr2[i8];
                                            c7 = A4.b.c(aVar2, i11);
                                        }
                                        int i35 = i10 - (i10 % i11);
                                        if ((z3 && c7.f664L > (i11 << 6)) || c7.f664L + i29 > i35) {
                                            aVar3 = c7;
                                            i34 = i11;
                                            c6 = c8;
                                        } else {
                                            i12 = i11;
                                            aVar = c7;
                                            z4 = z3;
                                            i13 = i8;
                                        }
                                    } else {
                                        c6 = c8;
                                    }
                                    i33++;
                                    c8 = c6;
                                    i21 = 3;
                                    i22 = 32;
                                }
                                throw new IllegalArgumentException("Data too large for an Aztec code");
                            }
                            B4.a b10 = A4.b.b(aVar, i10, i12);
                            int i36 = aVar.f664L / i12;
                            B4.a aVar4 = new B4.a();
                            if (z4) {
                                aVar4.b(i13 - 1, 2);
                                aVar4.b(i36 - 1, 6);
                                b6 = A4.b.b(aVar4, 28, 4);
                            } else {
                                aVar4.b(i13 - 1, 5);
                                aVar4.b(i36 - 1, 11);
                                b6 = A4.b.b(aVar4, 40, 4);
                            }
                            if (!z4) {
                                i28 = 14;
                            }
                            int i37 = i28 + (i13 << 2);
                            int[] iArr3 = new int[i37];
                            if (z4) {
                                for (int i38 = 0; i38 < i37; i38++) {
                                    iArr3[i38] = i38;
                                }
                                i14 = i37;
                            } else {
                                int i39 = i37 / 2;
                                i14 = (((i39 - 1) / 15) * 2) + i37 + 1;
                                int i40 = i14 / 2;
                                for (int i41 = 0; i41 < i39; i41++) {
                                    iArr3[(i39 - i41) - 1] = (i40 - r11) - 1;
                                    iArr3[i39 + i41] = (i41 / 15) + i41 + i40 + 1;
                                }
                            }
                            B4.b bVar4 = new B4.b(i14, i14);
                            int i42 = 0;
                            for (int i43 = 0; i43 < i13; i43++) {
                                int i44 = (i13 - i43) << 2;
                                if (z4) {
                                    i15 = 9;
                                } else {
                                    i15 = 12;
                                }
                                int i45 = i44 + i15;
                                for (int i46 = 0; i46 < i45; i46++) {
                                    int i47 = i46 << 1;
                                    for (int i48 = 0; i48 < 2; i48++) {
                                        if (b10.d(i42 + i47 + i48)) {
                                            int i49 = i43 << 1;
                                            bVar4.b(iArr3[i49 + i48], iArr3[i49 + i46]);
                                        }
                                        if (b10.d((i45 << 1) + i42 + i47 + i48)) {
                                            int i50 = i43 << 1;
                                            bVar4.b(iArr3[i50 + i46], iArr3[((i37 - 1) - i50) - i48]);
                                        }
                                        if (b10.d((i45 << 2) + i42 + i47 + i48)) {
                                            int i51 = (i37 - 1) - (i43 << 1);
                                            bVar4.b(iArr3[i51 - i48], iArr3[i51 - i46]);
                                        }
                                        if (b10.d((i45 * 6) + i42 + i47 + i48)) {
                                            int i52 = i43 << 1;
                                            bVar4.b(iArr3[((i37 - 1) - i52) - i46], iArr3[i52 + i48]);
                                        }
                                    }
                                }
                                i42 += i45 << 3;
                            }
                            int i53 = i14 / 2;
                            if (z4) {
                                for (int i54 = 0; i54 < 7; i54++) {
                                    int i55 = (i53 - 3) + i54;
                                    if (b6.d(i54)) {
                                        bVar4.b(i55, i53 - 5);
                                    }
                                    if (b6.d(i54 + 7)) {
                                        bVar4.b(i53 + 5, i55);
                                    }
                                    if (b6.d(20 - i54)) {
                                        bVar4.b(i55, i53 + 5);
                                    }
                                    if (b6.d(27 - i54)) {
                                        bVar4.b(i53 - 5, i55);
                                    }
                                }
                            } else {
                                for (int i56 = 0; i56 < 10; i56++) {
                                    int i57 = (i56 / 5) + (i53 - 5) + i56;
                                    if (b6.d(i56)) {
                                        bVar4.b(i57, i53 - 7);
                                    }
                                    if (b6.d(i56 + 10)) {
                                        bVar4.b(i53 + 7, i57);
                                    }
                                    if (b6.d(29 - i56)) {
                                        bVar4.b(i57, i53 + 7);
                                    }
                                    if (b6.d(39 - i56)) {
                                        bVar4.b(i53 - 7, i57);
                                    }
                                }
                            }
                            if (z4) {
                                A4.b.a(bVar4, i53, 5);
                            } else {
                                A4.b.a(bVar4, i53, 7);
                                int i58 = 0;
                                int i59 = 0;
                                while (i58 < (i37 / 2) - 1) {
                                    for (int i60 = i53 & 1; i60 < i14; i60 += 2) {
                                        int i61 = i53 - i59;
                                        bVar4.b(i61, i60);
                                        int i62 = i53 + i59;
                                        bVar4.b(i62, i60);
                                        bVar4.b(i60, i61);
                                        bVar4.b(i60, i62);
                                    }
                                    i58 += 15;
                                    i59 += 16;
                                }
                            }
                            int i63 = bVar4.f665H;
                            int max = Math.max(200, i63);
                            int i64 = bVar4.f666L;
                            int max2 = Math.max(200, i64);
                            int min = Math.min(max / i63, max2 / i64);
                            int i65 = (max - (i63 * min)) / 2;
                            int i66 = (max2 - (i64 * min)) / 2;
                            B4.b bVar5 = new B4.b(max, max2);
                            int i67 = 0;
                            while (i67 < i64) {
                                int i68 = i65;
                                int i69 = 0;
                                while (i69 < i63) {
                                    if (bVar4.a(i69, i67)) {
                                        bVar5.c(i68, i66, min, min);
                                    }
                                    i69++;
                                    i68 += min;
                                }
                                i67++;
                                i66 += min;
                            }
                            return bVar5;
                        }
                    }
                } else {
                    throw new IllegalArgumentException("Can only encode AZTEC, but got ".concat(String.valueOf(enumC1927a)));
                }
                break;
        }
    }

    @Override // w3.c
    public Object j(l3.q qVar) {
        return new C1503d(qVar.d(o4.g.class));
    }

    public synchronized C0142n l() {
        A b6 = M1.D.b(t1.s.b());
        if (b6 == null) {
            return C0142n.f2083d.h();
        }
        return b6.f1969e;
    }

    @Override // U3.p
    public Object n() {
        return new ArrayList();
    }

    public h(RecyclerView recyclerView) {
        this.f12126H = 5;
    }
}
