package g3;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.Shader;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public class a {

    /* renamed from: i, reason: collision with root package name */
    private static final int[] f11828i = new int[3];

    /* renamed from: j, reason: collision with root package name */
    private static final float[] f11829j = {0.0f, 0.5f, 1.0f};

    /* renamed from: k, reason: collision with root package name */
    private static final int[] f11830k = new int[4];

    /* renamed from: l, reason: collision with root package name */
    private static final float[] f11831l = {0.0f, 0.0f, 0.5f, 1.0f};

    /* renamed from: a, reason: collision with root package name */
    private final Paint f11832a;

    /* renamed from: b, reason: collision with root package name */
    private final Paint f11833b;

    /* renamed from: c, reason: collision with root package name */
    private final Paint f11834c;

    /* renamed from: d, reason: collision with root package name */
    private int f11835d;

    /* renamed from: e, reason: collision with root package name */
    private int f11836e;

    /* renamed from: f, reason: collision with root package name */
    private int f11837f;

    /* renamed from: g, reason: collision with root package name */
    private final Path f11838g;

    /* renamed from: h, reason: collision with root package name */
    private final Paint f11839h;

    public a() {
        this(-16777216);
    }

    public void a(Canvas canvas, Matrix matrix, RectF rectF, int i6, float f6, float f7) {
        boolean z6;
        float f8;
        if (f7 < 0.0f) {
            z6 = true;
        } else {
            z6 = false;
        }
        Path path = this.f11838g;
        if (z6) {
            int[] iArr = f11830k;
            iArr[0] = 0;
            iArr[1] = this.f11837f;
            iArr[2] = this.f11836e;
            iArr[3] = this.f11835d;
            f8 = f6;
        } else {
            path.rewind();
            path.moveTo(rectF.centerX(), rectF.centerY());
            f8 = f6;
            path.arcTo(rectF, f8, f7);
            path.close();
            float f9 = -i6;
            rectF.inset(f9, f9);
            int[] iArr2 = f11830k;
            iArr2[0] = 0;
            iArr2[1] = this.f11835d;
            iArr2[2] = this.f11836e;
            iArr2[3] = this.f11837f;
        }
        float width = rectF.width() / 2.0f;
        if (width <= 0.0f) {
            return;
        }
        float f10 = 1.0f - (i6 / width);
        float[] fArr = f11831l;
        fArr[1] = f10;
        fArr[2] = ((1.0f - f10) / 2.0f) + f10;
        this.f11833b.setShader(new RadialGradient(rectF.centerX(), rectF.centerY(), width, f11830k, fArr, Shader.TileMode.CLAMP));
        canvas.save();
        canvas.concat(matrix);
        canvas.scale(1.0f, rectF.height() / rectF.width());
        if (!z6) {
            canvas.clipPath(path, Region.Op.DIFFERENCE);
            canvas.drawPath(path, this.f11839h);
        }
        canvas.drawArc(rectF, f8, f7, true, this.f11833b);
        canvas.restore();
    }

    public void b(Canvas canvas, Matrix matrix, RectF rectF, int i6) {
        rectF.bottom += i6;
        rectF.offset(0.0f, -i6);
        int[] iArr = f11828i;
        iArr[0] = this.f11837f;
        iArr[1] = this.f11836e;
        iArr[2] = this.f11835d;
        Paint paint = this.f11834c;
        float f6 = rectF.left;
        paint.setShader(new LinearGradient(f6, rectF.top, f6, rectF.bottom, iArr, f11829j, Shader.TileMode.CLAMP));
        canvas.save();
        canvas.concat(matrix);
        canvas.drawRect(rectF, this.f11834c);
        canvas.restore();
    }

    public Paint c() {
        return this.f11832a;
    }

    public void d(int i6) {
        this.f11835d = androidx.core.graphics.a.j(i6, 68);
        this.f11836e = androidx.core.graphics.a.j(i6, 20);
        this.f11837f = androidx.core.graphics.a.j(i6, 0);
        this.f11832a.setColor(this.f11835d);
    }

    public a(int i6) {
        this.f11838g = new Path();
        Paint paint = new Paint();
        this.f11839h = paint;
        this.f11832a = new Paint();
        d(i6);
        paint.setColor(0);
        Paint paint2 = new Paint(4);
        this.f11833b = paint2;
        paint2.setStyle(Paint.Style.FILL);
        this.f11834c = new Paint(paint2);
    }
}
