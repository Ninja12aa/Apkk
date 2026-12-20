package com.genexus.android.core.controls;

import android.content.Context;
import android.graphics.Matrix;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.HashSet;

/* loaded from: classes.dex */
public class l0 extends FrameLayout implements f1 {

    /* renamed from: a, reason: collision with root package name */
    protected Drawable f6842a;

    /* renamed from: b, reason: collision with root package name */
    private ImageView f6843b;

    /* renamed from: c, reason: collision with root package name */
    private int f6844c;

    /* renamed from: d, reason: collision with root package name */
    private f3.f f6845d;

    /* renamed from: e, reason: collision with root package name */
    private Integer f6846e;

    /* renamed from: f, reason: collision with root package name */
    private Integer f6847f;

    /* renamed from: g, reason: collision with root package name */
    private boolean f6848g;

    /* renamed from: h, reason: collision with root package name */
    private Matrix f6849h;

    /* renamed from: i, reason: collision with root package name */
    private ViewTreeObserver.OnGlobalLayoutListener f6850i;

    class a implements ViewTreeObserver.OnGlobalLayoutListener {
        a() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            l0.this.k();
            l0.this.j();
        }
    }

    public l0(Context context, d5.c cVar, k3.w wVar) {
        super(context);
        this.f6850i = null;
        g();
        if (wVar != null) {
            setAlignment(wVar.Q0());
            setAutogrow(wVar.w1());
        }
    }

    private void c() {
        if (this.f6842a == null) {
            return;
        }
        float width = this.f6843b.getWidth();
        float height = this.f6843b.getHeight();
        Integer num = this.f6846e;
        if (num != null) {
            width = num.intValue();
        }
        float f10 = width;
        Integer num2 = this.f6847f;
        if (num2 != null) {
            height = num2.intValue();
        }
        float f11 = height;
        if (f10 == 0.0f && f11 == 0.0f) {
            return;
        }
        float intrinsicWidth = this.f6842a.getIntrinsicWidth();
        float intrinsicHeight = this.f6842a.getIntrinsicHeight();
        if (intrinsicWidth <= 0.0f || intrinsicHeight <= 0.0f) {
            this.f6843b.setScaleType(ImageView.ScaleType.FIT_XY);
            return;
        }
        this.f6849h.reset();
        n5.c.a(intrinsicWidth, intrinsicHeight, f10, f11, this.f6845d, this.f6844c, this.f6849h);
        this.f6843b.setScaleType(ImageView.ScaleType.MATRIX);
        this.f6843b.setImageMatrix(this.f6849h);
    }

    private void d() {
        if (this.f6850i == null) {
            this.f6850i = new a();
        }
    }

    public static int e(int i10) {
        if ((i10 & 7) == 0) {
            i10 |= 1;
        }
        return (i10 & 112) == 0 ? i10 | 16 : i10;
    }

    private void g() {
        this.f6845d = f3.f.FIT;
        this.f6844c = 17;
        this.f6849h = new Matrix();
        setWillNotDraw(true);
        ImageView imageView = new ImageView(getContext());
        this.f6843b = imageView;
        addView(imageView, new FrameLayout.LayoutParams(-1, -1, 17));
        j();
    }

    private boolean i() {
        f3.f fVar;
        return this.f6848g && this.f6846e == null && this.f6847f == null && ((fVar = this.f6845d) == f3.f.FILL_KEEPING_ASPECT || fVar == f3.f.FIT);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j() {
        ImageView imageView;
        ImageView.ScaleType scaleType;
        this.f6843b.setImageDrawable(this.f6842a);
        f3.f fVar = this.f6845d;
        f3.f fVar2 = f3.f.TILE;
        if (fVar != fVar2) {
            Drawable drawable = this.f6842a;
            if (drawable instanceof BitmapDrawable) {
                ((BitmapDrawable) drawable).setTileModeXY(null, null);
            }
        }
        if (i()) {
            this.f6843b.setAdjustViewBounds(true);
            return;
        }
        f3.f fVar3 = this.f6845d;
        if (fVar3 != f3.f.FILL) {
            f3.f fVar4 = f3.f.FIT;
            if (fVar3 == fVar4 && this.f6844c == 17) {
                imageView = this.f6843b;
                scaleType = ImageView.ScaleType.FIT_CENTER;
            } else if (fVar3 == fVar4 && this.f6844c == 8388659) {
                imageView = this.f6843b;
                scaleType = ImageView.ScaleType.FIT_START;
            } else if (fVar3 == fVar4 && this.f6844c == 8388693) {
                imageView = this.f6843b;
                scaleType = ImageView.ScaleType.FIT_END;
            } else if (fVar3 == f3.f.FILL_KEEPING_ASPECT && this.f6844c == 17) {
                imageView = this.f6843b;
                scaleType = ImageView.ScaleType.CENTER_CROP;
            } else if (fVar3 == f3.f.NO_SCALE && this.f6844c == 17) {
                imageView = this.f6843b;
                scaleType = ImageView.ScaleType.CENTER;
            } else {
                if (fVar3 != fVar2) {
                    c();
                    return;
                }
                Drawable drawable2 = this.f6842a;
                if (drawable2 instanceof BitmapDrawable) {
                    Shader.TileMode tileMode = Shader.TileMode.REPEAT;
                    ((BitmapDrawable) drawable2).setTileModeXY(tileMode, tileMode);
                }
            }
            imageView.setScaleType(scaleType);
        }
        imageView = this.f6843b;
        scaleType = ImageView.ScaleType.FIT_XY;
        imageView.setScaleType(scaleType);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void k() {
        if (this.f6850i != null) {
            getViewTreeObserver().removeOnGlobalLayoutListener(this.f6850i);
            this.f6850i = null;
        }
    }

    private boolean l(float f10, float f11, float f12, float f13) {
        HashSet hashSet = new HashSet(4);
        hashSet.add(Float.valueOf(f10));
        hashSet.add(Float.valueOf(f11));
        hashSet.add(Float.valueOf(f12));
        hashSet.add(Float.valueOf(f13));
        hashSet.remove(Float.valueOf(0.0f));
        return hashSet.size() <= 1;
    }

    @Override // com.genexus.android.core.controls.f1
    public void f(int i10, int i11) {
        if (x3.o.a(this.f6846e, Integer.valueOf(i10)) && x3.o.a(this.f6847f, Integer.valueOf(i11))) {
            return;
        }
        this.f6846e = Integer.valueOf(i10);
        this.f6847f = Integer.valueOf(i11);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f6843b.getLayoutParams();
        Integer num = this.f6846e;
        layoutParams.width = num != null ? num.intValue() : -1;
        Integer num2 = this.f6847f;
        layoutParams.height = num2 != null ? num2.intValue() : -1;
        this.f6843b.setLayoutParams(layoutParams);
        k();
        d();
        getViewTreeObserver().addOnGlobalLayoutListener(this.f6850i);
    }

    @Override // com.genexus.android.core.controls.f1
    public boolean h() {
        return this.f6842a != null;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        k();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        if (z10) {
            j();
        }
    }

    public void setAlignment(int i10) {
        int e10 = e(i10);
        if (this.f6844c != e10) {
            this.f6844c = e10;
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f6843b.getLayoutParams();
            layoutParams.gravity = e10;
            this.f6843b.setLayoutParams(layoutParams);
            j();
        }
    }

    protected void setAutogrow(boolean z10) {
        this.f6848g = z10;
    }

    public void setImageDrawable(Drawable drawable) {
        if (this.f6842a != drawable) {
            this.f6842a = drawable;
            j();
        }
    }

    @Override // com.genexus.android.core.controls.f1
    public void setImagePropertiesFromThemeClass(p3.j jVar) {
        boolean z10;
        boolean z11 = true;
        if (jVar.E1() > 0) {
            ImageView imageView = this.f6843b;
            if (imageView instanceof z6.b) {
                z10 = false;
            } else {
                ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
                removeView(this.f6843b);
                z6.b bVar = new z6.b(getContext());
                this.f6843b = bVar;
                addView(bVar, layoutParams);
                z10 = true;
            }
            z6.b bVar2 = (z6.b) this.f6843b;
            Integer[] e12 = jVar.e1();
            float intValue = e12[0].intValue();
            float intValue2 = e12[1].intValue();
            float intValue3 = e12[2].intValue();
            float intValue4 = e12[3].intValue();
            if (l(intValue, intValue2, intValue4, intValue3)) {
                bVar2.d(intValue, intValue2, intValue4, intValue3);
            } else {
                u3.g0.f34465j.c("Image Corner Radius not applied as the values are incorrect (supported combinations are X/0, X/0, X/0, X/0)");
            }
            z11 = z10;
        } else {
            ImageView imageView2 = this.f6843b;
            if (imageView2 instanceof z6.b) {
                ViewGroup.LayoutParams layoutParams2 = imageView2.getLayoutParams();
                removeView(this.f6843b);
                ImageView imageView3 = new ImageView(getContext());
                this.f6843b = imageView3;
                addView(imageView3, layoutParams2);
            } else {
                z11 = false;
            }
        }
        setImageScaleType(jVar.u1());
        Integer v12 = jVar.v1();
        Integer s12 = jVar.s1();
        if (v12 != null && s12 != null) {
            f(v12.intValue(), s12.intValue());
        }
        if (z11) {
            j();
        }
    }

    @Override // com.genexus.android.core.controls.f1
    public void setImageScaleType(f3.f fVar) {
        if (this.f6845d != fVar) {
            this.f6845d = fVar;
            j();
        }
    }
}
