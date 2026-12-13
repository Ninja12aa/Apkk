package Z7;

import V7.t;
import java.util.concurrent.atomic.AtomicReferenceArray;
import z7.k;

/* loaded from: classes.dex */
public final class j extends t {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AtomicReferenceArray f8248e;

    public j(long j9, j jVar, int i9) {
        super(j9, jVar, i9);
        this.f8248e = new AtomicReferenceArray(i.f8247f);
    }

    @Override // V7.t
    public final int g() {
        return i.f8247f;
    }

    @Override // V7.t
    public final void h(int i9, k kVar) {
        this.f8248e.set(i9, i.f8246e);
        i();
    }

    public final String toString() {
        return "SemaphoreSegment[id=" + this.f7152c + ", hashCode=" + hashCode() + ']';
    }
}
