package R2;

import C0.C0030x;
import J2.N;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.facebook.CustomTabMainActivity;
import com.linn.datcel.R;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ScheduledExecutorService;
import l0.AbstractActivityC0918A;
import org.json.JSONObject;
import q2.C1156a;

/* loaded from: classes.dex */
public final class q implements Parcelable {
    public static final Parcelable.Creator<q> CREATOR = new C0247a(6);

    /* renamed from: a, reason: collision with root package name */
    public y[] f5797a;

    /* renamed from: b, reason: collision with root package name */
    public int f5798b;

    /* renamed from: c, reason: collision with root package name */
    public r f5799c;

    /* renamed from: d, reason: collision with root package name */
    public C0030x f5800d;

    /* renamed from: e, reason: collision with root package name */
    public L5.c f5801e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f5802f;

    /* renamed from: t, reason: collision with root package name */
    public o f5803t;

    /* renamed from: u, reason: collision with root package name */
    public Map f5804u;

    /* renamed from: v, reason: collision with root package name */
    public LinkedHashMap f5805v;

    /* renamed from: w, reason: collision with root package name */
    public s f5806w;

    /* renamed from: x, reason: collision with root package name */
    public int f5807x;

    /* renamed from: y, reason: collision with root package name */
    public int f5808y;

    public final void a(String str, String str2, boolean z8) {
        Map map = this.f5804u;
        if (map == null) {
            map = new HashMap();
        }
        if (this.f5804u == null) {
            this.f5804u = map;
        }
        if (map.containsKey(str) && z8) {
            str2 = ((String) map.get(str)) + ',' + str2;
        }
        map.put(str, str2);
    }

    public final boolean b() {
        if (this.f5802f) {
            return true;
        }
        AbstractActivityC0918A e9 = e();
        if ((e9 != null ? e9.checkCallingOrSelfPermission("android.permission.INTERNET") : -1) == 0) {
            this.f5802f = true;
            return true;
        }
        AbstractActivityC0918A e10 = e();
        String string = e10 != null ? e10.getString(R.string.com_facebook_internet_permission_error_title) : null;
        String string2 = e10 != null ? e10.getString(R.string.com_facebook_internet_permission_error_message) : null;
        o oVar = this.f5803t;
        ArrayList arrayList = new ArrayList();
        if (string != null) {
            arrayList.add(string);
        }
        if (string2 != null) {
            arrayList.add(string2);
        }
        c(new p(oVar, 3, null, TextUtils.join(": ", arrayList), null));
        return false;
    }

    public final void c(p outcome) {
        q qVar;
        kotlin.jvm.internal.k.f(outcome, "outcome");
        y f9 = f();
        int i9 = outcome.f5789a;
        if (f9 != null) {
            qVar = this;
            qVar.h(f9.e(), B2.v.g(i9), outcome.f5792d, outcome.f5793e, f9.f5833a);
        } else {
            qVar = this;
        }
        Map map = qVar.f5804u;
        if (map != null) {
            outcome.f5795t = map;
        }
        LinkedHashMap linkedHashMap = qVar.f5805v;
        if (linkedHashMap != null) {
            outcome.f5796u = linkedHashMap;
        }
        qVar.f5797a = null;
        qVar.f5798b = -1;
        qVar.f5803t = null;
        qVar.f5804u = null;
        qVar.f5807x = 0;
        qVar.f5808y = 0;
        C0030x c0030x = qVar.f5800d;
        if (c0030x != null) {
            r this$0 = (r) c0030x.f1037b;
            kotlin.jvm.internal.k.f(this$0, "this$0");
            this$0.f5810l0 = null;
            int i10 = i9 == 2 ? 0 : -1;
            Bundle bundle = new Bundle();
            bundle.putParcelable("com.facebook.LoginFragment:Result", outcome);
            Intent intent = new Intent();
            intent.putExtras(bundle);
            AbstractActivityC0918A o8 = this$0.o();
            if (!this$0.x() || o8 == null) {
                return;
            }
            o8.setResult(i10, intent);
            o8.finish();
        }
    }

