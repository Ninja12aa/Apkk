package x4;

/* renamed from: x4.O, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1454O {

    /* renamed from: a, reason: collision with root package name */
    public final Object f17501a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f17502b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f17503c;

    public C1454O(Object obj, Object obj2, Object obj3) {
        this.f17501a = obj;
        this.f17502b = obj2;
        this.f17503c = obj3;
    }

    public final IllegalArgumentException a() {
        StringBuilder sb = new StringBuilder("Multiple entries with same key: ");
        Object obj = this.f17501a;
        sb.append(obj);
        sb.append("=");
        sb.append(this.f17502b);
        sb.append(" and ");
        sb.append(obj);
        sb.append("=");
        sb.append(this.f17503c);
        return new IllegalArgumentException(sb.toString());
    }
}
