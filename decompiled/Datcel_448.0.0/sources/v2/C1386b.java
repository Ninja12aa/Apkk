package v2;

import java.util.ArrayList;
import kotlin.jvm.internal.k;
import org.apache.tika.mime.MimeTypesReaderMetKeys;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: v2.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1386b {

    /* renamed from: a, reason: collision with root package name */
    public final String f17089a;

    /* renamed from: b, reason: collision with root package name */
    public final String f17090b;

    /* renamed from: c, reason: collision with root package name */
    public final ArrayList f17091c;

    /* renamed from: d, reason: collision with root package name */
    public final String f17092d;

    public C1386b(JSONObject jSONObject) {
        String string = jSONObject.getString("name");
        k.e(string, "component.getString(PARAMETER_NAME_KEY)");
        this.f17089a = string;
        String optString = jSONObject.optString(MimeTypesReaderMetKeys.MATCH_VALUE_ATTR);
        k.e(optString, "component.optString(PARAMETER_VALUE_KEY)");
        this.f17090b = optString;
        String optString2 = jSONObject.optString("path_type", "absolute");
        k.e(optString2, "component.optString(Cons…tants.PATH_TYPE_ABSOLUTE)");
        this.f17092d = optString2;
        ArrayList arrayList = new ArrayList();
        JSONArray optJSONArray = jSONObject.optJSONArray("path");
        if (optJSONArray != null) {
            int length = optJSONArray.length();
            for (int i9 = 0; i9 < length; i9++) {
                JSONObject jSONObject2 = optJSONArray.getJSONObject(i9);
                k.e(jSONObject2, "jsonPathArray.getJSONObject(i)");
                arrayList.add(new C1387c(jSONObject2));
            }
        }
        this.f17091c = arrayList;
    }
}
