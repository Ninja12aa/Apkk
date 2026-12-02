package y1;

import G5.i;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: y1.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1922d {

    /* renamed from: a, reason: collision with root package name */
    public final String f14119a;

    /* renamed from: b, reason: collision with root package name */
    public final String f14120b;

    /* renamed from: c, reason: collision with root package name */
    public final ArrayList f14121c;

    /* renamed from: d, reason: collision with root package name */
    public final String f14122d;

    public C1922d(JSONObject jSONObject) {
        String string = jSONObject.getString("name");
        i.e("component.getString(PARAMETER_NAME_KEY)", string);
        this.f14119a = string;
        String optString = jSONObject.optString("value");
        i.e("component.optString(PARAMETER_VALUE_KEY)", optString);
        this.f14120b = optString;
        String optString2 = jSONObject.optString("path_type", "absolute");
        i.e("component.optString(Cons…tants.PATH_TYPE_ABSOLUTE)", optString2);
        this.f14122d = optString2;
        ArrayList arrayList = new ArrayList();
        JSONArray optJSONArray = jSONObject.optJSONArray("path");
        if (optJSONArray != null) {
            int length = optJSONArray.length();
            for (int i6 = 0; i6 < length; i6++) {
                JSONObject jSONObject2 = optJSONArray.getJSONObject(i6);
                i.e("jsonPathArray.getJSONObject(i)", jSONObject2);
                arrayList.add(new C1924f(jSONObject2));
            }
        }
        this.f14121c = arrayList;
    }
}
