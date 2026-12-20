package p398z1;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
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
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.VectorDrawable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import androidx.annotation.NonNull;
import com.medallia.digital.mobilesdk.C2606t1;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import p302t0.j;

/* JADX INFO: compiled from: VectorDrawableCompat.java */
/* JADX INFO: loaded from: classes.dex */
public class g extends p398z1.f {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final PorterDuff.Mode f38153j = PorterDuff.Mode.SRC_IN;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public h f38154b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public PorterDuffColorFilter f38155c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ColorFilter f38156d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f38157e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f38158f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float[] f38159g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Matrix f38160h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Rect f38161i;

    /* JADX INFO: compiled from: VectorDrawableCompat.java */
    public static class b extends f {
        public b() {
        }

        public b(b bVar) {
            super(bVar);
        }
    }

    /* JADX INFO: compiled from: VectorDrawableCompat.java */
    public static class c extends f {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public p302t0.d f38162d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public float f38163e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public p302t0.d f38164f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public float f38165g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public float f38166h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public float f38167i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public float f38168j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public float f38169k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public Paint.Cap f38170l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public Paint.Join f38171m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public float f38172n;

        public c() {
            this.f38163e = 0.0f;
            this.f38165g = 1.0f;
            this.f38166h = 1.0f;
            this.f38167i = 0.0f;
            this.f38168j = 1.0f;
            this.f38169k = 0.0f;
            this.f38170l = Paint.Cap.BUTT;
            this.f38171m = Paint.Join.MITER;
            this.f38172n = 4.0f;
        }

        public c(c cVar) {
            super(cVar);
            this.f38163e = 0.0f;
            this.f38165g = 1.0f;
            this.f38166h = 1.0f;
            this.f38167i = 0.0f;
            this.f38168j = 1.0f;
            this.f38169k = 0.0f;
            this.f38170l = Paint.Cap.BUTT;
            this.f38171m = Paint.Join.MITER;
            this.f38172n = 4.0f;
            cVar.getClass();
            this.f38162d = cVar.f38162d;
            this.f38163e = cVar.f38163e;
            this.f38165g = cVar.f38165g;
            this.f38164f = cVar.f38164f;
            this.f38186c = cVar.f38186c;
            this.f38166h = cVar.f38166h;
            this.f38167i = cVar.f38167i;
            this.f38168j = cVar.f38168j;
            this.f38169k = cVar.f38169k;
            this.f38170l = cVar.f38170l;
            this.f38171m = cVar.f38171m;
            this.f38172n = cVar.f38172n;
        }

        @Override // z1.g.e
        public final boolean a() {
            return this.f38164f.c() || this.f38162d.c();
        }

        /* JADX WARN: Code duplicated, block: B:7:0x001c  */
        @Override // z1.g.e
        public final boolean b(int[] iArr) {
            boolean z10;
            p302t0.d dVar = this.f38164f;
            boolean z11 = false;
            if (dVar.c()) {
                ColorStateList colorStateList = dVar.f35987b;
                int colorForState = colorStateList.getColorForState(iArr, colorStateList.getDefaultColor());
                if (colorForState != dVar.f35988c) {
                    dVar.f35988c = colorForState;
                    z10 = true;
                } else {
                    z10 = false;
                }
            } else {
                z10 = false;
            }
            p302t0.d dVar2 = this.f38162d;
            if (dVar2.c()) {
                ColorStateList colorStateList2 = dVar2.f35987b;
                int colorForState2 = colorStateList2.getColorForState(iArr, colorStateList2.getDefaultColor());
                if (colorForState2 != dVar2.f35988c) {
                    dVar2.f35988c = colorForState2;
                    z11 = true;
                }
            }
            return z10 | z11;
        }

        public float getFillAlpha() {
            return this.f38166h;
        }

        public int getFillColor() {
            return this.f38164f.f35988c;
        }

        public float getStrokeAlpha() {
            return this.f38165g;
        }

        public int getStrokeColor() {
            return this.f38162d.f35988c;
        }

        public float getStrokeWidth() {
            return this.f38163e;
        }

        public float getTrimPathEnd() {
            return this.f38168j;
        }

        public float getTrimPathOffset() {
            return this.f38169k;
        }

        public float getTrimPathStart() {
            return this.f38167i;
        }

        public void setFillAlpha(float f10) {
            this.f38166h = f10;
        }

        public void setFillColor(int i10) {
            this.f38164f.f35988c = i10;
        }

        public void setStrokeAlpha(float f10) {
            this.f38165g = f10;
        }

        public void setStrokeColor(int i10) {
            this.f38162d.f35988c = i10;
        }

        public void setStrokeWidth(float f10) {
            this.f38163e = f10;
        }

        public void setTrimPathEnd(float f10) {
            this.f38168j = f10;
        }

        public void setTrimPathOffset(float f10) {
            this.f38169k = f10;
        }

        public void setTrimPathStart(float f10) {
            this.f38167i = f10;
        }
    }

    /* JADX INFO: compiled from: VectorDrawableCompat.java */
    public static class d extends e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Matrix f38173a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final ArrayList<e> f38174b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public float f38175c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public float f38176d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public float f38177e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public float f38178f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public float f38179g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public float f38180h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public float f38181i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final Matrix f38182j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public String f38183k;

        public d() {
            super();
            this.f38173a = new Matrix();
            this.f38174b = new ArrayList<>();
            this.f38175c = 0.0f;
            this.f38176d = 0.0f;
            this.f38177e = 0.0f;
            this.f38178f = 1.0f;
            this.f38179g = 1.0f;
            this.f38180h = 0.0f;
            this.f38181i = 0.0f;
            this.f38182j = new Matrix();
            this.f38183k = null;
        }

