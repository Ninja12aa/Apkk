package b0;

import D.C0075d;
import D.W0;
import V.C0185a;
import X2.P3;
import Y.i;
import a5.o;
import android.util.Range;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import kotlin.jvm.internal.l;
import s5.h;
import u.AbstractC1781v;
import u.o0;

/* loaded from: classes.dex */
public class a implements v0.d {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f6309S = 1;

    /* renamed from: T, reason: collision with root package name */
    public int f6310T;

    /* renamed from: U, reason: collision with root package name */
    public String f6311U;

    /* renamed from: V, reason: collision with root package name */
    public final Object f6312V;

    /* renamed from: W, reason: collision with root package name */
    public final Object f6313W;

    /* renamed from: X, reason: collision with root package name */
    public final Object f6314X;

    public a(String str, int i5, C0185a c0185a, i iVar, C0075d c0075d) {
        this.f6311U = str;
        this.f6310T = i5;
        this.f6312V = c0185a;
        this.f6313W = iVar;
        this.f6314X = c0075d;
    }

    public static /* synthetic */ void k(a aVar, String str, int i5, int i6) {
        if ((i6 & 2) != 0) {
            i5 = aVar.f6310T;
        }
        aVar.j(i5, str, (i6 & 4) != 0 ? FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING : "It is possible to deserialize them using 'JsonBuilder.allowSpecialFloatingPointValues = true'");
        throw null;
    }

    public int a(CharSequence charSequence, int i5) {
        int i6 = i5 + 4;
        if (i6 < charSequence.length()) {
            ((StringBuilder) this.f6313W).append((char) (m(charSequence, i5 + 3) + (m(charSequence, i5) << 12) + (m(charSequence, i5 + 1) << 8) + (m(charSequence, i5 + 2) << 4)));
            return i6;
        }
        this.f6310T = i5;
        if (i6 < charSequence.length()) {
            return a(charSequence, this.f6310T);
        }
        k(this, "Unexpected EOF during unicode escape", 0, 6);
        throw null;
    }

    public boolean b() {
        int i5 = this.f6310T;
        if (i5 == -1) {
            return false;
        }
        while (true) {
            String str = (String) this.f6314X;
            if (i5 >= str.length()) {
                this.f6310T = i5;
                return false;
            }
            char charAt = str.charAt(i5);
            if (charAt != ' ' && charAt != '\n' && charAt != '\r' && charAt != '\t') {
                this.f6310T = i5;
                return (charAt == ',' || charAt == ':' || charAt == ']' || charAt == '}') ? false : true;
            }
            i5++;
        }
    }

    public void c(int i5, String str) {
        String str2 = (String) this.f6314X;
        if (str2.length() - i5 < str.length()) {
            k(this, "Unexpected end of boolean literal", 0, 6);
            throw null;
        }
        int length = str.length();
        for (int i6 = 0; i6 < length; i6++) {
            if (str.charAt(i6) != (str2.charAt(i5 + i6) | ' ')) {
                k(this, "Expected valid boolean literal prefix, but had '" + h() + '\'', 0, 6);
                throw null;
            }
        }
        this.f6310T = str.length() + i5;
    }

