package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class O0 extends RuntimeException {
    private O0(String str, String str2) {
        super(str);
    }

    public static O0 a(int i10, int i11, String str, String str2) {
        return new O0(e(i10, i11, str, str2), str2);
    }

    public static O0 b(int i10, String str, String str2) {
        return new O0(e(i10, i10 + 1, str, str2), str2);
    }

    public static O0 c(int i10, String str, String str2) {
        return new O0(e(i10, -1, str, str2), str2);
    }

    public static O0 d(String str, String str2) {
        return new O0(str, str2);
    }

    public static String e(int i10, int i11, String str, String str2) {
        if (i11 < 0) {
            i11 = str2.length();
        }
        StringBuilder sb2 = new StringBuilder(str);
        sb2.append(": ");
        if (i10 > 8) {
            sb2.append("...");
            sb2.append((CharSequence) str2, i10 - 5, i10);
        } else {
            sb2.append((CharSequence) str2, 0, i10);
        }
        sb2.append('[');
        sb2.append(str2.substring(i10, i11));
        sb2.append(']');
        if (str2.length() - i11 > 8) {
            sb2.append((CharSequence) str2, i11, i11 + 5);
            sb2.append("...");
        } else {
            sb2.append((CharSequence) str2, i11, str2.length());
        }
        return sb2.toString();
    }

    @Override // java.lang.Throwable
    public final synchronized Throwable fillInStackTrace() {
        return this;
    }
}
