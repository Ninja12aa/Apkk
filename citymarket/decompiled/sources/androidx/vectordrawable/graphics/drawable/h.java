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
import androidx.core.content.res.k;
import androidx.core.graphics.g;
import com.medallia.digital.mobilesdk.j3;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* loaded from: classes.dex */
public class h extends androidx.vectordrawable.graphics.drawable.g {

    /* renamed from: k, reason: collision with root package name */
    static final PorterDuff.Mode f4822k = PorterDuff.Mode.SRC_IN;

    /* renamed from: b, reason: collision with root package name */
    private C0082h f4823b;

    /* renamed from: c, reason: collision with root package name */
    private PorterDuffColorFilter f4824c;

    /* renamed from: d, reason: collision with root package name */
    private ColorFilter f4825d;

    /* renamed from: e, reason: collision with root package name */
    private boolean f4826e;

    /* renamed from: f, reason: collision with root package name */
    private boolean f4827f;

    /* renamed from: g, reason: collision with root package name */
    private Drawable.ConstantState f4828g;

    /* renamed from: h, reason: collision with root package name */
    private final float[] f4829h;

    /* renamed from: i, reason: collision with root package name */
    private final Matrix f4830i;

    /* renamed from: j, reason: collision with root package name */
    private final Rect f4831j;

    private static class b extends f {
        b() {
        }

        private void f(TypedArray typedArray, XmlPullParser xmlPullParser) {
            String string = typedArray.getString(0);
            if (string != null) {
                this.f4858b = string;
            }
            String string2 = typedArray.getString(1);
            if (string2 != null) {
                this.f4857a = androidx.core.graphics.g.d(string2);
            }
            this.f4859c = k.k(typedArray, xmlPullParser, "fillType", 2, 0);
        }

        @Override // androidx.vectordrawable.graphics.drawable.h.f
        public boolean c() {
            return true;
        }

        public void e(Resources resources, AttributeSet attributeSet, Resources.Theme theme, XmlPullParser xmlPullParser) {
            if (k.r(xmlPullParser, "pathData")) {
                TypedArray s10 = k.s(resources, theme, attributeSet, androidx.vectordrawable.graphics.drawable.a.f4796d);
                f(s10, xmlPullParser);
                s10.recycle();
            }
        }

        b(b bVar) {
            super(bVar);
        }
    }

    private static class c extends f {

        /* renamed from: e, reason: collision with root package name */
        private int[] f4832e;

        /* renamed from: f, reason: collision with root package name */
        androidx.core.content.res.d f4833f;

        /* renamed from: g, reason: collision with root package name */
        float f4834g;

        /* renamed from: h, reason: collision with root package name */
        androidx.core.content.res.d f4835h;

        /* renamed from: i, reason: collision with root package name */
        float f4836i;

        /* renamed from: j, reason: collision with root package name */
        float f4837j;

        /* renamed from: k, reason: collision with root package name */
        float f4838k;

        /* renamed from: l, reason: collision with root package name */
        float f4839l;

        /* renamed from: m, reason: collision with root package name */
        float f4840m;

        /* renamed from: n, reason: collision with root package name */
        Paint.Cap f4841n;

        /* renamed from: o, reason: collision with root package name */
        Paint.Join f4842o;

        /* renamed from: p, reason: collision with root package name */
        float f4843p;

        c() {
            this.f4834g = 0.0f;
            this.f4836i = 1.0f;
            this.f4837j = 1.0f;
            this.f4838k = 0.0f;
            this.f4839l = 1.0f;
            this.f4840m = 0.0f;
            this.f4841n = Paint.Cap.BUTT;
            this.f4842o = Paint.Join.MITER;
            this.f4843p = 4.0f;
        }

        private Paint.Cap e(int i10, Paint.Cap cap) {
            return i10 != 0 ? i10 != 1 ? i10 != 2 ? cap : Paint.Cap.SQUARE : Paint.Cap.ROUND : Paint.Cap.BUTT;
        }

        private Paint.Join f(int i10, Paint.Join join) {
            return i10 != 0 ? i10 != 1 ? i10 != 2 ? join : Paint.Join.BEVEL : Paint.Join.ROUND : Paint.Join.MITER;
        }

        private void h(TypedArray typedArray, XmlPullParser xmlPullParser, Resources.Theme theme) {
            this.f4832e = null;
            if (k.r(xmlPullParser, "pathData")) {
                String string = typedArray.getString(0);
                if (string != null) {
                    this.f4858b = string;
                }
                String string2 = typedArray.getString(2);
                if (string2 != null) {
                    this.f4857a = androidx.core.graphics.g.d(string2);
                }
                this.f4835h = k.i(typedArray, xmlPullParser, theme, "fillColor", 1, 0);
                this.f4837j = k.j(typedArray, xmlPullParser, "fillAlpha", 12, this.f4837j);
                this.f4841n = e(k.k(typedArray, xmlPullParser, "strokeLineCap", 8, -1), this.f4841n);
                this.f4842o = f(k.k(typedArray, xmlPullParser, "strokeLineJoin", 9, -1), this.f4842o);
                this.f4843p = k.j(typedArray, xmlPullParser, "strokeMiterLimit", 10, this.f4843p);
                this.f4833f = k.i(typedArray, xmlPullParser, theme, "strokeColor", 3, 0);
                this.f4836i = k.j(typedArray, xmlPullParser, "strokeAlpha", 11, this.f4836i);
                this.f4834g = k.j(typedArray, xmlPullParser, "strokeWidth", 4, this.f4834g);
                this.f4839l = k.j(typedArray, xmlPullParser, "trimPathEnd", 6, this.f4839l);
                this.f4840m = k.j(typedArray, xmlPullParser, "trimPathOffset", 7, this.f4840m);
                this.f4838k = k.j(typedArray, xmlPullParser, "trimPathStart", 5, this.f4838k);
                this.f4859c = k.k(typedArray, xmlPullParser, "fillType", 13, this.f4859c);
            }
        }

        @Override // androidx.vectordrawable.graphics.drawable.h.e
        public boolean a() {
            return this.f4835h.i() || this.f4833f.i();
        }

