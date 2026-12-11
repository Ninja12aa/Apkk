package F4;

/* loaded from: classes.dex */
public final class f extends RuntimeException {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f1645S;

    public /* synthetic */ f() {
        this.f1645S = 0;
    }

    public static f a(int i5, int i6, String str, String str2) {
        return new f(c(i5, i6, str, str2), 6);
    }

    public static f b(int i5, String str, String str2) {
        return new f(c(i5, i5 + 1, str, str2), 6);
    }

    public static String c(int i5, int i6, String str, String str2) {
        if (i6 < 0) {
            i6 = str2.length();
        }
        StringBuilder sb = new StringBuilder(str);
        sb.append(": ");
        if (i5 > 8) {
            sb.append("...");
            sb.append((CharSequence) str2, i5 - 5, i5);
        } else {
            sb.append((CharSequence) str2, 0, i5);
        }
        sb.append('[');
        sb.append(str2.substring(i5, i6));
        sb.append(']');
        if (str2.length() - i6 > 8) {
            sb.append((CharSequence) str2, i6, i6 + 5);
            sb.append("...");
        } else {
            sb.append((CharSequence) str2, i6, str2.length());
        }
        return sb.toString();
    }

    @Override // java.lang.Throwable
    public synchronized Throwable fillInStackTrace() {
        switch (this.f1645S) {
            case 6:
                synchronized (this) {
                }
                return this;
            default:
                return super.fillInStackTrace();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ f(int i5, String str, Throwable th) {
        super(str, th);
        this.f1645S = i5;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ f(String str, int i5) {
        super(str);
        this.f1645S = i5;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ f(Throwable th) {
        super(th);
        this.f1645S = 4;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public f(java.lang.String r3, java.lang.String[] r4, java.lang.String[] r5) {
        /*
            r2 = this;
            r0 = 7
            r2.f1645S = r0
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Could not find '"
            r0.<init>(r1)
            r0.append(r3)
            java.lang.String r3 = "'. Looked for: "
            r0.append(r3)
            java.lang.String r3 = java.util.Arrays.toString(r4)
            r0.append(r3)
            java.lang.String r3 = ", but only found: "
            r0.append(r3)
            java.lang.String r3 = java.util.Arrays.toString(r5)
            java.lang.String r4 = "."
            java.lang.String r3 = B.AbstractC0020i.m(r0, r3, r4)
            r2.<init>(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: F4.f.<init>(java.lang.String, java.lang.String[], java.lang.String[]):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(String str) {
        super(str.toString());
        this.f1645S = 8;
    }
}
