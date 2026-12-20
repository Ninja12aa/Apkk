package B6;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.Shader;
import androidx.annotation.NonNull;
import java.util.ArrayList;

/* JADX INFO: compiled from: ShapePath.java */
/* JADX INFO: loaded from: classes.dex */
public class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Deprecated
    public float f460a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Deprecated
    public float f461b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Deprecated
    public float f462c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Deprecated
    public float f463d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Deprecated
    public float f464e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Deprecated
    public float f465f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ArrayList f466g = new ArrayList();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ArrayList f467h = new ArrayList();

    /* JADX INFO: compiled from: ShapePath.java */
    public static class a extends f {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final c f468c;

        public a(c cVar) {
            this.f468c = cVar;
        }

        @Override // B6.o.f
        public final void a(Matrix matrix, @NonNull A6.a aVar, int i10, @NonNull Canvas canvas) {
            c cVar = this.f468c;
            float f10 = cVar.f477f;
            float f11 = cVar.f478g;
            RectF rectF = new RectF(cVar.f473b, cVar.f474c, cVar.f475d, cVar.f476e);
            aVar.getClass();
            boolean z10 = f11 < 0.0f;
            Path path = aVar.f145g;
            int[] iArr = A6.a.f137k;
            if (z10) {
                iArr[0] = 0;
                iArr[1] = aVar.f144f;
                iArr[2] = aVar.f143e;
                iArr[3] = aVar.f142d;
            } else {
                path.rewind();
                path.moveTo(rectF.centerX(), rectF.centerY());
                path.arcTo(rectF, f10, f11);
                path.close();
                float f12 = -i10;
                rectF.inset(f12, f12);
                iArr[0] = 0;
                iArr[1] = aVar.f142d;
                iArr[2] = aVar.f143e;
                iArr[3] = aVar.f144f;
            }
            float fWidth = rectF.width() / 2.0f;
            if (fWidth <= 0.0f) {
                return;
            }
            float f13 = 1.0f - (i10 / fWidth);
            float[] fArr = A6.a.f138l;
            fArr[1] = f13;
            fArr[2] = ((1.0f - f13) / 2.0f) + f13;
            RadialGradient radialGradient = new RadialGradient(rectF.centerX(), rectF.centerY(), fWidth, iArr, fArr, Shader.TileMode.CLAMP);
            Paint paint = aVar.f140b;
            paint.setShader(radialGradient);
            canvas.save();
            canvas.concat(matrix);
            canvas.scale(1.0f, rectF.height() / rectF.width());
            if (!z10) {
                canvas.clipPath(path, Region.Op.DIFFERENCE);
                canvas.drawPath(path, aVar.f146h);
            }
            canvas.drawArc(rectF, f10, f11, true, paint);
            canvas.restore();
        }
    }

    /* JADX INFO: compiled from: ShapePath.java */
    public static class b extends f {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final d f469c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final float f470d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final float f471e;

        public b(d dVar, float f10, float f11) {
            this.f469c = dVar;
            this.f470d = f10;
            this.f471e = f11;
        }

        @Override // B6.o.f
        public final void a(Matrix matrix, @NonNull A6.a aVar, int i10, @NonNull Canvas canvas) {
            d dVar = this.f469c;
            float f10 = dVar.f480c;
            float f11 = this.f471e;
            float f12 = dVar.f479b;
            float f13 = this.f470d;
            RectF rectF = new RectF(0.0f, 0.0f, (float) Math.hypot(f10 - f11, f12 - f13), 0.0f);
            Matrix matrix2 = this.f483a;
            matrix2.set(matrix);
            matrix2.preTranslate(f13, f11);
            matrix2.preRotate(b());
            aVar.getClass();
            rectF.bottom += i10;
            rectF.offset(0.0f, -i10);
            int[] iArr = A6.a.f135i;
            iArr[0] = aVar.f144f;
            iArr[1] = aVar.f143e;
            iArr[2] = aVar.f142d;
            Paint paint = aVar.f141c;
            float f14 = rectF.left;
            paint.setShader(new LinearGradient(f14, rectF.top, f14, rectF.bottom, iArr, A6.a.f136j, Shader.TileMode.CLAMP));
            canvas.save();
            canvas.concat(matrix2);
            canvas.drawRect(rectF, paint);
            canvas.restore();
        }

        public final float b() {
            d dVar = this.f469c;
            return (float) Math.toDegrees(Math.atan((dVar.f480c - this.f471e) / (dVar.f479b - this.f470d)));
        }
    }

    /* JADX INFO: compiled from: ShapePath.java */
    public static class c extends e {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final RectF f472h = new RectF();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Deprecated
        public final float f473b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @Deprecated
        public final float f474c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @Deprecated
        public final float f475d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @Deprecated
        public final float f476e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @Deprecated
        public float f477f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        @Deprecated
        public float f478g;

        public c(float f10, float f11, float f12, float f13) {
            this.f473b = f10;
            this.f474c = f11;
            this.f475d = f12;
            this.f476e = f13;
        }

        @Override // B6.o.e
        public final void a(@NonNull Matrix matrix, @NonNull Path path) {
            Matrix matrix2 = this.f481a;
            matrix.invert(matrix2);
            path.transform(matrix2);
            RectF rectF = f472h;
            rectF.set(this.f473b, this.f474c, this.f475d, this.f476e);
            path.arcTo(rectF, this.f477f, this.f478g, false);
            path.transform(matrix);
        }
    }

    /* JADX INFO: compiled from: ShapePath.java */
    public static class d extends e {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public float f479b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public float f480c;

        @Override // B6.o.e
        public final void a(@NonNull Matrix matrix, @NonNull Path path) {
            Matrix matrix2 = this.f481a;
            matrix.invert(matrix2);
            path.transform(matrix2);
            path.lineTo(this.f479b, this.f480c);
            path.transform(matrix);
        }
    }

    /* JADX INFO: compiled from: ShapePath.java */
    public static abstract class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Matrix f481a = new Matrix();

        public abstract void a(Matrix matrix, Path path);
    }

    /* JADX INFO: compiled from: ShapePath.java */
    public static abstract class f {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final Matrix f482b = new Matrix();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Matrix f483a = new Matrix();

        public abstract void a(Matrix matrix, A6.a aVar, int i10, Canvas canvas);
    }

    public o() {
        e(0.0f, 0.0f, 270.0f, 0.0f);
    }

    public o(float f10, float f11) {
        e(f10, f11, 270.0f, 0.0f);
    }

    public final void a(float f10, float f11, float f12, float f13, float f14, float f15) {
        c cVar = new c(f10, f11, f12, f13);
        cVar.f477f = f14;
        cVar.f478g = f15;
        this.f466g.add(cVar);
        a aVar = new a(cVar);
        float f16 = f14 + f15;
        boolean z10 = f15 < 0.0f;
        if (z10) {
            f14 = (f14 + 180.0f) % 360.0f;
        }
        float f17 = z10 ? (180.0f + f16) % 360.0f : f16;
        b(f14);
        this.f467h.add(aVar);
        this.f464e = f17;
        double d10 = f16;
        this.f462c = (((f12 - f10) / 2.0f) * ((float) Math.cos(Math.toRadians(d10)))) + ((f10 + f12) * 0.5f);
        this.f463d = (((f13 - f11) / 2.0f) * ((float) Math.sin(Math.toRadians(d10)))) + ((f11 + f13) * 0.5f);
    }

    public final void b(float f10) {
        float f11 = this.f464e;
        if (f11 == f10) {
            return;
        }
        float f12 = ((f10 - f11) + 360.0f) % 360.0f;
        if (f12 > 180.0f) {
            return;
        }
        float f13 = this.f462c;
        float f14 = this.f463d;
        c cVar = new c(f13, f14, f13, f14);
        cVar.f477f = this.f464e;
        cVar.f478g = f12;
        this.f467h.add(new a(cVar));
        this.f464e = f10;
    }

    public final void c(Matrix matrix, Path path) {
        ArrayList arrayList = this.f466g;
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            ((e) arrayList.get(i10)).a(matrix, path);
        }
    }

    public final void d(float f10, float f11) {
        d dVar = new d();
        dVar.f479b = f10;
        dVar.f480c = f11;
        this.f466g.add(dVar);
        b bVar = new b(dVar, this.f462c, this.f463d);
        float fB = bVar.b() + 270.0f;
        float fB2 = bVar.b() + 270.0f;
        b(fB);
        this.f467h.add(bVar);
        this.f464e = fB2;
        this.f462c = f10;
        this.f463d = f11;
    }

    public final void e(float f10, float f11, float f12, float f13) {
        this.f460a = f10;
        this.f461b = f11;
        this.f462c = f10;
        this.f463d = f11;
        this.f464e = f12;
        this.f465f = (f12 + f13) % 360.0f;
        this.f466g.clear();
        this.f467h.clear();
    }
}
