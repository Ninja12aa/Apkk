package nc;

import java.io.IOException;

/* loaded from: classes3.dex */
public abstract class b1 implements u {

    /* renamed from: a, reason: collision with root package name */
    private x f31959a;

    b1(x xVar) {
        this.f31959a = xVar;
    }

    @Override // nc.d
    public s m() {
        try {
            return o();
        } catch (IOException e10) {
            throw new IllegalStateException(e10.getMessage());
        }
    }

    @Override // nc.v1
    public s o() {
        return new p1(this.f31959a.d());
    }
}
