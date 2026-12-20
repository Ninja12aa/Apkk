package com.onesignal;

import com.onesignal.k5;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class p1 {

    /* renamed from: a, reason: collision with root package name */
    private String f25427a;

    /* renamed from: b, reason: collision with root package name */
    private boolean f25428b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f25429c;

    /* renamed from: d, reason: collision with root package name */
    private boolean f25430d;

    /* renamed from: e, reason: collision with root package name */
    private k5.m f25431e;

    /* renamed from: f, reason: collision with root package name */
    private Double f25432f;

    /* renamed from: g, reason: collision with root package name */
    private int f25433g;

    public p1(JSONObject jSONObject) {
        aa.k.f(jSONObject, "jsonObject");
        this.f25428b = true;
        this.f25429c = true;
        this.f25427a = jSONObject.optString("html");
        this.f25432f = Double.valueOf(jSONObject.optDouble("display_duration"));
        JSONObject optJSONObject = jSONObject.optJSONObject("styles");
        this.f25428b = !(optJSONObject != null ? optJSONObject.optBoolean("remove_height_margin", false) : false);
        this.f25429c = !(optJSONObject != null ? optJSONObject.optBoolean("remove_width_margin", false) : false);
        this.f25430d = !this.f25428b;
    }

    public final String a() {
        return this.f25427a;
    }

    public final Double b() {
        return this.f25432f;
    }

    public final k5.m c() {
        return this.f25431e;
    }

    public final int d() {
        return this.f25433g;
    }

    public final boolean e() {
        return this.f25428b;
    }

    public final boolean f() {
        return this.f25429c;
    }

    public final boolean g() {
        return this.f25430d;
    }

    public final void h(String str) {
        this.f25427a = str;
    }

    public final void i(k5.m mVar) {
        this.f25431e = mVar;
    }

    public final void j(int i10) {
        this.f25433g = i10;
    }
}
