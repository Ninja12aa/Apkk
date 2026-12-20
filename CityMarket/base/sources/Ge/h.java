package Ge;

import java.util.Iterator;
import p174kotlin.Metadata;

/* JADX INFO: compiled from: SerialDescriptor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0010(\n\u0002\u0018\u0002\n\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"LGe/h;", "", "LGe/f;", "kotlinx-serialization-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class h implements Iterator<f>, p219nd.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f2499a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ f f2500b;

    public h(f fVar) {
        this.f2500b = fVar;
        this.f2499a = fVar.j();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f2499a > 0;
    }

    @Override // java.util.Iterator
    public final f next() {
        f fVar = this.f2500b;
        int iJ = fVar.j();
        int i10 = this.f2499a;
        this.f2499a = i10 - 1;
        return fVar.m(iJ - i10);
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
