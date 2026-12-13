package Z6;

import R2.C;
import z5.C1563d;

/* loaded from: classes.dex */
public final class r {

    /* renamed from: a, reason: collision with root package name */
    public final f f8216a;

    /* renamed from: b, reason: collision with root package name */
    public final String f8217b;

    /* renamed from: c, reason: collision with root package name */
    public final s f8218c;

    /* renamed from: d, reason: collision with root package name */
    public final C1563d f8219d;

    public r(f fVar, String str) {
        this(fVar, str, x.f8223b, null);
    }

    public final void a(String str, Object obj, q qVar) {
        this.f8216a.s(this.f8217b, this.f8218c.d(new o(str, obj)), qVar == null ? null : new a(1, this, qVar));
    }

    public final void b(p pVar) {
        String str = this.f8217b;
        f fVar = this.f8216a;
        C1563d c1563d = this.f8219d;
        if (c1563d != null) {
            fVar.y(str, pVar != null ? new C(26, this, pVar, false) : null, c1563d);
        } else {
            fVar.a(str, pVar != null ? new C(26, this, pVar, false) : null);
        }
    }

    public r(f fVar, String str, s sVar, C1563d c1563d) {
        this.f8216a = fVar;
        this.f8217b = str;
        this.f8218c = sVar;
        this.f8219d = c1563d;
    }
}
