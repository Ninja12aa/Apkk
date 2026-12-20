package nc;

import java.io.IOException;

/* loaded from: classes3.dex */
public class p0 implements d, v1 {

    /* renamed from: a, reason: collision with root package name */
    private x f32015a;

    public p0(x xVar) {
        this.f32015a = xVar;
    }

    @Override // nc.d
    public s m() {
        try {
            return o();
        } catch (IOException e10) {
            throw new r("unable to get DER object", e10);
        } catch (IllegalArgumentException e11) {
            throw new r("unable to get DER object", e11);
        }
    }

    @Override // nc.v1
    public s o() {
        try {
            return new m1(this.f32015a.d());
        } catch (IllegalArgumentException e10) {
            throw new g(e10.getMessage(), e10);
        }
    }
}
