package n3;

/* loaded from: classes.dex */
public final class i {

    /* renamed from: a, reason: collision with root package name */
    public final Object f11356a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f11357b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f11358c;

    public i(Object obj, Object obj2, Object obj3) {
        this.f11356a = obj;
        this.f11357b = obj2;
        this.f11358c = obj3;
    }

    public final IllegalArgumentException a() {
        StringBuilder sb = new StringBuilder("Multiple entries with same key: ");
        Object obj = this.f11356a;
        sb.append(obj);
        sb.append("=");
        sb.append(this.f11357b);
        sb.append(" and ");
        sb.append(obj);
        sb.append("=");
        sb.append(this.f11358c);
        return new IllegalArgumentException(sb.toString());
    }
}
