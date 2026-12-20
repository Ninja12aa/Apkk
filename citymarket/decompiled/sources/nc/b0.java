package nc;

import java.io.IOException;

/* loaded from: classes3.dex */
public class b0 implements d, v1 {

    /* renamed from: a, reason: collision with root package name */
    private final int f31957a;

    /* renamed from: b, reason: collision with root package name */
    private final x f31958b;

    b0(int i10, x xVar) {
        this.f31957a = i10;
        this.f31958b = xVar;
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
        return new a0(this.f31957a, this.f31958b.d());
    }
}
