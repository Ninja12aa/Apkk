package Y2;

import java.io.Serializable;

/* renamed from: Y2.q, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0509q extends AbstractC0428h implements Serializable {

    /* renamed from: S, reason: collision with root package name */
    public final Object f4846S;

    /* renamed from: T, reason: collision with root package name */
    public final C0419g f4847T;

    public C0509q(Object obj, C0419g c0419g) {
        this.f4846S = obj;
        this.f4847T = c0419g;
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.f4846S;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.f4847T;
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        throw new UnsupportedOperationException();
    }
}
