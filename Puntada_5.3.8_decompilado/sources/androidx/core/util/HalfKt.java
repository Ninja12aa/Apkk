package androidx.core.util;

import android.util.Half;
import androidx.annotation.RequiresApi;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes.dex */
public final class HalfKt {
    @RequiresApi
    @NotNull
    public static final Half toHalf(short s) {
        Half valueOf;
        valueOf = Half.valueOf(s);
        return valueOf;
    }

    @RequiresApi
    @NotNull
    public static final Half toHalf(double d) {
        Half valueOf;
        valueOf = Half.valueOf((float) d);
        return valueOf;
    }

    @RequiresApi
    @NotNull
    public static final Half toHalf(float f) {
        Half valueOf;
        valueOf = Half.valueOf(f);
        return valueOf;
    }

    @RequiresApi
    @NotNull
    public static final Half toHalf(@NotNull String str) {
        Half valueOf;
        valueOf = Half.valueOf(str);
        return valueOf;
    }
}
