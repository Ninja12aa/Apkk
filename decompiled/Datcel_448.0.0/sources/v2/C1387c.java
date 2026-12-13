package v2;

import kotlin.jvm.internal.k;
import org.json.JSONObject;

/* renamed from: v2.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1387c {

    /* renamed from: a, reason: collision with root package name */
    public final String f17093a;

    /* renamed from: b, reason: collision with root package name */
    public final int f17094b;

    /* renamed from: c, reason: collision with root package name */
    public final int f17095c;

    /* renamed from: d, reason: collision with root package name */
    public final String f17096d;

    /* renamed from: e, reason: collision with root package name */
    public final String f17097e;

    /* renamed from: f, reason: collision with root package name */
    public final String f17098f;

    /* renamed from: g, reason: collision with root package name */
    public final String f17099g;

    /* renamed from: h, reason: collision with root package name */
    public final int f17100h;

    public C1387c(JSONObject jSONObject) {
        String string = jSONObject.getString("class_name");
        k.e(string, "component.getString(PATH_CLASS_NAME_KEY)");
        this.f17093a = string;
        this.f17094b = jSONObject.optInt("index", -1);
        this.f17095c = jSONObject.optInt("id");
        String optString = jSONObject.optString("text");
        k.e(optString, "component.optString(PATH_TEXT_KEY)");
        this.f17096d = optString;
        String optString2 = jSONObject.optString("tag");
        k.e(optString2, "component.optString(PATH_TAG_KEY)");
        this.f17097e = optString2;
        String optString3 = jSONObject.optString("description");
        k.e(optString3, "component.optString(PATH_DESCRIPTION_KEY)");
        this.f17098f = optString3;
        String optString4 = jSONObject.optString("hint");
        k.e(optString4, "component.optString(PATH_HINT_KEY)");
        this.f17099g = optString4;
        this.f17100h = jSONObject.optInt("match_bitmask");
    }
}
