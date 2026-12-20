package o5;

import java.util.Date;
import org.json.JSONObject;
import u3.g0;

/* loaded from: classes.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    private final String f32120a;

    /* renamed from: b, reason: collision with root package name */
    private final String f32121b;

    /* renamed from: c, reason: collision with root package name */
    private final String f32122c;

    /* renamed from: d, reason: collision with root package name */
    private final Date f32123d;

    /* renamed from: e, reason: collision with root package name */
    private final String f32124e;

    /* renamed from: f, reason: collision with root package name */
    private final Date f32125f;

    /* renamed from: g, reason: collision with root package name */
    private final String f32126g;

    private b(JSONObject jSONObject) {
        this.f32120a = jSONObject.optString("Id");
        this.f32121b = jSONObject.optString("Name");
        this.f32122c = jSONObject.optString("ISO_3");
        this.f32123d = g0.f34473r.b(jSONObject.optString("DateCreated"));
        this.f32124e = jSONObject.optString("UserCreated");
        this.f32125f = g0.f34473r.b(jSONObject.optString("DateUpdated"));
        this.f32126g = jSONObject.optString("UserUpdated");
    }

    static b a(JSONObject jSONObject) {
        if (jSONObject != null) {
            return new b(jSONObject);
        }
        return null;
    }
}
