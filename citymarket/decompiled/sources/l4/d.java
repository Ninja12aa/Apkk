package l4;

import android.R;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.widget.LinearLayout;
import l4.c;

/* loaded from: classes.dex */
class d extends LinearLayout {

    /* renamed from: a, reason: collision with root package name */
    private final int f30524a;

    /* renamed from: b, reason: collision with root package name */
    private final Paint f30525b;

    /* renamed from: c, reason: collision with root package name */
    private final int f30526c;

    /* renamed from: d, reason: collision with root package name */
    private final Paint f30527d;

    /* renamed from: e, reason: collision with root package name */
    private final int f30528e;

    /* renamed from: f, reason: collision with root package name */
    private final Paint f30529f;

    /* renamed from: g, reason: collision with root package name */
    private final float f30530g;

    /* renamed from: h, reason: collision with root package name */
    private int f30531h;

    /* renamed from: i, reason: collision with root package name */
    private float f30532i;

    /* renamed from: j, reason: collision with root package name */
    private c.d f30533j;

    /* renamed from: k, reason: collision with root package name */
    private final b f30534k;

    private static class b implements c.d {

        /* renamed from: a, reason: collision with root package name */
        private int[] f30535a;

        /* renamed from: b, reason: collision with root package name */
        private int[] f30536b;

        private b() {
        }

        @Override // l4.c.d
        public final int a(int i10) {
            int[] iArr = this.f30535a;
            return iArr[i10 % iArr.length];
        }

        @Override // l4.c.d
        public final int b(int i10) {
            int[] iArr = this.f30536b;
            return iArr[i10 % iArr.length];
        }

        void c(int... iArr) {
            this.f30536b = iArr;
        }

        void d(int... iArr) {
            this.f30535a = iArr;
        }
    }

    d(Context context) {
        this(context, null);
    }

    private static int a(int i10, int i11, float f10) {
        float f11 = 1.0f - f10;
        return Color.rgb((int) ((Color.red(i10) * f10) + (Color.red(i11) * f11)), (int) ((Color.green(i10) * f10) + (Color.green(i11) * f11)), (int) ((Color.blue(i10) * f10) + (Color.blue(i11) * f11)));
    }

    private static int c(int i10, byte b10) {
        return Color.argb((int) b10, Color.red(i10), Color.green(i10), Color.blue(i10));
    }

    void b(int i10, float f10) {
        this.f30531h = i10;
        this.f30532i = f10;
        invalidate();
    }

    void d(c.d dVar) {
        this.f30533j = dVar;
        invalidate();
    }

    void e(int... iArr) {
        this.f30533j = null;
        this.f30534k.c(iArr);
        invalidate();
    }

    void f(int... iArr) {
        this.f30533j = null;
        this.f30534k.d(iArr);
        invalidate();
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onDraw(Canvas canvas) {
        int height = getHeight();
        int childCount = getChildCount();
        float f10 = height;
        int min = (int) (Math.min(Math.max(0.0f, this.f30530g), 1.0f) * f10);
        c.d dVar = this.f30533j;
        if (dVar == null) {
            dVar = this.f30534k;
        }
        c.d dVar2 = dVar;
        if (childCount > 0) {
            View childAt = getChildAt(this.f30531h);
            int left = childAt.getLeft();
            int right = childAt.getRight();
            int a10 = dVar2.a(this.f30531h);
            if (this.f30532i > 0.0f && this.f30531h < getChildCount() - 1) {
                int a11 = dVar2.a(this.f30531h + 1);
                if (a10 != a11) {
                    a10 = a(a11, a10, this.f30532i);
                }
                View childAt2 = getChildAt(this.f30531h + 1);
                float left2 = this.f30532i * childAt2.getLeft();
                float f11 = this.f30532i;
                left = (int) (left2 + ((1.0f - f11) * left));
                right = (int) ((f11 * childAt2.getRight()) + ((1.0f - this.f30532i) * right));
            }
            this.f30527d.setColor(a10);
            canvas.drawRect(left, height - this.f30526c, right, f10, this.f30527d);
        }
        canvas.drawRect(0.0f, height - this.f30524a, getWidth(), f10, this.f30525b);
        int i10 = (height - min) / 2;
        for (int i11 = 0; i11 < childCount - 1; i11++) {
            View childAt3 = getChildAt(i11);
            this.f30529f.setColor(dVar2.b(i11));
            canvas.drawLine(childAt3.getRight(), i10, childAt3.getRight(), i10 + min, this.f30529f);
        }
    }

    d(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setWillNotDraw(false);
        float f10 = getResources().getDisplayMetrics().density;
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(R.attr.colorForeground, typedValue, true);
        int i10 = typedValue.data;
        int c10 = c(i10, (byte) 38);
        this.f30528e = c10;
        b bVar = new b();
        this.f30534k = bVar;
        bVar.d(-13388315);
        bVar.c(c(i10, (byte) 32));
        this.f30524a = (int) (0.0f * f10);
        Paint paint = new Paint();
        this.f30525b = paint;
        paint.setColor(c10);
        this.f30526c = (int) (2.0f * f10);
        this.f30527d = new Paint();
        this.f30530g = 0.5f;
        Paint paint2 = new Paint();
        this.f30529f = paint2;
        paint2.setStrokeWidth((int) (f10 * 1.0f));
    }
}
