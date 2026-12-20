package kb;

import com.google.common.base.Ascii;
import com.google.common.primitives.UnsignedBytes;
import java.io.Serializable;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.util.Arrays;
import org.apache.commons.codec.digest.MessageDigestAlgorithms;
import org.apache.commons.io.IOUtils;
import org.locationtech.spatial4j.io.PolyshapeWriter;

/* loaded from: classes3.dex */
public class i implements Serializable, Comparable {

    /* renamed from: a, reason: collision with root package name */
    private transient int f30245a;

    /* renamed from: b, reason: collision with root package name */
    private transient String f30246b;

    /* renamed from: c, reason: collision with root package name */
    private final byte[] f30247c;

    /* renamed from: e, reason: collision with root package name */
    public static final a f30244e = new a(null);

    /* renamed from: d, reason: collision with root package name */
    public static final i f30243d = new i(new byte[0]);

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(aa.g gVar) {
            this();
        }

        public static /* synthetic */ i f(a aVar, byte[] bArr, int i10, int i11, int i12, Object obj) {
            if ((i12 & 1) != 0) {
                i10 = 0;
            }
            if ((i12 & 2) != 0) {
                i11 = bArr.length;
            }
            return aVar.e(bArr, i10, i11);
        }

        public final i a(String str) {
            aa.k.f(str, "$this$decodeBase64");
            byte[] a10 = kb.a.a(str);
            if (a10 != null) {
                return new i(a10);
            }
            return null;
        }

        public final i b(String str) {
            int e10;
            int e11;
            aa.k.f(str, "$this$decodeHex");
            if (!(str.length() % 2 == 0)) {
                throw new IllegalArgumentException(("Unexpected hex string: " + str).toString());
            }
            int length = str.length() / 2;
            byte[] bArr = new byte[length];
            for (int i10 = 0; i10 < length; i10++) {
                int i11 = i10 * 2;
                e10 = lb.b.e(str.charAt(i11));
                e11 = lb.b.e(str.charAt(i11 + 1));
                bArr[i10] = (byte) ((e10 << 4) + e11);
            }
            return new i(bArr);
        }

        public final i c(String str, Charset charset) {
            aa.k.f(str, "$this$encode");
            aa.k.f(charset, "charset");
            byte[] bytes = str.getBytes(charset);
            aa.k.e(bytes, "(this as java.lang.String).getBytes(charset)");
            return new i(bytes);
        }

        public final i d(String str) {
            aa.k.f(str, "$this$encodeUtf8");
            i iVar = new i(b.a(str));
            iVar.q(str);
            return iVar;
        }

