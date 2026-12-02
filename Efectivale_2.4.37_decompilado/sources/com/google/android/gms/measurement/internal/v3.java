package com.google.android.gms.measurement.internal;

import android.content.SharedPreferences;
import android.os.Bundle;
import com.onesignal.NotificationBundleProcessor;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class v3 {

    /* renamed from: a, reason: collision with root package name */
    private final String f8727a;

    /* renamed from: b, reason: collision with root package name */
    private final Bundle f8728b;

    /* renamed from: c, reason: collision with root package name */
    private Bundle f8729c;

    /* renamed from: d, reason: collision with root package name */
    final /* synthetic */ b4 f8730d;

    public v3(b4 b4Var, String str, Bundle bundle) {
        this.f8730d = b4Var;
        t1.e.g("default_event_parameters");
        this.f8727a = "default_event_parameters";
        this.f8728b = new Bundle();
    }

    public final Bundle a() {
        JSONObject jSONObject;
        String string;
        String string2;
        int hashCode;
        if (this.f8729c == null) {
            String string3 = this.f8730d.o().getString(this.f8727a, null);
            if (string3 != null) {
                try {
                    Bundle bundle = new Bundle();
                    JSONArray jSONArray = new JSONArray(string3);
                    for (int i6 = 0; i6 < jSONArray.length(); i6++) {
                        try {
                            jSONObject = jSONArray.getJSONObject(i6);
                            string = jSONObject.getString(NotificationBundleProcessor.PUSH_MINIFIED_BUTTON_TEXT);
                            string2 = jSONObject.getString("t");
                            hashCode = string2.hashCode();
                        } catch (NumberFormatException | JSONException unused) {
                            this.f8730d.f8546a.b().r().a("Error reading value from SharedPreferences. Value dropped");
                        }
                        if (hashCode != 100) {
                            if (hashCode != 108) {
                                if (hashCode == 115 && string2.equals("s")) {
                                    bundle.putString(string, jSONObject.getString("v"));
                                }
                            } else if (string2.equals("l")) {
                                bundle.putLong(string, Long.parseLong(jSONObject.getString("v")));
                            }
                        } else if (string2.equals("d")) {
                            bundle.putDouble(string, Double.parseDouble(jSONObject.getString("v")));
                        }
                        this.f8730d.f8546a.b().r().b("Unrecognized persisted bundle type. Type", string2);
                    }
                    this.f8729c = bundle;
                } catch (JSONException unused2) {
                    this.f8730d.f8546a.b().r().a("Error loading bundle from SharedPreferences. Values will be lost");
                }
            }
            if (this.f8729c == null) {
                this.f8729c = this.f8728b;
            }
        }
        return this.f8729c;
    }

    public final void b(Bundle bundle) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        SharedPreferences.Editor edit = this.f8730d.o().edit();
        if (bundle.size() == 0) {
            edit.remove(this.f8727a);
        } else {
            String str = this.f8727a;
            JSONArray jSONArray = new JSONArray();
            for (String str2 : bundle.keySet()) {
                Object obj = bundle.get(str2);
                if (obj != null) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put(NotificationBundleProcessor.PUSH_MINIFIED_BUTTON_TEXT, str2);
                        jSONObject.put("v", obj.toString());
                        if (obj instanceof String) {
                            jSONObject.put("t", "s");
                        } else if (obj instanceof Long) {
                            jSONObject.put("t", "l");
                        } else if (obj instanceof Double) {
                            jSONObject.put("t", "d");
                        } else {
                            this.f8730d.f8546a.b().r().b("Cannot serialize bundle value to SharedPreferences. Type", obj.getClass());
                        }
                        jSONArray.put(jSONObject);
                    } catch (JSONException e6) {
                        this.f8730d.f8546a.b().r().b("Cannot serialize bundle value to SharedPreferences", e6);
                    }
                }
            }
            edit.putString(str, jSONArray.toString());
        }
        edit.apply();
        this.f8729c = bundle;
    }
}
