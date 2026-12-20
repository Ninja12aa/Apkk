package com.medallia.digital.mobilesdk;

import java.util.ArrayList;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class t6 implements x0 {

    /* renamed from: a, reason: collision with root package name */
    private ArrayList<String> f24439a;

    /* renamed from: b, reason: collision with root package name */
    private HashMap<String, String> f24440b;

    /* renamed from: c, reason: collision with root package name */
    private int f24441c;

    /* renamed from: d, reason: collision with root package name */
    private int f24442d;

    t6(ArrayList<String> arrayList, HashMap<String, String> hashMap) {
        this.f24441c = 2;
        this.f24442d = 4;
        this.f24439a = arrayList;
        this.f24440b = hashMap;
    }

    protected int a() {
        return this.f24442d;
    }

    protected int b() {
        return this.f24441c;
    }

    protected HashMap<String, String> c() {
        return this.f24440b;
    }

    protected ArrayList<String> d() {
        return this.f24439a;
    }

    @Override // com.medallia.digital.mobilesdk.x0
    public String toJsonString() {
        try {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("{\"versions\":");
            sb2.append(this.f24439a == null ? com.google.maps.android.BuildConfig.TRAVIS : ModelFactory.getInstance().getStringArrayAsJsonString(this.f24439a));
            sb2.append(",\"messages\":");
            sb2.append(ModelFactory.getInstance().getStringMapAsJsonString(this.f24440b));
            sb2.append(",\"maxSupportedIndex\":");
            sb2.append(this.f24441c);
            sb2.append(",\"maxDeprecatedIndex\":");
            sb2.append(this.f24442d);
            sb2.append("}");
            return sb2.toString();
        } catch (Exception e10) {
            z3.c(e10.getMessage());
            return "";
        }
    }

    t6(ArrayList<String> arrayList, HashMap<String, String> hashMap, int i10, int i11) {
        this.f24439a = arrayList;
        this.f24440b = hashMap;
        this.f24441c = i10;
        this.f24442d = i11;
    }

    t6(JSONObject jSONObject) {
        this.f24441c = 2;
        this.f24442d = 4;
        try {
            if (jSONObject.has("versions") && !jSONObject.isNull("versions")) {
                this.f24439a = ModelFactory.getInstance().getStringArray(jSONObject.getJSONArray("versions"));
            }
            if (jSONObject.has("messages") && !jSONObject.isNull("messages")) {
                this.f24440b = ModelFactory.getInstance().getStringMap(jSONObject.getJSONObject("messages"));
            }
            if (jSONObject.has("maxSupportedIndex") && !jSONObject.isNull("maxSupportedIndex")) {
                this.f24441c = jSONObject.getInt("maxSupportedIndex");
            }
            if (!jSONObject.has("maxDeprecatedIndex") || jSONObject.isNull("maxDeprecatedIndex")) {
                return;
            }
            this.f24442d = jSONObject.getInt("maxDeprecatedIndex");
        } catch (JSONException e10) {
            z3.c(e10.getMessage());
        }
    }
}
