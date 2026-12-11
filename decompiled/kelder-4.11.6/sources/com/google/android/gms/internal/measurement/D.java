package com.google.android.gms.internal.measurement;

/* loaded from: classes.dex */
public abstract class D extends AbstractC0823f0 {

    /* renamed from: T, reason: collision with root package name */
    public static final String f6780T;

    /* JADX WARN: Code restructure failed: missing block: B:3:0x000c, code lost:
    
        if (r0.matches("\\n|\\r(?:\\n)?") == false) goto L4;
     */
    static {
        /*
            java.lang.String r0 = "line.separator"
            java.lang.String r0 = java.lang.System.getProperty(r0)     // Catch: java.lang.SecurityException -> Le
            java.lang.String r1 = "\\n|\\r(?:\\n)?"
            boolean r1 = r0.matches(r1)     // Catch: java.lang.SecurityException -> Le
            if (r1 != 0) goto L10
        Le:
            java.lang.String r0 = "\n"
        L10:
            com.google.android.gms.internal.measurement.D.f6780T = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.D.<clinit>():void");
    }

    public static int g(int i5, String str) {
        while (i5 < str.length()) {
            int i6 = i5 + 1;
            if (str.charAt(i5) != '%') {
                i5 = i6;
            } else {
                if (i6 >= str.length()) {
                    throw new F4.f(F4.f.c(i5, -1, "trailing unquoted '%' character", str), 6);
                }
                char charAt = str.charAt(i6);
                if (charAt != '%' && charAt != 'n') {
                    return i5;
                }
                i5 += 2;
            }
        }
        return -1;
    }

    public final void f(int i5, int i6, String str, StringBuilder sb) {
        int i7 = i5;
        while (i5 < i6) {
            int i8 = i5 + 1;
            if (str.charAt(i5) == '%') {
                if (i8 == i6) {
                    break;
                }
                char charAt = str.charAt(i8);
                if (charAt == '%') {
                    sb.append((CharSequence) str, i7, i8);
                } else if (charAt == 'n') {
                    sb.append((CharSequence) str, i7, i5);
                    sb.append(f6780T);
                }
                i7 = i5 + 2;
                i5 = i7;
            }
            i5 = i8;
        }
        if (i7 < i6) {
            sb.append((CharSequence) str, i7, i6);
        }
    }
}
