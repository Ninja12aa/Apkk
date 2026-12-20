package m5;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.view.View;

/* loaded from: classes.dex */
public abstract class d extends View {

    /* renamed from: c, reason: collision with root package name */
    private static final Float f31086c = Float.valueOf(0.5f);

    /* renamed from: d, reason: collision with root package name */
    private static final Float f31087d = Float.valueOf(4.0f);

    /* renamed from: e, reason: collision with root package name */
    private static final Float f31088e = Float.valueOf(0.2f);

    /* renamed from: f, reason: collision with root package name */
    private static final Float f31089f = Float.valueOf(8.0f);

    /* renamed from: g, reason: collision with root package name */
    private static final Float f31090g;

    /* renamed from: h, reason: collision with root package name */
    private static final Float f31091h;

    /* renamed from: i, reason: collision with root package name */
    private static final Float f31092i;

    /* renamed from: a, reason: collision with root package name */
    private m5.b f31093a;

    /* renamed from: b, reason: collision with root package name */
    private m5.c f31094b;

    class a extends Paint {
        a() {
            setStyle(Paint.Style.STROKE);
        }
    }

    class b extends Paint {
        b() {
            setStyle(Paint.Style.STROKE);
            setAntiAlias(true);
            setColor(-1);
        }
    }

    class c extends Paint {
        c() {
            setStyle(Paint.Style.STROKE);
            setAntiAlias(true);
            setColor(-16776961);
        }
    }

    static {
        Float valueOf = Float.valueOf(2.0f);
        f31090g = valueOf;
        f31091h = valueOf;
        f31092i = Float.valueOf(0.1f);
    }

    public d(Context context) {
        super(context);
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x0209, code lost:
    
        if (r5 > r2.floatValue()) goto L28;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void d(Canvas canvas) {
        if (getDataValues() == null || getDataValues().size() == 0) {
            return;
        }
        String b10 = getOptions().b();
        if (getOptions().e()) {
            b10 = b10 + " " + String.valueOf(getDataValues().m());
        }
        a aVar = new a();
        aVar.setColor(-16777216);
        aVar.setTypeface(Typeface.DEFAULT_BOLD);
        float measureText = aVar.measureText(b10);
        float width = (getWidth() * 0.975f) - measureText;
        float height = (getHeight() / 2) - (aVar.getTextSize() / 2.0f);
        canvas.drawText(getOptions().b(), width, height, aVar);
        b bVar = new b();
        c cVar = new c();
        if (getOptions().e()) {
            bVar.setColor(getOptions().a());
            canvas.drawText(" " + String.valueOf(getDataValues().m()), width + bVar.measureText(getOptions().b()), height, cVar);
        }
        Float valueOf = Float.valueOf(Float.valueOf((getWidth() * 0.95f) - measureText).floatValue() / getWidth());
        float floatValue = getDataValues().q().floatValue();
        float floatValue2 = getDataValues().o().floatValue();
        int width2 = getWidth();
        int height2 = getHeight();
        Float valueOf2 = Float.valueOf((width2 - (f31090g.floatValue() * 2.0f)) * valueOf.floatValue());
        float f10 = height2;
        Float valueOf3 = Float.valueOf(f10 - (f31091h.floatValue() * 2.0f));
        if (floatValue == floatValue2) {
            Float f11 = f31092i;
            floatValue *= 1.0f - f11.floatValue();
            floatValue2 *= f11.floatValue() + 1.0f;
        }
        float floatValue3 = valueOf2.floatValue() / (getDataValues().size() - 1);
        float floatValue4 = (valueOf3.floatValue() - getOptions().d()) / (floatValue2 - floatValue);
        bVar.setStrokeWidth(getOptions().d());
        cVar.setColor(getOptions().c());
        Path path = new Path();
        for (int i10 = 0; i10 < getDataValues().size(); i10++) {
            float floatValue5 = (i10 * floatValue3) + f31090g.floatValue();
            float j10 = j(f10, floatValue4, ((Float) getDataValues().get(i10)).floatValue(), floatValue, cVar.getStrokeWidth());
            if (i10 == 0) {
                path.moveTo(floatValue5, j10);
            } else {
                path.lineTo(floatValue5, j10);
            }
        }
        canvas.drawPath(path, bVar);
        path.close();
        if (getOptions().e()) {
            float size = (floatValue3 * (getDataValues().size() - 1)) + f31090g.floatValue();
            float j11 = j(f10, floatValue4, getDataValues().m().floatValue(), floatValue, getOptions().d());
            float floatValue6 = f10 * f31088e.floatValue();
            Float f12 = f31087d;
            if (floatValue6 >= f12.floatValue()) {
                f12 = f31089f;
            }
            floatValue6 = f12.floatValue();
            float f13 = floatValue6 / 2.0f;
            RectF rectF = new RectF(size - f13, j11 - f13, size + f13, j11 + f13);
            cVar.setColor(getOptions().a());
            cVar.setStyle(Paint.Style.FILL);
            canvas.drawOval(rectF, cVar);
        }
    }

    private m5.b getDataValues() {
        return this.f31093a;
    }

    private static float j(float f10, float f11, float f12, float f13, float f14) {
        return f10 - (((f11 * (f12 - f13)) + f31091h.floatValue()) + (f14 / 2.0f));
    }

    public m5.c getOptions() {
        return this.f31094b;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        d(canvas);
    }

    public void setDataValues(m5.b bVar) {
        this.f31093a = bVar;
        invalidate();
    }

    public void setOptions(m5.c cVar) {
        this.f31094b = cVar;
    }
}
