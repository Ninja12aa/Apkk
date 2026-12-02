package j$.time.format;

import j$.util.Objects;

/* loaded from: classes2.dex */
public final class j implements f {

    /* renamed from: d, reason: collision with root package name */
    public static final String[] f12222d = {"+HH", "+HHmm", "+HH:mm", "+HHMM", "+HH:MM", "+HHMMss", "+HH:MM:ss", "+HHMMSS", "+HH:MM:SS", "+HHmmss", "+HH:mm:ss", "+H", "+Hmm", "+H:mm", "+HMM", "+H:MM", "+HMMss", "+H:MM:ss", "+HMMSS", "+H:MM:SS", "+Hmmss", "+H:mm:ss"};

    /* renamed from: e, reason: collision with root package name */
    public static final j f12223e = new j("+HH:MM:ss", "Z");

    /* renamed from: a, reason: collision with root package name */
    public final String f12224a;

    /* renamed from: b, reason: collision with root package name */
    public final int f12225b;

    /* renamed from: c, reason: collision with root package name */
    public final int f12226c;

    static {
        new j("+HH:MM:ss", "0");
    }

    public j(String str, String str2) {
        Objects.requireNonNull(str, "pattern");
        Objects.requireNonNull(str2, "noOffsetText");
        for (int i6 = 0; i6 < 22; i6++) {
            if (f12222d[i6].equals(str)) {
                this.f12225b = i6;
                this.f12226c = i6 % 11;
                this.f12224a = str2;
                return;
            }
        }
        throw new IllegalArgumentException("Invalid zone offset pattern: ".concat(str));
    }

    @Override // j$.time.format.f
    public final boolean h(p pVar, StringBuilder sb) {
        Long a7 = pVar.a(j$.time.temporal.a.OFFSET_SECONDS);
        boolean z6 = false;
        if (a7 == null) {
            return false;
        }
        long longValue = a7.longValue();
        int i6 = (int) longValue;
        if (longValue != i6) {
            throw new ArithmeticException();
        }
        String str = this.f12224a;
        if (i6 == 0) {
            sb.append(str);
            return true;
        }
        int abs = Math.abs((i6 / 3600) % 100);
        int abs2 = Math.abs((i6 / 60) % 60);
        int abs3 = Math.abs(i6 % 60);
        int length = sb.length();
        sb.append(i6 < 0 ? "-" : "+");
        if (this.f12225b < 11 || abs >= 10) {
            a(false, abs, sb);
        } else {
            sb.append((char) (abs + 48));
        }
        int i7 = this.f12226c;
        if ((i7 >= 3 && i7 <= 8) || ((i7 >= 9 && abs3 > 0) || (i7 >= 1 && abs2 > 0))) {
            a(i7 > 0 && i7 % 2 == 0, abs2, sb);
            abs += abs2;
            if (i7 == 7 || i7 == 8 || (i7 >= 5 && abs3 > 0)) {
                if (i7 > 0 && i7 % 2 == 0) {
                    z6 = true;
                }
                a(z6, abs3, sb);
                abs += abs3;
            }
        }
        if (abs == 0) {
            sb.setLength(length);
            sb.append(str);
        }
        return true;
    }

    public static void a(boolean z6, int i6, StringBuilder sb) {
        sb.append(z6 ? ":" : "");
        sb.append((char) ((i6 / 10) + 48));
        sb.append((char) ((i6 % 10) + 48));
    }

    public final String toString() {
        String replace = this.f12224a.replace("'", "''");
        return "Offset(" + f12222d[this.f12225b] + ",'" + replace + "')";
    }
}
