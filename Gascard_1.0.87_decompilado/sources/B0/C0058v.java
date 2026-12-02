package B0;

import g.AbstractC0999c;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: B0.v, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0058v extends AbstractC0999c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AtomicReference f630a;

    public C0058v(AtomicReference atomicReference) {
        this.f630a = atomicReference;
    }

    @Override // g.AbstractC0999c
    public final void a(Object obj) {
        AbstractC0999c abstractC0999c = (AbstractC0999c) this.f630a.get();
        if (abstractC0999c != null) {
            abstractC0999c.a(obj);
            return;
        }
        throw new IllegalStateException("Operation cannot be started before fragment is in created state");
    }
}
