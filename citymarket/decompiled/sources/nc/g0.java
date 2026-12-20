package nc;

import java.io.IOException;

/* loaded from: classes3.dex */
public class g0 implements u {

    /* renamed from: a, reason: collision with root package name */
    private x f31982a;

    g0(x xVar) {
        this.f31982a = xVar;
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
        return new f0(this.f31982a.d());
    }
}
