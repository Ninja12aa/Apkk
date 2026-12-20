package com.medallia.digital.mobilesdk;

import java.util.ArrayList;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.medallia.digital.mobilesdk.o3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public class C2580o3 implements Z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ArrayList<String> f25183a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private HashMap<String, String> f25184b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f25185c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f25186d;

    public C2580o3(ArrayList<String> arrayList, HashMap<String, String> map) {
        this.f25185c = 2;
        this.f25186d = 4;
        this.f25183a = arrayList;
        this.f25184b = map;
    }

    public C2580o3(ArrayList<String> arrayList, HashMap<String, String> map, int i10, int i11) {
        this.f25183a = arrayList;
        this.f25184b = map;
        this.f25185c = i10;
        this.f25186d = i11;
    }

    public C2580o3(JSONObject jSONObject) {
        this.f25185c = 2;
        this.f25186d = 4;
        try {
            if (jSONObject.has("versions") && !jSONObject.isNull("versions")) {
                this.f25183a = ModelFactory.getInstance().getStringArray(jSONObject.getJSONArray("versions"));
            }
            if (jSONObject.has("messages") && !jSONObject.isNull("messages")) {
                this.f25184b = ModelFactory.getInstance().getStringMap(jSONObject.getJSONObject("messages"));
            }
            if (jSONObject.has("maxSupportedIndex") && !jSONObject.isNull("maxSupportedIndex")) {
                this.f25185c = jSONObject.getInt("maxSupportedIndex");
            }
            if (!jSONObject.has("maxDeprecatedIndex") || jSONObject.isNull("maxDeprecatedIndex")) {
                return;
            }
            this.f25186d = jSONObject.getInt("maxDeprecatedIndex");
        } catch (JSONException e10) {
            J1.c(e10.getMessage());
        }
    }

    public int a() {
        return this.f25186d;
    }

    public int b() {
        return this.f25185c;
    }

    public HashMap<String, String> c() {
        return this.f25184b;
    }

    public ArrayList<String> d() {
        return this.f25183a;
    }

    @Override // com.medallia.digital.mobilesdk.Z
    public String toJsonString() {
        try {
            String stringArrayAsJsonString = "null";
            StringBuilder sb2 = new StringBuilder("{\"versions\":");
            if (this.f25183a != null) {
                stringArrayAsJsonString = ModelFactory.getInstance().getStringArrayAsJsonString(this.f25183a);
            }
            sb2.append(stringArrayAsJsonString);
            sb2.append(",\"messages\":");
            sb2.append(ModelFactory.getInstance().getStringMapAsJsonString(this.f25184b));
            sb2.append(",\"maxSupportedIndex\":");
            sb2.append(this.f25185c);
            sb2.append(",\"maxDeprecatedIndex\":");
            sb2.append(this.f25186d);
            sb2.append("}");
            return sb2.toString();
        } catch (Exception e10) {
            J1.c(e10.getMessage());
            return "";
        }
    }
}
