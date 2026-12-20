package Ke;

import kotlin.NoWhenBranchMatchedException;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: Ke.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AbstractJsonLexer.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b \u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"LKe/a;", "", "<init>", "()V", "kotlinx-serialization-json"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class AbstractC0882a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f4462a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public String f4464c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final u f4463b = new u();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final StringBuilder f4465d = new StringBuilder();

    public static /* synthetic */ void n(AbstractC0882a abstractC0882a, String str, int i10, String str2, int i11) {
        if ((i11 & 2) != 0) {
            i10 = abstractC0882a.f4462a;
        }
        if ((i11 & 4) != 0) {
            str2 = "";
        }
        abstractC0882a.m(i10, str, str2);
        throw null;
    }

    public final int a(int i10, CharSequence charSequence) {
        int i11 = i10 + 4;
        if (i11 < charSequence.length()) {
            this.f4465d.append((char) (o(i10 + 3, charSequence) + (o(i10, charSequence) << 12) + (o(i10 + 1, charSequence) << 8) + (o(i10 + 2, charSequence) << 4)));
            return i11;
        }
        this.f4462a = i10;
        if (i11 < charSequence.length()) {
            return a(this.f4462a, charSequence);
        }
        n(this, "Unexpected EOF during unicode escape", 0, null, 6);
        throw null;
    }

    public abstract boolean b();

    public final void c(int i10, String str) {
        if (getF4459e().length() - i10 < str.length()) {
            n(this, "Unexpected end of boolean literal", 0, null, 6);
            throw null;
        }
        int length = str.length();
        for (int i11 = 0; i11 < length; i11++) {
            if (str.charAt(i11) != (getF4459e().charAt(i10 + i11) | ' ')) {
                n(this, "Expected valid boolean literal prefix, but had '" + j() + '\'', 0, null, 6);
                throw null;
            }
        }
        this.f4462a = str.length() + i10;
    }

    @NotNull
    public abstract String d();

    public abstract byte e();

    public final byte f(byte b10) {
        byte bE = e();
        if (bE == b10) {
            return bE;
        }
        String strC = C0883b.c(b10);
        int i10 = this.f4462a;
        int i11 = i10 - 1;
        n(this, androidx.camera.camera2.pipe.internal.j.n("Expected ", strC, ", but had '", (i10 == getF4459e().length() || i11 < 0) ? "EOF" : String.valueOf(getF4459e().charAt(i11)), "' instead"), i11, null, 4);
        throw null;
    }

    public abstract void g(char c10);

    public final long h() {
        boolean z10;
        String str;
        double dPow;
        int iT = t(u());
        String str2 = "EOF";
        int i10 = 0;
        if (iT >= getF4459e().length() || iT == -1) {
            n(this, "EOF", 0, null, 6);
            throw null;
        }
        if (getF4459e().charAt(iT) == '\"') {
            iT++;
            if (iT == getF4459e().length()) {
                n(this, "EOF", 0, null, 6);
                throw null;
            }
            z10 = true;
        } else {
            z10 = false;
        }
        int i11 = iT;
        boolean z11 = false;
        boolean z12 = false;
        boolean z13 = false;
        long j10 = 0;
        long j11 = 0;
        while (true) {
            if (i11 == getF4459e().length()) {
                str = str2;
                break;
            }
            char cCharAt = getF4459e().charAt(i11);
            if ((cCharAt == 'e' || cCharAt == 'E') && !z11) {
                if (i11 == iT) {
                    n(this, "Unexpected symbol " + cCharAt + " in numeric literal", i10, null, 6);
                    throw null;
                }
                i11++;
                z11 = true;
            } else if (cCharAt == '-' && z11) {
                if (i11 == iT) {
                    n(this, "Unexpected symbol '-' in numeric literal", 0, null, 6);
                    throw null;
                }
                i11++;
                i10 = 0;
                z13 = false;
            } else if (cCharAt != '+' || !z11) {
                str = str2;
                if (cCharAt != '-') {
                    if (C0883b.b(cCharAt) != 0) {
                        break;
                    }
                    i11++;
                    int i12 = cCharAt - '0';
                    if (i12 < 0 || i12 >= 10) {
                        n(this, "Unexpected symbol '" + cCharAt + "' in numeric literal", 0, null, 6);
                        throw null;
                    }
                    if (z11) {
                        j10 = (j10 * ((long) 10)) + ((long) i12);
                    } else {
                        j11 = (j11 * ((long) 10)) - ((long) i12);
                        if (j11 > 0) {
                            n(this, "Numeric value overflow", 0, null, 6);
                            throw null;
                        }
                    }
                    str2 = str;
                    i10 = 0;
                } else {
                    if (i11 != iT) {
                        n(this, "Unexpected symbol '-' in numeric literal", 0, null, 6);
                        throw null;
                    }
                    i11++;
                    str2 = str;
                    i10 = 0;
                    z12 = true;
                }
            } else {
                if (i11 == iT) {
                    n(this, "Unexpected symbol '+' in numeric literal", 0, null, 6);
                    throw null;
                }
                i11++;
                i10 = 0;
            }
            z13 = true;
        }
        boolean z14 = i11 != iT;
        if (iT == i11 || (z12 && iT == i11 - 1)) {
            n(this, "Expected numeric literal", 0, null, 6);
            throw null;
        }
        if (z10) {
            if (!z14) {
                n(this, str, 0, null, 6);
                throw null;
            }
            if (getF4459e().charAt(i11) != '\"') {
                n(this, "Expected closing quotation mark", 0, null, 6);
                throw null;
            }
            i11++;
        }
        this.f4462a = i11;
        if (z11) {
            double d10 = j11;
            boolean z15 = z13;
            if (!z15) {
                dPow = Math.pow(10.0d, -j10);
            } else {
                if (!z15) {
                    throw new NoWhenBranchMatchedException();
                }
                dPow = Math.pow(10.0d, j10);
            }
            double d11 = d10 * dPow;
            if (d11 > 9.223372036854776E18d || d11 < -9.223372036854776E18d) {
                n(this, "Numeric value overflow", 0, null, 6);
                throw null;
            }
            if (Math.floor(d11) != d11) {
                n(this, "Can't convert " + d11 + " to Long", 0, null, 6);
                throw null;
            }
            j11 = (long) d11;
        }
        if (z12) {
            return j11;
        }
        if (j11 != Long.MIN_VALUE) {
            return -j11;
        }
        n(this, "Numeric value overflow", 0, null, 6);
        throw null;
    }

    @NotNull
    public final String i() {
        String str = this.f4464c;
        if (str == null) {
            return d();
        }
        Intrinsics.c(str);
        this.f4464c = null;
        return str;
    }

    @NotNull
    public final String j() {
        String strL;
        String str = this.f4464c;
        if (str != null) {
            Intrinsics.c(str);
            this.f4464c = null;
            return str;
        }
        int iU = u();
        if (iU >= getF4459e().length() || iU == -1) {
            n(this, "EOF", iU, null, 4);
            throw null;
        }
        byte b10 = C0883b.b(getF4459e().charAt(iU));
        if (b10 == 1) {
            return i();
        }
        if (b10 != 0) {
            n(this, "Expected beginning of the string, but got " + getF4459e().charAt(iU), 0, null, 6);
            throw null;
        }
        boolean z10 = false;
        while (C0883b.b(getF4459e().charAt(iU)) == 0) {
            iU++;
            if (iU >= getF4459e().length()) {
                this.f4465d.append((CharSequence) getF4459e(), this.f4462a, iU);
                int iT = t(iU);
                if (iT == -1) {
                    this.f4462a = iU;
                    return l(0, 0);
                }
                iU = iT;
                z10 = true;
            }
        }
        if (z10) {
            strL = l(this.f4462a, iU);
        } else {
            strL = getF4459e().subSequence(this.f4462a, iU).toString();
        }
        this.f4462a = iU;
        return strL;
    }

    @NotNull
    public final String k() {
        String strJ = j();
        if (!Intrinsics.a(strJ, "null") || getF4459e().charAt(this.f4462a - 1) == '\"') {
            return strJ;
        }
        n(this, "Unexpected 'null' value instead of string literal", 0, null, 6);
        throw null;
    }

    public final String l(int i10, int i11) {
        this.f4465d.append((CharSequence) getF4459e(), i10, i11);
        StringBuilder sb2 = this.f4465d;
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        sb2.setLength(0);
        return string;
    }

    @NotNull
    public final void m(int i10, @NotNull String message, @NotNull String hint) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(hint, "hint");
        String strConcat = hint.length() == 0 ? "" : "\n".concat(hint);
        StringBuilder sbL = B.l.l(message, " at path: ");
        sbL.append(this.f4463b.a());
        sbL.append(strConcat);
        throw s.e(i10, sbL.toString(), getF4459e());
    }

    public final int o(int i10, CharSequence charSequence) {
        char cCharAt = charSequence.charAt(i10);
        if ('0' <= cCharAt && cCharAt < ':') {
            return cCharAt - '0';
        }
        if ('a' <= cCharAt && cCharAt < 'g') {
            return cCharAt - 'W';
        }
        if ('A' <= cCharAt && cCharAt < 'G') {
            return cCharAt - '7';
        }
        n(this, "Invalid toHexChar char '" + cCharAt + "' in unicode escape", 0, null, 6);
        throw null;
    }

    @NotNull
    /* JADX INFO: renamed from: p */
    public abstract String getF4459e();

    @Nullable
    public abstract String q(@NotNull String str, boolean z10);

    public byte r() {
        String strP = getF4459e();
        int i10 = this.f4462a;
        while (true) {
            int iT = t(i10);
            if (iT == -1) {
                this.f4462a = iT;
                return (byte) 10;
            }
            char cCharAt = strP.charAt(iT);
            if (cCharAt != '\t' && cCharAt != '\n' && cCharAt != '\r' && cCharAt != ' ') {
                this.f4462a = iT;
                return C0883b.b(cCharAt);
            }
            i10 = iT + 1;
        }
    }

    @Nullable
    public final String s(boolean z10) {
        String strI;
        byte bR = r();
        if (z10) {
            if (bR != 1 && bR != 0) {
                return null;
            }
            strI = j();
        } else {
            if (bR != 1) {
                return null;
            }
            strI = i();
        }
        this.f4464c = strI;
        return strI;
    }

    public abstract int t(int i10);

    @NotNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("JsonReader(source='");
        sb2.append((Object) getF4459e());
        sb2.append("', currentPosition=");
        return androidx.camera.camera2.pipe.internal.j.o(sb2, this.f4462a, ')');
    }

    public abstract int u();

    public final boolean v() {
        int iU = u();
        String strP = getF4459e();
        if (iU >= strP.length() || iU == -1 || strP.charAt(iU) != ',') {
            return false;
        }
        this.f4462a++;
        return true;
    }

    public final boolean w(boolean z10) {
        int iT = t(u());
        int length = getF4459e().length() - iT;
        if (length < 4 || iT == -1) {
            return false;
        }
        for (int i10 = 0; i10 < 4; i10++) {
            if ("null".charAt(i10) != getF4459e().charAt(iT + i10)) {
                return false;
            }
        }
        if (length > 4 && C0883b.b(getF4459e().charAt(iT + 4)) == 0) {
            return false;
        }
        if (!z10) {
            return true;
        }
        this.f4462a = iT + 4;
        return true;
    }

    public final void x(char c10) {
        int i10 = this.f4462a;
        if (i10 > 0 && c10 == '\"') {
            try {
                this.f4462a = i10 - 1;
                String strJ = j();
                this.f4462a = i10;
                if (Intrinsics.a(strJ, "null")) {
                    m(this.f4462a - 1, "Expected string literal but 'null' literal was found", "Use 'coerceInputValues = true' in 'Json {}' builder to coerce nulls if property has a default value.");
                    throw null;
                }
            } catch (Throwable th) {
                this.f4462a = i10;
                throw th;
            }
        }
        String strC = C0883b.c(C0883b.b(c10));
        int i11 = this.f4462a;
        int i12 = i11 - 1;
        String str = ((I) this).f4459e;
        n(this, androidx.camera.camera2.pipe.internal.j.n("Expected ", strC, ", but had '", (i11 == str.length() || i12 < 0) ? "EOF" : String.valueOf(str.charAt(i12)), "' instead"), i12, null, 4);
        throw null;
    }
}
