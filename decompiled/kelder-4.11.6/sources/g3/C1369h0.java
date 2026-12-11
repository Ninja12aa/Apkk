package g3;

import android.app.BroadcastOptions;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import com.google.firebase.messaging.Constants;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import io.flutter.plugins.firebase.crashlytics.Constants;
import java.io.IOException;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: g3.h0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1369h0 implements V0 {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f9590S;

    /* renamed from: T, reason: collision with root package name */
    public final C1396q0 f9591T;

    public /* synthetic */ C1369h0(C1396q0 c1396q0, int i5) {
        this.f9590S = i5;
        this.f9591T = c1396q0;
    }

    @Override // g3.V0
    public void a(int i5, IOException iOException, byte[] bArr) {
        int i6;
        X x6;
        X x7;
        BroadcastOptions makeBasic;
        BroadcastOptions shareIdentityEnabled;
        Bundle bundle;
        C1396q0 c1396q0 = this.f9591T;
        X x8 = c1396q0.f9713X;
        if (i5 == 200 || i5 == 204) {
            i6 = i5;
        } else {
            i6 = 304;
            if (i5 != 304) {
                i6 = i5;
                C1396q0.i(x8);
                x8.f9398a0.c(Integer.valueOf(i6), "Network Request for Deferred Deep Link failed. response, exception", iOException);
            }
        }
        if (iOException == null) {
            C1366g0 c1366g0 = c1396q0.f9712W;
            C1396q0.g(c1366g0);
            c1366g0.f9575l0.b(true);
            if (bArr == null || bArr.length == 0) {
                C1396q0.i(x8);
                x8.f9402e0.a("Deferred Deep Link response empty.");
                return;
            }
            try {
                JSONObject jSONObject = new JSONObject(new String(bArr));
                String optString = jSONObject.optString("deeplink", FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING);
                if (TextUtils.isEmpty(optString)) {
                    C1396q0.i(x8);
                    x8.f9402e0.a("Deferred Deep Link is empty.");
                    return;
                }
                String optString2 = jSONObject.optString("gclid", FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING);
                String optString3 = jSONObject.optString("gbraid", FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING);
                String optString4 = jSONObject.optString("gad_source", FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING);
                double optDouble = jSONObject.optDouble(Constants.TIMESTAMP, 0.0d);
                Bundle bundle2 = new Bundle();
                T1 t12 = c1396q0.f9716a0;
                C1396q0.g(t12);
                C1396q0 c1396q02 = (C1396q0) t12.f2277S;
                if (TextUtils.isEmpty(optString)) {
                    x7 = x8;
                } else {
                    Context context = c1396q02.f9708S;
                    x7 = x8;
                    try {
                        List<ResolveInfo> queryIntentActivities = context.getPackageManager().queryIntentActivities(new Intent("android.intent.action.VIEW", Uri.parse(optString)), 0);
                        if (queryIntentActivities != null && !queryIntentActivities.isEmpty()) {
                            if (!TextUtils.isEmpty(optString3)) {
                                bundle2.putString("gbraid", optString3);
                            }
                            if (!TextUtils.isEmpty(optString4)) {
                                bundle2.putString("gad_source", optString4);
                            }
                            bundle2.putString("gclid", optString2);
                            bundle2.putString("_cis", "ddp");
                            c1396q0.f9720e0.J("auto", Constants.ScionAnalytics.EVENT_FIREBASE_CAMPAIGN, bundle2);
                            if (TextUtils.isEmpty(optString)) {
                                return;
                            }
                            try {
                                SharedPreferences.Editor edit = context.getSharedPreferences("google.analytics.deferred.deeplink.prefs", 0).edit();
                                edit.putString("deeplink", optString);
                                edit.putLong(io.flutter.plugins.firebase.crashlytics.Constants.TIMESTAMP, Double.doubleToRawLongBits(optDouble));
                                if (edit.commit()) {
                                    Intent intent = new Intent("android.google.analytics.action.DEEPLINK_ACTION");
                                    Context context2 = c1396q02.f9708S;
                                    if (Build.VERSION.SDK_INT < 34) {
                                        context2.sendBroadcast(intent);
                                        return;
                                    }
                                    makeBasic = BroadcastOptions.makeBasic();
                                    shareIdentityEnabled = makeBasic.setShareIdentityEnabled(true);
                                    bundle = shareIdentityEnabled.toBundle();
                                    context2.sendBroadcast(intent, null, bundle);
                                    return;
                                }
                                return;
                            } catch (RuntimeException e6) {
                                X x9 = c1396q02.f9713X;
                                C1396q0.i(x9);
                                x9.f9395X.b(e6, "Failed to persist Deferred Deep Link. exception");
                                return;
                            }
                        }
                    } catch (JSONException e7) {
                        e = e7;
                        x6 = x7;
                        C1396q0.i(x6);
                        x6.f9395X.b(e, "Failed to parse the Deferred Deep Link response. exception");
                        return;
                    }
                }
                C1396q0.i(x7);
                x6 = x7;
                try {
                    x6.f9398a0.d("Deferred Deep Link validation failed. gclid, gbraid, deep link", optString2, optString3, optString);
                    return;
                } catch (JSONException e8) {
                    e = e8;
                    C1396q0.i(x6);
                    x6.f9395X.b(e, "Failed to parse the Deferred Deep Link response. exception");
                    return;
                }
            } catch (JSONException e9) {
                e = e9;
                x6 = x8;
            }
        }
        C1396q0.i(x8);
        x8.f9398a0.c(Integer.valueOf(i6), "Network Request for Deferred Deep Link failed. response, exception", iOException);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean b() {
        switch (this.f9590S) {
            case 0:
                C1396q0 c1396q0 = this.f9591T;
                boolean z2 = false;
                try {
                    H0.l a3 = N2.b.a(c1396q0.f9708S);
                    if (a3 == null) {
                        X x6 = c1396q0.f9713X;
                        C1396q0.i(x6);
                        x6.f9403f0.a("Failed to get PackageManager for Install Referrer Play Store compatibility check");
                        c1396q0 = c1396q0;
                    } else {
                        int i5 = a3.d(128, "com.android.vending").versionCode;
                        c1396q0 = i5;
                        if (i5 >= 80837300) {
                            z2 = true;
                            c1396q0 = i5;
                        }
                    }
                } catch (Exception e6) {
                    X x7 = c1396q0.f9713X;
                    C1396q0.i(x7);
                    x7.f9403f0.b(e6, "Failed to retrieve Play Store version for Install Referrer");
                }
                return z2;
            default:
                X x8 = this.f9591T.f9713X;
                C1396q0.i(x8);
                return Log.isLoggable(x8.M(), 3);
        }
    }

    public void c(Bundle bundle, String str) {
        String uri;
        C1396q0 c1396q0 = this.f9591T;
        C1390o0 c1390o0 = c1396q0.f9714Y;
        C1396q0.i(c1390o0);
        c1390o0.C();
        if (c1396q0.a()) {
            return;
        }
        if (bundle.isEmpty()) {
            uri = null;
        } else {
            Uri.Builder builder = new Uri.Builder();
            builder.path(str);
            for (String str2 : bundle.keySet()) {
                builder.appendQueryParameter(str2, bundle.getString(str2));
            }
            uri = builder.build().toString();
        }
        if (TextUtils.isEmpty(uri)) {
            return;
        }
        C1366g0 c1366g0 = c1396q0.f9712W;
        C1396q0.g(c1366g0);
        c1366g0.f9577o0.f(uri);
        c1396q0.f9718c0.getClass();
        c1366g0.p0.b(System.currentTimeMillis());
    }

    public boolean d() {
        if (!e()) {
            return false;
        }
        C1396q0 c1396q0 = this.f9591T;
        c1396q0.f9718c0.getClass();
        long currentTimeMillis = System.currentTimeMillis();
        C1366g0 c1366g0 = c1396q0.f9712W;
        C1396q0.g(c1366g0);
        return currentTimeMillis - c1366g0.p0.a() > c1396q0.f9711V.K(null, G.f9135i0);
    }

    public boolean e() {
        C1366g0 c1366g0 = this.f9591T.f9712W;
        C1396q0.g(c1366g0);
        return c1366g0.p0.a() > 0;
    }

    public C1369h0(N1 n12) {
        this.f9590S = 0;
        this.f9591T = n12.f9229d0;
    }

    public C1369h0(C1396q0 c1396q0, G0 g02) {
        this.f9590S = 2;
        this.f9591T = c1396q0;
    }
}
