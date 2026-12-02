package c1;

import G5.i;
import M1.C0137i;
import M1.EnumC0136h;
import M1.InterfaceC0135g;
import O2.H5;
import O2.K7;
import O2.L7;
import P.n;
import U1.B;
import U1.D;
import U1.E;
import U1.EnumC0611a;
import U1.EnumC0615e;
import U1.H;
import U1.J;
import U1.r;
import U1.t;
import U1.z;
import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import c5.InterfaceC0783a;
import com.facebook.FacebookActivity;
import g.h;
import io.flutter.embedding.engine.plugins.FlutterPlugin$FlutterPluginBinding;
import io.flutter.embedding.engine.plugins.activity.ActivityPluginBinding;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import io.sentry.SentryBaseEvent;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ScheduledExecutorService;
import m4.C1402a;
import org.json.JSONException;
import org.json.JSONObject;
import q2.C1567k;
import t1.C1693A;
import t1.C1696b;
import t1.C1699e;
import t1.C1704j;
import t1.s;
import t5.AbstractC1729h;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public class e implements InterfaceC0783a, io.flutter.plugin.common.d, d5.a {

    /* renamed from: H, reason: collision with root package name */
    public final c f6417H = new c();

    /* renamed from: L, reason: collision with root package name */
    public ActivityPluginBinding f6418L;

    /* renamed from: M, reason: collision with root package name */
    public MethodChannel f6419M;

    @Override // d5.a
    public final void onAttachedToActivity(ActivityPluginBinding activityPluginBinding) {
        this.f6418L = activityPluginBinding;
        activityPluginBinding.e(this.f6417H.f6414b);
    }

    @Override // c5.InterfaceC0783a
    public final void onAttachedToEngine(FlutterPlugin$FlutterPluginBinding flutterPlugin$FlutterPluginBinding) {
        MethodChannel methodChannel = new MethodChannel(flutterPlugin$FlutterPluginBinding.f7746b, "app.meedu/flutter_facebook_auth");
        this.f6419M = methodChannel;
        methodChannel.b(this);
    }

    @Override // d5.a
    public final void onDetachedFromActivity() {
        this.f6418L.b(this.f6417H.f6414b);
        this.f6418L = null;
    }

    @Override // d5.a
    public final void onDetachedFromActivityForConfigChanges() {
        this.f6418L.b(this.f6417H.f6414b);
        this.f6418L = null;
    }

    @Override // c5.InterfaceC0783a
    public final void onDetachedFromEngine(FlutterPlugin$FlutterPluginBinding flutterPlugin$FlutterPluginBinding) {
        this.f6419M.b(null);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:100:0x0143, code lost:
    
        if (r0.equals("KATANA_ONLY") == false) goto L46;
     */
    @Override // io.flutter.plugin.common.d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onMethodCall(MethodCall methodCall, MethodChannel.Result result) {
        boolean z3;
        r rVar;
        String str;
        String str2 = methodCall.f7810a;
        char c6 = 4;
        switch (str2.hashCode()) {
            case -1682957889:
                if (str2.equals("getAccessToken")) {
                    z3 = false;
                    break;
                }
                z3 = -1;
                break;
            case -1097360022:
                if (str2.equals("logOut")) {
                    z3 = true;
                    break;
                }
                z3 = -1;
                break;
            case 103149417:
                if (str2.equals("login")) {
                    z3 = 2;
                    break;
                }
                z3 = -1;
                break;
            case 1120441817:
                if (str2.equals("expressLogin")) {
                    z3 = 3;
                    break;
                }
                z3 = -1;
                break;
            case 1810935691:
                if (str2.equals("getUserData")) {
                    z3 = 4;
                    break;
                }
                z3 = -1;
                break;
            default:
                z3 = -1;
                break;
        }
        switch (z3) {
            case false:
                this.f6417H.getClass();
                Date date = C1696b.f12919e0;
                C1696b b6 = K7.b();
                if (b6 != null && !b6.a()) {
                    ((io.flutter.plugin.common.a) result).a(new n(K7.b()));
                    return;
                } else {
                    ((io.flutter.plugin.common.a) result).a(null);
                    return;
                }
            case true:
                c cVar = this.f6417H;
                cVar.getClass();
                Date date2 = C1696b.f12919e0;
                if (K7.b() != null) {
                    E e5 = cVar.f6413a;
                    e5.getClass();
                    C1699e.f12940f.d().c(null, true);
                    L7.a(null);
                    C1704j.f12976f.f().a(null, true);
                    SharedPreferences.Editor edit = e5.f4310c.edit();
                    edit.putBoolean("express_login_allowed", false);
                    edit.apply();
                }
                ((io.flutter.plugin.common.a) result).a(null);
                return;
            case true:
                List list = (List) methodCall.a("permissions");
                String str3 = (String) methodCall.a("loginBehavior");
                c cVar2 = this.f6417H;
                cVar2.getClass();
                str3.getClass();
                switch (str3.hashCode()) {
                    case -2088866749:
                        if (str3.equals("DIALOG_ONLY")) {
                            c6 = 0;
                            break;
                        }
                        c6 = 65535;
                        break;
                    case -361463084:
                        if (str3.equals("NATIVE_ONLY")) {
                            c6 = 1;
                            break;
                        }
                        c6 = 65535;
                        break;
                    case 93577687:
                        if (str3.equals("WEB_ONLY")) {
                            c6 = 2;
                            break;
                        }
                        c6 = 65535;
                        break;
                    case 639074801:
                        if (str3.equals("DEVICE_AUTH")) {
                            c6 = 3;
                            break;
                        }
                        c6 = 65535;
                        break;
                    case 1052231445:
                        break;
                    default:
                        c6 = 65535;
                        break;
                }
                switch (c6) {
                    case 0:
                        rVar = r.DIALOG_ONLY;
                        break;
                    case 1:
                        rVar = r.NATIVE_ONLY;
                        break;
                    case 2:
                        rVar = r.WEB_ONLY;
                        break;
                    case 3:
                        rVar = r.DEVICE_AUTH;
                        break;
                    case 4:
                        rVar = r.KATANA_ONLY;
                        break;
                    default:
                        rVar = r.NATIVE_WITH_FALLBACK;
                        break;
                }
                E e6 = cVar2.f6413a;
                e6.getClass();
                i.f("loginBehavior", rVar);
                e6.f4308a = rVar;
                c cVar3 = this.f6417H;
                Activity f2 = this.f6418L.f();
                cVar3.getClass();
                Date date3 = C1696b.f12919e0;
                if (K7.b() != null) {
                    E e7 = cVar3.f6413a;
                    e7.getClass();
                    C1699e.f12940f.d().c(null, true);
                    L7.a(null);
                    C1704j.f12976f.f().a(null, true);
                    SharedPreferences.Editor edit2 = e7.f4310c.edit();
                    edit2.putBoolean("express_login_allowed", false);
                    edit2.apply();
                }
                d dVar = cVar3.f6414b;
                if (dVar.f6416L != null) {
                    ((io.flutter.plugin.common.a) result).c("OPERATION_IN_PROGRESS", "The method login was called while another Facebook operation was in progress.", null);
                    return;
                }
                dVar.f6416L = (io.flutter.plugin.common.a) result;
                final E e8 = cVar3.f6413a;
                e8.getClass();
                i.f("activity", f2);
                C1567k c1567k = new C1567k(list);
                if (f2 instanceof h) {
                    Log.w(E.f4306g, "You're calling logging in Facebook with an activity supports androidx activity result APIs. Please follow our document to upgrade to new APIs to avoid overriding onActivityResult().");
                }
                String str4 = (String) c1567k.f12440Q;
                EnumC0611a enumC0611a = EnumC0611a.S256;
                try {
                    str4 = H5.a(str4, enumC0611a);
                } catch (t1.n unused) {
                    enumC0611a = EnumC0611a.PLAIN;
                }
                String str5 = str4;
                EnumC0611a enumC0611a2 = enumC0611a;
                r rVar2 = e8.f4308a;
                Set A6 = AbstractC1729h.A((Set) c1567k.f12438L);
                EnumC0615e enumC0615e = e8.f4309b;
                String b7 = s.b();
                String uuid = UUID.randomUUID().toString();
                i.e("randomUUID().toString()", uuid);
                U1.s sVar = new U1.s(rVar2, A6, enumC0615e, b7, uuid, e8.f4311d, (String) c1567k.f12439M, (String) c1567k.f12440Q, str5, enumC0611a2);
                Date date4 = C1696b.f12919e0;
                sVar.f4378Y = K7.c();
                sVar.f4382c0 = null;
                sVar.f4383d0 = false;
                sVar.f4385f0 = false;
                sVar.f4386g0 = false;
                z c7 = D.f4302a.c(f2);
                if (c7 != null) {
                    if (sVar.f4385f0) {
                        str = "foa_mobile_login_start";
                    } else {
                        str = "fb_mobile_login_start";
                    }
                    if (!R1.a.b(c7)) {
                        try {
                            ScheduledExecutorService scheduledExecutorService = z.f4421d;
                            Bundle b8 = D.b(uuid);
                            try {
                                JSONObject jSONObject = new JSONObject();
                                jSONObject.put("login_behavior", rVar2.toString());
                                jSONObject.put("request_code", EnumC0136h.Login.a());
                                jSONObject.put("permissions", TextUtils.join(",", sVar.f4374L));
                                jSONObject.put("default_audience", enumC0615e.toString());
                                jSONObject.put("isReauthorize", sVar.f4378Y);
                                String str6 = c7.f4424c;
                                if (str6 != null) {
                                    jSONObject.put("facebookVersion", str6);
                                }
                                J j = sVar.f4384e0;
                                if (j != null) {
                                    jSONObject.put("target_app", j.toString());
                                }
                                b8.putString("6_extras", jSONObject.toString());
                            } catch (JSONException unused2) {
                            }
                            c7.f4423b.J(str, b8);
                        } catch (Throwable th) {
                            R1.a.a(th, c7);
                        }
                    }
                }
                C1402a c1402a = C0137i.f2074b;
                EnumC0136h enumC0136h = EnumC0136h.Login;
                int a6 = enumC0136h.a();
                InterfaceC0135g interfaceC0135g = new InterfaceC0135g() { // from class: U1.C
                    @Override // M1.InterfaceC0135g
                    public final void a(Intent intent, int i6) {
                        E e9 = E.this;
                        G5.i.f("this$0", e9);
                        e9.c(i6, intent, null);
                    }
                };
                synchronized (c1402a) {
                    HashMap hashMap = C0137i.f2075c;
                    if (!hashMap.containsKey(Integer.valueOf(a6))) {
                        hashMap.put(Integer.valueOf(a6), interfaceC0135g);
                    }
                }
                Intent intent = new Intent();
                intent.setClass(s.a(), FacebookActivity.class);
                intent.setAction(sVar.f4373H.toString());
                Bundle bundle = new Bundle();
                bundle.putParcelable(SentryBaseEvent.JsonKeys.REQUEST, sVar);
                intent.putExtra("com.facebook.LoginFragment:Request", bundle);
                if (s.a().getPackageManager().resolveActivity(intent, 0) != null) {
                    try {
                        f2.startActivityForResult(intent, enumC0136h.a());
                        return;
                    } catch (ActivityNotFoundException unused3) {
                    }
                }
                t1.n nVar = new t1.n("Log in attempt failed: FacebookActivity could not be started. Please make sure you added FacebookActivity to the AndroidManifest.");
                E.b(f2, t.ERROR, null, nVar, false, sVar);
                throw nVar;
            case true:
                c cVar4 = this.f6417H;
                Activity f6 = this.f6418L.f();
                cVar4.getClass();
                E a7 = E.a();
                io.flutter.plugin.common.a aVar = (io.flutter.plugin.common.a) result;
                C0769a c0769a = new C0769a(aVar);
                i.f("context", f6);
                String b9 = s.b();
                String uuid2 = UUID.randomUUID().toString();
                i.e("randomUUID().toString()", uuid2);
                z zVar = new z(f6, b9);
                if (!a7.f4310c.getBoolean("express_login_allowed", true)) {
                    zVar.a(uuid2);
                    aVar.c("CANCELLED", "User has cancelled login with facebook", null);
                    return;
                }
                String d6 = s.d();
                i.f("graphApiVersion", d6);
                H h6 = new H(f6, b9, uuid2, d6);
                h6.f2012c = new B(uuid2, zVar, c0769a, b9);
                if (!R1.a.b(zVar)) {
                    try {
                        zVar.f4423b.J("fb_mobile_login_status_start", D.b(uuid2));
                    } catch (Throwable th2) {
                        R1.a.a(th2, zVar);
                    }
                }
                if (!h6.c()) {
                    zVar.a(uuid2);
                    c0769a.f6411a.c("CANCELLED", "User has cancelled login with facebook", null);
                    return;
                }
                return;
            case true:
                String str7 = (String) methodCall.a("fields");
                this.f6417H.getClass();
                Date date5 = C1696b.f12919e0;
                C1696b b10 = K7.b();
                b bVar = new b((io.flutter.plugin.common.a) result);
                String str8 = C1693A.j;
                C1693A c1693a = new C1693A(b10, "me", null, null, new O1.a(3, bVar));
                Bundle bundle2 = new Bundle();
                bundle2.putString("fields", str7);
                c1693a.f12879d = bundle2;
                c1693a.d();
                return;
            default:
                ((io.flutter.plugin.common.a) result).b();
                return;
        }
    }

    @Override // d5.a
    public final void onReattachedToActivityForConfigChanges(ActivityPluginBinding activityPluginBinding) {
        this.f6418L = activityPluginBinding;
        activityPluginBinding.e(this.f6417H.f6414b);
    }
}
