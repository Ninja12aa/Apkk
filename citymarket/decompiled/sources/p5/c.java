package p5;

import aa.k;
import java.util.ArrayList;
import java.util.List;
import o9.o;
import org.json.JSONArray;
import org.json.JSONException;
import u3.g0;

/* loaded from: classes.dex */
public abstract class c {
    public static final List a(JSONArray jSONArray) {
        if (jSONArray == null) {
            return o.h();
        }
        ArrayList arrayList = new ArrayList();
        try {
            int length = jSONArray.length();
            for (int i10 = 0; i10 < length; i10++) {
                String string = jSONArray.getString(i10);
                k.e(string, "getString(i)");
                arrayList.add(string);
            }
        } catch (JSONException e10) {
            g0.f34459d.handle(e10);
        }
        return arrayList;
    }
}
