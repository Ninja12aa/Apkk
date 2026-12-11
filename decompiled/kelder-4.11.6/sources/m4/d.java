package m4;

import java.util.HashMap;
import l4.C1561c;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final /* synthetic */ class d implements Runnable {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f10959S;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ e f10960T;

    public /* synthetic */ d(e eVar, int i5) {
        this.f10959S = i5;
        this.f10960T = eVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f10959S) {
            case 0:
                this.f10960T.e(2);
                return;
            case 1:
                this.f10960T.e(4);
                return;
            default:
                e eVar = this.f10960T;
                eVar.getClass();
                try {
                    try {
                        try {
                            eVar.f10967c.d("Fetching global config....", new Object[0]);
                            HashMap hashMap = new HashMap();
                            hashMap.put("disableInstallApp", Boolean.valueOf(!eVar.f10972h.a(o4.c.f11436S).booleanValue()));
                            hashMap.put("disableLaunchAPP", Boolean.valueOf(!eVar.f10972h.a(o4.c.f11438U).booleanValue()));
                            hashMap.put("disable2Dretention", Boolean.valueOf(!eVar.f10972h.a(o4.c.f11437T).booleanValue()));
                            JSONObject a3 = p.a(hashMap);
                            if (a3 == null) {
                                eVar.f10967c.d("Opt out of initGlobalConfig because global config is null, api returns error", new Object[0]);
                                if (!C1561c.d() || C1561c.f10723b) {
                                    return;
                                }
                            } else {
                                JSONObject jSONObject = (JSONObject) a3.get("business_sdk_config");
                                boolean z2 = jSONObject.getBoolean("enable_sdk");
                                Boolean valueOf = Boolean.valueOf(z2);
                                String string = jSONObject.getString("available_version");
                                String string2 = jSONObject.getString("domain");
                                C1561c.f10726e = valueOf;
                                eVar.f10967c.a("enable_sdk=" + valueOf, new Object[0]);
                                if (!z2) {
                                    eVar.f10967c.d("Clear all events and stop timers because global switch is not turned on", new Object[0]);
                                    e.c();
                                }
                                C1561c.f10727f = string;
                                C1561c.f10728g = string2;
                                eVar.f10967c.a("available_version=" + string, new Object[0]);
                                C1561c.f10725d.set(true);
                                e.j = jSONObject.optBoolean("auto_track_Retention_enable");
                                jSONObject.optBoolean("auto_track_Payment_enable");
                                if (!C1561c.d() || C1561c.f10723b) {
                                    return;
                                }
                            }
                        } catch (JSONException e6) {
                            e6.printStackTrace();
                            eVar.f10967c.g("Errors happened during initGlobalConfig because the structure of api result is not correct", new Object[0]);
                            if (!C1561c.d() || C1561c.f10723b) {
                                return;
                            }
                        }
                    } catch (Exception e7) {
                        eVar.f10967c.g("Errors occurred during initGlobalConfig because of " + e7.getMessage(), new Object[0]);
                        e7.printStackTrace();
                        if (!C1561c.d() || C1561c.f10723b) {
                            return;
                        }
                    }
                    C1561c.f10723b = true;
                    eVar.a();
                    return;
                } catch (Throwable th) {
                    if (C1561c.d() && !C1561c.f10723b) {
                        C1561c.f10723b = true;
                        eVar.a();
                    }
                    throw th;
                }
        }
    }
}
