package com.bumptech.glide.load.resource.gif;

import a1.j;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.view.Gravity;
import androidx.vectordrawable.graphics.drawable.Animatable2Compat;
import com.bumptech.glide.Glide;
import com.bumptech.glide.gifdecoder.GifDecoder;
import com.bumptech.glide.load.Transformation;
import com.bumptech.glide.load.resource.gif.GifFrameLoader;
import java.nio.ByteBuffer;
import java.util.List;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class c extends Drawable implements GifFrameLoader.FrameCallback, Animatable, Animatable2Compat {

    /* renamed from: b, reason: collision with root package name */
    private final a f6617b;

    /* renamed from: e, reason: collision with root package name */
    private boolean f6618e;

    /* renamed from: f, reason: collision with root package name */
    private boolean f6619f;

    /* renamed from: g, reason: collision with root package name */
    private boolean f6620g;

    /* renamed from: h, reason: collision with root package name */
    private boolean f6621h;

    /* renamed from: i, reason: collision with root package name */
    private int f6622i;

    /* renamed from: j, reason: collision with root package name */
    private int f6623j;

    /* renamed from: k, reason: collision with root package name */
    private boolean f6624k;

    /* renamed from: l, reason: collision with root package name */
    private Paint f6625l;

    /* renamed from: m, reason: collision with root package name */
    private Rect f6626m;

    /* renamed from: n, reason: collision with root package name */
    private List f6627n;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static final class a extends Drawable.ConstantState {

        /* renamed from: a, reason: collision with root package name */
        final GifFrameLoader f6628a;

        a(GifFrameLoader gifFrameLoader) {
            this.f6628a = gifFrameLoader;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return 0;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources) {
            return newDrawable();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            return new c(this);
        }
    }

    public c(Context context, GifDecoder gifDecoder, Transformation transformation, int i6, int i7, Bitmap bitmap) {
        this(new a(new GifFrameLoader(Glide.c(context), gifDecoder, i6, i7, transformation, bitmap)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private Drawable.Callback b() {
        Drawable.Callback callback = getCallback();
        while (callback instanceof Drawable) {
            callback = ((Drawable) callback).getCallback();
        }
        return callback;
    }

    private Rect d() {
        if (this.f6626m == null) {
            this.f6626m = new Rect();
        }
        return this.f6626m;
    }

    private Paint h() {
        if (this.f6625l == null) {
            this.f6625l = new Paint(2);
        }
        return this.f6625l;
    }

    private void j() {
        List list = this.f6627n;
        if (list != null) {
            int size = list.size();
            for (int i6 = 0; i6 < size; i6++) {
                ((Animatable2Compat.a) this.f6627n.get(i6)).b(this);
            }
        }
    }

    private void l() {
        this.f6622i = 0;
    }

    private void n() {
        j.b(!this.f6620g, "You cannot start a recycled Drawable. Ensure thatyou clear any references to the Drawable when clearing the corresponding request.");
        if (this.f6617b.f6628a.f() == 1) {
            invalidateSelf();
        } else if (!this.f6618e) {
            this.f6618e = true;
            this.f6617b.f6628a.r(this);
            invalidateSelf();
        }
    }

    private void o() {
        this.f6618e = false;
        this.f6617b.f6628a.s(this);
    }

    @Override // com.bumptech.glide.load.resource.gif.GifFrameLoader.FrameCallback
    public void a() {
        if (b() == null) {
            stop();
            invalidateSelf();
            return;
        }
        invalidateSelf();
        if (g() == f() - 1) {
            this.f6622i++;
        }
        int i6 = this.f6623j;
        if (i6 != -1 && this.f6622i >= i6) {
            stop();
            j();
        }
    }

    public ByteBuffer c() {
        return this.f6617b.f6628a.b();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        if (this.f6620g) {
            return;
        }
        if (this.f6624k) {
            Gravity.apply(119, getIntrinsicWidth(), getIntrinsicHeight(), getBounds(), d());
            this.f6624k = false;
        }
        canvas.drawBitmap(this.f6617b.f6628a.c(), (Rect) null, d(), h());
    }

    public Bitmap e() {
        return this.f6617b.f6628a.e();
    }

    public int f() {
        return this.f6617b.f6628a.f();
    }

    public int g() {
        return this.f6617b.f6628a.d();
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        return this.f6617b;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f6617b.f6628a.h();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.f6617b.f6628a.k();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -2;
    }

    public int i() {
        return this.f6617b.f6628a.j();
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return this.f6618e;
    }

    public void k() {
        this.f6620g = true;
        this.f6617b.f6628a.a();
    }

    public void m(Transformation transformation, Bitmap bitmap) {
        this.f6617b.f6628a.o(transformation, bitmap);
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        this.f6624k = true;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i6) {
        h().setAlpha(i6);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        h().setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z6, boolean z7) {
        j.b(!this.f6620g, "Cannot change the visibility of a recycled resource. Ensure that you unset the Drawable from your View before changing the View's visibility.");
        this.f6621h = z6;
        if (!z6) {
            o();
        } else if (this.f6619f) {
            n();
        }
        return super.setVisible(z6, z7);
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        this.f6619f = true;
        l();
        if (this.f6621h) {
            n();
        }
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        this.f6619f = false;
        o();
    }

    c(a aVar) {
        this.f6621h = true;
        this.f6623j = -1;
        this.f6617b = (a) j.e(aVar);
    }
}
