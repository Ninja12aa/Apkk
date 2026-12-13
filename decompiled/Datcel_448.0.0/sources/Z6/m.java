package Z6;

import java.nio.ByteBuffer;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONTokener;

/* loaded from: classes.dex */
public final class m implements s {

    /* renamed from: a, reason: collision with root package name */
    public static final m f8213a = new m();

    @Override // Z6.s
    public ByteBuffer a(Object obj) {
        JSONArray put = new JSONArray().put(D2.e.J(obj));
        if (put == null) {
            return null;
        }
        Object J8 = D2.e.J(put);
        if (J8 instanceof String) {
            y yVar = y.f8226b;
            String quote = JSONObject.quote((String) J8);
            yVar.getClass();
            return y.d(quote);
        }
        y yVar2 = y.f8226b;
        String obj2 = J8.toString();
        yVar2.getClass();
        return y.d(obj2);
    }

    @Override // Z6.s
    public ByteBuffer b(String str, String str2) {
        JSONArray put = new JSONArray().put("error").put(D2.e.J(str)).put(JSONObject.NULL).put(D2.e.J(str2));
        if (put == null) {
            return null;
        }
        Object J8 = D2.e.J(put);
        if (J8 instanceof String) {
            y yVar = y.f8226b;
            String quote = JSONObject.quote((String) J8);
            yVar.getClass();
            return y.d(quote);
        }
        y yVar2 = y.f8226b;
        String obj = J8.toString();
        yVar2.getClass();
        return y.d(obj);
    }

    @Override // Z6.s
    public ByteBuffer c(Object obj, String str, String str2) {
        JSONArray put = new JSONArray().put(str).put(D2.e.J(str2)).put(D2.e.J(obj));
        if (put == null) {
            return null;
        }
        Object J8 = D2.e.J(put);
        if (J8 instanceof String) {
            y yVar = y.f8226b;
            String quote = JSONObject.quote((String) J8);
            yVar.getClass();
            return y.d(quote);
        }
        y yVar2 = y.f8226b;
        String obj2 = J8.toString();
        yVar2.getClass();
        return y.d(obj2);
    }

    @Override // Z6.s
    public ByteBuffer d(o oVar) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("method", oVar.f8214a);
            jSONObject.put("args", D2.e.J(oVar.f8215b));
            Object J8 = D2.e.J(jSONObject);
            if (J8 instanceof String) {
                y yVar = y.f8226b;
                String quote = JSONObject.quote((String) J8);
                yVar.getClass();
                return y.d(quote);
            }
            y yVar2 = y.f8226b;
            String obj = J8.toString();
            yVar2.getClass();
            return y.d(obj);
        } catch (JSONException e9) {
            throw new IllegalArgumentException("Invalid JSON", e9);
        }
    }

    @Override // Z6.s
    public o e(ByteBuffer byteBuffer) {
        Object nextValue;
        Object obj = null;
        try {
            if (byteBuffer == null) {
                nextValue = null;
            } else {
                try {
                    y.f8226b.getClass();
                    JSONTokener jSONTokener = new JSONTokener(y.c(byteBuffer));
                    nextValue = jSONTokener.nextValue();
                    if (jSONTokener.more()) {
                        throw new IllegalArgumentException("Invalid JSON");
                    }
                } catch (JSONException e9) {
                    throw new IllegalArgumentException("Invalid JSON", e9);
                }
            }
            if (nextValue instanceof JSONObject) {
                JSONObject jSONObject = (JSONObject) nextValue;
                Object obj2 = jSONObject.get("method");
                Object opt = jSONObject.opt("args");
                if (opt != JSONObject.NULL) {
                    obj = opt;
                }
                if (obj2 instanceof String) {
                    return new o((String) obj2, obj);
                }
            }
            throw new IllegalArgumentException("Invalid method call: " + nextValue);
        } catch (JSONException e10) {
            throw new IllegalArgumentException("Invalid JSON", e10);
        }
    }

    @Override // Z6.s
    public Object f(ByteBuffer byteBuffer) {
        try {
            try {
                y.f8226b.getClass();
                JSONTokener jSONTokener = new JSONTokener(y.c(byteBuffer));
                Object nextValue = jSONTokener.nextValue();
                if (jSONTokener.more()) {
                    throw new IllegalArgumentException("Invalid JSON");
                }
                if (nextValue instanceof JSONArray) {
                    JSONArray jSONArray = (JSONArray) nextValue;
                    Object obj = null;
                    if (jSONArray.length() == 1) {
                        Object opt = jSONArray.opt(0);
                        if (opt == JSONObject.NULL) {
                            return null;
                        }
                        return opt;
                    }
                    if (jSONArray.length() == 3) {
                        Object obj2 = jSONArray.get(0);
                        Object opt2 = jSONArray.opt(1);
                        Object obj3 = JSONObject.NULL;
                        if (opt2 == obj3) {
                            opt2 = null;
                        }
                        Object opt3 = jSONArray.opt(2);
                        if (opt3 != obj3) {
                            obj = opt3;
                        }
                        if ((obj2 instanceof String) && (opt2 == null || (opt2 instanceof String))) {
                            throw new k(obj, (String) obj2, (String) opt2);
                        }
                    }
                }
                throw new IllegalArgumentException("Invalid envelope: " + nextValue);
            } catch (JSONException e9) {
                throw new IllegalArgumentException("Invalid JSON", e9);
            }
        } catch (JSONException e10) {
            throw new IllegalArgumentException("Invalid JSON", e10);
        }
    }
}
