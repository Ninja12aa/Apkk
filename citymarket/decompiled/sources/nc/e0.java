package nc;

import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes3.dex */
public class e0 implements p {

    /* renamed from: a, reason: collision with root package name */
    private x f31976a;

    e0(x xVar) {
        this.f31976a = xVar;
    }

    @Override // nc.p
    public InputStream l() {
        return new l0(this.f31976a);
    }

    @Override // nc.d
    public s m() {
        try {
            return o();
        } catch (IOException e10) {
            throw new r("IOException converting stream to byte array: " + e10.getMessage(), e10);
        }
    }

    @Override // nc.v1
    public s o() {
        return new d0(zd.a.b(l()));
    }
}
