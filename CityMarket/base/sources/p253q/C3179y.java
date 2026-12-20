package p253q;

import E0.L;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.SeekBar;
import p142j.a;

/* JADX INFO: renamed from: q.y, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AppCompatSeekBarHelper.java */
/* JADX INFO: loaded from: classes.dex */
public class C3179y extends C3174t {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final SeekBar f34830d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Drawable f34831e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ColorStateList f34832f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public PorterDuff.Mode f34833g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f34834h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f34835i;

    public C3179y(SeekBar seekBar) {
        super(seekBar);
        this.f34832f = null;
        this.f34833g = null;
        this.f34834h = false;
        this.f34835i = false;
        this.f34830d = seekBar;
    }

    @Override // p253q.C3174t
    public final void a(AttributeSet attributeSet, int i10) {
        super.a(attributeSet, i10);
        SeekBar seekBar = this.f34830d;
        Context context = seekBar.getContext();
        int[] iArr = a.f30493g;
        d0 d0VarG = d0.g(context, attributeSet, iArr, i10, 0);
        L.m(seekBar, seekBar.getContext(), iArr, attributeSet, d0VarG.f34760b, i10);
        Drawable drawableC = d0VarG.c(0);
        if (drawableC != null) {
            seekBar.setThumb(drawableC);
        }
        Drawable drawableB = d0VarG.b(1);
        Drawable drawable = this.f34831e;
        if (drawable != null) {
            drawable.setCallback(null);
        }
        this.f34831e = drawableB;
        if (drawableB != null) {
            drawableB.setCallback(seekBar);
            v0.a.b.b(drawableB, seekBar.getLayoutDirection());
            if (drawableB.isStateful()) {
                drawableB.setState(seekBar.getDrawableState());
            }
            c();
        }
        seekBar.invalidate();
        TypedArray typedArray = d0VarG.f34760b;
        if (typedArray.hasValue(3)) {
            this.f34833g = J.c(typedArray.getInt(3, -1), this.f34833g);
            this.f34835i = true;
        }
        if (typedArray.hasValue(2)) {
            this.f34832f = d0VarG.a(2);
            this.f34834h = true;
        }
        d0VarG.h();
        c();
    }

    public final void c() {
        Drawable drawable = this.f34831e;
        if (drawable != null) {
            if (this.f34834h || this.f34835i) {
                Drawable drawableMutate = drawable.mutate();
                this.f34831e = drawableMutate;
                if (this.f34834h) {
                    p334v0.a.C0478a.h(drawableMutate, this.f34832f);
                }
                if (this.f34835i) {
                    p334v0.a.C0478a.i(this.f34831e, this.f34833g);
                }
                if (this.f34831e.isStateful()) {
                    this.f34831e.setState(this.f34830d.getDrawableState());
                }
            }
        }
    }

    public final void d(Canvas canvas) {
        if (this.f34831e != null) {
            SeekBar seekBar = this.f34830d;
            int max = seekBar.getMax();
            if (max > 1) {
                int intrinsicWidth = this.f34831e.getIntrinsicWidth();
                int intrinsicHeight = this.f34831e.getIntrinsicHeight();
                int i10 = intrinsicWidth >= 0 ? intrinsicWidth / 2 : 1;
                int i11 = intrinsicHeight >= 0 ? intrinsicHeight / 2 : 1;
                this.f34831e.setBounds(-i10, -i11, i10, i11);
                float width = ((seekBar.getWidth() - seekBar.getPaddingLeft()) - seekBar.getPaddingRight()) / max;
                int iSave = canvas.save();
                canvas.translate(seekBar.getPaddingLeft(), seekBar.getHeight() / 2);
                for (int i12 = 0; i12 <= max; i12++) {
                    this.f34831e.draw(canvas);
                    canvas.translate(width, 0.0f);
                }
                canvas.restoreToCount(iSave);
            }
        }
    }
}
