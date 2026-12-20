package J5;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: com.google.mlkit:vision-common@@17.3.0 */
/* JADX INFO: loaded from: classes.dex */
public final class H5 extends E5 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final transient D5 f3461c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final transient Object[] f3462d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final transient int f3463e;

    public H5(D5 d10, Object[] objArr, int i10, int i11) {
        this.f3461c = d10;
        this.f3462d = objArr;
        this.f3463e = i11;
    }

    @Override // J5.C4
    public final int b(Object[] objArr) {
        return g().b(objArr);
    }

    @Override // J5.C4, java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            Object value = entry.getValue();
            if (value != null && value.equals(this.f3461c.get(key))) {
                return true;
            }
        }
        return false;
    }

    @Override // J5.C4
    /* JADX INFO: renamed from: e */
    public final A5 iterator() {
        return g().listIterator(0);
    }

    @Override // J5.E5, J5.C4, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final /* synthetic */ Iterator iterator() {
        return g().listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f3463e;
    }
}
