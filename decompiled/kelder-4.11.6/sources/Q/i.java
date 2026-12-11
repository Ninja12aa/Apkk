package Q;

import D.AbstractC0076d0;
import D.D;
import F.s;
import java.util.UUID;

/* loaded from: classes.dex */
public final class i extends AbstractC0076d0 {

    /* renamed from: b, reason: collision with root package name */
    public final String f2929b;

    /* renamed from: c, reason: collision with root package name */
    public int f2930c;

    public i(D d4) {
        super(d4);
        this.f2929b = "virtual-" + d4.f() + "-" + UUID.randomUUID().toString();
    }

    @Override // D.AbstractC0076d0, D.D
    public final int b() {
        return g(0);
    }

    @Override // D.AbstractC0076d0, D.D
    public final String f() {
        return this.f2929b;
    }

    @Override // D.AbstractC0076d0, D.D
    public final int g(int i5) {
        return s.h(super.g(i5) - this.f2930c);
    }
}
