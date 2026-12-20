package Ie;

import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BuiltInSerializers.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"LIe/w0;", "LEe/b;", "Lre/a;", "<init>", "()V", "kotlinx-serialization-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class w0 implements Ee.b<p284re.a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final w0 f3364a = new w0();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final a0 f3365b = new a0("kotlin.uuid.Uuid", Ge.e.i.f2486a);

    private w0() {
    }

    @Override // Ee.h, Ee.a
    @NotNull
    public final Ge.f a() {
        return f3365b;
    }

    @Override // Ee.a
    public final Object b(He.e decoder) {
        String string;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        p284re.a.C0454a c0454a = p284re.a.f35701c;
        String hexString = decoder.r();
        c0454a.getClass();
        Intrinsics.checkNotNullParameter(hexString, "uuidString");
        int length = hexString.length();
        int i10 = 0;
        if (length == 32) {
            Intrinsics.checkNotNullParameter(hexString, "hexString");
            Intrinsics.checkNotNullParameter(hexString, "hexString");
            long j10 = 0;
            while (i10 < 16) {
                long j11 = j10 << 4;
                char cCharAt = hexString.charAt(i10);
                if ((cCharAt >>> '\b') == 0) {
                    long j12 = p174kotlin.text.d.f32953b[cCharAt];
                    if (j12 >= 0) {
                        j10 = j11 | j12;
                        i10++;
                    }
                }
                p284re.c.b(i10, hexString, "a hexadecimal digit");
                throw null;
            }
            long j13 = 0;
            for (int i11 = 16; i11 < 32; i11++) {
                long j14 = j13 << 4;
                char cCharAt2 = hexString.charAt(i11);
                if ((cCharAt2 >>> '\b') == 0) {
                    long j15 = p174kotlin.text.d.f32953b[cCharAt2];
                    if (j15 >= 0) {
                        j13 = j14 | j15;
                    }
                }
                p284re.c.b(i11, hexString, "a hexadecimal digit");
                throw null;
            }
            p284re.a.f35701c.getClass();
            return (j10 == 0 && j13 == 0) ? p284re.a.f35702d : new p284re.a(j10, j13, null);
        }
        if (length != 36) {
            StringBuilder sb2 = new StringBuilder("Expected either a 36-char string in the standard hex-and-dash UUID format or a 32-char hexadecimal string, but was \"");
            if (hexString.length() <= 64) {
                string = hexString;
            } else {
                StringBuilder sb3 = new StringBuilder();
                String strSubstring = hexString.substring(0, 64);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                sb3.append(strSubstring);
                sb3.append("...");
                string = sb3.toString();
            }
            sb2.append(string);
            sb2.append("\" of length ");
            sb2.append(hexString.length());
            throw new IllegalArgumentException(sb2.toString());
        }
        Intrinsics.checkNotNullParameter(hexString, "hexDashString");
        Intrinsics.checkNotNullParameter(hexString, "hexDashString");
        long j16 = 0;
        while (i10 < 8) {
            long j17 = j16 << 4;
            char cCharAt3 = hexString.charAt(i10);
            if ((cCharAt3 >>> '\b') == 0) {
                long j18 = p174kotlin.text.d.f32953b[cCharAt3];
                if (j18 >= 0) {
                    j16 = j17 | j18;
                    i10++;
                }
            }
            p284re.c.b(i10, hexString, "a hexadecimal digit");
            throw null;
        }
        if (hexString.charAt(8) != '-') {
            p284re.c.b(8, hexString, "'-' (hyphen)");
            throw null;
        }
        long j19 = 0;
        for (int i12 = 9; i12 < 13; i12++) {
            long j20 = j19 << 4;
            char cCharAt4 = hexString.charAt(i12);
            if ((cCharAt4 >>> '\b') == 0) {
                long j21 = p174kotlin.text.d.f32953b[cCharAt4];
                if (j21 >= 0) {
                    j19 = j20 | j21;
                }
            }
            p284re.c.b(i12, hexString, "a hexadecimal digit");
            throw null;
        }
        if (hexString.charAt(13) != '-') {
            p284re.c.b(13, hexString, "'-' (hyphen)");
            throw null;
        }
        long j22 = 0;
        for (int i13 = 14; i13 < 18; i13++) {
            long j23 = j22 << 4;
            char cCharAt5 = hexString.charAt(i13);
            if ((cCharAt5 >>> '\b') == 0) {
                long j24 = p174kotlin.text.d.f32953b[cCharAt5];
                if (j24 >= 0) {
                    j22 = j23 | j24;
                }
            }
            p284re.c.b(i13, hexString, "a hexadecimal digit");
            throw null;
        }
        if (hexString.charAt(18) != '-') {
            p284re.c.b(18, hexString, "'-' (hyphen)");
            throw null;
        }
        long j25 = 0;
        for (int i14 = 19; i14 < 23; i14++) {
            long j26 = j25 << 4;
            char cCharAt6 = hexString.charAt(i14);
            if ((cCharAt6 >>> '\b') == 0) {
                long j27 = p174kotlin.text.d.f32953b[cCharAt6];
                if (j27 >= 0) {
                    j25 = j26 | j27;
                }
            }
            p284re.c.b(i14, hexString, "a hexadecimal digit");
            throw null;
        }
        if (hexString.charAt(23) != '-') {
            p284re.c.b(23, hexString, "'-' (hyphen)");
            throw null;
        }
        long j28 = 0;
        for (int i15 = 24; i15 < 36; i15++) {
            long j29 = j28 << 4;
            char cCharAt7 = hexString.charAt(i15);
            if ((cCharAt7 >>> '\b') == 0) {
                long j30 = p174kotlin.text.d.f32953b[cCharAt7];
                if (j30 >= 0) {
                    j28 = j29 | j30;
                }
            }
            p284re.c.b(i15, hexString, "a hexadecimal digit");
            throw null;
        }
        long j31 = (j16 << 32) | (j19 << 16) | j22;
        long j32 = (j25 << 48) | j28;
        p284re.a.f35701c.getClass();
        return (j31 == 0 && j32 == 0) ? p284re.a.f35702d : new p284re.a(j31, j32, null);
    }

    @Override // Ee.h
    public final void d(He.f encoder, Object obj) {
        p284re.a value = (p284re.a) obj;
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        encoder.C(value.toString());
    }
}
