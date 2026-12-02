package j4;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class e extends f implements Iterable {

    /* renamed from: b, reason: collision with root package name */
    private final List f13049b = new ArrayList();

    public boolean equals(Object obj) {
        if (obj != this) {
            if (!(obj instanceof e) || !((e) obj).f13049b.equals(this.f13049b)) {
                return false;
            }
            return true;
        }
        return true;
    }

    public void h(f fVar) {
        if (fVar == null) {
            fVar = h.f13050b;
        }
        this.f13049b.add(fVar);
    }

    public int hashCode() {
        return this.f13049b.hashCode();
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        return this.f13049b.iterator();
    }
}
