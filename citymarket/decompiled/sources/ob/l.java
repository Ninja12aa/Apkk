package ob;

import com.fasterxml.jackson.core.JsonFactory;
import com.google.common.base.Ascii;
import com.google.common.primitives.UnsignedBytes;
import com.medallia.digital.mobilesdk.j3;
import com.medallia.digital.mobilesdk.o2;
import hc.r;
import hc.u;
import hc.v;
import hc.w;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.io.StringReader;
import java.io.UnsupportedEncodingException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.security.AccessController;
import java.security.PrivilegedAction;
import java.util.Hashtable;
import java.util.Locale;
import java.util.Map;
import java.util.Stack;
import org.apache.commons.io.IOUtils;
import org.locationtech.spatial4j.io.PolyshapeWriter;

/* loaded from: classes3.dex */
public class l implements kc.a, kc.i {
    private static final String[] G = {"http://xml.org/sax/features/validation", "http://xml.org/sax/features/external-general-entities", "http://xml.org/sax/features/external-parameter-entities", "http://apache.org/xml/features/allow-java-encodings", "http://apache.org/xml/features/warn-on-duplicate-entitydef", "http://apache.org/xml/features/standard-uri-conformant"};
    private static final Boolean[] H;
    private static final String[] I;
    private static final Object[] J;
    private static final String K;
    private static final String L;
    private static String M;
    private static hc.r N;
    private static final boolean[] O;
    private static final char[] P;
    private static final char[] Q;
    private static final char[] R;
    private static PrivilegedAction S;
    private final ic.a A;
    private final b B;
    private final b C;
    private byte[] D;
    private final d E;
    protected Stack F;

    /* renamed from: a, reason: collision with root package name */
    protected boolean f32238a;

    /* renamed from: b, reason: collision with root package name */
    protected boolean f32239b;

    /* renamed from: c, reason: collision with root package name */
    protected boolean f32240c;

    /* renamed from: d, reason: collision with root package name */
    protected boolean f32241d;

    /* renamed from: e, reason: collision with root package name */
    protected boolean f32242e;

    /* renamed from: f, reason: collision with root package name */
    protected boolean f32243f;

    /* renamed from: g, reason: collision with root package name */
    protected hc.q f32244g;

    /* renamed from: h, reason: collision with root package name */
    protected n f32245h;

    /* renamed from: i, reason: collision with root package name */
    protected kc.i f32246i;

    /* renamed from: j, reason: collision with root package name */
    protected ub.c f32247j;

    /* renamed from: k, reason: collision with root package name */
    protected int f32248k;

    /* renamed from: l, reason: collision with root package name */
    protected hc.o f32249l;

    /* renamed from: m, reason: collision with root package name */
    protected boolean f32250m;

    /* renamed from: n, reason: collision with root package name */
    protected boolean f32251n;

    /* renamed from: o, reason: collision with root package name */
    protected boolean f32252o;

    /* renamed from: p, reason: collision with root package name */
    protected k f32253p;

    /* renamed from: q, reason: collision with root package name */
    protected m f32254q;

    /* renamed from: r, reason: collision with root package name */
    protected m f32255r;

    /* renamed from: s, reason: collision with root package name */
    protected m f32256s;

    /* renamed from: t, reason: collision with root package name */
    protected int f32257t;

    /* renamed from: u, reason: collision with root package name */
    protected int f32258u;

    /* renamed from: v, reason: collision with root package name */
    protected final Hashtable f32259v;

    /* renamed from: w, reason: collision with root package name */
    protected final Stack f32260w;

    /* renamed from: x, reason: collision with root package name */
    protected j f32261x;

    /* renamed from: y, reason: collision with root package name */
    protected Hashtable f32262y;

    /* renamed from: z, reason: collision with root package name */
    private final w f32263z;

    static class a implements PrivilegedAction {
        a() {
        }

        @Override // java.security.PrivilegedAction
        public Object run() {
            return System.getProperty("user.dir");
        }
    }

    private static final class b {

        /* renamed from: a, reason: collision with root package name */
        private int f32264a;

        /* renamed from: b, reason: collision with root package name */
        private int f32265b;

        /* renamed from: c, reason: collision with root package name */
        private byte[][] f32266c;

        /* renamed from: d, reason: collision with root package name */
        private int f32267d;

        public b(int i10) {
            this(3, i10);
        }

        public byte[] a() {
            int i10 = this.f32267d;
            if (i10 <= 0) {
                return new byte[this.f32265b];
            }
            byte[][] bArr = this.f32266c;
            int i11 = i10 - 1;
            this.f32267d = i11;
            return bArr[i11];
        }

        public void b(byte[] bArr) {
            int i10 = this.f32267d;
            byte[][] bArr2 = this.f32266c;
            if (i10 < bArr2.length) {
                this.f32267d = i10 + 1;
                bArr2[i10] = bArr;
            }
        }

        public void c(int i10) {
            this.f32265b = i10;
            this.f32266c = new byte[this.f32264a][];
            this.f32267d = 0;
        }

        public b(int i10, int i11) {
            this.f32264a = i10;
            this.f32265b = i11;
            this.f32266c = new byte[i10][];
            this.f32267d = 0;
        }
    }

    private static final class c {

        /* renamed from: a, reason: collision with root package name */
        private final char[] f32268a;

        /* renamed from: b, reason: collision with root package name */
        private final boolean f32269b;

        public c(boolean z10, int i10) {
            this.f32269b = z10;
            this.f32268a = new char[i10];
        }
    }

    private static final class d {

        /* renamed from: a, reason: collision with root package name */
        private c[] f32270a;

        /* renamed from: b, reason: collision with root package name */
        private c[] f32271b;

        /* renamed from: c, reason: collision with root package name */
        private int f32272c;

        /* renamed from: d, reason: collision with root package name */
        private int f32273d;

        /* renamed from: e, reason: collision with root package name */
        private int f32274e;

        /* renamed from: f, reason: collision with root package name */
        private int f32275f;

        /* renamed from: g, reason: collision with root package name */
        private int f32276g;

        public d(int i10, int i11) {
            this(3, i10, i11);
        }

        private void b() {
            int i10 = this.f32274e;
            this.f32270a = new c[i10];
            this.f32271b = new c[i10];
            this.f32275f = -1;
            this.f32276g = -1;
        }

        public c a(boolean z10) {
            if (z10) {
                int i10 = this.f32276g;
                if (i10 <= -1) {
                    return new c(true, this.f32272c);
                }
                c[] cVarArr = this.f32271b;
                this.f32276g = i10 - 1;
                return cVarArr[i10];
            }
            int i11 = this.f32275f;
            if (i11 <= -1) {
                return new c(false, this.f32273d);
            }
            c[] cVarArr2 = this.f32270a;
            this.f32275f = i11 - 1;
            return cVarArr2[i11];
        }

        public void c(c cVar) {
            if (cVar.f32269b) {
                int i10 = this.f32276g;
                c[] cVarArr = this.f32271b;
                if (i10 < cVarArr.length - 1) {
                    int i11 = i10 + 1;
                    this.f32276g = i11;
                    cVarArr[i11] = cVar;
                    return;
                }
                return;
            }
            int i12 = this.f32275f;
            c[] cVarArr2 = this.f32270a;
            if (i12 < cVarArr2.length - 1) {
                int i13 = i12 + 1;
                this.f32275f = i13;
                cVarArr2[i13] = cVar;
            }
        }

