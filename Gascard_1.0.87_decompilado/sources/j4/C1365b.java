package j4;

import android.graphics.Canvas;
import android.widget.TextView;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: j4.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1365b extends TextView {

    /* renamed from: H, reason: collision with root package name */
    public int f11378H;

    /* renamed from: L, reason: collision with root package name */
    public int f11379L;

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        canvas.translate(this.f11379L / 2, this.f11378H / 2);
        super.draw(canvas);
    }

    @Override // android.widget.TextView, android.view.View
    public final void onMeasure(int i6, int i7) {
        super.onMeasure(i6, i7);
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        int max = Math.max(measuredWidth, measuredHeight);
        if (measuredWidth > measuredHeight) {
            this.f11378H = measuredWidth - measuredHeight;
            this.f11379L = 0;
        } else {
            this.f11378H = 0;
            this.f11379L = measuredHeight - measuredWidth;
        }
        setMeasuredDimension(max, max);
    }
}