        @Override // androidx.vectordrawable.graphics.drawable.h.e
        public boolean b(int[] iArr) {
            return this.f4833f.j(iArr) | this.f4835h.j(iArr);
        }

        public void g(Resources resources, AttributeSet attributeSet, Resources.Theme theme, XmlPullParser xmlPullParser) {
            TypedArray s10 = k.s(resources, theme, attributeSet, androidx.vectordrawable.graphics.drawable.a.f4795c);
            h(s10, xmlPullParser, theme);
            s10.recycle();
        }

        float getFillAlpha() {
            return this.f4837j;
        }

        int getFillColor() {
            return this.f4835h.e();
        }

        float getStrokeAlpha() {
            return this.f4836i;
        }

        int getStrokeColor() {
            return this.f4833f.e();
        }

        float getStrokeWidth() {
            return this.f4834g;
        }

        float getTrimPathEnd() {
            return this.f4839l;
        }

        float getTrimPathOffset() {
            return this.f4840m;
        }

        float getTrimPathStart() {
            return this.f4838k;
        }

        void setFillAlpha(float f10) {
            this.f4837j = f10;
        }

        void setFillColor(int i10) {
            this.f4835h.k(i10);
        }

        void setStrokeAlpha(float f10) {
            this.f4836i = f10;
        }

        void setStrokeColor(int i10) {
            this.f4833f.k(i10);
        }

        void setStrokeWidth(float f10) {
            this.f4834g = f10;
        }

        void setTrimPathEnd(float f10) {
            this.f4839l = f10;
        }

        void setTrimPathOffset(float f10) {
            this.f4840m = f10;
        }

        void setTrimPathStart(float f10) {
            this.f4838k = f10;
        }

        c(c cVar) {
            super(cVar);
            this.f4834g = 0.0f;
            this.f4836i = 1.0f;
            this.f4837j = 1.0f;
            this.f4838k = 0.0f;
            this.f4839l = 1.0f;
            this.f4840m = 0.0f;
            this.f4841n = Paint.Cap.BUTT;
            this.f4842o = Paint.Join.MITER;
            this.f4843p = 4.0f;
            this.f4832e = cVar.f4832e;
            this.f4833f = cVar.f4833f;
            this.f4834g = cVar.f4834g;
            this.f4836i = cVar.f4836i;
            this.f4835h = cVar.f4835h;
            this.f4859c = cVar.f4859c;
            this.f4837j = cVar.f4837j;
            this.f4838k = cVar.f4838k;
            this.f4839l = cVar.f4839l;
            this.f4840m = cVar.f4840m;
            this.f4841n = cVar.f4841n;
            this.f4842o = cVar.f4842o;
            this.f4843p = cVar.f4843p;
        }
    }

    private static class d extends e {

        /* renamed from: a, reason: collision with root package name */
        final Matrix f4844a;

        /* renamed from: b, reason: collision with root package name */
        final ArrayList f4845b;

        /* renamed from: c, reason: collision with root package name */
        float f4846c;

        /* renamed from: d, reason: collision with root package name */
        private float f4847d;

        /* renamed from: e, reason: collision with root package name */
        private float f4848e;

        /* renamed from: f, reason: collision with root package name */
        private float f4849f;

        /* renamed from: g, reason: collision with root package name */
        private float f4850g;

        /* renamed from: h, reason: collision with root package name */
        private float f4851h;

        /* renamed from: i, reason: collision with root package name */
        private float f4852i;

        /* renamed from: j, reason: collision with root package name */
        final Matrix f4853j;

        /* renamed from: k, reason: collision with root package name */
        int f4854k;

        /* renamed from: l, reason: collision with root package name */
        private int[] f4855l;

        /* renamed from: m, reason: collision with root package name */
        private String f4856m;

        public d() {
            super();
            this.f4844a = new Matrix();
            this.f4845b = new ArrayList();
            this.f4846c = 0.0f;
            this.f4847d = 0.0f;
            this.f4848e = 0.0f;
            this.f4849f = 1.0f;
            this.f4850g = 1.0f;
            this.f4851h = 0.0f;
            this.f4852i = 0.0f;
            this.f4853j = new Matrix();
            this.f4856m = null;
        }

        private void d() {
            this.f4853j.reset();
            this.f4853j.postTranslate(-this.f4847d, -this.f4848e);
            this.f4853j.postScale(this.f4849f, this.f4850g);
            this.f4853j.postRotate(this.f4846c, 0.0f, 0.0f);
            this.f4853j.postTranslate(this.f4851h + this.f4847d, this.f4852i + this.f4848e);
        }

        private void e(TypedArray typedArray, XmlPullParser xmlPullParser) {
            this.f4855l = null;
            this.f4846c = k.j(typedArray, xmlPullParser, "rotation", 5, this.f4846c);
            this.f4847d = typedArray.getFloat(1, this.f4847d);
            this.f4848e = typedArray.getFloat(2, this.f4848e);
            this.f4849f = k.j(typedArray, xmlPullParser, "scaleX", 3, this.f4849f);
            this.f4850g = k.j(typedArray, xmlPullParser, "scaleY", 4, this.f4850g);
            this.f4851h = k.j(typedArray, xmlPullParser, "translateX", 6, this.f4851h);
            this.f4852i = k.j(typedArray, xmlPullParser, "translateY", 7, this.f4852i);
            String string = typedArray.getString(0);
            if (string != null) {
                this.f4856m = string;
            }
            d();
        }

        @Override // androidx.vectordrawable.graphics.drawable.h.e
        public boolean a() {
            for (int i10 = 0; i10 < this.f4845b.size(); i10++) {
                if (((e) this.f4845b.get(i10)).a()) {
                    return true;
                }
            }
            return false;
        }

        @Override // androidx.vectordrawable.graphics.drawable.h.e
        public boolean b(int[] iArr) {
            boolean z10 = false;
            for (int i10 = 0; i10 < this.f4845b.size(); i10++) {
                z10 |= ((e) this.f4845b.get(i10)).b(iArr);
            }
            return z10;
        }

