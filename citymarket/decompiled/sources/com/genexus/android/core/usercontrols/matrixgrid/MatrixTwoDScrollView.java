package com.genexus.android.core.usercontrols.matrixgrid;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.Gravity;
import j5.k;

/* loaded from: classes.dex */
public class MatrixTwoDScrollView extends e {

    /* renamed from: o, reason: collision with root package name */
    private Rect f7513o;

    /* renamed from: p, reason: collision with root package name */
    private Rect f7514p;

    /* renamed from: q, reason: collision with root package name */
    private Drawable f7515q;

    /* renamed from: r, reason: collision with root package name */
    private BitmapShader f7516r;

    /* renamed from: s, reason: collision with root package name */
    private Paint f7517s;

    /* renamed from: t, reason: collision with root package name */
    private Path f7518t;

    /* renamed from: u, reason: collision with root package name */
    private int f7519u;

    /* renamed from: v, reason: collision with root package name */
    private int f7520v;

    /* renamed from: w, reason: collision with root package name */
    private int f7521w;

    public MatrixTwoDScrollView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f7513o = new Rect();
        this.f7514p = new Rect();
        q();
    }

    private void q() {
        this.f7515q = androidx.core.content.a.getDrawable(getContext(), k.f29588b);
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
        getDrawingRect(this.f7513o);
        Gravity.apply(119, this.f7515q.getIntrinsicWidth(), this.f7515q.getIntrinsicHeight(), this.f7513o, this.f7514p);
        this.f7515q.setBounds(this.f7514p);
        this.f7515q.draw(canvas);
        if (this.f7516r != null) {
            canvas.save();
            canvas.translate(getScrollX(), (this.f7520v + (this.f7521w / 2)) - this.f7519u);
            this.f7517s.setShader(this.f7516r);
            canvas.drawPath(this.f7518t, this.f7517s);
            this.f7517s.setShader(null);
            canvas.restore();
        }
    }

    public void r(int i10, int i11) {
        this.f7520v = i10;
        this.f7521w = i11;
    }

    public void setIndicatorBitmap(Bitmap bitmap) {
        if (bitmap == null) {
            this.f7516r = null;
            return;
        }
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        this.f7516r = new BitmapShader(bitmap, tileMode, tileMode);
        this.f7519u = bitmap.getHeight() / 2;
        Paint paint = new Paint();
        this.f7517s = paint;
        paint.setStyle(Paint.Style.FILL);
        Path path = new Path();
        this.f7518t = path;
        path.setFillType(Path.FillType.EVEN_ODD);
        this.f7518t.moveTo(0.0f, this.f7519u - 20);
        this.f7518t.lineTo(0.0f, this.f7519u + 20);
        this.f7518t.lineTo(20.0f, this.f7519u);
        this.f7518t.close();
    }
}
