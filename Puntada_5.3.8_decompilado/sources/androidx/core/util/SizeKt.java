package androidx.core.util;

import android.util.Size;
import android.util.SizeF;
import androidx.annotation.RequiresApi;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes.dex */
public final class SizeKt {
    @RequiresApi
    public static final int component1(@NotNull Size size) {
        return size.getWidth();
    }

    @RequiresApi
    public static final int component2(@NotNull Size size) {
        return size.getHeight();
    }

    @RequiresApi
    public static final float component1(@NotNull SizeF sizeF) {
        return sizeF.getWidth();
    }

    @RequiresApi
    public static final float component2(@NotNull SizeF sizeF) {
        return sizeF.getHeight();
    }

    public static final float component1(@NotNull SizeFCompat sizeFCompat) {
        throw null;
    }

    public static final float component2(@NotNull SizeFCompat sizeFCompat) {
        throw null;
    }
}
