package nc;

import com.google.common.base.Ascii;
import com.medallia.digital.mobilesdk.j3;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import org.locationtech.spatial4j.io.PolyshapeWriter;

/* loaded from: classes3.dex */
public abstract class b extends s {

    /* renamed from: c, reason: collision with root package name */
    private static final char[] f31954c = {PolyshapeWriter.KEY_POINT, PolyshapeWriter.KEY_LINE, PolyshapeWriter.KEY_POLYGON, PolyshapeWriter.KEY_MULTIPOINT, PolyshapeWriter.KEY_CIRCLE, PolyshapeWriter.KEY_BOX, '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    /* renamed from: a, reason: collision with root package name */
    protected final byte[] f31955a;

    /* renamed from: b, reason: collision with root package name */
    protected final int f31956b;

    public b(byte[] bArr, int i10) {
        if (bArr == null) {
            throw new NullPointerException("'data' cannot be null");
        }
        if (bArr.length == 0 && i10 != 0) {
            throw new IllegalArgumentException("zero length data with non-zero pad bits");
        }
        if (i10 > 7 || i10 < 0) {
            throw new IllegalArgumentException("pad bits cannot be greater than 7 or less than 0");
        }
        this.f31955a = xd.a.d(bArr);
        this.f31956b = i10;
    }

    protected static byte[] C(byte[] bArr, int i10) {
        if (bArr.length == 0) {
            return bArr;
        }
        byte[] d10 = xd.a.d(bArr);
        int length = bArr.length - 1;
        d10[length] = (byte) ((j3.f23711c << i10) & d10[length]);
        return d10;
    }

    static b D(int i10, InputStream inputStream) {
        if (i10 < 1) {
            throw new IllegalArgumentException("truncated BIT STRING detected");
        }
        int read = inputStream.read();
        int i11 = i10 - 1;
        byte[] bArr = new byte[i11];
        if (i11 != 0) {
            if (zd.a.c(inputStream, bArr) != i11) {
                throw new EOFException("EOF encountered in middle of BIT STRING");
            }
            if (read > 0 && read < 8) {
                byte b10 = bArr[i10 - 2];
                if (b10 != ((byte) ((j3.f23711c << read) & b10))) {
                    return new l1(bArr, read);
                }
            }
        }
        return new n0(bArr, read);
    }

    @Override // nc.s
    s A() {
        return new n0(this.f31955a, this.f31956b);
    }

    public byte[] E() {
        return C(this.f31955a, this.f31956b);
    }

    public byte[] H() {
        if (this.f31956b == 0) {
            return xd.a.d(this.f31955a);
        }
        throw new IllegalStateException("attempt to get non-octet aligned data from BIT STRING");
    }

    public String I() {
        StringBuffer stringBuffer = new StringBuffer("#");
        try {
            byte[] encoded = getEncoded();
            for (int i10 = 0; i10 != encoded.length; i10++) {
                char[] cArr = f31954c;
                stringBuffer.append(cArr[(encoded[i10] >>> 4) & 15]);
                stringBuffer.append(cArr[encoded[i10] & Ascii.SI]);
            }
            return stringBuffer.toString();
        } catch (IOException e10) {
            throw new r("Internal error encoding BitString: " + e10.getMessage(), e10);
        }
    }

    @Override // nc.s, nc.m
    public int hashCode() {
        byte[] bArr = this.f31955a;
        int length = bArr.length - 1;
        if (length < 0) {
            return 1;
        }
        return ((xd.a.k(bArr, 0, length) * 257) ^ ((byte) (bArr[length] & (j3.f23711c << this.f31956b)))) ^ this.f31956b;
    }

    public String toString() {
        return I();
    }

    @Override // nc.s
    boolean u(s sVar) {
        if (!(sVar instanceof b)) {
            return false;
        }
        b bVar = (b) sVar;
        if (this.f31956b != bVar.f31956b) {
            return false;
        }
        byte[] bArr = this.f31955a;
        byte[] bArr2 = bVar.f31955a;
        int length = bArr.length;
        if (length != bArr2.length) {
            return false;
        }
        int i10 = length - 1;
        if (i10 < 0) {
            return true;
        }
        for (int i11 = 0; i11 < i10; i11++) {
            if (bArr[i11] != bArr2[i11]) {
                return false;
            }
        }
        byte b10 = bArr[i10];
        int i12 = this.f31956b;
        return ((byte) (b10 & (j3.f23711c << i12))) == ((byte) (bArr2[i10] & (j3.f23711c << i12)));
    }
}
