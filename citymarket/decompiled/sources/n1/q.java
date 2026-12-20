package n1;

import java.util.Collections;

/* loaded from: classes.dex */
public class q extends a {

    /* renamed from: i, reason: collision with root package name */
    private final Object f31525i;

    public q(x1.c cVar) {
        this(cVar, null);
    }

    @Override // n1.a
    float c() {
        return 1.0f;
    }

    @Override // n1.a
    public Object h() {
        x1.c cVar = this.f31467e;
        Object obj = this.f31525i;
        return cVar.b(0.0f, 0.0f, obj, obj, f(), f(), f());
    }

    @Override // n1.a
    Object i(x1.a aVar, float f10) {
        return h();
    }

    @Override // n1.a
    public void k() {
        if (this.f31467e != null) {
            super.k();
        }
    }

    @Override // n1.a
    public void m(float f10) {
        this.f31466d = f10;
    }

    public q(x1.c cVar, Object obj) {
        super(Collections.emptyList());
        n(cVar);
        this.f31525i = obj;
    }
}