        public d(d dVar, p080f0.a<String, Object> aVar) {
            f bVar;
            super();
            this.f38173a = new Matrix();
            this.f38174b = new ArrayList<>();
            this.f38175c = 0.0f;
            this.f38176d = 0.0f;
            this.f38177e = 0.0f;
            this.f38178f = 1.0f;
            this.f38179g = 1.0f;
            this.f38180h = 0.0f;
            this.f38181i = 0.0f;
            Matrix matrix = new Matrix();
            this.f38182j = matrix;
            this.f38183k = null;
            this.f38175c = dVar.f38175c;
            this.f38176d = dVar.f38176d;
            this.f38177e = dVar.f38177e;
            this.f38178f = dVar.f38178f;
            this.f38179g = dVar.f38179g;
            this.f38180h = dVar.f38180h;
            this.f38181i = dVar.f38181i;
            String str = dVar.f38183k;
            this.f38183k = str;
            if (str != null) {
                aVar.put(str, this);
            }
            matrix.set(dVar.f38182j);
            ArrayList<e> arrayList = dVar.f38174b;
            for (int i10 = 0; i10 < arrayList.size(); i10++) {
                e eVar = arrayList.get(i10);
                if (eVar instanceof d) {
                    this.f38174b.add(new d((d) eVar, aVar));
                } else {
                    if (eVar instanceof c) {
                        bVar = new c((c) eVar);
                    } else {
                        if (!(eVar instanceof b)) {
                            throw new IllegalStateException("Unknown object in the tree!");
                        }
                        bVar = new b((b) eVar);
                    }
                    this.f38174b.add(bVar);
                    String str2 = bVar.f38185b;
                    if (str2 != null) {
                        aVar.put(str2, bVar);
                    }
                }
            }
        }

        @Override // z1.g.e
        public final boolean a() {
            int i10 = 0;
            while (true) {
                ArrayList<e> arrayList = this.f38174b;
                if (i10 >= arrayList.size()) {
                    return false;
                }
                if (arrayList.get(i10).a()) {
                    return true;
                }
                i10++;
            }
        }

        @Override // z1.g.e
        public final boolean b(int[] iArr) {
            int i10 = 0;
            boolean zB = false;
            while (true) {
                ArrayList<e> arrayList = this.f38174b;
                if (i10 >= arrayList.size()) {
                    return zB;
                }
                zB |= arrayList.get(i10).b(iArr);
                i10++;
            }
        }

        public final void c() {
            Matrix matrix = this.f38182j;
            matrix.reset();
            matrix.postTranslate(-this.f38176d, -this.f38177e);
            matrix.postScale(this.f38178f, this.f38179g);
            matrix.postRotate(this.f38175c, 0.0f, 0.0f);
            matrix.postTranslate(this.f38180h + this.f38176d, this.f38181i + this.f38177e);
        }

        public String getGroupName() {
            return this.f38183k;
        }

        public Matrix getLocalMatrix() {
            return this.f38182j;
        }

        public float getPivotX() {
            return this.f38176d;
        }

        public float getPivotY() {
            return this.f38177e;
        }

        public float getRotation() {
            return this.f38175c;
        }

        public float getScaleX() {
            return this.f38178f;
        }

        public float getScaleY() {
            return this.f38179g;
        }

        public float getTranslateX() {
            return this.f38180h;
        }

        public float getTranslateY() {
            return this.f38181i;
        }

        public void setPivotX(float f10) {
            if (f10 != this.f38176d) {
                this.f38176d = f10;
                c();
            }
        }

        public void setPivotY(float f10) {
            if (f10 != this.f38177e) {
                this.f38177e = f10;
                c();
            }
        }

        public void setRotation(float f10) {
            if (f10 != this.f38175c) {
                this.f38175c = f10;
                c();
            }
        }

        public void setScaleX(float f10) {
            if (f10 != this.f38178f) {
                this.f38178f = f10;
                c();
            }
        }

        public void setScaleY(float f10) {
            if (f10 != this.f38179g) {
                this.f38179g = f10;
                c();
            }
        }

        public void setTranslateX(float f10) {
            if (f10 != this.f38180h) {
                this.f38180h = f10;
                c();
            }
        }

