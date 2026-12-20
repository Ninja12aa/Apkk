package e3;

import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;

/* loaded from: classes.dex */
public class w {

    /* renamed from: a, reason: collision with root package name */
    private final String f27230a;

    private w(String str) {
        this.f27230a = str;
    }

    public static List a(r3.b bVar) {
        ArrayList arrayList = new ArrayList();
        if (bVar != null) {
            String k10 = bVar.k("Gxdyncall");
            if (u3.g0.f34473r.i(k10)) {
                try {
                    JSONArray jSONArray = new JSONArray(k10);
                    for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                        arrayList.add(new w(jSONArray.getString(i10)));
                    }
                } catch (JSONException e10) {
                    u3.g0.f34465j.a("Error processing Gxdyncall.", e10);
                }
            }
        }
        return arrayList;
    }

    public String b() {
        return this.f27230a;
    }
}
