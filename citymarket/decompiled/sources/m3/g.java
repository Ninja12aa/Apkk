package m3;

import u3.g0;

/* loaded from: classes.dex */
public class g implements l3.h {

    /* renamed from: a, reason: collision with root package name */
    private final l3.g f30993a;

    public g(l3.g gVar) {
        this.f30993a = gVar;
    }

    @Override // l3.h
    public void a() {
        t3.a e10 = this.f30993a.e();
        for (int i10 = 0; i10 < e10.length(); i10++) {
            g0.f34456a.getDefinition().G(l3.j.d(e10.M(i10)));
        }
    }
}
