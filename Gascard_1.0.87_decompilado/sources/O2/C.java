package O2;

import java.io.Serializable;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class C extends AbstractC0333s implements Serializable {

    /* renamed from: H, reason: collision with root package name */
    public final Object f2319H;

    /* renamed from: L, reason: collision with root package name */
    public final Object f2320L;

    public C(Object obj, Object obj2) {
        this.f2319H = obj;
        this.f2320L = obj2;
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.f2319H;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.f2320L;
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        throw new UnsupportedOperationException();
    }
}
