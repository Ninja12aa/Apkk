package F3;

import android.content.Context;
import android.graphics.Canvas;
import android.widget.TextView;

/* loaded from: classes.dex */
public final class c extends TextView {

    /* renamed from: S, reason: collision with root package name */
    public int f1639S;

    /* renamed from: T, reason: collision with root package name */
    public int f1640T;

    public c(Context context) {
        super(context);
        this.f1639S = 0;
        this.f1640T = 0;
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        canvas.translate(this.f1640T / 2, this.f1639S / 2);
        super.draw(canvas);
    }

    @Override // android.widget.TextView, android.view.View
    public final void onMeasure(int i5, int i6) {
        super.onMeasure(i5, i6);
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        int max = Math.max(measuredWidth, measuredHeight);
        if (measuredWidth > measuredHeight) {
            this.f1639S = measuredWidth - measuredHeight;
            this.f1640T = 0;
        } else {
            this.f1639S = 0;
            this.f1640T = measuredHeight - measuredWidth;
        }
        setMeasuredDimension(max, max);
    }
}
