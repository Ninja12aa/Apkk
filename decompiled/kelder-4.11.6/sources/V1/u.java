package V1;

import B.AbstractC0020i;
import H1.C0144a;
import H1.EnumC0154k;
import H1.y;
import N1.K;
import X2.AbstractC0262i3;
import X2.AbstractC0268j3;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.os.Bundle;
import android.os.Parcel;
import android.text.TextUtils;
import android.webkit.CookieSyncManager;
import com.facebook.appevents.AppEventsConstants;
import g.AbstractC1332c;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public abstract class u extends t {

    /* renamed from: U, reason: collision with root package name */
    public final /* synthetic */ int f3517U;

    /* renamed from: V, reason: collision with root package name */
    public Object f3518V;

    public /* synthetic */ u() {
        this.f3517U = 1;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0090  */
    @Override // V1.t
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean h(int r11, int r12, android.content.Intent r13) {
        /*
            Method dump skipped, instructions count: 318
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: V1.u.h(int, int, android.content.Intent):boolean");
    }

    public void l(n request, Bundle bundle) {
        kotlin.jvm.internal.l.f(request, "request");
        String str = request.f3469W;
        if (str == null || str.length() == 0) {
            str = f();
        }
        bundle.putString("redirect_uri", str);
        int i5 = request.f3478f0;
        boolean z2 = i5 == 2;
        String str2 = request.f3468V;
        if (z2) {
            bundle.putString("app_id", str2);
        } else {
            bundle.putString("client_id", str2);
        }
        bundle.putString("e2e", AbstractC0262i3.a());
        if (i5 == 2) {
            bundle.putString("response_type", "token,signed_request,graph_domain,granted_scopes");
        } else {
            if (request.f3466T.contains("openid")) {
                bundle.putString("nonce", request.f3483k0);
            }
            bundle.putString("response_type", "id_token,token,signed_request,graph_domain");
        }
        bundle.putString("code_challenge", request.m0);
        int i6 = request.f3485n0;
        bundle.putString("code_challenge_method", i6 != 0 ? AbstractC0020i.r(i6) : null);
        bundle.putString("return_scopes", "true");
        bundle.putString("auth_type", request.f3474b0);
        bundle.putString("login_behavior", AbstractC0020i.s(request.f3465S));
        H1.w wVar = H1.w.f1987a;
        bundle.putString("sdk", "android-18.3.0");
        if (o() != null) {
            bundle.putString("sso", o());
        }
        boolean z6 = H1.w.f1997l;
        String str3 = AppEventsConstants.EVENT_PARAM_VALUE_NO;
        bundle.putString("cct_prefetching", z6 ? AppEventsConstants.EVENT_PARAM_VALUE_YES : AppEventsConstants.EVENT_PARAM_VALUE_NO);
        if (request.f3479g0) {
            bundle.putString("fx_app", AbstractC0020i.e(i5));
        }
        if (request.f3480h0) {
            bundle.putString("skip_dedupe", "true");
        }
        if (request.f3481i0) {
            bundle.putString("force_confirmation", "true");
        }
        String str4 = request.f3482j0;
        if (str4 != null && str4.length() != 0) {
            bundle.putString("android_sso_context", str4);
        }
        String str5 = request.f3476d0;
        if (str5 != null) {
            bundle.putString("messenger_page_id", str5);
            if (request.f3477e0) {
                str3 = AppEventsConstants.EVENT_PARAM_VALUE_YES;
            }
            bundle.putString("reset_messenger_state", str3);
        }
    }

    public void m(o oVar) {
        if (oVar != null) {
            d().d(oVar);
        } else {
            d().j();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x00a2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public android.os.Bundle n(V1.n r8) {
        /*
            r7 = this;
            java.lang.String r0 = "request"
            kotlin.jvm.internal.l.f(r8, r0)
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>()
            java.util.HashSet r1 = r8.f3466T
            if (r1 == 0) goto L25
            boolean r1 = r1.isEmpty()
            if (r1 == 0) goto L15
            goto L25
        L15:
            java.util.HashSet r1 = r8.f3466T
            java.lang.String r2 = ","
            java.lang.String r1 = android.text.TextUtils.join(r2, r1)
            java.lang.String r2 = "scope"
            r0.putString(r2, r1)
            r7.a(r2, r1)
        L25:
            int r1 = r8.f3467U
            if (r1 != 0) goto L2a
            r1 = 1
        L2a:
            java.lang.String r2 = "default_audience"
            java.lang.String r1 = B.AbstractC0020i.d(r1)
            r0.putString(r2, r1)
            java.lang.String r8 = r8.f3471Y
            java.lang.String r8 = r7.c(r8)
            java.lang.String r1 = "state"
            r0.putString(r1, r8)
            java.util.Date r8 = H1.C0144a.f1892d0
            H1.a r8 = X2.H.b()
            if (r8 == 0) goto L49
            java.lang.String r8 = r8.f1899W
            goto L4a
        L49:
            r8 = 0
        L4a:
            java.lang.String r1 = "0"
            java.lang.String r2 = "1"
            java.lang.String r3 = "access_token"
            if (r8 == 0) goto L7d
            V1.p r4 = r7.d()
            androidx.fragment.app.M r4 = r4.e()
            if (r4 == 0) goto L5d
            goto L61
        L5d:
            android.content.Context r4 = H1.w.a()
        L61:
            java.lang.String r5 = "com.facebook.login.AuthorizationClient.WebViewAuthHandler.TOKEN_STORE_KEY"
            r6 = 0
            android.content.SharedPreferences r4 = r4.getSharedPreferences(r5, r6)
            java.lang.String r5 = "TOKEN"
            java.lang.String r6 = ""
            java.lang.String r4 = r4.getString(r5, r6)
            boolean r4 = r8.equals(r4)
            if (r4 == 0) goto L7d
            r0.putString(r3, r8)
            r7.a(r3, r2)
            goto L8d
        L7d:
            V1.p r8 = r7.d()
            androidx.fragment.app.M r8 = r8.e()
            if (r8 == 0) goto L8a
            N1.K.c(r8)
        L8a:
            r7.a(r3, r1)
        L8d:
            long r3 = java.lang.System.currentTimeMillis()
            java.lang.String r8 = java.lang.String.valueOf(r3)
            java.lang.String r3 = "cbt"
            r0.putString(r3, r8)
            H1.w r8 = H1.w.f1987a
            boolean r8 = H1.P.c()
            if (r8 == 0) goto La3
            r1 = r2
        La3:
            java.lang.String r8 = "ies"
            r0.putString(r8, r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: V1.u.n(V1.n):android.os.Bundle");
    }

    public String o() {
        return null;
    }

    public EnumC0154k p() {
        return (EnumC0154k) this.f3518V;
    }

    public void q(n nVar, String str, String str2, String str3) {
        if (str != null && str.equals("logged_out")) {
            a.f3417b0 = true;
            m(null);
            return;
        }
        if (G4.k.k(G4.l.f("service_disabled", "AndroidAuthKillSwitchException"), str)) {
            m(null);
            return;
        }
        if (G4.k.k(G4.l.f("access_denied", "OAuthAccessDeniedException"), str)) {
            m(new o(nVar, 2, null, null, null));
            return;
        }
        ArrayList arrayList = new ArrayList();
        if (str != null) {
            arrayList.add(str);
        }
        if (str2 != null) {
            arrayList.add(str2);
        }
        m(new o(nVar, 3, null, TextUtils.join(": ", arrayList), str3));
    }

    public void r(n nVar, Bundle bundle) {
        try {
            m(new o(nVar, 1, AbstractC0268j3.b(nVar.f3466T, bundle, p(), nVar.f3468V), AbstractC0268j3.c(bundle, nVar.f3483k0), null, null));
        } catch (H1.q e6) {
            String message = e6.getMessage();
            ArrayList arrayList = new ArrayList();
            if (message != null) {
                arrayList.add(message);
            }
            m(new o(nVar, 3, null, TextUtils.join(": ", arrayList), null));
        }
    }

    public void s(n request, Bundle bundle, H1.q qVar) {
        o oVar;
        o oVar2;
        kotlin.jvm.internal.l.f(request, "request");
        p d4 = d();
        String str = null;
        this.f3518V = null;
        String str2 = request.f3469W;
        if (str2 != null && str2.length() != 0 && !str2.equals(f())) {
            if (qVar instanceof H1.s) {
                d4.d(new o(d4.f3500Y, 2, null, "User canceled log in.", null));
                return;
            }
            if (qVar != null) {
                this.f3518V = null;
                String message = qVar.getMessage();
                if (qVar instanceof y) {
                    H1.t tVar = ((y) qVar).f2005T;
                    str = String.valueOf(tVar.f1977T);
                    message = tVar.toString();
                }
                String str3 = str;
                n nVar = d4.f3500Y;
                ArrayList arrayList = new ArrayList();
                if (message != null) {
                    arrayList.add(message);
                }
                d4.d(new o(nVar, 3, null, TextUtils.join(": ", arrayList), str3));
                return;
            }
            return;
        }
        if (bundle != null) {
            if (bundle.containsKey("e2e")) {
                this.f3518V = bundle.getString("e2e");
            }
            try {
                C0144a b2 = AbstractC0268j3.b(request.f3466T, bundle, p(), request.f3468V);
                oVar2 = new o(d4.f3500Y, 1, b2, AbstractC0268j3.c(bundle, request.f3483k0), null, null);
                if (d4.e() != null) {
                    try {
                        CookieSyncManager.createInstance(d4.e()).sync();
                    } catch (Exception unused) {
                    }
                    if (b2 != null) {
                        String str4 = b2.f1899W;
                        Context e6 = d().e();
                        if (e6 == null) {
                            e6 = H1.w.a();
                        }
                        e6.getSharedPreferences("com.facebook.login.AuthorizationClient.WebViewAuthHandler.TOKEN_STORE_KEY", 0).edit().putString("TOKEN", str4).apply();
                    }
                }
            } catch (H1.q e7) {
                n nVar2 = d4.f3500Y;
                String message2 = e7.getMessage();
                ArrayList arrayList2 = new ArrayList();
                if (message2 != null) {
                    arrayList2.add(message2);
                }
                oVar = new o(nVar2, 3, null, TextUtils.join(": ", arrayList2), null);
            }
        } else if (qVar instanceof H1.s) {
            oVar2 = new o(d4.f3500Y, 2, null, "User canceled log in.", null);
        } else {
            this.f3518V = null;
            String message3 = qVar != null ? qVar.getMessage() : null;
            if (qVar instanceof y) {
                H1.t tVar2 = ((y) qVar).f2005T;
                str = String.valueOf(tVar2.f1977T);
                message3 = tVar2.toString();
            }
            String str5 = str;
            n nVar3 = d4.f3500Y;
            ArrayList arrayList3 = new ArrayList();
            if (message3 != null) {
                arrayList3.add(message3);
            }
            oVar = new o(nVar3, 3, null, TextUtils.join(": ", arrayList3), str5);
            oVar2 = oVar;
        }
        if (!K.y((String) this.f3518V)) {
            g((String) this.f3518V);
        }
        d4.d(oVar2);
    }

    public boolean t(Intent intent) {
        if (intent == null) {
            return false;
        }
        List<ResolveInfo> queryIntentActivities = H1.w.a().getPackageManager().queryIntentActivities(intent, 65536);
        kotlin.jvm.internal.l.e(queryIntentActivities, "getApplicationContext()\n…nager.MATCH_DEFAULT_ONLY)");
        if (queryIntentActivities.isEmpty()) {
            return false;
        }
        q qVar = d().f3496U;
        F4.p pVar = null;
        if (qVar == null) {
            qVar = null;
        }
        if (qVar != null) {
            AbstractC1332c abstractC1332c = qVar.f3509V;
            if (abstractC1332c == null) {
                kotlin.jvm.internal.l.k("launcher");
                throw null;
            }
            abstractC1332c.a(intent);
            pVar = F4.p.f1660a;
        }
        return pVar != null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(Parcel parcel, int i5) {
        super(parcel);
        this.f3517U = i5;
        switch (i5) {
            case 1:
                super(parcel);
                break;
            default:
                this.f3518V = EnumC0154k.f1932T;
                break;
        }
    }

    public u(p pVar) {
        this.f3517U = 0;
        this.f3516T = pVar;
        this.f3518V = EnumC0154k.f1932T;
    }
}
