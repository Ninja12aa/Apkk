package i7;

import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    private e f29330a;

    /* renamed from: b, reason: collision with root package name */
    private e f29331b;

    public d(e eVar, e eVar2) {
        this.f29330a = eVar;
        this.f29331b = eVar2;
    }

    public final e a() {
        return this.f29330a;
    }

    public final e b() {
        return this.f29331b;
    }

    public final d c(e eVar) {
        this.f29330a = eVar;
        return this;
    }

    public final d d(e eVar) {
        this.f29331b = eVar;
        return this;
    }

    public final JSONObject e() {
        JSONObject jSONObject = new JSONObject();
        e eVar = this.f29330a;
        if (eVar != null) {
            jSONObject.put("direct", eVar.e());
        }
        e eVar2 = this.f29331b;
        if (eVar2 != null) {
            jSONObject.put("indirect", eVar2.e());
        }
        return jSONObject;
    }

    public String toString() {
        return "OSOutcomeSource{directBody=" + this.f29330a + ", indirectBody=" + this.f29331b + '}';
    }
}
