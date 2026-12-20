package p107gc;

import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public class J4 implements InterfaceC2823u3, InterfaceC2802r0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f27813a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f27814b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C2825v f27815c;

    public J4(boolean z10, int i10, C2825v c2825v) {
        this.f27813a = z10;
        this.f27814b = i10;
        this.f27815c = c2825v;
    }

    @Override // p107gc.InterfaceC2802r0
    public final o5 a() {
        boolean z10 = this.f27813a;
        return this.f27815c.a(this.f27814b, z10);
    }

    @Override // p107gc.InterfaceC2823u3
    public final o5 c() {
        try {
            return a();
        } catch (IOException e10) {
            throw new h5(e10.getMessage());
        }
    }
}
