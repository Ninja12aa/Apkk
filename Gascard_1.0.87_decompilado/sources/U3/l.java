package U3;

import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class l implements Iterator {

    /* renamed from: H, reason: collision with root package name */
    public n f4455H;

    /* renamed from: L, reason: collision with root package name */
    public n f4456L = null;

    /* renamed from: M, reason: collision with root package name */
    public int f4457M;

    /* renamed from: Q, reason: collision with root package name */
    public final /* synthetic */ o f4458Q;

    /* renamed from: X, reason: collision with root package name */
    public final /* synthetic */ int f4459X;

    public l(o oVar, int i6) {
        this.f4459X = i6;
        this.f4458Q = oVar;
        this.f4455H = oVar.f4477Y.f4465Q;
        this.f4457M = oVar.f4476X;
    }

    public final Object a() {
        return b();
    }

    public final n b() {
        n nVar = this.f4455H;
        o oVar = this.f4458Q;
        if (nVar != oVar.f4477Y) {
            if (oVar.f4476X == this.f4457M) {
                this.f4455H = nVar.f4465Q;
                this.f4456L = nVar;
                return nVar;
            }
            throw new ConcurrentModificationException();
        }
        throw new NoSuchElementException();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.f4455H != this.f4458Q.f4477Y) {
            return true;
        }
        return false;
    }

    @Override // java.util.Iterator
    public Object next() {
        switch (this.f4459X) {
            case 1:
                return b().f4467Y;
            default:
                return a();
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        n nVar = this.f4456L;
        if (nVar != null) {
            o oVar = this.f4458Q;
            oVar.c(nVar, true);
            this.f4456L = null;
            this.f4457M = oVar.f4476X;
            return;
        }
        throw new IllegalStateException();
    }
}
