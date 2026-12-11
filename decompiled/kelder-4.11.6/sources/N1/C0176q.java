package N1;

import com.google.firebase.perf.util.Constants;
import io.flutter.Build;
import java.util.HashMap;

/* renamed from: N1.q, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0176q {

    /* renamed from: a, reason: collision with root package name */
    public static final C0176q f2699a = new C0176q();

    /* renamed from: b, reason: collision with root package name */
    public static final HashMap f2700b = new HashMap();

    public static final void a(InterfaceC0173n interfaceC0173n, EnumC0174o feature) {
        kotlin.jvm.internal.l.f(feature, "feature");
        C0177s.d(new C0175p(interfaceC0173n, feature));
    }

    public static final boolean b(EnumC0174o feature) {
        boolean z2;
        kotlin.jvm.internal.l.f(feature, "feature");
        boolean z6 = false;
        if (EnumC0174o.Unknown != feature) {
            if (EnumC0174o.Core != feature) {
                String string = H1.w.a().getSharedPreferences("com.facebook.internal.FEATURE_MANAGER", 0).getString("FBSDKFeature" + feature, null);
                if (string == null || !string.equals("18.3.0")) {
                    int i5 = feature.f2696S;
                    EnumC0174o a3 = (i5 & Constants.MAX_HOST_LENGTH) > 0 ? AbstractC0166g.a(i5 & (-256)) : (65280 & i5) > 0 ? AbstractC0166g.a(i5 & (-65536)) : (16711680 & i5) > 0 ? AbstractC0166g.a(i5 & (-16777216)) : AbstractC0166g.a(0);
                    if (a3 == feature) {
                        switch (feature.ordinal()) {
                            case 4:
                            case 5:
                            case 6:
                            case 7:
                            case 8:
                            case 9:
                            case 10:
                            case 11:
                            case 12:
                            case 13:
                            case 14:
                            case 15:
                            case 16:
                            case 17:
                            case IWLAN_VALUE:
                            case LTE_CA_VALUE:
                            case 20:
                            case Build.API_LEVELS.API_21 /* 21 */:
                            case Build.API_LEVELS.API_22 /* 22 */:
                            case Build.API_LEVELS.API_23 /* 23 */:
                            case 24:
                            case 25:
                            case Build.API_LEVELS.API_26 /* 26 */:
                            case Build.API_LEVELS.API_27 /* 27 */:
                            case Build.API_LEVELS.API_28 /* 28 */:
                            case Build.API_LEVELS.API_29 /* 29 */:
                            case Build.API_LEVELS.API_30 /* 30 */:
                            case Build.API_LEVELS.API_31 /* 31 */:
                            case 32:
                            case Build.API_LEVELS.API_33 /* 33 */:
                            case Build.API_LEVELS.API_34 /* 34 */:
                            case 38:
                            case 39:
                            case 40:
                            case 41:
                            case 43:
                            case 44:
                            case 45:
                                break;
                            case Build.API_LEVELS.API_35 /* 35 */:
                            case Build.API_LEVELS.API_36 /* 36 */:
                            case 37:
                            case 42:
                            default:
                                z6 = true;
                                break;
                        }
                        return C0177s.b("FBSDKFeature" + feature, H1.w.b(), z6);
                    }
                    if (b(a3)) {
                        switch (feature.ordinal()) {
                            case 4:
                            case 5:
                            case 6:
                            case 7:
                            case 8:
                            case 9:
                            case 10:
                            case 11:
                            case 12:
                            case 13:
                            case 14:
                            case 15:
                            case 16:
                            case 17:
                            case IWLAN_VALUE:
                            case LTE_CA_VALUE:
                            case 20:
                            case Build.API_LEVELS.API_21 /* 21 */:
                            case Build.API_LEVELS.API_22 /* 22 */:
                            case Build.API_LEVELS.API_23 /* 23 */:
                            case 24:
                            case 25:
                            case Build.API_LEVELS.API_26 /* 26 */:
                            case Build.API_LEVELS.API_27 /* 27 */:
                            case Build.API_LEVELS.API_28 /* 28 */:
                            case Build.API_LEVELS.API_29 /* 29 */:
                            case Build.API_LEVELS.API_30 /* 30 */:
                            case Build.API_LEVELS.API_31 /* 31 */:
                            case 32:
                            case Build.API_LEVELS.API_33 /* 33 */:
                            case Build.API_LEVELS.API_34 /* 34 */:
                            case 38:
                            case 39:
                            case 40:
                            case 41:
                            case 43:
                            case 44:
                            case 45:
                                z2 = false;
                                break;
                            case Build.API_LEVELS.API_35 /* 35 */:
                            case Build.API_LEVELS.API_36 /* 36 */:
                            case 37:
                            case 42:
                            default:
                                z2 = true;
                                break;
                        }
                        if (C0177s.b("FBSDKFeature" + feature, H1.w.b(), z2)) {
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }
}
