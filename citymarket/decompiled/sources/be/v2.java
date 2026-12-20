package be;

/* loaded from: classes3.dex */
class v2 {

    /* renamed from: a, reason: collision with root package name */
    private boolean f5636a = true;

    public boolean a(Object obj, Object obj2) {
        boolean equals;
        if (obj2 == null) {
            if (obj != null) {
                equals = obj.equals(Double.valueOf(1.0d));
            }
            return this.f5636a;
        }
        equals = obj2.equals(obj);
        this.f5636a = equals;
        return this.f5636a;
    }

    public double b() {
        return 1.0d;
    }

    public boolean c() {
        return this.f5636a;
    }
}
