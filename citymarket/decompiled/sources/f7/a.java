package f7;

import aa.k;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    private c f27833a;

    /* renamed from: b, reason: collision with root package name */
    private b f27834b;

    /* renamed from: c, reason: collision with root package name */
    private JSONArray f27835c;

    public a(b bVar, c cVar, JSONArray jSONArray) {
        k.f(bVar, "influenceChannel");
        k.f(cVar, "influenceType");
        this.f27834b = bVar;
        this.f27833a = cVar;
        this.f27835c = jSONArray;
    }

    public final a a() {
        return new a(this.f27834b, this.f27833a, this.f27835c);
    }

    public final JSONArray b() {
        return this.f27835c;
    }

    public final b c() {
        return this.f27834b;
    }

    public final c d() {
        return this.f27833a;
    }

    public final void e(JSONArray jSONArray) {
        this.f27835c = jSONArray;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || (!k.a(a.class, obj.getClass()))) {
            return false;
        }
        a aVar = (a) obj;
        return this.f27834b == aVar.f27834b && this.f27833a == aVar.f27833a;
    }

    public final void f(c cVar) {
        k.f(cVar, "<set-?>");
        this.f27833a = cVar;
    }

    public final String g() {
        JSONObject put = new JSONObject().put("influence_channel", this.f27834b.toString()).put("influence_type", this.f27833a.toString());
        JSONArray jSONArray = this.f27835c;
        String jSONObject = put.put("influence_ids", jSONArray != null ? String.valueOf(jSONArray) : "").toString();
        k.e(jSONObject, "JSONObject()\n           …)\n            .toString()");
        return jSONObject;
    }

    public int hashCode() {
        return (this.f27834b.hashCode() * 31) + this.f27833a.hashCode();
    }

    public String toString() {
        return "SessionInfluence{influenceChannel=" + this.f27834b + ", influenceType=" + this.f27833a + ", ids=" + this.f27835c + '}';
    }

    public a(String str) {
        k.f(str, "jsonString");
        JSONObject jSONObject = new JSONObject(str);
        String string = jSONObject.getString("influence_channel");
        String string2 = jSONObject.getString("influence_type");
        String string3 = jSONObject.getString("influence_ids");
        this.f27834b = b.f27839e.a(string);
        this.f27833a = c.f27846f.a(string2);
        k.e(string3, "ids");
        this.f27835c = string3.length() == 0 ? null : new JSONArray(string3);
    }
}
