package W2;

import u.AbstractC1781v;

/* loaded from: classes.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public final Object f3578a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f3579b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f3580c;

    public e(Object obj, Object obj2, Object obj3) {
        this.f3578a = obj;
        this.f3579b = obj2;
        this.f3580c = obj3;
    }

    public final IllegalArgumentException a() {
        Object obj = this.f3578a;
        String valueOf = String.valueOf(obj);
        String valueOf2 = String.valueOf(this.f3579b);
        String valueOf3 = String.valueOf(obj);
        String valueOf4 = String.valueOf(this.f3580c);
        StringBuilder sb = new StringBuilder("Multiple entries with same key: ");
        sb.append(valueOf);
        sb.append("=");
        sb.append(valueOf2);
        sb.append(" and ");
        return new IllegalArgumentException(AbstractC1781v.f(sb, valueOf3, "=", valueOf4));
    }
}
