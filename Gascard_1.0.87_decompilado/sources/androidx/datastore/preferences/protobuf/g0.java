package androidx.datastore.preferences.protobuf;

import com.google.android.gms.internal.mlkit_vision_barcode_bundled.L0;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.M0;
import java.util.AbstractMap;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class g0 implements Iterator {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ int f5909H;

    /* renamed from: L, reason: collision with root package name */
    public int f5910L = -1;

    /* renamed from: M, reason: collision with root package name */
    public boolean f5911M;

    /* renamed from: Q, reason: collision with root package name */
    public Iterator f5912Q;

    /* renamed from: X, reason: collision with root package name */
    public final /* synthetic */ AbstractMap f5913X;

    public /* synthetic */ g0(AbstractMap abstractMap, int i6) {
        this.f5909H = i6;
        this.f5913X = abstractMap;
    }

    public Iterator a() {
        if (this.f5912Q == null) {
            this.f5912Q = ((e0) this.f5913X).f5896L.entrySet().iterator();
        }
        return this.f5912Q;
    }

    public Iterator b() {
        if (this.f5912Q == null) {
            this.f5912Q = ((L0) this.f5913X).f6743M.entrySet().iterator();
        }
        return this.f5912Q;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.f5909H) {
            case 0:
                int i6 = this.f5910L + 1;
                e0 e0Var = (e0) this.f5913X;
                if (i6 < e0Var.f5895H.size()) {
                    return true;
                }
                if (!e0Var.f5896L.isEmpty() && a().hasNext()) {
                    return true;
                }
                return false;
            default:
                int i7 = this.f5910L + 1;
                L0 l02 = (L0) this.f5913X;
                if (i7 < l02.f6742L) {
                    return true;
                }
                if (!l02.f6743M.isEmpty() && b().hasNext()) {
                    return true;
                }
                return false;
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f5909H) {
            case 0:
                this.f5911M = true;
                int i6 = this.f5910L + 1;
                this.f5910L = i6;
                e0 e0Var = (e0) this.f5913X;
                if (i6 < e0Var.f5895H.size()) {
                    return (Map.Entry) e0Var.f5895H.get(this.f5910L);
                }
                return (Map.Entry) a().next();
            default:
                this.f5911M = true;
                int i7 = this.f5910L + 1;
                this.f5910L = i7;
                L0 l02 = (L0) this.f5913X;
                if (i7 < l02.f6742L) {
                    return (M0) l02.f6741H[i7];
                }
                return (Map.Entry) b().next();
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        int i6 = this.f5909H;
        AbstractMap abstractMap = this.f5913X;
        switch (i6) {
            case 0:
                e0 e0Var = (e0) abstractMap;
                if (this.f5911M) {
                    this.f5911M = false;
                    int i7 = e0.f5894Y;
                    e0Var.b();
                    if (this.f5910L < e0Var.f5895H.size()) {
                        int i8 = this.f5910L;
                        this.f5910L = i8 - 1;
                        e0Var.h(i8);
                        return;
                    }
                    a().remove();
                    return;
                }
                throw new IllegalStateException("remove() was called before next()");
            default:
                L0 l02 = (L0) abstractMap;
                if (this.f5911M) {
                    this.f5911M = false;
                    int i9 = L0.f6740Z;
                    l02.g();
                    int i10 = this.f5910L;
                    if (i10 < l02.f6742L) {
                        this.f5910L = i10 - 1;
                        l02.e(i10);
                        return;
                    } else {
                        b().remove();
                        return;
                    }
                }
                throw new IllegalStateException("remove() was called before next()");
        }
    }
}
