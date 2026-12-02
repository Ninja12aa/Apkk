package androidx.vectordrawable.graphics.drawable;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.VectorDrawable;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.util.Xml;
import androidx.annotation.ColorInt;
import androidx.core.content.res.j;
import androidx.core.graphics.h;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class g extends androidx.vectordrawable.graphics.drawable.f {

    /* renamed from: n, reason: collision with root package name */
    static final PorterDuff.Mode f4699n = PorterDuff.Mode.SRC_IN;

    /* renamed from: e, reason: collision with root package name */
    private h f4700e;

    /* renamed from: f, reason: collision with root package name */
    private PorterDuffColorFilter f4701f;

    /* renamed from: g, reason: collision with root package name */
    private ColorFilter f4702g;

    /* renamed from: h, reason: collision with root package name */
    private boolean f4703h;

    /* renamed from: i, reason: collision with root package name */
    private boolean f4704i;

    /* renamed from: j, reason: collision with root package name */
    private Drawable.ConstantState f4705j;

    /* renamed from: k, reason: collision with root package name */
    private final float[] f4706k;

    /* renamed from: l, reason: collision with root package name */
    private final Matrix f4707l;

    /* renamed from: m, reason: collision with root package name */
    private final Rect f4708m;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class b extends f {
        b() {
        }

        private void f(TypedArray typedArray, XmlPullParser xmlPullParser) {
            String string = typedArray.getString(0);
            if (string != null) {
                this.f4735b = string;
            }
            String string2 = typedArray.getString(1);
            if (string2 != null) {
                this.f4734a = androidx.core.graphics.h.d(string2);
            }
            this.f4736c = j.g(typedArray, xmlPullParser, "fillType", 2, 0);
        }

        @Override // androidx.vectordrawable.graphics.drawable.g.f
        public boolean c() {
            return true;
        }

        public void e(Resources resources, AttributeSet attributeSet, Resources.Theme theme, XmlPullParser xmlPullParser) {
            if (!j.j(xmlPullParser, "pathData")) {
                return;
            }
            TypedArray k6 = j.k(resources, theme, attributeSet, androidx.vectordrawable.graphics.drawable.a.f4672d);
            f(k6, xmlPullParser);
            k6.recycle();
        }

        b(b bVar) {
            super(bVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static abstract class e {
        private e() {
        }

        public boolean a() {
            return false;
        }

        public boolean b(int[] iArr) {
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class h extends Drawable.ConstantState {

        /* renamed from: a, reason: collision with root package name */
        int f4755a;

        /* renamed from: b, reason: collision with root package name */
        C0063g f4756b;

        /* renamed from: c, reason: collision with root package name */
        ColorStateList f4757c;

        /* renamed from: d, reason: collision with root package name */
        PorterDuff.Mode f4758d;

        /* renamed from: e, reason: collision with root package name */
        boolean f4759e;

        /* renamed from: f, reason: collision with root package name */
        Bitmap f4760f;

        /* renamed from: g, reason: collision with root package name */
        ColorStateList f4761g;

        /* renamed from: h, reason: collision with root package name */
        PorterDuff.Mode f4762h;

        /* renamed from: i, reason: collision with root package name */
        int f4763i;

        /* renamed from: j, reason: collision with root package name */
        boolean f4764j;

        /* renamed from: k, reason: collision with root package name */
        boolean f4765k;

        /* renamed from: l, reason: collision with root package name */
        Paint f4766l;

        public h(h hVar) {
            this.f4757c = null;
            this.f4758d = g.f4699n;
            if (hVar != null) {
                this.f4755a = hVar.f4755a;
                C0063g c0063g = new C0063g(hVar.f4756b);
                this.f4756b = c0063g;
                if (hVar.f4756b.f4743e != null) {
                    c0063g.f4743e = new Paint(hVar.f4756b.f4743e);
                }
                if (hVar.f4756b.f4742d != null) {
                    this.f4756b.f4742d = new Paint(hVar.f4756b.f4742d);
                }
                this.f4757c = hVar.f4757c;
                this.f4758d = hVar.f4758d;
                this.f4759e = hVar.f4759e;
            }
        }

        public boolean a(int i6, int i7) {
            if (i6 == this.f4760f.getWidth() && i7 == this.f4760f.getHeight()) {
                return true;
            }
            return false;
        }

        public boolean b() {
            if (!this.f4765k && this.f4761g == this.f4757c && this.f4762h == this.f4758d && this.f4764j == this.f4759e && this.f4763i == this.f4756b.getRootAlpha()) {
                return true;
            }
            return false;
        }

        public void c(int i6, int i7) {
            if (this.f4760f != null && a(i6, i7)) {
                return;
            }
            this.f4760f = Bitmap.createBitmap(i6, i7, Bitmap.Config.ARGB_8888);
            this.f4765k = true;
        }

        public void d(Canvas canvas, ColorFilter colorFilter, Rect rect) {
            canvas.drawBitmap(this.f4760f, (Rect) null, rect, e(colorFilter));
        }

        public Paint e(ColorFilter colorFilter) {
            if (!f() && colorFilter == null) {
                return null;
            }
            if (this.f4766l == null) {
                Paint paint = new Paint();
                this.f4766l = paint;
                paint.setFilterBitmap(true);
            }
            this.f4766l.setAlpha(this.f4756b.getRootAlpha());
            this.f4766l.setColorFilter(colorFilter);
            return this.f4766l;
        }

        public boolean f() {
            if (this.f4756b.getRootAlpha() < 255) {
                return true;
            }
            return false;
        }

        public boolean g() {
            return this.f4756b.f();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return this.f4755a;
        }

        public boolean h(int[] iArr) {
            boolean g6 = this.f4756b.g(iArr);
            this.f4765k |= g6;
            return g6;
        }

        public void i() {
            this.f4761g = this.f4757c;
            this.f4762h = this.f4758d;
            this.f4763i = this.f4756b.getRootAlpha();
            this.f4764j = this.f4759e;
            this.f4765k = false;
        }

        public void j(int i6, int i7) {
            this.f4760f.eraseColor(0);
            this.f4756b.b(new Canvas(this.f4760f), i6, i7, null);
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            return new g(this);
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources) {
            return new g(this);
        }

        public h() {
            this.f4757c = null;
            this.f4758d = g.f4699n;
            this.f4756b = new C0063g();
        }
    }

    g() {
        this.f4704i = true;
        this.f4706k = new float[9];
        this.f4707l = new Matrix();
        this.f4708m = new Rect();
        this.f4700e = new h();
    }

    static int a(int i6, float f6) {
        return (i6 & 16777215) | (((int) (Color.alpha(i6) * f6)) << 24);
    }

    public static g b(Resources resources, int i6, Resources.Theme theme) {
        int next;
        if (Build.VERSION.SDK_INT >= 24) {
            g gVar = new g();
            gVar.f4698b = androidx.core.content.res.g.e(resources, i6, theme);
            gVar.f4705j = new i(gVar.f4698b.getConstantState());
            return gVar;
        }
        try {
            XmlResourceParser xml = resources.getXml(i6);
            AttributeSet asAttributeSet = Xml.asAttributeSet(xml);
            do {
                next = xml.next();
                if (next == 2) {
                    break;
                }
            } while (next != 1);
            if (next == 2) {
                return c(resources, xml, asAttributeSet, theme);
            }
            throw new XmlPullParserException("No start tag found");
        } catch (IOException e6) {
            Log.e("VectorDrawableCompat", "parser error", e6);
            return null;
        } catch (XmlPullParserException e7) {
            Log.e("VectorDrawableCompat", "parser error", e7);
            return null;
        }
    }

    public static g c(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
        g gVar = new g();
        gVar.inflate(resources, xmlPullParser, attributeSet, theme);
        return gVar;
    }

    private void e(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
        h hVar = this.f4700e;
        C0063g c0063g = hVar.f4756b;
        ArrayDeque arrayDeque = new ArrayDeque();
        arrayDeque.push(c0063g.f4746h);
        int eventType = xmlPullParser.getEventType();
        int depth = xmlPullParser.getDepth() + 1;
        boolean z6 = true;
        while (eventType != 1 && (xmlPullParser.getDepth() >= depth || eventType != 3)) {
            if (eventType == 2) {
                String name = xmlPullParser.getName();
                d dVar = (d) arrayDeque.peek();
                if ("path".equals(name)) {
                    c cVar = new c();
                    cVar.g(resources, attributeSet, theme, xmlPullParser);
                    dVar.f4722b.add(cVar);
                    if (cVar.getPathName() != null) {
                        c0063g.f4754p.put(cVar.getPathName(), cVar);
                    }
                    hVar.f4755a = cVar.f4737d | hVar.f4755a;
                    z6 = false;
                } else if ("clip-path".equals(name)) {
                    b bVar = new b();
                    bVar.e(resources, attributeSet, theme, xmlPullParser);
                    dVar.f4722b.add(bVar);
                    if (bVar.getPathName() != null) {
                        c0063g.f4754p.put(bVar.getPathName(), bVar);
                    }
                    hVar.f4755a = bVar.f4737d | hVar.f4755a;
                } else if ("group".equals(name)) {
                    d dVar2 = new d();
                    dVar2.c(resources, attributeSet, theme, xmlPullParser);
                    dVar.f4722b.add(dVar2);
                    arrayDeque.push(dVar2);
                    if (dVar2.getGroupName() != null) {
                        c0063g.f4754p.put(dVar2.getGroupName(), dVar2);
                    }
                    hVar.f4755a = dVar2.f4731k | hVar.f4755a;
                }
            } else if (eventType == 3 && "group".equals(xmlPullParser.getName())) {
                arrayDeque.pop();
            }
            eventType = xmlPullParser.next();
        }
        if (!z6) {
        } else {
            throw new XmlPullParserException("no path defined");
        }
    }

    private boolean f() {
        if (isAutoMirrored() && androidx.core.graphics.drawable.a.f(this) == 1) {
            return true;
        }
        return false;
    }

    private static PorterDuff.Mode g(int i6, PorterDuff.Mode mode) {
        if (i6 != 3) {
            if (i6 != 5) {
                if (i6 != 9) {
                    switch (i6) {
                        case 14:
                            return PorterDuff.Mode.MULTIPLY;
                        case 15:
                            return PorterDuff.Mode.SCREEN;
                        case 16:
                            return PorterDuff.Mode.ADD;
                        default:
                            return mode;
                    }
                }
                return PorterDuff.Mode.SRC_ATOP;
            }
            return PorterDuff.Mode.SRC_IN;
        }
        return PorterDuff.Mode.SRC_OVER;
    }

    private void i(TypedArray typedArray, XmlPullParser xmlPullParser, Resources.Theme theme) {
        h hVar = this.f4700e;
        C0063g c0063g = hVar.f4756b;
        hVar.f4758d = g(j.g(typedArray, xmlPullParser, "tintMode", 6, -1), PorterDuff.Mode.SRC_IN);
        ColorStateList c7 = j.c(typedArray, xmlPullParser, theme, "tint", 1);
        if (c7 != null) {
            hVar.f4757c = c7;
        }
        hVar.f4759e = j.a(typedArray, xmlPullParser, "autoMirrored", 5, hVar.f4759e);
        c0063g.f4749k = j.f(typedArray, xmlPullParser, "viewportWidth", 7, c0063g.f4749k);
        float f6 = j.f(typedArray, xmlPullParser, "viewportHeight", 8, c0063g.f4750l);
        c0063g.f4750l = f6;
        if (c0063g.f4749k > 0.0f) {
            if (f6 > 0.0f) {
                c0063g.f4747i = typedArray.getDimension(3, c0063g.f4747i);
                float dimension = typedArray.getDimension(2, c0063g.f4748j);
                c0063g.f4748j = dimension;
                if (c0063g.f4747i > 0.0f) {
                    if (dimension > 0.0f) {
                        c0063g.setAlpha(j.f(typedArray, xmlPullParser, "alpha", 4, c0063g.getAlpha()));
                        String string = typedArray.getString(0);
                        if (string != null) {
                            c0063g.f4752n = string;
                            c0063g.f4754p.put(string, c0063g);
                            return;
                        }
                        return;
                    }
                    throw new XmlPullParserException(typedArray.getPositionDescription() + "<vector> tag requires height > 0");
                }
                throw new XmlPullParserException(typedArray.getPositionDescription() + "<vector> tag requires width > 0");
            }
            throw new XmlPullParserException(typedArray.getPositionDescription() + "<vector> tag requires viewportHeight > 0");
        }
        throw new XmlPullParserException(typedArray.getPositionDescription() + "<vector> tag requires viewportWidth > 0");
    }

    @Override // androidx.vectordrawable.graphics.drawable.f, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void applyTheme(Resources.Theme theme) {
        super.applyTheme(theme);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean canApplyTheme() {
        Drawable drawable = this.f4698b;
        if (drawable != null) {
            androidx.core.graphics.drawable.a.b(drawable);
            return false;
        }
        return false;
    }

    @Override // androidx.vectordrawable.graphics.drawable.f, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void clearColorFilter() {
        super.clearColorFilter();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Object d(String str) {
        return this.f4700e.f4756b.f4754p.get(str);
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Drawable drawable = this.f4698b;
        if (drawable != null) {
            drawable.draw(canvas);
            return;
        }
        copyBounds(this.f4708m);
        if (this.f4708m.width() > 0 && this.f4708m.height() > 0) {
            ColorFilter colorFilter = this.f4702g;
            if (colorFilter == null) {
                colorFilter = this.f4701f;
            }
            canvas.getMatrix(this.f4707l);
            this.f4707l.getValues(this.f4706k);
            float abs = Math.abs(this.f4706k[0]);
            float abs2 = Math.abs(this.f4706k[4]);
            float abs3 = Math.abs(this.f4706k[1]);
            float abs4 = Math.abs(this.f4706k[3]);
            if (abs3 != 0.0f || abs4 != 0.0f) {
                abs = 1.0f;
                abs2 = 1.0f;
            }
            int min = Math.min(2048, (int) (this.f4708m.width() * abs));
            int min2 = Math.min(2048, (int) (this.f4708m.height() * abs2));
            if (min > 0 && min2 > 0) {
                int save = canvas.save();
                Rect rect = this.f4708m;
                canvas.translate(rect.left, rect.top);
                if (f()) {
                    canvas.translate(this.f4708m.width(), 0.0f);
                    canvas.scale(-1.0f, 1.0f);
                }
                this.f4708m.offsetTo(0, 0);
                this.f4700e.c(min, min2);
                if (!this.f4704i) {
                    this.f4700e.j(min, min2);
                } else if (!this.f4700e.b()) {
                    this.f4700e.j(min, min2);
                    this.f4700e.i();
                }
                this.f4700e.d(canvas, colorFilter, this.f4708m);
                canvas.restoreToCount(save);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        Drawable drawable = this.f4698b;
        if (drawable != null) {
            return androidx.core.graphics.drawable.a.d(drawable);
        }
        return this.f4700e.f4756b.getRootAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public int getChangingConfigurations() {
        Drawable drawable = this.f4698b;
        if (drawable != null) {
            return drawable.getChangingConfigurations();
        }
        return super.getChangingConfigurations() | this.f4700e.getChangingConfigurations();
    }

    @Override // android.graphics.drawable.Drawable
    public ColorFilter getColorFilter() {
        Drawable drawable = this.f4698b;
        if (drawable != null) {
            return androidx.core.graphics.drawable.a.e(drawable);
        }
        return this.f4702g;
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        if (this.f4698b != null && Build.VERSION.SDK_INT >= 24) {
            return new i(this.f4698b.getConstantState());
        }
        this.f4700e.f4755a = getChangingConfigurations();
        return this.f4700e;
    }

    @Override // androidx.vectordrawable.graphics.drawable.f, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ Drawable getCurrent() {
        return super.getCurrent();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        Drawable drawable = this.f4698b;
        if (drawable != null) {
            return drawable.getIntrinsicHeight();
        }
        return (int) this.f4700e.f4756b.f4748j;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        Drawable drawable = this.f4698b;
        if (drawable != null) {
            return drawable.getIntrinsicWidth();
        }
        return (int) this.f4700e.f4756b.f4747i;
    }

    @Override // androidx.vectordrawable.graphics.drawable.f, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getMinimumHeight() {
        return super.getMinimumHeight();
    }

    @Override // androidx.vectordrawable.graphics.drawable.f, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getMinimumWidth() {
        return super.getMinimumWidth();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        Drawable drawable = this.f4698b;
        if (drawable != null) {
            return drawable.getOpacity();
        }
        return -3;
    }

    @Override // androidx.vectordrawable.graphics.drawable.f, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ boolean getPadding(Rect rect) {
        return super.getPadding(rect);
    }

    @Override // androidx.vectordrawable.graphics.drawable.f, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int[] getState() {
        return super.getState();
    }

    @Override // androidx.vectordrawable.graphics.drawable.f, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ Region getTransparentRegion() {
        return super.getTransparentRegion();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void h(boolean z6) {
        this.f4704i = z6;
    }

    @Override // android.graphics.drawable.Drawable
    public void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet) {
        Drawable drawable = this.f4698b;
        if (drawable != null) {
            drawable.inflate(resources, xmlPullParser, attributeSet);
        } else {
            inflate(resources, xmlPullParser, attributeSet, null);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void invalidateSelf() {
        Drawable drawable = this.f4698b;
        if (drawable != null) {
            drawable.invalidateSelf();
        } else {
            super.invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isAutoMirrored() {
        Drawable drawable = this.f4698b;
        if (drawable != null) {
            return androidx.core.graphics.drawable.a.h(drawable);
        }
        return this.f4700e.f4759e;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        Drawable drawable = this.f4698b;
        if (drawable != null) {
            return drawable.isStateful();
        }
        if (!super.isStateful()) {
            h hVar = this.f4700e;
            if (hVar != null) {
                if (!hVar.g()) {
                    ColorStateList colorStateList = this.f4700e.f4757c;
                    if (colorStateList == null || !colorStateList.isStateful()) {
                        return false;
                    }
                    return true;
                }
                return true;
            }
            return false;
        }
        return true;
    }

    PorterDuffColorFilter j(PorterDuffColorFilter porterDuffColorFilter, ColorStateList colorStateList, PorterDuff.Mode mode) {
        if (colorStateList != null && mode != null) {
            return new PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), mode);
        }
        return null;
    }

    @Override // androidx.vectordrawable.graphics.drawable.f, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void jumpToCurrentState() {
        super.jumpToCurrentState();
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable mutate() {
        Drawable drawable = this.f4698b;
        if (drawable != null) {
            drawable.mutate();
            return this;
        }
        if (!this.f4703h && super.mutate() == this) {
            this.f4700e = new h(this.f4700e);
            this.f4703h = true;
        }
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        Drawable drawable = this.f4698b;
        if (drawable != null) {
            drawable.setBounds(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onStateChange(int[] iArr) {
        boolean z6;
        PorterDuff.Mode mode;
        Drawable drawable = this.f4698b;
        if (drawable != null) {
            return drawable.setState(iArr);
        }
        h hVar = this.f4700e;
        ColorStateList colorStateList = hVar.f4757c;
        if (colorStateList != null && (mode = hVar.f4758d) != null) {
            this.f4701f = j(this.f4701f, colorStateList, mode);
            invalidateSelf();
            z6 = true;
        } else {
            z6 = false;
        }
        if (hVar.g() && hVar.h(iArr)) {
            invalidateSelf();
            return true;
        }
        return z6;
    }

    @Override // android.graphics.drawable.Drawable
    public void scheduleSelf(Runnable runnable, long j6) {
        Drawable drawable = this.f4698b;
        if (drawable != null) {
            drawable.scheduleSelf(runnable, j6);
        } else {
            super.scheduleSelf(runnable, j6);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i6) {
        Drawable drawable = this.f4698b;
        if (drawable != null) {
            drawable.setAlpha(i6);
        } else if (this.f4700e.f4756b.getRootAlpha() != i6) {
            this.f4700e.f4756b.setRootAlpha(i6);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAutoMirrored(boolean z6) {
        Drawable drawable = this.f4698b;
        if (drawable != null) {
            androidx.core.graphics.drawable.a.j(drawable, z6);
        } else {
            this.f4700e.f4759e = z6;
        }
    }

    @Override // androidx.vectordrawable.graphics.drawable.f, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setChangingConfigurations(int i6) {
        super.setChangingConfigurations(i6);
    }

    @Override // androidx.vectordrawable.graphics.drawable.f, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setColorFilter(int i6, PorterDuff.Mode mode) {
        super.setColorFilter(i6, mode);
    }

    @Override // androidx.vectordrawable.graphics.drawable.f, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setFilterBitmap(boolean z6) {
        super.setFilterBitmap(z6);
    }

    @Override // androidx.vectordrawable.graphics.drawable.f, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setHotspot(float f6, float f7) {
        super.setHotspot(f6, f7);
    }

    @Override // androidx.vectordrawable.graphics.drawable.f, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setHotspotBounds(int i6, int i7, int i8, int i9) {
        super.setHotspotBounds(i6, i7, i8, i9);
    }

    @Override // androidx.vectordrawable.graphics.drawable.f, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ boolean setState(int[] iArr) {
        return super.setState(iArr);
    }

    @Override // android.graphics.drawable.Drawable
    public void setTint(int i6) {
        Drawable drawable = this.f4698b;
        if (drawable != null) {
            androidx.core.graphics.drawable.a.n(drawable, i6);
        } else {
            setTintList(ColorStateList.valueOf(i6));
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        Drawable drawable = this.f4698b;
        if (drawable != null) {
            androidx.core.graphics.drawable.a.o(drawable, colorStateList);
            return;
        }
        h hVar = this.f4700e;
        if (hVar.f4757c != colorStateList) {
            hVar.f4757c = colorStateList;
            this.f4701f = j(this.f4701f, colorStateList, hVar.f4758d);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        Drawable drawable = this.f4698b;
        if (drawable != null) {
            androidx.core.graphics.drawable.a.p(drawable, mode);
            return;
        }
        h hVar = this.f4700e;
        if (hVar.f4758d != mode) {
            hVar.f4758d = mode;
            this.f4701f = j(this.f4701f, hVar.f4757c, mode);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z6, boolean z7) {
        Drawable drawable = this.f4698b;
        if (drawable != null) {
            return drawable.setVisible(z6, z7);
        }
        return super.setVisible(z6, z7);
    }

    @Override // android.graphics.drawable.Drawable
    public void unscheduleSelf(Runnable runnable) {
        Drawable drawable = this.f4698b;
        if (drawable != null) {
            drawable.unscheduleSelf(runnable);
        } else {
            super.unscheduleSelf(runnable);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class i extends Drawable.ConstantState {

        /* renamed from: a, reason: collision with root package name */
        private final Drawable.ConstantState f4767a;

        public i(Drawable.ConstantState constantState) {
            this.f4767a = constantState;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public boolean canApplyTheme() {
            return this.f4767a.canApplyTheme();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return this.f4767a.getChangingConfigurations();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            g gVar = new g();
            gVar.f4698b = (VectorDrawable) this.f4767a.newDrawable();
            return gVar;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources) {
            g gVar = new g();
            gVar.f4698b = (VectorDrawable) this.f4767a.newDrawable(resources);
            return gVar;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources, Resources.Theme theme) {
            g gVar = new g();
            gVar.f4698b = (VectorDrawable) this.f4767a.newDrawable(resources, theme);
            return gVar;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        Drawable drawable = this.f4698b;
        if (drawable != null) {
            drawable.setColorFilter(colorFilter);
        } else {
            this.f4702g = colorFilter;
            invalidateSelf();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static abstract class f extends e {

        /* renamed from: a, reason: collision with root package name */
        protected h.b[] f4734a;

        /* renamed from: b, reason: collision with root package name */
        String f4735b;

        /* renamed from: c, reason: collision with root package name */
        int f4736c;

        /* renamed from: d, reason: collision with root package name */
        int f4737d;

        public f() {
            super();
            this.f4734a = null;
            this.f4736c = 0;
        }

        public boolean c() {
            return false;
        }

        public void d(Path path) {
            path.reset();
            h.b[] bVarArr = this.f4734a;
            if (bVarArr != null) {
                h.b.e(bVarArr, path);
            }
        }

        public h.b[] getPathData() {
            return this.f4734a;
        }

        public String getPathName() {
            return this.f4735b;
        }

        public void setPathData(h.b[] bVarArr) {
            if (!androidx.core.graphics.h.b(this.f4734a, bVarArr)) {
                this.f4734a = androidx.core.graphics.h.f(bVarArr);
            } else {
                androidx.core.graphics.h.j(this.f4734a, bVarArr);
            }
        }

        public f(f fVar) {
            super();
            this.f4734a = null;
            this.f4736c = 0;
            this.f4735b = fVar.f4735b;
            this.f4737d = fVar.f4737d;
            this.f4734a = androidx.core.graphics.h.f(fVar.f4734a);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
        Drawable drawable = this.f4698b;
        if (drawable != null) {
            androidx.core.graphics.drawable.a.g(drawable, resources, xmlPullParser, attributeSet, theme);
            return;
        }
        h hVar = this.f4700e;
        hVar.f4756b = new C0063g();
        TypedArray k6 = j.k(resources, theme, attributeSet, androidx.vectordrawable.graphics.drawable.a.f4669a);
        i(k6, xmlPullParser, theme);
        k6.recycle();
        hVar.f4755a = getChangingConfigurations();
        hVar.f4765k = true;
        e(resources, xmlPullParser, attributeSet, theme);
        this.f4701f = j(this.f4701f, hVar.f4757c, hVar.f4758d);
    }

    g(h hVar) {
        this.f4704i = true;
        this.f4706k = new float[9];
        this.f4707l = new Matrix();
        this.f4708m = new Rect();
        this.f4700e = hVar;
        this.f4701f = j(this.f4701f, hVar.f4757c, hVar.f4758d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class c extends f {

        /* renamed from: e, reason: collision with root package name */
        private int[] f4709e;

        /* renamed from: f, reason: collision with root package name */
        androidx.core.content.res.d f4710f;

        /* renamed from: g, reason: collision with root package name */
        float f4711g;

        /* renamed from: h, reason: collision with root package name */
        androidx.core.content.res.d f4712h;

        /* renamed from: i, reason: collision with root package name */
        float f4713i;

        /* renamed from: j, reason: collision with root package name */
        float f4714j;

        /* renamed from: k, reason: collision with root package name */
        float f4715k;

        /* renamed from: l, reason: collision with root package name */
        float f4716l;

        /* renamed from: m, reason: collision with root package name */
        float f4717m;

        /* renamed from: n, reason: collision with root package name */
        Paint.Cap f4718n;

        /* renamed from: o, reason: collision with root package name */
        Paint.Join f4719o;

        /* renamed from: p, reason: collision with root package name */
        float f4720p;

        c() {
            this.f4711g = 0.0f;
            this.f4713i = 1.0f;
            this.f4714j = 1.0f;
            this.f4715k = 0.0f;
            this.f4716l = 1.0f;
            this.f4717m = 0.0f;
            this.f4718n = Paint.Cap.BUTT;
            this.f4719o = Paint.Join.MITER;
            this.f4720p = 4.0f;
        }

        private Paint.Cap e(int i6, Paint.Cap cap) {
            if (i6 != 0) {
                if (i6 != 1) {
                    if (i6 != 2) {
                        return cap;
                    }
                    return Paint.Cap.SQUARE;
                }
                return Paint.Cap.ROUND;
            }
            return Paint.Cap.BUTT;
        }

        private Paint.Join f(int i6, Paint.Join join) {
            if (i6 != 0) {
                if (i6 != 1) {
                    if (i6 != 2) {
                        return join;
                    }
                    return Paint.Join.BEVEL;
                }
                return Paint.Join.ROUND;
            }
            return Paint.Join.MITER;
        }

        private void h(TypedArray typedArray, XmlPullParser xmlPullParser, Resources.Theme theme) {
            this.f4709e = null;
            if (!j.j(xmlPullParser, "pathData")) {
                return;
            }
            String string = typedArray.getString(0);
            if (string != null) {
                this.f4735b = string;
            }
            String string2 = typedArray.getString(2);
            if (string2 != null) {
                this.f4734a = androidx.core.graphics.h.d(string2);
            }
            this.f4712h = j.e(typedArray, xmlPullParser, theme, "fillColor", 1, 0);
            this.f4714j = j.f(typedArray, xmlPullParser, "fillAlpha", 12, this.f4714j);
            this.f4718n = e(j.g(typedArray, xmlPullParser, "strokeLineCap", 8, -1), this.f4718n);
            this.f4719o = f(j.g(typedArray, xmlPullParser, "strokeLineJoin", 9, -1), this.f4719o);
            this.f4720p = j.f(typedArray, xmlPullParser, "strokeMiterLimit", 10, this.f4720p);
            this.f4710f = j.e(typedArray, xmlPullParser, theme, "strokeColor", 3, 0);
            this.f4713i = j.f(typedArray, xmlPullParser, "strokeAlpha", 11, this.f4713i);
            this.f4711g = j.f(typedArray, xmlPullParser, "strokeWidth", 4, this.f4711g);
            this.f4716l = j.f(typedArray, xmlPullParser, "trimPathEnd", 6, this.f4716l);
            this.f4717m = j.f(typedArray, xmlPullParser, "trimPathOffset", 7, this.f4717m);
            this.f4715k = j.f(typedArray, xmlPullParser, "trimPathStart", 5, this.f4715k);
            this.f4736c = j.g(typedArray, xmlPullParser, "fillType", 13, this.f4736c);
        }

        @Override // androidx.vectordrawable.graphics.drawable.g.e
        public boolean a() {
            if (!this.f4712h.i() && !this.f4710f.i()) {
                return false;
            }
            return true;
        }

        @Override // androidx.vectordrawable.graphics.drawable.g.e
        public boolean b(int[] iArr) {
            return this.f4710f.j(iArr) | this.f4712h.j(iArr);
        }

        public void g(Resources resources, AttributeSet attributeSet, Resources.Theme theme, XmlPullParser xmlPullParser) {
            TypedArray k6 = j.k(resources, theme, attributeSet, androidx.vectordrawable.graphics.drawable.a.f4671c);
            h(k6, xmlPullParser, theme);
            k6.recycle();
        }

        float getFillAlpha() {
            return this.f4714j;
        }

        @ColorInt
        int getFillColor() {
            return this.f4712h.e();
        }

        float getStrokeAlpha() {
            return this.f4713i;
        }

        @ColorInt
        int getStrokeColor() {
            return this.f4710f.e();
        }

        float getStrokeWidth() {
            return this.f4711g;
        }

        float getTrimPathEnd() {
            return this.f4716l;
        }

        float getTrimPathOffset() {
            return this.f4717m;
        }

        float getTrimPathStart() {
            return this.f4715k;
        }

        void setFillAlpha(float f6) {
            this.f4714j = f6;
        }

        void setFillColor(int i6) {
            this.f4712h.k(i6);
        }

        void setStrokeAlpha(float f6) {
            this.f4713i = f6;
        }

        void setStrokeColor(int i6) {
            this.f4710f.k(i6);
        }

        void setStrokeWidth(float f6) {
            this.f4711g = f6;
        }

        void setTrimPathEnd(float f6) {
            this.f4716l = f6;
        }

        void setTrimPathOffset(float f6) {
            this.f4717m = f6;
        }

        void setTrimPathStart(float f6) {
            this.f4715k = f6;
        }

        c(c cVar) {
            super(cVar);
            this.f4711g = 0.0f;
            this.f4713i = 1.0f;
            this.f4714j = 1.0f;
            this.f4715k = 0.0f;
            this.f4716l = 1.0f;
            this.f4717m = 0.0f;
            this.f4718n = Paint.Cap.BUTT;
            this.f4719o = Paint.Join.MITER;
            this.f4720p = 4.0f;
            this.f4709e = cVar.f4709e;
            this.f4710f = cVar.f4710f;
            this.f4711g = cVar.f4711g;
            this.f4713i = cVar.f4713i;
            this.f4712h = cVar.f4712h;
            this.f4736c = cVar.f4736c;
            this.f4714j = cVar.f4714j;
            this.f4715k = cVar.f4715k;
            this.f4716l = cVar.f4716l;
            this.f4717m = cVar.f4717m;
            this.f4718n = cVar.f4718n;
            this.f4719o = cVar.f4719o;
            this.f4720p = cVar.f4720p;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* renamed from: androidx.vectordrawable.graphics.drawable.g$g, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0063g {

        /* renamed from: q, reason: collision with root package name */
        private static final Matrix f4738q = new Matrix();

        /* renamed from: a, reason: collision with root package name */
        private final Path f4739a;

        /* renamed from: b, reason: collision with root package name */
        private final Path f4740b;

        /* renamed from: c, reason: collision with root package name */
        private final Matrix f4741c;

        /* renamed from: d, reason: collision with root package name */
        Paint f4742d;

        /* renamed from: e, reason: collision with root package name */
        Paint f4743e;

        /* renamed from: f, reason: collision with root package name */
        private PathMeasure f4744f;

        /* renamed from: g, reason: collision with root package name */
        private int f4745g;

        /* renamed from: h, reason: collision with root package name */
        final d f4746h;

        /* renamed from: i, reason: collision with root package name */
        float f4747i;

        /* renamed from: j, reason: collision with root package name */
        float f4748j;

        /* renamed from: k, reason: collision with root package name */
        float f4749k;

        /* renamed from: l, reason: collision with root package name */
        float f4750l;

        /* renamed from: m, reason: collision with root package name */
        int f4751m;

        /* renamed from: n, reason: collision with root package name */
        String f4752n;

        /* renamed from: o, reason: collision with root package name */
        Boolean f4753o;

        /* renamed from: p, reason: collision with root package name */
        final k.a f4754p;

        public C0063g() {
            this.f4741c = new Matrix();
            this.f4747i = 0.0f;
            this.f4748j = 0.0f;
            this.f4749k = 0.0f;
            this.f4750l = 0.0f;
            this.f4751m = 255;
            this.f4752n = null;
            this.f4753o = null;
            this.f4754p = new k.a();
            this.f4746h = new d();
            this.f4739a = new Path();
            this.f4740b = new Path();
        }

        private static float a(float f6, float f7, float f8, float f9) {
            return (f6 * f9) - (f7 * f8);
        }

        private void c(d dVar, Matrix matrix, Canvas canvas, int i6, int i7, ColorFilter colorFilter) {
            d dVar2 = dVar;
            dVar2.f4721a.set(matrix);
            dVar2.f4721a.preConcat(dVar2.f4730j);
            canvas.save();
            int i8 = 0;
            while (i8 < dVar2.f4722b.size()) {
                e eVar = (e) dVar2.f4722b.get(i8);
                if (eVar instanceof d) {
                    c((d) eVar, dVar2.f4721a, canvas, i6, i7, colorFilter);
                } else if (eVar instanceof f) {
                    d(dVar2, (f) eVar, canvas, i6, i7, colorFilter);
                }
                i8++;
                dVar2 = dVar;
            }
            canvas.restore();
        }

        private void d(d dVar, f fVar, Canvas canvas, int i6, int i7, ColorFilter colorFilter) {
            Path.FillType fillType;
            Path.FillType fillType2;
            float f6 = i6 / this.f4749k;
            float f7 = i7 / this.f4750l;
            float min = Math.min(f6, f7);
            Matrix matrix = dVar.f4721a;
            this.f4741c.set(matrix);
            this.f4741c.postScale(f6, f7);
            float e6 = e(matrix);
            if (e6 != 0.0f) {
                fVar.d(this.f4739a);
                Path path = this.f4739a;
                this.f4740b.reset();
                if (fVar.c()) {
                    Path path2 = this.f4740b;
                    if (fVar.f4736c == 0) {
                        fillType2 = Path.FillType.WINDING;
                    } else {
                        fillType2 = Path.FillType.EVEN_ODD;
                    }
                    path2.setFillType(fillType2);
                    this.f4740b.addPath(path, this.f4741c);
                    canvas.clipPath(this.f4740b);
                    return;
                }
                c cVar = (c) fVar;
                float f8 = cVar.f4715k;
                if (f8 != 0.0f || cVar.f4716l != 1.0f) {
                    float f9 = cVar.f4717m;
                    float f10 = (f8 + f9) % 1.0f;
                    float f11 = (cVar.f4716l + f9) % 1.0f;
                    if (this.f4744f == null) {
                        this.f4744f = new PathMeasure();
                    }
                    this.f4744f.setPath(this.f4739a, false);
                    float length = this.f4744f.getLength();
                    float f12 = f10 * length;
                    float f13 = f11 * length;
                    path.reset();
                    if (f12 > f13) {
                        this.f4744f.getSegment(f12, length, path, true);
                        this.f4744f.getSegment(0.0f, f13, path, true);
                    } else {
                        this.f4744f.getSegment(f12, f13, path, true);
                    }
                    path.rLineTo(0.0f, 0.0f);
                }
                this.f4740b.addPath(path, this.f4741c);
                if (cVar.f4712h.l()) {
                    androidx.core.content.res.d dVar2 = cVar.f4712h;
                    if (this.f4743e == null) {
                        Paint paint = new Paint(1);
                        this.f4743e = paint;
                        paint.setStyle(Paint.Style.FILL);
                    }
                    Paint paint2 = this.f4743e;
                    if (dVar2.h()) {
                        Shader f14 = dVar2.f();
                        f14.setLocalMatrix(this.f4741c);
                        paint2.setShader(f14);
                        paint2.setAlpha(Math.round(cVar.f4714j * 255.0f));
                    } else {
                        paint2.setShader(null);
                        paint2.setAlpha(255);
                        paint2.setColor(g.a(dVar2.e(), cVar.f4714j));
                    }
                    paint2.setColorFilter(colorFilter);
                    Path path3 = this.f4740b;
                    if (cVar.f4736c == 0) {
                        fillType = Path.FillType.WINDING;
                    } else {
                        fillType = Path.FillType.EVEN_ODD;
                    }
                    path3.setFillType(fillType);
                    canvas.drawPath(this.f4740b, paint2);
                }
                if (cVar.f4710f.l()) {
                    androidx.core.content.res.d dVar3 = cVar.f4710f;
                    if (this.f4742d == null) {
                        Paint paint3 = new Paint(1);
                        this.f4742d = paint3;
                        paint3.setStyle(Paint.Style.STROKE);
                    }
                    Paint paint4 = this.f4742d;
                    Paint.Join join = cVar.f4719o;
                    if (join != null) {
                        paint4.setStrokeJoin(join);
                    }
                    Paint.Cap cap = cVar.f4718n;
                    if (cap != null) {
                        paint4.setStrokeCap(cap);
                    }
                    paint4.setStrokeMiter(cVar.f4720p);
                    if (dVar3.h()) {
                        Shader f15 = dVar3.f();
                        f15.setLocalMatrix(this.f4741c);
                        paint4.setShader(f15);
                        paint4.setAlpha(Math.round(cVar.f4713i * 255.0f));
                    } else {
                        paint4.setShader(null);
                        paint4.setAlpha(255);
                        paint4.setColor(g.a(dVar3.e(), cVar.f4713i));
                    }
                    paint4.setColorFilter(colorFilter);
                    paint4.setStrokeWidth(cVar.f4711g * min * e6);
                    canvas.drawPath(this.f4740b, paint4);
                }
            }
        }

        private float e(Matrix matrix) {
            float[] fArr = {0.0f, 1.0f, 1.0f, 0.0f};
            matrix.mapVectors(fArr);
            float hypot = (float) Math.hypot(fArr[0], fArr[1]);
            float hypot2 = (float) Math.hypot(fArr[2], fArr[3]);
            float a7 = a(fArr[0], fArr[1], fArr[2], fArr[3]);
            float max = Math.max(hypot, hypot2);
            if (max <= 0.0f) {
                return 0.0f;
            }
            return Math.abs(a7) / max;
        }

        public void b(Canvas canvas, int i6, int i7, ColorFilter colorFilter) {
            c(this.f4746h, f4738q, canvas, i6, i7, colorFilter);
        }

        public boolean f() {
            if (this.f4753o == null) {
                this.f4753o = Boolean.valueOf(this.f4746h.a());
            }
            return this.f4753o.booleanValue();
        }

        public boolean g(int[] iArr) {
            return this.f4746h.b(iArr);
        }

        public float getAlpha() {
            return getRootAlpha() / 255.0f;
        }

        public int getRootAlpha() {
            return this.f4751m;
        }

        public void setAlpha(float f6) {
            setRootAlpha((int) (f6 * 255.0f));
        }

        public void setRootAlpha(int i6) {
            this.f4751m = i6;
        }

        public C0063g(C0063g c0063g) {
            this.f4741c = new Matrix();
            this.f4747i = 0.0f;
            this.f4748j = 0.0f;
            this.f4749k = 0.0f;
            this.f4750l = 0.0f;
            this.f4751m = 255;
            this.f4752n = null;
            this.f4753o = null;
            k.a aVar = new k.a();
            this.f4754p = aVar;
            this.f4746h = new d(c0063g.f4746h, aVar);
            this.f4739a = new Path(c0063g.f4739a);
            this.f4740b = new Path(c0063g.f4740b);
            this.f4747i = c0063g.f4747i;
            this.f4748j = c0063g.f4748j;
            this.f4749k = c0063g.f4749k;
            this.f4750l = c0063g.f4750l;
            this.f4745g = c0063g.f4745g;
            this.f4751m = c0063g.f4751m;
            this.f4752n = c0063g.f4752n;
            String str = c0063g.f4752n;
            if (str != null) {
                aVar.put(str, this);
            }
            this.f4753o = c0063g.f4753o;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class d extends e {

        /* renamed from: a, reason: collision with root package name */
        final Matrix f4721a;

        /* renamed from: b, reason: collision with root package name */
        final ArrayList f4722b;

        /* renamed from: c, reason: collision with root package name */
        float f4723c;

        /* renamed from: d, reason: collision with root package name */
        private float f4724d;

        /* renamed from: e, reason: collision with root package name */
        private float f4725e;

        /* renamed from: f, reason: collision with root package name */
        private float f4726f;

        /* renamed from: g, reason: collision with root package name */
        private float f4727g;

        /* renamed from: h, reason: collision with root package name */
        private float f4728h;

        /* renamed from: i, reason: collision with root package name */
        private float f4729i;

        /* renamed from: j, reason: collision with root package name */
        final Matrix f4730j;

        /* renamed from: k, reason: collision with root package name */
        int f4731k;

        /* renamed from: l, reason: collision with root package name */
        private int[] f4732l;

        /* renamed from: m, reason: collision with root package name */
        private String f4733m;

        public d(d dVar, k.a aVar) {
            super();
            f bVar;
            this.f4721a = new Matrix();
            this.f4722b = new ArrayList();
            this.f4723c = 0.0f;
            this.f4724d = 0.0f;
            this.f4725e = 0.0f;
            this.f4726f = 1.0f;
            this.f4727g = 1.0f;
            this.f4728h = 0.0f;
            this.f4729i = 0.0f;
            Matrix matrix = new Matrix();
            this.f4730j = matrix;
            this.f4733m = null;
            this.f4723c = dVar.f4723c;
            this.f4724d = dVar.f4724d;
            this.f4725e = dVar.f4725e;
            this.f4726f = dVar.f4726f;
            this.f4727g = dVar.f4727g;
            this.f4728h = dVar.f4728h;
            this.f4729i = dVar.f4729i;
            this.f4732l = dVar.f4732l;
            String str = dVar.f4733m;
            this.f4733m = str;
            this.f4731k = dVar.f4731k;
            if (str != null) {
                aVar.put(str, this);
            }
            matrix.set(dVar.f4730j);
            ArrayList arrayList = dVar.f4722b;
            for (int i6 = 0; i6 < arrayList.size(); i6++) {
                Object obj = arrayList.get(i6);
                if (obj instanceof d) {
                    this.f4722b.add(new d((d) obj, aVar));
                } else {
                    if (obj instanceof c) {
                        bVar = new c((c) obj);
                    } else if (obj instanceof b) {
                        bVar = new b((b) obj);
                    } else {
                        throw new IllegalStateException("Unknown object in the tree!");
                    }
                    this.f4722b.add(bVar);
                    Object obj2 = bVar.f4735b;
                    if (obj2 != null) {
                        aVar.put(obj2, bVar);
                    }
                }
            }
        }

        private void d() {
            this.f4730j.reset();
            this.f4730j.postTranslate(-this.f4724d, -this.f4725e);
            this.f4730j.postScale(this.f4726f, this.f4727g);
            this.f4730j.postRotate(this.f4723c, 0.0f, 0.0f);
            this.f4730j.postTranslate(this.f4728h + this.f4724d, this.f4729i + this.f4725e);
        }

        private void e(TypedArray typedArray, XmlPullParser xmlPullParser) {
            this.f4732l = null;
            this.f4723c = j.f(typedArray, xmlPullParser, "rotation", 5, this.f4723c);
            this.f4724d = typedArray.getFloat(1, this.f4724d);
            this.f4725e = typedArray.getFloat(2, this.f4725e);
            this.f4726f = j.f(typedArray, xmlPullParser, "scaleX", 3, this.f4726f);
            this.f4727g = j.f(typedArray, xmlPullParser, "scaleY", 4, this.f4727g);
            this.f4728h = j.f(typedArray, xmlPullParser, "translateX", 6, this.f4728h);
            this.f4729i = j.f(typedArray, xmlPullParser, "translateY", 7, this.f4729i);
            String string = typedArray.getString(0);
            if (string != null) {
                this.f4733m = string;
            }
            d();
        }

        @Override // androidx.vectordrawable.graphics.drawable.g.e
        public boolean a() {
            for (int i6 = 0; i6 < this.f4722b.size(); i6++) {
                if (((e) this.f4722b.get(i6)).a()) {
                    return true;
                }
            }
            return false;
        }

        @Override // androidx.vectordrawable.graphics.drawable.g.e
        public boolean b(int[] iArr) {
            boolean z6 = false;
            for (int i6 = 0; i6 < this.f4722b.size(); i6++) {
                z6 |= ((e) this.f4722b.get(i6)).b(iArr);
            }
            return z6;
        }

        public void c(Resources resources, AttributeSet attributeSet, Resources.Theme theme, XmlPullParser xmlPullParser) {
            TypedArray k6 = j.k(resources, theme, attributeSet, androidx.vectordrawable.graphics.drawable.a.f4670b);
            e(k6, xmlPullParser);
            k6.recycle();
        }

        public String getGroupName() {
            return this.f4733m;
        }

        public Matrix getLocalMatrix() {
            return this.f4730j;
        }

        public float getPivotX() {
            return this.f4724d;
        }

        public float getPivotY() {
            return this.f4725e;
        }

        public float getRotation() {
            return this.f4723c;
        }

        public float getScaleX() {
            return this.f4726f;
        }

        public float getScaleY() {
            return this.f4727g;
        }

        public float getTranslateX() {
            return this.f4728h;
        }

        public float getTranslateY() {
            return this.f4729i;
        }

        public void setPivotX(float f6) {
            if (f6 != this.f4724d) {
                this.f4724d = f6;
                d();
            }
        }

        public void setPivotY(float f6) {
            if (f6 != this.f4725e) {
                this.f4725e = f6;
                d();
            }
        }

        public void setRotation(float f6) {
            if (f6 != this.f4723c) {
                this.f4723c = f6;
                d();
            }
        }

        public void setScaleX(float f6) {
            if (f6 != this.f4726f) {
                this.f4726f = f6;
                d();
            }
        }

        public void setScaleY(float f6) {
            if (f6 != this.f4727g) {
                this.f4727g = f6;
                d();
            }
        }

        public void setTranslateX(float f6) {
            if (f6 != this.f4728h) {
                this.f4728h = f6;
                d();
            }
        }

        public void setTranslateY(float f6) {
            if (f6 != this.f4729i) {
                this.f4729i = f6;
                d();
            }
        }

        public d() {
            super();
            this.f4721a = new Matrix();
            this.f4722b = new ArrayList();
            this.f4723c = 0.0f;
            this.f4724d = 0.0f;
            this.f4725e = 0.0f;
            this.f4726f = 1.0f;
            this.f4727g = 1.0f;
            this.f4728h = 0.0f;
            this.f4729i = 0.0f;
            this.f4730j = new Matrix();
            this.f4733m = null;
        }
    }
}
