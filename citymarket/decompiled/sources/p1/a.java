package p1;

import android.graphics.PointF;

/* loaded from: classes.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    private final PointF f32518a;

    /* renamed from: b, reason: collision with root package name */
    private final PointF f32519b;

    /* renamed from: c, reason: collision with root package name */
    private final PointF f32520c;

    public a() {
        this.f32518a = new PointF();
        this.f32519b = new PointF();
        this.f32520c = new PointF();
    }

    public PointF a() {
        return this.f32518a;
    }

    public PointF b() {
        return this.f32519b;
    }

    public PointF c() {
        return this.f32520c;
    }

    public void d(float f10, float f11) {
        this.f32518a.set(f10, f11);
    }

    public void e(float f10, float f11) {
        this.f32519b.set(f10, f11);
    }

    public void f(float f10, float f11) {
        this.f32520c.set(f10, f11);
    }

    public String toString() {
        return String.format("v=%.2f,%.2f cp1=%.2f,%.2f cp2=%.2f,%.2f", Float.valueOf(this.f32520c.x), Float.valueOf(this.f32520c.y), Float.valueOf(this.f32518a.x), Float.valueOf(this.f32518a.y), Float.valueOf(this.f32519b.x), Float.valueOf(this.f32519b.y));
    }

    public a(PointF pointF, PointF pointF2, PointF pointF3) {
        this.f32518a = pointF;
        this.f32519b = pointF2;
        this.f32520c = pointF3;
    }
}
