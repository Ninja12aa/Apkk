package k3;

/* loaded from: classes.dex */
public class b0 {

    /* renamed from: a, reason: collision with root package name */
    private final v f30047a;

    /* renamed from: b, reason: collision with root package name */
    private final v f30048b;

    public b0(v vVar, v vVar2) {
        this.f30047a = vVar;
        this.f30048b = vVar2;
    }

    private static v b(v vVar, v vVar2, f3.h hVar) {
        if (vVar != null) {
            vVar.a();
            vVar.A(hVar, vVar2 != null);
            return vVar;
        }
        if (vVar2 == null) {
            return null;
        }
        vVar2.a();
        vVar2.A(f3.h.b(hVar), false);
        return vVar2;
    }

    public static b0 c() {
        return new b0(null, null);
    }

    public v a() {
        v vVar;
        v vVar2;
        f3.h e10 = u3.g0.f34458c.e();
        if (e10 == f3.h.UNDEFINED) {
            e10 = f3.h.PORTRAIT;
        }
        if (e10 == f3.h.PORTRAIT) {
            vVar = this.f30047a;
            vVar2 = this.f30048b;
        } else {
            vVar = this.f30048b;
            vVar2 = this.f30047a;
        }
        return b(vVar, vVar2, e10);
    }
}
