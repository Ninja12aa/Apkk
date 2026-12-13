package B7;

import z7.InterfaceC1572f;
import z7.k;
import z7.l;

/* loaded from: classes.dex */
public abstract class g extends a {
    public g(InterfaceC1572f interfaceC1572f) {
        super(interfaceC1572f);
        if (interfaceC1572f != null && interfaceC1572f.getContext() != l.f18074a) {
            throw new IllegalArgumentException("Coroutines with restricted suspension must have EmptyCoroutineContext");
        }
    }

    @Override // z7.InterfaceC1572f
    public final k getContext() {
        return l.f18074a;
    }
}
