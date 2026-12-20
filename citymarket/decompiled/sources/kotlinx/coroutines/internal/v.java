package kotlinx.coroutines.internal;

/* loaded from: classes3.dex */
public class v extends ia.a implements t9.e {

    /* renamed from: c, reason: collision with root package name */
    public final r9.d f30379c;

    public v(r9.g gVar, r9.d dVar) {
        super(gVar, true, true);
        this.f30379c = dVar;
    }

    @Override // ia.a
    protected void D0(Object obj) {
        r9.d dVar = this.f30379c;
        dVar.i(ia.b0.a(obj, dVar));
    }

    @Override // ia.q1
    protected final boolean d0() {
        return true;
    }

    @Override // t9.e
    public final t9.e g() {
        r9.d dVar = this.f30379c;
        if (dVar instanceof t9.e) {
            return (t9.e) dVar;
        }
        return null;
    }

    @Override // ia.q1
    protected void u(Object obj) {
        r9.d b10;
        b10 = s9.c.b(this.f30379c);
        e.c(b10, ia.b0.a(obj, this.f30379c), null, 2, null);
    }
}
