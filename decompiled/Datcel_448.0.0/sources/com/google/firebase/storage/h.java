package com.google.firebase.storage;

import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f11021a;

    /* renamed from: b, reason: collision with root package name */
    public final ArrayList f11022b;

    /* renamed from: c, reason: collision with root package name */
    public final String f11023c;

    public h(ArrayList arrayList, ArrayList arrayList2, String str) {
        this.f11021a = arrayList;
        this.f11022b = arrayList2;
        this.f11023c = str;
    }

    public static h a(f fVar, JSONObject jSONObject) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        if (jSONObject.has("prefixes")) {
            JSONArray jSONArray = jSONObject.getJSONArray("prefixes");
            for (int i9 = 0; i9 < jSONArray.length(); i9++) {
                String string = jSONArray.getString(i9);
                if (string.endsWith("/")) {
                    string = B2.v.j(1, 0, string);
                }
                arrayList.add(fVar.d(string));
            }
        }
        if (jSONObject.has("items")) {
            JSONArray jSONArray2 = jSONObject.getJSONArray("items");
            for (int i10 = 0; i10 < jSONArray2.length(); i10++) {
                arrayList2.add(fVar.d(jSONArray2.getJSONObject(i10).getString("name")));
            }
        }
        return new h(arrayList, arrayList2, jSONObject.optString("nextPageToken", null));
    }
}
