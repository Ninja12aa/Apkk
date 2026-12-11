package V1;

import B.AbstractC0020i;
import H1.EnumC0154k;
import N1.AbstractC0166g;
import N1.C0168i;
import N1.K;
import N1.V;
import X2.AbstractC0262i3;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.fragment.app.M;
import com.google.firebase.messaging.Constants;
import u.AbstractC1781v;

/* loaded from: classes.dex */
public final class x extends u {
    public static final Parcelable.Creator<x> CREATOR = new U2.x(11);

    /* renamed from: W, reason: collision with root package name */
    public V f3522W;

    /* renamed from: X, reason: collision with root package name */
    public String f3523X;

    /* renamed from: Y, reason: collision with root package name */
    public final String f3524Y;

    /* renamed from: Z, reason: collision with root package name */
    public final EnumC0154k f3525Z;

    public x(Parcel parcel) {
        super(parcel, 1);
        this.f3524Y = "web_view";
        this.f3525Z = EnumC0154k.f1934V;
        this.f3523X = parcel.readString();
    }

    @Override // V1.t
    public final void b() {
        V v3 = this.f3522W;
        if (v3 != null) {
            if (v3 != null) {
                v3.cancel();
            }
            this.f3522W = null;
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // V1.t
    public final String e() {
        return this.f3524Y;
    }

    @Override // V1.t
    public final int k(n request) {
        V v3;
        Uri a3;
        kotlin.jvm.internal.l.f(request, "request");
        Bundle n4 = n(request);
        l(request, n4);
        U.g gVar = new U.g(9, this, request);
        String a6 = AbstractC0262i3.a();
        this.f3523X = a6;
        a("e2e", a6);
        M e6 = d().e();
        if (e6 == null) {
            return 0;
        }
        boolean v4 = K.v(e6);
        String applicationId = request.f3468V;
        kotlin.jvm.internal.l.f(applicationId, "applicationId");
        AbstractC0166g.n(applicationId, "applicationId");
        String str = this.f3523X;
        kotlin.jvm.internal.l.d(str, "null cannot be cast to non-null type kotlin.String");
        String str2 = v4 ? "fbconnect://chrome_os_success" : "fbconnect://success";
        String authType = request.f3474b0;
        kotlin.jvm.internal.l.f(authType, "authType");
        int i5 = request.f3465S;
        android.support.v4.media.session.a.p(i5, "loginBehavior");
        int i6 = request.f3478f0;
        android.support.v4.media.session.a.p(i6, "targetApp");
        boolean z2 = request.f3479g0;
        boolean z6 = request.f3480h0;
        String str3 = request.f3469W;
        boolean z7 = str3 == null || str3.length() == 0;
        if (!n4.containsKey("redirect_uri")) {
            n4.putString("redirect_uri", str2);
        }
        n4.putString("client_id", applicationId);
        n4.putString("e2e", str);
        n4.putString("response_type", i6 == 2 ? "token,signed_request,graph_domain,granted_scopes" : "token,signed_request,graph_domain");
        n4.putString("return_scopes", "true");
        n4.putString("auth_type", authType);
        n4.putString("login_behavior", AbstractC0020i.s(i5));
        if (z2) {
            n4.putString("fx_app", AbstractC0020i.e(i6));
        }
        if (z6) {
            n4.putString("skip_dedupe", "true");
        }
        if (z7) {
            int i7 = V.f2614e0;
            android.support.v4.media.session.a.p(i6, "targetApp");
            V.b(e6);
            v3 = new V(e6, "oauth", n4, i6, gVar);
        } else {
            int i8 = w.f3520g0;
            String str4 = request.f3469W;
            kotlin.jvm.internal.l.c(str4);
            android.support.v4.media.session.a.p(i6, "targetApp");
            Bundle bundle = new Bundle(n4);
            bundle.putString(Constants.ScionAnalytics.MessageType.DISPLAY_NOTIFICATION, "touch");
            bundle.putString("client_id", H1.w.b());
            bundle.putString("sdk", "android-18.3.0");
            if (v.f3519a[AbstractC1781v.j(i6)] == 1) {
                a3 = K.a(AbstractC0166g.f(), "oauth/authorize", bundle);
            } else {
                a3 = K.a(AbstractC0166g.e(), H1.w.d() + "/dialog/oauth", bundle);
            }
            V.b(e6);
            String uri = a3.toString();
            kotlin.jvm.internal.l.e(uri, "uri.toString()");
            v3 = new w(e6, uri, str4);
            v3.f2617U = gVar;
        }
        this.f3522W = v3;
        C0168i c0168i = new C0168i();
        c0168i.setRetainInstance(true);
        c0168i.f2647g0 = this.f3522W;
        c0168i.j(e6.getSupportFragmentManager(), "FacebookDialogFragment");
        return 1;
    }

    @Override // V1.u
    public final EnumC0154k p() {
        return this.f3525Z;
    }

    @Override // V1.t, android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i5) {
        kotlin.jvm.internal.l.f(dest, "dest");
        super.writeToParcel(dest, i5);
        dest.writeString(this.f3523X);
    }

    public x(p pVar) {
        this.f3516T = pVar;
        this.f3524Y = "web_view";
        this.f3525Z = EnumC0154k.f1934V;
    }
}
