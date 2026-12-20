package p051d3;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MapExtensions.kt */
/* JADX INFO: loaded from: classes.dex */
public final class i {
    @NotNull
    public static final HashMap a(@NotNull Map map) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        HashMap map2 = new HashMap();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : map.entrySet()) {
            if (entry.getKey() != null && entry.getValue() != null) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        for (Map.Entry entry2 : linkedHashMap.entrySet()) {
            Object key = entry2.getKey();
            Intrinsics.c(key);
            Object value = entry2.getValue();
            Intrinsics.c(value);
            map2.put(key, value);
        }
        return map2;
    }
}
