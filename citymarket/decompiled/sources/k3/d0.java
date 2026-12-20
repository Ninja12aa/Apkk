package k3;

/* loaded from: classes.dex */
public class d0 {

    /* renamed from: a, reason: collision with root package name */
    private final int f30056a;

    /* renamed from: b, reason: collision with root package name */
    private final int f30057b;

    public d0(int i10, int i11) {
        this.f30056a = i10;
        this.f30057b = i11;
    }

    public static int b(float f10, String str) {
        if (str.contains("%")) {
            return (int) ((f10 * Float.parseFloat(str.substring(0, str.length() - 1).trim())) / 100.0f);
        }
        return u3.g0.f34458c.f((int) Float.parseFloat(str.replace("dip", "")));
    }

    public int a() {
        return this.f30057b;
    }

    public int c() {
        return this.f30056a;
    }

    public d0 d(int i10) {
        return new d0(this.f30056a - i10, this.f30057b);
    }
}
