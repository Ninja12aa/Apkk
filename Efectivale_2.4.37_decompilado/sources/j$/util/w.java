package j$.util;

import java.util.List;
import java.util.RandomAccess;

/* loaded from: classes2.dex */
public final class w extends q implements RandomAccess {
    private static final long serialVersionUID = -2542308836966382001L;

    @Override // j$.util.q, java.util.List
    public final List subList(int i6, int i7) {
        return new q(this.f12523b.subList(i6, i7));
    }

    private Object writeReplace() {
        return new q(this.f12523b);
    }
}
