package com.genexus.android.core.usercontrols.gauge;

import com.genexus.android.core.externalobjects.PropertyTypeAPI;
import java.util.ArrayList;
import n5.t;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class c {

    /* renamed from: l, reason: collision with root package name */
    private static final Integer f7386l = -65536;

    /* renamed from: a, reason: collision with root package name */
    public int f7387a;

    /* renamed from: b, reason: collision with root package name */
    public int f7388b;

    /* renamed from: c, reason: collision with root package name */
    public String f7389c;

    /* renamed from: d, reason: collision with root package name */
    public String f7390d;

    /* renamed from: e, reason: collision with root package name */
    public float f7391e;

    /* renamed from: f, reason: collision with root package name */
    public float f7392f;

    /* renamed from: g, reason: collision with root package name */
    public float f7393g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f7394h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f7395i;

    /* renamed from: j, reason: collision with root package name */
    public boolean f7396j;

    /* renamed from: k, reason: collision with root package name */
    public ArrayList f7397k = new ArrayList();

    public void a(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            this.f7387a = (int) jSONObject.optDouble("Height");
            this.f7388b = (int) jSONObject.optDouble("Thickness");
            this.f7389c = jSONObject.optString("Type");
            this.f7390d = jSONObject.optString("Title");
            this.f7391e = (float) jSONObject.optDouble("MaxValue", 100.0d);
            this.f7392f = (float) jSONObject.optDouble("MinValue", 0.0d);
            this.f7393g = (float) jSONObject.optDouble(PropertyTypeAPI.PROPERTY_VALUE, 50.0d);
            this.f7394h = jSONObject.optBoolean("ShowMinMax");
            this.f7395i = jSONObject.optBoolean("ShowValue", true);
            this.f7396j = jSONObject.optBoolean("ShowLabelBottom", false);
            JSONArray optJSONArray = jSONObject.optJSONArray("Ranges");
            if (optJSONArray == null) {
                return;
            }
            for (int i10 = 0; i10 < optJSONArray.length(); i10++) {
                JSONObject jSONObject2 = optJSONArray.getJSONObject(i10);
                f fVar = new f();
                fVar.f7401b = jSONObject2.optString("Name");
                fVar.f7402c = (float) jSONObject2.optDouble("Length");
                String optString = jSONObject2.optString("Color", "red");
                if (!optString.startsWith("#")) {
                    optString = "#" + optString;
                }
                Integer t10 = t.t(optString);
                if (t10 == null) {
                    t10 = f7386l;
                }
                fVar.f7400a = t10.intValue();
                this.f7397k.add(fVar);
            }
        } catch (JSONException unused) {
            this.f7391e = 100.0f;
            this.f7392f = 0.0f;
            this.f7393g = 0.0f;
            this.f7387a = 10;
            f fVar2 = new f();
            fVar2.f7400a = f7386l.intValue();
            fVar2.f7402c = 100.0f;
            fVar2.f7401b = str.length() != 0 ? "Wrong Json Format" : "";
            this.f7397k.add(fVar2);
        }
    }
}
