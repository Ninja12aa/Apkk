package com.genexus.android.core.controls;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import com.medallia.digital.mobilesdk.j3;

/* loaded from: classes.dex */
public class TransparentPanel extends LinearLayout {

    /* renamed from: a, reason: collision with root package name */
    private Paint f6702a;

    /* renamed from: b, reason: collision with root package name */
    private Paint f6703b;

    public TransparentPanel(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a();
    }

    private void a() {
        Paint paint = new Paint();
        this.f6702a = paint;
        paint.setARGB(225, j3.f23711c, j3.f23711c, j3.f23711c);
        this.f6702a.setAntiAlias(true);
        Paint paint2 = new Paint();
        this.f6703b = paint2;
        paint2.setARGB(j3.f23711c, j3.f23711c, j3.f23711c, j3.f23711c);
        this.f6703b.setAntiAlias(true);
        this.f6703b.setStyle(Paint.Style.STROKE);
        this.f6703b.setStrokeWidth(2.0f);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        RectF rectF = new RectF();
        rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
        canvas.drawRoundRect(rectF, 5.0f, 5.0f, this.f6702a);
        canvas.drawRoundRect(rectF, 5.0f, 5.0f, this.f6703b);
        super.dispatchDraw(canvas);
    }

    public void setBorderPaint(Paint paint) {
        this.f6703b = paint;
    }

    public void setInnerPaint(Paint paint) {
        this.f6702a = paint;
    }
}
