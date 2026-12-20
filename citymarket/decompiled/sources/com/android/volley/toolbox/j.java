package com.android.volley.toolbox;

import com.android.volley.p;
import java.io.UnsupportedEncodingException;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public abstract class j extends k {
    public j(int i10, String str, JSONObject jSONObject, p.b bVar, p.a aVar) {
        super(i10, str, jSONObject != null ? jSONObject.toString() : null, bVar, aVar);
    }

    @Override // com.android.volley.n
    protected p parseNetworkResponse(com.android.volley.k kVar) {
        com.android.volley.m mVar;
        try {
            return p.c(new JSONObject(new String(kVar.f6180b, e.f(kVar.f6181c, "utf-8"))), e.e(kVar));
        } catch (UnsupportedEncodingException e10) {
            mVar = new com.android.volley.m(e10);
            return p.a(mVar);
        } catch (JSONException e11) {
            mVar = new com.android.volley.m(e11);
            return p.a(mVar);
        }
    }
}