    public String d() {
        e('\"');
        int i5 = this.f6310T;
        String str = (String) this.f6314X;
        int f6 = o.f(str, '\"', i5, 4);
        if (f6 == -1) {
            h();
            l((byte) 1, false);
            throw null;
        }
        int i6 = i5;
        while (i6 < f6) {
            if (str.charAt(i6) == '\\') {
                int i7 = this.f6310T;
                char charAt = str.charAt(i6);
                boolean z2 = false;
                while (charAt != '\"') {
                    if (charAt == '\\') {
                        ((StringBuilder) this.f6313W).append((CharSequence) str, i7, i6);
                        int n4 = n(i6 + 1);
                        if (n4 == -1) {
                            k(this, "Expected escape sequence to continue, got EOF", 0, 6);
                            throw null;
                        }
                        int i8 = n4 + 1;
                        char charAt2 = str.charAt(n4);
                        if (charAt2 == 'u') {
                            i8 = a(str, i8);
                        } else {
                            char c6 = charAt2 < 'u' ? s5.c.f11755a[charAt2] : (char) 0;
                            if (c6 == 0) {
                                k(this, "Invalid escaped char '" + charAt2 + '\'', 0, 6);
                                throw null;
                            }
                            ((StringBuilder) this.f6313W).append(c6);
                        }
                        i7 = n(i8);
                        if (i7 == -1) {
                            k(this, "Unexpected EOF", i7, 4);
                            throw null;
                        }
                    } else {
                        i6++;
                        if (i6 >= str.length()) {
                            ((StringBuilder) this.f6313W).append((CharSequence) str, i7, i6);
                            i7 = n(i6);
                            if (i7 == -1) {
                                k(this, "Unexpected EOF", i7, 4);
                                throw null;
                            }
                        } else {
                            continue;
                            charAt = str.charAt(i6);
                        }
                    }
                    i6 = i7;
                    z2 = true;
                    charAt = str.charAt(i6);
                }
                String obj = !z2 ? str.subSequence(i7, i6).toString() : i(i7, i6);
                this.f6310T = i6 + 1;
                return obj;
            }
            i6++;
        }
        this.f6310T = f6 + 1;
        String substring = str.substring(i5, f6);
        l.e(substring, "substring(...)");
        return substring;
    }

