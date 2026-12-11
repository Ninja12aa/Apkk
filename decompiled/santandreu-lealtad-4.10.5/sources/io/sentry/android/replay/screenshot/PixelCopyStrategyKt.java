package io.sentry.android.replay.screenshot;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PixelCopyStrategy.kt */
@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0002\u001a`\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0012H\u0000¨\u0006\u0014"}, d2 = {"compositeSurfaceViewInto", "", "destCanvas", "Landroid/graphics/Canvas;", "destPaint", "Landroid/graphics/Paint;", "tmpSrc", "Landroid/graphics/Rect;", "tmpDst", "Landroid/graphics/RectF;", "sourceBitmap", "Landroid/graphics/Bitmap;", "sourceX", "", "sourceY", "windowX", "windowY", "scaleFactorX", "", "scaleFactorY", "sentry-android-replay_release"}, k = 2, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class PixelCopyStrategyKt {
    public static final void compositeSurfaceViewInto(Canvas destCanvas, Paint destPaint, Rect tmpSrc, RectF tmpDst, Bitmap sourceBitmap, int i, int i2, int i3, int i4, float f, float f2) {
        Intrinsics.checkNotNullParameter(destCanvas, "destCanvas");
        Intrinsics.checkNotNullParameter(destPaint, "destPaint");
        Intrinsics.checkNotNullParameter(tmpSrc, "tmpSrc");
        Intrinsics.checkNotNullParameter(tmpDst, "tmpDst");
        Intrinsics.checkNotNullParameter(sourceBitmap, "sourceBitmap");
        float f3 = (i - i3) * f;
        float f4 = (i2 - i4) * f2;
        tmpSrc.set(0, 0, sourceBitmap.getWidth(), sourceBitmap.getHeight());
        tmpDst.set(f3, f4, (sourceBitmap.getWidth() * f) + f3, (sourceBitmap.getHeight() * f2) + f4);
        destCanvas.drawBitmap(sourceBitmap, tmpSrc, tmpDst, destPaint);
    }
}
