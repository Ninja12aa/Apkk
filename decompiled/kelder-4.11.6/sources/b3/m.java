package b3;

import F2.C;

/* loaded from: classes.dex */
public abstract class m {

    /* renamed from: a, reason: collision with root package name */
    public static final C2.d[] f6384a = {new C2.d("name_ulr_private", 1), new C2.d("name_sleep_segment_request", 1), new C2.d("get_last_activity_feature_id", 1), new C2.d("support_context_feature_id", 1), new C2.d("get_current_location", 2), new C2.d("get_last_location_with_request", 1), new C2.d("set_mock_mode_with_callback", 1), new C2.d("set_mock_location_with_callback", 1), new C2.d("inject_location_with_callback", 1), new C2.d("location_updates_with_callback", 1), new C2.d("use_safe_parcelable_in_intents", 1), new C2.d("flp_debug_updates", 1), new C2.d("google_location_accuracy_enabled", 1), new C2.d("geofences_with_callback", 1), new C2.d("location_enabled", 1)};

    public static void a(int i5) {
        boolean z2 = true;
        if (i5 != 100 && i5 != 102 && i5 != 104) {
            if (i5 == 105) {
                i5 = 105;
            } else {
                z2 = false;
            }
        }
        C.c(z2, "priority %d must be a Priority.PRIORITY_* constant", Integer.valueOf(i5));
    }

    public static String b(int i5) {
        if (i5 == 100) {
            return "HIGH_ACCURACY";
        }
        if (i5 == 102) {
            return "BALANCED_POWER_ACCURACY";
        }
        if (i5 == 104) {
            return "LOW_POWER";
        }
        if (i5 == 105) {
            return "PASSIVE";
        }
        throw new IllegalArgumentException();
    }

    public static String c(int i5) {
        if (i5 == 0) {
            return "GRANULARITY_PERMISSION_LEVEL";
        }
        if (i5 == 1) {
            return "GRANULARITY_COARSE";
        }
        if (i5 == 2) {
            return "GRANULARITY_FINE";
        }
        throw new IllegalArgumentException();
    }
}
