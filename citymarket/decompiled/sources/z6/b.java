package z6;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.ColorFilter;
import android.graphics.Shader;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.net.Uri;
import android.util.Log;
import android.widget.ImageView;

/* loaded from: classes3.dex */
public class b extends ImageView {

    /* renamed from: p, reason: collision with root package name */
    public static final Shader.TileMode f36927p = Shader.TileMode.CLAMP;

    /* renamed from: q, reason: collision with root package name */
    private static final ImageView.ScaleType[] f36928q = {ImageView.ScaleType.MATRIX, ImageView.ScaleType.FIT_XY, ImageView.ScaleType.FIT_START, ImageView.ScaleType.FIT_CENTER, ImageView.ScaleType.FIT_END, ImageView.ScaleType.CENTER, ImageView.ScaleType.CENTER_CROP, ImageView.ScaleType.CENTER_INSIDE};

    /* renamed from: a, reason: collision with root package name */
    private final float[] f36929a;

    /* renamed from: b, reason: collision with root package name */
    private Drawable f36930b;

    /* renamed from: c, reason: collision with root package name */
    private ColorStateList f36931c;

    /* renamed from: d, reason: collision with root package name */
    private float f36932d;

    /* renamed from: e, reason: collision with root package name */
    private ColorFilter f36933e;

    /* renamed from: f, reason: collision with root package name */
    private boolean f36934f;

    /* renamed from: g, reason: collision with root package name */
    private Drawable f36935g;

    /* renamed from: h, reason: collision with root package name */
    private boolean f36936h;

    /* renamed from: i, reason: collision with root package name */
    private boolean f36937i;

    /* renamed from: j, reason: collision with root package name */
    private boolean f36938j;

    /* renamed from: k, reason: collision with root package name */
    private int f36939k;

    /* renamed from: l, reason: collision with root package name */
    private int f36940l;

    /* renamed from: m, reason: collision with root package name */
    private ImageView.ScaleType f36941m;

    /* renamed from: n, reason: collision with root package name */
    private Shader.TileMode f36942n;

    /* renamed from: o, reason: collision with root package name */
    private Shader.TileMode f36943o;

    static /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f36944a;

