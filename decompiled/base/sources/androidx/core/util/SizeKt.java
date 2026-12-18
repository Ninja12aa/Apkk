package androidx.core.util;

import android.util.Size;
import android.util.SizeF;

/* compiled from: Size.kt */
/* loaded from: classes.dex */
public final class SizeKt {
    public static final int component1(Size size) {
        return size.getWidth();
    }

    public static final int component2(Size size) {
        return size.getHeight();
    }

    public static final float component1(SizeF sizeF) {
        return sizeF.getWidth();
    }

    public static final float component2(SizeF sizeF) {
        return sizeF.getHeight();
    }

    public static final float component1(SizeFCompat sizeFCompat) {
        throw null;
    }

    public static final float component2(SizeFCompat sizeFCompat) {
        throw null;
    }
}
