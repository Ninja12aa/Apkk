package com.google.android.material.shape;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Looper;
import android.util.AttributeSet;
import android.util.Log;
import androidx.core.graphics.drawable.TintAwareDrawable;
import com.google.android.material.shape.ShapeAppearanceModel;
import com.google.android.material.shape.ShapeAppearancePathProvider;
import com.google.android.material.shape.e;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.BitSet;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class MaterialShapeDrawable extends Drawable implements TintAwareDrawable, Shapeable {
    private static final String A = "MaterialShapeDrawable";
    private static final Paint B;

    /* renamed from: b, reason: collision with root package name */
    private c f9789b;

    /* renamed from: e, reason: collision with root package name */
    private final e.g[] f9790e;

    /* renamed from: f, reason: collision with root package name */
    private final e.g[] f9791f;

    /* renamed from: g, reason: collision with root package name */
    private final BitSet f9792g;

    /* renamed from: h, reason: collision with root package name */
    private boolean f9793h;

    /* renamed from: i, reason: collision with root package name */
    private final Matrix f9794i;

    /* renamed from: j, reason: collision with root package name */
    private final Path f9795j;

    /* renamed from: k, reason: collision with root package name */
    private final Path f9796k;

    /* renamed from: l, reason: collision with root package name */
    private final RectF f9797l;

    /* renamed from: m, reason: collision with root package name */
    private final RectF f9798m;

    /* renamed from: n, reason: collision with root package name */
    private final Region f9799n;

    /* renamed from: o, reason: collision with root package name */
    private final Region f9800o;

    /* renamed from: p, reason: collision with root package name */
    private ShapeAppearanceModel f9801p;

    /* renamed from: q, reason: collision with root package name */
    private final Paint f9802q;

    /* renamed from: r, reason: collision with root package name */
    private final Paint f9803r;

    /* renamed from: s, reason: collision with root package name */
    private final g3.a f9804s;

    /* renamed from: t, reason: collision with root package name */
    private final ShapeAppearancePathProvider.PathListener f9805t;

    /* renamed from: u, reason: collision with root package name */
    private final ShapeAppearancePathProvider f9806u;

    /* renamed from: v, reason: collision with root package name */
    private PorterDuffColorFilter f9807v;

    /* renamed from: w, reason: collision with root package name */
    private PorterDuffColorFilter f9808w;

    /* renamed from: x, reason: collision with root package name */
    private int f9809x;

    /* renamed from: y, reason: collision with root package name */
    private final RectF f9810y;

    /* renamed from: z, reason: collision with root package name */
    private boolean f9811z;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface CompatibilityShadowMode {
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class a implements ShapeAppearancePathProvider.PathListener {
        a() {
        }

        @Override // com.google.android.material.shape.ShapeAppearancePathProvider.PathListener
        public void a(e eVar, Matrix matrix, int i6) {
            MaterialShapeDrawable.this.f9792g.set(i6, eVar.e());
            MaterialShapeDrawable.this.f9790e[i6] = eVar.f(matrix);
        }

        @Override // com.google.android.material.shape.ShapeAppearancePathProvider.PathListener
        public void b(e eVar, Matrix matrix, int i6) {
            MaterialShapeDrawable.this.f9792g.set(i6 + 4, eVar.e());
            MaterialShapeDrawable.this.f9791f[i6] = eVar.f(matrix);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public class b implements ShapeAppearanceModel.CornerSizeUnaryOperator {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ float f9813a;

        b(float f6) {
            this.f9813a = f6;
        }

        @Override // com.google.android.material.shape.ShapeAppearanceModel.CornerSizeUnaryOperator
        public CornerSize a(CornerSize cornerSize) {
            if (cornerSize instanceof h3.d) {
                return cornerSize;
            }
            return new h3.b(this.f9813a, cornerSize);
        }
    }

    static {
        Paint paint = new Paint(1);
        B = paint;
        paint.setColor(-1);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
    }

    /* synthetic */ MaterialShapeDrawable(c cVar, a aVar) {
        this(cVar);
    }

    private float C() {
        if (I()) {
            return this.f9803r.getStrokeWidth() / 2.0f;
        }
        return 0.0f;
    }

    private boolean G() {
        c cVar = this.f9789b;
        int i6 = cVar.f9831q;
        if (i6 != 1 && cVar.f9832r > 0) {
            if (i6 == 2 || Q()) {
                return true;
            }
            return false;
        }
        return false;
    }

    private boolean H() {
        Paint.Style style = this.f9789b.f9836v;
        if (style != Paint.Style.FILL_AND_STROKE && style != Paint.Style.FILL) {
            return false;
        }
        return true;
    }

    private boolean I() {
        Paint.Style style = this.f9789b.f9836v;
        if ((style == Paint.Style.FILL_AND_STROKE || style == Paint.Style.STROKE) && this.f9803r.getStrokeWidth() > 0.0f) {
            return true;
        }
        return false;
    }

    private void K() {
        super.invalidateSelf();
    }

    private void N(Canvas canvas) {
        if (!G()) {
            return;
        }
        canvas.save();
        P(canvas);
        if (!this.f9811z) {
            n(canvas);
            canvas.restore();
            return;
        }
        int width = (int) (this.f9810y.width() - getBounds().width());
        int height = (int) (this.f9810y.height() - getBounds().height());
        if (width >= 0 && height >= 0) {
            Bitmap createBitmap = Bitmap.createBitmap(((int) this.f9810y.width()) + (this.f9789b.f9832r * 2) + width, ((int) this.f9810y.height()) + (this.f9789b.f9832r * 2) + height, Bitmap.Config.ARGB_8888);
            Canvas canvas2 = new Canvas(createBitmap);
            float f6 = (getBounds().left - this.f9789b.f9832r) - width;
            float f7 = (getBounds().top - this.f9789b.f9832r) - height;
            canvas2.translate(-f6, -f7);
            n(canvas2);
            canvas.drawBitmap(createBitmap, f6, f7, (Paint) null);
            createBitmap.recycle();
            canvas.restore();
            return;
        }
        throw new IllegalStateException("Invalid shadow bounds. Check that the treatments result in a valid path.");
    }

    private static int O(int i6, int i7) {
        return (i6 * (i7 + (i7 >>> 7))) >>> 8;
    }

    private void P(Canvas canvas) {
        canvas.translate(z(), A());
    }

    private boolean b0(int[] iArr) {
        boolean z6;
        int color;
        int colorForState;
        int color2;
        int colorForState2;
        if (this.f9789b.f9818d != null && color2 != (colorForState2 = this.f9789b.f9818d.getColorForState(iArr, (color2 = this.f9802q.getColor())))) {
            this.f9802q.setColor(colorForState2);
            z6 = true;
        } else {
            z6 = false;
        }
        if (this.f9789b.f9819e != null && color != (colorForState = this.f9789b.f9819e.getColorForState(iArr, (color = this.f9803r.getColor())))) {
            this.f9803r.setColor(colorForState);
            return true;
        }
        return z6;
    }

    private boolean c0() {
        PorterDuffColorFilter porterDuffColorFilter = this.f9807v;
        PorterDuffColorFilter porterDuffColorFilter2 = this.f9808w;
        c cVar = this.f9789b;
        this.f9807v = k(cVar.f9821g, cVar.f9822h, this.f9802q, true);
        c cVar2 = this.f9789b;
        this.f9808w = k(cVar2.f9820f, cVar2.f9822h, this.f9803r, false);
        c cVar3 = this.f9789b;
        if (cVar3.f9835u) {
            this.f9804s.d(cVar3.f9821g.getColorForState(getState(), 0));
        }
        if (!androidx.core.util.b.a(porterDuffColorFilter, this.f9807v) || !androidx.core.util.b.a(porterDuffColorFilter2, this.f9808w)) {
            return true;
        }
        return false;
    }

    private void d0() {
        float F = F();
        this.f9789b.f9832r = (int) Math.ceil(0.75f * F);
        this.f9789b.f9833s = (int) Math.ceil(F * 0.25f);
        c0();
        K();
    }

    private PorterDuffColorFilter f(Paint paint, boolean z6) {
        if (z6) {
            int color = paint.getColor();
            int l6 = l(color);
            this.f9809x = l6;
            if (l6 != color) {
                return new PorterDuffColorFilter(l6, PorterDuff.Mode.SRC_IN);
            }
            return null;
        }
        return null;
    }

    private void g(RectF rectF, Path path) {
        h(rectF, path);
        if (this.f9789b.f9824j != 1.0f) {
            this.f9794i.reset();
            Matrix matrix = this.f9794i;
            float f6 = this.f9789b.f9824j;
            matrix.setScale(f6, f6, rectF.width() / 2.0f, rectF.height() / 2.0f);
            path.transform(this.f9794i);
        }
        path.computeBounds(this.f9810y, true);
    }

    private void i() {
        ShapeAppearanceModel y6 = B().y(new b(-C()));
        this.f9801p = y6;
        this.f9806u.d(y6, this.f9789b.f9825k, t(), this.f9796k);
    }

    private PorterDuffColorFilter j(ColorStateList colorStateList, PorterDuff.Mode mode, boolean z6) {
        int colorForState = colorStateList.getColorForState(getState(), 0);
        if (z6) {
            colorForState = l(colorForState);
        }
        this.f9809x = colorForState;
        return new PorterDuffColorFilter(colorForState, mode);
    }

    private PorterDuffColorFilter k(ColorStateList colorStateList, PorterDuff.Mode mode, Paint paint, boolean z6) {
        if (colorStateList != null && mode != null) {
            return j(colorStateList, mode, z6);
        }
        return f(paint, z6);
    }

    public static MaterialShapeDrawable m(Context context, float f6) {
        int c7 = com.google.android.material.color.a.c(context, t2.b.f14720l, MaterialShapeDrawable.class.getSimpleName());
        MaterialShapeDrawable materialShapeDrawable = new MaterialShapeDrawable();
        materialShapeDrawable.J(context);
        materialShapeDrawable.T(ColorStateList.valueOf(c7));
        materialShapeDrawable.S(f6);
        return materialShapeDrawable;
    }

    private void n(Canvas canvas) {
        if (this.f9792g.cardinality() > 0) {
            Log.w(A, "Compatibility shadow requested but can't be drawn for all operations in this shape.");
        }
        if (this.f9789b.f9833s != 0) {
            canvas.drawPath(this.f9795j, this.f9804s.c());
        }
        for (int i6 = 0; i6 < 4; i6++) {
            this.f9790e[i6].b(this.f9804s, this.f9789b.f9832r, canvas);
            this.f9791f[i6].b(this.f9804s, this.f9789b.f9832r, canvas);
        }
        if (this.f9811z) {
            int z6 = z();
            int A2 = A();
            canvas.translate(-z6, -A2);
            canvas.drawPath(this.f9795j, B);
            canvas.translate(z6, A2);
        }
    }

    private void o(Canvas canvas) {
        q(canvas, this.f9802q, this.f9795j, this.f9789b.f9815a, s());
    }

    private void q(Canvas canvas, Paint paint, Path path, ShapeAppearanceModel shapeAppearanceModel, RectF rectF) {
        if (shapeAppearanceModel.u(rectF)) {
            float a7 = shapeAppearanceModel.t().a(rectF) * this.f9789b.f9825k;
            canvas.drawRoundRect(rectF, a7, a7, paint);
        } else {
            canvas.drawPath(path, paint);
        }
    }

    private RectF t() {
        this.f9798m.set(s());
        float C = C();
        this.f9798m.inset(C, C);
        return this.f9798m;
    }

    public int A() {
        c cVar = this.f9789b;
        return (int) (cVar.f9833s * Math.cos(Math.toRadians(cVar.f9834t)));
    }

    public ShapeAppearanceModel B() {
        return this.f9789b.f9815a;
    }

    public float D() {
        return this.f9789b.f9815a.r().a(s());
    }

    public float E() {
        return this.f9789b.f9830p;
    }

    public float F() {
        return u() + E();
    }

    public void J(Context context) {
        this.f9789b.f9816b = new z2.a(context);
        d0();
    }

    public boolean L() {
        z2.a aVar = this.f9789b.f9816b;
        if (aVar != null && aVar.d()) {
            return true;
        }
        return false;
    }

    public boolean M() {
        return this.f9789b.f9815a.u(s());
    }

    public boolean Q() {
        int i6 = Build.VERSION.SDK_INT;
        if (!M() && !this.f9795j.isConvex() && i6 < 29) {
            return true;
        }
        return false;
    }

    public void R(CornerSize cornerSize) {
        setShapeAppearanceModel(this.f9789b.f9815a.x(cornerSize));
    }

    public void S(float f6) {
        c cVar = this.f9789b;
        if (cVar.f9829o != f6) {
            cVar.f9829o = f6;
            d0();
        }
    }

    public void T(ColorStateList colorStateList) {
        c cVar = this.f9789b;
        if (cVar.f9818d != colorStateList) {
            cVar.f9818d = colorStateList;
            onStateChange(getState());
        }
    }

    public void U(float f6) {
        c cVar = this.f9789b;
        if (cVar.f9825k != f6) {
            cVar.f9825k = f6;
            this.f9793h = true;
            invalidateSelf();
        }
    }

    public void V(int i6, int i7, int i8, int i9) {
        c cVar = this.f9789b;
        if (cVar.f9823i == null) {
            cVar.f9823i = new Rect();
        }
        this.f9789b.f9823i.set(i6, i7, i8, i9);
        invalidateSelf();
    }

    public void W(float f6) {
        c cVar = this.f9789b;
        if (cVar.f9828n != f6) {
            cVar.f9828n = f6;
            d0();
        }
    }

    public void X(float f6, int i6) {
        a0(f6);
        Z(ColorStateList.valueOf(i6));
    }

    public void Y(float f6, ColorStateList colorStateList) {
        a0(f6);
        Z(colorStateList);
    }

    public void Z(ColorStateList colorStateList) {
        c cVar = this.f9789b;
        if (cVar.f9819e != colorStateList) {
            cVar.f9819e = colorStateList;
            onStateChange(getState());
        }
    }

    public void a0(float f6) {
        this.f9789b.f9826l = f6;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        this.f9802q.setColorFilter(this.f9807v);
        int alpha = this.f9802q.getAlpha();
        this.f9802q.setAlpha(O(alpha, this.f9789b.f9827m));
        this.f9803r.setColorFilter(this.f9808w);
        this.f9803r.setStrokeWidth(this.f9789b.f9826l);
        int alpha2 = this.f9803r.getAlpha();
        this.f9803r.setAlpha(O(alpha2, this.f9789b.f9827m));
        if (this.f9793h) {
            i();
            g(s(), this.f9795j);
            this.f9793h = false;
        }
        N(canvas);
        if (H()) {
            o(canvas);
        }
        if (I()) {
            r(canvas);
        }
        this.f9802q.setAlpha(alpha);
        this.f9803r.setAlpha(alpha2);
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f9789b.f9827m;
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        return this.f9789b;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void getOutline(Outline outline) {
        if (this.f9789b.f9831q == 2) {
            return;
        }
        if (M()) {
            outline.setRoundRect(getBounds(), D() * this.f9789b.f9825k);
        } else {
            g(s(), this.f9795j);
            y2.a.e(outline, this.f9795j);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean getPadding(Rect rect) {
        Rect rect2 = this.f9789b.f9823i;
        if (rect2 != null) {
            rect.set(rect2);
            return true;
        }
        return super.getPadding(rect);
    }

    @Override // android.graphics.drawable.Drawable
    public Region getTransparentRegion() {
        this.f9799n.set(getBounds());
        g(s(), this.f9795j);
        this.f9800o.setPath(this.f9795j, this.f9799n);
        this.f9799n.op(this.f9800o, Region.Op.DIFFERENCE);
        return this.f9799n;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void h(RectF rectF, Path path) {
        ShapeAppearancePathProvider shapeAppearancePathProvider = this.f9806u;
        c cVar = this.f9789b;
        shapeAppearancePathProvider.e(cVar.f9815a, cVar.f9825k, rectF, this.f9805t, path);
    }

    @Override // android.graphics.drawable.Drawable
    public void invalidateSelf() {
        this.f9793h = true;
        super.invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        if (!super.isStateful()) {
            ColorStateList colorStateList = this.f9789b.f9821g;
            if (colorStateList == null || !colorStateList.isStateful()) {
                ColorStateList colorStateList2 = this.f9789b.f9820f;
                if (colorStateList2 == null || !colorStateList2.isStateful()) {
                    ColorStateList colorStateList3 = this.f9789b.f9819e;
                    if (colorStateList3 == null || !colorStateList3.isStateful()) {
                        ColorStateList colorStateList4 = this.f9789b.f9818d;
                        if (colorStateList4 == null || !colorStateList4.isStateful()) {
                            return false;
                        }
                        return true;
                    }
                    return true;
                }
                return true;
            }
            return true;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public int l(int i6) {
        float F = F() + x();
        z2.a aVar = this.f9789b.f9816b;
        if (aVar != null) {
            return aVar.c(i6, F);
        }
        return i6;
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable mutate() {
        this.f9789b = new c(this.f9789b);
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        this.f9793h = true;
        super.onBoundsChange(rect);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.graphics.drawable.Drawable, com.google.android.material.internal.TextDrawableHelper.TextDrawableDelegate
    public boolean onStateChange(int[] iArr) {
        boolean z6;
        boolean b02 = b0(iArr);
        boolean c02 = c0();
        if (!b02 && !c02) {
            z6 = false;
        } else {
            z6 = true;
        }
        if (z6) {
            invalidateSelf();
        }
        return z6;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void p(Canvas canvas, Paint paint, Path path, RectF rectF) {
        q(canvas, paint, path, this.f9789b.f9815a, rectF);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void r(Canvas canvas) {
        q(canvas, this.f9803r, this.f9796k, this.f9801p, t());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public RectF s() {
        this.f9797l.set(getBounds());
        return this.f9797l;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i6) {
        c cVar = this.f9789b;
        if (cVar.f9827m != i6) {
            cVar.f9827m = i6;
            K();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f9789b.f9817c = colorFilter;
        K();
    }

    @Override // com.google.android.material.shape.Shapeable
    public void setShapeAppearanceModel(ShapeAppearanceModel shapeAppearanceModel) {
        this.f9789b.f9815a = shapeAppearanceModel;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setTint(int i6) {
        setTintList(ColorStateList.valueOf(i6));
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        this.f9789b.f9821g = colorStateList;
        c0();
        K();
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        c cVar = this.f9789b;
        if (cVar.f9822h != mode) {
            cVar.f9822h = mode;
            c0();
            K();
        }
    }

    public float u() {
        return this.f9789b.f9829o;
    }

    public ColorStateList v() {
        return this.f9789b.f9818d;
    }

    public float w() {
        return this.f9789b.f9825k;
    }

    public float x() {
        return this.f9789b.f9828n;
    }

    public int y() {
        return this.f9809x;
    }

    public int z() {
        c cVar = this.f9789b;
        return (int) (cVar.f9833s * Math.sin(Math.toRadians(cVar.f9834t)));
    }

    public MaterialShapeDrawable() {
        this(new ShapeAppearanceModel());
    }

    public MaterialShapeDrawable(Context context, AttributeSet attributeSet, int i6, int i7) {
        this(ShapeAppearanceModel.e(context, attributeSet, i6, i7).m());
    }

    public MaterialShapeDrawable(ShapeAppearanceModel shapeAppearanceModel) {
        this(new c(shapeAppearanceModel, null));
    }

    private MaterialShapeDrawable(c cVar) {
        ShapeAppearancePathProvider shapeAppearancePathProvider;
        this.f9790e = new e.g[4];
        this.f9791f = new e.g[4];
        this.f9792g = new BitSet(8);
        this.f9794i = new Matrix();
        this.f9795j = new Path();
        this.f9796k = new Path();
        this.f9797l = new RectF();
        this.f9798m = new RectF();
        this.f9799n = new Region();
        this.f9800o = new Region();
        Paint paint = new Paint(1);
        this.f9802q = paint;
        Paint paint2 = new Paint(1);
        this.f9803r = paint2;
        this.f9804s = new g3.a();
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            shapeAppearancePathProvider = ShapeAppearancePathProvider.k();
        } else {
            shapeAppearancePathProvider = new ShapeAppearancePathProvider();
        }
        this.f9806u = shapeAppearancePathProvider;
        this.f9810y = new RectF();
        this.f9811z = true;
        this.f9789b = cVar;
        paint2.setStyle(Paint.Style.STROKE);
        paint.setStyle(Paint.Style.FILL);
        c0();
        b0(getState());
        this.f9805t = new a();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static final class c extends Drawable.ConstantState {

        /* renamed from: a, reason: collision with root package name */
        public ShapeAppearanceModel f9815a;

        /* renamed from: b, reason: collision with root package name */
        public z2.a f9816b;

        /* renamed from: c, reason: collision with root package name */
        public ColorFilter f9817c;

        /* renamed from: d, reason: collision with root package name */
        public ColorStateList f9818d;

        /* renamed from: e, reason: collision with root package name */
        public ColorStateList f9819e;

        /* renamed from: f, reason: collision with root package name */
        public ColorStateList f9820f;

        /* renamed from: g, reason: collision with root package name */
        public ColorStateList f9821g;

        /* renamed from: h, reason: collision with root package name */
        public PorterDuff.Mode f9822h;

        /* renamed from: i, reason: collision with root package name */
        public Rect f9823i;

        /* renamed from: j, reason: collision with root package name */
        public float f9824j;

        /* renamed from: k, reason: collision with root package name */
        public float f9825k;

        /* renamed from: l, reason: collision with root package name */
        public float f9826l;

        /* renamed from: m, reason: collision with root package name */
        public int f9827m;

        /* renamed from: n, reason: collision with root package name */
        public float f9828n;

        /* renamed from: o, reason: collision with root package name */
        public float f9829o;

        /* renamed from: p, reason: collision with root package name */
        public float f9830p;

        /* renamed from: q, reason: collision with root package name */
        public int f9831q;

        /* renamed from: r, reason: collision with root package name */
        public int f9832r;

        /* renamed from: s, reason: collision with root package name */
        public int f9833s;

        /* renamed from: t, reason: collision with root package name */
        public int f9834t;

        /* renamed from: u, reason: collision with root package name */
        public boolean f9835u;

        /* renamed from: v, reason: collision with root package name */
        public Paint.Style f9836v;

        public c(ShapeAppearanceModel shapeAppearanceModel, z2.a aVar) {
            this.f9818d = null;
            this.f9819e = null;
            this.f9820f = null;
            this.f9821g = null;
            this.f9822h = PorterDuff.Mode.SRC_IN;
            this.f9823i = null;
            this.f9824j = 1.0f;
            this.f9825k = 1.0f;
            this.f9827m = 255;
            this.f9828n = 0.0f;
            this.f9829o = 0.0f;
            this.f9830p = 0.0f;
            this.f9831q = 0;
            this.f9832r = 0;
            this.f9833s = 0;
            this.f9834t = 0;
            this.f9835u = false;
            this.f9836v = Paint.Style.FILL_AND_STROKE;
            this.f9815a = shapeAppearanceModel;
            this.f9816b = aVar;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return 0;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            MaterialShapeDrawable materialShapeDrawable = new MaterialShapeDrawable(this, null);
            materialShapeDrawable.f9793h = true;
            return materialShapeDrawable;
        }

        public c(c cVar) {
            this.f9818d = null;
            this.f9819e = null;
            this.f9820f = null;
            this.f9821g = null;
            this.f9822h = PorterDuff.Mode.SRC_IN;
            this.f9823i = null;
            this.f9824j = 1.0f;
            this.f9825k = 1.0f;
            this.f9827m = 255;
            this.f9828n = 0.0f;
            this.f9829o = 0.0f;
            this.f9830p = 0.0f;
            this.f9831q = 0;
            this.f9832r = 0;
            this.f9833s = 0;
            this.f9834t = 0;
            this.f9835u = false;
            this.f9836v = Paint.Style.FILL_AND_STROKE;
            this.f9815a = cVar.f9815a;
            this.f9816b = cVar.f9816b;
            this.f9826l = cVar.f9826l;
            this.f9817c = cVar.f9817c;
            this.f9818d = cVar.f9818d;
            this.f9819e = cVar.f9819e;
            this.f9822h = cVar.f9822h;
            this.f9821g = cVar.f9821g;
            this.f9827m = cVar.f9827m;
            this.f9824j = cVar.f9824j;
            this.f9833s = cVar.f9833s;
            this.f9831q = cVar.f9831q;
            this.f9835u = cVar.f9835u;
            this.f9825k = cVar.f9825k;
            this.f9828n = cVar.f9828n;
            this.f9829o = cVar.f9829o;
            this.f9830p = cVar.f9830p;
            this.f9832r = cVar.f9832r;
            this.f9834t = cVar.f9834t;
            this.f9820f = cVar.f9820f;
            this.f9836v = cVar.f9836v;
            if (cVar.f9823i != null) {
                this.f9823i = new Rect(cVar.f9823i);
            }
        }
    }
}
