package U3;

import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class m extends AbstractSet {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ int f4460H;

    /* renamed from: L, reason: collision with root package name */
    public final /* synthetic */ o f4461L;

    public /* synthetic */ m(o oVar, int i6) {
        this.f4460H = i6;
        this.f4461L = oVar;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        switch (this.f4460H) {
            case 0:
                this.f4461L.clear();
                return;
            default:
                this.f4461L.clear();
                return;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0033 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:17:? A[RETURN, SYNTHETIC] */
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean contains(Object obj) {
        n a6;
        switch (this.f4460H) {
            case 0:
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                o oVar = this.f4461L;
                Map.Entry entry = (Map.Entry) obj;
                Object key = entry.getKey();
                n nVar = null;
                if (key != null) {
                    try {
                        a6 = oVar.a(key, false);
                    } catch (ClassCastException unused) {
                    }
                    if (a6 != null && Objects.equals(a6.f4469a0, entry.getValue())) {
                        nVar = a6;
                    }
                    if (nVar != null) {
                        return false;
                    }
                    return true;
                }
                a6 = null;
                if (a6 != null) {
                    nVar = a6;
                }
                if (nVar != null) {
                }
            default:
                return this.f4461L.containsKey(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        switch (this.f4460H) {
            case 0:
                return new l(this.f4461L, 0);
            default:
                return new l(this.f4461L, 1);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:29:? A[RETURN, SYNTHETIC] */
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean remove(Object obj) {
        n a6;
        switch (this.f4460H) {
            case 0:
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                Object key = entry.getKey();
                o oVar = this.f4461L;
                n nVar = null;
                if (key != null) {
                    try {
                        a6 = oVar.a(key, false);
                    } catch (ClassCastException unused) {
                    }
                    if (a6 != null && Objects.equals(a6.f4469a0, entry.getValue())) {
                        nVar = a6;
                    }
                    if (nVar != null) {
                        return false;
                    }
                    oVar.c(nVar, true);
                    return true;
                }
                a6 = null;
                if (a6 != null) {
                    nVar = a6;
                }
                if (nVar != null) {
                }
            default:
                o oVar2 = this.f4461L;
                n nVar2 = null;
                if (obj != null) {
                    try {
                        nVar2 = oVar2.a(obj, false);
                    } catch (ClassCastException unused2) {
                    }
                }
                if (nVar2 != null) {
                    oVar2.c(nVar2, true);
                }
                if (nVar2 == null) {
                    return false;
                }
                return true;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        switch (this.f4460H) {
            case 0:
                return this.f4461L.f4475Q;
            default:
                return this.f4461L.f4475Q;
        }
    }
}
