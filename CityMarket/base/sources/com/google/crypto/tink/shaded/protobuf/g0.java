package com.google.crypto.tink.shaded.protobuf;

import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: SmallSortedMap.java */
/* JADX INFO: loaded from: classes.dex */
public class g0 extends h0<C2428v.b<Object>, Object> {
    public g0() {
        super(0);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.h0
    public final void g() {
        if (!this.f21290d) {
            for (int i10 = 0; i10 < this.f21288b; i10++) {
                h0.c cVarC = c(i10);
                if (((C2428v.b) cVarC.getKey()).g()) {
                    cVarC.setValue(Collections.unmodifiableList((List) cVarC.getValue()));
                }
            }
            for (Map.Entry entry : d()) {
                if (((C2428v.b) entry.getKey()).g()) {
                    entry.setValue(Collections.unmodifiableList((List) entry.getValue()));
                }
            }
        }
        super.g();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.h0, java.util.AbstractMap, java.util.Map
    public final /* bridge */ /* synthetic */ Object put(Object obj, Object obj2) {
        return put((Comparable) obj, obj2);
    }
}
