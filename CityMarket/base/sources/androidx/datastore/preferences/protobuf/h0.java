package androidx.datastore.preferences.protobuf;

import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: SmallSortedMap.java */
/* JADX INFO: loaded from: classes.dex */
public class h0 extends i0<C1459v.b<Object>, Object> {
    public h0() {
        super(null);
    }

    @Override // androidx.datastore.preferences.protobuf.i0
    public final void g() {
        if (!this.f14728c) {
            for (int i10 = 0; i10 < this.f14726a.size(); i10++) {
                Map.Entry<C1459v.b<Object>, Object> entryC = c(i10);
                if (entryC.getKey().g()) {
                    entryC.setValue(Collections.unmodifiableList((List) entryC.getValue()));
                }
            }
            for (Map.Entry entry : d()) {
                if (((C1459v.b) entry.getKey()).g()) {
                    entry.setValue(Collections.unmodifiableList((List) entry.getValue()));
                }
            }
        }
        super.g();
    }

    @Override // androidx.datastore.preferences.protobuf.i0, java.util.AbstractMap, java.util.Map
    public final /* bridge */ /* synthetic */ Object put(Object obj, Object obj2) {
        return put((Comparable) obj, obj2);
    }
}
