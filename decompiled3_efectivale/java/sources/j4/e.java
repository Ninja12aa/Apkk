package j4;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public final class e extends f implements Iterable {

    /* renamed from: b, reason: collision with root package name */
    private final List f13046b = new ArrayList();

    public boolean equals(Object obj) {
        if (obj != this) {
            if (!(obj instanceof e) || !((e) obj).f13046b.equals(this.f13046b)) {
                return false;
            }
            return true;
        }
        return true;
    }

    public void h(f fVar) {
        if (fVar == null) {
            fVar = h.f13047b;
        }
        this.f13046b.add(fVar);
    }

    public int hashCode() {
        return this.f13046b.hashCode();
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        return this.f13046b.iterator();
    }
}
