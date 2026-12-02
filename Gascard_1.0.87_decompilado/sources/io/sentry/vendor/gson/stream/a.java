package io.sentry.vendor.gson.stream;

import com.google.android.libraries.barhopper.RecognitionOptions;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.Reader;
import java.util.Arrays;
import u0.j;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class a implements Closeable {

    /* renamed from: H, reason: collision with root package name */
    public final Reader f10429H;

    /* renamed from: b0, reason: collision with root package name */
    public long f10437b0;

    /* renamed from: c0, reason: collision with root package name */
    public int f10438c0;

    /* renamed from: d0, reason: collision with root package name */
    public String f10439d0;

    /* renamed from: e0, reason: collision with root package name */
    public int[] f10440e0;

    /* renamed from: g0, reason: collision with root package name */
    public String[] f10442g0;
    public int[] h0;

    /* renamed from: L, reason: collision with root package name */
    public boolean f10430L = false;

    /* renamed from: M, reason: collision with root package name */
    public final char[] f10431M = new char[RecognitionOptions.UPC_E];

    /* renamed from: Q, reason: collision with root package name */
    public int f10432Q = 0;

    /* renamed from: X, reason: collision with root package name */
    public int f10433X = 0;

    /* renamed from: Y, reason: collision with root package name */
    public int f10434Y = 0;

    /* renamed from: Z, reason: collision with root package name */
    public int f10435Z = 0;

    /* renamed from: a0, reason: collision with root package name */
    public int f10436a0 = 0;

    /* renamed from: f0, reason: collision with root package name */
    public int f10441f0 = 1;

    public a(Reader reader) {
        int[] iArr = new int[32];
        this.f10440e0 = iArr;
        iArr[0] = 6;
        this.f10442g0 = new String[32];
        this.h0 = new int[32];
        this.f10429H = reader;
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x002d, code lost:
    
        r10.f10432Q = r8;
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
        r10.f10432Q = r2;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String C(char c6) {
        char[] cArr;
        int i6;
        StringBuilder sb = null;
        do {
            int i7 = this.f10432Q;
            int i8 = this.f10433X;
            while (true) {
                int i9 = i8;
                int i10 = i7;
                while (true) {
                    cArr = this.f10431M;
                    if (i7 >= i9) {
                        break;
                    }
                    int i11 = i7 + 1;
                    char c7 = cArr[i7];
                    if (c7 == c6) {
                        this.f10432Q = i11;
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
                        this.f10434Y++;
                        this.f10435Z = i11;
                    }
                    i7 = i11;
                }
                sb.append(cArr, i10, i6);
                sb.append(L());
                i7 = this.f10432Q;
                i8 = this.f10433X;
            }
        } while (c(1));
        Q("Unterminated string");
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
    public final String E() {
        char[] cArr;
        String sb;
        StringBuilder sb2 = null;
        int i6 = 0;
        do {
            int i7 = 0;
            while (true) {
                int i8 = this.f10432Q;
                int i9 = i8 + i7;
                int i10 = this.f10433X;
                cArr = this.f10431M;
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
                    sb2.append(cArr, this.f10432Q, i7);
                    this.f10432Q += i7;
                }
            }
            i6 = i7;
            if (sb2 != null) {
                sb = new String(cArr, this.f10432Q, i6);
            } else {
                sb2.append(cArr, this.f10432Q, i6);
                sb = sb2.toString();
            }
            this.f10432Q += i6;
            return sb;
        } while (c(1));
        if (sb2 != null) {
        }
        this.f10432Q += i6;
        return sb;
    }

    public final void H(int i6) {
        int i7 = this.f10441f0;
        int[] iArr = this.f10440e0;
        if (i7 == iArr.length) {
            int i8 = i7 * 2;
            this.f10440e0 = Arrays.copyOf(iArr, i8);
            this.h0 = Arrays.copyOf(this.h0, i8);
            this.f10442g0 = (String[]) Arrays.copyOf(this.f10442g0, i8);
        }
        int[] iArr2 = this.f10440e0;
        int i9 = this.f10441f0;
        this.f10441f0 = i9 + 1;
        iArr2[i9] = i6;
    }

    public final char L() {
        int i6;
        if (this.f10432Q == this.f10433X && !c(1)) {
            Q("Unterminated escape sequence");
            throw null;
        }
        int i7 = this.f10432Q;
        int i8 = i7 + 1;
        this.f10432Q = i8;
        char[] cArr = this.f10431M;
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
                                    if (i7 + 5 > this.f10433X && !c(4)) {
                                        Q("Unterminated escape sequence");
                                        throw null;
                                    }
                                    int i9 = this.f10432Q;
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
                                            throw new NumberFormatException("\\u".concat(new String(cArr, this.f10432Q, 4)));
                                        }
                                        c7 = (char) (i6 + c9);
                                        i9++;
                                    }
                                    this.f10432Q += 4;
                                    return c7;
                                }
                                Q("Invalid escape sequence");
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
        this.f10434Y++;
        this.f10435Z = i8;
        return c6;
    }

    public final String M() {
        String C6;
        int i6 = this.f10436a0;
        if (i6 == 0) {
            i6 = b();
        }
        if (i6 == 14) {
            C6 = E();
        } else if (i6 == 12) {
            C6 = C('\'');
        } else if (i6 == 13) {
            C6 = C('\"');
        } else {
            throw new IllegalStateException("Expected a name but was " + peek() + q());
        }
        this.f10436a0 = 0;
        this.f10442g0[this.f10441f0 - 1] = C6;
        return C6;
    }

    public final void N(char c6) {
        do {
            int i6 = this.f10432Q;
            int i7 = this.f10433X;
            while (i6 < i7) {
                int i8 = i6 + 1;
                char c7 = this.f10431M[i6];
                if (c7 == c6) {
                    this.f10432Q = i8;
                    return;
                }
                if (c7 == '\\') {
                    this.f10432Q = i8;
                    L();
                    i6 = this.f10432Q;
                    i7 = this.f10433X;
                } else {
                    if (c7 == '\n') {
                        this.f10434Y++;
                        this.f10435Z = i8;
                    }
                    i6 = i8;
                }
            }
            this.f10432Q = i6;
        } while (c(1));
        Q("Unterminated string");
        throw null;
    }

    public final void P() {
        char c6;
        do {
            if (this.f10432Q < this.f10433X || c(1)) {
                int i6 = this.f10432Q;
                int i7 = i6 + 1;
                this.f10432Q = i7;
                c6 = this.f10431M[i6];
                if (c6 == '\n') {
                    this.f10434Y++;
                    this.f10435Z = i7;
                    return;
                }
            } else {
                return;
            }
        } while (c6 != '\r');
    }

    public final void Q(String str) {
        throw new IOException(str + q());
    }

    public final void a() {
        if (this.f10430L) {
            return;
        }
        Q("Use JsonReader.setLenient(true) to accept malformed JSON");
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:116:0x0215, code lost:
    
        if (o(r1) != false) goto L121;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x019d, code lost:
    
        r9 = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0218, code lost:
    
        if (r7 != 2) goto L184;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x021a, code lost:
    
        if (r13 == false) goto L176;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0220, code lost:
    
        if (r14 != Long.MIN_VALUE) goto L177;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0222, code lost:
    
        if (r17 == 0) goto L176;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0229, code lost:
    
        if (r14 != r21) goto L180;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x022b, code lost:
    
        if (r17 != 0) goto L176;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x022d, code lost:
    
        if (r17 == 0) goto L182;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0230, code lost:
    
        r14 = -r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0231, code lost:
    
        r23.f10437b0 = r14;
        r23.f10432Q += r11;
        r9 = 15;
        r23.f10436a0 = 15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0225, code lost:
    
        r9 = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x023d, code lost:
    
        if (r7 == r9) goto L189;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0240, code lost:
    
        if (r7 == 4) goto L189;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x0243, code lost:
    
        if (r7 != 7) goto L121;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0245, code lost:
    
        r23.f10438c0 = r11;
        r9 = 16;
        r23.f10436a0 = 16;
     */
    /* JADX WARN: Removed duplicated region for block: B:185:0x02c2  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x017d A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x027c A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x027d  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x00e8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b() {
        int t6;
        int i6;
        int t7;
        int i7;
        String str;
        String str2;
        int i8;
        char c6;
        long j;
        int i9;
        int i10;
        boolean z3;
        int i11;
        int[] iArr = this.f10440e0;
        int i12 = 1;
        int i13 = this.f10441f0 - 1;
        int i14 = iArr[i13];
        char[] cArr = this.f10431M;
        if (i14 == 1) {
            iArr[i13] = 2;
        } else if (i14 == 2) {
            int t8 = t(true);
            if (t8 != 44) {
                if (t8 != 59) {
                    if (t8 == 93) {
                        this.f10436a0 = 4;
                        return 4;
                    }
                    Q("Unterminated array");
                    throw null;
                }
                a();
            }
        } else if (i14 != 3 && i14 != 5) {
            if (i14 == 4) {
                iArr[i13] = 5;
                int t9 = t(true);
                if (t9 != 58) {
                    if (t9 == 61) {
                        a();
                        if (this.f10432Q < this.f10433X || c(1)) {
                            int i15 = this.f10432Q;
                            if (cArr[i15] == '>') {
                                this.f10432Q = i15 + 1;
                            }
                        }
                    } else {
                        Q("Expected ':'");
                        throw null;
                    }
                }
            } else if (i14 == 6) {
                if (this.f10430L) {
                    t(true);
                    int i16 = this.f10432Q;
                    int i17 = i16 - 1;
                    this.f10432Q = i17;
                    if ((i16 + 4 <= this.f10433X || c(5)) && cArr[i17] == ')' && cArr[i16] == ']' && cArr[i16 + 1] == '}' && cArr[i16 + 2] == '\'' && cArr[i16 + 3] == '\n') {
                        this.f10432Q += 5;
                    }
                }
                this.f10440e0[this.f10441f0 - 1] = 7;
            } else {
                if (i14 == 7) {
                    i6 = 0;
                    if (t(false) == -1) {
                        this.f10436a0 = 17;
                        return 17;
                    }
                    a();
                    this.f10432Q--;
                } else {
                    i6 = 0;
                    if (i14 == 8) {
                        throw new IllegalStateException("JsonReader is closed");
                    }
                }
                t7 = t(true);
                if (t7 == 34) {
                    if (t7 != 39) {
                        if (t7 != 44 && t7 != 59) {
                            if (t7 != 91) {
                                if (t7 != 93) {
                                    if (t7 != 123) {
                                        int i18 = this.f10432Q - 1;
                                        this.f10432Q = i18;
                                        char c7 = cArr[i18];
                                        if (c7 != 't' && c7 != 'T') {
                                            if (c7 != 'f' && c7 != 'F') {
                                                if (c7 == 'n' || c7 == 'N') {
                                                    str = "null";
                                                    str2 = "NULL";
                                                    i8 = 7;
                                                }
                                                i8 = i6;
                                                if (i8 == 0) {
                                                    return i8;
                                                }
                                                int i19 = this.f10432Q;
                                                int i20 = this.f10433X;
                                                int i21 = i6;
                                                int i22 = i21;
                                                int i23 = i22;
                                                boolean z4 = true;
                                                long j6 = 0;
                                                while (true) {
                                                    if (i19 + i22 == i20) {
                                                        if (i22 == cArr.length) {
                                                            break;
                                                        }
                                                        if (!c(i22 + 1)) {
                                                            j = 0;
                                                            break;
                                                        }
                                                        int i24 = this.f10432Q;
                                                        i20 = this.f10433X;
                                                        i19 = i24;
                                                    }
                                                    char c8 = cArr[i19 + i22];
                                                    j = 0;
                                                    if (c8 != '+') {
                                                        if (c8 != 'E' && c8 != 'e') {
                                                            if (c8 != '-') {
                                                                if (c8 != '.') {
                                                                    if (c8 < '0' || c8 > '9') {
                                                                        break;
                                                                    }
                                                                    if (i21 == i12 || i21 == 0) {
                                                                        i9 = i20;
                                                                        j6 = -(c8 - '0');
                                                                        i21 = 2;
                                                                    } else if (i21 == 2) {
                                                                        if (j6 == 0) {
                                                                            break;
                                                                        }
                                                                        i9 = i20;
                                                                        long j7 = (10 * j6) - (c8 - '0');
                                                                        if (j6 <= -922337203685477580L && (j6 != -922337203685477580L || j7 >= j6)) {
                                                                            z3 = false;
                                                                        } else {
                                                                            z3 = true;
                                                                        }
                                                                        z4 &= z3;
                                                                        j6 = j7;
                                                                    } else {
                                                                        i9 = i20;
                                                                        if (i21 == 3) {
                                                                            i21 = 4;
                                                                        } else if (i21 == 5 || i21 == 6) {
                                                                            i21 = 7;
                                                                        }
                                                                    }
                                                                    i22++;
                                                                    i20 = i9;
                                                                    i12 = 1;
                                                                } else {
                                                                    i9 = i20;
                                                                    if (i21 != 2) {
                                                                        break;
                                                                    }
                                                                    i21 = 3;
                                                                    i22++;
                                                                    i20 = i9;
                                                                    i12 = 1;
                                                                }
                                                            } else {
                                                                i9 = i20;
                                                                i10 = 6;
                                                                if (i21 == 0) {
                                                                    i21 = 1;
                                                                    i23 = 1;
                                                                    i22++;
                                                                    i20 = i9;
                                                                    i12 = 1;
                                                                } else {
                                                                    if (i21 != 5) {
                                                                        break;
                                                                    }
                                                                    i21 = i10;
                                                                    i22++;
                                                                    i20 = i9;
                                                                    i12 = 1;
                                                                }
                                                            }
                                                        } else {
                                                            i9 = i20;
                                                            if (i21 != 2 && i21 != 4) {
                                                                break;
                                                            }
                                                            i21 = 5;
                                                            i22++;
                                                            i20 = i9;
                                                            i12 = 1;
                                                        }
                                                        if (i11 == 0) {
                                                            return i11;
                                                        }
                                                        if (o(cArr[this.f10432Q])) {
                                                            a();
                                                            this.f10436a0 = 10;
                                                            return 10;
                                                        }
                                                        Q("Expected value");
                                                        throw null;
                                                    }
                                                    i9 = i20;
                                                    i10 = 6;
                                                    if (i21 != 5) {
                                                        break;
                                                    }
                                                    i21 = i10;
                                                    i22++;
                                                    i20 = i9;
                                                    i12 = 1;
                                                }
                                                i11 = 0;
                                                if (i11 == 0) {
                                                }
                                            } else {
                                                str = "false";
                                                str2 = "FALSE";
                                                i8 = 6;
                                            }
                                        } else {
                                            str = "true";
                                            str2 = "TRUE";
                                            i8 = 5;
                                        }
                                        int length = str.length();
                                        int i25 = 1;
                                        while (true) {
                                            if (i25 < length) {
                                                if ((this.f10432Q + i25 >= this.f10433X && !c(i25 + 1)) || ((c6 = cArr[this.f10432Q + i25]) != str.charAt(i25) && c6 != str2.charAt(i25))) {
                                                    break;
                                                }
                                                i25++;
                                            } else if ((this.f10432Q + length >= this.f10433X && !c(length + 1)) || !o(cArr[this.f10432Q + length])) {
                                                this.f10432Q += length;
                                                this.f10436a0 = i8;
                                            }
                                        }
                                        i8 = i6;
                                        if (i8 == 0) {
                                        }
                                    } else {
                                        this.f10436a0 = 1;
                                        return 1;
                                    }
                                } else {
                                    i7 = 1;
                                    if (i14 == 1) {
                                        this.f10436a0 = 4;
                                        return 4;
                                    }
                                }
                            } else {
                                this.f10436a0 = 3;
                                return 3;
                            }
                        } else {
                            i7 = 1;
                        }
                        if (i14 != i7 && i14 != 2) {
                            Q("Unexpected value");
                            throw null;
                        }
                        a();
                        this.f10432Q -= i7;
                        this.f10436a0 = 7;
                        return 7;
                    }
                    a();
                    this.f10436a0 = 8;
                    return 8;
                }
                this.f10436a0 = 9;
                return 9;
            }
        } else {
            iArr[i13] = 4;
            if (i14 == 5 && (t6 = t(true)) != 44) {
                if (t6 != 59) {
                    if (t6 == 125) {
                        this.f10436a0 = 2;
                        return 2;
                    }
                    Q("Unterminated object");
                    throw null;
                }
                a();
            }
            int t10 = t(true);
            if (t10 != 34) {
                if (t10 != 39) {
                    if (t10 != 125) {
                        a();
                        this.f10432Q--;
                        if (o((char) t10)) {
                            this.f10436a0 = 14;
                            return 14;
                        }
                        Q("Expected name");
                        throw null;
                    }
                    if (i14 != 5) {
                        this.f10436a0 = 2;
                        return 2;
                    }
                    Q("Expected name");
                    throw null;
                }
                a();
                this.f10436a0 = 12;
                return 12;
            }
            this.f10436a0 = 13;
            return 13;
        }
        i6 = 0;
        t7 = t(true);
        if (t7 == 34) {
        }
    }

    public final boolean c(int i6) {
        int i7;
        int i8;
        int i9 = this.f10435Z;
        int i10 = this.f10432Q;
        this.f10435Z = i9 - i10;
        int i11 = this.f10433X;
        char[] cArr = this.f10431M;
        if (i11 != i10) {
            int i12 = i11 - i10;
            this.f10433X = i12;
            System.arraycopy(cArr, i10, cArr, 0, i12);
        } else {
            this.f10433X = 0;
        }
        this.f10432Q = 0;
        do {
            int i13 = this.f10433X;
            int read = this.f10429H.read(cArr, i13, cArr.length - i13);
            if (read == -1) {
                return false;
            }
            i7 = this.f10433X + read;
            this.f10433X = i7;
            if (this.f10434Y == 0 && (i8 = this.f10435Z) == 0 && i7 > 0 && cArr[0] == 65279) {
                this.f10432Q++;
                this.f10435Z = i8 + 1;
                i6++;
            }
        } while (i7 < i6);
        return true;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f10436a0 = 0;
        this.f10440e0[0] = 8;
        this.f10441f0 = 1;
        this.f10429H.close();
    }

    public final boolean hasNext() {
        int i6 = this.f10436a0;
        if (i6 == 0) {
            i6 = b();
        }
        if (i6 != 2 && i6 != 4) {
            return true;
        }
        return false;
    }

    public final double nextDouble() {
        char c6;
        int i6 = this.f10436a0;
        if (i6 == 0) {
            i6 = b();
        }
        if (i6 == 15) {
            this.f10436a0 = 0;
            int[] iArr = this.h0;
            int i7 = this.f10441f0 - 1;
            iArr[i7] = iArr[i7] + 1;
            return this.f10437b0;
        }
        if (i6 == 16) {
            this.f10439d0 = new String(this.f10431M, this.f10432Q, this.f10438c0);
            this.f10432Q += this.f10438c0;
        } else if (i6 != 8 && i6 != 9) {
            if (i6 == 10) {
                this.f10439d0 = E();
            } else if (i6 != 11) {
                throw new IllegalStateException("Expected a double but was " + peek() + q());
            }
        } else {
            if (i6 == 8) {
                c6 = '\'';
            } else {
                c6 = '\"';
            }
            this.f10439d0 = C(c6);
        }
        this.f10436a0 = 11;
        double parseDouble = Double.parseDouble(this.f10439d0);
        if (!this.f10430L && (Double.isNaN(parseDouble) || Double.isInfinite(parseDouble))) {
            throw new IOException("JSON forbids NaN and infinities: " + parseDouble + q());
        }
        this.f10439d0 = null;
        this.f10436a0 = 0;
        int[] iArr2 = this.h0;
        int i8 = this.f10441f0 - 1;
        iArr2[i8] = iArr2[i8] + 1;
        return parseDouble;
    }

    public final boolean o(char c6) {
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

    public final b peek() {
        int i6 = this.f10436a0;
        if (i6 == 0) {
            i6 = b();
        }
        switch (i6) {
            case 1:
                return b.BEGIN_OBJECT;
            case 2:
                return b.END_OBJECT;
            case 3:
                return b.BEGIN_ARRAY;
            case 4:
                return b.END_ARRAY;
            case 5:
            case j.STRING_SET_FIELD_NUMBER /* 6 */:
                return b.BOOLEAN;
            case j.DOUBLE_FIELD_NUMBER /* 7 */:
                return b.NULL;
            case 8:
            case 9:
            case 10:
            case 11:
                return b.STRING;
            case 12:
            case 13:
            case 14:
                return b.NAME;
            case 15:
            case RecognitionOptions.DATA_MATRIX /* 16 */:
                return b.NUMBER;
            case 17:
                return b.END_DOCUMENT;
            default:
                throw new AssertionError();
        }
    }

    public final String q() {
        int i6 = this.f10434Y + 1;
        int i7 = (this.f10432Q - this.f10435Z) + 1;
        StringBuilder sb = new StringBuilder(" at line ");
        sb.append(i6);
        sb.append(" column ");
        sb.append(i7);
        sb.append(" path ");
        StringBuilder sb2 = new StringBuilder("$");
        int i8 = this.f10441f0;
        for (int i9 = 0; i9 < i8; i9++) {
            int i10 = this.f10440e0[i9];
            if (i10 != 1 && i10 != 2) {
                if (i10 == 3 || i10 == 4 || i10 == 5) {
                    sb2.append('.');
                    String str = this.f10442g0[i9];
                    if (str != null) {
                        sb2.append(str);
                    }
                }
            } else {
                sb2.append('[');
                sb2.append(this.h0[i9]);
                sb2.append(']');
            }
        }
        sb.append(sb2.toString());
        return sb.toString();
    }

    public final int t(boolean z3) {
        char c6;
        int i6 = this.f10432Q;
        int i7 = this.f10433X;
        while (true) {
            if (i6 == i7) {
                this.f10432Q = i6;
                if (!c(1)) {
                    if (!z3) {
                        return -1;
                    }
                    throw new EOFException("End of input" + q());
                }
                i6 = this.f10432Q;
                i7 = this.f10433X;
            }
            int i8 = i6 + 1;
            char[] cArr = this.f10431M;
            c6 = cArr[i6];
            if (c6 == '\n') {
                this.f10434Y++;
                this.f10435Z = i8;
            } else if (c6 != ' ' && c6 != '\r' && c6 != '\t') {
                if (c6 == '/') {
                    this.f10432Q = i8;
                    if (i8 == i7) {
                        this.f10432Q = i6;
                        boolean c7 = c(2);
                        this.f10432Q++;
                        if (!c7) {
                            break;
                        }
                    }
                    a();
                    int i9 = this.f10432Q;
                    char c8 = cArr[i9];
                    if (c8 != '*') {
                        if (c8 != '/') {
                            break;
                        }
                        this.f10432Q = i9 + 1;
                        P();
                        i6 = this.f10432Q;
                        i7 = this.f10433X;
                    } else {
                        this.f10432Q = i9 + 1;
                        while (true) {
                            if (this.f10432Q + 2 > this.f10433X && !c(2)) {
                                Q("Unterminated comment");
                                throw null;
                            }
                            int i10 = this.f10432Q;
                            if (cArr[i10] == '\n') {
                                this.f10434Y++;
                                this.f10435Z = i10 + 1;
                            } else {
                                for (int i11 = 0; i11 < 2; i11++) {
                                    if (cArr[this.f10432Q + i11] != "*/".charAt(i11)) {
                                        break;
                                    }
                                }
                                i6 = this.f10432Q + 2;
                                i7 = this.f10433X;
                                break;
                            }
                            this.f10432Q++;
                        }
                    }
                } else if (c6 == '#') {
                    this.f10432Q = i8;
                    a();
                    P();
                    i6 = this.f10432Q;
                    i7 = this.f10433X;
                } else {
                    this.f10432Q = i8;
                    return c6;
                }
            }
            i6 = i8;
        }
        return c6;
    }

    public final String toString() {
        return a.class.getSimpleName() + q();
    }
}
