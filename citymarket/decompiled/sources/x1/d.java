package x1;

/* loaded from: classes.dex */
public class d {

    /* renamed from: a, reason: collision with root package name */
    private float f35867a;

    /* renamed from: b, reason: collision with root package name */
    private float f35868b;

    public d() {
        this(1.0f, 1.0f);
    }

    public boolean a(float f10, float f11) {
        return this.f35867a == f10 && this.f35868b == f11;
    }

    public float b() {
        return this.f35867a;
    }

    public float c() {
        return this.f35868b;
    }

    public void d(float f10, float f11) {
        this.f35867a = f10;
        this.f35868b = f11;
    }

    public String toString() {
        return b() + "x" + c();
    }

    public d(float f10, float f11) {
        this.f35867a = f10;
        this.f35868b = f11;
    }
}
