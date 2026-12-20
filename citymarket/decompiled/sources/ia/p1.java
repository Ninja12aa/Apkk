package ia;

/* loaded from: classes3.dex */
public abstract class p1 extends z implements u0, f1 {

    /* renamed from: d, reason: collision with root package name */
    public q1 f29418d;

    @Override // ia.u0
    public void a() {
        w().r0(this);
    }

    @Override // ia.f1
    public u1 e() {
        return null;
    }

    @Override // ia.f1
    public boolean isActive() {
        return true;
    }

    @Override // kotlinx.coroutines.internal.l
    public String toString() {
        return l0.a(this) + '@' + l0.b(this) + "[job@" + l0.b(w()) + ']';
    }

    public final q1 w() {
        q1 q1Var = this.f29418d;
        if (q1Var != null) {
            return q1Var;
        }
        aa.k.s("job");
        return null;
    }

    public final void x(q1 q1Var) {
        this.f29418d = q1Var;
    }
}