        public void d(int i10) {
            this.f32272c = i10;
            this.f32271b = new c[this.f32274e];
            this.f32276g = -1;
        }

        public d(int i10, int i11, int i12) {
            this.f32272c = i11;
            this.f32273d = i12;
            this.f32274e = i10;
            b();
        }
    }

    private static class e {

        /* renamed from: e, reason: collision with root package name */
        public static final e f32277e = new e("UTF-8", null, false);

        /* renamed from: f, reason: collision with root package name */
        public static final e f32278f = new e("UTF-8", null, true);

        /* renamed from: g, reason: collision with root package name */
        public static final e f32279g;

        /* renamed from: h, reason: collision with root package name */
        public static final e f32280h;

        /* renamed from: i, reason: collision with root package name */
        public static final e f32281i;

        /* renamed from: j, reason: collision with root package name */
        public static final e f32282j;

        /* renamed from: k, reason: collision with root package name */
        public static final e f32283k;

        /* renamed from: l, reason: collision with root package name */
        public static final e f32284l;

        /* renamed from: m, reason: collision with root package name */
        public static final e f32285m;

        /* renamed from: n, reason: collision with root package name */
        public static final e f32286n;

        /* renamed from: a, reason: collision with root package name */
        public final String f32287a;

        /* renamed from: b, reason: collision with root package name */
        public final String f32288b;

        /* renamed from: c, reason: collision with root package name */
        public final Boolean f32289c;

        /* renamed from: d, reason: collision with root package name */
        public final boolean f32290d;

        static {
            Boolean bool = Boolean.TRUE;
            f32279g = new e("UTF-16BE", "UTF-16", bool, false);
            f32280h = new e("UTF-16BE", "UTF-16", bool, true);
            Boolean bool2 = Boolean.FALSE;
            f32281i = new e("UTF-16LE", "UTF-16", bool2, false);
            f32282j = new e("UTF-16LE", "UTF-16", bool2, true);
            f32283k = new e("ISO-10646-UCS-4", bool, false);
            f32284l = new e("ISO-10646-UCS-4", bool2, false);
            f32285m = new e("ISO-10646-UCS-4", null, false);
            f32286n = new e("CP037", null, false);
        }

        private e(String str, Boolean bool, boolean z10) {
            this(str, str, bool, z10);
        }

        private e(String str, String str2, Boolean bool, boolean z10) {
            this.f32287a = str;
            this.f32288b = str2;
            this.f32289c = bool;
            this.f32290d = z10;
        }
    }

    public static abstract class f {

        /* renamed from: a, reason: collision with root package name */
        public String f32291a;

        /* renamed from: b, reason: collision with root package name */
        public boolean f32292b;

        public f(String str, boolean z10) {
            this.f32291a = str;
            this.f32292b = z10;
        }

        public boolean a() {
            return this.f32292b;
        }

        public abstract boolean b();

        public abstract boolean c();
    }

    protected static class g extends f {

        /* renamed from: c, reason: collision with root package name */
        public ic.i f32293c;

        /* renamed from: d, reason: collision with root package name */
        public String f32294d;

        public g(String str, ic.i iVar, String str2, boolean z10) {
            super(str, z10);
            this.f32293c = iVar;
            this.f32294d = str2;
        }

        @Override // ob.l.f
        public final boolean b() {
            return true;
        }

        @Override // ob.l.f
        public final boolean c() {
            return this.f32294d != null;
        }
    }

    protected static class h extends f {

        /* renamed from: c, reason: collision with root package name */
        public String f32295c;

        /* renamed from: d, reason: collision with root package name */
        public int f32296d;

        public h(String str, String str2, boolean z10) {
            super(str, z10);
            this.f32295c = str2;
        }

        @Override // ob.l.f
        public final boolean b() {
            return false;
        }

        @Override // ob.l.f
        public final boolean c() {
            return false;
        }

        public h(String str, String str2, boolean z10, int i10) {
            this(str, str2, z10);
            this.f32296d = i10;
        }
    }

    protected final class i extends InputStream {

        /* renamed from: a, reason: collision with root package name */
        private InputStream f32297a;

        /* renamed from: b, reason: collision with root package name */
        private byte[] f32298b = new byte[64];

        /* renamed from: c, reason: collision with root package name */
        private int f32299c = 0;

        /* renamed from: d, reason: collision with root package name */
        private int f32300d = -1;

        /* renamed from: e, reason: collision with root package name */
        private int f32301e = 0;

        /* renamed from: f, reason: collision with root package name */
        private int f32302f = 0;

        /* renamed from: g, reason: collision with root package name */
        private int f32303g = 0;

        public i(InputStream inputStream) {
            this.f32297a = inputStream;
        }

        public int a() {
            int i10 = this.f32301e;
            byte[] bArr = this.f32298b;
            if (i10 == bArr.length) {
                byte[] bArr2 = new byte[i10 << 1];
                System.arraycopy(bArr, 0, bArr2, 0, i10);
                this.f32298b = bArr2;
            }
            int read = this.f32297a.read();
            if (read == -1) {
                this.f32300d = this.f32301e;
                return -1;
            }
            byte[] bArr3 = this.f32298b;
            int i11 = this.f32302f;
            this.f32302f = i11 + 1;
            bArr3[i11] = (byte) read;
            this.f32301e++;
            return read & j3.f23711c;
        }

        @Override // java.io.InputStream
        public int available() {
            int i10 = this.f32302f;
            int i11 = this.f32301e;
            int i12 = i10 - i11;
            if (i12 != 0) {
                return i12;
            }
            if (i11 == this.f32300d) {
                return -1;
            }
            if (l.this.f32261x.f32320r) {
                return this.f32297a.available();
            }
            return 0;
        }

        @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            InputStream inputStream = this.f32297a;
            if (inputStream != null) {
                inputStream.close();
                this.f32297a = null;
            }
        }

        @Override // java.io.InputStream
        public void mark(int i10) {
            this.f32303g = this.f32301e;
        }

        @Override // java.io.InputStream
        public boolean markSupported() {
            return true;
        }

        @Override // java.io.InputStream
        public int read() {
            int i10 = this.f32301e;
            if (i10 < this.f32302f) {
                byte[] bArr = this.f32298b;
                this.f32301e = i10 + 1;
                return bArr[i10] & UnsignedBytes.MAX_VALUE;
            }
            if (i10 == this.f32300d) {
                return -1;
            }
            return l.this.f32261x.f32320r ? this.f32297a.read() : a();
        }

        @Override // java.io.InputStream
        public void reset() {
            this.f32301e = this.f32303g;
        }

