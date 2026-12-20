package p174kotlin.reflect.jvm.internal.impl.protobuf;

import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: SmallSortedMap.java */
/* JADX INFO: loaded from: classes3.dex */
public final class t extends u<Object, Object> {
    public t(int i10) {
        super(i10, null);
    }

    /* JADX WARN: Type inference failed for: r2v11, types: [java.lang.Object, java.util.List] */
    @Override // p174kotlin.reflect.jvm.internal.impl.protobuf.u
    public final void e() {
        if (!this.f32513d) {
            for (int i10 = 0; i10 < this.f32511b.size(); i10++) {
                u<K, V>.b bVar = this.f32511b.get(i10);
                if (((g.b) bVar.getKey()).g()) {
                    bVar.setValue(Collections.unmodifiableList((List) bVar.getValue()));
                }
            }
            for (Map.Entry<Object, Object> entry : c()) {
                if (((g.b) entry.getKey()).g()) {
                    entry.setValue(Collections.unmodifiableList((List) entry.getValue()));
                }
            }
        }
        super.e();
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.protobuf.u, java.util.AbstractMap, java.util.Map
    public final /* bridge */ /* synthetic */ Object put(Object obj, Object obj2) {
        return put((g.b) obj, obj2);
    }
}
