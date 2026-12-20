package com.google.common.io;

import com.google.common.base.l;
import com.google.common.base.o;
import com.google.common.base.z;
import java.math.RoundingMode;
import java.util.Arrays;

/* JADX INFO: compiled from: BaseEncoding.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c f20934a;

    /* JADX INFO: renamed from: com.google.common.io.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: BaseEncoding.java */
    public static final class C0237a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f20935a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final char[] f20936b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f20937c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f20938d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f20939e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f20940f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final byte[] f20941g;

        public C0237a(String str, char[] cArr) {
            str.getClass();
            this.f20935a = str;
            cArr.getClass();
            this.f20936b = cArr;
            try {
                int iB = com.google.common.math.a.b(cArr.length, RoundingMode.UNNECESSARY);
                this.f20938d = iB;
                int iMin = Math.min(8, Integer.lowestOneBit(iB));
                try {
                    this.f20939e = 8 / iMin;
                    this.f20940f = iB / iMin;
                    this.f20937c = cArr.length - 1;
                    byte[] bArr = new byte[128];
                    Arrays.fill(bArr, (byte) -1);
                    for (int i10 = 0; i10 < cArr.length; i10++) {
                        char c10 = cArr[i10];
                        if (!(c10 < 128)) {
                            throw new IllegalArgumentException(z.a("Non-ASCII character: %s", Character.valueOf(c10)));
                        }
                        if (!(bArr[c10] == -1)) {
                            throw new IllegalArgumentException(z.a("Duplicate character: %s", Character.valueOf(c10)));
                        }
                        bArr[c10] = (byte) i10;
                    }
                    this.f20941g = bArr;
                    boolean[] zArr = new boolean[this.f20939e];
                    for (int i11 = 0; i11 < this.f20940f; i11++) {
                        zArr[com.google.common.math.a.a(i11 * 8, this.f20938d, RoundingMode.CEILING)] = true;
                    }
                } catch (ArithmeticException e10) {
                    String str2 = new String(cArr);
                    throw new IllegalArgumentException(str2.length() != 0 ? "Illegal alphabet ".concat(str2) : new String("Illegal alphabet "), e10);
                }
            } catch (ArithmeticException e11) {
                int length = cArr.length;
                StringBuilder sb2 = new StringBuilder(35);
                sb2.append("Illegal alphabet length ");
                sb2.append(length);
                throw new IllegalArgumentException(sb2.toString(), e11);
            }
        }

        public final boolean equals(Object obj) {
            if (obj instanceof C0237a) {
                return Arrays.equals(this.f20936b, ((C0237a) obj).f20936b);
            }
            return false;
        }

        public final int hashCode() {
            return Arrays.hashCode(this.f20936b);
        }

        public final String toString() {
            return this.f20935a;
        }
    }

    /* JADX INFO: compiled from: BaseEncoding.java */
    public static final class b extends d {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final char[] f20942d;

        private b(C0237a c0237a) {
            super(c0237a, null);
            this.f20942d = new char[512];
            o.e(c0237a.f20936b.length == 16);
            for (int i10 = 0; i10 < 256; i10++) {
                char[] cArr = this.f20942d;
                char[] cArr2 = c0237a.f20936b;
                cArr[i10] = cArr2[i10 >>> 4];
                cArr[i10 | 256] = cArr2[i10 & 15];
            }
        }

        public b(String str, String str2) {
            this(new C0237a(str, str2.toCharArray()));
        }
    }

    /* JADX INFO: compiled from: BaseEncoding.java */
    public static final class c extends d {
        private c(C0237a c0237a, Character ch) {
            super(c0237a, ch);
            o.e(c0237a.f20936b.length == 64);
        }

        public c(String str, String str2, Character ch) {
            this(new C0237a(str, str2.toCharArray()), ch);
        }

        public final void b(StringBuilder sb2, byte[] bArr, int i10) {
            int i11 = 0;
            o.k(0, i10, bArr.length);
            for (int i12 = i10; i12 >= 3; i12 -= 3) {
                int i13 = i11 + 2;
                int i14 = ((bArr[i11 + 1] & 255) << 8) | ((bArr[i11] & 255) << 16);
                i11 += 3;
                int i15 = i14 | (bArr[i13] & 255);
                C0237a c0237a = this.f20943b;
                sb2.append(c0237a.f20936b[i15 >>> 18]);
                char[] cArr = c0237a.f20936b;
                sb2.append(cArr[(i15 >>> 12) & 63]);
                sb2.append(cArr[(i15 >>> 6) & 63]);
                sb2.append(cArr[i15 & 63]);
            }
            if (i11 < i10) {
                int i16 = i10 - i11;
                o.k(i11, i11 + i16, bArr.length);
                C0237a c0237a2 = this.f20943b;
                int i17 = 0;
                o.e(i16 <= c0237a2.f20940f);
                long j10 = 0;
                for (int i18 = 0; i18 < i16; i18++) {
                    j10 = (j10 | ((long) (bArr[i11 + i18] & 255))) << 8;
                }
                int i19 = c0237a2.f20938d;
                int i20 = ((i16 + 1) * 8) - i19;
                while (i17 < i16 * 8) {
                    sb2.append(c0237a2.f20936b[((int) (j10 >>> (i20 - i17))) & c0237a2.f20937c]);
                    i17 += i19;
                }
                Character ch = this.f20944c;
                if (ch != null) {
                    while (i17 < c0237a2.f20940f * 8) {
                        sb2.append(ch.charValue());
                        i17 += i19;
                    }
                }
            }
        }
    }

    /* JADX INFO: compiled from: BaseEncoding.java */
    public static class d extends a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final C0237a f20943b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Character f20944c;

        /* JADX WARN: Code duplicated, block: B:9:0x001a  */
        public d(C0237a c0237a, Character ch) {
            boolean z10;
            c0237a.getClass();
            this.f20943b = c0237a;
            if (ch != null) {
                char cCharValue = ch.charValue();
                byte[] bArr = c0237a.f20941g;
                if (cCharValue >= bArr.length || bArr[cCharValue] == -1) {
                    z10 = true;
                } else {
                    z10 = false;
                }
            } else {
                z10 = true;
            }
            o.c(ch, z10, "Padding character %s was already in alphabet");
            this.f20944c = ch;
        }

        public d(String str, String str2, Character ch) {
            this(new C0237a(str, str2.toCharArray()), ch);
        }

        public final int a(int i10) {
            C0237a c0237a = this.f20943b;
            return com.google.common.math.a.a(i10, c0237a.f20940f, RoundingMode.CEILING) * c0237a.f20939e;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof d)) {
                return false;
            }
            d dVar = (d) obj;
            return this.f20943b.equals(dVar.f20943b) && l.a(this.f20944c, dVar.f20944c);
        }

        public final int hashCode() {
            return Arrays.hashCode(this.f20943b.f20936b) ^ Arrays.hashCode(new Object[]{this.f20944c});
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("BaseEncoding.");
            C0237a c0237a = this.f20943b;
            sb2.append(c0237a.f20935a);
            if (8 % c0237a.f20938d != 0) {
                Character ch = this.f20944c;
                if (ch == null) {
                    sb2.append(".omitPadding()");
                } else {
                    sb2.append(".withPadChar('");
                    sb2.append(ch);
                    sb2.append("')");
                }
            }
            return sb2.toString();
        }
    }

    static {
        new c("base64()", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/", '=');
        f20934a = new c("base64Url()", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789-_", '=');
        new d("base32()", "ABCDEFGHIJKLMNOPQRSTUVWXYZ234567", '=');
        new d("base32Hex()", "0123456789ABCDEFGHIJKLMNOPQRSTUV", '=');
        new b("base16()", "0123456789ABCDEF");
    }
}
