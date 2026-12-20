package i6;

import e3.c0;
import org.json.JSONObject;
import u3.g0;

/* loaded from: classes.dex */
public class b implements d {
    @Override // i6.d
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public c0 a(JSONObject jSONObject) {
        return g0.f34456a.getDefinition().j(jSONObject.getString("DataView"));
    }

    @Override // i6.d
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public JSONObject serialize(c0 c0Var) {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("DataView", c0Var.getName());
        return jSONObject;
    }
}
