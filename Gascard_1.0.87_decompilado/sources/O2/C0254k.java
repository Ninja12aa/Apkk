package O2;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: O2.k, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0254k implements Iterator {

    /* renamed from: H, reason: collision with root package name */
    public final Iterator f2964H;

    /* renamed from: L, reason: collision with root package name */
    public Object f2965L = null;

    /* renamed from: M, reason: collision with root package name */
    public Collection f2966M = null;

    /* renamed from: Q, reason: collision with root package name */
    public Iterator f2967Q = I.zza;

    /* renamed from: X, reason: collision with root package name */
    public final /* synthetic */ C0363v f2968X;

    public C0254k(C0363v c0363v) {
        this.f2968X = c0363v;
        this.f2964H = c0363v.f3082Q.entrySet().iterator();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (!this.f2964H.hasNext() && !this.f2967Q.hasNext()) {
            return false;
        }
        return true;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!this.f2967Q.hasNext()) {
            Map.Entry entry = (Map.Entry) this.f2964H.next();
            this.f2965L = entry.getKey();
            Collection collection = (Collection) entry.getValue();
            this.f2966M = collection;
            this.f2967Q = collection.iterator();
        }
        return new C(this.f2965L, this.f2967Q.next());
    }

    @Override // java.util.Iterator
    public final void remove() {
        this.f2967Q.remove();
        Collection collection = this.f2966M;
        Objects.requireNonNull(collection);
        if (collection.isEmpty()) {
            this.f2964H.remove();
        }
        C0363v c0363v = this.f2968X;
        c0363v.f3083X--;
    }
}
