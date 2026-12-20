package db;

import ha.q;
import org.locationtech.spatial4j.io.PolyshapeWriter;

/* loaded from: classes3.dex */
public final class e {

    /* renamed from: d, reason: collision with root package name */
    private static final String[] f26255d;

    /* renamed from: e, reason: collision with root package name */
    public static final e f26256e = new e();

    /* renamed from: a, reason: collision with root package name */
    public static final kb.i f26252a = kb.i.f30244e.d("PRI * HTTP/2.0\r\n\r\nSM\r\n\r\n");

    /* renamed from: b, reason: collision with root package name */
    private static final String[] f26253b = {"DATA", "HEADERS", "PRIORITY", "RST_STREAM", "SETTINGS", "PUSH_PROMISE", "PING", "GOAWAY", "WINDOW_UPDATE", "CONTINUATION"};

    /* renamed from: c, reason: collision with root package name */
    private static final String[] f26254c = new String[64];

    static {
        String w10;
        String[] strArr = new String[256];
        for (int i10 = 0; i10 < 256; i10++) {
            String binaryString = Integer.toBinaryString(i10);
            aa.k.e(binaryString, "Integer.toBinaryString(it)");
            w10 = q.w(wa.c.q("%8s", binaryString), PolyshapeWriter.KEY_SEPERATOR, PolyshapeWriter.KEY_POINT, false, 4, null);
            strArr[i10] = w10;
        }
        f26255d = strArr;
        String[] strArr2 = f26254c;
        strArr2[0] = "";
        strArr2[1] = "END_STREAM";
        int[] iArr = {1};
        strArr2[8] = "PADDED";
        int i11 = iArr[0];
        strArr2[i11 | 8] = aa.k.l(strArr2[i11], "|PADDED");
        strArr2[4] = "END_HEADERS";
        strArr2[32] = "PRIORITY";
        strArr2[36] = "END_HEADERS|PRIORITY";
        int[] iArr2 = {4, 32, 36};
        for (int i12 = 0; i12 < 3; i12++) {
            int i13 = iArr2[i12];
            int i14 = iArr[0];
            String[] strArr3 = f26254c;
            int i15 = i14 | i13;
            strArr3[i15] = strArr3[i14] + "|" + strArr3[i13];
            strArr3[i15 | 8] = strArr3[i14] + "|" + strArr3[i13] + "|PADDED";
        }
        int length = f26254c.length;
        for (int i16 = 0; i16 < length; i16++) {
            String[] strArr4 = f26254c;
            if (strArr4[i16] == null) {
                strArr4[i16] = f26255d[i16];
            }
        }
    }

    private e() {
    }

    public final String a(int i10, int i11) {
        String str;
        String str2;
        String str3;
        String x10;
        if (i11 == 0) {
            return "";
        }
        if (i10 != 2 && i10 != 3) {
            if (i10 == 4 || i10 == 6) {
                return i11 == 1 ? "ACK" : f26255d[i11];
            }
            if (i10 != 7 && i10 != 8) {
                String[] strArr = f26254c;
                if (i11 < strArr.length) {
                    str = strArr[i11];
                    aa.k.c(str);
                } else {
                    str = f26255d[i11];
                }
                String str4 = str;
                if (i10 == 5 && (i11 & 4) != 0) {
                    str2 = "HEADERS";
                    str3 = "PUSH_PROMISE";
                } else {
                    if (i10 != 0 || (i11 & 32) == 0) {
                        return str4;
                    }
                    str2 = "PRIORITY";
                    str3 = "COMPRESSED";
                }
                x10 = q.x(str4, str2, str3, false, 4, null);
                return x10;
            }
        }
        return f26255d[i11];
    }

    public final String b(int i10) {
        String[] strArr = f26253b;
        return i10 < strArr.length ? strArr[i10] : wa.c.q("0x%02x", Integer.valueOf(i10));
    }

    public final String c(boolean z10, int i10, int i11, int i12, int i13) {
        return wa.c.q("%s 0x%08x %5d %-13s %s", z10 ? "<<" : ">>", Integer.valueOf(i10), Integer.valueOf(i11), b(i12), a(i12, i13));
    }
}
