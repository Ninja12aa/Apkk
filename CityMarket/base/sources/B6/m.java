package B6;

import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.BitSet;

/* JADX INFO: compiled from: ShapeAppearancePathProvider.java */
/* JADX INFO: loaded from: classes.dex */
public class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final o[] f440a = new o[4];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Matrix[] f441b = new Matrix[4];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Matrix[] f442c = new Matrix[4];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final PointF f443d = new PointF();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Path f444e = new Path();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Path f445f = new Path();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final o f446g = new o();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float[] f447h = new float[2];

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final float[] f448i = new float[2];

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Path f449j = new Path();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Path f450k = new Path();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f451l = true;

    /* JADX INFO: compiled from: ShapeAppearancePathProvider.java */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final m f452a = new m();

        private a() {
        }
    }

    /* JADX INFO: compiled from: ShapeAppearancePathProvider.java */
    public interface b {
    }

    /* JADX INFO: compiled from: ShapeAppearancePathProvider.java */
    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NonNull
        public final l f453a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NonNull
        public final Path f454b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @NonNull
        public final RectF f455c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final b f456d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final float f457e;

        public c(@NonNull l lVar, float f10, RectF rectF, b bVar, Path path) {
            this.f456d = bVar;
            this.f453a = lVar;
            this.f457e = f10;
            this.f455c = rectF;
            this.f454b = path;
        }
    }

    public m() {
        for (int i10 = 0; i10 < 4; i10++) {
            this.f440a[i10] = new o();
            this.f441b[i10] = new Matrix();
            this.f442c[i10] = new Matrix();
        }
    }

    public final void a(l lVar, float f10, RectF rectF, g.a aVar, @NonNull Path path) {
        Matrix[] matrixArr;
        Matrix[] matrixArr2;
        o[] oVarArr;
        char c10;
        int i10;
        float[] fArr;
        float f11;
        RectF rectF2;
        l lVar2;
        f fVar;
        Path path2;
        Path path3;
        B6.c cVar;
        d dVar;
        m mVar = this;
        path.rewind();
        Path path4 = mVar.f444e;
        path4.rewind();
        Path path5 = mVar.f445f;
        path5.rewind();
        path5.addRect(rectF, Path.Direction.CW);
        c cVar2 = new c(lVar, f10, rectF, aVar, path);
        int i11 = 0;
        while (true) {
            matrixArr = mVar.f442c;
            matrixArr2 = mVar.f441b;
            oVarArr = mVar.f440a;
            c10 = 1;
            fArr = mVar.f447h;
            f11 = cVar2.f457e;
            rectF2 = cVar2.f455c;
            lVar2 = cVar2.f453a;
            if (i11 >= 4) {
                break;
            }
            if (i11 == 1) {
                cVar = lVar2.f422g;
            } else if (i11 != 2) {
                cVar = i11 != 3 ? lVar2.f421f : lVar2.f420e;
            } else {
                cVar = lVar2.f423h;
            }
            if (i11 == 1) {
                dVar = lVar2.f418c;
            } else if (i11 != 2) {
                dVar = i11 != 3 ? lVar2.f417b : lVar2.f416a;
            } else {
                dVar = lVar2.f419d;
            }
            o oVar = oVarArr[i11];
            dVar.getClass();
            dVar.a(oVar, f11, cVar.a(rectF2));
            int i12 = i11 + 1;
            float f12 = (i12 % 4) * 90;
            matrixArr2[i11].reset();
            PointF pointF = mVar.f443d;
            if (i11 == 1) {
                pointF.set(rectF2.right, rectF2.bottom);
            } else if (i11 == 2) {
                pointF.set(rectF2.left, rectF2.bottom);
            } else if (i11 != 3) {
                pointF.set(rectF2.right, rectF2.top);
            } else {
                pointF.set(rectF2.left, rectF2.top);
            }
            matrixArr2[i11].setTranslate(pointF.x, pointF.y);
            matrixArr2[i11].preRotate(f12);
            o oVar2 = oVarArr[i11];
            fArr[0] = oVar2.f462c;
            fArr[1] = oVar2.f463d;
            matrixArr2[i11].mapPoints(fArr);
            matrixArr[i11].reset();
            matrixArr[i11].setTranslate(fArr[0], fArr[1]);
            matrixArr[i11].preRotate(f12);
            i11 = i12;
        }
        int i13 = 0;
        for (i10 = 4; i13 < i10; i10 = 4) {
            o oVar3 = oVarArr[i13];
            fArr[0] = oVar3.f460a;
            fArr[c10] = oVar3.f461b;
            matrixArr2[i13].mapPoints(fArr);
            Path path6 = cVar2.f454b;
            if (i13 == 0) {
                path6.moveTo(fArr[0], fArr[c10]);
            } else {
                path6.lineTo(fArr[0], fArr[c10]);
            }
            oVarArr[i13].c(matrixArr2[i13], path6);
            b bVar = cVar2.f456d;
            if (bVar != null) {
                o oVar4 = oVarArr[i13];
                Matrix matrix = matrixArr2[i13];
                g gVar = g.this;
                BitSet bitSet = gVar.f373d;
                oVar4.getClass();
                bitSet.set(i13, false);
                oVar4.b(oVar4.f465f);
                gVar.f371b[i13] = new n(oVar4, new ArrayList(oVar4.f467h), new Matrix(matrix));
            }
            int i14 = i13 + 1;
            int i15 = i14 % 4;
            o oVar5 = oVarArr[i13];
            fArr[0] = oVar5.f462c;
            fArr[1] = oVar5.f463d;
            matrixArr2[i13].mapPoints(fArr);
            o oVar6 = oVarArr[i15];
            float f13 = oVar6.f460a;
            float[] fArr2 = mVar.f448i;
            fArr2[0] = f13;
            fArr2[1] = oVar6.f461b;
            matrixArr2[i15].mapPoints(fArr2);
            Path path7 = path4;
            Path path8 = path5;
            float fMax = Math.max(((float) Math.hypot(fArr[0] - fArr2[0], fArr[1] - fArr2[1])) - 0.001f, 0.0f);
            o oVar7 = oVarArr[i13];
            fArr[0] = oVar7.f462c;
            fArr[1] = oVar7.f463d;
            matrixArr2[i13].mapPoints(fArr);
            float fAbs = (i13 == 1 || i13 == 3) ? Math.abs(rectF2.centerX() - fArr[0]) : Math.abs(rectF2.centerY() - fArr[1]);
            o oVar8 = mVar.f446g;
            oVar8.e(0.0f, 0.0f, 270.0f, 0.0f);
            if (i13 == 1) {
                fVar = lVar2.f426k;
            } else if (i13 != 2) {
                fVar = i13 != 3 ? lVar2.f425j : lVar2.f424i;
            } else {
                fVar = lVar2.f427l;
            }
            fVar.a(fMax, fAbs, f11, oVar8);
            Path path9 = mVar.f449j;
            path9.reset();
            oVar8.c(matrixArr[i13], path9);
            if (mVar.f451l && (mVar.b(path9, i13) || mVar.b(path9, i15))) {
                path3 = path8;
                path9.op(path9, path3, Path.Op.DIFFERENCE);
                fArr[0] = oVar8.f460a;
                fArr[1] = oVar8.f461b;
                matrixArr[i13].mapPoints(fArr);
                path2 = path7;
                path2.moveTo(fArr[0], fArr[1]);
                oVar8.c(matrixArr[i13], path2);
            } else {
                path2 = path7;
                path3 = path8;
                oVar8.c(matrixArr[i13], path6);
            }
            if (bVar != 0) {
                Matrix matrix2 = matrixArr[i13];
                g gVar2 = g.this;
                gVar2.f373d.set(i13 + 4, false);
                oVar8.b(oVar8.f465f);
                gVar2.f372c[i13] = new n(oVar8, new ArrayList(oVar8.f467h), new Matrix(matrix2));
            }
            mVar = this;
            path5 = path3;
            path4 = path2;
            cVar2 = cVar2;
            i13 = i14;
            c10 = 1;
        }
        Path path10 = path4;
        path.close();
        path10.close();
        if (path10.isEmpty()) {
            return;
        }
        path.op(path10, Path.Op.UNION);
    }

    public final boolean b(Path path, int i10) {
        Path path2 = this.f450k;
        path2.reset();
        this.f440a[i10].c(this.f441b[i10], path2);
        RectF rectF = new RectF();
        path.computeBounds(rectF, true);
        path2.computeBounds(rectF, true);
        path.op(path2, Path.Op.INTERSECT);
        path.computeBounds(rectF, true);
        if (rectF.isEmpty()) {
            return rectF.width() > 1.0f && rectF.height() > 1.0f;
        }
        return true;
    }
}
