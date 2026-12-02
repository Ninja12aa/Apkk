package okio;

import java.io.Serializable;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.util.Arrays;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class f implements Serializable, Comparable {

    /* renamed from: g, reason: collision with root package name */
    public static final a f14177g = new a(null);

    /* renamed from: h, reason: collision with root package name */
    public static final f f14178h = new f(new byte[0]);

    /* renamed from: b, reason: collision with root package name */
    private final byte[] f14179b;

    /* renamed from: e, reason: collision with root package name */
    private transient int f14180e;

    /* renamed from: f, reason: collision with root package name */
    private transient String f14181f;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static final class a {
        public /* synthetic */ a(s5.f fVar) {
            this();
        }

        public static /* synthetic */ f g(a aVar, byte[] bArr, int i6, int i7, int i8, Object obj) {
            if ((i8 & 1) != 0) {
                i6 = 0;
            }
            if ((i8 & 2) != 0) {
                i7 = b.c();
            }
            return aVar.f(bArr, i6, i7);
        }

        public final f a(String str) {
            s5.h.f(str, "<this>");
            byte[] a7 = okio.a.a(str);
            if (a7 != null) {
                return new f(a7);
            }
            return null;
        }

        public final f b(String str) {
            int b7;
            int b8;
            s5.h.f(str, "<this>");
            if (str.length() % 2 == 0) {
                int length = str.length() / 2;
                byte[] bArr = new byte[length];
                for (int i6 = 0; i6 < length; i6++) {
                    int i7 = i6 * 2;
                    b7 = c6.c.b(str.charAt(i7));
                    b8 = c6.c.b(str.charAt(i7 + 1));
                    bArr[i6] = (byte) ((b7 << 4) + b8);
                }
                return new f(bArr);
            }
            throw new IllegalArgumentException(("Unexpected hex string: " + str).toString());
        }

        public final f c(String str, Charset charset) {
            s5.h.f(str, "<this>");
            s5.h.f(charset, "charset");
            byte[] bytes = str.getBytes(charset);
            s5.h.e(bytes, "getBytes(...)");
            return new f(bytes);
        }

        public final f d(String str) {
            s5.h.f(str, "<this>");
            f fVar = new f(z0.a(str));
            fVar.w(str);
            return fVar;
        }

        public final f e(byte... bArr) {
            s5.h.f(bArr, "data");
            byte[] copyOf = Arrays.copyOf(bArr, bArr.length);
            s5.h.e(copyOf, "copyOf(...)");
            return new f(copyOf);
        }

        public final f f(byte[] bArr, int i6, int i7) {
            s5.h.f(bArr, "<this>");
            int f6 = b.f(bArr, i7);
            b.b(bArr.length, i6, f6);
            return new f(kotlin.collections.g.h(bArr, i6, f6 + i6));
        }

        private a() {
        }
    }

    public f(byte[] bArr) {
        s5.h.f(bArr, "data");
        this.f14179b = bArr;
    }

    public static /* synthetic */ f D(f fVar, int i6, int i7, int i8, Object obj) {
        if (obj == null) {
            if ((i8 & 1) != 0) {
                i6 = 0;
            }
            if ((i8 & 2) != 0) {
                i7 = b.c();
            }
            return fVar.C(i6, i7);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: substring");
    }

    public static /* synthetic */ int m(f fVar, f fVar2, int i6, int i7, Object obj) {
        if (obj == null) {
            if ((i7 & 2) != 0) {
                i6 = 0;
            }
            return fVar.k(fVar2, i6);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: indexOf");
    }

    public static /* synthetic */ int r(f fVar, f fVar2, int i6, int i7, Object obj) {
        if (obj == null) {
            if ((i7 & 2) != 0) {
                i6 = b.c();
            }
            return fVar.p(fVar2, i6);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: lastIndexOf");
    }

    public final boolean A(f fVar) {
        s5.h.f(fVar, "prefix");
        return t(0, fVar, 0, fVar.z());
    }

    public String B(Charset charset) {
        s5.h.f(charset, "charset");
        return new String(this.f14179b, charset);
    }

    public f C(int i6, int i7) {
        int e6 = b.e(this, i7);
        if (i6 >= 0) {
            if (e6 <= f().length) {
                if (e6 - i6 >= 0) {
                    if (i6 == 0 && e6 == f().length) {
                        return this;
                    }
                    return new f(kotlin.collections.g.h(f(), i6, e6));
                }
                throw new IllegalArgumentException("endIndex < beginIndex");
            }
            throw new IllegalArgumentException(("endIndex > length(" + f().length + ')').toString());
        }
        throw new IllegalArgumentException("beginIndex < 0");
    }

    public f E() {
        for (int i6 = 0; i6 < f().length; i6++) {
            byte b7 = f()[i6];
            if (b7 >= 65 && b7 <= 90) {
                byte[] f6 = f();
                byte[] copyOf = Arrays.copyOf(f6, f6.length);
                s5.h.e(copyOf, "copyOf(...)");
                copyOf[i6] = (byte) (b7 + 32);
                for (int i7 = i6 + 1; i7 < copyOf.length; i7++) {
                    byte b8 = copyOf[i7];
                    if (b8 >= 65 && b8 <= 90) {
                        copyOf[i7] = (byte) (b8 + 32);
                    }
                }
                return new f(copyOf);
            }
        }
        return this;
    }

    public String F() {
        String i6 = i();
        if (i6 == null) {
            String c7 = z0.c(n());
            w(c7);
            return c7;
        }
        return i6;
    }

    public void G(e eVar, int i6, int i7) {
        s5.h.f(eVar, "buffer");
        c6.b.c(this, eVar, i6, i7);
    }

    public String a() {
        return okio.a.c(f(), null, 1, null);
    }

    @Override // java.lang.Comparable
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public int compareTo(f fVar) {
        s5.h.f(fVar, "other");
        int z6 = z();
        int z7 = fVar.z();
        int min = Math.min(z6, z7);
        for (int i6 = 0; i6 < min; i6++) {
            int e6 = e(i6) & 255;
            int e7 = fVar.e(i6) & 255;
            if (e6 != e7) {
                if (e6 < e7) {
                    return -1;
                }
                return 1;
            }
        }
        if (z6 == z7) {
            return 0;
        }
        if (z6 < z7) {
            return -1;
        }
        return 1;
    }

    public f c(String str) {
        s5.h.f(str, "algorithm");
        MessageDigest messageDigest = MessageDigest.getInstance(str);
        messageDigest.update(this.f14179b, 0, z());
        byte[] digest = messageDigest.digest();
        s5.h.c(digest);
        return new f(digest);
    }

    public final boolean d(f fVar) {
        s5.h.f(fVar, "suffix");
        return t(z() - fVar.z(), fVar, 0, fVar.z());
    }

    public final byte e(int i6) {
        return o(i6);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof f) {
            f fVar = (f) obj;
            if (fVar.z() == f().length && fVar.u(0, f(), 0, f().length)) {
                return true;
            }
        }
        return false;
    }

    public final byte[] f() {
        return this.f14179b;
    }

    public final int g() {
        return this.f14180e;
    }

    public int h() {
        return f().length;
    }

    public int hashCode() {
        int g6 = g();
        if (g6 != 0) {
            return g6;
        }
        int hashCode = Arrays.hashCode(f());
        v(hashCode);
        return hashCode;
    }

    public final String i() {
        return this.f14181f;
    }

    public String j() {
        char[] cArr = new char[f().length * 2];
        int i6 = 0;
        for (byte b7 : f()) {
            int i7 = i6 + 1;
            cArr[i6] = c6.b.d()[(b7 >> 4) & 15];
            i6 += 2;
            cArr[i7] = c6.b.d()[b7 & 15];
        }
        return kotlin.text.l.n(cArr);
    }

    public final int k(f fVar, int i6) {
        s5.h.f(fVar, "other");
        return l(fVar.n(), i6);
    }

    public int l(byte[] bArr, int i6) {
        s5.h.f(bArr, "other");
        int length = f().length - bArr.length;
        int max = Math.max(i6, 0);
        if (max <= length) {
            while (!b.a(f(), max, bArr, 0, bArr.length)) {
                if (max != length) {
                    max++;
                } else {
                    return -1;
                }
            }
            return max;
        }
        return -1;
    }

    public byte[] n() {
        return f();
    }

    public byte o(int i6) {
        return f()[i6];
    }

    public final int p(f fVar, int i6) {
        s5.h.f(fVar, "other");
        return q(fVar.n(), i6);
    }

    public int q(byte[] bArr, int i6) {
        s5.h.f(bArr, "other");
        for (int min = Math.min(b.e(this, i6), f().length - bArr.length); -1 < min; min--) {
            if (b.a(f(), min, bArr, 0, bArr.length)) {
                return min;
            }
        }
        return -1;
    }

    public final f s() {
        return c("MD5");
    }

    public boolean t(int i6, f fVar, int i7, int i8) {
        s5.h.f(fVar, "other");
        return fVar.u(i7, f(), i6, i8);
    }

    public String toString() {
        f fVar;
        if (f().length == 0) {
            return "[size=0]";
        }
        int a7 = c6.b.a(f(), 64);
        if (a7 == -1) {
            if (f().length <= 64) {
                return "[hex=" + j() + ']';
            }
            StringBuilder sb = new StringBuilder();
            sb.append("[size=");
            sb.append(f().length);
            sb.append(" hex=");
            int e6 = b.e(this, 64);
            if (e6 <= f().length) {
                if (e6 >= 0) {
                    if (e6 == f().length) {
                        fVar = this;
                    } else {
                        fVar = new f(kotlin.collections.g.h(f(), 0, e6));
                    }
                    sb.append(fVar.j());
                    sb.append("…]");
                    return sb.toString();
                }
                throw new IllegalArgumentException("endIndex < beginIndex");
            }
            throw new IllegalArgumentException(("endIndex > length(" + f().length + ')').toString());
        }
        String F = F();
        String substring = F.substring(0, a7);
        s5.h.e(substring, "substring(...)");
        String y6 = kotlin.text.l.y(kotlin.text.l.y(kotlin.text.l.y(substring, "\\", "\\\\", false, 4, null), "\n", "\\n", false, 4, null), "\r", "\\r", false, 4, null);
        if (a7 < F.length()) {
            return "[size=" + f().length + " text=" + y6 + "…]";
        }
        return "[text=" + y6 + ']';
    }

    public boolean u(int i6, byte[] bArr, int i7, int i8) {
        s5.h.f(bArr, "other");
        if (i6 >= 0 && i6 <= f().length - i8 && i7 >= 0 && i7 <= bArr.length - i8 && b.a(f(), i6, bArr, i7, i8)) {
            return true;
        }
        return false;
    }

    public final void v(int i6) {
        this.f14180e = i6;
    }

    public final void w(String str) {
        this.f14181f = str;
    }

    public final f x() {
        return c("SHA-1");
    }

    public final f y() {
        return c("SHA-256");
    }

    public final int z() {
        return h();
    }
}
