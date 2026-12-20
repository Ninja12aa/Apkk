package p107gc;

import com.google.gson.Gson;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class N1 extends HashMap<String, Object> {
    public N1() {
    }

    public N1(Map<String, Object> map) {
        super(map);
    }

    @Override // java.util.AbstractMap
    public final String toString() {
        return new Gson().toJson(this);
    }
}
