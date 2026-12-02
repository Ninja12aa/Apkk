package Y;

import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class d implements Iterator, Map.Entry {

    /* renamed from: H, reason: collision with root package name */
    public int f5234H;

    /* renamed from: L, reason: collision with root package name */
    public int f5235L = -1;

    /* renamed from: M, reason: collision with root package name */
    public boolean f5236M;

    /* renamed from: Q, reason: collision with root package name */
    public final /* synthetic */ f f5237Q;

    public d(f fVar) {
        this.f5237Q = fVar;
        this.f5234H = fVar.f5259M - 1;
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (this.f5236M) {
            if (obj instanceof Map.Entry) {
                Map.Entry entry = (Map.Entry) obj;
                Object key = entry.getKey();
                int i6 = this.f5235L;
                f fVar = this.f5237Q;
                if (G5.i.a(key, fVar.e(i6)) && G5.i.a(entry.getValue(), fVar.h(this.f5235L))) {
                    return true;
                }
                return false;
            }
            return false;
        }
        throw new IllegalStateException("This container does not support retaining Map.Entry objects");
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        if (this.f5236M) {
            return this.f5237Q.e(this.f5235L);
        }
        throw new IllegalStateException("This container does not support retaining Map.Entry objects");
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        if (this.f5236M) {
            return this.f5237Q.h(this.f5235L);
        }
        throw new IllegalStateException("This container does not support retaining Map.Entry objects");
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.f5235L < this.f5234H) {
            return true;
        }
        return false;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        int hashCode;
        if (this.f5236M) {
            int i6 = this.f5235L;
            f fVar = this.f5237Q;
            Object e5 = fVar.e(i6);
            Object h6 = fVar.h(this.f5235L);
            int i7 = 0;
            if (e5 == null) {
                hashCode = 0;
            } else {
                hashCode = e5.hashCode();
            }
            if (h6 != null) {
                i7 = h6.hashCode();
            }
            return hashCode ^ i7;
        }
        throw new IllegalStateException("This container does not support retaining Map.Entry objects");
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (hasNext()) {
            this.f5235L++;
            this.f5236M = true;
            return this;
        }
        throw new NoSuchElementException();
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (this.f5236M) {
            this.f5237Q.f(this.f5235L);
            this.f5235L--;
            this.f5234H--;
            this.f5236M = false;
            return;
        }
        throw new IllegalStateException();
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        if (this.f5236M) {
            return this.f5237Q.g(this.f5235L, obj);
        }
        throw new IllegalStateException("This container does not support retaining Map.Entry objects");
    }

    public final String toString() {
        return getKey() + "=" + getValue();
    }
}
