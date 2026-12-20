package z6;

import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.util.Log;
import android.widget.ImageView;
import java.util.HashSet;

/* loaded from: classes3.dex */
public class a extends Drawable {

    /* renamed from: a, reason: collision with root package name */
    private final RectF f36906a = new RectF();

    /* renamed from: b, reason: collision with root package name */
    private final RectF f36907b = new RectF();

    /* renamed from: c, reason: collision with root package name */
    private final RectF f36908c;

    /* renamed from: d, reason: collision with root package name */
    private final Bitmap f36909d;

    /* renamed from: e, reason: collision with root package name */
    private final Paint f36910e;

    /* renamed from: f, reason: collision with root package name */
    private final int f36911f;

    /* renamed from: g, reason: collision with root package name */
    private final int f36912g;

    /* renamed from: h, reason: collision with root package name */
    private final RectF f36913h;

    /* renamed from: i, reason: collision with root package name */
    private final Paint f36914i;

    /* renamed from: j, reason: collision with root package name */
    private final Matrix f36915j;

    /* renamed from: k, reason: collision with root package name */
    private final RectF f36916k;

    /* renamed from: l, reason: collision with root package name */
    private Shader.TileMode f36917l;

    /* renamed from: m, reason: collision with root package name */
    private Shader.TileMode f36918m;

    /* renamed from: n, reason: collision with root package name */
    private boolean f36919n;

    /* renamed from: o, reason: collision with root package name */
    private float f36920o;

    /* renamed from: p, reason: collision with root package name */
    private final boolean[] f36921p;

    /* renamed from: q, reason: collision with root package name */
    private boolean f36922q;

    /* renamed from: r, reason: collision with root package name */
    private float f36923r;

    /* renamed from: s, reason: collision with root package name */
    private ColorStateList f36924s;

    /* renamed from: t, reason: collision with root package name */
    private ImageView.ScaleType f36925t;

