package p1;

import android.graphics.PointF;

/* loaded from: classes.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    public String f32521a;

    /* renamed from: b, reason: collision with root package name */
    public String f32522b;

    /* renamed from: c, reason: collision with root package name */
    public float f32523c;

    /* renamed from: d, reason: collision with root package name */
    public a f32524d;

    /* renamed from: e, reason: collision with root package name */
    public int f32525e;

    /* renamed from: f, reason: collision with root package name */
    public float f32526f;

    /* renamed from: g, reason: collision with root package name */
    public float f32527g;

    /* renamed from: h, reason: collision with root package name */
    public int f32528h;

    /* renamed from: i, reason: collision with root package name */
    public int f32529i;

    /* renamed from: j, reason: collision with root package name */
    public float f32530j;

    /* renamed from: k, reason: collision with root package name */
    public boolean f32531k;

    /* renamed from: l, reason: collision with root package name */
    public PointF f32532l;

    /* renamed from: m, reason: collision with root package name */
    public PointF f32533m;

    public enum a {
        LEFT_ALIGN,
        RIGHT_ALIGN,
        CENTER
    }

    public b() {
    }

    public b(String str, String str2, float f10, a aVar, int i10, float f11, float f12, int i11, int i12, float f13, boolean z10, PointF pointF, PointF pointF2) {
        a(str, str2, f10, aVar, i10, f11, f12, i11, i12, f13, z10, pointF, pointF2);
    }

    public void a(String str, String str2, float f10, a aVar, int i10, float f11, float f12, int i11, int i12, float f13, boolean z10, PointF pointF, PointF pointF2) {
        this.f32521a = str;
        this.f32522b = str2;
        this.f32523c = f10;
        this.f32524d = aVar;
        this.f32525e = i10;
        this.f32526f = f11;
        this.f32527g = f12;
        this.f32528h = i11;
        this.f32529i = i12;
        this.f32530j = f13;
        this.f32531k = z10;
        this.f32532l = pointF;
        this.f32533m = pointF2;
    }

    public int hashCode() {
        int hashCode = (((((int) ((((this.f32521a.hashCode() * 31) + this.f32522b.hashCode()) * 31) + this.f32523c)) * 31) + this.f32524d.ordinal()) * 31) + this.f32525e;
        long floatToRawIntBits = Float.floatToRawIntBits(this.f32526f);
        return (((hashCode * 31) + ((int) (floatToRawIntBits ^ (floatToRawIntBits >>> 32)))) * 31) + this.f32528h;
    }
}
