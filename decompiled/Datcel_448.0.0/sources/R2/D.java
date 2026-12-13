package R2;

import J2.AbstractC0082i;
import J2.C0084k;
import J2.N;
import J2.Y;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import l0.AbstractActivityC0918A;
import org.json.JSONException;
import org.json.JSONObject;
import q2.EnumC1160e;

/* loaded from: classes.dex */
public final class D extends B {
    public static final Parcelable.Creator<D> CREATOR = new C0247a(9);

    /* renamed from: e, reason: collision with root package name */
    public Y f5719e;

    /* renamed from: f, reason: collision with root package name */
    public String f5720f;

    /* renamed from: t, reason: collision with root package name */
    public final String f5721t;

    /* renamed from: u, reason: collision with root package name */
    public final EnumC1160e f5722u;

    public D(Parcel parcel) {
        super(1, parcel);
        this.f5721t = "web_view";
        this.f5722u = EnumC1160e.WEB_VIEW;
        this.f5720f = parcel.readString();
    }

    @Override // R2.y
    public final void b() {
        Y y8 = this.f5719e;
        if (y8 != null) {
            if (y8 != null) {
                y8.cancel();
            }
            this.f5719e = null;
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // R2.y
    public final String e() {
        return this.f5721t;
    }

    @Override // R2.y
    public final int k(o request) {
        kotlin.jvm.internal.k.f(request, "request");
        Bundle m = m(request);
        C c3 = new C(0, this, request);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("init", System.currentTimeMillis());
        } catch (JSONException unused) {
        }
        String jSONObject2 = jSONObject.toString();
        kotlin.jvm.internal.k.e(jSONObject2, "e2e.toString()");
        this.f5720f = jSONObject2;
        a("e2e", jSONObject2);
        AbstractActivityC0918A e9 = d().e();
        if (e9 == null) {
            return 0;
        }
        boolean z8 = N.z(e9);
        String applicationId = request.f5779d;
        kotlin.jvm.internal.k.f(applicationId, "applicationId");
        AbstractC0082i.j(applicationId, "applicationId");
        String str = this.f5720f;
        kotlin.jvm.internal.k.d(str, "null cannot be cast to non-null type kotlin.String");
        String str2 = z8 ? "fbconnect://chrome_os_success" : "fbconnect://success";
        String authType = request.f5783u;
        kotlin.jvm.internal.k.f(authType, "authType");
        int i9 = request.f5776a;
        h.e.m(i9, "loginBehavior");
        int i10 = request.f5787y;
        h.e.m(i10, "targetApp");
        boolean z9 = request.f5788z;
        boolean z10 = request.f5771A;
        m.putString("redirect_uri", str2);
        m.putString("client_id", applicationId);
        m.putString("e2e", str);
        m.putString("response_type", i10 == 2 ? "token,signed_request,graph_domain,granted_scopes" : "token,signed_request,graph_domain");
        m.putString("return_scopes", "true");
        m.putString("auth_type", authType);
        m.putString("login_behavior", B2.v.v(i9));
        if (z9) {
            m.putString("fx_app", B2.v.i(i10));
        }
        if (z10) {
            m.putString("skip_dedupe", "true");
        }
        int i11 = Y.f3527z;
        h.e.m(i10, "targetApp");
        Y.b(e9);
        this.f5719e = new Y(e9, "oauth", m, i10, c3);
        C0084k c0084k = new C0084k();
        c0084k.Y();
        c0084k.f3562A0 = this.f5719e;
        c0084k.c0(e9.p(), "FacebookDialogFragment");
        return 1;
    }

    @Override // R2.B
    public final EnumC1160e n() {
        return this.f5722u;
    }

    @Override // R2.y, android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i9) {
        kotlin.jvm.internal.k.f(dest, "dest");
        super.writeToParcel(dest, i9);
        dest.writeString(this.f5720f);
    }

    public D(q qVar) {
        this.f5834b = qVar;
        this.f5721t = "web_view";
        this.f5722u = EnumC1160e.WEB_VIEW;
    }
}
