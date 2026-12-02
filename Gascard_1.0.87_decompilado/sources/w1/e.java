package w1;

import M1.H;
import M1.T;
import O2.H7;
import android.content.SharedPreferences;
import java.net.MalformedURLException;
import java.util.HashMap;
import java.util.LinkedHashMap;
import o4.C1501b;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import t1.D;
import t1.F;
import t5.AbstractC1729h;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final /* synthetic */ class e implements t1.w {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13923a;

    public /* synthetic */ e(int i6) {
        this.f13923a = i6;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x00b1, code lost:
    
        r11 = new java.net.URL(java.lang.String.valueOf(r2.get(w1.y.URL.a())));
        w1.q.a(java.lang.String.valueOf(r2.get(w1.y.DATASETID.a())), r11.getProtocol() + "://" + r11.getHost(), java.lang.String.valueOf(r2.get(w1.y.ACCESSKEY.a())));
        w1.f.f13924a = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:?, code lost:
    
        return;
     */
    @Override // t1.w
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(D d6) {
        switch (this.f13923a) {
            case 0:
                t1.r rVar = d6.f12895c;
                boolean z3 = false;
                Object obj = null;
                r2 = null;
                r2 = null;
                r2 = null;
                r2 = null;
                r2 = null;
                r2 = null;
                r2 = null;
                r2 = null;
                LinkedHashMap linkedHashMap = null;
                if (rVar != null) {
                    C1501b c1501b = H.f1999d;
                    F f2 = F.APP_EVENTS;
                    C1501b.t(f2, "w1.f", " \n\nGraph Response Error: \n================\nResponse Error: %s\nResponse Error Exception: %s\n\n ", rVar.toString(), String.valueOf(rVar.f12995b0));
                    if (!R1.a.b(f.class)) {
                        try {
                            SharedPreferences sharedPreferences = t1.s.a().getSharedPreferences("com.facebook.sdk.CloudBridgeSavedCredentials", 0);
                            if (sharedPreferences != null) {
                                y yVar = y.DATASETID;
                                String string = sharedPreferences.getString(yVar.a(), null);
                                y yVar2 = y.URL;
                                String string2 = sharedPreferences.getString(yVar2.a(), null);
                                y yVar3 = y.ACCESSKEY;
                                String string3 = sharedPreferences.getString(yVar3.a(), null);
                                if (string != null && !O5.h.m(string) && string2 != null && !O5.h.m(string2) && string3 != null && !O5.h.m(string3)) {
                                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                                    linkedHashMap2.put(yVar2.a(), string2);
                                    linkedHashMap2.put(yVar.a(), string);
                                    linkedHashMap2.put(yVar3.a(), string3);
                                    C1501b.t(f2, "w1.f".toString(), " \n\nLoading Cloudbridge settings from saved Prefs: \n================\n DATASETID: %s\n URL: %s \n ACCESSKEY: %s \n\n ", string, string2, string3);
                                    linkedHashMap = linkedHashMap2;
                                    break;
                                }
                            } else {
                                break;
                            }
                        } catch (Throwable th) {
                            R1.a.a(th, f.class);
                            break;
                        }
                    }
                }
                C1501b c1501b2 = H.f1999d;
                F f6 = F.APP_EVENTS;
                C1501b.t(f6, "w1.f", " \n\nGraph Response Received: \n================\n%s\n\n ", d6);
                JSONObject jSONObject = d6.f12894b;
                if (jSONObject != null) {
                    try {
                        obj = jSONObject.get("data");
                    } catch (NullPointerException e5) {
                        C1501b c1501b3 = H.f1999d;
                        C1501b.t(F.APP_EVENTS, "w1.f", "CloudBridge Settings API response is not a valid json: \n%s ", H7.b(e5));
                        return;
                    } catch (JSONException e6) {
                        C1501b c1501b4 = H.f1999d;
                        C1501b.t(F.APP_EVENTS, "w1.f", "CloudBridge Settings API response is not a valid json: \n%s ", H7.b(e6));
                        return;
                    }
                }
                G5.i.d("null cannot be cast to non-null type org.json.JSONArray", obj);
                HashMap h6 = T.h(new JSONObject((String) AbstractC1729h.o(T.g((JSONArray) obj))));
                String str = (String) h6.get(y.URL.a());
                String str2 = (String) h6.get(y.DATASETID.a());
                String str3 = (String) h6.get(y.ACCESSKEY.a());
                if (str != null && str2 != null && str3 != null) {
                    try {
                        q.a(str2, str, str3);
                        f.a(h6);
                        y yVar4 = y.ENABLED;
                        if (h6.get(yVar4.a()) != null) {
                            Object obj2 = h6.get(yVar4.a());
                            G5.i.d("null cannot be cast to non-null type kotlin.Boolean", obj2);
                            z3 = ((Boolean) obj2).booleanValue();
                        }
                        f.f13924a = z3;
                        return;
                    } catch (MalformedURLException e7) {
                        C1501b c1501b5 = H.f1999d;
                        C1501b.t(F.APP_EVENTS, "w1.f", "CloudBridge Settings API response doesn't have valid url\n %s ", H7.b(e7));
                        return;
                    }
                }
                C1501b.s(f6, "w1.f", "CloudBridge Settings API response doesn't have valid data");
                return;
            default:
                C1501b c1501b6 = H.f1999d;
                C1501b.s(F.APP_EVENTS, x1.j.a(), "App index sent to FB!");
                return;
        }
    }
}
