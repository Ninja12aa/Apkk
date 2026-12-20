package y3;

import android.content.Context;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class y1 implements u3.y {

    /* renamed from: a, reason: collision with root package name */
    private final Context f36417a;

    public y1(Context context) {
        this.f36417a = context;
    }

    @Override // u3.y
    public t3.b a() {
        return new p5.b(new JSONObject());
    }

    @Override // u3.y
    public t3.a b() {
        return new p5.a(new JSONArray());
    }

    @Override // u3.y
    public t3.b c(String str) {
        try {
            return new p5.b(new JSONObject(str));
        } catch (JSONException unused) {
            return null;
        }
    }

    @Override // u3.y
    public t3.a d(String str) {
        try {
            return new p5.a(new JSONArray(str));
        } catch (JSONException unused) {
            return null;
        }
    }

    @Override // u3.y
    public t3.b e(Object obj) {
        t3.a f10;
        t3.b bVar = (t3.b) n5.d.a(t3.b.class, obj);
        if (bVar == null && (obj instanceof JSONObject)) {
            bVar = new p5.b((JSONObject) obj);
        }
        if (bVar == null && (obj instanceof String)) {
            bVar = c((String) obj);
        }
        return (bVar == null && (f10 = f(obj)) != null && f10.length() == 1) ? f10.M(0) : bVar;
    }

    @Override // u3.y
    public t3.a f(Object obj) {
        t3.b bVar;
        t3.a aVar = (t3.a) n5.d.a(t3.a.class, obj);
        if (aVar == null && (bVar = (t3.b) n5.d.a(t3.b.class, obj)) != null) {
            aVar = u3.g0.f34472q.b();
            aVar.b0(bVar);
        }
        if (aVar == null && (obj instanceof JSONArray)) {
            aVar = new p5.a((JSONArray) obj);
        }
        return (aVar == null && (obj instanceof String)) ? d((String) obj) : aVar;
    }
}
