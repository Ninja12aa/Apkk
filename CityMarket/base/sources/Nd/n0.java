package Nd;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.MutabilityQualifier;
import p174kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.NullabilityQualifier;

/* JADX INFO: compiled from: predefinedEnhancementInfo.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class n0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final Map<Integer, C0932h> f5231a;

    public n0(@NotNull Map<Integer, C0932h> map) {
        Intrinsics.checkNotNullParameter(map, "map");
        this.f5231a = map;
    }

    @NotNull
    public final n0 a() {
        Map<Integer, C0932h> map = this.f5231a;
        LinkedHashMap linkedHashMap = new LinkedHashMap(p174kotlin.collections.H.c(map.size()));
        Iterator<T> it = map.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            Object key = entry.getKey();
            C0932h c0932h = (C0932h) entry.getValue();
            NullabilityQualifier nullabilityQualifier = c0932h.f5203a;
            MutabilityQualifier mutabilityQualifier = c0932h.f5204b;
            boolean z10 = c0932h.f5205c;
            C0932h.a aVar = C0932h.f5201e;
            c0932h.getClass();
            linkedHashMap.put(key, new C0932h(nullabilityQualifier, mutabilityQualifier, z10, true));
        }
        return new n0(linkedHashMap);
    }
}
