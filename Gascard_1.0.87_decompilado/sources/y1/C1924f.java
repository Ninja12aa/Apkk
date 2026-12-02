package y1;

import G5.i;
import io.sentry.protocol.User;
import io.sentry.rrweb.RRWebEvent;
import org.json.JSONObject;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: y1.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1924f {

    /* renamed from: a, reason: collision with root package name */
    public final String f14123a;

    /* renamed from: b, reason: collision with root package name */
    public final int f14124b;

    /* renamed from: c, reason: collision with root package name */
    public final int f14125c;

    /* renamed from: d, reason: collision with root package name */
    public final String f14126d;

    /* renamed from: e, reason: collision with root package name */
    public final String f14127e;

    /* renamed from: f, reason: collision with root package name */
    public final String f14128f;

    /* renamed from: g, reason: collision with root package name */
    public final String f14129g;

    /* renamed from: h, reason: collision with root package name */
    public final int f14130h;

    public C1924f(JSONObject jSONObject) {
        String string = jSONObject.getString("class_name");
        i.e("component.getString(PATH_CLASS_NAME_KEY)", string);
        this.f14123a = string;
        this.f14124b = jSONObject.optInt("index", -1);
        this.f14125c = jSONObject.optInt(User.JsonKeys.ID);
        String optString = jSONObject.optString("text");
        i.e("component.optString(PATH_TEXT_KEY)", optString);
        this.f14126d = optString;
        String optString2 = jSONObject.optString(RRWebEvent.JsonKeys.TAG);
        i.e("component.optString(PATH_TAG_KEY)", optString2);
        this.f14127e = optString2;
        String optString3 = jSONObject.optString("description");
        i.e("component.optString(PATH_DESCRIPTION_KEY)", optString3);
        this.f14128f = optString3;
        String optString4 = jSONObject.optString("hint");
        i.e("component.optString(PATH_HINT_KEY)", optString4);
        this.f14129g = optString4;
        this.f14130h = jSONObject.optInt("match_bitmask");
    }
}
