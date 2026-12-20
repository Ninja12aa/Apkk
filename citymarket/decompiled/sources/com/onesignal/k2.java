package com.onesignal;

import android.content.Context;
import android.net.Uri;
import java.security.SecureRandom;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class k2 {

    /* renamed from: a, reason: collision with root package name */
    private f2 f25298a;

    /* renamed from: b, reason: collision with root package name */
    private Context f25299b;

    /* renamed from: c, reason: collision with root package name */
    private JSONObject f25300c;

    /* renamed from: d, reason: collision with root package name */
    private boolean f25301d;

    /* renamed from: e, reason: collision with root package name */
    private boolean f25302e;

    /* renamed from: f, reason: collision with root package name */
    private Long f25303f;

    /* renamed from: g, reason: collision with root package name */
    private CharSequence f25304g;

    /* renamed from: h, reason: collision with root package name */
    private CharSequence f25305h;

    /* renamed from: i, reason: collision with root package name */
    private Uri f25306i;

    /* renamed from: j, reason: collision with root package name */
    private Integer f25307j;

    /* renamed from: k, reason: collision with root package name */
    private Integer f25308k;

    /* renamed from: l, reason: collision with root package name */
    private Uri f25309l;

    k2(Context context) {
        this.f25299b = context;
    }

    Integer a() {
        return Integer.valueOf(this.f25298a.e());
    }

    String b() {
        return w3.i0(this.f25300c);
    }

    CharSequence c() {
        CharSequence charSequence = this.f25304g;
        return charSequence != null ? charSequence : this.f25298a.f();
    }

    public Context d() {
        return this.f25299b;
    }

    public JSONObject e() {
        return this.f25300c;
    }

    public f2 f() {
        return this.f25298a;
    }

    public Uri g() {
        return this.f25309l;
    }

    public Integer h() {
        return this.f25307j;
    }

    public Uri i() {
        return this.f25306i;
    }

    public Long j() {
        return this.f25303f;
    }

    CharSequence k() {
        CharSequence charSequence = this.f25305h;
        return charSequence != null ? charSequence : this.f25298a.m();
    }

    boolean l() {
        this.f25298a.h();
        return false;
    }

    boolean m() {
        return this.f25302e;
    }

    public boolean n() {
        return this.f25301d;
    }

    public void o(Context context) {
        this.f25299b = context;
    }

    void p(boolean z10) {
        this.f25302e = z10;
    }

    public void q(JSONObject jSONObject) {
        this.f25300c = jSONObject;
    }

    public void r(f2 f2Var) {
        if (f2Var != null && !f2Var.o()) {
            f2 f2Var2 = this.f25298a;
            f2Var.t((f2Var2 == null || !f2Var2.o()) ? new SecureRandom().nextInt() : this.f25298a.e());
        }
        this.f25298a = f2Var;
    }

    public void s(Integer num) {
        this.f25308k = num;
    }

    public void t(Uri uri) {
        this.f25309l = uri;
    }

    public String toString() {
        return "OSNotificationGenerationJob{jsonPayload=" + this.f25300c + ", isRestoring=" + this.f25301d + ", isNotificationToDisplay=" + this.f25302e + ", shownTimeStamp=" + this.f25303f + ", overriddenBodyFromExtender=" + ((Object) this.f25304g) + ", overriddenTitleFromExtender=" + ((Object) this.f25305h) + ", overriddenSound=" + this.f25306i + ", overriddenFlags=" + this.f25307j + ", orgFlags=" + this.f25308k + ", orgSound=" + this.f25309l + ", notification=" + this.f25298a + '}';
    }

    public void u(CharSequence charSequence) {
        this.f25304g = charSequence;
    }

    public void v(Integer num) {
        this.f25307j = num;
    }

    public void w(Uri uri) {
        this.f25306i = uri;
    }

    public void x(CharSequence charSequence) {
        this.f25305h = charSequence;
    }

    public void y(boolean z10) {
        this.f25301d = z10;
    }

    public void z(Long l10) {
        this.f25303f = l10;
    }

    k2(Context context, f2 f2Var, JSONObject jSONObject) {
        this.f25299b = context;
        this.f25300c = jSONObject;
        r(f2Var);
    }

    k2(Context context, JSONObject jSONObject) {
        this(context, new f2(jSONObject), jSONObject);
    }
}
