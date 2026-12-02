package a4;

import com.google.android.libraries.barhopper.RecognitionOptions;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.Reader;
import java.util.Arrays;
import java.util.Objects;
import u0.j;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: a4.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C0673b implements Closeable {

    /* renamed from: H, reason: collision with root package name */
    public final Reader f5476H;

    /* renamed from: b0, reason: collision with root package name */
    public long f5484b0;

    /* renamed from: c0, reason: collision with root package name */
    public int f5485c0;

    /* renamed from: d0, reason: collision with root package name */
    public String f5486d0;

    /* renamed from: e0, reason: collision with root package name */
    public int[] f5487e0;

    /* renamed from: g0, reason: collision with root package name */
    public String[] f5489g0;
    public int[] h0;

    /* renamed from: L, reason: collision with root package name */
    public boolean f5477L = false;

    /* renamed from: M, reason: collision with root package name */
    public final char[] f5478M = new char[RecognitionOptions.UPC_E];

    /* renamed from: Q, reason: collision with root package name */
    public int f5479Q = 0;

    /* renamed from: X, reason: collision with root package name */
    public int f5480X = 0;

    /* renamed from: Y, reason: collision with root package name */
    public int f5481Y = 0;

    /* renamed from: Z, reason: collision with root package name */
    public int f5482Z = 0;

    /* renamed from: a0, reason: collision with root package name */
    public int f5483a0 = 0;

    /* renamed from: f0, reason: collision with root package name */
    public int f5488f0 = 1;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, a4.a] */
    static {
        C0672a.f5475a = new Object();
    }

    public C0673b(Reader reader) {
        int[] iArr = new int[32];
        this.f5487e0 = iArr;
        iArr[0] = 6;
        this.f5489g0 = new String[32];
        this.h0 = new int[32];
        Objects.requireNonNull(reader, "in == null");
        this.f5476H = reader;
    }

    public final boolean C(char c6) {
        if (c6 != '\t' && c6 != '\n' && c6 != '\f' && c6 != '\r' && c6 != ' ') {
            if (c6 != '#') {
                if (c6 != ',') {
                    if (c6 != '/' && c6 != '=') {
                        if (c6 != '{' && c6 != '}' && c6 != ':') {
                            if (c6 != ';') {
                                switch (c6) {
                                    case '[':
                                    case ']':
                                        return false;
                                    case '\\':
                                        break;
                                    default:
                                        return true;
                                }
                            }
                        } else {
                            return false;
                        }
                    }
                } else {
                    return false;
                }
            }
            a();
            return false;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final String E() {
        return " at line " + (this.f5481Y + 1) + " column " + ((this.f5479Q - this.f5482Z) + 1) + " path " + o();
    }

    public void F() {
        int i6 = this.f5483a0;
        if (i6 == 0) {
            i6 = b();
        }
        if (i6 == 4) {
            int i7 = this.f5488f0;
            this.f5488f0 = i7 - 1;
            int[] iArr = this.h0;
            int i8 = i7 - 2;
            iArr[i8] = iArr[i8] + 1;
            this.f5483a0 = 0;
            return;
        }
        throw new IllegalStateException("Expected END_ARRAY but was " + R() + E());
    }

    public boolean H() {
        int i6 = this.f5483a0;
        if (i6 == 0) {
            i6 = b();
        }
        if (i6 == 5) {
            this.f5483a0 = 0;
            int[] iArr = this.h0;
            int i7 = this.f5488f0 - 1;
            iArr[i7] = iArr[i7] + 1;
            return true;
        }
        if (i6 == 6) {
            this.f5483a0 = 0;
            int[] iArr2 = this.h0;
            int i8 = this.f5488f0 - 1;
            iArr2[i8] = iArr2[i8] + 1;
            return false;
        }
        throw new IllegalStateException("Expected a boolean but was " + R() + E());
    }

    public void J() {
        int i6 = this.f5483a0;
        if (i6 == 0) {
            i6 = b();
        }
        if (i6 == 3) {
            S(1);
            this.h0[this.f5488f0 - 1] = 0;
            this.f5483a0 = 0;
        } else {
            throw new IllegalStateException("Expected BEGIN_ARRAY but was " + R() + E());
        }
    }

    public final int L(boolean z3) {
        char c6;
        int i6 = this.f5479Q;
        int i7 = this.f5480X;
        while (true) {
            if (i6 == i7) {
                this.f5479Q = i6;
                if (!c(1)) {
                    if (!z3) {
                        return -1;
                    }
                    throw new EOFException("End of input" + E());
                }
                i6 = this.f5479Q;
                i7 = this.f5480X;
            }
            int i8 = i6 + 1;
            char[] cArr = this.f5478M;
            c6 = cArr[i6];
            if (c6 == '\n') {
                this.f5481Y++;
                this.f5482Z = i8;
            } else if (c6 != ' ' && c6 != '\r' && c6 != '\t') {
                if (c6 == '/') {
                    this.f5479Q = i8;
                    if (i8 == i7) {
                        this.f5479Q = i6;
                        boolean c7 = c(2);
                        this.f5479Q++;
                        if (!c7) {
                            break;
                        }
                    }
                    a();
                    int i9 = this.f5479Q;
                    char c8 = cArr[i9];
                    if (c8 != '*') {
                        if (c8 != '/') {
                            break;
                        }
                        this.f5479Q = i9 + 1;
                        V();
                        i6 = this.f5479Q;
                        i7 = this.f5480X;
                    } else {
                        this.f5479Q = i9 + 1;
                        while (true) {
                            if (this.f5479Q + 2 > this.f5480X && !c(2)) {
                                X("Unterminated comment");
                                throw null;
                            }
                            int i10 = this.f5479Q;
                            if (cArr[i10] == '\n') {
                                this.f5481Y++;
                                this.f5482Z = i10 + 1;
                            } else {
                                for (int i11 = 0; i11 < 2; i11++) {
                                    if (cArr[this.f5479Q + i11] != "*/".charAt(i11)) {
                                        break;
                                    }
                                }
                                i6 = this.f5479Q + 2;
                                i7 = this.f5480X;
                                break;
                            }
                            this.f5479Q++;
                        }
                    }
                } else if (c6 == '#') {
                    this.f5479Q = i8;
                    a();
                    V();
                    i6 = this.f5479Q;
                    i7 = this.f5480X;
                } else {
                    this.f5479Q = i8;
                    return c6;
                }
            }
            i6 = i8;
        }
        return c6;
    }

    public String M() {
        String P6;
        int i6 = this.f5483a0;
        if (i6 == 0) {
            i6 = b();
        }
        if (i6 == 14) {
            P6 = Q();
        } else if (i6 == 12) {
            P6 = P('\'');
        } else if (i6 == 13) {
            P6 = P('\"');
        } else {
            throw new IllegalStateException("Expected a name but was " + R() + E());
        }
        this.f5483a0 = 0;
        this.f5489g0[this.f5488f0 - 1] = P6;
        return P6;
    }

    public void N() {
        int i6 = this.f5483a0;
        if (i6 == 0) {
            i6 = b();
        }
        if (i6 == 7) {
            this.f5483a0 = 0;
            int[] iArr = this.h0;
            int i7 = this.f5488f0 - 1;
            iArr[i7] = iArr[i7] + 1;
            return;
        }
        throw new IllegalStateException("Expected null but was " + R() + E());
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x002d, code lost:
    
        r10.f5479Q = r8;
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
    
        r1.append(r7, r3, r2 - r3);
        r10.f5479Q = r2;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String P(char c6) {
        char[] cArr;
        int i6;
        StringBuilder sb = null;
        do {
            int i7 = this.f5479Q;
            int i8 = this.f5480X;
            while (true) {
                int i9 = i8;
                int i10 = i7;
                while (true) {
                    cArr = this.f5478M;
                    if (i7 >= i9) {
                        break;
                    }
                    int i11 = i7 + 1;
                    char c7 = cArr[i7];
                    if (c7 == c6) {
                        this.f5479Q = i11;
                        int i12 = (i11 - i10) - 1;
                        if (sb == null) {
                            return new String(cArr, i10, i12);
                        }
                        sb.append(cArr, i10, i12);
                        return sb.toString();
                    }
                    if (c7 == '\\') {
                        break;
                    }
                    if (c7 == '\n') {
                        this.f5481Y++;
                        this.f5482Z = i11;
                    }
                    i7 = i11;
                }
                sb.append(cArr, i10, i6);
                sb.append(T());
                i7 = this.f5479Q;
                i8 = this.f5480X;
            }
        } while (c(1));
        X("Unterminated string");
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:58:0x004a, code lost:
    
        a();
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:54:0x0044. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:13:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0084  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String Q() {
        char[] cArr;
        String sb;
        StringBuilder sb2 = null;
        int i6 = 0;
        do {
            int i7 = 0;
            while (true) {
                int i8 = this.f5479Q;
                int i9 = i8 + i7;
                int i10 = this.f5480X;
                cArr = this.f5478M;
                if (i9 < i10) {
                    char c6 = cArr[i8 + i7];
                    if (c6 != '\t' && c6 != '\n' && c6 != '\f' && c6 != '\r' && c6 != ' ') {
                        if (c6 != '#') {
                            if (c6 != ',') {
                                if (c6 != '/' && c6 != '=') {
                                    if (c6 != '{' && c6 != '}' && c6 != ':') {
                                        if (c6 != ';') {
                                            switch (c6) {
                                                case '[':
                                                case ']':
                                                    break;
                                                case '\\':
                                                    break;
                                                default:
                                                    i7++;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                } else if (i7 < cArr.length) {
                    if (c(i7 + 1)) {
                    }
                } else {
                    if (sb2 == null) {
                        sb2 = new StringBuilder(Math.max(i7, 16));
                    }
                    sb2.append(cArr, this.f5479Q, i7);
                    this.f5479Q += i7;
                }
            }
            i6 = i7;
            if (sb2 != null) {
                sb = new String(cArr, this.f5479Q, i6);
            } else {
                sb2.append(cArr, this.f5479Q, i6);
                sb = sb2.toString();
            }
            this.f5479Q += i6;
            return sb;
        } while (c(1));
        if (sb2 != null) {
        }
        this.f5479Q += i6;
        return sb;
    }

    public EnumC0674c R() {
        int i6 = this.f5483a0;
        if (i6 == 0) {
            i6 = b();
        }
        switch (i6) {
            case 1:
                return EnumC0674c.BEGIN_OBJECT;
            case 2:
                return EnumC0674c.END_OBJECT;
            case 3:
                return EnumC0674c.BEGIN_ARRAY;
            case 4:
                return EnumC0674c.END_ARRAY;
            case 5:
            case j.STRING_SET_FIELD_NUMBER /* 6 */:
                return EnumC0674c.BOOLEAN;
            case j.DOUBLE_FIELD_NUMBER /* 7 */:
                return EnumC0674c.NULL;
            case 8:
            case 9:
            case 10:
            case 11:
                return EnumC0674c.STRING;
            case 12:
            case 13:
            case 14:
                return EnumC0674c.NAME;
            case 15:
            case RecognitionOptions.DATA_MATRIX /* 16 */:
                return EnumC0674c.NUMBER;
            case 17:
                return EnumC0674c.END_DOCUMENT;
            default:
                throw new AssertionError();
        }
    }

    public final void S(int i6) {
        int i7 = this.f5488f0;
        int[] iArr = this.f5487e0;
        if (i7 == iArr.length) {
            int i8 = i7 * 2;
            this.f5487e0 = Arrays.copyOf(iArr, i8);
            this.h0 = Arrays.copyOf(this.h0, i8);
            this.f5489g0 = (String[]) Arrays.copyOf(this.f5489g0, i8);
        }
        int[] iArr2 = this.f5487e0;
        int i9 = this.f5488f0;
        this.f5488f0 = i9 + 1;
        iArr2[i9] = i6;
    }

    public final char T() {
        int i6;
        if (this.f5479Q == this.f5480X && !c(1)) {
            X("Unterminated escape sequence");
            throw null;
        }
        int i7 = this.f5479Q;
        int i8 = i7 + 1;
        this.f5479Q = i8;
        char[] cArr = this.f5478M;
        char c6 = cArr[i7];
        if (c6 != '\n') {
            if (c6 != '\"' && c6 != '\'' && c6 != '/' && c6 != '\\') {
                if (c6 != 'b') {
                    if (c6 != 'f') {
                        if (c6 == 'n') {
                            return '\n';
                        }
                        if (c6 != 'r') {
                            if (c6 != 't') {
                                if (c6 == 'u') {
                                    if (i7 + 5 > this.f5480X && !c(4)) {
                                        X("Unterminated escape sequence");
                                        throw null;
                                    }
                                    int i9 = this.f5479Q;
                                    int i10 = i9 + 4;
                                    char c7 = 0;
                                    while (i9 < i10) {
                                        char c8 = cArr[i9];
                                        char c9 = (char) (c7 << 4);
                                        if (c8 >= '0' && c8 <= '9') {
                                            i6 = c8 - '0';
                                        } else if (c8 >= 'a' && c8 <= 'f') {
                                            i6 = c8 - 'W';
                                        } else if (c8 >= 'A' && c8 <= 'F') {
                                            i6 = c8 - '7';
                                        } else {
                                            throw new NumberFormatException("\\u".concat(new String(cArr, this.f5479Q, 4)));
                                        }
                                        c7 = (char) (i6 + c9);
                                        i9++;
                                    }
                                    this.f5479Q += 4;
                                    return c7;
                                }
                                X("Invalid escape sequence");
                                throw null;
                            }
                            return '\t';
                        }
                        return '\r';
                    }
                    return '\f';
                }
                return '\b';
            }
            return c6;
        }
        this.f5481Y++;
        this.f5482Z = i8;
        return c6;
    }

    public final void U(char c6) {
        do {
            int i6 = this.f5479Q;
            int i7 = this.f5480X;
            while (i6 < i7) {
                int i8 = i6 + 1;
                char c7 = this.f5478M[i6];
                if (c7 == c6) {
                    this.f5479Q = i8;
                    return;
                }
                if (c7 == '\\') {
                    this.f5479Q = i8;
                    T();
                    i6 = this.f5479Q;
                    i7 = this.f5480X;
                } else {
                    if (c7 == '\n') {
                        this.f5481Y++;
                        this.f5482Z = i8;
                    }
                    i6 = i8;
                }
            }
            this.f5479Q = i6;
        } while (c(1));
        X("Unterminated string");
        throw null;
    }

    public final void V() {
        char c6;
        do {
            if (this.f5479Q < this.f5480X || c(1)) {
                int i6 = this.f5479Q;
                int i7 = i6 + 1;
                this.f5479Q = i7;
                c6 = this.f5478M[i6];
                if (c6 == '\n') {
                    this.f5481Y++;
                    this.f5482Z = i7;
                    return;
                }
            } else {
                return;
            }
        } while (c6 != '\r');
    }

    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Failed to find switch 'out' block (already processed)
        	at jadx.core.dex.visitors.regions.RegionMaker.calcSwitchOut(RegionMaker.java:923)
        	at jadx.core.dex.visitors.regions.RegionMaker.processSwitch(RegionMaker.java:797)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:157)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:91)
        	at jadx.core.dex.visitors.regions.RegionMaker.processIf(RegionMaker.java:735)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:152)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:91)
        	at jadx.core.dex.visitors.regions.RegionMaker.processIf(RegionMaker.java:735)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:152)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:91)
        	at jadx.core.dex.visitors.regions.RegionMaker.processIf(RegionMaker.java:735)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:152)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:91)
        	at jadx.core.dex.visitors.regions.RegionMaker.processIf(RegionMaker.java:740)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:152)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:91)
        	at jadx.core.dex.visitors.regions.RegionMaker.processIf(RegionMaker.java:740)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:152)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:91)
        	at jadx.core.dex.visitors.regions.RegionMaker.processIf(RegionMaker.java:735)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:152)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:91)
        	at jadx.core.dex.visitors.regions.RegionMaker.processIf(RegionMaker.java:735)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:152)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:91)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeEndlessLoop(RegionMaker.java:411)
        	at jadx.core.dex.visitors.regions.RegionMaker.processLoop(RegionMaker.java:201)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:135)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:91)
        	at jadx.core.dex.visitors.regions.RegionMaker.processLoop(RegionMaker.java:242)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:135)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:91)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:52)
        */
    public final void W() {
        /*
            r4 = this;
        L0:
            r0 = 0
        L1:
            int r1 = r4.f5479Q
            int r2 = r1 + r0
            int r3 = r4.f5480X
            if (r2 >= r3) goto L51
            char[] r2 = r4.f5478M
            int r1 = r1 + r0
            char r1 = r2[r1]
            r2 = 9
            if (r1 == r2) goto L4b
            r2 = 10
            if (r1 == r2) goto L4b
            r2 = 12
            if (r1 == r2) goto L4b
            r2 = 13
            if (r1 == r2) goto L4b
            r2 = 32
            if (r1 == r2) goto L4b
            r2 = 35
            if (r1 == r2) goto L48
            r2 = 44
            if (r1 == r2) goto L4b
            r2 = 47
            if (r1 == r2) goto L48
            r2 = 61
            if (r1 == r2) goto L48
            r2 = 123(0x7b, float:1.72E-43)
            if (r1 == r2) goto L4b
            r2 = 125(0x7d, float:1.75E-43)
            if (r1 == r2) goto L4b
            r2 = 58
            if (r1 == r2) goto L4b
            r2 = 59
            if (r1 == r2) goto L48
            switch(r1) {
                case 91: goto L4b;
                case 92: goto L48;
                case 93: goto L4b;
                default: goto L45;
            }
        L45:
            int r0 = r0 + 1
            goto L1
        L48:
            r4.a()
        L4b:
            int r1 = r4.f5479Q
            int r1 = r1 + r0
            r4.f5479Q = r1
            return
        L51:
            int r1 = r1 + r0
            r4.f5479Q = r1
            r0 = 1
            boolean r0 = r4.c(r0)
            if (r0 != 0) goto L0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: a4.C0673b.W():void");
    }

    public final void X(String str) {
        throw new IOException(str + E());
    }

    public final void a() {
        if (this.f5477L) {
            return;
        }
        X("Use JsonReader.setLenient(true) to accept malformed JSON");
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:112:0x020f, code lost:
    
        if (C(r12) != false) goto L121;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x01a0, code lost:
    
        r13 = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0212, code lost:
    
        if (r5 != 2) goto L181;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0214, code lost:
    
        if (r10 == false) goto L173;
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
    
        r24.f5484b0 = r1;
        r24.f5479Q += r7;
        r9 = 15;
        r24.f5483a0 = 15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x021f, code lost:
    
        r13 = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0237, code lost:
    
        if (r5 == r13) goto L186;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x023a, code lost:
    
        if (r5 == 4) goto L186;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x023d, code lost:
    
        if (r5 != 7) goto L121;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x023f, code lost:
    
        r24.f5485c0 = r7;
        r9 = 16;
        r24.f5483a0 = 16;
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
    public final int b() {
        int L3;
        int i6;
        int L6;
        String str;
        String str2;
        int i7;
        char c6;
        boolean z3;
        int i8;
        int[] iArr = this.f5487e0;
        int i9 = this.f5488f0 - 1;
        int i10 = iArr[i9];
        char[] cArr = this.f5478M;
        if (i10 == 1) {
            iArr[i9] = 2;
        } else if (i10 == 2) {
            int L7 = L(true);
            if (L7 != 44) {
                if (L7 != 59) {
                    if (L7 == 93) {
                        this.f5483a0 = 4;
                        return 4;
                    }
                    X("Unterminated array");
                    throw null;
                }
                a();
            }
        } else if (i10 != 3 && i10 != 5) {
            if (i10 == 4) {
                iArr[i9] = 5;
                int L8 = L(true);
                if (L8 != 58) {
                    if (L8 == 61) {
                        a();
                        if (this.f5479Q < this.f5480X || c(1)) {
                            int i11 = this.f5479Q;
                            if (cArr[i11] == '>') {
                                this.f5479Q = i11 + 1;
                            }
                        }
                    } else {
                        X("Expected ':'");
                        throw null;
                    }
                }
            } else if (i10 == 6) {
                if (this.f5477L) {
                    L(true);
                    int i12 = this.f5479Q;
                    this.f5479Q = i12 - 1;
                    if (i12 + 4 <= this.f5480X || c(5)) {
                        int i13 = this.f5479Q;
                        if (cArr[i13] == ')' && cArr[i13 + 1] == ']' && cArr[i13 + 2] == '}' && cArr[i13 + 3] == '\'' && cArr[i13 + 4] == '\n') {
                            this.f5479Q = i13 + 5;
                        }
                    }
                }
                this.f5487e0[this.f5488f0 - 1] = 7;
            } else {
                if (i10 == 7) {
                    i6 = 0;
                    if (L(false) == -1) {
                        this.f5483a0 = 17;
                        return 17;
                    }
                    a();
                    this.f5479Q--;
                } else {
                    i6 = 0;
                    if (i10 == 8) {
                        throw new IllegalStateException("JsonReader is closed");
                    }
                }
                L6 = L(true);
                if (L6 == 34) {
                    if (L6 != 39) {
                        if (L6 != 44 && L6 != 59) {
                            if (L6 != 91) {
                                if (L6 != 93) {
                                    if (L6 != 123) {
                                        int i14 = this.f5479Q - 1;
                                        this.f5479Q = i14;
                                        char c7 = cArr[i14];
                                        if (c7 != 't' && c7 != 'T') {
                                            if (c7 != 'f' && c7 != 'F') {
                                                if (c7 == 'n' || c7 == 'N') {
                                                    str = "null";
                                                    str2 = "NULL";
                                                    i7 = 7;
                                                }
                                                i7 = i6;
                                                if (i7 == 0) {
                                                    return i7;
                                                }
                                                int i15 = this.f5479Q;
                                                int i16 = this.f5480X;
                                                int i17 = i6;
                                                int i18 = i17;
                                                int i19 = i18;
                                                int i20 = i15;
                                                boolean z4 = true;
                                                long j = 0;
                                                while (true) {
                                                    if (i20 + i18 == i16) {
                                                        if (i18 == cArr.length) {
                                                            break;
                                                        }
                                                        if (!c(i18 + 1)) {
                                                            break;
                                                        }
                                                        i20 = this.f5479Q;
                                                        i16 = this.f5480X;
                                                    }
                                                    char c8 = cArr[i20 + i18];
                                                    if (c8 != '+') {
                                                        if (c8 != 'E' && c8 != 'e') {
                                                            if (c8 != '-') {
                                                                if (c8 != '.') {
                                                                    if (c8 < '0' || c8 > '9') {
                                                                        break;
                                                                    }
                                                                    if (i17 != 1 && i17 != 0) {
                                                                        if (i17 == 2) {
                                                                            if (j == 0) {
                                                                                break;
                                                                            }
                                                                            long j6 = (10 * j) - (c8 - '0');
                                                                            if (j <= -922337203685477580L && (j != -922337203685477580L || j6 >= j)) {
                                                                                z3 = false;
                                                                            } else {
                                                                                z3 = true;
                                                                            }
                                                                            z4 &= z3;
                                                                            j = j6;
                                                                        } else if (i17 == 3) {
                                                                            i17 = 4;
                                                                        } else if (i17 == 5 || i17 == 6) {
                                                                            i17 = 7;
                                                                        }
                                                                    } else {
                                                                        j = -(c8 - '0');
                                                                        i17 = 2;
                                                                    }
                                                                    i18++;
                                                                } else {
                                                                    if (i17 != 2) {
                                                                        break;
                                                                    }
                                                                    i17 = 3;
                                                                    i18++;
                                                                }
                                                            } else if (i17 == 0) {
                                                                i17 = 1;
                                                                i19 = 1;
                                                                i18++;
                                                            } else {
                                                                if (i17 != 5) {
                                                                    break;
                                                                }
                                                                i17 = 6;
                                                                i18++;
                                                            }
                                                        } else {
                                                            if (i17 != 2 && i17 != 4) {
                                                                break;
                                                            }
                                                            i17 = 5;
                                                            i18++;
                                                        }
                                                        if (i8 == 0) {
                                                            return i8;
                                                        }
                                                        if (C(cArr[this.f5479Q])) {
                                                            a();
                                                            this.f5483a0 = 10;
                                                            return 10;
                                                        }
                                                        X("Expected value");
                                                        throw null;
                                                    }
                                                    if (i17 != 5) {
                                                        break;
                                                    }
                                                    i17 = 6;
                                                    i18++;
                                                }
                                                i8 = 0;
                                                if (i8 == 0) {
                                                }
                                            } else {
                                                str = "false";
                                                str2 = "FALSE";
                                                i7 = 6;
                                            }
                                        } else {
                                            str = "true";
                                            str2 = "TRUE";
                                            i7 = 5;
                                        }
                                        int length = str.length();
                                        int i21 = 1;
                                        while (true) {
                                            if (i21 < length) {
                                                if ((this.f5479Q + i21 >= this.f5480X && !c(i21 + 1)) || ((c6 = cArr[this.f5479Q + i21]) != str.charAt(i21) && c6 != str2.charAt(i21))) {
                                                    break;
                                                }
                                                i21++;
                                            } else if ((this.f5479Q + length >= this.f5480X && !c(length + 1)) || !C(cArr[this.f5479Q + length])) {
                                                this.f5479Q += length;
                                                this.f5483a0 = i7;
                                            }
                                        }
                                        i7 = i6;
                                        if (i7 == 0) {
                                        }
                                    } else {
                                        this.f5483a0 = 1;
                                        return 1;
                                    }
                                } else if (i10 == 1) {
                                    this.f5483a0 = 4;
                                    return 4;
                                }
                            } else {
                                this.f5483a0 = 3;
                                return 3;
                            }
                        }
                        if (i10 != 1 && i10 != 2) {
                            X("Unexpected value");
                            throw null;
                        }
                        a();
                        this.f5479Q--;
                        this.f5483a0 = 7;
                        return 7;
                    }
                    a();
                    this.f5483a0 = 8;
                    return 8;
                }
                this.f5483a0 = 9;
                return 9;
            }
        } else {
            iArr[i9] = 4;
            if (i10 == 5 && (L3 = L(true)) != 44) {
                if (L3 != 59) {
                    if (L3 == 125) {
                        this.f5483a0 = 2;
                        return 2;
                    }
                    X("Unterminated object");
                    throw null;
                }
                a();
            }
            int L9 = L(true);
            if (L9 != 34) {
                if (L9 != 39) {
                    if (L9 != 125) {
                        a();
                        this.f5479Q--;
                        if (C((char) L9)) {
                            this.f5483a0 = 14;
                            return 14;
                        }
                        X("Expected name");
                        throw null;
                    }
                    if (i10 != 5) {
                        this.f5483a0 = 2;
                        return 2;
                    }
                    X("Expected name");
                    throw null;
                }
                a();
                this.f5483a0 = 12;
                return 12;
            }
            this.f5483a0 = 13;
            return 13;
        }
        i6 = 0;
        L6 = L(true);
        if (L6 == 34) {
        }
    }

    public final boolean c(int i6) {
        int i7;
        int i8;
        int i9 = this.f5482Z;
        int i10 = this.f5479Q;
        this.f5482Z = i9 - i10;
        int i11 = this.f5480X;
        char[] cArr = this.f5478M;
        if (i11 != i10) {
            int i12 = i11 - i10;
            this.f5480X = i12;
            System.arraycopy(cArr, i10, cArr, 0, i12);
        } else {
            this.f5480X = 0;
        }
        this.f5479Q = 0;
        do {
            int i13 = this.f5480X;
            int read = this.f5476H.read(cArr, i13, cArr.length - i13);
            if (read == -1) {
                return false;
            }
            i7 = this.f5480X + read;
            this.f5480X = i7;
            if (this.f5481Y == 0 && (i8 = this.f5482Z) == 0 && i7 > 0 && cArr[0] == 65279) {
                this.f5479Q++;
                this.f5482Z = i8 + 1;
                i6++;
            }
        } while (i7 < i6);
        return true;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f5483a0 = 0;
        this.f5487e0[0] = 8;
        this.f5488f0 = 1;
        this.f5476H.close();
    }

    public void d() {
        int i6 = this.f5483a0;
        if (i6 == 0) {
            i6 = b();
        }
        if (i6 == 1) {
            S(3);
            this.f5483a0 = 0;
        } else {
            throw new IllegalStateException("Expected BEGIN_OBJECT but was " + R() + E());
        }
    }

    public void f() {
        int i6 = this.f5483a0;
        if (i6 == 0) {
            i6 = b();
        }
        if (i6 == 2) {
            int i7 = this.f5488f0;
            int i8 = i7 - 1;
            this.f5488f0 = i8;
            this.f5489g0[i8] = null;
            int[] iArr = this.h0;
            int i9 = i7 - 2;
            iArr[i9] = iArr[i9] + 1;
            this.f5483a0 = 0;
            return;
        }
        throw new IllegalStateException("Expected END_OBJECT but was " + R() + E());
    }

    public boolean hasNext() {
        int i6 = this.f5483a0;
        if (i6 == 0) {
            i6 = b();
        }
        if (i6 != 2 && i6 != 4 && i6 != 17) {
            return true;
        }
        return false;
    }

    public String j() {
        String str;
        int i6 = this.f5483a0;
        if (i6 == 0) {
            i6 = b();
        }
        if (i6 == 10) {
            str = Q();
        } else if (i6 == 8) {
            str = P('\'');
        } else if (i6 == 9) {
            str = P('\"');
        } else if (i6 == 11) {
            str = this.f5486d0;
            this.f5486d0 = null;
        } else if (i6 == 15) {
            str = Long.toString(this.f5484b0);
        } else if (i6 == 16) {
            str = new String(this.f5478M, this.f5479Q, this.f5485c0);
            this.f5479Q += this.f5485c0;
        } else {
            throw new IllegalStateException("Expected a string but was " + R() + E());
        }
        this.f5483a0 = 0;
        int[] iArr = this.h0;
        int i7 = this.f5488f0 - 1;
        iArr[i7] = iArr[i7] + 1;
        return str;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:6:0x0011. Please report as an issue. */
    public void m() {
        int i6 = 0;
        do {
            int i7 = this.f5483a0;
            if (i7 == 0) {
                i7 = b();
            }
            switch (i7) {
                case 1:
                    S(3);
                    i6++;
                    this.f5483a0 = 0;
                    break;
                case 2:
                    if (i6 == 0) {
                        this.f5489g0[this.f5488f0 - 1] = null;
                    }
                    this.f5488f0--;
                    i6--;
                    this.f5483a0 = 0;
                    break;
                case 3:
                    S(1);
                    i6++;
                    this.f5483a0 = 0;
                    break;
                case 4:
                    this.f5488f0--;
                    i6--;
                    this.f5483a0 = 0;
                    break;
                case 5:
                case j.STRING_SET_FIELD_NUMBER /* 6 */:
                case j.DOUBLE_FIELD_NUMBER /* 7 */:
                case 11:
                case 15:
                default:
                    this.f5483a0 = 0;
                    break;
                case 8:
                    U('\'');
                    this.f5483a0 = 0;
                    break;
                case 9:
                    U('\"');
                    this.f5483a0 = 0;
                    break;
                case 10:
                    W();
                    this.f5483a0 = 0;
                    break;
                case 12:
                    U('\'');
                    if (i6 == 0) {
                        this.f5489g0[this.f5488f0 - 1] = "<skipped>";
                    }
                    this.f5483a0 = 0;
                    break;
                case 13:
                    U('\"');
                    if (i6 == 0) {
                        this.f5489g0[this.f5488f0 - 1] = "<skipped>";
                    }
                    this.f5483a0 = 0;
                    break;
                case 14:
                    W();
                    if (i6 == 0) {
                        this.f5489g0[this.f5488f0 - 1] = "<skipped>";
                    }
                    this.f5483a0 = 0;
                    break;
                case RecognitionOptions.DATA_MATRIX /* 16 */:
                    this.f5479Q += this.f5485c0;
                    this.f5483a0 = 0;
                    break;
                case 17:
                    return;
            }
        } while (i6 > 0);
        int[] iArr = this.h0;
        int i8 = this.f5488f0 - 1;
        iArr[i8] = iArr[i8] + 1;
    }

    public double nextDouble() {
        char c6;
        int i6 = this.f5483a0;
        if (i6 == 0) {
            i6 = b();
        }
        if (i6 == 15) {
            this.f5483a0 = 0;
            int[] iArr = this.h0;
            int i7 = this.f5488f0 - 1;
            iArr[i7] = iArr[i7] + 1;
            return this.f5484b0;
        }
        if (i6 == 16) {
            this.f5486d0 = new String(this.f5478M, this.f5479Q, this.f5485c0);
            this.f5479Q += this.f5485c0;
        } else if (i6 != 8 && i6 != 9) {
            if (i6 == 10) {
                this.f5486d0 = Q();
            } else if (i6 != 11) {
                throw new IllegalStateException("Expected a double but was " + R() + E());
            }
        } else {
            if (i6 == 8) {
                c6 = '\'';
            } else {
                c6 = '\"';
            }
            this.f5486d0 = P(c6);
        }
        this.f5483a0 = 11;
        double parseDouble = Double.parseDouble(this.f5486d0);
        if (!this.f5477L && (Double.isNaN(parseDouble) || Double.isInfinite(parseDouble))) {
            throw new IOException("JSON forbids NaN and infinities: " + parseDouble + E());
        }
        this.f5486d0 = null;
        this.f5483a0 = 0;
        int[] iArr2 = this.h0;
        int i8 = this.f5488f0 - 1;
        iArr2[i8] = iArr2[i8] + 1;
        return parseDouble;
    }

    public int nextInt() {
        char c6;
        int i6 = this.f5483a0;
        if (i6 == 0) {
            i6 = b();
        }
        if (i6 == 15) {
            long j = this.f5484b0;
            int i7 = (int) j;
            if (j == i7) {
                this.f5483a0 = 0;
                int[] iArr = this.h0;
                int i8 = this.f5488f0 - 1;
                iArr[i8] = iArr[i8] + 1;
                return i7;
            }
            throw new NumberFormatException("Expected an int but was " + this.f5484b0 + E());
        }
        if (i6 == 16) {
            this.f5486d0 = new String(this.f5478M, this.f5479Q, this.f5485c0);
            this.f5479Q += this.f5485c0;
        } else {
            if (i6 != 8 && i6 != 9 && i6 != 10) {
                throw new IllegalStateException("Expected an int but was " + R() + E());
            }
            if (i6 == 10) {
                this.f5486d0 = Q();
            } else {
                if (i6 == 8) {
                    c6 = '\'';
                } else {
                    c6 = '\"';
                }
                this.f5486d0 = P(c6);
            }
            try {
                int parseInt = Integer.parseInt(this.f5486d0);
                this.f5483a0 = 0;
                int[] iArr2 = this.h0;
                int i9 = this.f5488f0 - 1;
                iArr2[i9] = iArr2[i9] + 1;
                return parseInt;
            } catch (NumberFormatException unused) {
            }
        }
        this.f5483a0 = 11;
        double parseDouble = Double.parseDouble(this.f5486d0);
        int i10 = (int) parseDouble;
        if (i10 == parseDouble) {
            this.f5486d0 = null;
            this.f5483a0 = 0;
            int[] iArr3 = this.h0;
            int i11 = this.f5488f0 - 1;
            iArr3[i11] = iArr3[i11] + 1;
            return i10;
        }
        throw new NumberFormatException("Expected an int but was " + this.f5486d0 + E());
    }

    public long nextLong() {
        char c6;
        int i6 = this.f5483a0;
        if (i6 == 0) {
            i6 = b();
        }
        if (i6 == 15) {
            this.f5483a0 = 0;
            int[] iArr = this.h0;
            int i7 = this.f5488f0 - 1;
            iArr[i7] = iArr[i7] + 1;
            return this.f5484b0;
        }
        if (i6 == 16) {
            this.f5486d0 = new String(this.f5478M, this.f5479Q, this.f5485c0);
            this.f5479Q += this.f5485c0;
        } else {
            if (i6 != 8 && i6 != 9 && i6 != 10) {
                throw new IllegalStateException("Expected a long but was " + R() + E());
            }
            if (i6 == 10) {
                this.f5486d0 = Q();
            } else {
                if (i6 == 8) {
                    c6 = '\'';
                } else {
                    c6 = '\"';
                }
                this.f5486d0 = P(c6);
            }
            try {
                long parseLong = Long.parseLong(this.f5486d0);
                this.f5483a0 = 0;
                int[] iArr2 = this.h0;
                int i8 = this.f5488f0 - 1;
                iArr2[i8] = iArr2[i8] + 1;
                return parseLong;
            } catch (NumberFormatException unused) {
            }
        }
        this.f5483a0 = 11;
        double parseDouble = Double.parseDouble(this.f5486d0);
        long j = (long) parseDouble;
        if (j == parseDouble) {
            this.f5486d0 = null;
            this.f5483a0 = 0;
            int[] iArr3 = this.h0;
            int i9 = this.f5488f0 - 1;
            iArr3[i9] = iArr3[i9] + 1;
            return j;
        }
        throw new NumberFormatException("Expected a long but was " + this.f5486d0 + E());
    }

    public String o() {
        return q(false);
    }

    public final String q(boolean z3) {
        StringBuilder sb = new StringBuilder("$");
        int i6 = 0;
        while (true) {
            int i7 = this.f5488f0;
            if (i6 < i7) {
                int i8 = this.f5487e0[i6];
                if (i8 != 1 && i8 != 2) {
                    if (i8 == 3 || i8 == 4 || i8 == 5) {
                        sb.append('.');
                        String str = this.f5489g0[i6];
                        if (str != null) {
                            sb.append(str);
                        }
                    }
                } else {
                    int i9 = this.h0[i6];
                    if (z3 && i9 > 0 && i6 == i7 - 1) {
                        i9--;
                    }
                    sb.append('[');
                    sb.append(i9);
                    sb.append(']');
                }
                i6++;
            } else {
                return sb.toString();
            }
        }
    }

    public String t() {
        return q(true);
    }

    public String toString() {
        return getClass().getSimpleName() + E();
    }
}
