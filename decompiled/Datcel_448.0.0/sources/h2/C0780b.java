package h2;

import B2.v;
import E2.e;
import J2.C0081h;
import J2.InterfaceC0080g;
import L6.c;
import R2.A;
import R2.u;
import R2.w;
import R2.x;
import Y6.f;
import Y6.i;
import Z6.o;
import Z6.p;
import Z6.q;
import Z6.r;
import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import androidx.lifecycle.G;
import b5.m;
import com.facebook.FacebookActivity;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ScheduledExecutorService;
import kotlin.jvm.internal.k;
import l0.AbstractActivityC0918A;
import org.json.JSONException;
import org.json.JSONObject;
import q.f1;
import q2.C1156a;
import q2.C1159d;
import q2.C1164i;
import q2.s;
import q2.z;
import r2.AbstractC1192f;
import y7.g;

/* renamed from: h2.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C0780b implements V6.b, p, W6.a {

    /* renamed from: a, reason: collision with root package name */
    public final m f12328a = new m(20);

    /* renamed from: b, reason: collision with root package name */
    public W6.b f12329b;

    /* renamed from: c, reason: collision with root package name */
    public r f12330c;

    @Override // W6.a
    public final void onAttachedToActivity(W6.b bVar) {
        this.f12329b = bVar;
        ((f1) bVar).a((c) this.f12328a.f9452c);
    }

    @Override // V6.b
    public final void onAttachedToEngine(V6.a aVar) {
        r rVar = new r(aVar.f7108c, "app.meedu/flutter_facebook_auth");
        this.f12330c = rVar;
        rVar.b(this);
    }

    @Override // W6.a
    public final void onDetachedFromActivity() {
        ((f1) this.f12329b).i((c) this.f12328a.f9452c);
        this.f12329b = null;
    }

    @Override // W6.a
    public final void onDetachedFromActivityForConfigChanges() {
        ((f1) this.f12329b).i((c) this.f12328a.f9452c);
        this.f12329b = null;
    }

    @Override // V6.b
    public final void onDetachedFromEngine(V6.a aVar) {
        this.f12330c.b(null);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // Z6.p
    public final void onMethodCall(o oVar, q qVar) {
        boolean z8;
        int i9;
        int i10 = 4;
        String str = oVar.f8214a;
        str.getClass();
        switch (str.hashCode()) {
            case -1682957889:
                if (str.equals("getAccessToken")) {
                    z8 = false;
                    break;
                }
                z8 = -1;
                break;
            case -1097360022:
                if (str.equals("logOut")) {
                    z8 = true;
                    break;
                }
                z8 = -1;
                break;
            case 103149417:
                if (str.equals("login")) {
                    z8 = 2;
                    break;
                }
                z8 = -1;
                break;
            case 1120441817:
                if (str.equals("expressLogin")) {
                    z8 = 3;
                    break;
                }
                z8 = -1;
                break;
            case 1810935691:
                if (str.equals("getUserData")) {
                    z8 = 4;
                    break;
                }
                z8 = -1;
                break;
            default:
                z8 = -1;
                break;
        }
        switch (z8) {
            case false:
                this.f12328a.getClass();
                Date date = C1156a.f15477y;
                C1156a o8 = e.o();
                if (o8 == null || o8.a()) {
                    ((i) qVar).c(null);
                    return;
                } else {
                    ((i) qVar).c(new C0779a(e.o()));
                    return;
                }
            case true:
                m mVar = this.f12328a;
                mVar.getClass();
                Date date2 = C1156a.f15477y;
                if (e.o() != null) {
                    x xVar = (x) mVar.f9451b;
                    xVar.getClass();
                    C1159d.f15497f.n().c(null, true);
                    P7.i.u(null);
                    C1164i.f15544f.q().a(null, true);
                    SharedPreferences.Editor edit = xVar.f5832b.edit();
                    edit.putBoolean("express_login_allowed", false);
                    edit.apply();
                }
                ((i) qVar).c(null);
                return;
            case true:
                List list = (List) oVar.a("permissions");
                String str2 = (String) oVar.a("loginBehavior");
                m mVar2 = this.f12328a;
                mVar2.getClass();
                str2.getClass();
                switch (str2) {
                    case "DIALOG_ONLY":
                        i10 = 5;
                        break;
                    case "NATIVE_ONLY":
                        i10 = 2;
                        break;
                    case "WEB_ONLY":
                        break;
                    case "DEVICE_AUTH":
                        i10 = 6;
                        break;
                    case "KATANA_ONLY":
                        i10 = 3;
                        break;
                    default:
                        i10 = 1;
                        break;
                }
                x xVar2 = (x) mVar2.f9451b;
                xVar2.getClass();
                xVar2.f5831a = i10;
                m mVar3 = this.f12328a;
                Activity activity = (AbstractActivityC0918A) ((f1) this.f12329b).f15288a;
                mVar3.getClass();
                Date date3 = C1156a.f15477y;
                if (e.o() != null) {
                    x xVar3 = (x) mVar3.f9451b;
                    xVar3.getClass();
                    C1159d.f15497f.n().c(null, true);
                    P7.i.u(null);
                    C1164i.f15544f.q().a(null, true);
                    SharedPreferences.Editor edit2 = xVar3.f5832b.edit();
                    edit2.putBoolean("express_login_allowed", false);
                    edit2.apply();
                }
                c cVar = (c) mVar3.f9452c;
                if (cVar.f4346b != null) {
                    ((i) qVar).a(null, "OPERATION_IN_PROGRESS", "The method login was called while another Facebook operation was in progress.");
                    return;
                }
                cVar.f4346b = (i) qVar;
                final x xVar4 = (x) mVar3.f9451b;
                xVar4.getClass();
                k.f(activity, "activity");
                p2.b bVar = new p2.b(17, list);
                Log.w(x.f5829e, "You're calling logging in Facebook with an activity supports androidx activity result APIs. Please follow our document to upgrade to new APIs to avoid overriding onActivityResult().");
                String str3 = (String) bVar.f14914d;
                try {
                    str3 = AbstractC1192f.e(str3);
                    i9 = 1;
                } catch (q2.m unused) {
                    i9 = 2;
                }
                String str4 = str3;
                int i11 = xVar4.f5831a;
                Set g02 = g.g0((Set) bVar.f14913c);
                String b9 = s.b();
                String uuid = UUID.randomUUID().toString();
                k.e(uuid, "randomUUID().toString()");
                R2.o oVar2 = new R2.o(i11, g02, b9, uuid, (String) bVar.f14912b, (String) bVar.f14914d, str4, i9);
                Date date4 = C1156a.f15477y;
                oVar2.f5781f = e.r();
                oVar2.f5785w = null;
                oVar2.f5786x = false;
                oVar2.f5788z = false;
                oVar2.f5771A = false;
                R2.s c3 = w.f5825a.c(activity);
                if (c3 != null) {
                    String str5 = oVar2.f5788z ? "foa_mobile_login_start" : "fb_mobile_login_start";
                    if (!O2.a.b(c3)) {
                        try {
                            ScheduledExecutorService scheduledExecutorService = R2.s.f5814d;
                            Bundle b10 = w.b(oVar2.f5780e);
                            try {
                                JSONObject jSONObject = new JSONObject();
                                jSONObject.put("login_behavior", v.v(i11));
                                jSONObject.put("request_code", v.d(1));
                                jSONObject.put("permissions", TextUtils.join(",", oVar2.f5777b));
                                jSONObject.put("default_audience", v.u(oVar2.f5778c));
                                jSONObject.put("isReauthorize", oVar2.f5781f);
                                String str6 = c3.f5817c;
                                if (str6 != null) {
                                    jSONObject.put("facebookVersion", str6);
                                }
                                int i12 = oVar2.f5787y;
                                if (i12 != 0) {
                                    jSONObject.put("target_app", v.i(i12));
                                }
                                b10.putString("6_extras", jSONObject.toString());
                            } catch (JSONException unused2) {
                            }
                            c3.f5816b.r(str5, b10);
                        } catch (Throwable th) {
                            O2.a.a(th, c3);
                        }
                    }
                }
                i4.e eVar = C0081h.f3555b;
                int d4 = v.d(1);
                InterfaceC0080g interfaceC0080g = new InterfaceC0080g() { // from class: R2.v
                    @Override // J2.InterfaceC0080g
                    public final void a(Intent intent, int i13) {
                        x this$0 = x.this;
                        kotlin.jvm.internal.k.f(this$0, "this$0");
                        this$0.c(i13, intent, null);
                    }
                };
                synchronized (eVar) {
                    HashMap hashMap = C0081h.f3556c;
                    if (!hashMap.containsKey(Integer.valueOf(d4))) {
                        hashMap.put(Integer.valueOf(d4), interfaceC0080g);
                    }
                }
                Intent intent = new Intent();
                intent.setClass(s.a(), FacebookActivity.class);
                intent.setAction(v.v(oVar2.f5776a));
                Bundle bundle = new Bundle();
                bundle.putParcelable("request", oVar2);
                intent.putExtra("com.facebook.LoginFragment:Request", bundle);
                if (s.a().getPackageManager().resolveActivity(intent, 0) != null) {
                    try {
                        activity.startActivityForResult(intent, v.d(1));
                        return;
                    } catch (ActivityNotFoundException unused3) {
                    }
                }
                q2.m mVar4 = new q2.m("Log in attempt failed: FacebookActivity could not be started. Please make sure you added FacebookActivity to the AndroidManifest.");
                x.b(activity, 3, null, mVar4, false, oVar2);
                throw mVar4;
            case true:
                m mVar5 = this.f12328a;
                AbstractActivityC0918A context = (AbstractActivityC0918A) ((f1) this.f12329b).f15288a;
                mVar5.getClass();
                x a2 = x.a();
                i iVar = (i) qVar;
                G g2 = new G(iVar, 12);
                k.f(context, "context");
                String b11 = s.b();
                String uuid2 = UUID.randomUUID().toString();
                k.e(uuid2, "randomUUID().toString()");
                R2.s sVar = new R2.s(context, b11);
                if (!a2.f5832b.getBoolean("express_login_allowed", true)) {
                    sVar.a(uuid2);
                    iVar.a(null, "CANCELLED", "User has cancelled login with facebook");
                    return;
                }
                String graphApiVersion = s.d();
                k.f(graphApiVersion, "graphApiVersion");
                A a4 = new A(context, b11, uuid2, graphApiVersion);
                a4.f3487c = new u(uuid2, sVar, g2, b11);
                if (!O2.a.b(sVar)) {
                    try {
                        sVar.f5816b.r("fb_mobile_login_status_start", w.b(uuid2));
                    } catch (Throwable th2) {
                        O2.a.a(th2, sVar);
                    }
                }
                if (a4.c()) {
                    return;
                }
                sVar.a(uuid2);
                ((i) g2.f9048b).a(null, "CANCELLED", "User has cancelled login with facebook");
                return;
            case true:
                String str7 = (String) oVar.a("fields");
                this.f12328a.getClass();
                Date date5 = C1156a.f15477y;
                C1156a o9 = e.o();
                f fVar = new f((i) qVar, 14);
                String str8 = z.f15587j;
                z zVar = new z(o9, "me", null, null, new L2.a(fVar, 3));
                Bundle bundle2 = new Bundle();
                bundle2.putString("fields", str7);
                zVar.f15592d = bundle2;
                zVar.d();
                return;
            default:
                ((i) qVar).b();
                return;
        }
    }

    @Override // W6.a
    public final void onReattachedToActivityForConfigChanges(W6.b bVar) {
        this.f12329b = bVar;
        ((f1) bVar).a((c) this.f12328a.f9452c);
    }
}