        public void c(Resources resources, AttributeSet attributeSet, Resources.Theme theme, XmlPullParser xmlPullParser) {
            TypedArray s10 = k.s(resources, theme, attributeSet, androidx.vectordrawable.graphics.drawable.a.f4794b);
            e(s10, xmlPullParser);
            s10.recycle();
        }

        public String getGroupName() {
            return this.f4856m;
        }

        public Matrix getLocalMatrix() {
            return this.f4853j;
        }

        public float getPivotX() {
            return this.f4847d;
        }

        public float getPivotY() {
            return this.f4848e;
        }

        public float getRotation() {
            return this.f4846c;
        }

        public float getScaleX() {
            return this.f4849f;
        }

        public float getScaleY() {
            return this.f4850g;
        }

        public float getTranslateX() {
            return this.f4851h;
        }

        public float getTranslateY() {
            return this.f4852i;
        }

        public void setPivotX(float f10) {
            if (f10 != this.f4847d) {
                this.f4847d = f10;
                d();
            }
        }

        public void setPivotY(float f10) {
            if (f10 != this.f4848e) {
                this.f4848e = f10;
                d();
            }
        }

        public void setRotation(float f10) {
            if (f10 != this.f4846c) {
                this.f4846c = f10;
                d();
            }
        }

        public void setScaleX(float f10) {
            if (f10 != this.f4849f) {
                this.f4849f = f10;
                d();
            }
        }

        public void setScaleY(float f10) {
            if (f10 != this.f4850g) {
                this.f4850g = f10;
                d();
            }
        }

        public void setTranslateX(float f10) {
            if (f10 != this.f4851h) {
                this.f4851h = f10;
                d();
            }
        }

        public void setTranslateY(float f10) {
            if (f10 != this.f4852i) {
                this.f4852i = f10;
                d();
            }
        }

        public d(d dVar, androidx.collection.a aVar) {
            super();
            f bVar;
            this.f4844a = new Matrix();
            this.f4845b = new ArrayList();
            this.f4846c = 0.0f;
            this.f4847d = 0.0f;
            this.f4848e = 0.0f;
            this.f4849f = 1.0f;
            this.f4850g = 1.0f;
            this.f4851h = 0.0f;
            this.f4852i = 0.0f;
            Matrix matrix = new Matrix();
            this.f4853j = matrix;
            this.f4856m = null;
            this.f4846c = dVar.f4846c;
            this.f4847d = dVar.f4847d;
            this.f4848e = dVar.f4848e;
            this.f4849f = dVar.f4849f;
            this.f4850g = dVar.f4850g;
            this.f4851h = dVar.f4851h;
            this.f4852i = dVar.f4852i;
            this.f4855l = dVar.f4855l;
            String str = dVar.f4856m;
            this.f4856m = str;
            this.f4854k = dVar.f4854k;
            if (str != null) {
                aVar.put(str, this);
            }
            matrix.set(dVar.f4853j);
            ArrayList arrayList = dVar.f4845b;
            for (int i10 = 0; i10 < arrayList.size(); i10++) {
                Object obj = arrayList.get(i10);
                if (obj instanceof d) {
                    this.f4845b.add(new d((d) obj, aVar));
                } else {
                    if (obj instanceof c) {
                        bVar = new c((c) obj);
                    } else {
                        if (!(obj instanceof b)) {
                            throw new IllegalStateException("Unknown object in the tree!");
                        }
                        bVar = new b((b) obj);
                    }
                    this.f4845b.add(bVar);
                    Object obj2 = bVar.f4858b;
                    if (obj2 != null) {
                        aVar.put(obj2, bVar);
                    }
                }
            }
        }
    }

    private static abstract class e {
        private e() {
        }

        public boolean a() {
            return false;
        }

        public boolean b(int[] iArr) {
            return false;
        }
    }

    private static abstract class f extends e {

        /* renamed from: a, reason: collision with root package name */
        protected g.b[] f4857a;

        /* renamed from: b, reason: collision with root package name */
        String f4858b;

        /* renamed from: c, reason: collision with root package name */
        int f4859c;

        /* renamed from: d, reason: collision with root package name */
        int f4860d;

        public f() {
            super();
            this.f4857a = null;
            this.f4859c = 0;
        }

        public boolean c() {
            return false;
        }

        public void d(Path path) {
            path.reset();
            g.b[] bVarArr = this.f4857a;
            if (bVarArr != null) {
                g.b.e(bVarArr, path);
            }
        }

        public g.b[] getPathData() {
            return this.f4857a;
        }

        public String getPathName() {
            return this.f4858b;
        }

        public void setPathData(g.b[] bVarArr) {
            if (androidx.core.graphics.g.b(this.f4857a, bVarArr)) {
                androidx.core.graphics.g.j(this.f4857a, bVarArr);
            } else {
                this.f4857a = androidx.core.graphics.g.f(bVarArr);
            }
        }

        public f(f fVar) {
            super();
            this.f4857a = null;
            this.f4859c = 0;
            this.f4858b = fVar.f4858b;
            this.f4860d = fVar.f4860d;
            this.f4857a = androidx.core.graphics.g.f(fVar.f4857a);
        }
    }

    private static class g {

        /* renamed from: q, reason: collision with root package name */
        private static final Matrix f4861q = new Matrix();

        /* renamed from: a, reason: collision with root package name */
        private final Path f4862a;

        /* renamed from: b, reason: collision with root package name */
        private final Path f4863b;

        /* renamed from: c, reason: collision with root package name */
        private final Matrix f4864c;

        /* renamed from: d, reason: collision with root package name */
        Paint f4865d;

        /* renamed from: e, reason: collision with root package name */
        Paint f4866e;

        /* renamed from: f, reason: collision with root package name */
        private PathMeasure f4867f;

        /* renamed from: g, reason: collision with root package name */
        private int f4868g;

        /* renamed from: h, reason: collision with root package name */
        final d f4869h;

        /* renamed from: i, reason: collision with root package name */
        float f4870i;