    public void e(char c6) {
        int i5 = this.f6310T;
        if (i5 == -1) {
            q(c6);
            throw null;
        }
        while (true) {
            String str = (String) this.f6314X;
            if (i5 >= str.length()) {
                this.f6310T = -1;
                q(c6);
                throw null;
            }
            int i6 = i5 + 1;
            char charAt = str.charAt(i5);
            if (charAt != ' ' && charAt != '\n' && charAt != '\r' && charAt != '\t') {
                this.f6310T = i6;
                if (charAt == c6) {
                    return;
                }
                q(c6);
                throw null;
            }
            i5 = i6;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x0186, code lost:
    
        k(r22, "Numeric value overflow", 0, 6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x018b, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x014f, code lost:
    
        if (r5 != true) goto L103;
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x0151, code lost:
    
        r3 = java.lang.Math.pow(10.0d, r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x0191, code lost:
    
        throw new F4.f();
     */
    /* JADX WARN: Code restructure failed: missing block: B:107:0x0192, code lost:
    
        if (r14 == false) goto L107;
     */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x0194, code lost:
    
        return r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:110:0x0199, code lost:
    
        if (r10 == Long.MIN_VALUE) goto L111;
     */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x019c, code lost:
    
        return -r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x019d, code lost:
    
        k(r22, "Numeric value overflow", 0, 6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:114:0x01a2, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:116:0x01a3, code lost:
    
        k(r22, "Expected numeric literal", 0, 6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:117:0x01a8, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:118:0x0113, code lost:
    
        r3 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x00f2, code lost:
    
        k(r22, "Unexpected symbol '" + r15 + "' in numeric literal", 0, 6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x010a, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x010f, code lost:
    
        if (r12 == r1) goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x0111, code lost:
    
        r3 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x0114, code lost:
    
        if (r1 == r12) goto L74;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x0116, code lost:
    
        if (r14 == false) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x011a, code lost:
    
        if (r1 == (r12 - 1)) goto L74;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x0121, code lost:
    
        if (r19 == false) goto L84;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x0123, code lost:
    
        if (r3 == false) goto L82;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x012b, code lost:
    
        if (r2.charAt(r12) != '\"') goto L80;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x012d, code lost:
    
        r12 = r12 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x0130, code lost:
    
        k(r22, "Expected closing quotation mark", 0, 6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x0137, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x0138, code lost:
    
        k(r22, "EOF", 0, 6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x013d, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x013e, code lost:
    
        r22.f6310T = r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x0140, code lost:
    
        if (r21 == false) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x0142, code lost:
    
        r1 = r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x0145, code lost:
    
        if (r5 != false) goto L89;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x0147, code lost:
    
        r3 = java.lang.Math.pow(10.0d, -r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x0156, code lost:
    
        r1 = r1 * r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x015b, code lost:
    
        if (r1 > 9.223372036854776E18d) goto L101;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x0161, code lost:
    
        if (r1 < (-9.223372036854776E18d)) goto L101;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x0169, code lost:
    
        if (java.lang.Math.floor(r1) != r1) goto L99;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x016b, code lost:
    
        r10 = (long) r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x016d, code lost:
    
        k(r22, "Can't convert " + r1 + " to Long", 0, 6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x0185, code lost:
    
        throw null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public long f() {
        /*
            Method dump skipped, instructions count: 432
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: b0.a.f():long");
    }

    public String g() {
        String str = this.f6311U;
        if (str == null) {
            return d();
        }
        l.c(str);
        this.f6311U = null;
        return str;
    }

    @Override // v0.d
    public Object get() {
        B5.a.b("AudioEncAdPrflRslvr", "Using resolved AUDIO bitrate from AudioProfile");
        Range range = ((C0185a) this.f6312V).f3324a;
        C0075d c0075d = (C0075d) this.f6314X;
        int i5 = c0075d.f1073c;
        i iVar = (i) this.f6313W;
        int c6 = P3.c(i5, iVar.f4093c, c0075d.f1075e, iVar.f4092b, c0075d.f1074d, range);
        o0 o0Var = new o0();
        o0Var.f12062b = -1;
        o0Var.f12061a = this.f6311U;
        o0Var.f12062b = Integer.valueOf(this.f6310T);
        o0Var.f12063c = W0.f1008S;
        o0Var.f12066f = Integer.valueOf(iVar.f4093c);
        o0Var.f12065e = Integer.valueOf(iVar.f4092b);
        o0Var.f12064d = Integer.valueOf(c6);
        return o0Var.b();
    }

    public String h() {
        String str = this.f6311U;
        if (str != null) {
            l.c(str);
            this.f6311U = null;
            return str;
        }
        int o6 = o();
        String str2 = (String) this.f6314X;
        if (o6 >= str2.length() || o6 == -1) {
            k(this, "EOF", o6, 4);
            throw null;
        }
        byte b2 = h.b(str2.charAt(o6));
        if (b2 == 1) {
            return g();
        }
        if (b2 != 0) {
            k(this, "Expected beginning of the string, but got " + str2.charAt(o6), 0, 6);
            throw null;
        }
        boolean z2 = false;
        while (h.b(str2.charAt(o6)) == 0) {
            o6++;
            if (o6 >= str2.length()) {
                ((StringBuilder) this.f6313W).append((CharSequence) str2, this.f6310T, o6);
                int n4 = n(o6);
                if (n4 == -1) {
                    this.f6310T = o6;
                    return i(0, 0);
                }
                o6 = n4;
                z2 = true;
            }
        }
        String obj = !z2 ? str2.subSequence(this.f6310T, o6).toString() : i(this.f6310T, o6);
        this.f6310T = o6;
        return obj;
    }

    public String i(int i5, int i6) {
        ((StringBuilder) this.f6313W).append((CharSequence) this.f6314X, i5, i6);
        StringBuilder sb = (StringBuilder) this.f6313W;
        String sb2 = sb.toString();
        l.e(sb2, "toString(...)");
        sb.setLength(0);
        return sb2;
    }

    public void j(int i5, String message, String hint) {
        l.f(message, "message");
        l.f(hint, "hint");
        String message2 = message + " at path: " + ((B4.a) this.f6312V).f() + (hint.length() == 0 ? FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING : "\n".concat(hint));
        String input = (String) this.f6314X;
        l.f(message2, "message");
        l.f(input, "input");
        String message3 = message2 + "\nJSON input: " + ((Object) h.e(input, i5));
        l.f(message3, "message");
        if (i5 >= 0) {
            message3 = "Unexpected JSON token at offset " + i5 + ": " + message3;
        }
        l.f(message3, "message");
        throw new s5.d(message3);
    }

    public void l(byte b2, boolean z2) {
        String str = b2 == 1 ? "quotation mark '\"'" : b2 == 2 ? "string escape sequence '\\'" : b2 == 4 ? "comma ','" : b2 == 5 ? "colon ':'" : b2 == 6 ? "start of the object '{'" : b2 == 7 ? "end of the object '}'" : b2 == 8 ? "start of the array '['" : b2 == 9 ? "end of the array ']'" : b2 == 10 ? "end of the input" : b2 == Byte.MAX_VALUE ? "invalid token" : "valid token";
        int i5 = z2 ? this.f6310T - 1 : this.f6310T;
        int i6 = this.f6310T;
        String str2 = (String) this.f6314X;
        k(this, AbstractC1781v.e("Expected ", str, ", but had '", (i6 == str2.length() || i5 < 0) ? "EOF" : String.valueOf(str2.charAt(i5)), "' instead"), i5, 4);
        throw null;
    }

    public int m(CharSequence charSequence, int i5) {
        char charAt = charSequence.charAt(i5);
        if ('0' <= charAt && charAt < ':') {
            return charAt - '0';
        }
        if ('a' <= charAt && charAt < 'g') {
            return charAt - 'W';
        }
        if ('A' <= charAt && charAt < 'G') {
            return charAt - '7';
        }
        k(this, "Invalid toHexChar char '" + charAt + "' in unicode escape", 0, 6);
        throw null;
    }

    public int n(int i5) {
        if (i5 < ((String) this.f6314X).length()) {
            return i5;
        }
        return -1;
    }

    public int o() {
        char charAt;
        int i5 = this.f6310T;
        if (i5 == -1) {
            return i5;
        }
        while (true) {
            String str = (String) this.f6314X;
            if (i5 >= str.length() || !((charAt = str.charAt(i5)) == ' ' || charAt == '\n' || charAt == '\r' || charAt == '\t')) {
                break;
            }
            i5++;
        }
        this.f6310T = i5;
        return i5;
    }

    public boolean p() {
        int o6 = o();
        String str = (String) this.f6314X;
        if (o6 >= str.length() || o6 == -1 || str.charAt(o6) != ',') {
            return false;
        }
        this.f6310T++;
        return true;
    }

    public void q(char c6) {
        int i5 = this.f6310T;
        if (i5 > 0 && c6 == '\"') {
            try {
                this.f6310T = i5 - 1;
                String h6 = h();
                this.f6310T = i5;
                if (l.a(h6, "null")) {
                    j(this.f6310T - 1, "Expected string literal but 'null' literal was found", "Use 'coerceInputValues = true' in 'Json {}' builder to coerce nulls if property has a default value.");
                    throw null;
                }
            } catch (Throwable th) {
                this.f6310T = i5;
                throw th;
            }
        }
        l(h.b(c6), true);
        throw null;
    }

    public String toString() {
        switch (this.f6309S) {
            case 1:
                StringBuilder sb = new StringBuilder("JsonReader(source='");
                sb.append(this.f6314X);
                sb.append("', currentPosition=");
                sb.append(this.f6310T);
                sb.append(')');
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public a(String source) {
        l.f(source, "source");
        B4.a aVar = new B4.a(7, (byte) 0);
        aVar.f389c = new Object[8];
        int[] iArr = new int[8];
        for (int i5 = 0; i5 < 8; i5++) {
            iArr[i5] = -1;
        }
        aVar.f390d = iArr;
        aVar.f388b = -1;
        this.f6312V = aVar;
        this.f6313W = new StringBuilder();
        this.f6314X = source;
    }
}
