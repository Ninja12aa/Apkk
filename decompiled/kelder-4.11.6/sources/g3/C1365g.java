package g3;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.text.TextUtils;
import com.facebook.appevents.AppEventsConstants;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.lang.reflect.InvocationTargetException;

/* renamed from: g3.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1365g extends K3.e {

    /* renamed from: T, reason: collision with root package name */
    public Boolean f9553T;

    /* renamed from: U, reason: collision with root package name */
    public String f9554U;

    /* renamed from: V, reason: collision with root package name */
    public InterfaceC1362f f9555V;

    /* renamed from: W, reason: collision with root package name */
    public Boolean f9556W;

    public final boolean D(String str) {
        C1396q0.g(((C1396q0) this.f2277S).f9716a0);
        if (T1.e0((String) G.f9130g1.a(null), str) || T1.e0((String) G.f9133h1.a(null), str) || T1.e0((String) G.f9136i1.a(null), str)) {
            return true;
        }
        return AppEventsConstants.EVENT_PARAM_VALUE_YES.equals(this.f9555V.g(str, "gaia_collection_enabled"));
    }

    public final boolean E(String str) {
        return AppEventsConstants.EVENT_PARAM_VALUE_YES.equals(this.f9555V.g(str, "measurement.event_sampling_enabled"));
    }

    public final boolean F() {
        if (this.f9553T == null) {
            Boolean P5 = P("app_measurement_lite");
            this.f9553T = P5;
            if (P5 == null) {
                this.f9553T = Boolean.FALSE;
            }
        }
        return this.f9553T.booleanValue() || !((C1396q0) this.f2277S).f9709T;
    }

    public final String G(String str) {
        C1396q0 c1396q0 = (C1396q0) this.f2277S;
        try {
            String str2 = (String) Class.forName("android.os.SystemProperties").getMethod("get", String.class, String.class).invoke(null, str, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING);
            F2.C.h(str2);
            return str2;
        } catch (ClassNotFoundException e6) {
            X x6 = c1396q0.f9713X;
            C1396q0.i(x6);
            x6.f9395X.b(e6, "Could not find SystemProperties class");
            return FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
        } catch (IllegalAccessException e7) {
            X x7 = c1396q0.f9713X;
            C1396q0.i(x7);
            x7.f9395X.b(e7, "Could not access SystemProperties.get()");
            return FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
        } catch (NoSuchMethodException e8) {
            X x8 = c1396q0.f9713X;
            C1396q0.i(x8);
            x8.f9395X.b(e8, "Could not find SystemProperties.get() method");
            return FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
        } catch (InvocationTargetException e9) {
            X x9 = c1396q0.f9713X;
            C1396q0.i(x9);
            x9.f9395X.b(e9, "SystemProperties.get() threw an exception");
            return FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
        }
    }

    public final int H(String str, boolean z2) {
        return Math.max(z2 ? Math.max(Math.min(L(str, G.f9129g0), 500), 100) : 500, 256);
    }

    public final void I() {
        ((C1396q0) this.f2277S).getClass();
    }

    public final String J(String str, F f6) {
        return TextUtils.isEmpty(str) ? (String) f6.a(null) : (String) f6.a(this.f9555V.g(str, f6.f9054a));
    }

    public final long K(String str, F f6) {
        if (TextUtils.isEmpty(str)) {
            return ((Long) f6.a(null)).longValue();
        }
        String g2 = this.f9555V.g(str, f6.f9054a);
        if (TextUtils.isEmpty(g2)) {
            return ((Long) f6.a(null)).longValue();
        }
        try {
            return ((Long) f6.a(Long.valueOf(Long.parseLong(g2)))).longValue();
        } catch (NumberFormatException unused) {
            return ((Long) f6.a(null)).longValue();
        }
    }

    public final int L(String str, F f6) {
        if (TextUtils.isEmpty(str)) {
            return ((Integer) f6.a(null)).intValue();
        }
        String g2 = this.f9555V.g(str, f6.f9054a);
        if (TextUtils.isEmpty(g2)) {
            return ((Integer) f6.a(null)).intValue();
        }
        try {
            return ((Integer) f6.a(Integer.valueOf(Integer.parseInt(g2)))).intValue();
        } catch (NumberFormatException unused) {
            return ((Integer) f6.a(null)).intValue();
        }
    }

    public final double M(String str, F f6) {
        if (TextUtils.isEmpty(str)) {
            return ((Double) f6.a(null)).doubleValue();
        }
        String g2 = this.f9555V.g(str, f6.f9054a);
        if (TextUtils.isEmpty(g2)) {
            return ((Double) f6.a(null)).doubleValue();
        }
        try {
            return ((Double) f6.a(Double.valueOf(Double.parseDouble(g2)))).doubleValue();
        } catch (NumberFormatException unused) {
            return ((Double) f6.a(null)).doubleValue();
        }
    }

    public final boolean N(String str, F f6) {
        if (TextUtils.isEmpty(str)) {
            return ((Boolean) f6.a(null)).booleanValue();
        }
        String g2 = this.f9555V.g(str, f6.f9054a);
        return TextUtils.isEmpty(g2) ? ((Boolean) f6.a(null)).booleanValue() : ((Boolean) f6.a(Boolean.valueOf(AppEventsConstants.EVENT_PARAM_VALUE_YES.equals(g2)))).booleanValue();
    }

    public final Bundle O() {
        C1396q0 c1396q0 = (C1396q0) this.f2277S;
        try {
            Context context = c1396q0.f9708S;
            Context context2 = c1396q0.f9708S;
            PackageManager packageManager = context.getPackageManager();
            X x6 = c1396q0.f9713X;
            if (packageManager == null) {
                C1396q0.i(x6);
                x6.f9395X.a("Failed to load metadata: PackageManager is null");
                return null;
            }
            ApplicationInfo c6 = N2.b.a(context2).c(128, context2.getPackageName());
            if (c6 != null) {
                return c6.metaData;
            }
            C1396q0.i(x6);
            x6.f9395X.a("Failed to load metadata: ApplicationInfo is null");
            return null;
        } catch (PackageManager.NameNotFoundException e6) {
            X x7 = c1396q0.f9713X;
            C1396q0.i(x7);
            x7.f9395X.b(e6, "Failed to load metadata: Package name not found");
            return null;
        }
    }

    public final Boolean P(String str) {
        F2.C.e(str);
        Bundle O5 = O();
        if (O5 != null) {
            if (O5.containsKey(str)) {
                return Boolean.valueOf(O5.getBoolean(str));
            }
            return null;
        }
        X x6 = ((C1396q0) this.f2277S).f9713X;
        C1396q0.i(x6);
        x6.f9395X.a("Failed to load metadata: Metadata bundle is null");
        return null;
    }

    public final boolean Q() {
        ((C1396q0) this.f2277S).getClass();
        Boolean P5 = P("firebase_analytics_collection_deactivated");
        return P5 != null && P5.booleanValue();
    }

    public final boolean R() {
        Boolean P5 = P("google_analytics_automatic_screen_reporting_enabled");
        return P5 == null || P5.booleanValue();
    }

    public final EnumC1420z0 S(String str, boolean z2) {
        Object obj;
        F2.C.e(str);
        Bundle O5 = O();
        C1396q0 c1396q0 = (C1396q0) this.f2277S;
        if (O5 == null) {
            X x6 = c1396q0.f9713X;
            C1396q0.i(x6);
            x6.f9395X.a("Failed to load metadata: Metadata bundle is null");
            obj = null;
        } else {
            obj = O5.get(str);
        }
        EnumC1420z0 enumC1420z0 = EnumC1420z0.UNINITIALIZED;
        if (obj == null) {
            return enumC1420z0;
        }
        if (Boolean.TRUE.equals(obj)) {
            return EnumC1420z0.GRANTED;
        }
        if (Boolean.FALSE.equals(obj)) {
            return EnumC1420z0.DENIED;
        }
        if (z2 && "eu_consent_policy".equals(obj)) {
            return EnumC1420z0.POLICY;
        }
        X x7 = c1396q0.f9713X;
        C1396q0.i(x7);
        x7.f9398a0.b(str, "Invalid manifest metadata for");
        return enumC1420z0;
    }
}
