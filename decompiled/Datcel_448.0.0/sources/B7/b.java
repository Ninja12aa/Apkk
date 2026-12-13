package B7;

import z7.InterfaceC1572f;
import z7.k;

/* loaded from: classes.dex */
public final class b implements InterfaceC1572f {

    /* renamed from: a, reason: collision with root package name */
    public static final b f457a = new b();

    @Override // z7.InterfaceC1572f
    public final k getContext() {
        throw new IllegalStateException("This continuation is already complete");
    }

    @Override // z7.InterfaceC1572f
    public final void resumeWith(Object obj) {
        throw new IllegalStateException("This continuation is already complete");
    }

    public final String toString() {
        return "This continuation is already complete";
    }
}
