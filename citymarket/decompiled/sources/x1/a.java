package x1;

import android.graphics.PointF;
import android.view.animation.Interpolator;
import k1.i;

/* loaded from: classes.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    private final i f35841a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f35842b;

    /* renamed from: c, reason: collision with root package name */
    public Object f35843c;

    /* renamed from: d, reason: collision with root package name */
    public final Interpolator f35844d;

    /* renamed from: e, reason: collision with root package name */
    public final Interpolator f35845e;

    /* renamed from: f, reason: collision with root package name */
    public final Interpolator f35846f;

    /* renamed from: g, reason: collision with root package name */
    public final float f35847g;

    /* renamed from: h, reason: collision with root package name */
    public Float f35848h;

    /* renamed from: i, reason: collision with root package name */
    private float f35849i;

    /* renamed from: j, reason: collision with root package name */
    private float f35850j;

    /* renamed from: k, reason: collision with root package name */
    private int f35851k;

    /* renamed from: l, reason: collision with root package name */
    private int f35852l;

    /* renamed from: m, reason: collision with root package name */
    private float f35853m;

    /* renamed from: n, reason: collision with root package name */
    private float f35854n;

    /* renamed from: o, reason: collision with root package name */
    public PointF f35855o;

    /* renamed from: p, reason: collision with root package name */
    public PointF f35856p;

    public a(Object obj) {
        this.f35849i = -3987645.8f;
        this.f35850j = -3987645.8f;
        this.f35851k = 784923401;
        this.f35852l = 784923401;
        this.f35853m = Float.MIN_VALUE;
        this.f35854n = Float.MIN_VALUE;
        this.f35855o = null;
        this.f35856p = null;
        this.f35841a = null;
        this.f35842b = obj;
        this.f35843c = obj;
        this.f35844d = null;
        this.f35845e = null;
        this.f35846f = null;
        this.f35847g = Float.MIN_VALUE;
        this.f35848h = Float.valueOf(Float.MAX_VALUE);
    }

    public boolean a(float f10) {
        return f10 >= f() && f10 < c();
    }

    public a b(Object obj, Object obj2) {
        return new a(obj, obj2);
    }

    public float c() {
        if (this.f35841a == null) {
            return 1.0f;
        }
        if (this.f35854n == Float.MIN_VALUE) {
            if (this.f35848h == null) {
                this.f35854n = 1.0f;
            } else {
                this.f35854n = f() + ((this.f35848h.floatValue() - this.f35847g) / this.f35841a.e());
            }
        }
        return this.f35854n;
    }

    public float d() {
        if (this.f35850j == -3987645.8f) {
            this.f35850j = ((Float) this.f35843c).floatValue();
        }
        return this.f35850j;
    }

    public int e() {
        if (this.f35852l == 784923401) {
            this.f35852l = ((Integer) this.f35843c).intValue();
        }
        return this.f35852l;
    }

    public float f() {
        i iVar = this.f35841a;
        if (iVar == null) {
            return 0.0f;
        }
        if (this.f35853m == Float.MIN_VALUE) {
            this.f35853m = (this.f35847g - iVar.p()) / this.f35841a.e();
        }
        return this.f35853m;
    }

    public float g() {
        if (this.f35849i == -3987645.8f) {
            this.f35849i = ((Float) this.f35842b).floatValue();
        }
        return this.f35849i;
    }

    public int h() {
        if (this.f35851k == 784923401) {
            this.f35851k = ((Integer) this.f35842b).intValue();
        }
        return this.f35851k;
    }

    public boolean i() {
        return this.f35844d == null && this.f35845e == null && this.f35846f == null;
    }

    public String toString() {
        return "Keyframe{startValue=" + this.f35842b + ", endValue=" + this.f35843c + ", startFrame=" + this.f35847g + ", endFrame=" + this.f35848h + ", interpolator=" + this.f35844d + '}';
    }

    private a(Object obj, Object obj2) {
        this.f35849i = -3987645.8f;
        this.f35850j = -3987645.8f;
        this.f35851k = 784923401;
        this.f35852l = 784923401;
        this.f35853m = Float.MIN_VALUE;
        this.f35854n = Float.MIN_VALUE;
        this.f35855o = null;
        this.f35856p = null;
        this.f35841a = null;
        this.f35842b = obj;
        this.f35843c = obj2;
        this.f35844d = null;
        this.f35845e = null;
        this.f35846f = null;
        this.f35847g = Float.MIN_VALUE;
        this.f35848h = Float.valueOf(Float.MAX_VALUE);
    }

    public a(i iVar, Object obj, Object obj2, Interpolator interpolator, float f10, Float f11) {
        this.f35849i = -3987645.8f;
        this.f35850j = -3987645.8f;
        this.f35851k = 784923401;
        this.f35852l = 784923401;
        this.f35853m = Float.MIN_VALUE;
        this.f35854n = Float.MIN_VALUE;
        this.f35855o = null;
        this.f35856p = null;
        this.f35841a = iVar;
        this.f35842b = obj;
        this.f35843c = obj2;
        this.f35844d = interpolator;
        this.f35845e = null;
        this.f35846f = null;
        this.f35847g = f10;
        this.f35848h = f11;
    }

    public a(i iVar, Object obj, Object obj2, Interpolator interpolator, Interpolator interpolator2, float f10, Float f11) {
        this.f35849i = -3987645.8f;
        this.f35850j = -3987645.8f;
        this.f35851k = 784923401;
        this.f35852l = 784923401;
        this.f35853m = Float.MIN_VALUE;
        this.f35854n = Float.MIN_VALUE;
        this.f35855o = null;
        this.f35856p = null;
        this.f35841a = iVar;
        this.f35842b = obj;
        this.f35843c = obj2;
        this.f35844d = null;
        this.f35845e = interpolator;
        this.f35846f = interpolator2;
        this.f35847g = f10;
        this.f35848h = f11;
    }

    protected a(i iVar, Object obj, Object obj2, Interpolator interpolator, Interpolator interpolator2, Interpolator interpolator3, float f10, Float f11) {
        this.f35849i = -3987645.8f;
        this.f35850j = -3987645.8f;
        this.f35851k = 784923401;
        this.f35852l = 784923401;
        this.f35853m = Float.MIN_VALUE;
        this.f35854n = Float.MIN_VALUE;
        this.f35855o = null;
        this.f35856p = null;
        this.f35841a = iVar;
        this.f35842b = obj;
        this.f35843c = obj2;
        this.f35844d = interpolator;
        this.f35845e = interpolator2;
        this.f35846f = interpolator3;
        this.f35847g = f10;
        this.f35848h = f11;
    }
}