        /* renamed from: j, reason: collision with root package name */
        float f4871j;

        /* renamed from: k, reason: collision with root package name */
        float f4872k;

        /* renamed from: l, reason: collision with root package name */
        float f4873l;

        /* renamed from: m, reason: collision with root package name */
        int f4874m;

        /* renamed from: n, reason: collision with root package name */
        String f4875n;

        /* renamed from: o, reason: collision with root package name */
        Boolean f4876o;

        /* renamed from: p, reason: collision with root package name */
        final androidx.collection.a f4877p;

        public g() {
            this.f4864c = new Matrix();
            this.f4870i = 0.0f;
            this.f4871j = 0.0f;
            this.f4872k = 0.0f;
            this.f4873l = 0.0f;
            this.f4874m = j3.f23711c;
            this.f4875n = null;
            this.f4876o = null;
            this.f4877p = new androidx.collection.a();
            this.f4869h = new d();
            this.f4862a = new Path();
            this.f4863b = new Path();
        }

        private static float a(float f10, float f11, float f12, float f13) {
            return (f10 * f13) - (f11 * f12);
        }

        private void c(d dVar, Matrix matrix, Canvas canvas, int i10, int i11, ColorFilter colorFilter) {
            dVar.f4844a.set(matrix);
            dVar.f4844a.preConcat(dVar.f4853j);
            canvas.save();
            for (int i12 = 0; i12 < dVar.f4845b.size(); i12++) {
                e eVar = (e) dVar.f4845b.get(i12);
                if (eVar instanceof d) {
                    c((d) eVar, dVar.f4844a, canvas, i10, i11, colorFilter);
                } else if (eVar instanceof f) {
                    d(dVar, (f) eVar, canvas, i10, i11, colorFilter);
                }
            }
            canvas.restore();
        }

        private void d(d dVar, f fVar, Canvas canvas, int i10, int i11, ColorFilter colorFilter) {
            float f10 = i10 / this.f4872k;
            float f11 = i11 / this.f4873l;
            float min = Math.min(f10, f11);
            Matrix matrix = dVar.f4844a;
            this.f4864c.set(matrix);
            this.f4864c.postScale(f10, f11);
            float e10 = e(matrix);
            if (e10 == 0.0f) {
                return;
            }
            fVar.d(this.f4862a);
            Path path = this.f4862a;
            this.f4863b.reset();
            if (fVar.c()) {
                this.f4863b.setFillType(fVar.f4859c == 0 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD);
                this.f4863b.addPath(path, this.f4864c);
                canvas.clipPath(this.f4863b);
                return;
            }
            c cVar = (c) fVar;
            float f12 = cVar.f4838k;
            if (f12 != 0.0f || cVar.f4839l != 1.0f) {
                float f13 = cVar.f4840m;
                float f14 = (f12 + f13) % 1.0f;
                float f15 = (cVar.f4839l + f13) % 1.0f;
                if (this.f4867f == null) {
                    this.f4867f = new PathMeasure();
                }
                this.f4867f.setPath(this.f4862a, false);
                float length = this.f4867f.getLength();
                float f16 = f14 * length;
                float f17 = f15 * length;
                path.reset();
                if (f16 > f17) {
                    this.f4867f.getSegment(f16, length, path, true);
                    this.f4867f.getSegment(0.0f, f17, path, true);
                } else {
                    this.f4867f.getSegment(f16, f17, path, true);
                }
                path.rLineTo(0.0f, 0.0f);
            }
            this.f4863b.addPath(path, this.f4864c);
            if (cVar.f4835h.l()) {
                androidx.core.content.res.d dVar2 = cVar.f4835h;
                if (this.f4866e == null) {
                    Paint paint = new Paint(1);
                    this.f4866e = paint;
                    paint.setStyle(Paint.Style.FILL);
                }
                Paint paint2 = this.f4866e;
                if (dVar2.h()) {
                    Shader f18 = dVar2.f();
                    f18.setLocalMatrix(this.f4864c);
                    paint2.setShader(f18);
                    paint2.setAlpha(Math.round(cVar.f4837j * 255.0f));
                } else {
                    paint2.setShader(null);
                    paint2.setAlpha(j3.f23711c);
                    paint2.setColor(h.a(dVar2.e(), cVar.f4837j));
                }
                paint2.setColorFilter(colorFilter);
                this.f4863b.setFillType(cVar.f4859c == 0 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD);
                canvas.drawPath(this.f4863b, paint2);
            }
            if (cVar.f4833f.l()) {
                androidx.core.content.res.d dVar3 = cVar.f4833f;
                if (this.f4865d == null) {
                    Paint paint3 = new Paint(1);
                    this.f4865d = paint3;
                    paint3.setStyle(Paint.Style.STROKE);
                }
                Paint paint4 = this.f4865d;
                Paint.Join join = cVar.f4842o;
                if (join != null) {
                    paint4.setStrokeJoin(join);
                }
                Paint.Cap cap = cVar.f4841n;
                if (cap != null) {
                    paint4.setStrokeCap(cap);
                }
                paint4.setStrokeMiter(cVar.f4843p);
                if (dVar3.h()) {
                    Shader f19 = dVar3.f();
                    f19.setLocalMatrix(this.f4864c);
                    paint4.setShader(f19);
                    paint4.setAlpha(Math.round(cVar.f4836i * 255.0f));
                } else {
                    paint4.setShader(null);
                    paint4.setAlpha(j3.f23711c);
                    paint4.setColor(h.a(dVar3.e(), cVar.f4836i));
                }
                paint4.setColorFilter(colorFilter);
                paint4.setStrokeWidth(cVar.f4834g * min * e10);
                canvas.drawPath(this.f4863b, paint4);
            }
        }

        private float e(Matrix matrix) {
            float[] fArr = {0.0f, 1.0f, 1.0f, 0.0f};
            matrix.mapVectors(fArr);
            float hypot = (float) Math.hypot(fArr[0], fArr[1]);
            float hypot2 = (float) Math.hypot(fArr[2], fArr[3]);
            float a10 = a(fArr[0], fArr[1], fArr[2], fArr[3]);
            float max = Math.max(hypot, hypot2);
            if (max > 0.0f) {
                return Math.abs(a10) / max;
            }
            return 0.0f;
        }

