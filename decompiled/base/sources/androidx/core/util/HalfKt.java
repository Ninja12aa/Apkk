package androidx.core.util;

import android.util.Half;

/* compiled from: Half.kt */
/* loaded from: classes.dex */
public final class HalfKt {
    public static final Half toHalf(short s) {
        return Half.valueOf(s);
    }

    public static final Half toHalf(double d) {
        return Half.valueOf((float) d);
    }

    public static final Half toHalf(float f) {
        return Half.valueOf(f);
    }

    public static final Half toHalf(String str) {
        return Half.valueOf(str);
    }
}
