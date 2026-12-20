package nc;

import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes3.dex */
public class x0 implements p {

    /* renamed from: a, reason: collision with root package name */
    private u1 f32043a;

    x0(u1 u1Var) {
        this.f32043a = u1Var;
    }

    @Override // nc.p
    public InputStream l() {
        return this.f32043a;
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
        return new w0(this.f32043a.e());
    }
}
