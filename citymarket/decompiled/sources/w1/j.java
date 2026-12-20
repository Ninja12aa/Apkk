package w1;

/* loaded from: classes.dex */
public class j {

    /* renamed from: a, reason: collision with root package name */
    private float f35388a;

    /* renamed from: b, reason: collision with root package name */
    private int f35389b;

    public void a(float f10) {
        float f11 = this.f35388a + f10;
        this.f35388a = f11;
        int i10 = this.f35389b + 1;
        this.f35389b = i10;
        if (i10 == Integer.MAX_VALUE) {
            this.f35388a = f11 / 2.0f;
            this.f35389b = i10 / 2;
        }
    }
}
