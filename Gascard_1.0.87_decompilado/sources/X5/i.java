package X5;

import U5.s;
import java.util.concurrent.atomic.AtomicReferenceArray;
import v5.j;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class i extends s {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AtomicReferenceArray f5225e;

    public i(long j, i iVar, int i6) {
        super(j, iVar, i6);
        this.f5225e = new AtomicReferenceArray(h.f5224f);
    }

    @Override // U5.s
    public final int f() {
        return h.f5224f;
    }

    @Override // U5.s
    public final void g(int i6, j jVar) {
        this.f5225e.set(i6, h.f5223e);
        h();
    }

    public final String toString() {
        return "SemaphoreSegment[id=" + this.f4530c + ", hashCode=" + hashCode() + ']';
    }
}
