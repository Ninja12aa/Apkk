package h6;

import V5.m;
import V5.n;
import V5.o;
import java.util.EnumMap;
import org.apache.tika.utils.StringUtils;

/* loaded from: classes.dex */
public final class i {

    /* renamed from: c, reason: collision with root package name */
    public static final int[] f12378c = {24, 20, 18, 17, 12, 6, 3, 10, 9, 5};

    /* renamed from: a, reason: collision with root package name */
    public final int[] f12379a;

    /* renamed from: b, reason: collision with root package name */
    public final StringBuilder f12380b;

    public i(int i9) {
        switch (i9) {
            case 1:
                this.f12379a = new int[4];
                this.f12380b = new StringBuilder();
                break;
            default:
                this.f12379a = new int[4];
                this.f12380b = new StringBuilder();
                break;
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0125  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public m a(int i9, Z5.a aVar, int[] iArr) {
        String str;
        String str2;
        EnumMap enumMap;
        char c3 = 2;
        StringBuilder sb = this.f12380b;
        sb.setLength(0);
        int[] iArr2 = this.f12379a;
        iArr2[0] = 0;
        iArr2[1] = 0;
        iArr2[2] = 0;
        iArr2[3] = 0;
        int i10 = aVar.f8176b;
        int i11 = iArr[1];
        int i12 = 0;
        int i13 = 0;
        while (i12 < 5 && i11 < i10) {
            int j9 = k.j(aVar, iArr2, i11, k.f12387g);
            sb.append((char) ((j9 % 10) + 48));
            char c9 = c3;
            for (int i14 : iArr2) {
                i11 += i14;
            }
            if (j9 >= 10) {
                i13 |= 1 << (4 - i12);
            }
            if (i12 != 4) {
                i11 = aVar.f(aVar.e(i11));
            }
            i12++;
            c3 = c9;
        }
        char c10 = c3;
        if (sb.length() != 5) {
            throw V5.i.f7080c;
        }
        for (int i15 = 0; i15 < 10; i15++) {
            if (i13 == f12378c[i15]) {
                String sb2 = sb.toString();
                int length = sb2.length();
                int i16 = 0;
                for (int i17 = length - 2; i17 >= 0; i17 -= 2) {
                    i16 += sb2.charAt(i17) - '0';
                }
                int i18 = i16 * 3;
                for (int i19 = length - 1; i19 >= 0; i19 -= 2) {
                    i18 += sb2.charAt(i19) - '0';
                }
                if ((i18 * 3) % 10 != i15) {
                    throw V5.i.f7080c;
                }
                String sb3 = sb.toString();
                if (sb3.length() == 5) {
                    char charAt = sb3.charAt(0);
                    if (charAt == '0') {
                        str = "£";
                    } else if (charAt != '5') {
                        str = StringUtils.EMPTY;
                        if (charAt == '9') {
                            char c11 = 65535;
                            switch (sb3.hashCode()) {
                                case 54118329:
                                    if (sb3.equals("90000")) {
                                        c11 = 0;
                                        break;
                                    }
                                    break;
                                case 54395376:
                                    if (sb3.equals("99990")) {
                                        c11 = 1;
                                        break;
                                    }
                                    break;
                                case 54395377:
                                    if (sb3.equals("99991")) {
                                        c11 = c10;
                                        break;
                                    }
                                    break;
                            }
                            switch (c11) {
                                case 0:
                                    str2 = null;
                                    break;
                                case 1:
                                    str2 = "Used";
                                    break;
                                case 2:
                                    str2 = "0.00";
                                    break;
                            }
                            if (str2 != null) {
                                enumMap = new EnumMap(n.class);
                                enumMap.put((EnumMap) n.f7097e, (n) str2);
                                float f9 = i9;
                                m mVar = new m(sb3, null, new o[]{new o((iArr[0] + iArr[1]) / 2.0f, f9), new o(i11, f9)}, V5.a.f7041D);
                                if (enumMap != null) {
                                    mVar.a(enumMap);
                                }
                                return mVar;
                            }
                        }
                    } else {
                        str = "$";
                    }
                    int parseInt = Integer.parseInt(sb3.substring(1));
                    String valueOf = String.valueOf(parseInt / 100);
                    int i20 = parseInt % 100;
                    str2 = str + valueOf + '.' + (i20 < 10 ? "0".concat(String.valueOf(i20)) : String.valueOf(i20));
                    if (str2 != null) {
                    }
                }
                enumMap = null;
                float f92 = i9;
                m mVar2 = new m(sb3, null, new o[]{new o((iArr[0] + iArr[1]) / 2.0f, f92), new o(i11, f92)}, V5.a.f7041D);
                if (enumMap != null) {
                }
                return mVar2;
            }
        }
        throw V5.i.f7080c;
    }
}
