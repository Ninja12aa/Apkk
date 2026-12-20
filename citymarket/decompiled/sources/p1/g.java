package p1;

/* loaded from: classes.dex */
public class g {

    /* renamed from: b, reason: collision with root package name */
    private static final g f32552b = new g();

    /* renamed from: a, reason: collision with root package name */
    private final androidx.collection.e f32553a = new androidx.collection.e(20);

    g() {
    }

    public static g b() {
        return f32552b;
    }

    public k1.i a(String str) {
        if (str == null) {
            return null;
        }
        return (k1.i) this.f32553a.get(str);
    }

    public void c(String str, k1.i iVar) {
        if (str == null) {
            return;
        }
        this.f32553a.put(str, iVar);
    }
}
