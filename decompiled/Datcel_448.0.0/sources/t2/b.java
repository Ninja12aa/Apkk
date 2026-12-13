package t2;

import J2.B;
import J2.N;
import android.content.SharedPreferences;
import java.net.MalformedURLException;
import java.util.HashMap;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.k;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import q2.C;
import q2.E;
import q2.p;
import q2.s;
import q2.w;

/* loaded from: classes.dex */
public final /* synthetic */ class b implements w {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16195a;

    public /* synthetic */ b(int i9) {
        this.f16195a = i9;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0096, code lost:
    
        r12 = new java.net.URL(java.lang.String.valueOf(r2.get("endpoint")));
        t2.h.a(java.lang.String.valueOf(r2.get("dataset_id")), r12.getProtocol() + "://" + r12.getHost(), java.lang.String.valueOf(r2.get("access_key")));
        t2.c.f16196a = true;
     */
    @Override // q2.w
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(C c3) {
        E e9 = E.f15452c;
        switch (this.f16195a) {
            case 0:
                boolean z8 = false;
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
                p pVar = c3.f15445c;
                if (pVar != null) {
                    i4.e eVar = B.f3472c;
                    i4.e.m(e9, "t2.c", " \n\nGraph Response Error: \n================\nResponse Error: %s\nResponse Error Exception: %s\n\n ", pVar.toString(), String.valueOf(pVar.f15562v));
                    if (!O2.a.b(c.class)) {
                        try {
                            SharedPreferences sharedPreferences = s.a().getSharedPreferences("com.facebook.sdk.CloudBridgeSavedCredentials", 0);
                            if (sharedPreferences != null) {
                                String string = sharedPreferences.getString("dataset_id", null);
                                String string2 = sharedPreferences.getString("endpoint", null);
                                String string3 = sharedPreferences.getString("access_key", null);
                                if (string != null && !P7.h.J(string) && string2 != null && !P7.h.J(string2) && string3 != null && !P7.h.J(string3)) {
                                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                                    linkedHashMap2.put("endpoint", string2);
                                    linkedHashMap2.put("dataset_id", string);
                                    linkedHashMap2.put("access_key", string3);
                                    i4.e.m(e9, "t2.c".toString(), " \n\nLoading Cloudbridge settings from saved Prefs: \n================\n DATASETID: %s\n URL: %s \n ACCESSKEY: %s \n\n ", string, string2, string3);
                                    linkedHashMap = linkedHashMap2;
                                    break;
                                }
                            } else {
                                break;
                            }
                        } catch (Throwable th) {
                            O2.a.a(th, c.class);
                            break;
                        }
                    }
                } else {
                    i4.e eVar2 = B.f3472c;
                    i4.e.m(e9, "t2.c", " \n\nGraph Response Received: \n================\n%s\n\n ", c3);
                    JSONObject jSONObject = c3.f15444b;
                    if (jSONObject != null) {
                        try {
                            obj = jSONObject.get("data");
                        } catch (NullPointerException e10) {
                            i4.e eVar3 = B.f3472c;
                            i4.e.m(e9, "t2.c", "CloudBridge Settings API response is not a valid json: \n%s ", android.support.v4.media.session.b.z(e10));
                            return;
                        } catch (JSONException e11) {
                            i4.e eVar4 = B.f3472c;
                            i4.e.m(e9, "t2.c", "CloudBridge Settings API response is not a valid json: \n%s ", android.support.v4.media.session.b.z(e11));
                            return;
                        }
                    }
                    k.d(obj, "null cannot be cast to non-null type org.json.JSONArray");
                    HashMap h9 = N.h(new JSONObject((String) y7.g.Q(N.g((JSONArray) obj))));
                    String str = (String) h9.get("endpoint");
                    String str2 = (String) h9.get("dataset_id");
                    String str3 = (String) h9.get("access_key");
                    if (str == null || str2 == null || str3 == null) {
                        i4.e.l(e9, "t2.c", "CloudBridge Settings API response doesn't have valid data");
                        break;
                    } else {
                        try {
                            h.a(str2, str, str3);
                            c.B(h9);
                            if (h9.get("is_enabled") != null) {
                                Object obj2 = h9.get("is_enabled");
                                k.d(obj2, "null cannot be cast to non-null type kotlin.Boolean");
                                z8 = ((Boolean) obj2).booleanValue();
                            }
                            c.f16196a = z8;
                            break;
                        } catch (MalformedURLException e12) {
                            i4.e eVar5 = B.f3472c;
                            i4.e.m(e9, "t2.c", "CloudBridge Settings API response doesn't have valid url\n %s ", android.support.v4.media.session.b.z(e12));
                            return;
                        }
                    }
                }
                break;
            default:
                i4.e eVar6 = B.f3472c;
                i4.e.l(e9, u2.k.a(), "App index sent to FB!");
                break;
        }
    }
}
