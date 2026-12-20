package nc;

import java.io.IOException;

/* loaded from: classes3.dex */
public abstract class d1 implements w {

    /* renamed from: a, reason: collision with root package name */
    private x f31971a;

    d1(x xVar) {
        this.f31971a = xVar;
    }

    @Override // nc.d
    public s m() {
        try {
            return o();
        } catch (IOException e10) {
            throw new r(e10.getMessage(), e10);
        }
    }

    @Override // nc.v1
    public s o() {
        return new r1(this.f31971a.d());
    }
}
