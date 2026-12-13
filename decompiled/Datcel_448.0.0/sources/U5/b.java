package U5;

import B.j;
import B2.v;
import U4.e;
import com.google.android.gms.dynamite.descriptors.com.google.firebase.auth.ModuleDescriptor;
import java.io.Closeable;
import java.io.EOFException;
import java.io.Reader;
import java.util.Arrays;
import java.util.Objects;
import org.apache.tika.fork.ContentHandlerProxy;
import org.apache.tika.pipes.PipesServer;

/* loaded from: classes.dex */
public class b implements Closeable {

    /* renamed from: A, reason: collision with root package name */
    public String[] f6811A;

    /* renamed from: B, reason: collision with root package name */
    public int[] f6812B;

    /* renamed from: a, reason: collision with root package name */
    public final Reader f6813a;

    /* renamed from: v, reason: collision with root package name */
    public long f6821v;

    /* renamed from: w, reason: collision with root package name */
    public int f6822w;

    /* renamed from: x, reason: collision with root package name */
    public String f6823x;

    /* renamed from: y, reason: collision with root package name */
    public int[] f6824y;

    /* renamed from: b, reason: collision with root package name */
    public boolean f6814b = false;

    /* renamed from: c, reason: collision with root package name */
    public final char[] f6815c = new char[1024];

    /* renamed from: d, reason: collision with root package name */
    public int f6816d = 0;

    /* renamed from: e, reason: collision with root package name */
    public int f6817e = 0;

    /* renamed from: f, reason: collision with root package name */
    public int f6818f = 0;

    /* renamed from: t, reason: collision with root package name */
    public int f6819t = 0;

    /* renamed from: u, reason: collision with root package name */
    public int f6820u = 0;

    /* renamed from: z, reason: collision with root package name */
    public int f6825z = 1;

    static {
        a.f6810a = new a();
    }

    public b(Reader reader) {
        int[] iArr = new int[32];
        this.f6824y = iArr;
        iArr[0] = 6;
        this.f6811A = new String[32];
        this.f6812B = new int[32];
        Objects.requireNonNull(reader, "in == null");
        this.f6813a = reader;
    }

    public final void A(char c3) {
        do {
            int i9 = this.f6816d;
            int i10 = this.f6817e;
            while (i9 < i10) {
                int i11 = i9 + 1;
                char c9 = this.f6815c[i9];
                if (c9 == c3) {
                    this.f6816d = i11;
                    return;
                }
                if (c9 == '\\') {
                    this.f6816d = i11;
                    z();
                    i9 = this.f6816d;
                    i10 = this.f6817e;
                } else {
                    if (c9 == '\n') {
                        this.f6818f++;
                        this.f6819t = i11;
                    }
                    i9 = i11;
                }
            }
            this.f6816d = i9;
        } while (g(1));
        E("Unterminated string");
        throw null;
    }

