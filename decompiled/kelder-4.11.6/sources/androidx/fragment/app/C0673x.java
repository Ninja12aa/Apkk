package androidx.fragment.app;

import g.AbstractC1332c;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: androidx.fragment.app.x, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0673x extends AbstractC1332c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AtomicReference f6104a;

    public C0673x(AtomicReference atomicReference) {
        this.f6104a = atomicReference;
    }

    @Override // g.AbstractC1332c
    public final void a(Object obj) {
        AbstractC1332c abstractC1332c = (AbstractC1332c) this.f6104a.get();
        if (abstractC1332c == null) {
            throw new IllegalStateException("Operation cannot be started before fragment is in created state");
        }
        abstractC1332c.a(obj);
    }
}
