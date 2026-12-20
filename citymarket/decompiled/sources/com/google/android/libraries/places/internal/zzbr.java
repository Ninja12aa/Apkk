package com.google.android.libraries.places.internal;

import com.android.volley.p;
import com.android.volley.toolbox.j;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes2.dex */
final class zzbr extends j {
    final /* synthetic */ Map zza;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzbr(zzbs zzbsVar, int i10, String str, JSONObject jSONObject, p.b bVar, p.a aVar, Map map) {
        super(0, str, null, bVar, aVar);
        this.zza = map;
    }

    @Override // com.android.volley.n
    public final Map getHeaders() {
        return this.zza;
    }
}