        public final i e(byte[] bArr, int i10, int i11) {
            byte[] g10;
            aa.k.f(bArr, "$this$toByteString");
            c.b(bArr.length, i10, i11);
            g10 = o9.j.g(bArr, i10, i11 + i10);
            return new i(g10);
        }
    }

    public i(byte[] bArr) {
        aa.k.f(bArr, "data");
        this.f30247c = bArr;
    }

    public static final i d(String str) {
        return f30244e.d(str);
    }

    public void A(f fVar, int i10, int i11) {
        aa.k.f(fVar, "buffer");
        lb.b.d(this, fVar, i10, i11);
    }

    public String a() {
        return kb.a.c(f(), null, 1, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x002c A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002a A[ORIG_RETURN, RETURN] */
    @Override // java.lang.Comparable
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int compareTo(i iVar) {
        aa.k.f(iVar, "other");
        int t10 = t();
        int t11 = iVar.t();
        int min = Math.min(t10, t11);
        for (int i10 = 0; i10 < min; i10++) {
            int e10 = e(i10) & UnsignedBytes.MAX_VALUE;
            int e11 = iVar.e(i10) & UnsignedBytes.MAX_VALUE;
            if (e10 != e11) {
                return e10 < e11 ? -1 : 1;
            }
        }
        if (t10 == t11) {
            return 0;
        }
        if (t10 < t11) {
        }
    }

    public i c(String str) {
        aa.k.f(str, "algorithm");
        byte[] digest = MessageDigest.getInstance(str).digest(this.f30247c);
        aa.k.e(digest, "MessageDigest.getInstance(algorithm).digest(data)");
        return new i(digest);
    }

    public final byte e(int i10) {
        return l(i10);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof i) {
            i iVar = (i) obj;
            if (iVar.t() == f().length && iVar.o(0, f(), 0, f().length)) {
                return true;
            }
        }
        return false;
    }

    public final byte[] f() {
        return this.f30247c;
    }

    public final int g() {
        return this.f30245a;
    }

    public int h() {
        return f().length;
    }

    public int hashCode() {
        int g10 = g();
        if (g10 != 0) {
            return g10;
        }
        int hashCode = Arrays.hashCode(f());
        p(hashCode);
        return hashCode;
    }

    public final String i() {
        return this.f30246b;
    }

    public String j() {
        char[] cArr = new char[f().length * 2];
        int i10 = 0;
        for (byte b10 : f()) {
            int i11 = i10 + 1;
            cArr[i10] = lb.b.f()[(b10 >> 4) & 15];
            i10 += 2;
            cArr[i11] = lb.b.f()[b10 & Ascii.SI];
        }
        return new String(cArr);
    }

    public byte[] k() {
        return f();
    }

    public byte l(int i10) {
        return f()[i10];
    }

    public i m() {
        return c(MessageDigestAlgorithms.MD5);
    }

    public boolean n(int i10, i iVar, int i11, int i12) {
        aa.k.f(iVar, "other");
        return iVar.o(i11, f(), i10, i12);
    }

    public boolean o(int i10, byte[] bArr, int i11, int i12) {
        aa.k.f(bArr, "other");
        return i10 >= 0 && i10 <= f().length - i12 && i11 >= 0 && i11 <= bArr.length - i12 && c.a(f(), i10, bArr, i11, i12);
    }

    public final void p(int i10) {
        this.f30245a = i10;
    }

    public final void q(String str) {
        this.f30246b = str;
    }

    public i r() {
        return c(MessageDigestAlgorithms.SHA_1);
    }

    public i s() {
        return c(MessageDigestAlgorithms.SHA_256);
    }

    public final int t() {
        return h();
    }

    public String toString() {
        int c10;
        String x10;
        String x11;
        String x12;
        StringBuilder sb2;
        i iVar;
        byte[] g10;
        if (f().length == 0) {
            return "[size=0]";
        }
        c10 = lb.b.c(f(), 64);
        if (c10 != -1) {
            String z10 = z();
            if (z10 == null) {
                throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
            }
            String substring = z10.substring(0, c10);
            aa.k.e(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
            x10 = ha.q.x(substring, "\\", "\\\\", false, 4, null);
            x11 = ha.q.x(x10, IOUtils.LINE_SEPARATOR_UNIX, "\\n", false, 4, null);
            x12 = ha.q.x(x11, "\r", "\\r", false, 4, null);
            if (c10 < z10.length()) {
                sb2 = new StringBuilder();
                sb2.append("[size=");
                sb2.append(f().length);
                sb2.append(" text=");
                sb2.append(x12);
                sb2.append("…]");
            } else {
                sb2 = new StringBuilder();
                sb2.append("[text=");
                sb2.append(x12);
                sb2.append(']');
            }
        } else if (f().length <= 64) {
            sb2 = new StringBuilder();
            sb2.append("[hex=");
            sb2.append(j());
            sb2.append(']');
        } else {
            sb2 = new StringBuilder();
            sb2.append("[size=");
            sb2.append(f().length);
            sb2.append(" hex=");
            if (!(64 <= f().length)) {
                throw new IllegalArgumentException(("endIndex > length(" + f().length + PolyshapeWriter.KEY_ARG_END).toString());
            }
            if (64 == f().length) {
                iVar = this;
            } else {
                g10 = o9.j.g(f(), 0, 64);
                iVar = new i(g10);
            }
            sb2.append(iVar.j());
            sb2.append("…]");
        }
        return sb2.toString();
    }

    public final boolean x(i iVar) {
        aa.k.f(iVar, "prefix");
        return n(0, iVar, 0, iVar.t());
    }

    public i y() {
        byte b10;
        for (int i10 = 0; i10 < f().length; i10++) {
            byte b11 = f()[i10];
            byte b12 = (byte) 65;
            if (b11 >= b12 && b11 <= (b10 = (byte) 90)) {
                byte[] f10 = f();
                byte[] copyOf = Arrays.copyOf(f10, f10.length);
                aa.k.e(copyOf, "java.util.Arrays.copyOf(this, size)");
                copyOf[i10] = (byte) (b11 + 32);
                for (int i11 = i10 + 1; i11 < copyOf.length; i11++) {
                    byte b13 = copyOf[i11];
                    if (b13 >= b12 && b13 <= b10) {
                        copyOf[i11] = (byte) (b13 + 32);
                    }
                }
                return new i(copyOf);
            }
        }
        return this;
    }

    public String z() {
        String i10 = i();
        if (i10 != null) {
            return i10;
        }
        String b10 = b.b(k());
        q(b10);
        return b10;
    }
}
