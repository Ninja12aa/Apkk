package V1;

import B.J;
import H1.C0144a;
import N1.K;
import U2.C0184d;
import X2.H;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.fragment.app.M;
import com.facebook.CustomTabMainActivity;
import com.facebook.appevents.AppEventsConstants;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.messaging.Constants;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ScheduledExecutorService;
import mx.kelder.R;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class p implements Parcelable {
    public static final Parcelable.Creator<p> CREATOR = new U2.x(8);

    /* renamed from: S, reason: collision with root package name */
    public t[] f3494S;

    /* renamed from: T, reason: collision with root package name */
    public int f3495T;

    /* renamed from: U, reason: collision with root package name */
    public q f3496U;

    /* renamed from: V, reason: collision with root package name */
    public J f3497V;

    /* renamed from: W, reason: collision with root package name */
    public C0184d f3498W;

    /* renamed from: X, reason: collision with root package name */
    public boolean f3499X;

    /* renamed from: Y, reason: collision with root package name */
    public n f3500Y;

    /* renamed from: Z, reason: collision with root package name */
    public Map f3501Z;

    /* renamed from: a0, reason: collision with root package name */
    public LinkedHashMap f3502a0;

    /* renamed from: b0, reason: collision with root package name */
    public r f3503b0;

    /* renamed from: c0, reason: collision with root package name */
    public int f3504c0;

    /* renamed from: d0, reason: collision with root package name */
    public int f3505d0;

    public final void a(String str, String str2, boolean z2) {
        Map map = this.f3501Z;
        if (map == null) {
            map = new HashMap();
        }
        if (this.f3501Z == null) {
            this.f3501Z = map;
        }
        if (map.containsKey(str) && z2) {
            str2 = ((String) map.get(str)) + ',' + str2;
        }
        map.put(str, str2);
    }

    public final boolean b() {
        if (this.f3499X) {
            return true;
        }
        M e6 = e();
        if ((e6 != null ? e6.checkCallingOrSelfPermission("android.permission.INTERNET") : -1) == 0) {
            this.f3499X = true;
            return true;
        }
        M e7 = e();
        String string = e7 != null ? e7.getString(R.string.com_facebook_internet_permission_error_title) : null;
        String string2 = e7 != null ? e7.getString(R.string.com_facebook_internet_permission_error_message) : null;
        n nVar = this.f3500Y;
        ArrayList arrayList = new ArrayList();
        if (string != null) {
            arrayList.add(string);
        }
        if (string2 != null) {
            arrayList.add(string2);
        }
        c(new o(nVar, 3, null, TextUtils.join(": ", arrayList), null));
        return false;
    }

    public final void c(o outcome) {
        p pVar;
        String str;
        kotlin.jvm.internal.l.f(outcome, "outcome");
        t f6 = f();
        int i5 = outcome.f3486S;
        if (f6 != null) {
            String e6 = f6.e();
            HashMap hashMap = f6.f3515S;
            if (i5 == 1) {
                str = FirebaseAnalytics.Param.SUCCESS;
            } else if (i5 == 2) {
                str = "cancel";
            } else {
                if (i5 != 3) {
                    throw null;
                }
                str = Constants.IPC_BUNDLE_KEY_SEND_ERROR;
            }
            pVar = this;
            pVar.h(e6, str, outcome.f3489V, outcome.f3490W, hashMap);
        } else {
            pVar = this;
        }
        Map map = pVar.f3501Z;
        if (map != null) {
            outcome.f3492Y = map;
        }
        LinkedHashMap linkedHashMap = pVar.f3502a0;
        if (linkedHashMap != null) {
            outcome.f3493Z = linkedHashMap;
        }
        pVar.f3494S = null;
        pVar.f3495T = -1;
        pVar.f3500Y = null;
        pVar.f3501Z = null;
        pVar.f3504c0 = 0;
        pVar.f3505d0 = 0;
        J j = pVar.f3497V;
        if (j != null) {
            q this$0 = (q) j.f118T;
            kotlin.jvm.internal.l.f(this$0, "this$0");
            this$0.f3507T = null;
            int i6 = i5 == 2 ? 0 : -1;
            Bundle bundle = new Bundle();
            bundle.putParcelable("com.facebook.LoginFragment:Result", outcome);
            Intent intent = new Intent();
            intent.putExtras(bundle);
            M activity = this$0.getActivity();
            if (!this$0.isAdded() || activity == null) {
                return;
            }
            activity.setResult(i6, intent);
            activity.finish();
        }
    }

    public final void d(o outcome) {
        o oVar;
        kotlin.jvm.internal.l.f(outcome, "outcome");
        C0144a c0144a = outcome.f3487T;
        if (c0144a != null) {
            Date date = C0144a.f1892d0;
            if (H.c()) {
                C0144a b2 = H.b();
                if (b2 != null) {
                    try {
                        if (kotlin.jvm.internal.l.a(b2.f1903a0, c0144a.f1903a0)) {
                            oVar = new o(this.f3500Y, 1, outcome.f3487T, outcome.f3488U, null, null);
                            c(oVar);
                            return;
                        }
                    } catch (Exception e6) {
                        n nVar = this.f3500Y;
                        String message = e6.getMessage();
                        ArrayList arrayList = new ArrayList();
                        arrayList.add("Caught exception");
                        if (message != null) {
                            arrayList.add(message);
                        }
                        c(new o(nVar, 3, null, TextUtils.join(": ", arrayList), null));
                        return;
                    }
                }
                n nVar2 = this.f3500Y;
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add("User logged in as different Facebook user.");
                oVar = new o(nVar2, 3, null, TextUtils.join(": ", arrayList2), null);
                c(oVar);
                return;
            }
        }
        c(outcome);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final M e() {
        q qVar = this.f3496U;
        if (qVar != null) {
            return qVar.getActivity();
        }
        return null;
    }

    public final t f() {
        t[] tVarArr;
        int i5 = this.f3495T;
        if (i5 < 0 || (tVarArr = this.f3494S) == null) {
            return null;
        }
        return tVarArr[i5];
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x001f, code lost:
    
        if (kotlin.jvm.internal.l.a(r1, r3 != null ? r3.f3468V : null) != false) goto L26;
     */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final V1.r g() {
        /*
            r4 = this;
            V1.r r0 = r4.f3503b0
            if (r0 == 0) goto L21
            boolean r1 = S1.a.b(r0)
            r2 = 0
            if (r1 == 0) goto Ld
        Lb:
            r1 = r2
            goto L15
        Ld:
            java.lang.String r1 = r0.f3512a     // Catch: java.lang.Throwable -> L10
            goto L15
        L10:
            r1 = move-exception
            S1.a.a(r0, r1)
            goto Lb
        L15:
            V1.n r3 = r4.f3500Y
            if (r3 == 0) goto L1b
            java.lang.String r2 = r3.f3468V
        L1b:
            boolean r1 = kotlin.jvm.internal.l.a(r1, r2)
            if (r1 != 0) goto L3f
        L21:
            V1.r r0 = new V1.r
            androidx.fragment.app.M r1 = r4.e()
            if (r1 == 0) goto L2a
            goto L2e
        L2a:
            android.content.Context r1 = H1.w.a()
        L2e:
            V1.n r2 = r4.f3500Y
            if (r2 == 0) goto L36
            java.lang.String r2 = r2.f3468V
            if (r2 != 0) goto L3a
        L36:
            java.lang.String r2 = H1.w.b()
        L3a:
            r0.<init>(r1, r2)
            r4.f3503b0 = r0
        L3f:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: V1.p.g():V1.r");
    }

    public final void h(String str, String str2, String str3, String str4, HashMap hashMap) {
        n nVar = this.f3500Y;
        if (nVar == null) {
            r g2 = g();
            if (S1.a.b(g2)) {
                return;
            }
            try {
                ScheduledExecutorService scheduledExecutorService = r.f3511c;
                Bundle i5 = L3.a.i(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING);
                i5.putString("2_result", Constants.IPC_BUNDLE_KEY_SEND_ERROR);
                i5.putString("5_error_message", "Unexpected call to logCompleteLogin with null pendingAuthorizationRequest.");
                i5.putString("3_method", str);
                g2.a(i5, "fb_mobile_login_method_complete");
                return;
            } catch (Throwable th) {
                S1.a.a(g2, th);
                return;
            }
        }
        r g6 = g();
        String str5 = nVar.f3471Y;
        String str6 = nVar.f3479g0 ? "foa_mobile_login_method_complete" : "fb_mobile_login_method_complete";
        if (S1.a.b(g6)) {
            return;
        }
        try {
            ScheduledExecutorService scheduledExecutorService2 = r.f3511c;
            Bundle i6 = L3.a.i(str5);
            i6.putString("2_result", str2);
            if (str3 != null) {
                i6.putString("5_error_message", str3);
            }
            if (str4 != null) {
                i6.putString("4_error_code", str4);
            }
            if (hashMap != null && !hashMap.isEmpty()) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Map.Entry entry : hashMap.entrySet()) {
                    if (((String) entry.getKey()) != null) {
                        linkedHashMap.put(entry.getKey(), entry.getValue());
                    }
                }
                i6.putString("6_extras", new JSONObject(linkedHashMap).toString());
            }
            i6.putString("3_method", str);
            g6.a(i6, str6);
        } catch (Throwable th2) {
            S1.a.a(g6, th2);
        }
    }

    public final void i(int i5, int i6, Intent intent) {
        this.f3504c0++;
        if (this.f3500Y != null) {
            if (intent != null) {
                int i7 = CustomTabMainActivity.f6666U;
                if (intent.getBooleanExtra("CustomTabMainActivity.no_activity_exception", false)) {
                    j();
                    return;
                }
            }
            t f6 = f();
            if (f6 != null) {
                if ((f6 instanceof m) && intent == null && this.f3504c0 < this.f3505d0) {
                    return;
                }
                f6.h(i5, i6, intent);
            }
        }
    }

    public final void j() {
        p pVar;
        t f6 = f();
        if (f6 != null) {
            pVar = this;
            pVar.h(f6.e(), "skipped", null, null, f6.f3515S);
        } else {
            pVar = this;
        }
        t[] tVarArr = pVar.f3494S;
        while (tVarArr != null) {
            int i5 = pVar.f3495T;
            if (i5 >= tVarArr.length - 1) {
                break;
            }
            pVar.f3495T = i5 + 1;
            t f7 = f();
            if (f7 != null) {
                if (!(f7 instanceof x) || b()) {
                    n nVar = pVar.f3500Y;
                    if (nVar == null) {
                        continue;
                    } else {
                        int k6 = f7.k(nVar);
                        pVar.f3504c0 = 0;
                        boolean z2 = nVar.f3479g0;
                        String str = nVar.f3471Y;
                        if (k6 > 0) {
                            r g2 = g();
                            String e6 = f7.e();
                            String str2 = z2 ? "foa_mobile_login_method_start" : "fb_mobile_login_method_start";
                            if (!S1.a.b(g2)) {
                                try {
                                    ScheduledExecutorService scheduledExecutorService = r.f3511c;
                                    Bundle i6 = L3.a.i(str);
                                    i6.putString("3_method", e6);
                                    g2.a(i6, str2);
                                } catch (Throwable th) {
                                    S1.a.a(g2, th);
                                }
                            }
                            pVar.f3505d0 = k6;
                        } else {
                            r g6 = g();
                            String e7 = f7.e();
                            String str3 = z2 ? "foa_mobile_login_method_not_tried" : "fb_mobile_login_method_not_tried";
                            if (!S1.a.b(g6)) {
                                try {
                                    ScheduledExecutorService scheduledExecutorService2 = r.f3511c;
                                    Bundle i7 = L3.a.i(str);
                                    i7.putString("3_method", e7);
                                    g6.a(i7, str3);
                                } catch (Throwable th2) {
                                    S1.a.a(g6, th2);
                                }
                            }
                            a("not_tried", f7.e(), true);
                        }
                        if (k6 > 0) {
                            return;
                        }
                    }
                } else {
                    a("no_internet_permission", AppEventsConstants.EVENT_PARAM_VALUE_YES, false);
                }
            }
        }
        n nVar2 = pVar.f3500Y;
        if (nVar2 != null) {
            ArrayList arrayList = new ArrayList();
            arrayList.add("Login attempt failed.");
            c(new o(nVar2, 3, null, TextUtils.join(": ", arrayList), null));
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i5) {
        kotlin.jvm.internal.l.f(dest, "dest");
        dest.writeParcelableArray(this.f3494S, i5);
        dest.writeInt(this.f3495T);
        dest.writeParcelable(this.f3500Y, i5);
        K.K(dest, this.f3501Z);
        K.K(dest, this.f3502a0);
    }
}
