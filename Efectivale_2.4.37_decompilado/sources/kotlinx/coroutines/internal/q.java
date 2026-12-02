package kotlinx.coroutines.internal;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract /* synthetic */ class q {
    public static final int a(String str, int i6, int i7, int i8) {
        return (int) o.c(str, i6, i7, i8);
    }

    public static final long b(String str, long j6, long j7, long j8) {
        String d6 = o.d(str);
        if (d6 == null) {
            return j6;
        }
        Long l6 = kotlin.text.l.l(d6);
        if (l6 != null) {
            long longValue = l6.longValue();
            if (j7 <= longValue && longValue <= j8) {
                return longValue;
            }
            throw new IllegalStateException(("System property '" + str + "' should be in range " + j7 + ".." + j8 + ", but is '" + longValue + '\'').toString());
        }
        throw new IllegalStateException(("System property '" + str + "' has unrecognized value '" + d6 + '\'').toString());
    }

    public static final boolean c(String str, boolean z6) {
        String d6 = o.d(str);
        if (d6 != null) {
            return Boolean.parseBoolean(d6);
        }
        return z6;
    }

    public static /* synthetic */ int d(String str, int i6, int i7, int i8, int i9, Object obj) {
        if ((i9 & 4) != 0) {
            i7 = 1;
        }
        if ((i9 & 8) != 0) {
            i8 = Integer.MAX_VALUE;
        }
        return o.b(str, i6, i7, i8);
    }

    public static /* synthetic */ long e(String str, long j6, long j7, long j8, int i6, Object obj) {
        if ((i6 & 4) != 0) {
            j7 = 1;
        }
        long j9 = j7;
        if ((i6 & 8) != 0) {
            j8 = Long.MAX_VALUE;
        }
        return o.c(str, j6, j9, j8);
    }
}
