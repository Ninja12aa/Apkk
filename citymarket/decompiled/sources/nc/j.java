package nc;

import com.google.android.gms.location.places.Place;
import com.google.common.primitives.UnsignedBytes;
import com.medallia.digital.mobilesdk.j3;
import java.io.ByteArrayInputStream;
import java.io.EOFException;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes3.dex */
public class j extends FilterInputStream {

    /* renamed from: a, reason: collision with root package name */
    private final int f31994a;

    /* renamed from: b, reason: collision with root package name */
    private final boolean f31995b;

    /* renamed from: c, reason: collision with root package name */
    private final byte[][] f31996c;

    public j(InputStream inputStream) {
        this(inputStream, b2.c(inputStream));
    }

    static s b(int i10, u1 u1Var, byte[][] bArr) {
        if (i10 == 10) {
            return f.C(d(u1Var, bArr));
        }
        if (i10 == 12) {
            return new g1(u1Var.e());
        }
        if (i10 == 30) {
            return new m0(c(u1Var));
        }
        switch (i10) {
            case 1:
                return c.C(d(u1Var, bArr));
            case 2:
                return new k(u1Var.e(), false);
            case 3:
                return b.D(u1Var.c(), u1Var);
            case 4:
                return new w0(u1Var.e());
            case 5:
                return u0.f32026a;
            case 6:
                return n.E(d(u1Var, bArr));
            default:
                switch (i10) {
                    case 18:
                        return new v0(u1Var.e());
                    case 19:
                        return new z0(u1Var.e());
                    case 20:
                        return new e1(u1Var.e());
                    case 21:
                        return new i1(u1Var.e());
                    case 22:
                        return new t0(u1Var.e());
                    case 23:
                        return new z(u1Var.e());
                    case 24:
                        return new i(u1Var.e());
                    case Place.TYPE_CLOTHING_STORE /* 25 */:
                        return new s0(u1Var.e());
                    case Place.TYPE_CONVENIENCE_STORE /* 26 */:
                        return new j1(u1Var.e());
                    case Place.TYPE_COURTHOUSE /* 27 */:
                        return new q0(u1Var.e());
                    case Place.TYPE_DENTIST /* 28 */:
                        return new h1(u1Var.e());
                    default:
                        throw new IOException("unknown tag " + i10 + " encountered");
                }
        }
    }

    private static char[] c(u1 u1Var) {
        int c10 = u1Var.c();
        if ((c10 & 1) != 0) {
            throw new IOException("malformed BMPString encoding encountered");
        }
        int i10 = c10 / 2;
        char[] cArr = new char[i10];
        byte[] bArr = new byte[8];
        int i11 = 0;
        int i12 = 0;
        while (c10 >= 8) {
            if (zd.a.d(u1Var, bArr, 0, 8) != 8) {
                throw new EOFException("EOF encountered in middle of BMPString");
            }
            cArr[i12] = (char) ((bArr[0] << 8) | (bArr[1] & UnsignedBytes.MAX_VALUE));
            cArr[i12 + 1] = (char) ((bArr[2] << 8) | (bArr[3] & UnsignedBytes.MAX_VALUE));
            cArr[i12 + 2] = (char) ((bArr[4] << 8) | (bArr[5] & UnsignedBytes.MAX_VALUE));
            cArr[i12 + 3] = (char) ((bArr[6] << 8) | (bArr[7] & UnsignedBytes.MAX_VALUE));
            i12 += 4;
            c10 -= 8;
        }
        if (c10 > 0) {
            if (zd.a.d(u1Var, bArr, 0, c10) != c10) {
                throw new EOFException("EOF encountered in middle of BMPString");
            }
            do {
                int i13 = i11 + 1;
                int i14 = bArr[i11] << 8;
                i11 += 2;
                cArr[i12] = (char) ((bArr[i13] & UnsignedBytes.MAX_VALUE) | i14);
                i12++;
            } while (i11 < c10);
        }
        if (u1Var.c() == 0 && i10 == i12) {
            return cArr;
        }
        throw new IllegalStateException();
    }

    private static byte[] d(u1 u1Var, byte[][] bArr) {
        int c10 = u1Var.c();
        if (c10 >= bArr.length) {
            return u1Var.e();
        }
        byte[] bArr2 = bArr[c10];
        if (bArr2 == null) {
            bArr2 = new byte[c10];
            bArr[c10] = bArr2;
        }
        u1Var.d(bArr2);
        return bArr2;
    }