        public void b(Canvas canvas, int i10, int i11, ColorFilter colorFilter) {
            c(this.f4869h, f4861q, canvas, i10, i11, colorFilter);
        }

        public boolean f() {
            if (this.f4876o == null) {
                this.f4876o = Boolean.valueOf(this.f4869h.a());
            }
            return this.f4876o.booleanValue();
        }

        public boolean g(int[] iArr) {
            return this.f4869h.b(iArr);
        }

        public float getAlpha() {
            return getRootAlpha() / 255.0f;
        }

        public int getRootAlpha() {
            return this.f4874m;
        }

        public void setAlpha(float f10) {
            setRootAlpha((int) (f10 * 255.0f));
        }

        public void setRootAlpha(int i10) {
            this.f4874m = i10;
        }

        public g(g gVar) {
            this.f4864c = new Matrix();
            this.f4870i = 0.0f;
            this.f4871j = 0.0f;
            this.f4872k = 0.0f;
            this.f4873l = 0.0f;
            this.f4874m = j3.f23711c;
            this.f4875n = null;
            this.f4876o = null;
            androidx.collection.a aVar = new androidx.collection.a();
            this.f4877p = aVar;
            this.f4869h = new d(gVar.f4869h, aVar);
            this.f4862a = new Path(gVar.f4862a);
            this.f4863b = new Path(gVar.f4863b);
            this.f4870i = gVar.f4870i;
            this.f4871j = gVar.f4871j;
            this.f4872k = gVar.f4872k;
            this.f4873l = gVar.f4873l;
            this.f4868g = gVar.f4868g;
            this.f4874m = gVar.f4874m;
            this.f4875n = gVar.f4875n;
            String str = gVar.f4875n;
            if (str != null) {
                aVar.put(str, this);
            }
            this.f4876o = gVar.f4876o;
        }
    }

    /* renamed from: androidx.vectordrawable.graphics.drawable.h$h, reason: collision with other inner class name */
    private static class C0082h extends Drawable.ConstantState {

        /* renamed from: a, reason: collision with root package name */
        int f4878a;

        /* renamed from: b, reason: collision with root package name */
        g f4879b;

        /* renamed from: c, reason: collision with root package name */
        ColorStateList f4880c;

        /* renamed from: d, reason: collision with root package name */
        PorterDuff.Mode f4881d;

        /* renamed from: e, reason: collision with root package name */
        boolean f4882e;

        /* renamed from: f, reason: collision with root package name */
        Bitmap f4883f;

        /* renamed from: g, reason: collision with root package name */
        ColorStateList f4884g;

        /* renamed from: h, reason: collision with root package name */
        PorterDuff.Mode f4885h;

        /* renamed from: i, reason: collision with root package name */
        int f4886i;

        /* renamed from: j, reason: collision with root package name */
        boolean f4887j;

        /* renamed from: k, reason: collision with root package name */
        boolean f4888k;

        /* renamed from: l, reason: collision with root package name */
        Paint f4889l;

        public C0082h() {
            this.f4880c = null;
            this.f4881d = h.f4822k;
            this.f4879b = new g();
        }

        public boolean a(int i10, int i11) {
            return i10 == this.f4883f.getWidth() && i11 == this.f4883f.getHeight();
        }

        public boolean b() {
            return !this.f4888k && this.f4884g == this.f4880c && this.f4885h == this.f4881d && this.f4887j == this.f4882e && this.f4886i == this.f4879b.getRootAlpha();
        }

        public void c(int i10, int i11) {
            if (this.f4883f == null || !a(i10, i11)) {
                this.f4883f = Bitmap.createBitmap(i10, i11, Bitmap.Config.ARGB_8888);
                this.f4888k = true;
            }
        }

        public void d(Canvas canvas, ColorFilter colorFilter, Rect rect) {
            canvas.drawBitmap(this.f4883f, (Rect) null, rect, e(colorFilter));
        }

        public Paint e(ColorFilter colorFilter) {
            if (!f() && colorFilter == null) {
                return null;
            }
            if (this.f4889l == null) {
                Paint paint = new Paint();
                this.f4889l = paint;
                paint.setFilterBitmap(true);
            }
            this.f4889l.setAlpha(this.f4879b.getRootAlpha());
            this.f4889l.setColorFilter(colorFilter);
            return this.f4889l;
        }

        public boolean f() {
            return this.f4879b.getRootAlpha() < 255;
        }

        public boolean g() {
            return this.f4879b.f();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return this.f4878a;
        }

        public boolean h(int[] iArr) {
            boolean g10 = this.f4879b.g(iArr);
            this.f4888k |= g10;
            return g10;
        }

        public void i() {
            this.f4884g = this.f4880c;
            this.f4885h = this.f4881d;
            this.f4886i = this.f4879b.getRootAlpha();
            this.f4887j = this.f4882e;
            this.f4888k = false;
        }

        public void j(int i10, int i11) {
            this.f4883f.eraseColor(0);
            this.f4879b.b(new Canvas(this.f4883f), i10, i11, null);
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            return new h(this);
        }

        public C0082h(C0082h c0082h) {
            this.f4880c = null;
            this.f4881d = h.f4822k;
            if (c0082h != null) {
                this.f4878a = c0082h.f4878a;
                g gVar = new g(c0082h.f4879b);
                this.f4879b = gVar;
                if (c0082h.f4879b.f4866e != null) {
                    gVar.f4866e = new Paint(c0082h.f4879b.f4866e);
                }
                if (c0082h.f4879b.f4865d != null) {
                    this.f4879b.f4865d = new Paint(c0082h.f4879b.f4865d);
                }
                this.f4880c = c0082h.f4880c;
                this.f4881d = c0082h.f4881d;
                this.f4882e = c0082h.f4882e;
            }
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources) {
            return new h(this);
        }
    }

