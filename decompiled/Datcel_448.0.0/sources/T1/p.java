package T1;

import a.AbstractC0345a;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import java.util.ArrayDeque;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import x.C1427e;

/* loaded from: classes.dex */
public final class p extends g {

    /* renamed from: w, reason: collision with root package name */
    public static final PorterDuff.Mode f6499w = PorterDuff.Mode.SRC_IN;

    /* renamed from: b, reason: collision with root package name */
    public n f6500b;

    /* renamed from: c, reason: collision with root package name */
    public PorterDuffColorFilter f6501c;

    /* renamed from: d, reason: collision with root package name */
    public ColorFilter f6502d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f6503e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f6504f;

    /* renamed from: t, reason: collision with root package name */
    public final float[] f6505t;

    /* renamed from: u, reason: collision with root package name */
    public final Matrix f6506u;

    /* renamed from: v, reason: collision with root package name */
    public final Rect f6507v;

    public p() {
        this.f6504f = true;
        this.f6505t = new float[9];
        this.f6506u = new Matrix();
        this.f6507v = new Rect();
        n nVar = new n();
        nVar.f6489c = null;
        nVar.f6490d = f6499w;
        nVar.f6488b = new m();
        this.f6500b = nVar;
    }

    public final PorterDuffColorFilter a(ColorStateList colorStateList, PorterDuff.Mode mode) {
        if (colorStateList == null || mode == null) {
            return null;
        }
        return new PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), mode);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean canApplyTheme() {
        Drawable drawable = this.f6449a;
        if (drawable == null) {
            return false;
        }
        drawable.canApplyTheme();
        return false;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Paint paint;
        Drawable drawable = this.f6449a;
        if (drawable != null) {
            drawable.draw(canvas);
            return;
        }
        Rect rect = this.f6507v;
        copyBounds(rect);
        if (rect.width() <= 0 || rect.height() <= 0) {
            return;
        }
        ColorFilter colorFilter = this.f6502d;
        if (colorFilter == null) {
            colorFilter = this.f6501c;
        }
        Matrix matrix = this.f6506u;
        canvas.getMatrix(matrix);
        float[] fArr = this.f6505t;
        matrix.getValues(fArr);
        float abs = Math.abs(fArr[0]);
        float abs2 = Math.abs(fArr[4]);
        float abs3 = Math.abs(fArr[1]);
        float abs4 = Math.abs(fArr[3]);
        if (abs3 != 0.0f || abs4 != 0.0f) {
            abs = 1.0f;
            abs2 = 1.0f;
        }
        int width = (int) (rect.width() * abs);
        int min = Math.min(2048, width);
        int min2 = Math.min(2048, (int) (rect.height() * abs2));
        if (min <= 0 || min2 <= 0) {
            return;
        }
        int save = canvas.save();
        canvas.translate(rect.left, rect.top);
        if (isAutoMirrored() && getLayoutDirection() == 1) {
            canvas.translate(rect.width(), 0.0f);
            canvas.scale(-1.0f, 1.0f);
        }
        rect.offsetTo(0, 0);
        n nVar = this.f6500b;
        Bitmap bitmap = nVar.f6492f;
        if (bitmap == null || min != bitmap.getWidth() || min2 != nVar.f6492f.getHeight()) {
            nVar.f6492f = Bitmap.createBitmap(min, min2, Bitmap.Config.ARGB_8888);
            nVar.f6497k = true;
        }
        if (this.f6504f) {
            n nVar2 = this.f6500b;
            if (nVar2.f6497k || nVar2.f6493g != nVar2.f6489c || nVar2.f6494h != nVar2.f6490d || nVar2.f6496j != nVar2.f6491e || nVar2.f6495i != nVar2.f6488b.getRootAlpha()) {
                n nVar3 = this.f6500b;
                nVar3.f6492f.eraseColor(0);
                Canvas canvas2 = new Canvas(nVar3.f6492f);
                m mVar = nVar3.f6488b;
                mVar.a(mVar.f6480g, m.f6473p, canvas2, min, min2);
                n nVar4 = this.f6500b;
                nVar4.f6493g = nVar4.f6489c;
                nVar4.f6494h = nVar4.f6490d;
                nVar4.f6495i = nVar4.f6488b.getRootAlpha();
                nVar4.f6496j = nVar4.f6491e;
                nVar4.f6497k = false;
            }
        } else {
            n nVar5 = this.f6500b;
            nVar5.f6492f.eraseColor(0);
            Canvas canvas3 = new Canvas(nVar5.f6492f);
            m mVar2 = nVar5.f6488b;
            mVar2.a(mVar2.f6480g, m.f6473p, canvas3, min, min2);
        }
        n nVar6 = this.f6500b;
        if (nVar6.f6488b.getRootAlpha() >= 255 && colorFilter == null) {
            paint = null;
        } else {
            if (nVar6.l == null) {
                Paint paint2 = new Paint();
                nVar6.l = paint2;
                paint2.setFilterBitmap(true);
            }
            nVar6.l.setAlpha(nVar6.f6488b.getRootAlpha());
            nVar6.l.setColorFilter(colorFilter);
            paint = nVar6.l;
        }
        canvas.drawBitmap(nVar6.f6492f, (Rect) null, rect, paint);
        canvas.restoreToCount(save);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        Drawable drawable = this.f6449a;
        return drawable != null ? drawable.getAlpha() : this.f6500b.f6488b.getRootAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getChangingConfigurations() {
        Drawable drawable = this.f6449a;
        return drawable != null ? drawable.getChangingConfigurations() : super.getChangingConfigurations() | this.f6500b.getChangingConfigurations();
    }

    @Override // android.graphics.drawable.Drawable
    public final ColorFilter getColorFilter() {
        Drawable drawable = this.f6449a;
        return drawable != null ? drawable.getColorFilter() : this.f6502d;
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        if (this.f6449a != null) {
            return new o(this.f6449a.getConstantState());
        }
        this.f6500b.f6487a = getChangingConfigurations();
        return this.f6500b;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        Drawable drawable = this.f6449a;
        return drawable != null ? drawable.getIntrinsicHeight() : (int) this.f6500b.f6488b.f6482i;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        Drawable drawable = this.f6449a;
        return drawable != null ? drawable.getIntrinsicWidth() : (int) this.f6500b.f6488b.f6481h;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        Drawable drawable = this.f6449a;
        if (drawable != null) {
            return drawable.getOpacity();
        }
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet) {
        Drawable drawable = this.f6449a;
        if (drawable != null) {
            drawable.inflate(resources, xmlPullParser, attributeSet);
        } else {
            inflate(resources, xmlPullParser, attributeSet, null);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void invalidateSelf() {
        Drawable drawable = this.f6449a;
        if (drawable != null) {
            drawable.invalidateSelf();
        } else {
            super.invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isAutoMirrored() {
        Drawable drawable = this.f6449a;
        return drawable != null ? drawable.isAutoMirrored() : this.f6500b.f6491e;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
        Drawable drawable = this.f6449a;
        if (drawable != null) {
            return drawable.isStateful();
        }
        if (super.isStateful()) {
            return true;
        }
        n nVar = this.f6500b;
        if (nVar == null) {
            return false;
        }
        m mVar = nVar.f6488b;
        if (mVar.f6485n == null) {
            mVar.f6485n = Boolean.valueOf(mVar.f6480g.a());
        }
        if (mVar.f6485n.booleanValue()) {
            return true;
        }
        ColorStateList colorStateList = this.f6500b.f6489c;
        return colorStateList != null && colorStateList.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable mutate() {
        Drawable drawable = this.f6449a;
        if (drawable != null) {
            drawable.mutate();
            return this;
        }
        if (!this.f6503e && super.mutate() == this) {
            n nVar = this.f6500b;
            n nVar2 = new n();
            nVar2.f6489c = null;
            nVar2.f6490d = f6499w;
            if (nVar != null) {
                nVar2.f6487a = nVar.f6487a;
                m mVar = new m(nVar.f6488b);
                nVar2.f6488b = mVar;
                if (nVar.f6488b.f6478e != null) {
                    mVar.f6478e = new Paint(nVar.f6488b.f6478e);
                }
                if (nVar.f6488b.f6477d != null) {
                    nVar2.f6488b.f6477d = new Paint(nVar.f6488b.f6477d);
                }
                nVar2.f6489c = nVar.f6489c;
                nVar2.f6490d = nVar.f6490d;
                nVar2.f6491e = nVar.f6491e;
            }
            this.f6500b = nVar2;
            this.f6503e = true;
        }
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        Drawable drawable = this.f6449a;
        if (drawable != null) {
            drawable.setBounds(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onStateChange(int[] iArr) {
        boolean z8;
        PorterDuff.Mode mode;
        Drawable drawable = this.f6449a;
        if (drawable != null) {
            return drawable.setState(iArr);
        }
        n nVar = this.f6500b;
        ColorStateList colorStateList = nVar.f6489c;
        if (colorStateList == null || (mode = nVar.f6490d) == null) {
            z8 = false;
        } else {
            this.f6501c = a(colorStateList, mode);
            invalidateSelf();
            z8 = true;
        }
        m mVar = nVar.f6488b;
        if (mVar.f6485n == null) {
            mVar.f6485n = Boolean.valueOf(mVar.f6480g.a());
        }
        if (mVar.f6485n.booleanValue()) {
            boolean b9 = nVar.f6488b.f6480g.b(iArr);
            nVar.f6497k |= b9;
            if (b9) {
                invalidateSelf();
                return true;
            }
        }
        return z8;
    }

    @Override // android.graphics.drawable.Drawable
    public final void scheduleSelf(Runnable runnable, long j9) {
        Drawable drawable = this.f6449a;
        if (drawable != null) {
            drawable.scheduleSelf(runnable, j9);
        } else {
            super.scheduleSelf(runnable, j9);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i9) {
        Drawable drawable = this.f6449a;
        if (drawable != null) {
            drawable.setAlpha(i9);
        } else if (this.f6500b.f6488b.getRootAlpha() != i9) {
            this.f6500b.f6488b.setRootAlpha(i9);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAutoMirrored(boolean z8) {
        Drawable drawable = this.f6449a;
        if (drawable != null) {
            drawable.setAutoMirrored(z8);
        } else {
            this.f6500b.f6491e = z8;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        Drawable drawable = this.f6449a;
        if (drawable != null) {
            drawable.setColorFilter(colorFilter);
        } else {
            this.f6502d = colorFilter;
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTint(int i9) {
        Drawable drawable = this.f6449a;
        if (drawable != null) {
            AbstractC0345a.r(drawable, i9);
        } else {
            setTintList(ColorStateList.valueOf(i9));
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintList(ColorStateList colorStateList) {
        Drawable drawable = this.f6449a;
        if (drawable != null) {
            drawable.setTintList(colorStateList);
            return;
        }
        n nVar = this.f6500b;
        if (nVar.f6489c != colorStateList) {
            nVar.f6489c = colorStateList;
            this.f6501c = a(colorStateList, nVar.f6490d);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintMode(PorterDuff.Mode mode) {
        Drawable drawable = this.f6449a;
        if (drawable != null) {
            drawable.setTintMode(mode);
            return;
        }
        n nVar = this.f6500b;
        if (nVar.f6490d != mode) {
            nVar.f6490d = mode;
            this.f6501c = a(nVar.f6489c, mode);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean setVisible(boolean z8, boolean z9) {
        Drawable drawable = this.f6449a;
        return drawable != null ? drawable.setVisible(z8, z9) : super.setVisible(z8, z9);
    }

    @Override // android.graphics.drawable.Drawable
    public final void unscheduleSelf(Runnable runnable) {
        Drawable drawable = this.f6449a;
        if (drawable != null) {
            drawable.unscheduleSelf(runnable);
        } else {
            super.unscheduleSelf(runnable);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
        m mVar;
        int i9;
        boolean z8;
        char c3;
        int i10;
        Paint.Cap cap;
        Paint.Join join;
        Drawable drawable = this.f6449a;
        if (drawable != null) {
            drawable.inflate(resources, xmlPullParser, attributeSet, theme);
            return;
        }
        n nVar = this.f6500b;
        nVar.f6488b = new m();
        TypedArray g2 = K.b.g(resources, theme, attributeSet, a.f6431a);
        n nVar2 = this.f6500b;
        m mVar2 = nVar2.f6488b;
        int i11 = !K.b.d(xmlPullParser, "tintMode") ? -1 : g2.getInt(6, -1);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        if (i11 == 3) {
            mode = PorterDuff.Mode.SRC_OVER;
        } else if (i11 != 5) {
            if (i11 != 9) {
                switch (i11) {
                    case 14:
                        mode = PorterDuff.Mode.MULTIPLY;
                        break;
                    case 15:
                        mode = PorterDuff.Mode.SCREEN;
                        break;
                    case 16:
                        mode = PorterDuff.Mode.ADD;
                        break;
                }
            } else {
                mode = PorterDuff.Mode.SRC_ATOP;
            }
        }
        nVar2.f6490d = mode;
        int i12 = 1;
        ColorStateList colorStateList = null;
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "tint") != null) {
            TypedValue typedValue = new TypedValue();
            g2.getValue(1, typedValue);
            int i13 = typedValue.type;
            if (i13 == 2) {
                throw new UnsupportedOperationException("Failed to resolve attribute at index 1: " + typedValue);
            }
            if (i13 >= 28 && i13 <= 31) {
                colorStateList = ColorStateList.valueOf(typedValue.data);
            } else {
                Resources resources2 = g2.getResources();
                int resourceId = g2.getResourceId(1, 0);
                ThreadLocal threadLocal = K.c.f3995a;
                try {
                    colorStateList = K.c.a(resources2, resources2.getXml(resourceId), theme);
                } catch (Exception e9) {
                    Log.e("CSLCompat", "Failed to inflate ColorStateList.", e9);
                }
            }
        }
        ColorStateList colorStateList2 = colorStateList;
        if (colorStateList2 != null) {
            nVar2.f6489c = colorStateList2;
        }
        boolean z9 = nVar2.f6491e;
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "autoMirrored") != null) {
            z9 = g2.getBoolean(5, z9);
        }
        nVar2.f6491e = z9;
        float f9 = mVar2.f6483j;
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "viewportWidth") != null) {
            f9 = g2.getFloat(7, f9);
        }
        mVar2.f6483j = f9;
        float f10 = mVar2.f6484k;
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "viewportHeight") != null) {
            f10 = g2.getFloat(8, f10);
        }
        mVar2.f6484k = f10;
        boolean z10 = false;
        if (mVar2.f6483j <= 0.0f) {
            throw new XmlPullParserException(g2.getPositionDescription() + "<vector> tag requires viewportWidth > 0");
        }
        if (f10 > 0.0f) {
            mVar2.f6481h = g2.getDimension(3, mVar2.f6481h);
            float dimension = g2.getDimension(2, mVar2.f6482i);
            mVar2.f6482i = dimension;
            if (mVar2.f6481h <= 0.0f) {
                throw new XmlPullParserException(g2.getPositionDescription() + "<vector> tag requires width > 0");
            }
            if (dimension > 0.0f) {
                float alpha = mVar2.getAlpha();
                if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "alpha") != null) {
                    alpha = g2.getFloat(4, alpha);
                }
                mVar2.setAlpha(alpha);
                String string = g2.getString(0);
                if (string != null) {
                    mVar2.m = string;
                    mVar2.f6486o.put(string, mVar2);
                }
                g2.recycle();
                nVar.f6487a = getChangingConfigurations();
                nVar.f6497k = true;
                n nVar3 = this.f6500b;
                m mVar3 = nVar3.f6488b;
                ArrayDeque arrayDeque = new ArrayDeque();
                arrayDeque.push(mVar3.f6480g);
                int eventType = xmlPullParser.getEventType();
                int depth = xmlPullParser.getDepth() + 1;
                boolean z11 = true;
                while (eventType != i12 && (xmlPullParser.getDepth() >= depth || eventType != 3)) {
                    if (eventType == 2) {
                        String name = xmlPullParser.getName();
                        j jVar = (j) arrayDeque.peek();
                        boolean equals = "path".equals(name);
                        i9 = depth;
                        C1427e c1427e = mVar3.f6486o;
                        if (equals) {
                            i iVar = new i();
                            iVar.f6451e = 0.0f;
                            iVar.f6453g = 1.0f;
                            iVar.f6454h = 1.0f;
                            mVar = mVar3;
                            iVar.f6455i = 0.0f;
                            iVar.f6456j = 1.0f;
                            iVar.f6457k = 0.0f;
                            Paint.Cap cap2 = Paint.Cap.BUTT;
                            iVar.l = cap2;
                            Paint.Join join2 = Paint.Join.MITER;
                            iVar.m = join2;
                            iVar.f6458n = 4.0f;
                            TypedArray g9 = K.b.g(resources, theme, attributeSet, a.f6433c);
                            if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "pathData") != null) {
                                String string2 = g9.getString(0);
                                if (string2 != null) {
                                    iVar.f6471b = string2;
                                }
                                String string3 = g9.getString(2);
                                if (string3 != null) {
                                    iVar.f6470a = s8.k.e(string3);
                                }
                                iVar.f6452f = K.b.c(g9, xmlPullParser, theme, "fillColor", 1);
                                float f11 = iVar.f6454h;
                                if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "fillAlpha") != null) {
                                    f11 = g9.getFloat(12, f11);
                                }
                                iVar.f6454h = f11;
                                int i14 = xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeLineCap") != null ? g9.getInt(8, -1) : -1;
                                Paint.Cap cap3 = iVar.l;
                                if (i14 == 0) {
                                    cap = cap2;
                                } else if (i14 != 1) {
                                    cap = i14 != 2 ? cap3 : Paint.Cap.SQUARE;
                                } else {
                                    cap = Paint.Cap.ROUND;
                                }
                                iVar.l = cap;
                                int i15 = xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeLineJoin") != null ? g9.getInt(9, -1) : -1;
                                Paint.Join join3 = iVar.m;
                                if (i15 == 0) {
                                    join = join2;
                                } else if (i15 != 1) {
                                    join = i15 != 2 ? join3 : Paint.Join.BEVEL;
                                } else {
                                    join = Paint.Join.ROUND;
                                }
                                iVar.m = join;
                                float f12 = iVar.f6458n;
                                if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeMiterLimit") != null) {
                                    f12 = g9.getFloat(10, f12);
                                }
                                iVar.f6458n = f12;
                                iVar.f6450d = K.b.c(g9, xmlPullParser, theme, "strokeColor", 3);
                                float f13 = iVar.f6453g;
                                if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeAlpha") != null) {
                                    f13 = g9.getFloat(11, f13);
                                }
                                iVar.f6453g = f13;
                                float f14 = iVar.f6451e;
                                if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeWidth") != null) {
                                    f14 = g9.getFloat(4, f14);
                                }
                                iVar.f6451e = f14;
                                float f15 = iVar.f6456j;
                                if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "trimPathEnd") != null) {
                                    f15 = g9.getFloat(6, f15);
                                }
                                iVar.f6456j = f15;
                                float f16 = iVar.f6457k;
                                if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "trimPathOffset") != null) {
                                    f16 = g9.getFloat(7, f16);
                                }
                                iVar.f6457k = f16;
                                float f17 = iVar.f6455i;
                                if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "trimPathStart") != null) {
                                    f17 = g9.getFloat(5, f17);
                                }
                                iVar.f6455i = f17;
                                int i16 = iVar.f6472c;
                                if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "fillType") != null) {
                                    i16 = g9.getInt(13, i16);
                                }
                                iVar.f6472c = i16;
                            }
                            g9.recycle();
                            jVar.f6460b.add(iVar);
                            if (iVar.getPathName() != null) {
                                c1427e.put(iVar.getPathName(), iVar);
                            }
                            nVar3.f6487a = nVar3.f6487a;
                            z11 = false;
                            c3 = '\b';
                            z8 = false;
                        } else {
                            mVar = mVar3;
                            c3 = '\b';
                            z8 = false;
                            if ("clip-path".equals(name)) {
                                h hVar = new h();
                                if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "pathData") != null) {
                                    TypedArray g10 = K.b.g(resources, theme, attributeSet, a.f6434d);
                                    String string4 = g10.getString(0);
                                    if (string4 != null) {
                                        hVar.f6471b = string4;
                                    }
                                    String string5 = g10.getString(1);
                                    if (string5 != null) {
                                        hVar.f6470a = s8.k.e(string5);
                                    }
                                    hVar.f6472c = !K.b.d(xmlPullParser, "fillType") ? 0 : g10.getInt(2, 0);
                                    g10.recycle();
                                }
                                jVar.f6460b.add(hVar);
                                if (hVar.getPathName() != null) {
                                    c1427e.put(hVar.getPathName(), hVar);
                                }
                                nVar3.f6487a = nVar3.f6487a;
                            } else if ("group".equals(name)) {
                                j jVar2 = new j();
                                TypedArray g11 = K.b.g(resources, theme, attributeSet, a.f6432b);
                                float f18 = jVar2.f6461c;
                                if (K.b.d(xmlPullParser, "rotation")) {
                                    f18 = g11.getFloat(5, f18);
                                }
                                jVar2.f6461c = f18;
                                jVar2.f6462d = g11.getFloat(1, jVar2.f6462d);
                                jVar2.f6463e = g11.getFloat(2, jVar2.f6463e);
                                float f19 = jVar2.f6464f;
                                if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "scaleX") != null) {
                                    f19 = g11.getFloat(3, f19);
                                }
                                jVar2.f6464f = f19;
                                float f20 = jVar2.f6465g;
                                if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "scaleY") != null) {
                                    f20 = g11.getFloat(4, f20);
                                }
                                jVar2.f6465g = f20;
                                float f21 = jVar2.f6466h;
                                if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "translateX") != null) {
                                    f21 = g11.getFloat(6, f21);
                                }
                                jVar2.f6466h = f21;
                                float f22 = jVar2.f6467i;
                                if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "translateY") != null) {
                                    f22 = g11.getFloat(7, f22);
                                }
                                jVar2.f6467i = f22;
                                String string6 = g11.getString(0);
                                if (string6 != null) {
                                    jVar2.f6469k = string6;
                                }
                                jVar2.c();
                                g11.recycle();
                                jVar.f6460b.add(jVar2);
                                arrayDeque.push(jVar2);
                                if (jVar2.getGroupName() != null) {
                                    c1427e.put(jVar2.getGroupName(), jVar2);
                                }
                                nVar3.f6487a = nVar3.f6487a;
                            }
                        }
                        i10 = 1;
                    } else {
                        mVar = mVar3;
                        i9 = depth;
                        z8 = z10;
                        c3 = '\b';
                        i10 = 1;
                        if (eventType == 3 && "group".equals(xmlPullParser.getName())) {
                            arrayDeque.pop();
                        }
                    }
                    eventType = xmlPullParser.next();
                    i12 = i10;
                    z10 = z8;
                    mVar3 = mVar;
                    depth = i9;
                }
                if (!z11) {
                    this.f6501c = a(nVar.f6489c, nVar.f6490d);
                    return;
                }
                throw new XmlPullParserException("no path defined");
            }
            throw new XmlPullParserException(g2.getPositionDescription() + "<vector> tag requires height > 0");
        }
        throw new XmlPullParserException(g2.getPositionDescription() + "<vector> tag requires viewportHeight > 0");
    }

    public p(n nVar) {
        this.f6504f = true;
        this.f6505t = new float[9];
        this.f6506u = new Matrix();
        this.f6507v = new Rect();
        this.f6500b = nVar;
        this.f6501c = a(nVar.f6489c, nVar.f6490d);
    }
}
