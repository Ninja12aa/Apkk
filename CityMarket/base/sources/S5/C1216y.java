package S5;

import java.util.Iterator;
import java.util.Objects;

/* JADX INFO: renamed from: S5.y, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1216y implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Iterator f7828a;

    public C1216y(C1223z c1223z) {
        Objects.requireNonNull(c1223z);
        this.f7828a = c1223z.f7839a.keySet().iterator();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f7828a.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        return (String) this.f7828a.next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Remove not supported");
    }
}
