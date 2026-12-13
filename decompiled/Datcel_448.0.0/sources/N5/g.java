package N5;

import Q4.i;
import org.json.JSONObject;
import s3.k;

/* loaded from: classes.dex */
public final class g extends c {
    public final JSONObject m;

    public g(k kVar, i iVar, JSONObject jSONObject) {
        super(kVar, iVar);
        this.m = jSONObject;
        q("X-HTTP-Method-Override", "PATCH");
    }

    @Override // N5.c
    public final String d() {
        return "PUT";
    }

    @Override // N5.c
    public final JSONObject e() {
        return this.m;
    }
}
