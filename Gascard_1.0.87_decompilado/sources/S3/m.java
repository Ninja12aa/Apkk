package S3;

import B.AbstractC0025m0;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class m extends n implements Iterable {

    /* renamed from: H, reason: collision with root package name */
    public final ArrayList f4067H = new ArrayList();

    @Override // S3.n
    public final boolean d() {
        return g().d();
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (!(obj instanceof m) || !((m) obj).f4067H.equals(this.f4067H)) {
                return false;
            }
            return true;
        }
        return true;
    }

    @Override // S3.n
    public final String f() {
        return g().f();
    }

    public final n g() {
        ArrayList arrayList = this.f4067H;
        int size = arrayList.size();
        if (size == 1) {
            return (n) arrayList.get(0);
        }
        throw new IllegalStateException(AbstractC0025m0.i(size, "Array must have size 1, but has size "));
    }

    public final int hashCode() {
        return this.f4067H.hashCode();
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return this.f4067H.iterator();
    }
}