    public final void d(p outcome) {
        p pVar;
        kotlin.jvm.internal.k.f(outcome, "outcome");
        C1156a c1156a = outcome.f5790b;
        if (c1156a != null) {
            Date date = C1156a.f15477y;
            if (E2.e.r()) {
                C1156a o8 = E2.e.o();
                if (o8 != null) {
                    try {
                        if (kotlin.jvm.internal.k.a(o8.f15487v, c1156a.f15487v)) {
                            pVar = new p(this.f5803t, 1, outcome.f5790b, outcome.f5791c, null, null);
                            c(pVar);
                            return;
                        }
                    } catch (Exception e9) {
                        o oVar = this.f5803t;
                        String message = e9.getMessage();
                        ArrayList arrayList = new ArrayList();
                        arrayList.add("Caught exception");
                        if (message != null) {
                            arrayList.add(message);
                        }
                        c(new p(oVar, 3, null, TextUtils.join(": ", arrayList), null));
                        return;
                    }
                }
                o oVar2 = this.f5803t;
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add("User logged in as different Facebook user.");
                pVar = new p(oVar2, 3, null, TextUtils.join(": ", arrayList2), null);
                c(pVar);
                return;
            }
        }
        c(outcome);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final AbstractActivityC0918A e() {
        r rVar = this.f5799c;
        if (rVar != null) {
            return rVar.o();
        }
        return null;
    }

    public final y f() {
        y[] yVarArr;
        int i9 = this.f5798b;
        if (i9 < 0 || (yVarArr = this.f5797a) == null) {
            return null;
        }
        return yVarArr[i9];
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x001f, code lost:
    
        if (kotlin.jvm.internal.k.a(r1, r3 != null ? r3.f5779d : null) != false) goto L26;
     */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final s g() {
        String b9;
        String str;
        s sVar = this.f5806w;
        if (sVar != null) {
            if (!O2.a.b(sVar)) {
                try {
                    str = sVar.f5815a;
                } catch (Throwable th) {
                    O2.a.a(th, sVar);
                }
                o oVar = this.f5803t;
            }
            str = null;
            o oVar2 = this.f5803t;
        }
        Context e9 = e();
        if (e9 == null) {
            e9 = q2.s.a();
        }
        o oVar3 = this.f5803t;
        if (oVar3 == null || (b9 = oVar3.f5779d) == null) {
            b9 = q2.s.b();
        }
        sVar = new s(e9, b9);
        this.f5806w = sVar;
        return sVar;
    }

    public final void h(String str, String str2, String str3, String str4, HashMap hashMap) {
        o oVar = this.f5803t;
        if (oVar == null) {
            g().b("fb_mobile_login_method_complete", str);
            return;
        }
        s g2 = g();
        String str5 = oVar.f5780e;
        String str6 = oVar.f5788z ? "foa_mobile_login_method_complete" : "fb_mobile_login_method_complete";
        if (O2.a.b(g2)) {
            return;
        }
        try {
            ScheduledExecutorService scheduledExecutorService = s.f5814d;
            Bundle b9 = w.b(str5);
            b9.putString("2_result", str2);
            if (str3 != null) {
                b9.putString("5_error_message", str3);
            }
            if (str4 != null) {
                b9.putString("4_error_code", str4);
            }
            if (hashMap != null && !hashMap.isEmpty()) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Map.Entry entry : hashMap.entrySet()) {
                    if (((String) entry.getKey()) != null) {
                        linkedHashMap.put(entry.getKey(), entry.getValue());
                    }
                }
                b9.putString("6_extras", new JSONObject(linkedHashMap).toString());
            }
            b9.putString("3_method", str);
            g2.f5816b.r(str6, b9);
        } catch (Throwable th) {
            O2.a.a(th, g2);
        }
    }

    public final void i(int i9, int i10, Intent intent) {
        this.f5807x++;
        if (this.f5803t != null) {
            if (intent != null) {
                int i11 = CustomTabMainActivity.f9902c;
                if (intent.getBooleanExtra("CustomTabMainActivity.no_activity_exception", false)) {
                    j();
                    return;
                }
            }
            y f9 = f();
            if (f9 != null) {
                if ((f9 instanceof n) && intent == null && this.f5807x < this.f5808y) {
                    return;
                }
                f9.h(i9, i10, intent);
            }
        }
    }

    public final void j() {
        q qVar;
        y f9 = f();
        if (f9 != null) {
            qVar = this;
            qVar.h(f9.e(), "skipped", null, null, f9.f5833a);
        } else {
            qVar = this;
        }
        y[] yVarArr = qVar.f5797a;
        while (yVarArr != null) {
            int i9 = qVar.f5798b;
            if (i9 >= yVarArr.length - 1) {
                break;
            }
            qVar.f5798b = i9 + 1;
            y f10 = f();
            if (f10 != null) {
                if (!(f10 instanceof D) || b()) {
                    o oVar = qVar.f5803t;
                    if (oVar == null) {
                        continue;
                    } else {
                        int k2 = f10.k(oVar);
                        qVar.f5807x = 0;
                        String str = oVar.f5780e;
                        if (k2 > 0) {
                            s g2 = g();
                            String e9 = f10.e();
                            String str2 = oVar.f5788z ? "foa_mobile_login_method_start" : "fb_mobile_login_method_start";
                            if (!O2.a.b(g2)) {
                                try {
                                    ScheduledExecutorService scheduledExecutorService = s.f5814d;
                                    Bundle b9 = w.b(str);
                                    b9.putString("3_method", e9);
                                    g2.f5816b.r(str2, b9);
                                } catch (Throwable th) {
                                    O2.a.a(th, g2);
                                }
                            }
                            qVar.f5808y = k2;
                        } else {
                            s g9 = g();
                            String e10 = f10.e();
                            String str3 = oVar.f5788z ? "foa_mobile_login_method_not_tried" : "fb_mobile_login_method_not_tried";
                            if (!O2.a.b(g9)) {
                                try {
                                    ScheduledExecutorService scheduledExecutorService2 = s.f5814d;
                                    Bundle b10 = w.b(str);
                                    b10.putString("3_method", e10);
                                    g9.f5816b.r(str3, b10);
                                } catch (Throwable th2) {
                                    O2.a.a(th2, g9);
                                }
                            }
                            a("not_tried", f10.e(), true);
                        }
                        if (k2 > 0) {
                            return;
                        }
                    }
                } else {
                    a("no_internet_permission", "1", false);
                }
            }
        }
        o oVar2 = qVar.f5803t;
        if (oVar2 != null) {
            ArrayList arrayList = new ArrayList();
            arrayList.add("Login attempt failed.");
            c(new p(oVar2, 3, null, TextUtils.join(": ", arrayList), null));
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i9) {
        kotlin.jvm.internal.k.f(dest, "dest");
        dest.writeParcelableArray(this.f5797a, i9);
        dest.writeInt(this.f5798b);
        dest.writeParcelable(this.f5803t, i9);
        N.O(dest, this.f5804u);
        N.O(dest, this.f5805v);
    }
}
