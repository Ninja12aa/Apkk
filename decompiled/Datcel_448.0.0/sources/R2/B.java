package R2;

import J2.N;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.os.Bundle;
import android.os.Parcel;
import android.text.TextUtils;
import android.webkit.CookieSyncManager;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Set;
import l0.AbstractActivityC0918A;
import l0.C0959r;
import org.apache.tika.utils.StringUtils;
import q2.C1156a;
import q2.EnumC1160e;
import q2.I;
import x7.C1502k;

/* loaded from: classes.dex */
public abstract class B extends y {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f5714c;

    /* renamed from: d, reason: collision with root package name */
    public Object f5715d;

    public /* synthetic */ B() {
        this.f5714c = 1;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0090  */
    @Override // R2.y
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean h(int i9, int i10, Intent intent) {
        String str;
        String string;
        String obj;
        String string2;
        Object obj2;
        switch (this.f5714c) {
            case 0:
                o oVar = d().f5803t;
                if (intent == null) {
                    l(new p(oVar, 2, null, "Operation canceled", null));
                } else {
                    if (i10 == 0) {
                        Bundle extras = intent.getExtras();
                        if (extras == null || (string = extras.getString("error")) == null) {
                            if (extras != null) {
                                string = extras.getString("error_type");
                            } else {
                                str = null;
                                obj = (extras != null || (obj2 = extras.get("error_code")) == null) ? null : obj2.toString();
                                if ("CONNECTION_FAILURE".equals(obj)) {
                                    l(new p(oVar, 2, null, str, null));
                                } else {
                                    if (extras != null && (string2 = extras.getString("error_message")) != null) {
                                        r6 = string2;
                                    } else if (extras != null) {
                                        r6 = extras.getString("error_description");
                                    }
                                    ArrayList arrayList = new ArrayList();
                                    if (str != null) {
                                        arrayList.add(str);
                                    }
                                    if (r6 != null) {
                                        arrayList.add(r6);
                                    }
                                    l(new p(oVar, 3, null, TextUtils.join(": ", arrayList), obj));
                                }
                            }
                        }
                        str = string;
                        if (extras != null) {
                        }
                        if ("CONNECTION_FAILURE".equals(obj)) {
                        }
                    } else if (i10 != -1) {
                        ArrayList arrayList2 = new ArrayList();
                        arrayList2.add("Unexpected resultCode from authorization.");
                        l(new p(oVar, 3, null, TextUtils.join(": ", arrayList2), null));
                    } else {
                        Bundle extras2 = intent.getExtras();
                        if (extras2 == null) {
                            ArrayList arrayList3 = new ArrayList();
                            arrayList3.add("Unexpected null from returned authorization data.");
                            l(new p(oVar, 3, null, TextUtils.join(": ", arrayList3), null));
                        } else {
                            String string3 = extras2.getString("error");
                            if (string3 == null) {
                                string3 = extras2.getString("error_type");
                            }
                            Object obj3 = extras2.get("error_code");
                            r6 = obj3 != null ? obj3.toString() : null;
                            String string4 = extras2.getString("error_message");
                            if (string4 == null) {
                                string4 = extras2.getString("error_description");
                            }
                            String string5 = extras2.getString("e2e");
                            if (!N.C(string5)) {
                                g(string5);
                            }
                            if (string3 != null || r6 != null || string4 != null || oVar == null) {
                                o(oVar, string3, string4, r6);
                            } else if (!extras2.containsKey("code") || N.C(extras2.getString("code"))) {
                                p(oVar, extras2);
                            } else {
                                q2.s.c().execute(new B2.j(this, oVar, extras2, 6));
                            }
                        }
                    }
                }
                return true;
            default:
                return super.h(i9, i10, intent);
        }
    }

    public void l(p pVar) {
        if (pVar != null) {
            d().d(pVar);
        } else {
            d().j();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x00a2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Bundle m(o request) {
        kotlin.jvm.internal.k.f(request, "request");
        Bundle bundle = new Bundle();
        Set set = request.f5777b;
        if (set != null && !set.isEmpty()) {
            String join = TextUtils.join(",", request.f5777b);
            bundle.putString("scope", join);
            a("scope", join);
        }
        int i9 = request.f5778c;
        if (i9 == 0) {
            i9 = 1;
        }
        bundle.putString("default_audience", B2.v.h(i9));
        bundle.putString("state", c(request.f5780e));
        Date date = C1156a.f15477y;
        C1156a o8 = E2.e.o();
        String str = o8 != null ? o8.f15483e : null;
        if (str != null) {
            Context e9 = d().e();
            if (e9 == null) {
                e9 = q2.s.a();
            }
            if (str.equals(e9.getSharedPreferences("com.facebook.login.AuthorizationClient.WebViewAuthHandler.TOKEN_STORE_KEY", 0).getString("TOKEN", StringUtils.EMPTY))) {
                bundle.putString("access_token", str);
                a("access_token", "1");
                bundle.putString("cbt", String.valueOf(System.currentTimeMillis()));
                q2.s sVar = q2.s.f15565a;
                bundle.putString("ies", I.c() ? "1" : "0");
                return bundle;
            }
        }
        AbstractActivityC0918A e10 = d().e();
        if (e10 != null) {
            N.c(e10);
        }
        a("access_token", "0");
        bundle.putString("cbt", String.valueOf(System.currentTimeMillis()));
        q2.s sVar2 = q2.s.f15565a;
        bundle.putString("ies", I.c() ? "1" : "0");
        return bundle;
    }

    public EnumC1160e n() {
        return (EnumC1160e) this.f5715d;
    }

    public void o(o oVar, String str, String str2, String str3) {
        if (str != null && str.equals("logged_out")) {
            C0248b.f5724w = true;
            l(null);
            return;
        }
        if (y7.h.K("service_disabled", "AndroidAuthKillSwitchException").contains(str)) {
            l(null);
            return;
        }
        if (y7.h.K("access_denied", "OAuthAccessDeniedException").contains(str)) {
            l(new p(oVar, 2, null, null, null));
            return;
        }
        ArrayList arrayList = new ArrayList();
        if (str != null) {
            arrayList.add(str);
        }
        if (str2 != null) {
            arrayList.add(str2);
        }
        l(new p(oVar, 3, null, TextUtils.join(": ", arrayList), str3));
    }

    public void p(o oVar, Bundle bundle) {
        try {
            l(new p(oVar, 1, p8.a.c(oVar.f5777b, bundle, n(), oVar.f5779d), p8.a.d(oVar.f5772B, bundle), null, null));
        } catch (q2.m e9) {
            String message = e9.getMessage();
            ArrayList arrayList = new ArrayList();
            if (message != null) {
                arrayList.add(message);
            }
            l(new p(oVar, 3, null, TextUtils.join(": ", arrayList), null));
        }
    }

    public void q(o request, Bundle bundle, q2.m mVar) {
        p pVar;
        p pVar2;
        kotlin.jvm.internal.k.f(request, "request");
        q d4 = d();
        String str = null;
        this.f5715d = null;
        if (bundle != null) {
            if (bundle.containsKey("e2e")) {
                this.f5715d = bundle.getString("e2e");
            }
            try {
                C1156a c3 = p8.a.c(request.f5777b, bundle, n(), request.f5779d);
                pVar2 = new p(d4.f5803t, 1, c3, p8.a.d(request.f5772B, bundle), null, null);
                if (d4.e() != null) {
                    try {
                        CookieSyncManager.createInstance(d4.e()).sync();
                    } catch (Exception unused) {
                    }
                    if (c3 != null) {
                        String str2 = c3.f15483e;
                        Context e9 = d().e();
                        if (e9 == null) {
                            e9 = q2.s.a();
                        }
                        e9.getSharedPreferences("com.facebook.login.AuthorizationClient.WebViewAuthHandler.TOKEN_STORE_KEY", 0).edit().putString("TOKEN", str2).apply();
                    }
                }
            } catch (q2.m e10) {
                o oVar = d4.f5803t;
                String message = e10.getMessage();
                ArrayList arrayList = new ArrayList();
                if (message != null) {
                    arrayList.add(message);
                }
                pVar = new p(oVar, 3, null, TextUtils.join(": ", arrayList), null);
            }
        } else if (mVar instanceof q2.o) {
            pVar2 = new p(d4.f5803t, 2, null, "User canceled log in.", null);
        } else {
            this.f5715d = null;
            String message2 = mVar != null ? mVar.getMessage() : null;
            if (mVar instanceof q2.u) {
                q2.p pVar3 = ((q2.u) mVar).f15582a;
                str = String.valueOf(pVar3.f15555b);
                message2 = pVar3.toString();
            }
            String str3 = str;
            o oVar2 = d4.f5803t;
            ArrayList arrayList2 = new ArrayList();
            if (message2 != null) {
                arrayList2.add(message2);
            }
            pVar = new p(oVar2, 3, null, TextUtils.join(": ", arrayList2), str3);
            pVar2 = pVar;
        }
        if (!N.C((String) this.f5715d)) {
            g((String) this.f5715d);
        }
        d4.d(pVar2);
    }

    public boolean r(Intent intent) {
        if (intent == null) {
            return false;
        }
        List<ResolveInfo> queryIntentActivities = q2.s.a().getPackageManager().queryIntentActivities(intent, 65536);
        kotlin.jvm.internal.k.e(queryIntentActivities, "getApplicationContext()\n…nager.MATCH_DEFAULT_ONLY)");
        if (queryIntentActivities.isEmpty()) {
            return false;
        }
        r rVar = d().f5799c;
        C1502k c1502k = null;
        if (rVar == null) {
            rVar = null;
        }
        if (rVar != null) {
            C0959r c0959r = rVar.f5812n0;
            if (c0959r == null) {
                kotlin.jvm.internal.k.k("launcher");
                throw null;
            }
            c0959r.a(intent);
            c1502k = C1502k.f17666a;
        }
        return c1502k != null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public B(int i9, Parcel parcel) {
        super(parcel);
        this.f5714c = i9;
        switch (i9) {
            case 1:
                super(parcel);
                break;
            default:
                this.f5715d = EnumC1160e.FACEBOOK_APPLICATION_WEB;
                break;
        }
    }

    public B(q qVar) {
        this.f5714c = 0;
        this.f5834b = qVar;
        this.f5715d = EnumC1160e.FACEBOOK_APPLICATION_WEB;
    }
}
