package g5;

import O2.J6;
import io.flutter.plugin.common.MethodCall;
import java.nio.ByteBuffer;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONTokener;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: g5.k, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1017k implements InterfaceC1019m {

    /* renamed from: a, reason: collision with root package name */
    public static final C1017k f7646a = new Object();

    @Override // g5.InterfaceC1019m
    public ByteBuffer a(Object obj) {
        JSONArray put = new JSONArray().put(J6.a(obj));
        if (put == null) {
            return null;
        }
        Object a6 = J6.a(put);
        if (a6 instanceof String) {
            C1026t c1026t = C1026t.f7652b;
            String quote = JSONObject.quote((String) a6);
            c1026t.getClass();
            return C1026t.d(quote);
        }
        C1026t c1026t2 = C1026t.f7652b;
        String obj2 = a6.toString();
        c1026t2.getClass();
        return C1026t.d(obj2);
    }

    @Override // g5.InterfaceC1019m
    public ByteBuffer b(String str, String str2) {
        JSONArray put = new JSONArray().put("error").put(J6.a(str)).put(JSONObject.NULL).put(J6.a(str2));
        if (put == null) {
            return null;
        }
        Object a6 = J6.a(put);
        if (a6 instanceof String) {
            C1026t c1026t = C1026t.f7652b;
            String quote = JSONObject.quote((String) a6);
            c1026t.getClass();
            return C1026t.d(quote);
        }
        C1026t c1026t2 = C1026t.f7652b;
        String obj = a6.toString();
        c1026t2.getClass();
        return C1026t.d(obj);
    }

    @Override // g5.InterfaceC1019m
    public ByteBuffer c(String str, String str2, Object obj) {
        JSONArray put = new JSONArray().put(str).put(J6.a(str2)).put(J6.a(obj));
        if (put == null) {
            return null;
        }
        Object a6 = J6.a(put);
        if (a6 instanceof String) {
            C1026t c1026t = C1026t.f7652b;
            String quote = JSONObject.quote((String) a6);
            c1026t.getClass();
            return C1026t.d(quote);
        }
        C1026t c1026t2 = C1026t.f7652b;
        String obj2 = a6.toString();
        c1026t2.getClass();
        return C1026t.d(obj2);
    }

    @Override // g5.InterfaceC1019m
    public MethodCall d(ByteBuffer byteBuffer) {
        Object nextValue;
        Object obj = null;
        try {
            if (byteBuffer == null) {
                nextValue = null;
            } else {
                try {
                    C1026t.f7652b.getClass();
                    JSONTokener jSONTokener = new JSONTokener(C1026t.c(byteBuffer));
                    nextValue = jSONTokener.nextValue();
                    if (jSONTokener.more()) {
                        throw new IllegalArgumentException("Invalid JSON");
                    }
                } catch (JSONException e5) {
                    throw new IllegalArgumentException("Invalid JSON", e5);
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
                    return new MethodCall((String) obj2, obj);
                }
            }
            throw new IllegalArgumentException("Invalid method call: " + nextValue);
        } catch (JSONException e6) {
            throw new IllegalArgumentException("Invalid JSON", e6);
        }
    }

    @Override // g5.InterfaceC1019m
    public Object e(ByteBuffer byteBuffer) {
        try {
            try {
                C1026t.f7652b.getClass();
                JSONTokener jSONTokener = new JSONTokener(C1026t.c(byteBuffer));
                Object nextValue = jSONTokener.nextValue();
                if (!jSONTokener.more()) {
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
                                throw new C1015i((String) obj2, (String) opt2, obj);
                            }
                        }
                    }
                    throw new IllegalArgumentException("Invalid envelope: " + nextValue);
                }
                throw new IllegalArgumentException("Invalid JSON");
            } catch (JSONException e5) {
                throw new IllegalArgumentException("Invalid JSON", e5);
            }
        } catch (JSONException e6) {
            throw new IllegalArgumentException("Invalid JSON", e6);
        }
    }

    @Override // g5.InterfaceC1019m
    public ByteBuffer f(MethodCall methodCall) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("method", methodCall.f7810a);
            jSONObject.put("args", J6.a(methodCall.f7811b));
            Object a6 = J6.a(jSONObject);
            if (a6 instanceof String) {
                C1026t c1026t = C1026t.f7652b;
                String quote = JSONObject.quote((String) a6);
                c1026t.getClass();
                return C1026t.d(quote);
            }
            C1026t c1026t2 = C1026t.f7652b;
            String obj = a6.toString();
            c1026t2.getClass();
            return C1026t.d(obj);
        } catch (JSONException e5) {
            throw new IllegalArgumentException("Invalid JSON", e5);
        }
    }
}
