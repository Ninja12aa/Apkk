package androidx.work;

import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class OverwritingInputMerger extends g {
    @Override // androidx.work.g
    @NonNull
    public final d a(@NonNull ArrayList arrayList) {
        d.a aVar = new d.a();
        HashMap map = new HashMap();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            map.putAll(Collections.unmodifiableMap(((d) it.next()).f16081a));
        }
        aVar.b(map);
        return aVar.a();
    }
}
