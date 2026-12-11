package K3;

import E2.y;
import java.lang.ref.PhantomReference;
import java.lang.ref.ReferenceQueue;
import java.util.Set;

/* loaded from: classes.dex */
public final class m extends PhantomReference {

    /* renamed from: a, reason: collision with root package name */
    public final Set f2299a;

    /* renamed from: b, reason: collision with root package name */
    public final y f2300b;

    public /* synthetic */ m(a aVar, ReferenceQueue referenceQueue, Set set, y yVar) {
        super(aVar, referenceQueue);
        this.f2299a = set;
        this.f2300b = yVar;
    }
}
