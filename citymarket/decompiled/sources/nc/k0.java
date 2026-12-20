package nc;

import java.io.IOException;

/* loaded from: classes3.dex */
public class k0 implements d, v1 {

    /* renamed from: a, reason: collision with root package name */
    private boolean f32000a;

    /* renamed from: b, reason: collision with root package name */
    private int f32001b;

    /* renamed from: c, reason: collision with root package name */
    private x f32002c;

    k0(boolean z10, int i10, x xVar) {
        this.f32000a = z10;
        this.f32001b = i10;
        this.f32002c = xVar;
    }

    @Override // nc.d
    public s m() {
        try {
            return o();
        } catch (IOException e10) {
            throw new r(e10.getMessage());
        }
    }

    @Override // nc.v1
    public s o() {
        return this.f32002c.c(this.f32000a, this.f32001b);
    }
}
