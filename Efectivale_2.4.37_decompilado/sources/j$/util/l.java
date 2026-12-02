package j$.util;

import java.util.List;
import java.util.RandomAccess;

/* loaded from: classes2.dex */
public final class l extends j implements RandomAccess {
    private static final long serialVersionUID = 1530674583602358482L;

    @Override // j$.util.j, java.util.List
    public final List subList(int i6, int i7) {
        j jVar;
        synchronized (this.f12484b) {
            jVar = new j(this.f12486c.subList(i6, i7), this.f12484b);
        }
        return jVar;
    }

    private Object writeReplace() {
        return new j(this.f12486c);
    }
}