    private static class i extends Drawable.ConstantState {

        /* renamed from: a, reason: collision with root package name */
        private final Drawable.ConstantState f4890a;

        public i(Drawable.ConstantState constantState) {
            this.f4890a = constantState;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public boolean canApplyTheme() {
            return this.f4890a.canApplyTheme();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return this.f4890a.getChangingConfigurations();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            h hVar = new h();
            hVar.f4821a = (VectorDrawable) this.f4890a.newDrawable();
            return hVar;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources) {
            h hVar = new h();
            hVar.f4821a = (VectorDrawable) this.f4890a.newDrawable(resources);
            return hVar;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources, Resources.Theme theme) {
            h hVar = new h();
            hVar.f4821a = (VectorDrawable) this.f4890a.newDrawable(resources, theme);
            return hVar;
        }
    }

    h() {
        this.f4827f = true;
        this.f4829h = new float[9];
        this.f4830i = new Matrix();
        this.f4831j = new Rect();
        this.f4823b = new C0082h();
    }

    static int a(int i10, float f10) {
        return (i10 & 16777215) | (((int) (Color.alpha(i10) * f10)) << 24);
    }

    public static h b(Resources resources, int i10, Resources.Theme theme) {
        int next;
        if (Build.VERSION.SDK_INT >= 24) {
            h hVar = new h();
            hVar.f4821a = androidx.core.content.res.h.e(resources, i10, theme);
            hVar.f4828g = new i(hVar.f4821a.getConstantState());
            return hVar;
        }
        try {
            XmlResourceParser xml = resources.getXml(i10);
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
        } catch (IOException e10) {
            e = e10;
            Log.e("VectorDrawableCompat", "parser error", e);
            return null;
        } catch (XmlPullParserException e11) {
            e = e11;
            Log.e("VectorDrawableCompat", "parser error", e);
            return null;
        }
    }

    public static h c(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
        h hVar = new h();
        hVar.inflate(resources, xmlPullParser, attributeSet, theme);
        return hVar;
    }

    private void e(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
        int i10;
        int i11;
        C0082h c0082h = this.f4823b;
        g gVar = c0082h.f4879b;
        ArrayDeque arrayDeque = new ArrayDeque();
        arrayDeque.push(gVar.f4869h);
        int eventType = xmlPullParser.getEventType();
        int depth = xmlPullParser.getDepth() + 1;
        boolean z10 = true;
        while (eventType != 1 && (xmlPullParser.getDepth() >= depth || eventType != 3)) {
            if (eventType == 2) {
                String name = xmlPullParser.getName();
                d dVar = (d) arrayDeque.peek();
                if ("path".equals(name)) {
                    c cVar = new c();
                    cVar.g(resources, attributeSet, theme, xmlPullParser);
                    dVar.f4845b.add(cVar);
                    if (cVar.getPathName() != null) {
                        gVar.f4877p.put(cVar.getPathName(), cVar);
                    }
                    c0082h.f4878a = cVar.f4860d | c0082h.f4878a;
                    z10 = false;
                } else {
                    if ("clip-path".equals(name)) {
                        b bVar = new b();
                        bVar.e(resources, attributeSet, theme, xmlPullParser);
                        dVar.f4845b.add(bVar);
                        if (bVar.getPathName() != null) {
                            gVar.f4877p.put(bVar.getPathName(), bVar);
                        }
                        i10 = c0082h.f4878a;
                        i11 = bVar.f4860d;
                    } else if ("group".equals(name)) {
                        d dVar2 = new d();
                        dVar2.c(resources, attributeSet, theme, xmlPullParser);
                        dVar.f4845b.add(dVar2);
                        arrayDeque.push(dVar2);
                        if (dVar2.getGroupName() != null) {
                            gVar.f4877p.put(dVar2.getGroupName(), dVar2);
                        }
                        i10 = c0082h.f4878a;
                        i11 = dVar2.f4854k;
                    }
                    c0082h.f4878a = i11 | i10;
                }
            } else if (eventType == 3 && "group".equals(xmlPullParser.getName())) {
                arrayDeque.pop();
            }
            eventType = xmlPullParser.next();
        }
        if (z10) {
            throw new XmlPullParserException("no path defined");
        }
    }

    private boolean f() {
        return isAutoMirrored() && androidx.core.graphics.drawable.a.f(this) == 1;
    }

