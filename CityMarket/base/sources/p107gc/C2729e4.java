package p107gc;

import Dc.a;
import com.huawei.hms.api.ConnectionResult;
import com.medallia.digital.mobilesdk.C2606t1;
import io.flutter.Build;
import java.io.ByteArrayInputStream;
import java.io.EOFException;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.concurrent.ConcurrentHashMap;
import p183l7.i;

/* JADX INFO: renamed from: gc.e4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public class C2729e4 extends FilterInputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f28224a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f28225b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final byte[][] f28226c;

    public C2729e4(InputStream inputStream) {
        this(inputStream, C2849z.b(inputStream));
    }

    public C2729e4(InputStream inputStream, int i10) {
        this(inputStream, i10, false);
    }

    public C2729e4(InputStream inputStream, int i10, boolean z10) {
        super(inputStream);
        this.f28224a = i10;
        this.f28225b = z10;
        this.f28226c = new byte[11][];
    }

    public C2729e4(byte[] bArr) {
        this(new ByteArrayInputStream(bArr), bArr.length);
    }

    public C2729e4(byte[] bArr, boolean z10) {
        this(new ByteArrayInputStream(bArr), bArr.length, z10);
    }

    public static int a(InputStream inputStream, int i10) throws IOException {
        int i11 = inputStream.read();
        if (i11 < 0) {
            throw new EOFException("EOF found when length expected");
        }
        if (i11 == 128) {
            return -1;
        }
        if (i11 <= 127) {
            return i11;
        }
        int i12 = i11 & 127;
        if (i12 > 4) {
            throw new IOException(a.k(i12, "DER length more than 4 bytes: "));
        }
        int i13 = 0;
        for (int i14 = 0; i14 < i12; i14++) {
            int i15 = inputStream.read();
            if (i15 < 0) {
                throw new EOFException("EOF found reading length");
            }
            i13 = (i13 << 8) + i15;
        }
        if (i13 < 0) {
            throw new IOException("corrupted stream - negative length found");
        }
        if (i13 < i10) {
            return i13;
        }
        throw new IOException("corrupted stream - out of bounds length found");
    }

    public static B3 b(C2744h1 c2744h1) {
        C2729e4 c2729e4 = new C2729e4(c2744h1);
        B3 b10 = new B3();
        while (true) {
            o5 o5VarL = c2729e4.l();
            if (o5VarL == null) {
                return b10;
            }
            b10.b(o5VarL);
        }
    }

    public static o5 e(int i10, C2744h1 c2744h1, byte[][] bArr) throws IOException {
        int i11;
        if (i10 == 10) {
            byte[] bArrJ = j(c2744h1, bArr);
            if (bArrJ.length > 1) {
                return new J3(bArrJ);
            }
            if (bArrJ.length == 0) {
                throw new IllegalArgumentException("ENUMERATED has zero length");
            }
            int i12 = bArrJ[0] & 255;
            J3[] j3Arr = J3.f27811b;
            if (i12 >= 12) {
                return new J3(C2761k0.d(bArrJ));
            }
            J3 j10 = j3Arr[i12];
            if (j10 == null) {
                j10 = new J3(C2761k0.d(bArrJ));
                j3Arr[i12] = j10;
            }
            return j10;
        }
        if (i10 == 12) {
            return new I(c2744h1.c());
        }
        if (i10 == 30) {
            int i13 = c2744h1.f28247d / 2;
            char[] cArr = new char[i13];
            for (int i14 = 0; i14 < i13; i14++) {
                int i15 = c2744h1.read();
                if (i15 < 0 || (i11 = c2744h1.read()) < 0) {
                    break;
                }
                cArr[i14] = (char) ((i15 << 8) | (i11 & C2606t1.f25309c));
            }
            return new C2835w3(cArr);
        }
        switch (i10) {
            case 1:
                byte[] bArrJ2 = j(c2744h1, bArr);
                byte[] bArr2 = C2776m3.f28339b;
                if (bArrJ2.length != 1) {
                    throw new IllegalArgumentException("BOOLEAN value should have 1 byte in it");
                }
                byte b10 = bArrJ2[0];
                if (b10 == 0) {
                    return C2776m3.f28341d;
                }
                return (b10 & 255) == 255 ? C2776m3.f28342e : new C2776m3(bArrJ2);
            case 2:
                return new C2777m4(c2744h1.c(), false);
            case 3:
                int i16 = c2744h1.f28247d;
                if (i16 < 1) {
                    throw new IllegalArgumentException("truncated BIT STRING detected");
                }
                int i17 = c2744h1.read();
                int i18 = i16 - 1;
                byte[] bArr3 = new byte[i18];
                if (i18 != 0) {
                    if (C2807s.a(c2744h1, bArr3) != i18) {
                        throw new EOFException("EOF encountered in middle of BIT STRING");
                    }
                    if (i17 > 0 && i17 < 8) {
                        byte b11 = bArr3[i16 - 2];
                        if (b11 != ((byte) ((C2606t1.f25309c << i17) & b11))) {
                            return new C2773m0(bArr3, i17);
                        }
                    }
                }
                return new D3(bArr3, i17);
            case 4:
                return new R4(c2744h1.c());
            case 5:
                return E4.f27693a;
            case 6:
                byte[] bArrJ3 = j(c2744h1, bArr);
                ConcurrentHashMap concurrentHashMap = C4.f27644c;
                C4 c10 = (C4) C4.f27644c.get(new C4.a(bArrJ3));
                return c10 == null ? new C4(bArrJ3) : c10;
            default:
                switch (i10) {
                    case 18:
                        return new K4(c2744h1.c());
                    case ConnectionResult.SERVICE_MISSING_PERMISSION /* 19 */:
                        return new j5(c2744h1.c());
                    case 20:
                        return new C2831w(c2744h1.c());
                    case 21:
                        return new W(c2744h1.c());
                    case Build.API_LEVELS.API_22 /* 22 */:
                        return new C2836w4(c2744h1.c());
                    case Build.API_LEVELS.API_23 /* 23 */:
                        return new G(c2744h1.c());
                    case 24:
                        return new Y3(c2744h1.c());
                    case 25:
                        return new C2789o4(c2744h1.c());
                    case 26:
                        return new C2707b0(c2744h1.c());
                    case 27:
                        return new C2741g4(c2744h1.c());
                    case 28:
                        return new O(c2744h1.c());
                    default:
                        throw new IOException(i.h("unknown tag ", i10, " encountered"));
                }
        }
    }

    public static byte[] j(C2744h1 c2744h1, byte[][] bArr) throws IOException {
        int i10 = c2744h1.f28247d;
        if (i10 >= bArr.length) {
            return c2744h1.c();
        }
        byte[] bArr2 = bArr[i10];
        if (bArr2 == null) {
            bArr2 = new byte[i10];
            bArr[i10] = bArr2;
        }
        C2807s.a(c2744h1, bArr2);
        return bArr2;
    }

    public static int k(InputStream inputStream, int i10) throws IOException {
        int i11 = i10 & 31;
        if (i11 != 31) {
            return i11;
        }
        int i12 = inputStream.read();
        if ((i12 & 127) == 0) {
            throw new IOException("corrupted stream - invalid high tag number found");
        }
        int i13 = 0;
        while (i12 >= 0 && (i12 & 128) != 0) {
            i13 = ((i12 & 127) | i13) << 7;
            i12 = inputStream.read();
        }
        if (i12 >= 0) {
            return i13 | (i12 & 127);
        }
        throw new EOFException("EOF found inside tag value.");
    }

    public final o5 c(int i10, int i11, int i12) throws IOException {
        boolean z10 = (i10 & 32) != 0;
        C2744h1 c2744h1 = new C2744h1(this, i12);
        if ((i10 & 64) != 0) {
            return new C2788o3(z10, i11, c2744h1.c());
        }
        if ((i10 & 128) != 0) {
            return new C2825v(c2744h1).a(i11, z10);
        }
        if (!z10) {
            return e(i11, c2744h1, this.f28226c);
        }
        if (i11 == 4) {
            B3 b3B = b(c2744h1);
            int size = b3B.f27639a.size();
            P4[] p4Arr = new P4[size];
            for (int i13 = 0; i13 != size; i13++) {
                p4Arr[i13] = (P4) b3B.a(i13);
            }
            return new K3(p4Arr);
        }
        if (i11 == 8) {
            return new L3(b(c2744h1));
        }
        if (i11 != 16) {
            if (i11 != 17) {
                throw new IOException(i.h("unknown tag ", i11, " encountered"));
            }
            B3 b3B2 = b(c2744h1);
            C2706b c2706b = C2705a4.f28137a;
            return b3B2.f27639a.size() < 1 ? C2705a4.f28138b : new E0(b3B2);
        }
        if (this.f28225b) {
            return new C2778n(c2744h1.c());
        }
        B3 b3B3 = b(c2744h1);
        C2706b c2706b2 = C2705a4.f28137a;
        return b3B3.f27639a.size() < 1 ? C2705a4.f28137a : new C2832w0(b3B3);
    }

    public final o5 l() {
        int i10 = read();
        if (i10 <= 0) {
            if (i10 != 0) {
                return null;
            }
            throw new IOException("unexpected end-of-contents marker");
        }
        int iK = k(this, i10);
        boolean z10 = (i10 & 32) != 0;
        int i11 = this.f28224a;
        int iA = a(this, i11);
        if (iA >= 0) {
            try {
                return c(i10, iK, iA);
            } catch (IllegalArgumentException e10) {
                throw new R3("corrupted stream detected", e10);
            }
        }
        if (!z10) {
            throw new IOException("indefinite-length primitive encoding encountered");
        }
        C2825v c2825v = new C2825v(new C2838x0(this, i11), i11);
        if ((i10 & 64) != 0) {
            return new C2829v3(iK, c2825v).a();
        }
        if ((i10 & 128) != 0) {
            return new J4(true, iK, c2825v).a();
        }
        if (iK == 4) {
            return new S3(c2825v).a();
        }
        if (iK == 8) {
            return new T3(c2825v).a();
        }
        if (iK == 16) {
            return new C2735f4(c2825v).a();
        }
        if (iK == 17) {
            return new C2830v4(c2825v).a();
        }
        throw new IOException("unknown BER object encountered");
    }
}