        static {
            int[] iArr = new int[ImageView.ScaleType.values().length];
            f36944a = iArr;
            try {
                iArr[ImageView.ScaleType.CENTER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f36944a[ImageView.ScaleType.CENTER_CROP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f36944a[ImageView.ScaleType.CENTER_INSIDE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f36944a[ImageView.ScaleType.FIT_CENTER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f36944a[ImageView.ScaleType.FIT_START.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f36944a[ImageView.ScaleType.FIT_END.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f36944a[ImageView.ScaleType.FIT_XY.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    public b(Context context) {
        super(context);
        this.f36929a = new float[]{0.0f, 0.0f, 0.0f, 0.0f};
        this.f36931c = ColorStateList.valueOf(-16777216);
        this.f36932d = 0.0f;
        this.f36933e = null;
        this.f36934f = false;
        this.f36936h = false;
        this.f36937i = false;
        this.f36938j = false;
        Shader.TileMode tileMode = f36927p;
        this.f36942n = tileMode;
        this.f36943o = tileMode;
    }

    private void a() {
        Drawable drawable = this.f36935g;
        if (drawable == null || !this.f36934f) {
            return;
        }
        Drawable mutate = drawable.mutate();
        this.f36935g = mutate;
        if (this.f36936h) {
            mutate.setColorFilter(this.f36933e);
        }
    }

    private Drawable b() {
        Resources resources = getResources();
        Drawable drawable = null;
        if (resources == null) {
            return null;
        }
        int i10 = this.f36940l;
        if (i10 != 0) {
            try {
                drawable = resources.getDrawable(i10);
            } catch (Exception e10) {
                Log.w("RoundedImageView", "Unable to find resource: " + this.f36940l, e10);
                this.f36940l = 0;
            }
        }
        return z6.a.e(drawable);
    }

    private Drawable c() {
        Resources resources = getResources();
        Drawable drawable = null;
        if (resources == null) {
            return null;
        }
        int i10 = this.f36939k;
        if (i10 != 0) {
            try {
                drawable = resources.getDrawable(i10);
            } catch (Exception e10) {
                Log.w("RoundedImageView", "Unable to find resource: " + this.f36939k, e10);
                this.f36939k = 0;
            }
        }
        return z6.a.e(drawable);
    }

    private void e(Drawable drawable, ImageView.ScaleType scaleType) {
        if (drawable == null) {
            return;
        }
        if (drawable instanceof z6.a) {
            z6.a aVar = (z6.a) drawable;
            aVar.l(scaleType).i(this.f36932d).h(this.f36931c).k(this.f36937i).m(this.f36942n).n(this.f36943o);
            float[] fArr = this.f36929a;
            if (fArr != null) {
                aVar.j(fArr[0], fArr[1], fArr[2], fArr[3]);
            }
            a();
            return;
        }
        if (drawable instanceof LayerDrawable) {
            LayerDrawable layerDrawable = (LayerDrawable) drawable;
            int numberOfLayers = layerDrawable.getNumberOfLayers();
            for (int i10 = 0; i10 < numberOfLayers; i10++) {
                e(layerDrawable.getDrawable(i10), scaleType);
            }
        }
    }

    private void f(boolean z10) {
        if (this.f36938j) {
            if (z10) {
                this.f36930b = z6.a.e(this.f36930b);
            }
            e(this.f36930b, ImageView.ScaleType.FIT_XY);
        }
    }

    private void g() {
        e(this.f36935g, this.f36941m);
    }

    public void d(float f10, float f11, float f12, float f13) {
        float[] fArr = this.f36929a;
        if (fArr[0] == f10 && fArr[1] == f11 && fArr[2] == f13 && fArr[3] == f12) {
            return;
        }
        fArr[0] = f10;
        fArr[1] = f11;
        fArr[3] = f12;
        fArr[2] = f13;
        g();
        f(false);
        invalidate();
    }

    @Override // android.widget.ImageView, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        invalidate();
    }

    public int getBorderColor() {
        return this.f36931c.getDefaultColor();
    }

    public ColorStateList getBorderColors() {
        return this.f36931c;
    }

    public float getBorderWidth() {
        return this.f36932d;
    }

    public float getCornerRadius() {
        return getMaxCornerRadius();
    }

    public float getMaxCornerRadius() {
        float f10 = 0.0f;
        for (float f11 : this.f36929a) {
            f10 = Math.max(f11, f10);
        }
        return f10;
    }

    @Override // android.widget.ImageView
    public ImageView.ScaleType getScaleType() {
        return this.f36941m;
    }

    public Shader.TileMode getTileModeX() {
        return this.f36942n;
    }

    public Shader.TileMode getTileModeY() {
        return this.f36943o;
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        setBackgroundDrawable(drawable);
    }

    @Override // android.view.View
    public void setBackgroundColor(int i10) {
        ColorDrawable colorDrawable = new ColorDrawable(i10);
        this.f36930b = colorDrawable;
        setBackgroundDrawable(colorDrawable);
    }

    @Override // android.view.View
    @Deprecated
    public void setBackgroundDrawable(Drawable drawable) {
        this.f36930b = drawable;
        f(true);
        super.setBackgroundDrawable(this.f36930b);
    }

    @Override // android.view.View
    public void setBackgroundResource(int i10) {
        if (this.f36940l != i10) {
            this.f36940l = i10;
            Drawable b10 = b();
            this.f36930b = b10;
            setBackgroundDrawable(b10);
        }
    }

    public void setBorderColor(int i10) {
        setBorderColor(ColorStateList.valueOf(i10));
    }

    public void setBorderWidth(float f10) {
        if (this.f36932d == f10) {
            return;
        }
        this.f36932d = f10;
        g();
        f(false);
        invalidate();
    }

    @Override // android.widget.ImageView
    public void setColorFilter(ColorFilter colorFilter) {
        if (this.f36933e != colorFilter) {
            this.f36933e = colorFilter;
            this.f36936h = true;
            this.f36934f = true;
            a();
            invalidate();
        }
    }

    public void setCornerRadius(float f10) {
        d(f10, f10, f10, f10);
    }

    public void setCornerRadiusDimen(int i10) {
        float dimension = getResources().getDimension(i10);
        d(dimension, dimension, dimension, dimension);
    }

    @Override // android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        this.f36939k = 0;
        this.f36935g = z6.a.d(bitmap);
        g();
        super.setImageDrawable(this.f36935g);
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        this.f36939k = 0;
        this.f36935g = z6.a.e(drawable);
        g();
        super.setImageDrawable(this.f36935g);
    }

    @Override // android.widget.ImageView
    public void setImageResource(int i10) {
        if (this.f36939k != i10) {
            this.f36939k = i10;
            this.f36935g = c();
            g();
            super.setImageDrawable(this.f36935g);
        }
    }

    @Override // android.widget.ImageView
    public void setImageURI(Uri uri) {
        super.setImageURI(uri);
        setImageDrawable(getDrawable());
    }

    public void setOval(boolean z10) {
        this.f36937i = z10;
        g();
        f(false);
        invalidate();
    }

    @Override // android.widget.ImageView
    public void setScaleType(ImageView.ScaleType scaleType) {
        if (this.f36941m != scaleType) {
            this.f36941m = scaleType;
            switch (a.f36944a[scaleType.ordinal()]) {
                case 1:
                case 2:
                case 3:
                case 4:
                case 5:
                case 6:
                case 7:
                    scaleType = ImageView.ScaleType.FIT_XY;
                    break;
            }
            super.setScaleType(scaleType);
            g();
            f(false);
            invalidate();
        }
    }

    public void setTileModeX(Shader.TileMode tileMode) {
        if (this.f36942n == tileMode) {
            return;
        }
        this.f36942n = tileMode;
        g();
        f(false);
        invalidate();
    }

    public void setTileModeY(Shader.TileMode tileMode) {
        if (this.f36943o == tileMode) {
            return;
        }
        this.f36943o = tileMode;
        g();
        f(false);
        invalidate();
    }

    public void setBorderColor(ColorStateList colorStateList) {
        if (this.f36931c.equals(colorStateList)) {
            return;
        }
        if (colorStateList == null) {
            colorStateList = ColorStateList.valueOf(-16777216);
        }
        this.f36931c = colorStateList;
        g();
        f(false);
        if (this.f36932d > 0.0f) {
            invalidate();
        }
    }

    public void setBorderWidth(int i10) {
        setBorderWidth(getResources().getDimension(i10));
    }
}