    static int g(InputStream inputStream, int i10, boolean z10) {
        int read = inputStream.read();
        if (read < 0) {
            throw new EOFException("EOF found when length expected");
        }
        if (read == 128) {
            return -1;
        }
        if (read <= 127) {
            return read;
        }
        int i11 = read & j3.f23712d;
        if (i11 > 4) {
            throw new IOException("DER length more than 4 bytes: " + i11);
        }
        int i12 = 0;
        for (int i13 = 0; i13 < i11; i13++) {
            int read2 = inputStream.read();
            if (read2 < 0) {
                throw new EOFException("EOF found reading length");
            }
            i12 = (i12 << 8) + read2;
        }
        if (i12 < 0) {
            throw new IOException("corrupted stream - negative length found");
        }
        if (i12 < i10 || z10) {
            return i12;
        }
        throw new IOException("corrupted stream - out of bounds length found: " + i12 + " >= " + i10);
    }

    static int i(InputStream inputStream, int i10) {
        int i11 = i10 & 31;
        if (i11 != 31) {
            return i11;
        }
        int read = inputStream.read();
        if ((read & j3.f23712d) == 0) {
            throw new IOException("corrupted stream - invalid high tag number found");
        }
        int i12 = 0;
        while (read >= 0 && (read & 128) != 0) {
            i12 = ((read & j3.f23712d) | i12) << 7;
            read = inputStream.read();
        }
        if (read >= 0) {
            return i12 | (read & j3.f23712d);
        }
        throw new EOFException("EOF found inside tag value.");
    }

    protected s a(int i10, int i11, int i12) {
        boolean z10 = (i10 & 32) != 0;
        u1 u1Var = new u1(this, i12, this.f31994a);
        if ((i10 & 64) != 0) {
            return new k1(z10, i11, u1Var.e());
        }
        if ((i10 & 128) != 0) {
            return new x(u1Var).c(z10, i11);
        }
        if (!z10) {
            return b(i11, u1Var, this.f31996c);
        }
        if (i11 != 4) {
            if (i11 == 8) {
                return new m1(j(u1Var));
            }
            if (i11 == 16) {
                return this.f31995b ? new y1(u1Var.e()) : n1.a(j(u1Var));
            }
            if (i11 == 17) {
                return n1.b(j(u1Var));
            }
            throw new IOException("unknown tag " + i11 + " encountered");
        }
        e j10 = j(u1Var);
        int f10 = j10.f();
        o[] oVarArr = new o[f10];
        for (int i13 = 0; i13 != f10; i13++) {
            d d10 = j10.d(i13);
            if (!(d10 instanceof o)) {
                throw new g("unknown object encountered in constructed OCTET STRING: " + d10.getClass());
            }
            oVarArr[i13] = (o) d10;
        }
        return new d0(oVarArr);
    }

    int e() {
        return this.f31994a;
    }

    protected int f() {
        return g(this, this.f31994a, false);
    }

    public s h() {
        int read = read();
        if (read <= 0) {
            if (read != 0) {
                return null;
            }
            throw new IOException("unexpected end-of-contents marker");
        }
        int i10 = i(this, read);
        boolean z10 = (read & 32) != 0;
        int f10 = f();
        if (f10 >= 0) {
            try {
                return a(read, i10, f10);
            } catch (IllegalArgumentException e10) {
                throw new g("corrupted stream detected", e10);
            }
        }
        if (!z10) {
            throw new IOException("indefinite-length primitive encoding encountered");
        }
        x xVar = new x(new w1(this, this.f31994a), this.f31994a);
        if ((read & 64) != 0) {
            return new b0(i10, xVar).o();
        }
        if ((read & 128) != 0) {
            return new k0(true, i10, xVar).o();
        }
        if (i10 == 4) {
            return new e0(xVar).o();
        }
        if (i10 == 8) {
            return new p0(xVar).o();
        }
        if (i10 == 16) {
            return new g0(xVar).o();
        }
        if (i10 == 17) {
            return new i0(xVar).o();
        }
        throw new IOException("unknown BER object encountered");
    }

    e j(u1 u1Var) {
        if (u1Var.c() < 1) {
            return new e(0);
        }
        j jVar = new j(u1Var);
        e eVar = new e();
        while (true) {
            s h10 = jVar.h();
            if (h10 == null) {
                return eVar;
            }
            eVar.a(h10);
        }
    }

    public j(InputStream inputStream, int i10) {
        this(inputStream, i10, false);
    }

    public j(InputStream inputStream, int i10, boolean z10) {
        super(inputStream);
        this.f31994a = i10;
        this.f31995b = z10;
        this.f31996c = new byte[11][];
    }

    public j(byte[] bArr) {
        this(new ByteArrayInputStream(bArr), bArr.length);
    }

    public j(byte[] bArr, boolean z10) {
        this(new ByteArrayInputStream(bArr), bArr.length, z10);
    }
}
