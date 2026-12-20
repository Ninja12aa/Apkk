package p184l8;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.widget.TextView;

/* JADX INFO: compiled from: SquareTextView.java */
/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"AppCompatCustomView"})
public class c extends TextView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f33107a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f33108b;

    public c(Context context) {
        super(context);
        this.f33107a = 0;
        this.f33108b = 0;
    }

    public c(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f33107a = 0;
        this.f33108b = 0;
    }

    public c(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f33107a = 0;
        this.f33108b = 0;
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        canvas.translate(this.f33108b / 2, this.f33107a / 2);
        super.draw(canvas);
    }

    @Override // android.widget.TextView, android.view.View
    public final void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        int iMax = Math.max(measuredWidth, measuredHeight);
        if (measuredWidth > measuredHeight) {
            this.f33107a = measuredWidth - measuredHeight;
            this.f33108b = 0;
        } else {
            this.f33107a = 0;
            this.f33108b = measuredHeight - measuredWidth;
        }
        setMeasuredDimension(iMax, iMax);
    }
}