    /* renamed from: z6.a$a, reason: collision with other inner class name */
    static /* synthetic */ class C0334a {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f36926a;

        static {
            int[] iArr = new int[ImageView.ScaleType.values().length];
            f36926a = iArr;
            try {
                iArr[ImageView.ScaleType.CENTER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f36926a[ImageView.ScaleType.CENTER_CROP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f36926a[ImageView.ScaleType.CENTER_INSIDE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f36926a[ImageView.ScaleType.FIT_CENTER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f36926a[ImageView.ScaleType.FIT_END.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f36926a[ImageView.ScaleType.FIT_START.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f36926a[ImageView.ScaleType.FIT_XY.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    public a(Bitmap bitmap) {
        RectF rectF = new RectF();
        this.f36908c = rectF;
        this.f36913h = new RectF();
        this.f36915j = new Matrix();
        this.f36916k = new RectF();
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        this.f36917l = tileMode;
        this.f36918m = tileMode;
        this.f36919n = true;
        this.f36920o = 0.0f;
        this.f36921p = new boolean[]{true, true, true, true};
        this.f36922q = false;
        this.f36923r = 0.0f;
        this.f36924s = ColorStateList.valueOf(-16777216);
        this.f36925t = ImageView.ScaleType.FIT_CENTER;
        this.f36909d = bitmap;
        int width = bitmap.getWidth();
        this.f36911f = width;
        int height = bitmap.getHeight();
        this.f36912g = height;
        rectF.set(0.0f, 0.0f, width, height);
        Paint paint = new Paint();
        this.f36910e = paint;
        paint.setStyle(Paint.Style.FILL);
        paint.setAntiAlias(true);
        Paint paint2 = new Paint();
        this.f36914i = paint2;
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setAntiAlias(true);
        paint2.setColor(this.f36924s.getColorForState(getState(), -16777216));
        paint2.setStrokeWidth(this.f36923r);
    }

    private static boolean a(boolean[] zArr) {
        for (boolean z10 : zArr) {
            if (z10) {
                return false;
            }
        }
        return true;
    }

    private static boolean b(boolean[] zArr) {
        for (boolean z10 : zArr) {
            if (z10) {
                return true;
            }
        }
        return false;
    }

    public static Bitmap c(Drawable drawable) {
        if (drawable instanceof BitmapDrawable) {
            return ((BitmapDrawable) drawable).getBitmap();
        }
        try {
            Bitmap createBitmap = Bitmap.createBitmap(Math.max(drawable.getIntrinsicWidth(), 2), Math.max(drawable.getIntrinsicHeight(), 2), Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(createBitmap);
            drawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
            drawable.draw(canvas);
            return createBitmap;
        } catch (Throwable th) {
            th.printStackTrace();
            Log.w("RoundedDrawable", "Failed to create bitmap from drawable!");
            return null;
        }
    }

    public static a d(Bitmap bitmap) {
        if (bitmap != null) {
            return new a(bitmap);
        }
        return null;
    }

    public static Drawable e(Drawable drawable) {
        if (drawable == null || (drawable instanceof a)) {
            return drawable;
        }
        if (!(drawable instanceof LayerDrawable)) {
            Bitmap c10 = c(drawable);
            return c10 != null ? new a(c10) : drawable;
        }
        Drawable.ConstantState constantState = drawable.mutate().getConstantState();
        if (constantState != null) {
            drawable = constantState.newDrawable();
        }
        LayerDrawable layerDrawable = (LayerDrawable) drawable;
        int numberOfLayers = layerDrawable.getNumberOfLayers();
        for (int i10 = 0; i10 < numberOfLayers; i10++) {
            layerDrawable.setDrawableByLayerId(layerDrawable.getId(i10), e(layerDrawable.getDrawable(i10)));
        }
        return layerDrawable;
    }

    private void f(Canvas canvas) {
        if (a(this.f36921p) || this.f36920o == 0.0f) {
            return;
        }
        RectF rectF = this.f36907b;
        float f10 = rectF.left;
        float f11 = rectF.top;
        float width = rectF.width() + f10;
        float height = this.f36907b.height() + f11;
        float f12 = this.f36920o;
        if (!this.f36921p[0]) {
            this.f36916k.set(f10, f11, f10 + f12, f11 + f12);
            canvas.drawRect(this.f36916k, this.f36910e);
        }
        if (!this.f36921p[1]) {
            this.f36916k.set(width - f12, f11, width, f12);
            canvas.drawRect(this.f36916k, this.f36910e);
        }
        if (!this.f36921p[2]) {
            this.f36916k.set(width - f12, height - f12, width, height);
            canvas.drawRect(this.f36916k, this.f36910e);
        }
        if (this.f36921p[3]) {
            return;
        }
        this.f36916k.set(f10, height - f12, f12 + f10, height);
        canvas.drawRect(this.f36916k, this.f36910e);
    }

    private void g(Canvas canvas) {
        float f10;
        if (a(this.f36921p) || this.f36920o == 0.0f) {
            return;
        }
        RectF rectF = this.f36907b;
        float f11 = rectF.left;
        float f12 = rectF.top;
        float width = rectF.width() + f11;
        float height = f12 + this.f36907b.height();
        float f13 = this.f36920o;
        float f14 = this.f36923r / 2.0f;
        if (!this.f36921p[0]) {
            canvas.drawLine(f11 - f14, f12, f11 + f13, f12, this.f36914i);
            canvas.drawLine(f11, f12 - f14, f11, f12 + f13, this.f36914i);
        }
        if (!this.f36921p[1]) {
            canvas.drawLine((width - f13) - f14, f12, width, f12, this.f36914i);
            canvas.drawLine(width, f12 - f14, width, f12 + f13, this.f36914i);
        }
        if (this.f36921p[2]) {
            f10 = f13;
        } else {
            f10 = f13;
            canvas.drawLine((width - f13) - f14, height, width + f14, height, this.f36914i);
            canvas.drawLine(width, height - f10, width, height, this.f36914i);
        }
        if (this.f36921p[3]) {
            return;
        }
        canvas.drawLine(f11 - f14, height, f11 + f10, height, this.f36914i);
        canvas.drawLine(f11, height - f10, f11, height, this.f36914i);
    }

    private void o() {
        float width;
        float height;
        Matrix matrix;
        RectF rectF;
        RectF rectF2;
        Matrix.ScaleToFit scaleToFit;
        int i10 = C0334a.f36926a[this.f36925t.ordinal()];
        if (i10 == 1) {
            this.f36913h.set(this.f36906a);
            RectF rectF3 = this.f36913h;
            float f10 = this.f36923r;
            rectF3.inset(f10 / 2.0f, f10 / 2.0f);
            this.f36915j.reset();
            this.f36915j.setTranslate((int) (((this.f36913h.width() - this.f36911f) * 0.5f) + 0.5f), (int) (((this.f36913h.height() - this.f36912g) * 0.5f) + 0.5f));
        } else if (i10 != 2) {
            if (i10 != 3) {
                if (i10 == 5) {
                    this.f36913h.set(this.f36908c);
                    matrix = this.f36915j;
                    rectF = this.f36908c;
                    rectF2 = this.f36906a;
                    scaleToFit = Matrix.ScaleToFit.END;
                } else if (i10 == 6) {
                    this.f36913h.set(this.f36908c);
                    matrix = this.f36915j;
                    rectF = this.f36908c;
                    rectF2 = this.f36906a;
                    scaleToFit = Matrix.ScaleToFit.START;
                } else if (i10 != 7) {
                    this.f36913h.set(this.f36908c);
                    matrix = this.f36915j;
                    rectF = this.f36908c;
                    rectF2 = this.f36906a;
                    scaleToFit = Matrix.ScaleToFit.CENTER;
                } else {
                    this.f36913h.set(this.f36906a);
                    RectF rectF4 = this.f36913h;
                    float f11 = this.f36923r;
                    rectF4.inset(f11 / 2.0f, f11 / 2.0f);
                    this.f36915j.reset();
                    this.f36915j.setRectToRect(this.f36908c, this.f36913h, Matrix.ScaleToFit.FILL);
                }
                matrix.setRectToRect(rectF, rectF2, scaleToFit);
            } else {
                this.f36915j.reset();
                float min = (((float) this.f36911f) > this.f36906a.width() || ((float) this.f36912g) > this.f36906a.height()) ? Math.min(this.f36906a.width() / this.f36911f, this.f36906a.height() / this.f36912g) : 1.0f;
                float width2 = (int) (((this.f36906a.width() - (this.f36911f * min)) * 0.5f) + 0.5f);
                float height2 = (int) (((this.f36906a.height() - (this.f36912g * min)) * 0.5f) + 0.5f);
                this.f36915j.setScale(min, min);
                this.f36915j.postTranslate(width2, height2);
                this.f36913h.set(this.f36908c);
            }
            this.f36915j.mapRect(this.f36913h);
            RectF rectF5 = this.f36913h;
            float f12 = this.f36923r;
            rectF5.inset(f12 / 2.0f, f12 / 2.0f);
            this.f36915j.setRectToRect(this.f36908c, this.f36913h, Matrix.ScaleToFit.FILL);
        } else {
            this.f36913h.set(this.f36906a);
            RectF rectF6 = this.f36913h;
            float f13 = this.f36923r;
            rectF6.inset(f13 / 2.0f, f13 / 2.0f);
            this.f36915j.reset();
            float f14 = 0.0f;
            if (this.f36911f * this.f36913h.height() > this.f36913h.width() * this.f36912g) {
                width = this.f36913h.height() / this.f36912g;
                f14 = (this.f36913h.width() - (this.f36911f * width)) * 0.5f;
                height = 0.0f;
            } else {
                width = this.f36913h.width() / this.f36911f;
                height = (this.f36913h.height() - (this.f36912g * width)) * 0.5f;
            }
            this.f36915j.setScale(width, width);
            Matrix matrix2 = this.f36915j;
            float f15 = this.f36923r;
            matrix2.postTranslate(((int) (f14 + 0.5f)) + (f15 / 2.0f), ((int) (height + 0.5f)) + (f15 / 2.0f));
        }
        this.f36907b.set(this.f36913h);
        this.f36919n = true;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        RectF rectF;
        Paint paint;
        if (this.f36919n) {
            BitmapShader bitmapShader = new BitmapShader(this.f36909d, this.f36917l, this.f36918m);
            Shader.TileMode tileMode = this.f36917l;
            Shader.TileMode tileMode2 = Shader.TileMode.CLAMP;
            if (tileMode == tileMode2 && this.f36918m == tileMode2) {
                bitmapShader.setLocalMatrix(this.f36915j);
            }
            this.f36910e.setShader(bitmapShader);
            this.f36919n = false;
        }
        if (this.f36922q) {
            if (this.f36923r > 0.0f) {
                canvas.drawOval(this.f36907b, this.f36910e);
                rectF = this.f36913h;
                paint = this.f36914i;
            } else {
                rectF = this.f36907b;
                paint = this.f36910e;
            }
            canvas.drawOval(rectF, paint);
            return;
        }
        if (!b(this.f36921p)) {
            canvas.drawRect(this.f36907b, this.f36910e);
            if (this.f36923r > 0.0f) {
                canvas.drawRect(this.f36913h, this.f36914i);
                return;
            }
            return;
        }
        float f10 = this.f36920o;
        if (this.f36923r <= 0.0f) {
            canvas.drawRoundRect(this.f36907b, f10, f10, this.f36910e);
            f(canvas);
        } else {
            canvas.drawRoundRect(this.f36907b, f10, f10, this.f36910e);
            canvas.drawRoundRect(this.f36913h, f10, f10, this.f36914i);
            f(canvas);
            g(canvas);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f36910e.getAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public ColorFilter getColorFilter() {
        return this.f36910e.getColorFilter();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f36912g;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.f36911f;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    public a h(ColorStateList colorStateList) {
        if (colorStateList == null) {
            colorStateList = ColorStateList.valueOf(0);
        }
        this.f36924s = colorStateList;
        this.f36914i.setColor(colorStateList.getColorForState(getState(), -16777216));
        return this;
    }

    public a i(float f10) {
        this.f36923r = f10;
        this.f36914i.setStrokeWidth(f10);
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        return this.f36924s.isStateful();
    }

    public a j(float f10, float f11, float f12, float f13) {
        HashSet hashSet = new HashSet(4);
        hashSet.add(Float.valueOf(f10));
        hashSet.add(Float.valueOf(f11));
        hashSet.add(Float.valueOf(f12));
        hashSet.add(Float.valueOf(f13));
        hashSet.remove(Float.valueOf(0.0f));
        if (hashSet.size() > 1) {
            throw new IllegalArgumentException("Multiple nonzero corner radii not yet supported.");
        }
        if (hashSet.isEmpty()) {
            this.f36920o = 0.0f;
        } else {
            float floatValue = ((Float) hashSet.iterator().next()).floatValue();
            if (Float.isInfinite(floatValue) || Float.isNaN(floatValue) || floatValue < 0.0f) {
                throw new IllegalArgumentException("Invalid radius value: " + floatValue);
            }
            this.f36920o = floatValue;
        }
        boolean[] zArr = this.f36921p;
        zArr[0] = f10 > 0.0f;
        zArr[1] = f11 > 0.0f;
        zArr[2] = f12 > 0.0f;
        zArr[3] = f13 > 0.0f;
        return this;
    }

    public a k(boolean z10) {
        this.f36922q = z10;
        return this;
    }

    public a l(ImageView.ScaleType scaleType) {
        if (scaleType == null) {
            scaleType = ImageView.ScaleType.FIT_CENTER;
        }
        if (this.f36925t != scaleType) {
            this.f36925t = scaleType;
            o();
        }
        return this;
    }

    public a m(Shader.TileMode tileMode) {
        if (this.f36917l != tileMode) {
            this.f36917l = tileMode;
            this.f36919n = true;
            invalidateSelf();
        }
        return this;
    }

    public a n(Shader.TileMode tileMode) {
        if (this.f36918m != tileMode) {
            this.f36918m = tileMode;
            this.f36919n = true;
            invalidateSelf();
        }
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        this.f36906a.set(rect);
        o();
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onStateChange(int[] iArr) {
        int colorForState = this.f36924s.getColorForState(iArr, 0);
        if (this.f36914i.getColor() == colorForState) {
            return super.onStateChange(iArr);
        }
        this.f36914i.setColor(colorForState);
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
        this.f36910e.setAlpha(i10);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f36910e.setColorFilter(colorFilter);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setDither(boolean z10) {
        this.f36910e.setDither(z10);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setFilterBitmap(boolean z10) {
        this.f36910e.setFilterBitmap(z10);
        invalidateSelf();
    }
}
