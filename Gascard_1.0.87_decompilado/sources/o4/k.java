package o4;

import java.lang.ref.PhantomReference;
import java.lang.ref.ReferenceQueue;
import java.util.Set;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class k extends PhantomReference {

    /* renamed from: a, reason: collision with root package name */
    public final Set f12213a;

    /* renamed from: b, reason: collision with root package name */
    public final j f12214b;

    public /* synthetic */ k(C1500a c1500a, ReferenceQueue referenceQueue, Set set, j jVar) {
        super(c1500a, referenceQueue);
        this.f12213a = set;
        this.f12214b = jVar;
    }
}