        @Override // java.io.InputStream
        public long skip(long j10) {
            if (j10 <= 0) {
                return 0L;
            }
            int i10 = this.f32302f;
            int i11 = this.f32301e;
            int i12 = i10 - i11;
            if (i12 == 0) {
                if (i11 == this.f32300d) {
                    return 0L;
                }
                return this.f32297a.skip(j10);
            }
            long j11 = i12;
            if (j10 <= j11) {
                this.f32301e = (int) (i11 + j10);
                return j10;
            }
            int i13 = i11 + i12;
            this.f32301e = i13;
            if (i13 == this.f32300d) {
                return j11;
            }
            return this.f32297a.skip(j10 - j11) + j11;
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr, int i10, int i11) {
            int i12 = this.f32302f;
            int i13 = this.f32301e;
            int i14 = i12 - i13;
            if (i14 != 0) {
                if (i11 >= i14) {
                    i11 = i14;
                } else if (i11 <= 0) {
                    return 0;
                }
                if (bArr != null) {
                    System.arraycopy(this.f32298b, i13, bArr, i10, i11);
                }
                this.f32301e += i11;
                return i11;
            }
            if (i13 == this.f32300d) {
                return -1;
            }
            if (l.this.f32261x.f32320r) {
                return this.f32297a.read(bArr, i10, i11);
            }
            int a10 = a();
            if (a10 == -1) {
                this.f32300d = this.f32301e;
                return -1;
            }
            bArr[i10] = (byte) a10;
            return 1;
        }
    }

    public class j extends f {

        /* renamed from: c, reason: collision with root package name */
        public InputStream f32305c;

        /* renamed from: d, reason: collision with root package name */
        public Reader f32306d;

        /* renamed from: e, reason: collision with root package name */
        public ic.i f32307e;

        /* renamed from: f, reason: collision with root package name */
        public int f32308f;

        /* renamed from: g, reason: collision with root package name */
        public int f32309g;

        /* renamed from: h, reason: collision with root package name */
        public String f32310h;

        /* renamed from: i, reason: collision with root package name */
        boolean f32311i;

        /* renamed from: j, reason: collision with root package name */
        public String f32312j;

        /* renamed from: k, reason: collision with root package name */
        public boolean f32313k;

        /* renamed from: l, reason: collision with root package name */
        public boolean f32314l;

        /* renamed from: m, reason: collision with root package name */
        public char[] f32315m;

        /* renamed from: n, reason: collision with root package name */
        public int f32316n;

        /* renamed from: o, reason: collision with root package name */
        public int f32317o;

        /* renamed from: p, reason: collision with root package name */
        public int f32318p;

        /* renamed from: q, reason: collision with root package name */
        public int f32319q;

        /* renamed from: r, reason: collision with root package name */
        public boolean f32320r;

        /* renamed from: s, reason: collision with root package name */
        private c f32321s;

        /* renamed from: t, reason: collision with root package name */
        private byte[] f32322t;

        public j(String str, ic.i iVar, InputStream inputStream, Reader reader, byte[] bArr, String str2, boolean z10, boolean z11, boolean z12) {
            super(str, l.this.f32252o);
            this.f32308f = 1;
            this.f32309g = 1;
            this.f32311i = false;
            this.f32312j = "1.0";
            this.f32315m = null;
            this.f32307e = iVar;
            this.f32305c = inputStream;
            this.f32306d = reader;
            this.f32310h = str2;
            this.f32313k = z10;
            this.f32320r = z11;
            this.f32314l = z12;
            c a10 = l.this.E.a(z12);
            this.f32321s = a10;
            this.f32315m = a10.f32268a;
            this.f32322t = bArr;
        }

        @Override // ob.l.f
        public final boolean b() {
            return this.f32314l;
        }

        @Override // ob.l.f
        public final boolean c() {
            return false;
        }

        public int f() {
            for (int size = l.this.f32260w.size() - 1; size >= 0; size--) {
                j jVar = (j) l.this.f32260w.elementAt(size);
                if (jVar.b()) {
                    return jVar.f32317o + (jVar.f32316n - jVar.f32318p);
                }
            }
            return -1;
        }

        public int g() {
            for (int size = l.this.f32260w.size() - 1; size >= 0; size--) {
                j jVar = (j) l.this.f32260w.elementAt(size);
                if (jVar.b()) {
                    return jVar.f32309g;
                }
            }
            return -1;
        }

        public String h() {
            for (int size = l.this.f32260w.size() - 1; size >= 0; size--) {
                j jVar = (j) l.this.f32260w.elementAt(size);
                if (jVar.b()) {
                    return jVar.f32310h;
                }
            }
            return null;
        }

        public String i() {
            for (int size = l.this.f32260w.size() - 1; size >= 0; size--) {
                j jVar = (j) l.this.f32260w.elementAt(size);
                ic.i iVar = jVar.f32307e;
                if (iVar != null && iVar.e() != null) {
                    return jVar.f32307e.e();
                }
            }
            return null;
        }

        public int j() {
            for (int size = l.this.f32260w.size() - 1; size >= 0; size--) {
                j jVar = (j) l.this.f32260w.elementAt(size);
                if (jVar.b()) {
                    return jVar.f32308f;
                }
            }
            return -1;
        }

        public String k() {
            for (int size = l.this.f32260w.size() - 1; size >= 0; size--) {
                j jVar = (j) l.this.f32260w.elementAt(size);
                ic.i iVar = jVar.f32307e;
                if (iVar != null && iVar.c() != null) {
                    return jVar.f32307e.c();
                }
            }
            return null;
        }

        public boolean l() {
            return this.f32311i;
        }

        public void m(boolean z10) {
            this.f32311i = z10;
        }

        public void n(InputStream inputStream, String str, Boolean bool) {
            l.this.D = this.f32322t;
            this.f32306d = l.this.o(inputStream, str, bool);
            this.f32322t = l.this.D;
        }

        public String toString() {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("name=\"");
            stringBuffer.append(this.f32291a);
            stringBuffer.append(JsonFactory.DEFAULT_QUOTE_CHAR);
            stringBuffer.append(",ch=");
            stringBuffer.append(this.f32315m);
            stringBuffer.append(",position=");
            stringBuffer.append(this.f32316n);
            stringBuffer.append(",count=");
            stringBuffer.append(this.f32319q);
            stringBuffer.append(",baseCharOffset=");
            stringBuffer.append(this.f32317o);
            stringBuffer.append(",startPosition=");
            stringBuffer.append(this.f32318p);
            return stringBuffer.toString();
        }
    }

    static {
        Boolean bool = Boolean.TRUE;
        Boolean bool2 = Boolean.FALSE;
        H = new Boolean[]{null, bool, bool, bool2, bool2, bool2};
        I = new String[]{"http://apache.org/xml/properties/internal/symbol-table", "http://apache.org/xml/properties/internal/error-reporter", "http://apache.org/xml/properties/internal/entity-resolver", "http://apache.org/xml/properties/internal/validation-manager", "http://apache.org/xml/properties/input-buffer-size", "http://apache.org/xml/properties/security-manager"};
        J = new Object[]{null, null, null, null, new Integer(2048), null};
        K = "[xml]".intern();
        L = "[dtd]".intern();
        O = new boolean[128];
        P = new char[128];
        Q = new char[128];
        R = new char[]{PolyshapeWriter.KEY_POINT, PolyshapeWriter.KEY_LINE, PolyshapeWriter.KEY_POLYGON, PolyshapeWriter.KEY_MULTIPOINT, PolyshapeWriter.KEY_CIRCLE, PolyshapeWriter.KEY_BOX, '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
        for (int i10 = 0; i10 <= 31; i10++) {
            O[i10] = true;
            char[] cArr = P;
            char[] cArr2 = R;
            cArr[i10] = cArr2[i10 >> 4];
            Q[i10] = cArr2[i10 & 15];
        }
        O[127] = true;
        P[127] = '7';
        Q[127] = 'F';
        char[] cArr3 = {PolyshapeWriter.KEY_SEPERATOR, '<', '>', '#', '%', JsonFactory.DEFAULT_QUOTE_CHAR, '{', '}', '|', IOUtils.DIR_SEPARATOR_WINDOWS, '^', '~', '[', ']', '`'};
        for (int i11 = 0; i11 < 15; i11++) {
            char c10 = cArr3[i11];
            O[c10] = true;
            char[] cArr4 = P;
            char[] cArr5 = R;
            cArr4[c10] = cArr5[c10 >> 4];
            Q[c10] = cArr5[c10 & 15];
        }
        S = new a();
    }

    public l() {
        this(null);
    }

    private static synchronized hc.r E() {
        char c10;
        char charAt;
        char upperCase;
        synchronized (l.class) {
            String str = "";
            try {
                str = (String) AccessController.doPrivileged(S);
            } catch (SecurityException unused) {
            }
            if (str.length() == 0) {
                return new hc.r("file", "", "", null, null);
            }
            if (N != null && str.equals(M)) {
                return N;
            }
            M = str;
            String replace = str.replace(File.separatorChar, '/');
            int length = replace.length();
            StringBuffer stringBuffer = new StringBuffer(length * 3);
            if (length >= 2 && replace.charAt(1) == ':' && (upperCase = Character.toUpperCase(replace.charAt(0))) >= 'A' && upperCase <= 'Z') {
                stringBuffer.append('/');
            }
            int i10 = 0;
            while (i10 < length && (charAt = replace.charAt(i10)) < 128) {
                if (O[charAt]) {
                    stringBuffer.append('%');
                    stringBuffer.append(P[charAt]);
                    stringBuffer.append(Q[charAt]);
                } else {
                    stringBuffer.append(charAt);
                }
                i10++;
            }
            if (i10 < length) {
                try {
                    for (byte b10 : replace.substring(i10).getBytes("UTF-8")) {
                        if (b10 < 0) {
                            int i11 = b10 + Ascii.NUL;
                            stringBuffer.append('%');
                            char[] cArr = R;
                            stringBuffer.append(cArr[i11 >> 4]);
                            c10 = cArr[i11 & 15];
                        } else if (O[b10]) {
                            stringBuffer.append('%');
                            stringBuffer.append(P[b10]);
                            c10 = Q[b10];
                        } else {
                            stringBuffer.append((char) b10);
                        }
                        stringBuffer.append(c10);
                    }
                } catch (UnsupportedEncodingException unused2) {
                    return new hc.r("file", "", replace, null, null);
                }
            }
            if (!replace.endsWith(o2.f23978c)) {
                stringBuffer.append('/');
            }
            hc.r rVar = new hc.r("file", "", stringBuffer.toString(), null, null);
            N = rVar;
            return rVar;
        }
    }

    static final void O(j jVar) {
    }

    private Reader l(InputStream inputStream) {
        if (this.D == null) {
            this.D = this.B.a();
        }
        return new sb.a(inputStream, this.D, this.f32245h.e("http://www.w3.org/TR/1998/REC-xml-19980210"), this.f32245h.d());
    }

    private Reader m(InputStream inputStream) {
        if (this.D == null) {
            this.D = this.B.a();
        }
        return new sb.b(inputStream, this.D);
    }

    private Reader p(InputStream inputStream, boolean z10) {
        byte[] bArr = this.D;
        if (bArr == null) {
            this.D = this.C.a();
        } else if (bArr.length == this.f32248k) {
            this.B.b(bArr);
            this.D = this.C.a();
        }
        return new sb.e(inputStream, this.D, z10, this.f32245h.e("http://www.w3.org/TR/1998/REC-xml-19980210"), this.f32245h.d());
    }

    private Reader q(InputStream inputStream) {
        if (this.D == null) {
            this.D = this.B.a();
        }
        return new sb.f(inputStream, this.D, this.f32245h.e("http://www.w3.org/TR/1998/REC-xml-19980210"), this.f32245h.d());
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0076 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0077  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String u(String str, String str2, boolean z10) {
        hc.r rVar;
        hc.r rVar2 = null;
        if (str == null) {
            return null;
        }
        if (z10) {
            return w(str, str2);
        }
        try {
            return v(str, str2);
        } catch (r.a unused) {
            if (str.length() == 0) {
                return str;
            }
            String x10 = x(str);
            if (str2 != null) {
                try {
                } catch (Exception unused2) {
                    if (rVar2 == null) {
                    }
                }
                if (str2.length() != 0 && !str2.equals(str)) {
                    try {
                        rVar = new hc.r(x(str2).trim());
                    } catch (r.a unused3) {
                        rVar = str2.indexOf(58) != -1 ? new hc.r("file", "", x(str2).trim(), null, null) : new hc.r(E(), x(str2));
                    }
                    rVar2 = new hc.r(rVar, x10.trim());
                    return rVar2 == null ? str : rVar2.toString();
                }
            }
            rVar = E();
            rVar2 = new hc.r(rVar, x10.trim());
            if (rVar2 == null) {
            }
        }
    }

    private static String v(String str, String str2) {
        hc.r E;
        hc.r rVar = new hc.r(str, true);
        if (rVar.q()) {
            if (rVar.h().length() > 1) {
                return str;
            }
            throw new r.a();
        }
        if (str2 == null || str2.length() == 0) {
            E = E();
        } else {
            E = new hc.r(str2, true);
            if (!E.q()) {
                E.a(E());
            }
        }
        rVar.a(E);
        return rVar.toString();
    }

    private static String w(String str, String str2) {
        hc.r E;
        hc.r rVar = new hc.r(str, true);
        if (rVar.q()) {
            return str;
        }
        if (str2 == null || str2.length() == 0) {
            E = E();
        } else {
            E = new hc.r(str2, true);
            if (!E.q()) {
                E.a(E());
            }
        }
        rVar.a(E);
        return rVar.toString();
    }

    protected static String x(String str) {
        String str2;
        String replace = str.replace(File.separatorChar, '/');
        StringBuffer stringBuffer = null;
        if (replace.length() >= 2) {
            char charAt = replace.charAt(1);
            if (charAt == ':') {
                char upperCase = Character.toUpperCase(replace.charAt(0));
                if (upperCase >= 'A' && upperCase <= 'Z') {
                    stringBuffer = new StringBuffer(replace.length() + 8);
                    str2 = "file:///";
                    stringBuffer.append(str2);
                }
            } else if (charAt == '/' && replace.charAt(0) == '/') {
                stringBuffer = new StringBuffer(replace.length() + 5);
                str2 = "file:";
                stringBuffer.append(str2);
            }
        }
        int indexOf = replace.indexOf(32);
        if (indexOf >= 0) {
            if (stringBuffer == null) {
                stringBuffer = new StringBuffer(replace.length());
            }
            for (int i10 = 0; i10 < indexOf; i10++) {
                stringBuffer.append(replace.charAt(i10));
            }
            stringBuffer.append("%20");
            for (int i11 = indexOf + 1; i11 < replace.length(); i11++) {
                if (replace.charAt(i11) == ' ') {
                    stringBuffer.append("%20");
                } else {
                    stringBuffer.append(replace.charAt(i11));
                }
            }
        } else {
            if (stringBuffer == null) {
                return replace;
            }
            stringBuffer.append(replace);
        }
        return stringBuffer.toString();
    }

    Hashtable A() {
        return this.f32259v;
    }

    protected e B(byte[] bArr, int i10) {
        if (i10 < 2) {
            return e.f32277e;
        }
        int i11 = bArr[0] & UnsignedBytes.MAX_VALUE;
        int i12 = bArr[1] & UnsignedBytes.MAX_VALUE;
        if (i11 == 254 && i12 == 255) {
            return e.f32280h;
        }
        if (i11 == 255 && i12 == 254) {
            return e.f32282j;
        }
        if (i10 < 3) {
            return e.f32277e;
        }
        int i13 = bArr[2] & UnsignedBytes.MAX_VALUE;
        if (i11 == 239 && i12 == 187 && i13 == 191) {
            return e.f32278f;
        }
        if (i10 < 4) {
            return e.f32277e;
        }
        int i14 = bArr[3] & UnsignedBytes.MAX_VALUE;
        return (i11 == 0 && i12 == 0 && i13 == 0 && i14 == 60) ? e.f32283k : (i11 == 60 && i12 == 0 && i13 == 0 && i14 == 0) ? e.f32284l : (i11 == 0 && i12 == 0 && i13 == 60 && i14 == 0) ? e.f32285m : (i11 == 0 && i12 == 60 && i13 == 0 && i14 == 0) ? e.f32285m : (i11 == 0 && i12 == 60 && i13 == 0 && i14 == 63) ? e.f32279g : (i11 == 60 && i12 == 0 && i13 == 63 && i14 == 0) ? e.f32281i : (i11 == 76 && i12 == 111 && i13 == 167 && i14 == 148) ? e.f32286n : e.f32277e;
    }

    public m C() {
        if (this.f32254q == null) {
            if (this.f32255r == null) {
                this.f32255r = new m();
            }
            this.f32255r.l(this.f32244g, this, this.f32245h);
            this.f32254q = this.f32255r;
        }
        return this.f32254q;
    }

    public int D(String str) {
        f fVar;
        if (str == null || str.length() <= 0 || str.charAt(0) != '%' || (fVar = (f) this.f32259v.get(str)) == null || fVar.b()) {
            return 0;
        }
        return ((h) fVar).f32296d;
    }

    @Override // kc.a
    public Object F(String str) {
        int i10 = 0;
        while (true) {
            String[] strArr = I;
            if (i10 >= strArr.length) {
                return null;
            }
            if (strArr[i10].equals(str)) {
                return J[i10];
            }
            i10++;
        }
    }

    final boolean G() {
        return this.f32251n;
    }

    public boolean H(String str) {
        return ((f) this.f32259v.get(str)) != null;
    }

    public boolean I(String str) {
        f fVar = (f) this.f32259v.get(str);
        if (fVar == null) {
            return false;
        }
        return fVar.a();
    }

    public boolean J(String str) {
        f fVar = (f) this.f32259v.get(str);
        if (fVar == null) {
            return false;
        }
        return fVar.b();
    }

    public boolean K(String str) {
        f fVar = (f) this.f32259v.get(str);
        if (fVar == null) {
            return false;
        }
        return fVar.c();
    }

    final void L() {
        this.f32251n = true;
    }

    @Override // kc.a
    public String[] M() {
        return (String[]) I.clone();
    }

    @Override // kc.a
    public String[] N() {
        return (String[]) G.clone();
    }

    public void P() {
        hc.o oVar = this.f32249l;
        this.f32257t = oVar != null ? oVar.a() : 0;
        this.f32250m = false;
        this.f32251n = false;
        this.f32259v.clear();
        this.f32260w.removeAllElements();
        this.f32258u = 0;
        this.f32261x = null;
        m mVar = this.f32255r;
        if (mVar != null) {
            mVar.l(this.f32244g, this, this.f32245h);
        }
        m mVar2 = this.f32256s;
        if (mVar2 != null) {
            mVar2.l(this.f32244g, this, this.f32245h);
        }
        Hashtable hashtable = this.f32262y;
        if (hashtable != null) {
            for (Map.Entry entry : hashtable.entrySet()) {
                this.f32259v.put(entry.getKey(), entry.getValue());
            }
        }
        this.f32253p = null;
    }

    public void Q(k kVar) {
        this.f32253p = kVar;
    }

    public void R(short s10) {
        m mVar;
        if (s10 == 1) {
            if (this.f32255r == null) {
                this.f32255r = new m();
            }
            this.f32255r.l(this.f32244g, this, this.f32245h);
            mVar = this.f32255r;
        } else {
            if (this.f32256s == null) {
                this.f32256s = new ob.e();
            }
            this.f32256s.l(this.f32244g, this, this.f32245h);
            mVar = this.f32256s;
        }
        this.f32254q = mVar;
        mVar.w(this.f32261x);
    }

    public void S(boolean z10) {
        this.f32250m = z10;
    }

    /* JADX WARN: Code restructure failed: missing block: B:114:0x017c, code lost:
    
        if (r5[3] == 60) goto L109;
     */
    /* JADX WARN: Code restructure failed: missing block: B:115:0x017e, code lost:
    
        r5 = java.lang.Boolean.TRUE;
     */
    /* JADX WARN: Code restructure failed: missing block: B:123:0x0190, code lost:
    
        if (r5[3] == 0) goto L118;
     */
    /* JADX WARN: Code restructure failed: missing block: B:124:0x0192, code lost:
    
        r5 = java.lang.Boolean.FALSE;
     */
    /* JADX WARN: Code restructure failed: missing block: B:145:0x01ce, code lost:
    
        if (r5[3] == 63) goto L109;
     */
    /* JADX WARN: Code restructure failed: missing block: B:152:0x01e4, code lost:
    
        if (r5[3] == 0) goto L118;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String T(String str, kc.k kVar, boolean z10, boolean z11) {
        String str2;
        i iVar;
        String str3;
        Reader reader;
        int i10;
        int i11;
        Boolean bool;
        Reader o10;
        Boolean bool2;
        int i12;
        Boolean bool3;
        String e10 = kVar.e();
        String f10 = kVar.f();
        String a10 = kVar.a();
        String d10 = kVar.d();
        int i13 = 0;
        boolean z12 = d10 != null;
        this.D = null;
        Reader c10 = kVar.c();
        String u10 = u(f10, a10, this.f32243f);
        String str4 = a10 == null ? u10 : a10;
        if (c10 == null) {
            InputStream b10 = kVar.b();
            if (b10 == null) {
                URLConnection openConnection = new URL(u10).openConnection();
                if (openConnection instanceof HttpURLConnection) {
                    InputStream inputStream = openConnection.getInputStream();
                    String url = openConnection.getURL().toString();
                    if (!url.equals(u10)) {
                        f10 = url;
                        u10 = f10;
                    }
                    b10 = inputStream;
                } else {
                    b10 = openConnection.getInputStream();
                }
            }
            i iVar2 = new i(b10);
            if (d10 == null) {
                byte[] bArr = new byte[4];
                while (i13 < 4) {
                    bArr[i13] = (byte) iVar2.a();
                    i13++;
                }
                if (i13 == 4) {
                    e B = B(bArr, i13);
                    String str5 = B.f32287a;
                    String str6 = B.f32288b;
                    Boolean bool4 = B.f32289c;
                    iVar2.reset();
                    if (B.f32290d) {
                        if (str6 == "UTF-8") {
                            iVar2.skip(3L);
                        } else if (str6 == "UTF-16") {
                            iVar2.skip(2L);
                        }
                    }
                    o10 = o(iVar2, str6, bool4);
                    d10 = str5;
                    str2 = f10;
                    reader = o10;
                    str3 = d10;
                    iVar = iVar2;
                }
                o10 = o(iVar2, d10, null);
                str2 = f10;
                reader = o10;
                str3 = d10;
                iVar = iVar2;
            } else {
                d10 = d10.toUpperCase(Locale.ENGLISH);
                if (d10.equals("UTF-8")) {
                    int[] iArr = new int[3];
                    int i14 = 0;
                    while (i14 < 3) {
                        int a11 = iVar2.a();
                        iArr[i14] = a11;
                        if (a11 == -1) {
                            break;
                        }
                        i14++;
                    }
                    if (i14 != 3 || iArr[0] != 239 || iArr[1] != 187 || iArr[2] != 191) {
                        iVar2.reset();
                    }
                    o10 = o(iVar2, "UTF-8", null);
                } else if (d10.equals("UTF-16")) {
                    int[] iArr2 = new int[4];
                    int i15 = 0;
                    for (int i16 = 4; i15 < i16; i16 = 4) {
                        int a12 = iVar2.a();
                        iArr2[i15] = a12;
                        if (a12 == -1) {
                            break;
                        }
                        i15++;
                    }
                    iVar2.reset();
                    if (i15 >= 2) {
                        int i17 = iArr2[0];
                        int i18 = iArr2[1];
                        if (i17 == 254 && i18 == 255) {
                            bool2 = Boolean.TRUE;
                        } else if (i17 == 255 && i18 == 254) {
                            bool2 = Boolean.FALSE;
                        } else if (i15 == 4) {
                            int i19 = iArr2[2];
                            int i20 = iArr2[3];
                            if (i17 == 0 && i18 == 60 && i19 == 0) {
                                i12 = 63;
                                if (i20 == 63) {
                                    bool3 = Boolean.TRUE;
                                    bool2 = (i17 != 60 && i18 == 0 && i19 == i12 && i20 == 0) ? Boolean.FALSE : bool3;
                                    o10 = o(iVar2, "UTF-16", bool2);
                                }
                            } else {
                                i12 = 63;
                            }
                            bool3 = null;
                            if (i17 != 60) {
                            }
                            o10 = o(iVar2, "UTF-16", bool2);
                        }
                        iVar2.skip(2L);
                        o10 = o(iVar2, "UTF-16", bool2);
                    }
                    bool2 = null;
                    o10 = o(iVar2, "UTF-16", bool2);
                } else {
                    if (d10.equals("ISO-10646-UCS-4")) {
                        int[] iArr3 = new int[4];
                        int i21 = 0;
                        while (i21 < 4) {
                            int a13 = iVar2.a();
                            iArr3[i21] = a13;
                            if (a13 == -1) {
                                break;
                            }
                            i21++;
                        }
                        iVar2.reset();
                        if (i21 == 4) {
                            int i22 = iArr3[0];
                            int i23 = (i22 == 0 && iArr3[1] == 0 && iArr3[2] == 0) ? 60 : 60;
                            if (i22 == i23) {
                                if (iArr3[1] == 0) {
                                    if (iArr3[2] == 0) {
                                    }
                                }
                            }
                        }
                        bool = null;
                    } else {
                        if (d10.equals("ISO-10646-UCS-2")) {
                            int[] iArr4 = new int[4];
                            int i24 = 0;
                            while (i24 < 4) {
                                int a14 = iVar2.a();
                                iArr4[i24] = a14;
                                if (a14 == -1) {
                                    break;
                                }
                                i24++;
                            }
                            iVar2.reset();
                            if (i24 == 4) {
                                int i25 = iArr4[0];
                                if (i25 == 0) {
                                    i10 = 60;
                                    i11 = (iArr4[1] == 60 && iArr4[2] == 0) ? 63 : 63;
                                } else {
                                    i10 = 60;
                                }
                                if (i25 == i10) {
                                    if (iArr4[1] == 0) {
                                        if (iArr4[2] == i11) {
                                        }
                                    }
                                }
                            }
                            bool = null;
                        }
                        o10 = o(iVar2, d10, null);
                    }
                    o10 = o(iVar2, d10, bool);
                }
                str2 = f10;
                reader = o10;
                str3 = d10;
                iVar = iVar2;
            }
        } else {
            str2 = f10;
            iVar = null;
            str3 = d10;
            reader = c10;
        }
        String str7 = u10;
        this.F.push(reader);
        j jVar = this.f32261x;
        if (jVar != null) {
            this.f32260w.push(jVar);
        }
        j jVar2 = new j(str, new w(e10, str2, str4, str7), iVar, reader, this.D, str3, z10, false, z11);
        this.f32261x = jVar2;
        jVar2.m(z12);
        this.f32254q.w(this.f32261x);
        this.f32263z.m(e10, str2, str4, str7);
        return str3;
    }

    public void U(kc.k kVar) {
        W(L, kVar, false, true);
    }

    public void V(kc.k kVar) {
        W(K, kVar, false, true);
    }

    public void W(String str, kc.k kVar, boolean z10, boolean z11) {
        String T = T(str, kVar, z10, z11);
        if (this.f32249l != null) {
            int D = this.f32258u + D(str);
            this.f32258u = D + 1;
            int i10 = this.f32257t;
            if (D > i10) {
                this.f32245h.j("http://www.w3.org/TR/1998/REC-xml-19980210", "EntityExpansionLimitExceeded", new Object[]{new Integer(i10)}, (short) 2);
                this.f32258u = 0;
            }
        }
        k kVar2 = this.f32253p;
        if (kVar2 != null) {
            kVar2.e(str, this.f32263z, T, null);
        }
    }

    public void X(String str, boolean z10) {
        ub.c cVar;
        f fVar = (f) this.f32259v.get(str);
        if (fVar == null) {
            if (this.f32253p != null) {
                this.f32263z.j();
                this.A.i();
                ic.a aVar = this.A;
                Boolean bool = Boolean.TRUE;
                aVar.j("ENTITY_SKIPPED", bool);
                this.f32253p.e(str, this.f32263z, null, this.A);
                this.A.i();
                this.A.j("ENTITY_SKIPPED", bool);
                this.f32253p.a(str, this.A);
                return;
            }
            return;
        }
        boolean b10 = fVar.b();
        if (b10 && ((cVar = this.f32247j) == null || !cVar.b())) {
            boolean c10 = fVar.c();
            boolean startsWith = str.startsWith("%");
            boolean z11 = !startsWith;
            if (c10 || ((z11 && !this.f32239b) || (startsWith && !this.f32240c))) {
                if (this.f32253p != null) {
                    this.f32263z.j();
                    g gVar = (g) fVar;
                    ic.i iVar = gVar.f32293c;
                    String c11 = iVar != null ? iVar.c() : null;
                    ic.i iVar2 = gVar.f32293c;
                    String d10 = iVar2 != null ? iVar2.d() : null;
                    String u10 = u(c11, d10, false);
                    w wVar = this.f32263z;
                    ic.i iVar3 = gVar.f32293c;
                    wVar.m(iVar3 != null ? iVar3.a() : null, c11, d10, u10);
                    this.A.i();
                    ic.a aVar2 = this.A;
                    Boolean bool2 = Boolean.TRUE;
                    aVar2.j("ENTITY_SKIPPED", bool2);
                    this.f32253p.e(str, this.f32263z, null, this.A);
                    this.A.i();
                    this.A.j("ENTITY_SKIPPED", bool2);
                    this.f32253p.a(str, this.A);
                    return;
                }
                return;
            }
        }
        int size = this.f32260w.size();
        int i10 = size;
        while (i10 >= 0) {
            if ((i10 == size ? this.f32261x : (f) this.f32260w.elementAt(i10)).f32291a == str) {
                StringBuffer stringBuffer = new StringBuffer(str);
                for (int i11 = i10 + 1; i11 < size; i11++) {
                    f fVar2 = (f) this.f32260w.elementAt(i11);
                    stringBuffer.append(" -> ");
                    stringBuffer.append(fVar2.f32291a);
                }
                stringBuffer.append(" -> ");
                stringBuffer.append(this.f32261x.f32291a);
                stringBuffer.append(" -> ");
                stringBuffer.append(str);
                this.f32245h.j("http://www.w3.org/TR/1998/REC-xml-19980210", "RecursiveReference", new Object[]{str, stringBuffer.toString()}, (short) 2);
                if (this.f32253p != null) {
                    this.f32263z.j();
                    if (b10) {
                        g gVar2 = (g) fVar;
                        ic.i iVar4 = gVar2.f32293c;
                        String c12 = iVar4 != null ? iVar4.c() : null;
                        ic.i iVar5 = gVar2.f32293c;
                        String d11 = iVar5 != null ? iVar5.d() : null;
                        String u11 = u(c12, d11, false);
                        w wVar2 = this.f32263z;
                        ic.i iVar6 = gVar2.f32293c;
                        wVar2.m(iVar6 != null ? iVar6.a() : null, c12, d11, u11);
                    }
                    this.A.i();
                    ic.a aVar3 = this.A;
                    Boolean bool3 = Boolean.TRUE;
                    aVar3.j("ENTITY_SKIPPED", bool3);
                    this.f32253p.e(str, this.f32263z, null, this.A);
                    this.A.i();
                    this.A.j("ENTITY_SKIPPED", bool3);
                    this.f32253p.a(str, this.A);
                    return;
                }
                return;
            }
            i10--;
        }
        W(str, b10 ? a(((g) fVar).f32293c) : new kc.k((String) null, (String) null, (String) null, new StringReader(((h) fVar).f32295c), (String) null), z10, b10);
    }

    public void Y() {
        this.f32252o = true;
    }

    @Override // kc.i
    public kc.k a(ic.i iVar) {
        j jVar;
        ic.i iVar2;
        kc.k kVar = null;
        if (iVar == null) {
            return null;
        }
        String a10 = iVar.a();
        String c10 = iVar.c();
        String d10 = iVar.d();
        String e10 = iVar.e();
        boolean z10 = (d10 != null || (jVar = this.f32261x) == null || (iVar2 = jVar.f32307e) == null || (d10 = iVar2.e()) == null) ? e10 == null : true;
        if (this.f32246i != null) {
            if (z10) {
                e10 = u(c10, d10, false);
            }
            iVar.g(d10);
            iVar.h(e10);
            kVar = this.f32246i.a(iVar);
        }
        return kVar == null ? new kc.k(a10, c10, d10) : kVar;
    }

    @Override // kc.a
    public void b(String str, Object obj) {
        Integer num;
        if (str.startsWith("http://apache.org/xml/properties/")) {
            int length = str.length() - 33;
            if (length == 21 && str.endsWith("internal/symbol-table")) {
                this.f32244g = (hc.q) obj;
                return;
            }
            if (length == 23 && str.endsWith("internal/error-reporter")) {
                this.f32245h = (n) obj;
                return;
            }
            if (length == 24 && str.endsWith("internal/entity-resolver")) {
                this.f32246i = (kc.i) obj;
                return;
            }
            if (length == 17 && str.endsWith("input-buffer-size") && (num = (Integer) obj) != null && num.intValue() > 64) {
                int intValue = num.intValue();
                this.f32248k = intValue;
                this.f32254q.v(intValue);
                this.B.c(this.f32248k);
                this.C.c(this.f32248k << 1);
                this.E.d(this.f32248k);
            }
            if (length == 16 && str.endsWith("security-manager")) {
                hc.o oVar = (hc.o) obj;
                this.f32249l = oVar;
                this.f32257t = oVar != null ? oVar.a() : 0;
            }
        }
    }

    @Override // kc.a
    public void f(String str, boolean z10) {
        if (str.startsWith("http://apache.org/xml/features/") && str.length() - 31 == 20 && str.endsWith("allow-java-encodings")) {
            this.f32241d = z10;
        }
    }

    public void h(String str, String str2, String str3, String str4) {
        j jVar;
        ic.i iVar;
        if (this.f32259v.containsKey(str)) {
            if (this.f32242e) {
                this.f32245h.j("http://www.w3.org/TR/1998/REC-xml-19980210", "MSG_DUPLICATE_ENTITY_DEFINITION", new Object[]{str}, (short) 0);
                return;
            }
            return;
        }
        if (str4 == null) {
            int size = this.f32260w.size();
            if (size == 0 && (jVar = this.f32261x) != null && (iVar = jVar.f32307e) != null) {
                str4 = iVar.e();
            }
            int i10 = size - 1;
            while (true) {
                if (i10 >= 0) {
                    j jVar2 = (j) this.f32260w.elementAt(i10);
                    ic.i iVar2 = jVar2.f32307e;
                    if (iVar2 != null && iVar2.e() != null) {
                        str4 = jVar2.f32307e.e();
                        break;
                    }
                    i10--;
                } else {
                    break;
                }
            }
        }
        String str5 = str4;
        this.f32259v.put(str, new g(str, new v(str, str2, str3, str5, u(str3, str5, false)), null, this.f32252o));
    }

    public void i(String str, String str2, int i10) {
        if (!this.f32259v.containsKey(str)) {
            this.f32259v.put(str, new h(str, str2, this.f32252o, i10));
        } else if (this.f32242e) {
            this.f32245h.j("http://www.w3.org/TR/1998/REC-xml-19980210", "MSG_DUPLICATE_ENTITY_DEFINITION", new Object[]{str}, (short) 0);
        }
    }

    public void j(String str, String str2, String str3, String str4, String str5) {
        if (!this.f32259v.containsKey(str)) {
            this.f32259v.put(str, new g(str, new v(str, str2, str3, str4, null), str5, this.f32252o));
        } else if (this.f32242e) {
            this.f32245h.j("http://www.w3.org/TR/1998/REC-xml-19980210", "MSG_DUPLICATE_ENTITY_DEFINITION", new Object[]{str}, (short) 0);
        }
    }

    public void k() {
        for (int size = this.F.size() - 1; size >= 0; size--) {
            try {
                ((Reader) this.F.pop()).close();
            } catch (IOException unused) {
            }
        }
    }

    @Override // kc.a
    public Boolean n(String str) {
        int i10 = 0;
        while (true) {
            String[] strArr = G;
            if (i10 >= strArr.length) {
                return null;
            }
            if (strArr[i10].equals(str)) {
                return H[i10];
            }
            i10++;
        }
    }

    protected Reader o(InputStream inputStream, String str, Boolean bool) {
        if (str == "UTF-8" || str == null) {
            return q(inputStream);
        }
        if (str == "UTF-16" && bool != null) {
            return p(inputStream, bool.booleanValue());
        }
        String upperCase = str.toUpperCase(Locale.ENGLISH);
        if (upperCase.equals("UTF-8")) {
            return q(inputStream);
        }
        if (upperCase.equals("UTF-16BE")) {
            return p(inputStream, true);
        }
        if (upperCase.equals("UTF-16LE")) {
            return p(inputStream, false);
        }
        if (upperCase.equals("ISO-10646-UCS-4")) {
            if (bool != null) {
                return bool.booleanValue() ? new sb.d(inputStream, (short) 8) : new sb.d(inputStream, (short) 4);
            }
            this.f32245h.j("http://www.w3.org/TR/1998/REC-xml-19980210", "EncodingByteOrderUnsupported", new Object[]{str}, (short) 2);
        }
        if (upperCase.equals("ISO-10646-UCS-2")) {
            if (bool != null) {
                return bool.booleanValue() ? new sb.d(inputStream, (short) 2) : new sb.d(inputStream, (short) 1);
            }
            this.f32245h.j("http://www.w3.org/TR/1998/REC-xml-19980210", "EncodingByteOrderUnsupported", new Object[]{str}, (short) 2);
        }
        boolean o10 = u.o(str);
        boolean p10 = u.p(str);
        if (!o10 || (this.f32241d && !p10)) {
            this.f32245h.j("http://www.w3.org/TR/1998/REC-xml-19980210", "EncodingDeclInvalid", new Object[]{str}, (short) 2);
            return m(inputStream);
        }
        String a10 = hc.e.a(upperCase);
        if (a10 == null) {
            if (!this.f32241d) {
                this.f32245h.j("http://www.w3.org/TR/1998/REC-xml-19980210", "EncodingDeclInvalid", new Object[]{str}, (short) 2);
                return m(inputStream);
            }
        } else {
            if (a10.equals("ASCII")) {
                return l(inputStream);
            }
            if (a10.equals("ISO8859_1")) {
                return m(inputStream);
            }
            str = a10;
        }
        return new InputStreamReader(inputStream, str);
    }

    @Override // kc.a
    public void r(kc.b bVar) {
        try {
            if (!bVar.e("http://apache.org/xml/features/internal/parser-settings")) {
                P();
                return;
            }
        } catch (kc.c unused) {
        }
        try {
            this.f32238a = bVar.e("http://xml.org/sax/features/validation");
        } catch (kc.c unused2) {
            this.f32238a = false;
        }
        try {
            this.f32239b = bVar.e("http://xml.org/sax/features/external-general-entities");
        } catch (kc.c unused3) {
            this.f32239b = true;
        }
        try {
            this.f32240c = bVar.e("http://xml.org/sax/features/external-parameter-entities");
        } catch (kc.c unused4) {
            this.f32240c = true;
        }
        try {
            this.f32241d = bVar.e("http://apache.org/xml/features/allow-java-encodings");
        } catch (kc.c unused5) {
            this.f32241d = false;
        }
        try {
            this.f32242e = bVar.e("http://apache.org/xml/features/warn-on-duplicate-entitydef");
        } catch (kc.c unused6) {
            this.f32242e = false;
        }
        try {
            this.f32243f = bVar.e("http://apache.org/xml/features/standard-uri-conformant");
        } catch (kc.c unused7) {
            this.f32243f = false;
        }
        this.f32244g = (hc.q) bVar.a("http://apache.org/xml/properties/internal/symbol-table");
        this.f32245h = (n) bVar.a("http://apache.org/xml/properties/internal/error-reporter");
        try {
            this.f32246i = (kc.i) bVar.a("http://apache.org/xml/properties/internal/entity-resolver");
        } catch (kc.c unused8) {
            this.f32246i = null;
        }
        try {
            this.f32247j = (ub.c) bVar.a("http://apache.org/xml/properties/internal/validation-manager");
        } catch (kc.c unused9) {
            this.f32247j = null;
        }
        try {
            this.f32249l = (hc.o) bVar.a("http://apache.org/xml/properties/security-manager");
        } catch (kc.c unused10) {
            this.f32249l = null;
        }
        P();
    }

    void s() {
        k kVar = this.f32253p;
        if (kVar != null) {
            kVar.a(this.f32261x.f32291a, null);
        }
        try {
            this.f32261x.f32306d.close();
        } catch (IOException unused) {
        }
        if (!this.F.isEmpty()) {
            this.F.pop();
        }
        this.E.c(this.f32261x.f32321s);
        if (this.f32261x.f32322t != null) {
            if (this.f32261x.f32322t.length == this.f32248k) {
                this.B.b(this.f32261x.f32322t);
            } else {
                this.C.b(this.f32261x.f32322t);
            }
        }
        j jVar = this.f32260w.size() > 0 ? (j) this.f32260w.pop() : null;
        this.f32261x = jVar;
        this.f32254q.w(jVar);
    }

    public void t() {
        this.f32252o = false;
    }

    public j y() {
        return this.f32261x;
    }

    public ic.i z() {
        return this.f32263z;
    }

    public l(l lVar) {
        this.f32239b = true;
        this.f32240c = true;
        this.f32248k = 2048;
        this.f32249l = null;
        this.f32252o = false;
        this.f32257t = 0;
        this.f32258u = 0;
        this.f32259v = new Hashtable();
        this.f32260w = new Stack();
        this.f32263z = new w();
        this.A = new hc.a();
        this.B = new b(this.f32248k);
        this.C = new b(this.f32248k << 1);
        this.D = null;
        this.E = new d(this.f32248k, 512);
        this.F = new Stack();
        this.f32262y = lVar != null ? lVar.A() : null;
        R((short) 1);
    }
}
