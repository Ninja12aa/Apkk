package w3;

import java.util.Set;
import t3.C1720b;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class s implements E3.b {

    /* renamed from: a, reason: collision with root package name */
    public final Set f13982a;

    /* renamed from: b, reason: collision with root package name */
    public final E3.b f13983b;

    public s(Set set, E3.b bVar) {
        this.f13982a = set;
        this.f13983b = bVar;
    }

    @Override // E3.b
    public final void a(E3.a aVar) {
        if (this.f13982a.contains(C1720b.class)) {
            this.f13983b.a(aVar);
            return;
        }
        throw new RuntimeException("Attempting to publish an undeclared event " + aVar + ".");
    }
}
