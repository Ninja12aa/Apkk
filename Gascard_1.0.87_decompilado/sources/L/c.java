package L;

import B.InterfaceC0007d0;
import H.InterfaceC0104v;
import H.R0;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class c implements InterfaceC0007d0 {

    /* renamed from: a, reason: collision with root package name */
    public final InterfaceC0104v f1707a;

    public c(InterfaceC0104v interfaceC0104v) {
        this.f1707a = interfaceC0104v;
    }

    @Override // B.InterfaceC0007d0
    public final R0 a() {
        return this.f1707a.a();
    }

    @Override // B.InterfaceC0007d0
    public final int b() {
        int ordinal = this.f1707a.b().ordinal();
        if (ordinal == 1) {
            return 2;
        }
        if (ordinal == 2) {
            return 3;
        }
        if (ordinal == 3) {
            return 1;
        }
        return 0;
    }

    @Override // B.InterfaceC0007d0
    public final long d() {
        return this.f1707a.d();
    }

    @Override // B.InterfaceC0007d0
    public final int e() {
        return 0;
    }
}
