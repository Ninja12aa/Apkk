package O;

import android.util.ArrayMap;
import java.util.Map;

/* JADX INFO: compiled from: MutableTagBundle.java */
/* JADX INFO: loaded from: classes.dex */
public class b0 extends q0 {
    private b0(Map<String, Object> map) {
        super(map);
    }

    public static b0 a() {
        return new b0(new ArrayMap());
    }

    public static b0 b(q0 q0Var) {
        ArrayMap arrayMap = new ArrayMap();
        for (String str : q0Var.f5405a.keySet()) {
            arrayMap.put(str, q0Var.f5405a.get(str));
        }
        return new b0(arrayMap);
    }
}
