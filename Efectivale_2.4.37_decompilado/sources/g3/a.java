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

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class a {

    /* renamed from: i, reason: collision with root package name */
    private static final int[] f11831i = new int[3];

    /* renamed from: j, reason: collision with root package name */
    private static final float[] f11832j = {0.0f, 0.5f, 1.0f};

    /* renamed from: k, reason: collision with root package name */
    private static final int[] f11833k = new int[4];

    /* renamed from: l, reason: collision with root package name */
    private static final float[] f11834l = {0.0f, 0.0f, 0.5f, 1.0f};

    /* renamed from: a, reason: collision with root package name */
    private final Paint f11835a;

    /* renamed from: b, reason: collision with root package name */
    private final Paint f11836b;

    /* renamed from: c, reason: collision with root package name */
    private final Paint f11837c;

    /* renamed from: d, reason: collision with root package name */
    private int f11838d;

    /* renamed from: e, reason: collision with root package name */
    private int f11839e;

    /* renamed from: f, reason: collision with root package name */
    private int f11840f;

    /* renamed from: g, reason: collision with root package name */
    private final Path f11841g;

    /* renamed from: h, reason: collision with root package name */
    private final Paint f11842h;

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
        Path path = this.f11841g;
        if (z6) {
            int[] iArr = f11833k;
            iArr[0] = 0;
            iArr[1] = this.f11840f;
            iArr[2] = this.f11839e;
            iArr[3] = this.f11838d;
            f8 = f6;
        } else {
            path.rewind();
            path.moveTo(rectF.centerX(), rectF.centerY());
            f8 = f6;
            path.arcTo(rectF, f8, f7);
            path.close();
            float f9 = -i6;
            rectF.inset(f9, f9);
            int[] iArr2 = f11833k;
            iArr2[0] = 0;
            iArr2[1] = this.f11838d;
            iArr2[2] = this.f11839e;
            iArr2[3] = this.f11840f;
        }
        float width = rectF.width() / 2.0f;
        if (width <= 0.0f) {
            return;
        }
        float f10 = 1.0f - (i6 / width);
        float[] fArr = f11834l;
        fArr[1] = f10;
        fArr[2] = ((1.0f - f10) / 2.0f) + f10;
        this.f11836b.setShader(new RadialGradient(rectF.centerX(), rectF.centerY(), width, f11833k, fArr, Shader.TileMode.CLAMP));
        canvas.save();
        canvas.concat(matrix);
        canvas.scale(1.0f, rectF.height() / rectF.width());
        if (!z6) {
            canvas.clipPath(path, Region.Op.DIFFERENCE);
            canvas.drawPath(path, this.f11842h);
        }
        canvas.drawArc(rectF, f8, f7, true, this.f11836b);
        canvas.restore();
    }

    public void b(Canvas canvas, Matrix matrix, RectF rectF, int i6) {
        rectF.bottom += i6;
        rectF.offset(0.0f, -i6);
        int[] iArr = f11831i;
        iArr[0] = this.f11840f;
        iArr[1] = this.f11839e;
        iArr[2] = this.f11838d;
        Paint paint = this.f11837c;
        float f6 = rectF.left;
        paint.setShader(new LinearGradient(f6, rectF.top, f6, rectF.bottom, iArr, f11832j, Shader.TileMode.CLAMP));
        canvas.save();
        canvas.concat(matrix);
        canvas.drawRect(rectF, this.f11837c);
        canvas.restore();
    }

    public Paint c() {
        return this.f11835a;
    }

    public void d(int i6) {
        this.f11838d = androidx.core.graphics.a.j(i6, 68);
        this.f11839e = androidx.core.graphics.a.j(i6, 20);
        this.f11840f = androidx.core.graphics.a.j(i6, 0);
        this.f11835a.setColor(this.f11838d);
    }

    public a(int i6) {
        this.f11841g = new Path();
        Paint paint = new Paint();
        this.f11842h = paint;
        this.f11835a = new Paint();
        d(i6);
        paint.setColor(0);
        Paint paint2 = new Paint(4);
        this.f11836b = paint2;
        paint2.setStyle(Paint.Style.FILL);
        this.f11837c = new Paint(paint2);
    }
}