    public final void B() {
        char c3;
        do {
            if (this.f6816d >= this.f6817e && !g(1)) {
                return;
            }
            int i9 = this.f6816d;
            int i10 = i9 + 1;
            this.f6816d = i10;
            c3 = this.f6815c[i9];
            if (c3 == '\n') {
                this.f6818f++;
                this.f6819t = i10;
                return;
            }
        } while (c3 != '\r');
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x0048, code lost:
    
        c();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void C() {
        do {
            int i9 = 0;
            while (true) {
                int i10 = this.f6816d;
                if (i10 + i9 < this.f6817e) {
                    char c3 = this.f6815c[i10 + i9];
                    if (c3 != '\t' && c3 != '\n' && c3 != '\f' && c3 != '\r' && c3 != ' ') {
                        if (c3 != '#') {
                            if (c3 != ',') {
                                if (c3 != '/' && c3 != '=') {
                                    if (c3 != '{' && c3 != '}' && c3 != ':') {
                                        if (c3 != ';') {
                                            switch (c3) {
                                                case '[':
                                                case ']':
                                                    break;
                                                case '\\':
                                                    break;
                                                default:
                                                    i9++;
                                            }
                                            return;
                                        }
                                    }
                                }
                            }
                        }
                    }
                } else {
                    this.f6816d = i10 + i9;
                }
            }
            this.f6816d += i9;
            return;
        } while (g(1));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public void D() {
        int i9 = 0;
        do {
            int i10 = this.f6820u;
            if (i10 == 0) {
                i10 = d();
            }
            switch (i10) {
                case 1:
                    y(3);
                    i9++;
                    this.f6820u = 0;
                    break;
                case 2:
                    if (i9 == 0) {
                        this.f6811A[this.f6825z - 1] = null;
                    }
                    this.f6825z--;
                    i9--;
                    this.f6820u = 0;
                    break;
                case 3:
                    y(1);
                    i9++;
                    this.f6820u = 0;
                    break;
                case 4:
                    this.f6825z--;
                    i9--;
                    this.f6820u = 0;
                    break;
                case 5:
                case 6:
                case 7:
                case ModuleDescriptor.MODULE_VERSION /* 11 */:
                case 15:
                default:
                    this.f6820u = 0;
                    break;
                case 8:
                    A('\'');
                    this.f6820u = 0;
                    break;
                case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                    A('\"');
                    this.f6820u = 0;
                    break;
                case 10:
                    C();
                    this.f6820u = 0;
                    break;
                case 12:
                    A('\'');
                    if (i9 == 0) {
                        this.f6811A[this.f6825z - 1] = "<skipped>";
                    }
                    this.f6820u = 0;
                    break;
                case 13:
                    A('\"');
                    if (i9 == 0) {
                        this.f6811A[this.f6825z - 1] = "<skipped>";
                    }
                    this.f6820u = 0;
                    break;
                case 14:
                    C();
                    if (i9 == 0) {
                        this.f6811A[this.f6825z - 1] = "<skipped>";
                    }
                    this.f6820u = 0;
                    break;
                case 16:
                    this.f6816d += this.f6822w;
                    this.f6820u = 0;
                    break;
                case PipesServer.TIMEOUT_EXIT_CODE /* 17 */:
                    break;
            }
            return;
        } while (i9 > 0);
        int[] iArr = this.f6812B;
        int i11 = this.f6825z - 1;
        iArr[i11] = iArr[i11] + 1;
    }

    public final void E(String str) {
        StringBuilder b9 = j.b(str);
        b9.append(m());
        throw new d(b9.toString());
    }

    public void a() {
        int i9 = this.f6820u;
        if (i9 == 0) {
            i9 = d();
        }
        if (i9 == 3) {
            y(1);
            this.f6812B[this.f6825z - 1] = 0;
            this.f6820u = 0;
        } else {
            throw new IllegalStateException("Expected BEGIN_ARRAY but was " + e.r(x()) + m());
        }
    }

    public void b() {
        int i9 = this.f6820u;
        if (i9 == 0) {
            i9 = d();
        }
        if (i9 == 1) {
            y(3);
            this.f6820u = 0;
        } else {
            throw new IllegalStateException("Expected BEGIN_OBJECT but was " + e.r(x()) + m());
        }
    }

    public final void c() {
        if (this.f6814b) {
            return;
        }
        E("Use JsonReader.setLenient(true) to accept malformed JSON");
        throw null;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f6820u = 0;
        this.f6824y[0] = 8;
        this.f6825z = 1;
        this.f6813a.close();
    }

    /* JADX WARN: Code restructure failed: missing block: B:112:0x020f, code lost:
    
        if (l(r7) != false) goto L121;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x01a0, code lost:
    
        r8 = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0212, code lost:
    
        if (r11 != 2) goto L181;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0214, code lost:
    
        if (r14 == false) goto L173;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x021a, code lost:
    
        if (r1 != Long.MIN_VALUE) goto L174;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x021c, code lost:
    
        if (r17 == 0) goto L173;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0223, code lost:
    
        if (r1 != 0) goto L177;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0225, code lost:
    
        if (r17 != 0) goto L173;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0227, code lost:
    
        if (r17 == 0) goto L179;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x022a, code lost:
    
        r1 = -r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x022b, code lost:
    
        r24.f6821v = r1;
        r24.f6816d += r13;
        r10 = 15;
        r24.f6820u = 15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x021f, code lost:
    
        r8 = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0237, code lost:
    
        if (r11 == r8) goto L186;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x023a, code lost:
    
        if (r11 == 4) goto L186;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x023d, code lost:
    
        if (r11 != 7) goto L121;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x023f, code lost:
    
        r24.f6822w = r13;
        r10 = 16;
        r24.f6820u = 16;
     */
    /* JADX WARN: Removed duplicated region for block: B:178:0x02aa  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x017f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0267 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0268  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x00ea  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int d() {
        int s5;
        int i9;
        int s9;
        String str;
        String str2;
        int i10;
        char c3;
        int i11;
        int[] iArr = this.f6824y;
        int i12 = this.f6825z - 1;
        int i13 = iArr[i12];
        char[] cArr = this.f6815c;
        if (i13 == 1) {
            iArr[i12] = 2;
        } else if (i13 == 2) {
            int s10 = s(true);
            if (s10 != 44) {
                if (s10 != 59) {
                    if (s10 == 93) {
                        this.f6820u = 4;
                        return 4;
                    }
                    E("Unterminated array");
                    throw null;
                }
                c();
            }
        } else {
            if (i13 == 3 || i13 == 5) {
                iArr[i12] = 4;
                if (i13 == 5 && (s5 = s(true)) != 44) {
                    if (s5 != 59) {
                        if (s5 == 125) {
                            this.f6820u = 2;
                            return 2;
                        }
                        E("Unterminated object");
                        throw null;
                    }
                    c();
                }
                int s11 = s(true);
                if (s11 == 34) {
                    this.f6820u = 13;
                    return 13;
                }
                if (s11 == 39) {
                    c();
                    this.f6820u = 12;
                    return 12;
                }
                if (s11 == 125) {
                    if (i13 != 5) {
                        this.f6820u = 2;
                        return 2;
                    }
                    E("Expected name");
                    throw null;
                }
                c();
                this.f6816d--;
                if (l((char) s11)) {
                    this.f6820u = 14;
                    return 14;
                }
                E("Expected name");
                throw null;
            }
            if (i13 == 4) {
                iArr[i12] = 5;
                int s12 = s(true);
                if (s12 != 58) {
                    if (s12 != 61) {
                        E("Expected ':'");
                        throw null;
                    }
                    c();
                    if (this.f6816d < this.f6817e || g(1)) {
                        int i14 = this.f6816d;
                        if (cArr[i14] == '>') {
                            this.f6816d = i14 + 1;
                        }
                    }
                }
            } else {
                if (i13 != 6) {
                    if (i13 == 7) {
                        i9 = 0;
                        if (s(false) == -1) {
                            this.f6820u = 17;
                            return 17;
                        }
                        c();
                        this.f6816d--;
                    } else {
                        i9 = 0;
                        if (i13 == 8) {
                            throw new IllegalStateException("JsonReader is closed");
                        }
                    }
                    s9 = s(true);
                    if (s9 != 34) {
                        this.f6820u = 9;
                        return 9;
                    }
                    if (s9 == 39) {
                        c();
                        this.f6820u = 8;
                        return 8;
                    }
                    if (s9 != 44 && s9 != 59) {
                        if (s9 == 91) {
                            this.f6820u = 3;
                            return 3;
                        }
                        if (s9 != 93) {
                            if (s9 == 123) {
                                this.f6820u = 1;
                                return 1;
                            }
                            int i15 = this.f6816d - 1;
                            this.f6816d = i15;
                            char c9 = cArr[i15];
                            if (c9 == 't' || c9 == 'T') {
                                str = "true";
                                str2 = "TRUE";
                                i10 = 5;
                            } else if (c9 == 'f' || c9 == 'F') {
                                str = "false";
                                str2 = "FALSE";
                                i10 = 6;
                            } else {
                                if (c9 == 'n' || c9 == 'N') {
                                    str = "null";
                                    str2 = "NULL";
                                    i10 = 7;
                                }
                                i10 = i9;
                                if (i10 == 0) {
                                    return i10;
                                }
                                int i16 = this.f6816d;
                                int i17 = this.f6817e;
                                int i18 = i9;
                                int i19 = i18;
                                int i20 = i19;
                                int i21 = i16;
                                boolean z8 = true;
                                long j9 = 0;
                                while (true) {
                                    if (i21 + i19 == i17) {
                                        if (i19 == cArr.length) {
                                            break;
                                        }
                                        if (!g(i19 + 1)) {
                                            break;
                                        }
                                        i21 = this.f6816d;
                                        i17 = this.f6817e;
                                    }
                                    char c10 = cArr[i21 + i19];
                                    if (c10 != '+') {
                                        if (c10 == 'E' || c10 == 'e') {
                                            if (i18 != 2 && i18 != 4) {
                                                break;
                                            }
                                            i18 = 5;
                                            i19++;
                                        } else if (c10 != '-') {
                                            if (c10 == '.') {
                                                if (i18 != 2) {
                                                    break;
                                                }
                                                i18 = 3;
                                                i19++;
                                            } else {
                                                if (c10 < '0' || c10 > '9') {
                                                    break;
                                                }
                                                if (i18 == 1 || i18 == 0) {
                                                    j9 = -(c10 - '0');
                                                    i18 = 2;
                                                } else if (i18 == 2) {
                                                    if (j9 == 0) {
                                                        break;
                                                    }
                                                    long j10 = (10 * j9) - (c10 - '0');
                                                    z8 &= j9 > -922337203685477580L || (j9 == -922337203685477580L && j10 < j9);
                                                    j9 = j10;
                                                } else if (i18 == 3) {
                                                    i18 = 4;
                                                } else if (i18 == 5 || i18 == 6) {
                                                    i18 = 7;
                                                }
                                                i19++;
                                            }
                                        } else if (i18 == 0) {
                                            i18 = 1;
                                            i20 = 1;
                                            i19++;
                                        } else {
                                            if (i18 != 5) {
                                                break;
                                            }
                                            i18 = 6;
                                            i19++;
                                        }
                                        if (i11 == 0) {
                                            return i11;
                                        }
                                        if (!l(cArr[this.f6816d])) {
                                            E("Expected value");
                                            throw null;
                                        }
                                        c();
                                        this.f6820u = 10;
                                        return 10;
                                    }
                                    if (i18 != 5) {
                                        break;
                                    }
                                    i18 = 6;
                                    i19++;
                                }
                                i11 = 0;
                                if (i11 == 0) {
                                }
                            }
                            int length = str.length();
                            int i22 = 1;
                            while (true) {
                                if (i22 < length) {
                                    if ((this.f6816d + i22 >= this.f6817e && !g(i22 + 1)) || ((c3 = cArr[this.f6816d + i22]) != str.charAt(i22) && c3 != str2.charAt(i22))) {
                                        break;
                                    }
                                    i22++;
                                } else if ((this.f6816d + length >= this.f6817e && !g(length + 1)) || !l(cArr[this.f6816d + length])) {
                                    this.f6816d += length;
                                    this.f6820u = i10;
                                }
                            }
                            i10 = i9;
                            if (i10 == 0) {
                            }
                        } else if (i13 == 1) {
                            this.f6820u = 4;
                            return 4;
                        }
                    }
                    if (i13 != 1 && i13 != 2) {
                        E("Unexpected value");
                        throw null;
                    }
                    c();
                    this.f6816d--;
                    this.f6820u = 7;
                    return 7;
                }
                if (this.f6814b) {
                    s(true);
                    int i23 = this.f6816d;
                    this.f6816d = i23 - 1;
                    if (i23 + 4 <= this.f6817e || g(5)) {
                        int i24 = this.f6816d;
                        if (cArr[i24] == ')' && cArr[i24 + 1] == ']' && cArr[i24 + 2] == '}' && cArr[i24 + 3] == '\'' && cArr[i24 + 4] == '\n') {
                            this.f6816d = i24 + 5;
                        }
                    }
                }
                this.f6824y[this.f6825z - 1] = 7;
            }
        }
        i9 = 0;
        s9 = s(true);
        if (s9 != 34) {
        }
    }

    public void e() {
        int i9 = this.f6820u;
        if (i9 == 0) {
            i9 = d();
        }
        if (i9 != 4) {
            throw new IllegalStateException("Expected END_ARRAY but was " + e.r(x()) + m());
        }
        int i10 = this.f6825z;
        this.f6825z = i10 - 1;
        int[] iArr = this.f6812B;
        int i11 = i10 - 2;
        iArr[i11] = iArr[i11] + 1;
        this.f6820u = 0;
    }

    public void f() {
        int i9 = this.f6820u;
        if (i9 == 0) {
            i9 = d();
        }
        if (i9 != 2) {
            throw new IllegalStateException("Expected END_OBJECT but was " + e.r(x()) + m());
        }
        int i10 = this.f6825z;
        int i11 = i10 - 1;
        this.f6825z = i11;
        this.f6811A[i11] = null;
        int[] iArr = this.f6812B;
        int i12 = i10 - 2;
        iArr[i12] = iArr[i12] + 1;
        this.f6820u = 0;
    }

    public final boolean g(int i9) {
        int i10;
        int i11;
        int i12 = this.f6819t;
        int i13 = this.f6816d;
        this.f6819t = i12 - i13;
        int i14 = this.f6817e;
        char[] cArr = this.f6815c;
        if (i14 != i13) {
            int i15 = i14 - i13;
            this.f6817e = i15;
            System.arraycopy(cArr, i13, cArr, 0, i15);
        } else {
            this.f6817e = 0;
        }
        this.f6816d = 0;
        do {
            int i16 = this.f6817e;
            int read = this.f6813a.read(cArr, i16, cArr.length - i16);
            if (read == -1) {
                return false;
            }
            i10 = this.f6817e + read;
            this.f6817e = i10;
            if (this.f6818f == 0 && (i11 = this.f6819t) == 0 && i10 > 0 && cArr[0] == 65279) {
                this.f6816d++;
                this.f6819t = i11 + 1;
                i9++;
            }
        } while (i10 < i9);
        return true;
    }

    public String h() {
        return i(false);
    }

    public final String i(boolean z8) {
        StringBuilder sb = new StringBuilder("$");
        int i9 = 0;
        while (true) {
            int i10 = this.f6825z;
            if (i9 >= i10) {
                return sb.toString();
            }
            int i11 = this.f6824y[i9];
            if (i11 == 1 || i11 == 2) {
                int i12 = this.f6812B[i9];
                if (z8 && i12 > 0 && i9 == i10 - 1) {
                    i12--;
                }
                sb.append('[');
                sb.append(i12);
                sb.append(']');
            } else if (i11 == 3 || i11 == 4 || i11 == 5) {
                sb.append('.');
                String str = this.f6811A[i9];
                if (str != null) {
                    sb.append(str);
                }
            }
            i9++;
        }
    }

    public String j() {
        return i(true);
    }

    public boolean k() {
        int i9 = this.f6820u;
        if (i9 == 0) {
            i9 = d();
        }
        return (i9 == 2 || i9 == 4 || i9 == 17) ? false : true;
    }

    public final boolean l(char c3) {
        if (c3 == '\t' || c3 == '\n' || c3 == '\f' || c3 == '\r' || c3 == ' ') {
            return false;
        }
        if (c3 != '#') {
            if (c3 == ',') {
                return false;
            }
            if (c3 != '/' && c3 != '=') {
                if (c3 == '{' || c3 == '}' || c3 == ':') {
                    return false;
                }
                if (c3 != ';') {
                    switch (c3) {
                        case '[':
                        case ']':
                            return false;
                        case '\\':
                            break;
                        default:
                            return true;
                    }
                }
            }
        }
        c();
        return false;
    }

    final String m() {
        StringBuilder o8 = v.o(" at line ", this.f6818f + 1, " column ", (this.f6816d - this.f6819t) + 1, " path ");
        o8.append(h());
        return o8.toString();
    }

    public boolean n() {
        int i9 = this.f6820u;
        if (i9 == 0) {
            i9 = d();
        }
        if (i9 == 5) {
            this.f6820u = 0;
            int[] iArr = this.f6812B;
            int i10 = this.f6825z - 1;
            iArr[i10] = iArr[i10] + 1;
            return true;
        }
        if (i9 != 6) {
            throw new IllegalStateException("Expected a boolean but was " + e.r(x()) + m());
        }
        this.f6820u = 0;
        int[] iArr2 = this.f6812B;
        int i11 = this.f6825z - 1;
        iArr2[i11] = iArr2[i11] + 1;
        return false;
    }

    public double o() {
        int i9 = this.f6820u;
        if (i9 == 0) {
            i9 = d();
        }
        if (i9 == 15) {
            this.f6820u = 0;
            int[] iArr = this.f6812B;
            int i10 = this.f6825z - 1;
            iArr[i10] = iArr[i10] + 1;
            return this.f6821v;
        }
        if (i9 == 16) {
            this.f6823x = new String(this.f6815c, this.f6816d, this.f6822w);
            this.f6816d += this.f6822w;
        } else if (i9 == 8 || i9 == 9) {
            this.f6823x = u(i9 == 8 ? '\'' : '\"');
        } else if (i9 == 10) {
            this.f6823x = w();
        } else if (i9 != 11) {
            throw new IllegalStateException("Expected a double but was " + e.r(x()) + m());
        }
        this.f6820u = 11;
        double parseDouble = Double.parseDouble(this.f6823x);
        if (!this.f6814b && (Double.isNaN(parseDouble) || Double.isInfinite(parseDouble))) {
            throw new d("JSON forbids NaN and infinities: " + parseDouble + m());
        }
        this.f6823x = null;
        this.f6820u = 0;
        int[] iArr2 = this.f6812B;
        int i11 = this.f6825z - 1;
        iArr2[i11] = iArr2[i11] + 1;
        return parseDouble;
    }

    public int p() {
        int i9 = this.f6820u;
        if (i9 == 0) {
            i9 = d();
        }
        if (i9 == 15) {
            long j9 = this.f6821v;
            int i10 = (int) j9;
            if (j9 != i10) {
                throw new NumberFormatException("Expected an int but was " + this.f6821v + m());
            }
            this.f6820u = 0;
            int[] iArr = this.f6812B;
            int i11 = this.f6825z - 1;
            iArr[i11] = iArr[i11] + 1;
            return i10;
        }
        if (i9 == 16) {
            this.f6823x = new String(this.f6815c, this.f6816d, this.f6822w);
            this.f6816d += this.f6822w;
        } else {
            if (i9 != 8 && i9 != 9 && i9 != 10) {
                throw new IllegalStateException("Expected an int but was " + e.r(x()) + m());
            }
            if (i9 == 10) {
                this.f6823x = w();
            } else {
                this.f6823x = u(i9 == 8 ? '\'' : '\"');
            }
            try {
                int parseInt = Integer.parseInt(this.f6823x);
                this.f6820u = 0;
                int[] iArr2 = this.f6812B;
                int i12 = this.f6825z - 1;
                iArr2[i12] = iArr2[i12] + 1;
                return parseInt;
            } catch (NumberFormatException unused) {
            }
        }
        this.f6820u = 11;
        double parseDouble = Double.parseDouble(this.f6823x);
        int i13 = (int) parseDouble;
        if (i13 != parseDouble) {
            throw new NumberFormatException("Expected an int but was " + this.f6823x + m());
        }
        this.f6823x = null;
        this.f6820u = 0;
        int[] iArr3 = this.f6812B;
        int i14 = this.f6825z - 1;
        iArr3[i14] = iArr3[i14] + 1;
        return i13;
    }

    public long q() {
        int i9 = this.f6820u;
        if (i9 == 0) {
            i9 = d();
        }
        if (i9 == 15) {
            this.f6820u = 0;
            int[] iArr = this.f6812B;
            int i10 = this.f6825z - 1;
            iArr[i10] = iArr[i10] + 1;
            return this.f6821v;
        }
        if (i9 == 16) {
            this.f6823x = new String(this.f6815c, this.f6816d, this.f6822w);
            this.f6816d += this.f6822w;
        } else {
            if (i9 != 8 && i9 != 9 && i9 != 10) {
                throw new IllegalStateException("Expected a long but was " + e.r(x()) + m());
            }
            if (i9 == 10) {
                this.f6823x = w();
            } else {
                this.f6823x = u(i9 == 8 ? '\'' : '\"');
            }
            try {
                long parseLong = Long.parseLong(this.f6823x);
                this.f6820u = 0;
                int[] iArr2 = this.f6812B;
                int i11 = this.f6825z - 1;
                iArr2[i11] = iArr2[i11] + 1;
                return parseLong;
            } catch (NumberFormatException unused) {
            }
        }
        this.f6820u = 11;
        double parseDouble = Double.parseDouble(this.f6823x);
        long j9 = (long) parseDouble;
        if (j9 != parseDouble) {
            throw new NumberFormatException("Expected a long but was " + this.f6823x + m());
        }
        this.f6823x = null;
        this.f6820u = 0;
        int[] iArr3 = this.f6812B;
        int i12 = this.f6825z - 1;
        iArr3[i12] = iArr3[i12] + 1;
        return j9;
    }

    public String r() {
        String u6;
        int i9 = this.f6820u;
        if (i9 == 0) {
            i9 = d();
        }
        if (i9 == 14) {
            u6 = w();
        } else if (i9 == 12) {
            u6 = u('\'');
        } else {
            if (i9 != 13) {
                throw new IllegalStateException("Expected a name but was " + e.r(x()) + m());
            }
            u6 = u('\"');
        }
        this.f6820u = 0;
        this.f6811A[this.f6825z - 1] = u6;
        return u6;
    }

    public final int s(boolean z8) {
        char c3;
        int i9 = this.f6816d;
        int i10 = this.f6817e;
        while (true) {
            if (i9 == i10) {
                this.f6816d = i9;
                if (!g(1)) {
                    if (!z8) {
                        return -1;
                    }
                    throw new EOFException("End of input" + m());
                }
                i9 = this.f6816d;
                i10 = this.f6817e;
            }
            int i11 = i9 + 1;
            char[] cArr = this.f6815c;
            c3 = cArr[i9];
            if (c3 == '\n') {
                this.f6818f++;
                this.f6819t = i11;
            } else if (c3 != ' ' && c3 != '\r' && c3 != '\t') {
                if (c3 == '/') {
                    this.f6816d = i11;
                    if (i11 == i10) {
                        this.f6816d = i9;
                        boolean g2 = g(2);
                        this.f6816d++;
                        if (!g2) {
                            break;
                        }
                    }
                    c();
                    int i12 = this.f6816d;
                    char c9 = cArr[i12];
                    if (c9 == '*') {
                        this.f6816d = i12 + 1;
                        while (true) {
                            if (this.f6816d + 2 > this.f6817e && !g(2)) {
                                E("Unterminated comment");
                                throw null;
                            }
                            int i13 = this.f6816d;
                            if (cArr[i13] != '\n') {
                                for (int i14 = 0; i14 < 2; i14++) {
                                    if (cArr[this.f6816d + i14] != "*/".charAt(i14)) {
                                        break;
                                    }
                                }
                                i9 = this.f6816d + 2;
                                i10 = this.f6817e;
                                break;
                            }
                            this.f6818f++;
                            this.f6819t = i13 + 1;
                            this.f6816d++;
                        }
                    } else {
                        if (c9 != '/') {
                            break;
                        }
                        this.f6816d = i12 + 1;
                        B();
                        i9 = this.f6816d;
                        i10 = this.f6817e;
                    }
                } else {
                    if (c3 != '#') {
                        this.f6816d = i11;
                        return c3;
                    }
                    this.f6816d = i11;
                    c();
                    B();
                    i9 = this.f6816d;
                    i10 = this.f6817e;
                }
            }
            i9 = i11;
        }
        return c3;
    }

    public void t() {
        int i9 = this.f6820u;
        if (i9 == 0) {
            i9 = d();
        }
        if (i9 != 7) {
            throw new IllegalStateException("Expected null but was " + e.r(x()) + m());
        }
        this.f6820u = 0;
        int[] iArr = this.f6812B;
        int i10 = this.f6825z - 1;
        iArr[i10] = iArr[i10] + 1;
    }

    public String toString() {
        return getClass().getSimpleName() + m();
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x002d, code lost:
    
        r10.f6816d = r8;
        r8 = r8 - r3;
        r2 = r8 - 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0032, code lost:
    
        if (r1 != null) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0034, code lost:
    
        r1 = new java.lang.StringBuilder(java.lang.Math.max(r8 * 2, 16));
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x005b, code lost:
    
        if (r1 != null) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x005d, code lost:
    
        r1 = new java.lang.StringBuilder(java.lang.Math.max((r2 - r3) * 2, 16));
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x006b, code lost:
    
        r1.append(r5, r3, r2 - r3);
        r10.f6816d = r2;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String u(char c3) {
        char[] cArr;
        int i9;
        StringBuilder sb = null;
        do {
            int i10 = this.f6816d;
            int i11 = this.f6817e;
            while (true) {
                int i12 = i11;
                int i13 = i10;
                while (true) {
                    cArr = this.f6815c;
                    if (i10 >= i12) {
                        break;
                    }
                    int i14 = i10 + 1;
                    char c9 = cArr[i10];
                    if (c9 == c3) {
                        this.f6816d = i14;
                        int i15 = (i14 - i13) - 1;
                        if (sb == null) {
                            return new String(cArr, i13, i15);
                        }
                        sb.append(cArr, i13, i15);
                        return sb.toString();
                    }
                    if (c9 == '\\') {
                        break;
                    }
                    if (c9 == '\n') {
                        this.f6818f++;
                        this.f6819t = i14;
                    }
                    i10 = i14;
                }
                sb.append(cArr, i13, i9);
                sb.append(z());
                i10 = this.f6816d;
                i11 = this.f6817e;
            }
        } while (g(1));
        E("Unterminated string");
        throw null;
    }

    public String v() {
        String str;
        int i9 = this.f6820u;
        if (i9 == 0) {
            i9 = d();
        }
        if (i9 == 10) {
            str = w();
        } else if (i9 == 8) {
            str = u('\'');
        } else if (i9 == 9) {
            str = u('\"');
        } else if (i9 == 11) {
            str = this.f6823x;
            this.f6823x = null;
        } else if (i9 == 15) {
            str = Long.toString(this.f6821v);
        } else {
            if (i9 != 16) {
                throw new IllegalStateException("Expected a string but was " + e.r(x()) + m());
            }
            str = new String(this.f6815c, this.f6816d, this.f6822w);
            this.f6816d += this.f6822w;
        }
        this.f6820u = 0;
        int[] iArr = this.f6812B;
        int i10 = this.f6825z - 1;
        iArr[i10] = iArr[i10] + 1;
        return str;
    }

    /* JADX WARN: Code restructure failed: missing block: B:58:0x004a, code lost:
    
        c();
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:54:0x0044. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:13:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0084  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String w() {
        char[] cArr;
        String sb;
        StringBuilder sb2 = null;
        int i9 = 0;
        do {
            int i10 = 0;
            while (true) {
                int i11 = this.f6816d;
                int i12 = i11 + i10;
                int i13 = this.f6817e;
                cArr = this.f6815c;
                if (i12 < i13) {
                    char c3 = cArr[i11 + i10];
                    if (c3 != '\t' && c3 != '\n' && c3 != '\f' && c3 != '\r' && c3 != ' ') {
                        if (c3 != '#') {
                            if (c3 != ',') {
                                if (c3 != '/' && c3 != '=') {
                                    if (c3 != '{' && c3 != '}' && c3 != ':') {
                                        if (c3 != ';') {
                                            switch (c3) {
                                                case '[':
                                                case ']':
                                                    break;
                                                case '\\':
                                                    break;
                                                default:
                                                    i10++;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                } else if (i10 >= cArr.length) {
                    if (sb2 == null) {
                        sb2 = new StringBuilder(Math.max(i10, 16));
                    }
                    sb2.append(cArr, this.f6816d, i10);
                    this.f6816d += i10;
                } else if (g(i10 + 1)) {
                }
            }
            i9 = i10;
            if (sb2 != null) {
                sb = new String(cArr, this.f6816d, i9);
            } else {
                sb2.append(cArr, this.f6816d, i9);
                sb = sb2.toString();
            }
            this.f6816d += i9;
            return sb;
        } while (g(1));
        if (sb2 != null) {
        }
        this.f6816d += i9;
        return sb;
    }

    public int x() {
        int i9 = this.f6820u;
        if (i9 == 0) {
            i9 = d();
        }
        switch (i9) {
            case 1:
                return 3;
            case 2:
                return 4;
            case 3:
                return 1;
            case 4:
                return 2;
            case 5:
            case 6:
                return 8;
            case 7:
                return 9;
            case 8:
            case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
            case 10:
            case ModuleDescriptor.MODULE_VERSION /* 11 */:
                return 6;
            case 12:
            case 13:
            case 14:
                return 5;
            case 15:
            case 16:
                return 7;
            case PipesServer.TIMEOUT_EXIT_CODE /* 17 */:
                return 10;
            default:
                throw new AssertionError();
        }
    }

    public final void y(int i9) {
        int i10 = this.f6825z;
        int[] iArr = this.f6824y;
        if (i10 == iArr.length) {
            int i11 = i10 * 2;
            this.f6824y = Arrays.copyOf(iArr, i11);
            this.f6812B = Arrays.copyOf(this.f6812B, i11);
            this.f6811A = (String[]) Arrays.copyOf(this.f6811A, i11);
        }
        int[] iArr2 = this.f6824y;
        int i12 = this.f6825z;
        this.f6825z = i12 + 1;
        iArr2[i12] = i9;
    }

    public final char z() {
        int i9;
        if (this.f6816d == this.f6817e && !g(1)) {
            E("Unterminated escape sequence");
            throw null;
        }
        int i10 = this.f6816d;
        int i11 = i10 + 1;
        this.f6816d = i11;
        char[] cArr = this.f6815c;
        char c3 = cArr[i10];
        if (c3 == '\n') {
            this.f6818f++;
            this.f6819t = i11;
            return c3;
        }
        if (c3 == '\"' || c3 == '\'' || c3 == '/' || c3 == '\\') {
            return c3;
        }
        if (c3 == 'b') {
            return '\b';
        }
        if (c3 == 'f') {
            return '\f';
        }
        if (c3 == 'n') {
            return '\n';
        }
        if (c3 == 'r') {
            return '\r';
        }
        if (c3 == 't') {
            return '\t';
        }
        if (c3 != 'u') {
            E("Invalid escape sequence");
            throw null;
        }
        if (i10 + 5 > this.f6817e && !g(4)) {
            E("Unterminated escape sequence");
            throw null;
        }
        int i12 = this.f6816d;
        int i13 = i12 + 4;
        char c9 = 0;
        while (i12 < i13) {
            char c10 = cArr[i12];
            char c11 = (char) (c9 << 4);
            if (c10 >= '0' && c10 <= '9') {
                i9 = c10 - '0';
            } else if (c10 >= 'a' && c10 <= 'f') {
                i9 = c10 - 'W';
            } else {
                if (c10 < 'A' || c10 > 'F') {
                    throw new NumberFormatException("\\u".concat(new String(cArr, this.f6816d, 4)));
                }
                i9 = c10 - '7';
            }
            c9 = (char) (i9 + c11);
            i12++;
        }
        this.f6816d += 4;
        return c9;
    }
}
