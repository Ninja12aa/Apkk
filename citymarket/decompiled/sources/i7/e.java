package i7;

import aa.g;
import aa.k;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    private JSONArray f29332a;

    /* renamed from: b, reason: collision with root package name */
    private JSONArray f29333b;

    /* JADX WARN: Multi-variable type inference failed */
    public e() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public final JSONArray a() {
        return this.f29333b;
    }

    public final JSONArray b() {
        return this.f29332a;
    }

    public final void c(JSONArray jSONArray) {
        this.f29333b = jSONArray;
    }

    public final void d(JSONArray jSONArray) {
        this.f29332a = jSONArray;
    }

    public final JSONObject e() {
        JSONObject put = new JSONObject().put("notification_ids", this.f29332a).put("in_app_message_ids", this.f29333b);
        k.e(put, "JSONObject()\n           …AM_IDS, inAppMessagesIds)");
        return put;
    }

    public String toString() {
        return "OSOutcomeSourceBody{notificationIds=" + this.f29332a + ", inAppMessagesIds=" + this.f29333b + '}';
    }

    public e(JSONArray jSONArray, JSONArray jSONArray2) {
        this.f29332a = jSONArray;
        this.f29333b = jSONArray2;
    }

    public /* synthetic */ e(JSONArray jSONArray, JSONArray jSONArray2, int i10, g gVar) {
        this((i10 & 1) != 0 ? new JSONArray() : jSONArray, (i10 & 2) != 0 ? new JSONArray() : jSONArray2);
    }
}
