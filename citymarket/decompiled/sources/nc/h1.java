package nc;

import com.google.common.base.Ascii;
import java.io.IOException;
import org.locationtech.spatial4j.io.PolyshapeWriter;

/* loaded from: classes3.dex */
public class h1 extends s {

    /* renamed from: b, reason: collision with root package name */
    private static final char[] f31989b = {PolyshapeWriter.KEY_POINT, PolyshapeWriter.KEY_LINE, PolyshapeWriter.KEY_POLYGON, PolyshapeWriter.KEY_MULTIPOINT, PolyshapeWriter.KEY_CIRCLE, PolyshapeWriter.KEY_BOX, '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    /* renamed from: a, reason: collision with root package name */
    private final byte[] f31990a;

    public h1(byte[] bArr) {
        this.f31990a = xd.a.d(bArr);
    }

    public String C() {
        StringBuffer stringBuffer = new StringBuffer("#");
        try {
            byte[] encoded = getEncoded();
            for (int i10 = 0; i10 != encoded.length; i10++) {
                char[] cArr = f31989b;
                stringBuffer.append(cArr[(encoded[i10] >>> 4) & 15]);
                stringBuffer.append(cArr[encoded[i10] & Ascii.SI]);
            }
            return stringBuffer.toString();
        } catch (IOException unused) {
            throw new r("internal error encoding UniversalString");
        }
    }

    @Override // nc.s, nc.m
    public int hashCode() {
        return xd.a.j(this.f31990a);
    }

    public String toString() {
        return C();
    }

    @Override // nc.s
    boolean u(s sVar) {
        if (sVar instanceof h1) {
            return xd.a.a(this.f31990a, ((h1) sVar).f31990a);
        }
        return false;
    }

    @Override // nc.s
    void v(q qVar, boolean z10) {
        qVar.n(z10, 28, this.f31990a);
    }

    @Override // nc.s
    int w() {
        return b2.a(this.f31990a.length) + 1 + this.f31990a.length;
    }

    @Override // nc.s
    boolean z() {
        return false;
    }
}
