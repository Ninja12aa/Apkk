package p3;

import X2.E4;
import Y2.AbstractC0447j0;
import java.io.IOException;
import java.math.RoundingMode;
import java.util.Objects;

/* loaded from: classes.dex */
public class d {

    /* renamed from: c, reason: collision with root package name */
    public static final c f11517c;

    /* renamed from: a, reason: collision with root package name */
    public final C1682a f11518a;

    /* renamed from: b, reason: collision with root package name */
    public final Character f11519b;

    static {
        new c("base64()", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/");
        f11517c = new c("base64Url()", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789-_");
        new d("base32()", "ABCDEFGHIJKLMNOPQRSTUVWXYZ234567");
        new d("base32Hex()", "0123456789ABCDEFGHIJKLMNOPQRSTUV");
        new b();
    }

    public d(C1682a c1682a, Character ch) {
        boolean z2;
        this.f11518a = c1682a;
        if (ch != null) {
            char charValue = ch.charValue();
            byte[] bArr = c1682a.f11515g;
            if (charValue < bArr.length && bArr[charValue] != -1) {
                z2 = false;
                E4.c(z2, "Padding character %s was already in alphabet", ch);
                this.f11519b = ch;
            }
        }
        z2 = true;
        E4.c(z2, "Padding character %s was already in alphabet", ch);
        this.f11519b = ch;
    }

    public final String a(byte[] bArr) {
        int length = bArr.length;
        E4.h(0, length, bArr.length);
        C1682a c1682a = this.f11518a;
        int i5 = c1682a.f11513e;
        RoundingMode roundingMode = RoundingMode.CEILING;
        StringBuilder sb = new StringBuilder(AbstractC0447j0.a(length, c1682a.f11514f) * i5);
        try {
            c(sb, bArr, length);
            return sb.toString();
        } catch (IOException e6) {
            throw new AssertionError(e6);
        }
    }

    public final void b(int i5, int i6, StringBuilder sb, byte[] bArr) {
        E4.h(i5, i5 + i6, bArr.length);
        C1682a c1682a = this.f11518a;
        int i7 = 0;
        E4.b(i6 <= c1682a.f11514f);
        long j = 0;
        for (int i8 = 0; i8 < i6; i8++) {
            j = (j | (bArr[i5 + i8] & 255)) << 8;
        }
        int i9 = c1682a.f11512d;
        int i10 = ((i6 + 1) * 8) - i9;
        while (i7 < i6 * 8) {
            sb.append(c1682a.f11510b[((int) (j >>> (i10 - i7))) & c1682a.f11511c]);
            i7 += i9;
        }
        Character ch = this.f11519b;
        if (ch != null) {
            while (i7 < c1682a.f11514f * 8) {
                sb.append(ch.charValue());
                i7 += i9;
            }
        }
    }

    public void c(StringBuilder sb, byte[] bArr, int i5) {
        int i6 = 0;
        E4.h(0, i5, bArr.length);
        while (i6 < i5) {
            C1682a c1682a = this.f11518a;
            b(i6, Math.min(c1682a.f11514f, i5 - i6), sb, bArr);
            i6 += c1682a.f11514f;
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof d) {
            d dVar = (d) obj;
            if (this.f11518a.equals(dVar.f11518a) && Objects.equals(this.f11519b, dVar.f11519b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f11518a.hashCode() ^ Objects.hashCode(this.f11519b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BaseEncoding.");
        C1682a c1682a = this.f11518a;
        sb.append(c1682a);
        if (8 % c1682a.f11512d != 0) {
            Character ch = this.f11519b;
            if (ch == null) {
                sb.append(".omitPadding()");
            } else {
                sb.append(".withPadChar('");
                sb.append(ch);
                sb.append("')");
            }
        }
        return sb.toString();
    }

    public d(String str, String str2) {
        this(new C1682a(str, str2.toCharArray()), (Character) '=');
    }
}
