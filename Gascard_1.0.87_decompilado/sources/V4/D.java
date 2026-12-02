package V4;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class D {

    /* renamed from: a, reason: collision with root package name */
    public boolean f4674a;

    /* renamed from: b, reason: collision with root package name */
    public int f4675b;

    /* renamed from: c, reason: collision with root package name */
    public Object f4676c;

    /* renamed from: d, reason: collision with root package name */
    public Object f4677d;

    /* JADX WARN: Type inference failed for: r0v0, types: [V4.D, java.lang.Object] */
    public static D b() {
        ?? obj = new Object();
        obj.f4674a = true;
        obj.f4675b = 0;
        return obj;
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [V4.D, java.lang.Object] */
    public D a() {
        boolean z3;
        if (((u2.p) this.f4676c) != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        v2.v.a("execute parameter required", z3);
        s2.d[] dVarArr = (s2.d[]) this.f4677d;
        boolean z4 = this.f4674a;
        int i6 = this.f4675b;
        ?? obj = new Object();
        obj.f4677d = this;
        obj.f4676c = dVarArr;
        boolean z6 = false;
        if (dVarArr != null && z4) {
            z6 = true;
        }
        obj.f4674a = z6;
        obj.f4675b = i6;
        return obj;
    }
}