        public void setTranslateY(float f10) {
            if (f10 != this.f38181i) {
                this.f38181i = f10;
                c();
            }
        }
    }

    /* JADX INFO: compiled from: VectorDrawableCompat.java */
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

    /* JADX INFO: compiled from: VectorDrawableCompat.java */
    public static abstract class f extends e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public u0.d.b[] f38184a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f38185b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f38186c;

        public f() {
            super();
            this.f38184a = null;
            this.f38186c = 0;
        }

        public f(f fVar) {
            super();
            this.f38184a = null;
            this.f38186c = 0;
            this.f38185b = fVar.f38185b;
            this.f38184a = p318u0.d.c(fVar.f38184a);
        }

        public u0.d.b[] getPathData() {
            return this.f38184a;
        }

        public String getPathName() {
            return this.f38185b;
        }

        public void setPathData(u0.d.b[] bVarArr) {
            u0.d.b[] bVarArr2 = this.f38184a;
            boolean z10 = false;
            if (bVarArr2 != null && bVarArr != null && bVarArr2.length == bVarArr.length) {
                int i10 = 0;
                while (true) {
                    if (i10 >= bVarArr2.length) {
                        z10 = true;
                        break;
                    }
                    u0.d.b bVar = bVarArr2[i10];
                    char c10 = bVar.f36482a;
                    u0.d.b bVar2 = bVarArr[i10];
                    if (c10 != bVar2.f36482a || bVar.f36483b.length != bVar2.f36483b.length) {
                        break;
                    } else {
                        i10++;
                    }
                }
            }
            if (!z10) {
                this.f38184a = p318u0.d.c(bVarArr);
                return;
            }
            u0.d.b[] bVarArr3 = this.f38184a;
            for (int i11 = 0; i11 < bVarArr.length; i11++) {
                bVarArr3[i11].f36482a = bVarArr[i11].f36482a;
                int i12 = 0;
                while (true) {
                    float[] fArr = bVarArr[i11].f36483b;
                    if (i12 < fArr.length) {
                        bVarArr3[i11].f36483b[i12] = fArr[i12];
                        i12++;
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: z1.g$g, reason: collision with other inner class name */
    /* JADX INFO: compiled from: VectorDrawableCompat.java */
    public static class C0508g {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public static final Matrix f38187p = new Matrix();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Path f38188a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Path f38189b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Matrix f38190c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public Paint f38191d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public Paint f38192e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public PathMeasure f38193f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final d f38194g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public float f38195h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public float f38196i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public float f38197j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public float f38198k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public int f38199l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public String f38200m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public Boolean f38201n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public final p080f0.a<String, Object> f38202o;

        public C0508g() {
            this.f38190c = new Matrix();
            this.f38195h = 0.0f;
            this.f38196i = 0.0f;
            this.f38197j = 0.0f;
            this.f38198k = 0.0f;
            this.f38199l = C2606t1.f25309c;
            this.f38200m = null;
            this.f38201n = null;
            this.f38202o = new p080f0.a<>();
            this.f38194g = new d();
            this.f38188a = new Path();
            this.f38189b = new Path();
        }

        public C0508g(C0508g c0508g) {
            this.f38190c = new Matrix();
            this.f38195h = 0.0f;
            this.f38196i = 0.0f;
            this.f38197j = 0.0f;
            this.f38198k = 0.0f;
            this.f38199l = C2606t1.f25309c;
            this.f38200m = null;
            this.f38201n = null;
            p080f0.a<String, Object> aVar = new p080f0.a<>();
            this.f38202o = aVar;
            this.f38194g = new d(c0508g.f38194g, aVar);
            this.f38188a = new Path(c0508g.f38188a);
            this.f38189b = new Path(c0508g.f38189b);
            this.f38195h = c0508g.f38195h;
            this.f38196i = c0508g.f38196i;
            this.f38197j = c0508g.f38197j;
            this.f38198k = c0508g.f38198k;
            this.f38199l = c0508g.f38199l;
            this.f38200m = c0508g.f38200m;
            String str = c0508g.f38200m;
            if (str != null) {
                aVar.put(str, this);
            }
            this.f38201n = c0508g.f38201n;
        }

        /* JADX WARN: Code duplicated, block: B:46:0x0137  */
        /* JADX WARN: Code duplicated, block: B:50:0x0144  */
        /* JADX WARN: Code duplicated, block: B:52:0x0148  */
        /* JADX WARN: Code duplicated, block: B:55:0x015b  */
        /* JADX WARN: Code duplicated, block: B:56:0x016c  */
        /* JADX WARN: Code duplicated, block: B:59:0x018d  */
        /* JADX WARN: Code duplicated, block: B:60:0x0190  */
        /* JADX WARN: Code duplicated, block: B:67:0x01a3  */
        /* JADX WARN: Code duplicated, block: B:69:0x01a7  */
        /* JADX WARN: Code duplicated, block: B:72:0x01ba  */
        /* JADX WARN: Code duplicated, block: B:75:0x01c1  */
        /* JADX WARN: Code duplicated, block: B:78:0x01cd  */
        /* JADX WARN: Code duplicated, block: B:79:0x01de  */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r11v0 */
        /* JADX WARN: Type inference failed for: r11v1, types: [boolean] */
        /* JADX WARN: Type inference failed for: r11v16 */
        /* JADX WARN: Type inference failed for: r5v12 */
        /* JADX WARN: Type inference failed for: r5v13 */
        /* JADX WARN: Type inference failed for: r5v23 */
        /* JADX WARN: Type inference failed for: r9v8, types: [android.graphics.PathMeasure] */
        public final void a(d dVar, Matrix matrix, Canvas canvas, int i10, int i11) {
            int i12;
            float f10;
            float f11;
            p302t0.d dVar2;
            ?? r10;
            p302t0.d dVar3;
            Paint paint;
            Paint.Join join;
            Paint.Cap cap;
            Shader shader;
            Paint paint2;
            Shader shader2;
            Path.FillType fillType;
            int i13 = 1;
            dVar.f38173a.set(matrix);
            Matrix matrix2 = dVar.f38173a;
            matrix2.preConcat(dVar.f38182j);
            canvas.save();
            ?? r11 = 0;
            int i14 = 0;
            while (true) {
                ArrayList<e> arrayList = dVar.f38174b;
                if (i14 >= arrayList.size()) {
                    canvas.restore();
                    return;
                }
                e eVar = arrayList.get(i14);
                if (eVar instanceof d) {
                    a((d) eVar, matrix2, canvas, i10, i11);
                    i12 = i13;
                } else if (eVar instanceof f) {
                    f fVar = (f) eVar;
                    float f12 = i10 / this.f38197j;
                    float f13 = i11 / this.f38198k;
                    float fMin = Math.min(f12, f13);
                    Matrix matrix3 = this.f38190c;
                    matrix3.set(matrix2);
                    matrix3.postScale(f12, f13);
                    float[] fArr = {0.0f, 1.0f, 1.0f, 0.0f};
                    matrix2.mapVectors(fArr);
                    float fHypot = (float) Math.hypot(fArr[r11], fArr[i13]);
                    float fHypot2 = (float) Math.hypot(fArr[2], fArr[3]);
                    float f14 = (fArr[r11] * fArr[3]) - (fArr[1] * fArr[2]);
                    float fMax = Math.max(fHypot, fHypot2);
                    float fAbs = fMax > 0.0f ? Math.abs(f14) / fMax : 0.0f;
                    if (fAbs != 0.0f) {
                        Path path = this.f38188a;
                        fVar.getClass();
                        path.reset();
                        u0.d.b[] bVarArr = fVar.f38184a;
                        if (bVarArr != null) {
                            u0.d.b.b(bVarArr, path);
                        }
                        Path path2 = this.f38189b;
                        path2.reset();
                        if (fVar instanceof b) {
                            path2.setFillType(fVar.f38186c == 0 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD);
                            path2.addPath(path, matrix3);
                            canvas.clipPath(path2);
                        } else {
                            c cVar = (c) fVar;
                            float f15 = cVar.f38167i;
                            if (f15 == 0.0f) {
                                f10 = 1.0f;
                                if (cVar.f38168j != 1.0f) {
                                }
                                path2.addPath(path, matrix3);
                                dVar2 = cVar.f38164f;
                                if (dVar2.f35986a != null && dVar2.f35988c == 0) {
                                    r10 = r11;
                                } else {
                                    r10 = 1;
                                }
                                if (r10 != 0) {
                                    if (this.f38192e == null) {
                                        Paint paint3 = new Paint(1);
                                        this.f38192e = paint3;
                                        paint3.setStyle(Paint.Style.FILL);
                                    }
                                    paint2 = this.f38192e;
                                    shader2 = dVar2.f35986a;
                                    if (shader2 != null) {
                                        shader2.setLocalMatrix(matrix3);
                                        paint2.setShader(shader2);
                                        paint2.setAlpha(Math.round(cVar.f38166h * 255.0f));
                                    } else {
                                        paint2.setShader(null);
                                        paint2.setAlpha(C2606t1.f25309c);
                                        int i15 = dVar2.f35988c;
                                        float f16 = cVar.f38166h;
                                        PorterDuff.Mode mode = g.f38153j;
                                        paint2.setColor((i15 & 16777215) | (((int) (Color.alpha(i15) * f16)) << 24));
                                    }
                                    paint2.setColorFilter(null);
                                    if (cVar.f38186c == 0) {
                                        fillType = Path.FillType.WINDING;
                                    } else {
                                        fillType = Path.FillType.EVEN_ODD;
                                    }
                                    path2.setFillType(fillType);
                                    canvas.drawPath(path2, paint2);
                                }
                                dVar3 = cVar.f38162d;
                                if (dVar3.f35986a == null || dVar3.f35988c != 0) {
                                    if (this.f38191d == null) {
                                        Paint paint4 = new Paint(1);
                                        this.f38191d = paint4;
                                        paint4.setStyle(Paint.Style.STROKE);
                                    }
                                    paint = this.f38191d;
                                    join = cVar.f38171m;
                                    if (join != null) {
                                        paint.setStrokeJoin(join);
                                    }
                                    cap = cVar.f38170l;
                                    if (cap != null) {
                                        paint.setStrokeCap(cap);
                                    }
                                    paint.setStrokeMiter(cVar.f38172n);
                                    shader = dVar3.f35986a;
                                    if (shader != null) {
                                        shader.setLocalMatrix(matrix3);
                                        paint.setShader(shader);
                                        paint.setAlpha(Math.round(cVar.f38165g * 255.0f));
                                    } else {
                                        paint.setShader(null);
                                        paint.setAlpha(C2606t1.f25309c);
                                        int i16 = dVar3.f35988c;
                                        float f17 = cVar.f38165g;
                                        PorterDuff.Mode mode2 = g.f38153j;
                                        paint.setColor((i16 & 16777215) | (((int) (Color.alpha(i16) * f17)) << 24));
                                    }
                                    paint.setColorFilter(null);
                                    paint.setStrokeWidth(cVar.f38163e * fAbs * fMin);
                                    canvas.drawPath(path2, paint);
                                }
                            } else {
                                f10 = 1.0f;
                            }
                            float f18 = cVar.f38169k;
                            float f19 = (f15 + f18) % f10;
                            float f20 = (cVar.f38168j + f18) % f10;
                            if (this.f38193f == null) {
                                this.f38193f = new PathMeasure();
                            }
                            this.f38193f.setPath(path, r11);
                            float length = this.f38193f.getLength();
                            float f21 = f19 * length;
                            float f22 = f20 * length;
                            path.reset();
                            if (f21 > f22) {
                                this.f38193f.getSegment(f21, length, path, true);
                                f11 = 0.0f;
                                this.f38193f.getSegment(0.0f, f22, path, true);
                            } else {
                                f11 = 0.0f;
                                this.f38193f.getSegment(f21, f22, path, true);
                            }
                            path.rLineTo(f11, f11);
                            path2.addPath(path, matrix3);
                            dVar2 = cVar.f38164f;
                            if (dVar2.f35986a != null) {
                                r10 = 1;
                            } else {
                                r10 = r11;
                            }
                            if (r10 != 0) {
                                if (this.f38192e == null) {
                                    Paint paint5 = new Paint(1);
                                    this.f38192e = paint5;
                                    paint5.setStyle(Paint.Style.FILL);
                                }
                                paint2 = this.f38192e;
                                shader2 = dVar2.f35986a;
                                if (shader2 != null) {
                                    shader2.setLocalMatrix(matrix3);
                                    paint2.setShader(shader2);
                                    paint2.setAlpha(Math.round(cVar.f38166h * 255.0f));
                                } else {
                                    paint2.setShader(null);
                                    paint2.setAlpha(C2606t1.f25309c);
                                    int i17 = dVar2.f35988c;
                                    float f110 = cVar.f38166h;
                                    PorterDuff.Mode mode3 = g.f38153j;
                                    paint2.setColor((i17 & 16777215) | (((int) (Color.alpha(i17) * f110)) << 24));
                                }
                                paint2.setColorFilter(null);
                                if (cVar.f38186c == 0) {
                                    fillType = Path.FillType.WINDING;
                                } else {
                                    fillType = Path.FillType.EVEN_ODD;
                                }
                                path2.setFillType(fillType);
                                canvas.drawPath(path2, paint2);
                            }
                            dVar3 = cVar.f38162d;
                            if (dVar3.f35986a == null) {
                                if (this.f38191d == null) {
                                    Paint paint6 = new Paint(1);
                                    this.f38191d = paint6;
                                    paint6.setStyle(Paint.Style.STROKE);
                                }
                                paint = this.f38191d;
                                join = cVar.f38171m;
                                if (join != null) {
                                    paint.setStrokeJoin(join);
                                }
                                cap = cVar.f38170l;
                                if (cap != null) {
                                    paint.setStrokeCap(cap);
                                }
                                paint.setStrokeMiter(cVar.f38172n);
                                shader = dVar3.f35986a;
                                if (shader != null) {
                                    shader.setLocalMatrix(matrix3);
                                    paint.setShader(shader);
                                    paint.setAlpha(Math.round(cVar.f38165g * 255.0f));
                                } else {
                                    paint.setShader(null);
                                    paint.setAlpha(C2606t1.f25309c);
                                    int i18 = dVar3.f35988c;
                                    float f111 = cVar.f38165g;
                                    PorterDuff.Mode mode4 = g.f38153j;
                                    paint.setColor((i18 & 16777215) | (((int) (Color.alpha(i18) * f111)) << 24));
                                }
                                paint.setColorFilter(null);
                                paint.setStrokeWidth(cVar.f38163e * fAbs * fMin);
                                canvas.drawPath(path2, paint);
                            } else {
                                if (this.f38191d == null) {
                                    Paint paint7 = new Paint(1);
                                    this.f38191d = paint7;
                                    paint7.setStyle(Paint.Style.STROKE);
                                }
                                paint = this.f38191d;
                                join = cVar.f38171m;
                                if (join != null) {
                                    paint.setStrokeJoin(join);
                                }
                                cap = cVar.f38170l;
                                if (cap != null) {
                                    paint.setStrokeCap(cap);
                                }
                                paint.setStrokeMiter(cVar.f38172n);
                                shader = dVar3.f35986a;
                                if (shader != null) {
                                    shader.setLocalMatrix(matrix3);
                                    paint.setShader(shader);
                                    paint.setAlpha(Math.round(cVar.f38165g * 255.0f));
                                } else {
                                    paint.setShader(null);
                                    paint.setAlpha(C2606t1.f25309c);
                                    int i19 = dVar3.f35988c;
                                    float f112 = cVar.f38165g;
                                    PorterDuff.Mode mode5 = g.f38153j;
                                    paint.setColor((i19 & 16777215) | (((int) (Color.alpha(i19) * f112)) << 24));
                                }
                                paint.setColorFilter(null);
                                paint.setStrokeWidth(cVar.f38163e * fAbs * fMin);
                                canvas.drawPath(path2, paint);
                            }
                        }
                    }
                    i12 = 1;
                } else {
                    i12 = i13;
                }
                i14 += i12;
                i13 = i12;
                matrix2 = matrix2;
                r11 = 0;
            }
        }

        public float getAlpha() {
            return getRootAlpha() / 255.0f;
        }

        public int getRootAlpha() {
            return this.f38199l;
        }

        public void setAlpha(float f10) {
            setRootAlpha((int) (f10 * 255.0f));
        }

        public void setRootAlpha(int i10) {
            this.f38199l = i10;
        }
    }

    /* JADX INFO: compiled from: VectorDrawableCompat.java */
    public static class h extends Drawable.ConstantState {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f38203a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public C0508g f38204b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public ColorStateList f38205c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public PorterDuff.Mode f38206d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f38207e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public Bitmap f38208f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public ColorStateList f38209g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public PorterDuff.Mode f38210h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f38211i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public boolean f38212j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public boolean f38213k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public Paint f38214l;

        public h() {
            this.f38205c = null;
            this.f38206d = g.f38153j;
            this.f38204b = new C0508g();
        }

        public h(h hVar) {
            this.f38205c = null;
            this.f38206d = g.f38153j;
            if (hVar != null) {
                this.f38203a = hVar.f38203a;
                C0508g c0508g = new C0508g(hVar.f38204b);
                this.f38204b = c0508g;
                if (hVar.f38204b.f38192e != null) {
                    c0508g.f38192e = new Paint(hVar.f38204b.f38192e);
                }
                if (hVar.f38204b.f38191d != null) {
                    this.f38204b.f38191d = new Paint(hVar.f38204b.f38191d);
                }
                this.f38205c = hVar.f38205c;
                this.f38206d = hVar.f38206d;
                this.f38207e = hVar.f38207e;
            }
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return this.f38203a;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        @NonNull
        public final Drawable newDrawable() {
            return new g(this);
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        @NonNull
        public final Drawable newDrawable(Resources resources) {
            return new g(this);
        }
    }

    /* JADX INFO: compiled from: VectorDrawableCompat.java */
    public static class i extends Drawable.ConstantState {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Drawable.ConstantState f38215a;

        public i(Drawable.ConstantState constantState) {
            this.f38215a = constantState;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public final boolean canApplyTheme() {
            return this.f38215a.canApplyTheme();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return this.f38215a.getChangingConfigurations();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public final Drawable newDrawable() {
            g gVar = new g();
            gVar.f38152a = (VectorDrawable) this.f38215a.newDrawable();
            return gVar;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public final Drawable newDrawable(Resources resources) {
            g gVar = new g();
            gVar.f38152a = (VectorDrawable) this.f38215a.newDrawable(resources);
            return gVar;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public final Drawable newDrawable(Resources resources, Resources.Theme theme) {
            g gVar = new g();
            gVar.f38152a = (VectorDrawable) this.f38215a.newDrawable(resources, theme);
            return gVar;
        }
    }

    public g() {
        this.f38158f = true;
        this.f38159g = new float[9];
        this.f38160h = new Matrix();
        this.f38161i = new Rect();
        this.f38154b = new h();
    }

    public g(@NonNull h hVar) {
        this.f38158f = true;
        this.f38159g = new float[9];
        this.f38160h = new Matrix();
        this.f38161i = new Rect();
        this.f38154b = hVar;
        this.f38155c = a(hVar.f38205c, hVar.f38206d);
    }

    public final PorterDuffColorFilter a(ColorStateList colorStateList, PorterDuff.Mode mode) {
        if (colorStateList == null || mode == null) {
            return null;
        }
        return new PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), mode);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean canApplyTheme() {
        Drawable drawable = this.f38152a;
        if (drawable == null) {
            return false;
        }
        p334v0.a.C0478a.b(drawable);
        return false;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Paint paint;
        Drawable drawable = this.f38152a;
        if (drawable != null) {
            drawable.draw(canvas);
            return;
        }
        Rect rect = this.f38161i;
        copyBounds(rect);
        if (rect.width() <= 0 || rect.height() <= 0) {
            return;
        }
        ColorFilter colorFilter = this.f38156d;
        if (colorFilter == null) {
            colorFilter = this.f38155c;
        }
        Matrix matrix = this.f38160h;
        canvas.getMatrix(matrix);
        float[] fArr = this.f38159g;
        matrix.getValues(fArr);
        float fAbs = Math.abs(fArr[0]);
        float fAbs2 = Math.abs(fArr[4]);
        float fAbs3 = Math.abs(fArr[1]);
        float fAbs4 = Math.abs(fArr[3]);
        if (fAbs3 != 0.0f || fAbs4 != 0.0f) {
            fAbs = 1.0f;
            fAbs2 = 1.0f;
        }
        int iWidth = (int) (rect.width() * fAbs);
        int iHeight = (int) (rect.height() * fAbs2);
        int iMin = Math.min(2048, iWidth);
        int iMin2 = Math.min(2048, iHeight);
        if (iMin <= 0 || iMin2 <= 0) {
            return;
        }
        int iSave = canvas.save();
        canvas.translate(rect.left, rect.top);
        if (isAutoMirrored() && v0.a.b.a(this) == 1) {
            canvas.translate(rect.width(), 0.0f);
            canvas.scale(-1.0f, 1.0f);
        }
        rect.offsetTo(0, 0);
        h hVar = this.f38154b;
        Bitmap bitmap = hVar.f38208f;
        if (bitmap == null || iMin != bitmap.getWidth() || iMin2 != hVar.f38208f.getHeight()) {
            hVar.f38208f = Bitmap.createBitmap(iMin, iMin2, Bitmap.Config.ARGB_8888);
            hVar.f38213k = true;
        }
        if (this.f38158f) {
            h hVar2 = this.f38154b;
            if (hVar2.f38213k || hVar2.f38209g != hVar2.f38205c || hVar2.f38210h != hVar2.f38206d || hVar2.f38212j != hVar2.f38207e || hVar2.f38211i != hVar2.f38204b.getRootAlpha()) {
                h hVar3 = this.f38154b;
                hVar3.f38208f.eraseColor(0);
                Canvas canvas2 = new Canvas(hVar3.f38208f);
                C0508g c0508g = hVar3.f38204b;
                c0508g.a(c0508g.f38194g, C0508g.f38187p, canvas2, iMin, iMin2);
                h hVar4 = this.f38154b;
                hVar4.f38209g = hVar4.f38205c;
                hVar4.f38210h = hVar4.f38206d;
                hVar4.f38211i = hVar4.f38204b.getRootAlpha();
                hVar4.f38212j = hVar4.f38207e;
                hVar4.f38213k = false;
            }
        } else {
            h hVar5 = this.f38154b;
            hVar5.f38208f.eraseColor(0);
            Canvas canvas3 = new Canvas(hVar5.f38208f);
            C0508g c0508g2 = hVar5.f38204b;
            c0508g2.a(c0508g2.f38194g, C0508g.f38187p, canvas3, iMin, iMin2);
        }
        h hVar6 = this.f38154b;
        if (hVar6.f38204b.getRootAlpha() >= 255 && colorFilter == null) {
            paint = null;
        } else {
            if (hVar6.f38214l == null) {
                Paint paint2 = new Paint();
                hVar6.f38214l = paint2;
                paint2.setFilterBitmap(true);
            }
            hVar6.f38214l.setAlpha(hVar6.f38204b.getRootAlpha());
            hVar6.f38214l.setColorFilter(colorFilter);
            paint = hVar6.f38214l;
        }
        canvas.drawBitmap(hVar6.f38208f, (Rect) null, rect, paint);
        canvas.restoreToCount(iSave);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        Drawable drawable = this.f38152a;
        return drawable != null ? drawable.getAlpha() : this.f38154b.f38204b.getRootAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getChangingConfigurations() {
        Drawable drawable = this.f38152a;
        return drawable != null ? drawable.getChangingConfigurations() : super.getChangingConfigurations() | this.f38154b.getChangingConfigurations();
    }

    @Override // android.graphics.drawable.Drawable
    public final ColorFilter getColorFilter() {
        Drawable drawable = this.f38152a;
        return drawable != null ? p334v0.a.C0478a.c(drawable) : this.f38156d;
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        if (this.f38152a != null) {
            return new i(this.f38152a.getConstantState());
        }
        this.f38154b.f38203a = getChangingConfigurations();
        return this.f38154b;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        Drawable drawable = this.f38152a;
        return drawable != null ? drawable.getIntrinsicHeight() : (int) this.f38154b.f38204b.f38196i;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        Drawable drawable = this.f38152a;
        return drawable != null ? drawable.getIntrinsicWidth() : (int) this.f38154b.f38204b.f38195h;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        Drawable drawable = this.f38152a;
        if (drawable != null) {
            return drawable.getOpacity();
        }
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet) throws XmlPullParserException, IOException {
        Drawable drawable = this.f38152a;
        if (drawable != null) {
            drawable.inflate(resources, xmlPullParser, attributeSet);
        } else {
            inflate(resources, xmlPullParser, attributeSet, null);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        C0508g c0508g;
        int i10;
        int i11;
        boolean z10;
        int i12;
        int i13;
        Drawable drawable = this.f38152a;
        if (drawable != null) {
            p334v0.a.C0478a.d(drawable, resources, xmlPullParser, attributeSet, theme);
            return;
        }
        h hVar = this.f38154b;
        hVar.f38204b = new C0508g();
        TypedArray typedArrayF = j.f(resources, theme, attributeSet, p398z1.a.f38132a);
        h hVar2 = this.f38154b;
        C0508g c0508g2 = hVar2.f38204b;
        int iC = j.c(typedArrayF, xmlPullParser, "tintMode", 6, -1);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        int i14 = 3;
        if (iC == 3) {
            mode = PorterDuff.Mode.SRC_OVER;
        } else if (iC != 5) {
            if (iC != 9) {
                switch (iC) {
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
        hVar2.f38206d = mode;
        int i15 = 1;
        ColorStateList colorStateListA = null;
        boolean z11 = false;
        if (j.e(xmlPullParser, "tint")) {
            TypedValue typedValue = new TypedValue();
            typedArrayF.getValue(1, typedValue);
            int i16 = typedValue.type;
            if (i16 == 2) {
                throw new UnsupportedOperationException("Failed to resolve attribute at index 1: " + typedValue);
            }
            if (i16 < 28 || i16 > 31) {
                Resources resources2 = typedArrayF.getResources();
                int resourceId = typedArrayF.getResourceId(1, 0);
                ThreadLocal<TypedValue> threadLocal = p302t0.c.f35985a;
                try {
                    colorStateListA = p302t0.c.a(resources2, resources2.getXml(resourceId), theme);
                } catch (Exception e10) {
                    Log.e("CSLCompat", "Failed to inflate ColorStateList.", e10);
                }
            } else {
                colorStateListA = ColorStateList.valueOf(typedValue.data);
            }
        }
        ColorStateList colorStateList = colorStateListA;
        if (colorStateList != null) {
            hVar2.f38205c = colorStateList;
        }
        boolean z12 = hVar2.f38207e;
        if (j.e(xmlPullParser, "autoMirrored")) {
            z12 = typedArrayF.getBoolean(5, z12);
        }
        hVar2.f38207e = z12;
        float f10 = c0508g2.f38197j;
        if (j.e(xmlPullParser, "viewportWidth")) {
            f10 = typedArrayF.getFloat(7, f10);
        }
        c0508g2.f38197j = f10;
        float f11 = c0508g2.f38198k;
        if (j.e(xmlPullParser, "viewportHeight")) {
            f11 = typedArrayF.getFloat(8, f11);
        }
        c0508g2.f38198k = f11;
        if (c0508g2.f38197j <= 0.0f) {
            throw new XmlPullParserException(typedArrayF.getPositionDescription() + "<vector> tag requires viewportWidth > 0");
        }
        if (f11 <= 0.0f) {
            throw new XmlPullParserException(typedArrayF.getPositionDescription() + "<vector> tag requires viewportHeight > 0");
        }
        c0508g2.f38195h = typedArrayF.getDimension(3, c0508g2.f38195h);
        float dimension = typedArrayF.getDimension(2, c0508g2.f38196i);
        c0508g2.f38196i = dimension;
        if (c0508g2.f38195h <= 0.0f) {
            throw new XmlPullParserException(typedArrayF.getPositionDescription() + "<vector> tag requires width > 0");
        }
        if (dimension <= 0.0f) {
            throw new XmlPullParserException(typedArrayF.getPositionDescription() + "<vector> tag requires height > 0");
        }
        float alpha = c0508g2.getAlpha();
        if (j.e(xmlPullParser, "alpha")) {
            alpha = typedArrayF.getFloat(4, alpha);
        }
        c0508g2.setAlpha(alpha);
        String string = typedArrayF.getString(0);
        if (string != null) {
            c0508g2.f38200m = string;
            c0508g2.f38202o.put(string, c0508g2);
        }
        typedArrayF.recycle();
        hVar.f38203a = getChangingConfigurations();
        hVar.f38213k = true;
        h hVar3 = this.f38154b;
        C0508g c0508g3 = hVar3.f38204b;
        ArrayDeque arrayDeque = new ArrayDeque();
        arrayDeque.push(c0508g3.f38194g);
        int eventType = xmlPullParser.getEventType();
        int depth = xmlPullParser.getDepth() + 1;
        boolean z13 = true;
        while (eventType != i15 && (xmlPullParser.getDepth() >= depth || eventType != i14)) {
            if (eventType == 2) {
                String name = xmlPullParser.getName();
                d dVar = (d) arrayDeque.peek();
                boolean zEquals = "path".equals(name);
                i10 = depth;
                p080f0.a<String, Object> aVar = c0508g3.f38202o;
                if (zEquals) {
                    c cVar = new c();
                    TypedArray typedArrayF2 = j.f(resources, theme, attributeSet, p398z1.a.f38134c);
                    if (j.e(xmlPullParser, "pathData")) {
                        String string2 = typedArrayF2.getString(0);
                        if (string2 != null) {
                            cVar.f38185b = string2;
                        }
                        String string3 = typedArrayF2.getString(2);
                        if (string3 != null) {
                            cVar.f38184a = p318u0.d.b(string3);
                        }
                        cVar.f38164f = j.b(typedArrayF2, xmlPullParser, theme, "fillColor", 1);
                        float f12 = cVar.f38166h;
                        if (j.e(xmlPullParser, "fillAlpha")) {
                            f12 = typedArrayF2.getFloat(12, f12);
                        }
                        cVar.f38166h = f12;
                        int i17 = !j.e(xmlPullParser, "strokeLineCap") ? -1 : typedArrayF2.getInt(8, -1);
                        Paint.Cap cap = cVar.f38170l;
                        if (i17 != 0) {
                            c0508g = c0508g3;
                            if (i17 == 1) {
                                cap = Paint.Cap.ROUND;
                            } else if (i17 == 2) {
                                cap = Paint.Cap.SQUARE;
                            }
                        } else {
                            c0508g = c0508g3;
                            cap = Paint.Cap.BUTT;
                        }
                        cVar.f38170l = cap;
                        int i18 = !j.e(xmlPullParser, "strokeLineJoin") ? -1 : typedArrayF2.getInt(9, -1);
                        Paint.Join join = cVar.f38171m;
                        if (i18 == 0) {
                            join = Paint.Join.MITER;
                        } else if (i18 == 1) {
                            join = Paint.Join.ROUND;
                        } else if (i18 == 2) {
                            join = Paint.Join.BEVEL;
                        }
                        cVar.f38171m = join;
                        float f13 = cVar.f38172n;
                        if (j.e(xmlPullParser, "strokeMiterLimit")) {
                            f13 = typedArrayF2.getFloat(10, f13);
                        }
                        cVar.f38172n = f13;
                        cVar.f38162d = j.b(typedArrayF2, xmlPullParser, theme, "strokeColor", 3);
                        float f14 = cVar.f38165g;
                        if (j.e(xmlPullParser, "strokeAlpha")) {
                            f14 = typedArrayF2.getFloat(11, f14);
                        }
                        cVar.f38165g = f14;
                        float f15 = cVar.f38163e;
                        if (j.e(xmlPullParser, "strokeWidth")) {
                            f15 = typedArrayF2.getFloat(4, f15);
                        }
                        cVar.f38163e = f15;
                        float f16 = cVar.f38168j;
                        if (j.e(xmlPullParser, "trimPathEnd")) {
                            f16 = typedArrayF2.getFloat(6, f16);
                        }
                        cVar.f38168j = f16;
                        float f17 = cVar.f38169k;
                        if (j.e(xmlPullParser, "trimPathOffset")) {
                            f17 = typedArrayF2.getFloat(7, f17);
                        }
                        cVar.f38169k = f17;
                        float f18 = cVar.f38167i;
                        if (j.e(xmlPullParser, "trimPathStart")) {
                            f18 = typedArrayF2.getFloat(5, f18);
                        }
                        cVar.f38167i = f18;
                        int i19 = cVar.f38186c;
                        if (j.e(xmlPullParser, "fillType")) {
                            i19 = typedArrayF2.getInt(13, i19);
                        }
                        cVar.f38186c = i19;
                    } else {
                        c0508g = c0508g3;
                    }
                    typedArrayF2.recycle();
                    dVar.f38174b.add(cVar);
                    if (cVar.getPathName() != null) {
                        aVar.put(cVar.getPathName(), cVar);
                    }
                    hVar3.f38203a = hVar3.f38203a;
                    z10 = false;
                    i13 = 1;
                    z13 = false;
                } else {
                    c0508g = c0508g3;
                    if ("clip-path".equals(name)) {
                        b bVar = new b();
                        if (j.e(xmlPullParser, "pathData")) {
                            TypedArray typedArrayF3 = j.f(resources, theme, attributeSet, p398z1.a.f38135d);
                            String string4 = typedArrayF3.getString(0);
                            if (string4 != null) {
                                bVar.f38185b = string4;
                            }
                            String string5 = typedArrayF3.getString(1);
                            if (string5 != null) {
                                bVar.f38184a = p318u0.d.b(string5);
                            }
                            bVar.f38186c = !j.e(xmlPullParser, "fillType") ? 0 : typedArrayF3.getInt(2, 0);
                            typedArrayF3.recycle();
                        }
                        dVar.f38174b.add(bVar);
                        if (bVar.getPathName() != null) {
                            aVar.put(bVar.getPathName(), bVar);
                        }
                        hVar3.f38203a = hVar3.f38203a;
                    } else if ("group".equals(name)) {
                        d dVar2 = new d();
                        TypedArray typedArrayF4 = j.f(resources, theme, attributeSet, p398z1.a.f38133b);
                        float f19 = dVar2.f38175c;
                        if (j.e(xmlPullParser, "rotation")) {
                            f19 = typedArrayF4.getFloat(5, f19);
                        }
                        dVar2.f38175c = f19;
                        i13 = 1;
                        dVar2.f38176d = typedArrayF4.getFloat(1, dVar2.f38176d);
                        dVar2.f38177e = typedArrayF4.getFloat(2, dVar2.f38177e);
                        float f20 = dVar2.f38178f;
                        if (j.e(xmlPullParser, "scaleX")) {
                            f20 = typedArrayF4.getFloat(3, f20);
                        }
                        dVar2.f38178f = f20;
                        float f21 = dVar2.f38179g;
                        if (j.e(xmlPullParser, "scaleY")) {
                            f21 = typedArrayF4.getFloat(4, f21);
                        }
                        dVar2.f38179g = f21;
                        float f22 = dVar2.f38180h;
                        if (j.e(xmlPullParser, "translateX")) {
                            f22 = typedArrayF4.getFloat(6, f22);
                        }
                        dVar2.f38180h = f22;
                        float f23 = dVar2.f38181i;
                        if (j.e(xmlPullParser, "translateY")) {
                            f23 = typedArrayF4.getFloat(7, f23);
                        }
                        dVar2.f38181i = f23;
                        z10 = false;
                        String string6 = typedArrayF4.getString(0);
                        if (string6 != null) {
                            dVar2.f38183k = string6;
                        }
                        dVar2.c();
                        typedArrayF4.recycle();
                        dVar.f38174b.add(dVar2);
                        arrayDeque.push(dVar2);
                        if (dVar2.getGroupName() != null) {
                            aVar.put(dVar2.getGroupName(), dVar2);
                        }
                        hVar3.f38203a = hVar3.f38203a;
                    }
                    z10 = false;
                    i13 = 1;
                }
                i11 = i13;
                i12 = 3;
            } else {
                c0508g = c0508g3;
                i10 = depth;
                i11 = i15;
                z10 = z11;
                i12 = 3;
                if (eventType == 3 && "group".equals(xmlPullParser.getName())) {
                    arrayDeque.pop();
                }
            }
            eventType = xmlPullParser.next();
            i14 = i12;
            i15 = i11;
            z11 = z10;
            depth = i10;
            c0508g3 = c0508g;
        }
        if (z13) {
            throw new XmlPullParserException("no path defined");
        }
        this.f38155c = a(hVar.f38205c, hVar.f38206d);
    }

    @Override // android.graphics.drawable.Drawable
    public final void invalidateSelf() {
        Drawable drawable = this.f38152a;
        if (drawable != null) {
            drawable.invalidateSelf();
        } else {
            super.invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isAutoMirrored() {
        Drawable drawable = this.f38152a;
        return drawable != null ? drawable.isAutoMirrored() : this.f38154b.f38207e;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
        ColorStateList colorStateList;
        Drawable drawable = this.f38152a;
        if (drawable != null) {
            return drawable.isStateful();
        }
        if (!super.isStateful()) {
            h hVar = this.f38154b;
            if (hVar != null) {
                C0508g c0508g = hVar.f38204b;
                if (c0508g.f38201n == null) {
                    c0508g.f38201n = Boolean.valueOf(c0508g.f38194g.a());
                }
                if (c0508g.f38201n.booleanValue() || ((colorStateList = this.f38154b.f38205c) != null && colorStateList.isStateful())) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable mutate() {
        Drawable drawable = this.f38152a;
        if (drawable != null) {
            drawable.mutate();
            return this;
        }
        if (!this.f38157e && super.mutate() == this) {
            this.f38154b = new h(this.f38154b);
            this.f38157e = true;
        }
        return this;
    }

    @Override // p398z1.f, android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        Drawable drawable = this.f38152a;
        if (drawable != null) {
            drawable.setBounds(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onStateChange(int[] iArr) {
        boolean z10;
        PorterDuff.Mode mode;
        Drawable drawable = this.f38152a;
        if (drawable != null) {
            return drawable.setState(iArr);
        }
        h hVar = this.f38154b;
        ColorStateList colorStateList = hVar.f38205c;
        if (colorStateList == null || (mode = hVar.f38206d) == null) {
            z10 = false;
        } else {
            this.f38155c = a(colorStateList, mode);
            invalidateSelf();
            z10 = true;
        }
        C0508g c0508g = hVar.f38204b;
        if (c0508g.f38201n == null) {
            c0508g.f38201n = Boolean.valueOf(c0508g.f38194g.a());
        }
        if (c0508g.f38201n.booleanValue()) {
            boolean zB = hVar.f38204b.f38194g.b(iArr);
            hVar.f38213k |= zB;
            if (zB) {
                invalidateSelf();
                return true;
            }
        }
        return z10;
    }

    @Override // android.graphics.drawable.Drawable
    public final void scheduleSelf(Runnable runnable, long j10) {
        Drawable drawable = this.f38152a;
        if (drawable != null) {
            drawable.scheduleSelf(runnable, j10);
        } else {
            super.scheduleSelf(runnable, j10);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i10) {
        Drawable drawable = this.f38152a;
        if (drawable != null) {
            drawable.setAlpha(i10);
        } else if (this.f38154b.f38204b.getRootAlpha() != i10) {
            this.f38154b.f38204b.setRootAlpha(i10);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAutoMirrored(boolean z10) {
        Drawable drawable = this.f38152a;
        if (drawable != null) {
            drawable.setAutoMirrored(z10);
        } else {
            this.f38154b.f38207e = z10;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        Drawable drawable = this.f38152a;
        if (drawable != null) {
            drawable.setColorFilter(colorFilter);
        } else {
            this.f38156d = colorFilter;
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTint(int i10) {
        Drawable drawable = this.f38152a;
        if (drawable != null) {
            p334v0.a.a(drawable, i10);
        } else {
            setTintList(ColorStateList.valueOf(i10));
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintList(ColorStateList colorStateList) {
        Drawable drawable = this.f38152a;
        if (drawable != null) {
            p334v0.a.C0478a.h(drawable, colorStateList);
            return;
        }
        h hVar = this.f38154b;
        if (hVar.f38205c != colorStateList) {
            hVar.f38205c = colorStateList;
            this.f38155c = a(colorStateList, hVar.f38206d);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintMode(PorterDuff.Mode mode) {
        Drawable drawable = this.f38152a;
        if (drawable != null) {
            p334v0.a.C0478a.i(drawable, mode);
            return;
        }
        h hVar = this.f38154b;
        if (hVar.f38206d != mode) {
            hVar.f38206d = mode;
            this.f38155c = a(hVar.f38205c, mode);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean setVisible(boolean z10, boolean z11) {
        Drawable drawable = this.f38152a;
        return drawable != null ? drawable.setVisible(z10, z11) : super.setVisible(z10, z11);
    }

    @Override // android.graphics.drawable.Drawable
    public final void unscheduleSelf(Runnable runnable) {
        Drawable drawable = this.f38152a;
        if (drawable != null) {
            drawable.unscheduleSelf(runnable);
        } else {
            super.unscheduleSelf(runnable);
        }
    }
}
