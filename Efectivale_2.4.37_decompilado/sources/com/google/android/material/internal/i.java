package com.google.android.material.internal;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.Nullable;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class i extends FrameLayout {

    /* renamed from: b, reason: collision with root package name */
    Drawable f9726b;

    /* renamed from: e, reason: collision with root package name */
    Rect f9727e;

    /* renamed from: f, reason: collision with root package name */
    private Rect f9728f;

    /* renamed from: g, reason: collision with root package name */
    private boolean f9729g;

    /* renamed from: h, reason: collision with root package name */
    private boolean f9730h;

    /* renamed from: i, reason: collision with root package name */
    private boolean f9731i;

    /* renamed from: j, reason: collision with root package name */
    private boolean f9732j;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class a implements OnApplyWindowInsetsListener {
        a() {
        }

        @Override // androidx.core.view.OnApplyWindowInsetsListener
        public WindowInsetsCompat a(View view, WindowInsetsCompat windowInsetsCompat) {
            boolean z6;
            i iVar = i.this;
            if (iVar.f9727e == null) {
                iVar.f9727e = new Rect();
            }
            i.this.f9727e.set(windowInsetsCompat.k(), windowInsetsCompat.m(), windowInsetsCompat.l(), windowInsetsCompat.j());
            i.this.a(windowInsetsCompat);
            i iVar2 = i.this;
            if (windowInsetsCompat.n() && i.this.f9726b != null) {
                z6 = false;
            } else {
                z6 = true;
            }
            iVar2.setWillNotDraw(z6);
            ViewCompat.g0(i.this);
            return windowInsetsCompat.c();
        }
    }

    public i(Context context, AttributeSet attributeSet, int i6) {
        super(context, attributeSet, i6);
        this.f9728f = new Rect();
        this.f9729g = true;
        this.f9730h = true;
        this.f9731i = true;
        this.f9732j = true;
        TypedArray i7 = m.i(context, attributeSet, t2.k.f14932g5, i6, t2.j.f14867g, new int[0]);
        this.f9726b = i7.getDrawable(t2.k.f14939h5);
        i7.recycle();
        setWillNotDraw(true);
        ViewCompat.C0(this, new a());
    }

    protected abstract void a(WindowInsetsCompat windowInsetsCompat);

    @Override // android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
        int width = getWidth();
        int height = getHeight();
        if (this.f9727e != null && this.f9726b != null) {
            int save = canvas.save();
            canvas.translate(getScrollX(), getScrollY());
            if (this.f9729g) {
                this.f9728f.set(0, 0, width, this.f9727e.top);
                this.f9726b.setBounds(this.f9728f);
                this.f9726b.draw(canvas);
            }
            if (this.f9730h) {
                this.f9728f.set(0, height - this.f9727e.bottom, width, height);
                this.f9726b.setBounds(this.f9728f);
                this.f9726b.draw(canvas);
            }
            if (this.f9731i) {
                Rect rect = this.f9728f;
                Rect rect2 = this.f9727e;
                rect.set(0, rect2.top, rect2.left, height - rect2.bottom);
                this.f9726b.setBounds(this.f9728f);
                this.f9726b.draw(canvas);
            }
            if (this.f9732j) {
                Rect rect3 = this.f9728f;
                Rect rect4 = this.f9727e;
                rect3.set(width - rect4.right, rect4.top, width, height - rect4.bottom);
                this.f9726b.setBounds(this.f9728f);
                this.f9726b.draw(canvas);
            }
            canvas.restoreToCount(save);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        Drawable drawable = this.f9726b;
        if (drawable != null) {
            drawable.setCallback(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Drawable drawable = this.f9726b;
        if (drawable != null) {
            drawable.setCallback(null);
        }
    }

    public void setDrawBottomInsetForeground(boolean z6) {
        this.f9730h = z6;
    }

    public void setDrawLeftInsetForeground(boolean z6) {
        this.f9731i = z6;
    }

    public void setDrawRightInsetForeground(boolean z6) {
        this.f9732j = z6;
    }

    public void setDrawTopInsetForeground(boolean z6) {
        this.f9729g = z6;
    }

    public void setScrimInsetForeground(@Nullable Drawable drawable) {
        this.f9726b = drawable;
    }
}
