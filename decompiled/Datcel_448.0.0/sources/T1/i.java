package T1;

import android.content.res.ColorStateList;
import android.graphics.Paint;

/* loaded from: classes.dex */
public final class i extends l {

    /* renamed from: d, reason: collision with root package name */
    public D0.k f6450d;

    /* renamed from: e, reason: collision with root package name */
    public float f6451e;

    /* renamed from: f, reason: collision with root package name */
    public D0.k f6452f;

    /* renamed from: g, reason: collision with root package name */
    public float f6453g;

    /* renamed from: h, reason: collision with root package name */
    public float f6454h;

    /* renamed from: i, reason: collision with root package name */
    public float f6455i;

    /* renamed from: j, reason: collision with root package name */
    public float f6456j;

    /* renamed from: k, reason: collision with root package name */
    public float f6457k;
    public Paint.Cap l;
    public Paint.Join m;

    /* renamed from: n, reason: collision with root package name */
    public float f6458n;

    @Override // T1.k
    public final boolean a() {
        return this.f6452f.l() || this.f6450d.l();
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0027  */
    @Override // T1.k
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean b(int[] iArr) {
        boolean z8;
        D0.k kVar;
        D0.k kVar2 = this.f6452f;
        boolean z9 = false;
        if (kVar2.l()) {
            ColorStateList colorStateList = (ColorStateList) kVar2.f1286c;
            int colorForState = colorStateList.getColorForState(iArr, colorStateList.getDefaultColor());
            if (colorForState != kVar2.f1284a) {
                kVar2.f1284a = colorForState;
                z8 = true;
                kVar = this.f6450d;
                if (kVar.l()) {
                    ColorStateList colorStateList2 = (ColorStateList) kVar.f1286c;
                    int colorForState2 = colorStateList2.getColorForState(iArr, colorStateList2.getDefaultColor());
                    if (colorForState2 != kVar.f1284a) {
                        kVar.f1284a = colorForState2;
                        z9 = true;
                    }
                }
                return z8 | z9;
            }
        }
        z8 = false;
        kVar = this.f6450d;
        if (kVar.l()) {
        }
        return z8 | z9;
    }

    public float getFillAlpha() {
        return this.f6454h;
    }

    public int getFillColor() {
        return this.f6452f.f1284a;
    }

    public float getStrokeAlpha() {
        return this.f6453g;
    }

    public int getStrokeColor() {
        return this.f6450d.f1284a;
    }

    public float getStrokeWidth() {
        return this.f6451e;
    }

    public float getTrimPathEnd() {
        return this.f6456j;
    }

    public float getTrimPathOffset() {
        return this.f6457k;
    }

    public float getTrimPathStart() {
        return this.f6455i;
    }

    public void setFillAlpha(float f9) {
        this.f6454h = f9;
    }

    public void setFillColor(int i9) {
        this.f6452f.f1284a = i9;
    }

    public void setStrokeAlpha(float f9) {
        this.f6453g = f9;
    }

    public void setStrokeColor(int i9) {
        this.f6450d.f1284a = i9;
    }

    public void setStrokeWidth(float f9) {
        this.f6451e = f9;
    }

    public void setTrimPathEnd(float f9) {
        this.f6456j = f9;
    }

    public void setTrimPathOffset(float f9) {
        this.f6457k = f9;
    }

    public void setTrimPathStart(float f9) {
        this.f6455i = f9;
    }
}
