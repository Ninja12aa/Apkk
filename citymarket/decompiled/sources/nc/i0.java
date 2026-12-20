package nc;

import java.io.IOException;

/* loaded from: classes3.dex */
public class i0 implements w {

    /* renamed from: a, reason: collision with root package name */
    private x f31992a;

    i0(x xVar) {
        this.f31992a = xVar;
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
        return new h0(this.f31992a.d());
    }
}
