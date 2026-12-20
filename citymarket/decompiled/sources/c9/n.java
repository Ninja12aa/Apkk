package c9;

import java.util.Arrays;

/* loaded from: classes3.dex */
public final class n {

    /* renamed from: e, reason: collision with root package name */
    private static final u f5826e;

    /* renamed from: f, reason: collision with root package name */
    public static final n f5827f;

    /* renamed from: a, reason: collision with root package name */
    private final r f5828a;

    /* renamed from: b, reason: collision with root package name */
    private final o f5829b;

    /* renamed from: c, reason: collision with root package name */
    private final s f5830c;

    /* renamed from: d, reason: collision with root package name */
    private final u f5831d;

    static {
        u b10 = u.b().b();
        f5826e = b10;
        f5827f = new n(r.f5874c, o.f5832b, s.f5877b, b10);
    }

    private n(r rVar, o oVar, s sVar, u uVar) {
        this.f5828a = rVar;
        this.f5829b = oVar;
        this.f5830c = sVar;
        this.f5831d = uVar;
    }

    public o a() {
        return this.f5829b;
    }

    public r b() {
        return this.f5828a;
    }

    public s c() {
        return this.f5830c;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        return this.f5828a.equals(nVar.f5828a) && this.f5829b.equals(nVar.f5829b) && this.f5830c.equals(nVar.f5830c);
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.f5828a, this.f5829b, this.f5830c});
    }

    public String toString() {
        return "SpanContext{traceId=" + this.f5828a + ", spanId=" + this.f5829b + ", traceOptions=" + this.f5830c + "}";
    }
}
