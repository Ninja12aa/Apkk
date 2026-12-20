package i6;

import e3.b0;
import org.json.JSONObject;
import u3.g0;

/* loaded from: classes.dex */
public class a implements d {
    @Override // i6.d
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public b0 a(JSONObject jSONObject) {
        return g0.f34456a.getDefinition().i(jSONObject.getString("DataSource"));
    }

    @Override // i6.d
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public JSONObject serialize(b0 b0Var) {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("DataSource", b0Var.getName());
        return jSONObject;
    }
}
