package U1;

import M1.AbstractC0138j;
import M1.C0140l;
import M1.T;
import M1.d0;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import io.sentry.SentryBaseEvent;
import org.json.JSONException;
import org.json.JSONObject;
import t1.EnumC1700f;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class L extends K {
    public static final Parcelable.Creator<L> CREATOR = new C0612b(9);

    /* renamed from: X, reason: collision with root package name */
    public d0 f4323X;

    /* renamed from: Y, reason: collision with root package name */
    public String f4324Y;

    /* renamed from: Z, reason: collision with root package name */
    public final String f4325Z;

    /* renamed from: a0, reason: collision with root package name */
    public final EnumC1700f f4326a0;

    public L(Parcel parcel) {
        super(parcel, 1);
        this.f4325Z = "web_view";
        this.f4326a0 = EnumC1700f.WEB_VIEW;
        this.f4324Y = parcel.readString();
    }

    @Override // U1.F
    public final void b() {
        d0 d0Var = this.f4323X;
        if (d0Var != null) {
            if (d0Var != null) {
                d0Var.cancel();
            }
            this.f4323X = null;
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // U1.F
    public final String e() {
        return this.f4325Z;
    }

    @Override // U1.F
    public final int k(s sVar) {
        String str;
        String str2;
        G5.i.f(SentryBaseEvent.JsonKeys.REQUEST, sVar);
        Bundle m6 = m(sVar);
        io.sentry.internal.debugmeta.b bVar = new io.sentry.internal.debugmeta.b(this, 27, sVar);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("init", System.currentTimeMillis());
        } catch (JSONException unused) {
        }
        String jSONObject2 = jSONObject.toString();
        G5.i.e("e2e.toString()", jSONObject2);
        this.f4324Y = jSONObject2;
        a("e2e", jSONObject2);
        B0.H e5 = d().e();
        if (e5 == null) {
            return 0;
        }
        boolean v6 = T.v(e5);
        String str3 = sVar.f4376Q;
        G5.i.f("applicationId", str3);
        AbstractC0138j.l(str3, "applicationId");
        String str4 = this.f4324Y;
        G5.i.d("null cannot be cast to non-null type kotlin.String", str4);
        if (v6) {
            str = "fbconnect://chrome_os_success";
        } else {
            str = "fbconnect://success";
        }
        String str5 = sVar.f4380a0;
        G5.i.f("authType", str5);
        r rVar = sVar.f4373H;
        G5.i.f("loginBehavior", rVar);
        J j = sVar.f4384e0;
        G5.i.f("targetApp", j);
        boolean z3 = sVar.f4385f0;
        boolean z4 = sVar.f4386g0;
        m6.putString("redirect_uri", str);
        m6.putString("client_id", str3);
        m6.putString("e2e", str4);
        if (j == J.INSTAGRAM) {
            str2 = "token,signed_request,graph_domain,granted_scopes";
        } else {
            str2 = "token,signed_request,graph_domain";
        }
        m6.putString("response_type", str2);
        m6.putString("return_scopes", "true");
        m6.putString("auth_type", str5);
        m6.putString("login_behavior", rVar.name());
        if (z3) {
            m6.putString("fx_app", j.toString());
        }
        if (z4) {
            m6.putString("skip_dedupe", "true");
        }
        int i6 = d0.f2059f0;
        d0.b(e5);
        this.f4323X = new d0(e5, "oauth", m6, j, bVar);
        C0140l c0140l = new C0140l();
        c0140l.Q();
        c0140l.f2081d1 = this.f4323X;
        c0140l.S(e5.j(), "FacebookDialogFragment");
        return 1;
    }

    @Override // U1.K
    public final EnumC1700f n() {
        return this.f4326a0;
    }

    @Override // U1.F, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        G5.i.f("dest", parcel);
        super.writeToParcel(parcel, i6);
        parcel.writeString(this.f4324Y);
    }

    public L(v vVar) {
        this.f4313L = vVar;
        this.f4325Z = "web_view";
        this.f4326a0 = EnumC1700f.WEB_VIEW;
    }
}
