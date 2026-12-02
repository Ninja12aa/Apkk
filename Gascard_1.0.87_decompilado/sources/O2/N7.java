package O2;

import android.util.Log;
import io.sentry.SentryBaseEvent;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import o4.C1501b;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONTokener;
import t1.C1693A;
import t1.C1696b;
import t1.C1699e;
import t5.AbstractC1731j;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract class N7 {
    public static ArrayList a(AbstractList abstractList, HttpURLConnection httpURLConnection, t1.n nVar) {
        G5.i.f("requests", abstractList);
        ArrayList arrayList = new ArrayList(AbstractC1731j.f(abstractList));
        Iterator it = abstractList.iterator();
        while (it.hasNext()) {
            arrayList.add(new t1.D((C1693A) it.next(), httpURLConnection, new t1.r(nVar)));
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x019b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static t1.D b(C1693A c1693a, HttpURLConnection httpURLConnection, Object obj, Object obj2) {
        t1.r rVar;
        C1696b c1696b;
        C1696b c1696b2;
        int optInt;
        String str;
        boolean z3;
        int optInt2;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        int i6;
        String str7;
        String str8;
        Object obj3 = obj;
        if (obj3 instanceof JSONObject) {
            JSONObject jSONObject = (JSONObject) obj3;
            if (jSONObject.has("code")) {
                int i7 = jSONObject.getInt("code");
                Object s6 = M1.T.s(jSONObject, "body", "FACEBOOK_NON_JSON_RESULT");
                if (s6 != null && (s6 instanceof JSONObject)) {
                    boolean z4 = false;
                    int i8 = -1;
                    if (((JSONObject) s6).has("error")) {
                        JSONObject jSONObject2 = (JSONObject) M1.T.s((JSONObject) s6, "error", null);
                        if (jSONObject2 != null) {
                            str5 = jSONObject2.optString("type", null);
                        } else {
                            str5 = null;
                        }
                        if (jSONObject2 != null) {
                            str6 = jSONObject2.optString("message", null);
                        } else {
                            str6 = null;
                        }
                        if (jSONObject2 != null) {
                            i6 = jSONObject2.optInt("code", -1);
                        } else {
                            i6 = -1;
                        }
                        if (jSONObject2 != null) {
                            i8 = jSONObject2.optInt("error_subcode", -1);
                        }
                        if (jSONObject2 != null) {
                            str7 = jSONObject2.optString("error_user_msg", null);
                        } else {
                            str7 = null;
                        }
                        if (jSONObject2 != null) {
                            str8 = jSONObject2.optString("error_user_title", null);
                        } else {
                            str8 = null;
                        }
                        if (jSONObject2 != null) {
                            z4 = jSONObject2.optBoolean("is_transient", false);
                        }
                        str2 = str8;
                        str = str6;
                        str3 = str7;
                        z3 = z4;
                        optInt2 = i8;
                        z4 = true;
                        str4 = str5;
                        optInt = i6;
                    } else {
                        if (!((JSONObject) s6).has("error_code") && !((JSONObject) s6).has("error_msg") && !((JSONObject) s6).has("error_reason")) {
                            z3 = false;
                            optInt2 = -1;
                            optInt = -1;
                            str4 = null;
                            str = null;
                            str2 = null;
                            str3 = null;
                        }
                        String optString = ((JSONObject) s6).optString("error_reason", null);
                        String optString2 = ((JSONObject) s6).optString("error_msg", null);
                        optInt = ((JSONObject) s6).optInt("error_code", -1);
                        str = optString2;
                        z3 = false;
                        optInt2 = ((JSONObject) s6).optInt("error_subcode", -1);
                        z4 = true;
                        str2 = null;
                        str3 = null;
                        str4 = optString;
                    }
                    if (z4) {
                        rVar = new t1.r(i7, optInt, optInt2, str4, str, str2, str3, obj2, null, z3);
                        if (rVar != null) {
                            Log.e("t1.D", rVar.toString());
                            if (rVar.f12988L == 190 && (c1696b = c1693a.f12876a) != null) {
                                Date date = C1696b.f12919e0;
                                if (c1696b.equals(K7.b())) {
                                    int i9 = rVar.f12989M;
                                    N2.u uVar = C1699e.f12940f;
                                    if (i9 != 493) {
                                        uVar.d().c(null, true);
                                    } else {
                                        C1696b b6 = K7.b();
                                        if (b6 != null && !b6.a() && (c1696b2 = uVar.d().f12944c) != null) {
                                            uVar.d().c(new C1696b(c1696b2.f12926X, c1696b2.f12929a0, c1696b2.f12930b0, c1696b2.f12923L, c1696b2.f12924M, c1696b2.f12925Q, c1696b2.f12927Y, new Date(), new Date(), c1696b2.f12931c0, "facebook"), true);
                                        }
                                    }
                                }
                            }
                            return new t1.D(c1693a, httpURLConnection, rVar);
                        }
                        Object s7 = M1.T.s(jSONObject, "body", "FACEBOOK_NON_JSON_RESULT");
                        if (s7 instanceof JSONObject) {
                            JSONObject jSONObject3 = (JSONObject) s7;
                            return new t1.D(c1693a, httpURLConnection, jSONObject3.toString(), jSONObject3);
                        }
                        if (s7 instanceof JSONArray) {
                            JSONArray jSONArray = (JSONArray) s7;
                            String jSONArray2 = jSONArray.toString();
                            G5.i.f(SentryBaseEvent.JsonKeys.REQUEST, c1693a);
                            G5.i.f("rawResponse", jSONArray2);
                            return new t1.D(c1693a, httpURLConnection, null, jSONArray, null);
                        }
                        obj3 = JSONObject.NULL;
                        G5.i.e("NULL", obj3);
                    }
                }
                if (i7 > 299 || 200 > i7) {
                    if (jSONObject.has("body")) {
                    }
                    rVar = new t1.r(i7, -1, -1, null, null, null, null, obj2, null, false);
                    if (rVar != null) {
                    }
                }
            }
            rVar = null;
            if (rVar != null) {
            }
        }
        if (obj3 == JSONObject.NULL) {
            return new t1.D(c1693a, httpURLConnection, obj3.toString(), null);
        }
        throw new t1.n("Got unexpected object type in response, class: ".concat(obj3.getClass().getSimpleName()));
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0083  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ArrayList c(InputStream inputStream, HttpURLConnection httpURLConnection, t1.C c6) {
        Object obj;
        G5.i.f("requests", c6);
        String H6 = M1.T.H(inputStream);
        C1501b c1501b = M1.H.f1999d;
        C1501b.t(t1.F.INCLUDE_RAW_RESPONSES, "Response", "Response (raw)\n  Size: %d\n  Response:\n%s\n", Integer.valueOf(H6.length()), H6);
        Object nextValue = new JSONTokener(H6).nextValue();
        G5.i.e("resultObject", nextValue);
        int size = c6.f12890M.size();
        ArrayList arrayList = new ArrayList(size);
        if (size == 1) {
            C1693A c1693a = (C1693A) c6.get(0);
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("body", nextValue);
                jSONObject.put("code", httpURLConnection.getResponseCode());
                JSONArray jSONArray = new JSONArray();
                jSONArray.put(jSONObject);
                obj = jSONArray;
            } catch (IOException e5) {
                arrayList.add(new t1.D(c1693a, httpURLConnection, new t1.r(e5)));
            } catch (JSONException e6) {
                arrayList.add(new t1.D(c1693a, httpURLConnection, new t1.r(e6)));
            }
            if (obj instanceof JSONArray) {
                JSONArray jSONArray2 = (JSONArray) obj;
                if (jSONArray2.length() == size) {
                    int length = jSONArray2.length();
                    for (int i6 = 0; i6 < length; i6++) {
                        C1693A c1693a2 = (C1693A) c6.get(i6);
                        try {
                            Object obj2 = ((JSONArray) obj).get(i6);
                            G5.i.e("obj", obj2);
                            arrayList.add(b(c1693a2, httpURLConnection, obj2, nextValue));
                        } catch (JSONException e7) {
                            arrayList.add(new t1.D(c1693a2, httpURLConnection, new t1.r(e7)));
                        } catch (t1.n e8) {
                            arrayList.add(new t1.D(c1693a2, httpURLConnection, new t1.r(e8)));
                        }
                    }
                    C1501b c1501b2 = M1.H.f1999d;
                    C1501b.t(t1.F.REQUESTS, "Response", "Response\n  Id: %s\n  Size: %d\n  Responses:\n%s\n", c6.f12889L, Integer.valueOf(H6.length()), arrayList);
                    return arrayList;
                }
            }
            throw new t1.n("Unexpected number of results");
        }
        obj = nextValue;
        if (obj instanceof JSONArray) {
        }
        throw new t1.n("Unexpected number of results");
    }
}
