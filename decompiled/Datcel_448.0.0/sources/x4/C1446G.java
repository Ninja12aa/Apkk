package x4;

import java.io.Serializable;

/* renamed from: x4.G, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1446G extends AbstractC1479o implements Serializable {
    private static final long serialVersionUID = 0;

    /* renamed from: a, reason: collision with root package name */
    public final Object f17490a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f17491b;

    public C1446G(Object obj, Object obj2) {
        this.f17490a = obj;
        this.f17491b = obj2;
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.f17490a;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.f17491b;
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        throw new UnsupportedOperationException();
    }
}