    private static PorterDuff.Mode g(int i10, PorterDuff.Mode mode) {
        if (i10 == 3) {
            return PorterDuff.Mode.SRC_OVER;
        }
        if (i10 == 5) {
            return PorterDuff.Mode.SRC_IN;
        }
        if (i10 == 9) {
            return PorterDuff.Mode.SRC_ATOP;
        }
        switch (i10) {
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

    private void i(TypedArray typedArray, XmlPullParser xmlPullParser, Resources.Theme theme) {
        C0082h c0082h = this.f4823b;
        g gVar = c0082h.f4879b;
        c0082h.f4881d = g(k.k(typedArray, xmlPullParser, "tintMode", 6, -1), PorterDuff.Mode.SRC_IN);
        ColorStateList g10 = k.g(typedArray, xmlPullParser, theme, "tint", 1);
        if (g10 != null) {
            c0082h.f4880c = g10;
        }
        c0082h.f4882e = k.e(typedArray, xmlPullParser, "autoMirrored", 5, c0082h.f4882e);
        gVar.f4872k = k.j(typedArray, xmlPullParser, "viewportWidth", 7, gVar.f4872k);
        float j10 = k.j(typedArray, xmlPullParser, "viewportHeight", 8, gVar.f4873l);
        gVar.f4873l = j10;
        if (gVar.f4872k <= 0.0f) {
            throw new XmlPullParserException(typedArray.getPositionDescription() + "<vector> tag requires viewportWidth > 0");
        }
        if (j10 <= 0.0f) {
            throw new XmlPullParserException(typedArray.getPositionDescription() + "<vector> tag requires viewportHeight > 0");
        }
        gVar.f4870i = typedArray.getDimension(3, gVar.f4870i);
        float dimension = typedArray.getDimension(2, gVar.f4871j);
        gVar.f4871j = dimension;
        if (gVar.f4870i <= 0.0f) {
            throw new XmlPullParserException(typedArray.getPositionDescription() + "<vector> tag requires width > 0");
        }
        if (dimension <= 0.0f) {
            throw new XmlPullParserException(typedArray.getPositionDescription() + "<vector> tag requires height > 0");
        }
        gVar.setAlpha(k.j(typedArray, xmlPullParser, "alpha", 4, gVar.getAlpha()));
        String string = typedArray.getString(0);
        if (string != null) {
            gVar.f4875n = string;
            gVar.f4877p.put(string, gVar);
        }
    }

    @Override // androidx.vectordrawable.graphics.drawable.g, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void applyTheme(Resources.Theme theme) {
        super.applyTheme(theme);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean canApplyTheme() {
        Drawable drawable = this.f4821a;
        if (drawable == null) {
            return false;
        }
        androidx.core.graphics.drawable.a.b(drawable);
        return false;
    }

    @Override // androidx.vectordrawable.graphics.drawable.g, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void clearColorFilter() {
        super.clearColorFilter();
    }

    Object d(String str) {
        return this.f4823b.f4879b.f4877p.get(str);
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Drawable drawable = this.f4821a;
        if (drawable != null) {
            drawable.draw(canvas);
            return;
        }
        copyBounds(this.f4831j);
        if (this.f4831j.width() <= 0 || this.f4831j.height() <= 0) {
            return;
        }
        ColorFilter colorFilter = this.f4825d;
        if (colorFilter == null) {
            colorFilter = this.f4824c;
        }
        canvas.getMatrix(this.f4830i);
        this.f4830i.getValues(this.f4829h);
        float abs = Math.abs(this.f4829h[0]);
        float abs2 = Math.abs(this.f4829h[4]);
        float abs3 = Math.abs(this.f4829h[1]);
        float abs4 = Math.abs(this.f4829h[3]);
        if (abs3 != 0.0f || abs4 != 0.0f) {
            abs = 1.0f;
            abs2 = 1.0f;
        }
        int min = Math.min(2048, (int) (this.f4831j.width() * abs));
        int min2 = Math.min(2048, (int) (this.f4831j.height() * abs2));
        if (min <= 0 || min2 <= 0) {
            return;
        }
        int save = canvas.save();
        Rect rect = this.f4831j;
        canvas.translate(rect.left, rect.top);
        if (f()) {
            canvas.translate(this.f4831j.width(), 0.0f);
            canvas.scale(-1.0f, 1.0f);
        }
        this.f4831j.offsetTo(0, 0);
        this.f4823b.c(min, min2);
        if (!this.f4827f) {
            this.f4823b.j(min, min2);
        } else if (!this.f4823b.b()) {
            this.f4823b.j(min, min2);
            this.f4823b.i();
        }
        this.f4823b.d(canvas, colorFilter, this.f4831j);
        canvas.restoreToCount(save);
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        Drawable drawable = this.f4821a;
        return drawable != null ? androidx.core.graphics.drawable.a.d(drawable) : this.f4823b.f4879b.getRootAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public int getChangingConfigurations() {
        Drawable drawable = this.f4821a;
        return drawable != null ? drawable.getChangingConfigurations() : super.getChangingConfigurations() | this.f4823b.getChangingConfigurations();
    }

    @Override // android.graphics.drawable.Drawable
    public ColorFilter getColorFilter() {
        Drawable drawable = this.f4821a;
        return drawable != null ? androidx.core.graphics.drawable.a.e(drawable) : this.f4825d;
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        if (this.f4821a != null && Build.VERSION.SDK_INT >= 24) {
            return new i(this.f4821a.getConstantState());
        }
        this.f4823b.f4878a = getChangingConfigurations();
        return this.f4823b;
    }

    @Override // androidx.vectordrawable.graphics.drawable.g, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ Drawable getCurrent() {
        return super.getCurrent();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        Drawable drawable = this.f4821a;
        return drawable != null ? drawable.getIntrinsicHeight() : (int) this.f4823b.f4879b.f4871j;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        Drawable drawable = this.f4821a;
        return drawable != null ? drawable.getIntrinsicWidth() : (int) this.f4823b.f4879b.f4870i;
    }

    @Override // androidx.vectordrawable.graphics.drawable.g, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getMinimumHeight() {
        return super.getMinimumHeight();
    }

    @Override // androidx.vectordrawable.graphics.drawable.g, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getMinimumWidth() {
        return super.getMinimumWidth();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        Drawable drawable = this.f4821a;
        if (drawable != null) {
            return drawable.getOpacity();
        }
        return -3;
    }

