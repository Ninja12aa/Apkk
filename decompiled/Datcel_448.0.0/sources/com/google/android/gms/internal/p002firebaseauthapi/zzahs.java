package com.google.android.gms.internal.p002firebaseauthapi;

import B3.e;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class zzahs {
    private List<zzaht> zza;

    public zzahs() {
        this.zza = new ArrayList();
    }

    public static zzahs zza(JSONArray jSONArray) {
        if (jSONArray == null || jSONArray.length() == 0) {
            return new zzahs(new ArrayList());
        }
        ArrayList arrayList = new ArrayList();
        for (int i9 = 0; i9 < jSONArray.length(); i9++) {
            JSONObject jSONObject = jSONArray.getJSONObject(i9);
            arrayList.add(jSONObject == null ? new zzaht() : new zzaht(e.a(jSONObject.optString("federatedId")), e.a(jSONObject.optString("displayName")), e.a(jSONObject.optString("photoUrl")), e.a(jSONObject.optString("providerId")), null, e.a(jSONObject.optString("phoneNumber")), e.a(jSONObject.optString("email"))));
        }
        return new zzahs(arrayList);
    }

    private zzahs(List<zzaht> list) {
        if (!list.isEmpty()) {
            this.zza = Collections.unmodifiableList(list);
        } else {
            this.zza = Collections.EMPTY_LIST;
        }
    }

    public final List<zzaht> zza() {
        return this.zza;
    }
}
