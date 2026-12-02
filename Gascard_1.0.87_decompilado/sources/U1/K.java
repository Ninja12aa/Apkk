package U1;

import B0.C0058v;
import B0.RunnableC0042e;
import M1.T;
import O2.G5;
import O2.K7;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.os.Bundle;
import android.os.Parcel;
import android.text.TextUtils;
import android.webkit.CookieSyncManager;
import io.sentry.SentryBaseEvent;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Set;
import s5.C1686n;
import t1.C1696b;
import t1.EnumC1700f;
import t5.AbstractC1728g;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract class K extends F {

    /* renamed from: M, reason: collision with root package name */
    public final /* synthetic */ int f4321M;

    /* renamed from: Q, reason: collision with root package name */
    public Object f4322Q;

    public /* synthetic */ K() {
        this.f4321M = 1;
    }

    @Override // U1.F
    public boolean h(int i6, int i7, Intent intent) {
        String str;
        String str2;
        String string;
        Object obj;
        switch (this.f4321M) {
            case 0:
                s sVar = d().f4404Z;
                if (intent == null) {
                    l(new u(sVar, t.CANCEL, null, "Operation canceled", null));
                    return true;
                }
                String str3 = null;
                if (i7 == 0) {
                    Bundle extras = intent.getExtras();
                    if (extras == null || (str = extras.getString("error")) == null) {
                        if (extras != null) {
                            str = extras.getString("error_type");
                        } else {
                            str = null;
                        }
                    }
                    if (extras != null && (obj = extras.get("error_code")) != null) {
                        str2 = obj.toString();
                    } else {
                        str2 = null;
                    }
                    if ("CONNECTION_FAILURE".equals(str2)) {
                        if (extras != null && (string = extras.getString("error_message")) != null) {
                            str3 = string;
                        } else if (extras != null) {
                            str3 = extras.getString("error_description");
                        }
                        ArrayList arrayList = new ArrayList();
                        if (str != null) {
                            arrayList.add(str);
                        }
                        if (str3 != null) {
                            arrayList.add(str3);
                        }
                        l(new u(sVar, t.ERROR, null, TextUtils.join(": ", arrayList), str2));
                        return true;
                    }
                    l(new u(sVar, t.CANCEL, null, str, null));
                    return true;
                }
                if (i7 != -1) {
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add("Unexpected resultCode from authorization.");
                    l(new u(sVar, t.ERROR, null, TextUtils.join(": ", arrayList2), null));
                    return true;
                }
                Bundle extras2 = intent.getExtras();
                if (extras2 == null) {
                    ArrayList arrayList3 = new ArrayList();
                    arrayList3.add("Unexpected null from returned authorization data.");
                    l(new u(sVar, t.ERROR, null, TextUtils.join(": ", arrayList3), null));
                    return true;
                }
                String string2 = extras2.getString("error");
                if (string2 == null) {
                    string2 = extras2.getString("error_type");
                }
                Object obj2 = extras2.get("error_code");
                if (obj2 != null) {
                    str3 = obj2.toString();
                }
                String string3 = extras2.getString("error_message");
                if (string3 == null) {
                    string3 = extras2.getString("error_description");
                }
                String string4 = extras2.getString("e2e");
                if (!T.y(string4)) {
                    g(string4);
                }
                if (string2 == null && str3 == null && string3 == null && sVar != null) {
                    if (extras2.containsKey("code") && !T.y(extras2.getString("code"))) {
                        t1.s.c().execute(new RunnableC0042e(this, sVar, extras2, 13));
                        return true;
                    }
                    p(sVar, extras2);
                    return true;
                }
                o(sVar, string2, string3, str3);
                return true;
            default:
                return super.h(i6, i7, intent);
        }
    }

    public void l(u uVar) {
        if (uVar != null) {
            d().d(uVar);
        } else {
            d().j();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x00a3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Bundle m(s sVar) {
        String str;
        G5.i.f(SentryBaseEvent.JsonKeys.REQUEST, sVar);
        Bundle bundle = new Bundle();
        Set set = sVar.f4374L;
        if (set != null && !set.isEmpty()) {
            String join = TextUtils.join(",", sVar.f4374L);
            bundle.putString("scope", join);
            a("scope", join);
        }
        EnumC0615e enumC0615e = sVar.f4375M;
        if (enumC0615e == null) {
            enumC0615e = EnumC0615e.NONE;
        }
        bundle.putString("default_audience", enumC0615e.a());
        bundle.putString("state", c(sVar.f4377X));
        Date date = C1696b.f12919e0;
        C1696b b6 = K7.b();
        if (b6 != null) {
            str = b6.f12926X;
        } else {
            str = null;
        }
        String str2 = "0";
        if (str != null) {
            Context e5 = d().e();
            if (e5 == null) {
                e5 = t1.s.a();
            }
            if (str.equals(e5.getSharedPreferences("com.facebook.login.AuthorizationClient.WebViewAuthHandler.TOKEN_STORE_KEY", 0).getString("TOKEN", ""))) {
                bundle.putString("access_token", str);
                a("access_token", "1");
                bundle.putString("cbt", String.valueOf(System.currentTimeMillis()));
                t1.s sVar2 = t1.s.f12996a;
                if (t1.J.c()) {
                    str2 = "1";
                }
                bundle.putString("ies", str2);
                return bundle;
            }
        }
        B0.H e6 = d().e();
        if (e6 != null) {
            T.c(e6);
        }
        a("access_token", "0");
        bundle.putString("cbt", String.valueOf(System.currentTimeMillis()));
        t1.s sVar22 = t1.s.f12996a;
        if (t1.J.c()) {
        }
        bundle.putString("ies", str2);
        return bundle;
    }

    public EnumC1700f n() {
        return (EnumC1700f) this.f4322Q;
    }

    public void o(s sVar, String str, String str2, String str3) {
        if (str != null && str.equals("logged_out")) {
            C0613c.f4328c0 = true;
            l(null);
            return;
        }
        if (AbstractC1728g.a(new String[]{"service_disabled", "AndroidAuthKillSwitchException"}).contains(str)) {
            l(null);
            return;
        }
        if (AbstractC1728g.a(new String[]{"access_denied", "OAuthAccessDeniedException"}).contains(str)) {
            l(new u(sVar, t.CANCEL, null, null, null));
            return;
        }
        ArrayList arrayList = new ArrayList();
        if (str != null) {
            arrayList.add(str);
        }
        if (str2 != null) {
            arrayList.add(str2);
        }
        l(new u(sVar, t.ERROR, null, TextUtils.join(": ", arrayList), str3));
    }

    public void p(s sVar, Bundle bundle) {
        try {
            l(new u(sVar, t.SUCCESS, G5.b(sVar.f4374L, bundle, n(), sVar.f4376Q), G5.c(sVar.h0, bundle), null, null));
        } catch (t1.n e5) {
            String message = e5.getMessage();
            ArrayList arrayList = new ArrayList();
            if (message != null) {
                arrayList.add(message);
            }
            l(new u(sVar, t.ERROR, null, TextUtils.join(": ", arrayList), null));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x00e8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void q(s sVar, Bundle bundle, t1.n nVar) {
        String str;
        u uVar;
        u uVar2;
        G5.i.f(SentryBaseEvent.JsonKeys.REQUEST, sVar);
        v d6 = d();
        String str2 = null;
        this.f4322Q = null;
        if (bundle != null) {
            if (bundle.containsKey("e2e")) {
                this.f4322Q = bundle.getString("e2e");
            }
            try {
                C1696b b6 = G5.b(sVar.f4374L, bundle, n(), sVar.f4376Q);
                uVar2 = new u(d6.f4404Z, t.SUCCESS, b6, G5.c(sVar.h0, bundle), null, null);
                if (d6.e() != null) {
                    try {
                        CookieSyncManager.createInstance(d6.e()).sync();
                    } catch (Exception unused) {
                    }
                    if (b6 != null) {
                        String str3 = b6.f12926X;
                        Context e5 = d().e();
                        if (e5 == null) {
                            e5 = t1.s.a();
                        }
                        e5.getSharedPreferences("com.facebook.login.AuthorizationClient.WebViewAuthHandler.TOKEN_STORE_KEY", 0).edit().putString("TOKEN", str3).apply();
                    }
                }
            } catch (t1.n e6) {
                s sVar2 = d6.f4404Z;
                String message = e6.getMessage();
                ArrayList arrayList = new ArrayList();
                if (message != null) {
                    arrayList.add(message);
                }
                uVar = new u(sVar2, t.ERROR, null, TextUtils.join(": ", arrayList), null);
            }
            if (!T.y((String) this.f4322Q)) {
                g((String) this.f4322Q);
            }
            d6.d(uVar2);
        }
        if (nVar instanceof t1.p) {
            uVar = new u(d6.f4404Z, t.CANCEL, null, "User canceled log in.", null);
        } else {
            this.f4322Q = null;
            if (nVar != null) {
                str = nVar.getMessage();
            } else {
                str = null;
            }
            if (nVar instanceof t1.u) {
                t1.r rVar = ((t1.u) nVar).f13014L;
                str2 = String.valueOf(rVar.f12988L);
                str = rVar.toString();
            }
            String str4 = str2;
            s sVar3 = d6.f4404Z;
            ArrayList arrayList2 = new ArrayList();
            if (str != null) {
                arrayList2.add(str);
            }
            uVar = new u(sVar3, t.ERROR, null, TextUtils.join(": ", arrayList2), str4);
        }
        uVar2 = uVar;
        if (!T.y((String) this.f4322Q)) {
        }
        d6.d(uVar2);
    }

    public boolean r(Intent intent) {
        if (intent != null) {
            List<ResolveInfo> queryIntentActivities = t1.s.a().getPackageManager().queryIntentActivities(intent, 65536);
            G5.i.e("getApplicationContext()\n…nager.MATCH_DEFAULT_ONLY)", queryIntentActivities);
            if (!queryIntentActivities.isEmpty()) {
                x xVar = d().f4400M;
                C1686n c1686n = null;
                if (xVar == null) {
                    xVar = null;
                }
                if (xVar != null) {
                    C0058v c0058v = xVar.f4416S0;
                    if (c0058v != null) {
                        c0058v.a(intent);
                        c1686n = C1686n.f12852a;
                    } else {
                        G5.i.i("launcher");
                        throw null;
                    }
                }
                if (c1686n != null) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public K(Parcel parcel, int i6) {
        super(parcel);
        this.f4321M = i6;
        switch (i6) {
            case 1:
                super(parcel);
                return;
            default:
                this.f4322Q = EnumC1700f.FACEBOOK_APPLICATION_WEB;
                return;
        }
    }

    public K(v vVar) {
        this.f4321M = 0;
        this.f4313L = vVar;
        this.f4322Q = EnumC1700f.FACEBOOK_APPLICATION_WEB;
    }
}