    @Override // androidx.vectordrawable.graphics.drawable.g, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ boolean getPadding(Rect rect) {
        return super.getPadding(rect);
    }

    @Override // androidx.vectordrawable.graphics.drawable.g, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int[] getState() {
        return super.getState();
    }

    @Override // androidx.vectordrawable.graphics.drawable.g, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ Region getTransparentRegion() {
        return super.getTransparentRegion();
    }

    void h(boolean z10) {
        this.f4827f = z10;
    }

    @Override // android.graphics.drawable.Drawable
    public void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet) {
        Drawable drawable = this.f4821a;
        if (drawable != null) {
            drawable.inflate(resources, xmlPullParser, attributeSet);
        } else {
            inflate(resources, xmlPullParser, attributeSet, null);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void invalidateSelf() {
        Drawable drawable = this.f4821a;
        if (drawable != null) {
            drawable.invalidateSelf();
        } else {
            super.invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isAutoMirrored() {
        Drawable drawable = this.f4821a;
        return drawable != null ? androidx.core.graphics.drawable.a.h(drawable) : this.f4823b.f4882e;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        C0082h c0082h;
        ColorStateList colorStateList;
        Drawable drawable = this.f4821a;
        return drawable != null ? drawable.isStateful() : super.isStateful() || ((c0082h = this.f4823b) != null && (c0082h.g() || ((colorStateList = this.f4823b.f4880c) != null && colorStateList.isStateful())));
    }

    PorterDuffColorFilter j(PorterDuffColorFilter porterDuffColorFilter, ColorStateList colorStateList, PorterDuff.Mode mode) {
        if (colorStateList == null || mode == null) {
            return null;
        }
        return new PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), mode);
    }

    @Override // androidx.vectordrawable.graphics.drawable.g, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void jumpToCurrentState() {
        super.jumpToCurrentState();
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable mutate() {
        Drawable drawable = this.f4821a;
        if (drawable != null) {
            drawable.mutate();
            return this;
        }
        if (!this.f4826e && super.mutate() == this) {
            this.f4823b = new C0082h(this.f4823b);
            this.f4826e = true;
        }
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        Drawable drawable = this.f4821a;
        if (drawable != null) {
            drawable.setBounds(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onStateChange(int[] iArr) {
        boolean z10;
        PorterDuff.Mode mode;
        Drawable drawable = this.f4821a;
        if (drawable != null) {
            return drawable.setState(iArr);
        }
        C0082h c0082h = this.f4823b;
        ColorStateList colorStateList = c0082h.f4880c;
        if (colorStateList == null || (mode = c0082h.f4881d) == null) {
            z10 = false;
        } else {
            this.f4824c = j(this.f4824c, colorStateList, mode);
            invalidateSelf();
            z10 = true;
        }
        if (!c0082h.g() || !c0082h.h(iArr)) {
            return z10;
        }
        invalidateSelf();
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public void scheduleSelf(Runnable runnable, long j10) {
        Drawable drawable = this.f4821a;
        if (drawable != null) {
            drawable.scheduleSelf(runnable, j10);
        } else {
            super.scheduleSelf(runnable, j10);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
        Drawable drawable = this.f4821a;
        if (drawable != null) {
            drawable.setAlpha(i10);
        } else if (this.f4823b.f4879b.getRootAlpha() != i10) {
            this.f4823b.f4879b.setRootAlpha(i10);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAutoMirrored(boolean z10) {
        Drawable drawable = this.f4821a;
        if (drawable != null) {
            androidx.core.graphics.drawable.a.j(drawable, z10);
        } else {
            this.f4823b.f4882e = z10;
        }
    }

    @Override // androidx.vectordrawable.graphics.drawable.g, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setChangingConfigurations(int i10) {
        super.setChangingConfigurations(i10);
    }

    @Override // androidx.vectordrawable.graphics.drawable.g, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setColorFilter(int i10, PorterDuff.Mode mode) {
        super.setColorFilter(i10, mode);
    }

    @Override // androidx.vectordrawable.graphics.drawable.g, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setFilterBitmap(boolean z10) {
        super.setFilterBitmap(z10);
    }

    @Override // androidx.vectordrawable.graphics.drawable.g, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setHotspot(float f10, float f11) {
        super.setHotspot(f10, f11);
    }

    @Override // androidx.vectordrawable.graphics.drawable.g, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setHotspotBounds(int i10, int i11, int i12, int i13) {
        super.setHotspotBounds(i10, i11, i12, i13);
    }

    @Override // androidx.vectordrawable.graphics.drawable.g, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ boolean setState(int[] iArr) {
        return super.setState(iArr);
    }

    @Override // android.graphics.drawable.Drawable
    public void setTint(int i10) {
        Drawable drawable = this.f4821a;
        if (drawable != null) {
            androidx.core.graphics.drawable.a.n(drawable, i10);
        } else {
            setTintList(ColorStateList.valueOf(i10));
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        Drawable drawable = this.f4821a;
        if (drawable != null) {
            androidx.core.graphics.drawable.a.o(drawable, colorStateList);
            return;
        }
        C0082h c0082h = this.f4823b;
        if (c0082h.f4880c != colorStateList) {
            c0082h.f4880c = colorStateList;
            this.f4824c = j(this.f4824c, colorStateList, c0082h.f4881d);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        Drawable drawable = this.f4821a;
        if (drawable != null) {
            androidx.core.graphics.drawable.a.p(drawable, mode);
            return;
        }
        C0082h c0082h = this.f4823b;
        if (c0082h.f4881d != mode) {
            c0082h.f4881d = mode;
            this.f4824c = j(this.f4824c, c0082h.f4880c, mode);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z10, boolean z11) {
        Drawable drawable = this.f4821a;
        return drawable != null ? drawable.setVisible(z10, z11) : super.setVisible(z10, z11);
    }

    @Override // android.graphics.drawable.Drawable
    public void unscheduleSelf(Runnable runnable) {
        Drawable drawable = this.f4821a;
        if (drawable != null) {
            drawable.unscheduleSelf(runnable);
        } else {
            super.unscheduleSelf(runnable);
        }
    }

    h(C0082h c0082h) {
        this.f4827f = true;
        this.f4829h = new float[9];
        this.f4830i = new Matrix();
        this.f4831j = new Rect();
        this.f4823b = c0082h;
        this.f4824c = j(this.f4824c, c0082h.f4880c, c0082h.f4881d);
    }

    @Override // android.graphics.drawable.Drawable
    public void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
        Drawable drawable = this.f4821a;
        if (drawable != null) {
            androidx.core.graphics.drawable.a.g(drawable, resources, xmlPullParser, attributeSet, theme);
            return;
        }
        C0082h c0082h = this.f4823b;
        c0082h.f4879b = new g();
        TypedArray s10 = k.s(resources, theme, attributeSet, androidx.vectordrawable.graphics.drawable.a.f4793a);
        i(s10, xmlPullParser, theme);
        s10.recycle();
        c0082h.f4878a = getChangingConfigurations();
        c0082h.f4888k = true;
        e(resources, xmlPullParser, attributeSet, theme);
        this.f4824c = j(this.f4824c, c0082h.f4880c, c0082h.f4881d);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        Drawable drawable = this.f4821a;
        if (drawable != null) {
            drawable.setColorFilter(colorFilter);
        } else {
            this.f4825d = colorFilter;
            invalidateSelf();
        }
    }
}
