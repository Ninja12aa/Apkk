package k5;

import I4.k;
import h5.s;
import java.util.concurrent.atomic.AtomicReferenceArray;

/* loaded from: classes.dex */
public final class j extends s {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AtomicReferenceArray f10547e;

    public j(long j, j jVar, int i5) {
        super(j, jVar, i5);
        this.f10547e = new AtomicReferenceArray(i.f10546f);
    }

    @Override // h5.s
    public final int f() {
        return i.f10546f;
    }

    @Override // h5.s
    public final void g(int i5, k kVar) {
        this.f10547e.set(i5, i.f10545e);
        h();
    }

    public final String toString() {
        return "SemaphoreSegment[id=" + this.f9951c + ", hashCode=" + hashCode() + ']';
    }
}
