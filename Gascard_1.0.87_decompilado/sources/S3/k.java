package S3;

import a4.C0673b;
import a4.C0675d;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class k extends V3.v {

    /* renamed from: a, reason: collision with root package name */
    public D f4058a;

    @Override // S3.D
    public final Object a(C0673b c0673b) {
        D d6 = this.f4058a;
        if (d6 != null) {
            return d6.a(c0673b);
        }
        throw new IllegalStateException("Adapter for type with cyclic dependency has been used before dependency has been resolved");
    }

    @Override // S3.D
    public final void b(C0675d c0675d, Object obj) {
        D d6 = this.f4058a;
        if (d6 != null) {
            d6.b(c0675d, obj);
            return;
        }
        throw new IllegalStateException("Adapter for type with cyclic dependency has been used before dependency has been resolved");
    }

    @Override // V3.v
    public final D c() {
        D d6 = this.f4058a;
        if (d6 != null) {
            return d6;
        }
        throw new IllegalStateException("Adapter for type with cyclic dependency has been used before dependency has been resolved");
    }
}
