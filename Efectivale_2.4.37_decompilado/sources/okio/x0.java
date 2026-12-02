package okio;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class x0 {
    public static final long a(String str, int i6, int i7) {
        int i8;
        char c7;
        s5.h.f(str, "<this>");
        if (i6 >= 0) {
            if (i7 >= i6) {
                if (i7 <= str.length()) {
                    long j6 = 0;
                    while (i6 < i7) {
                        char charAt = str.charAt(i6);
                        if (charAt < 128) {
                            j6++;
                        } else {
                            if (charAt < 2048) {
                                i8 = 2;
                            } else if (charAt >= 55296 && charAt <= 57343) {
                                int i9 = i6 + 1;
                                if (i9 < i7) {
                                    c7 = str.charAt(i9);
                                } else {
                                    c7 = 0;
                                }
                                if (charAt <= 56319 && c7 >= 56320 && c7 <= 57343) {
                                    j6 += 4;
                                    i6 += 2;
                                } else {
                                    j6++;
                                    i6 = i9;
                                }
                            } else {
                                i8 = 3;
                            }
                            j6 += i8;
                        }
                        i6++;
                    }
                    return j6;
                }
                throw new IllegalArgumentException(("endIndex > string.length: " + i7 + " > " + str.length()).toString());
            }
            throw new IllegalArgumentException(("endIndex < beginIndex: " + i7 + " < " + i6).toString());
        }
        throw new IllegalArgumentException(("beginIndex < 0: " + i6).toString());
    }

    public static /* synthetic */ long b(String str, int i6, int i7, int i8, Object obj) {
        if ((i8 & 1) != 0) {
            i6 = 0;
        }
        if ((i8 & 2) != 0) {
            i7 = str.length();
        }
        return a(str, i6, i7);
    }
}
