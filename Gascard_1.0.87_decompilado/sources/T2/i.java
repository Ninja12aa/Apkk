package T2;

import v2.v;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract class i {

    /* renamed from: a, reason: collision with root package name */
    public static final s2.d[] f4258a = {new s2.d("name_ulr_private", 1), new s2.d("name_sleep_segment_request", 1), new s2.d("get_last_activity_feature_id", 1), new s2.d("support_context_feature_id", 1), new s2.d("get_current_location", 2), new s2.d("get_last_location_with_request", 1), new s2.d("set_mock_mode_with_callback", 1), new s2.d("set_mock_location_with_callback", 1), new s2.d("inject_location_with_callback", 1), new s2.d("location_updates_with_callback", 1), new s2.d("use_safe_parcelable_in_intents", 1), new s2.d("flp_debug_updates", 1), new s2.d("google_location_accuracy_enabled", 1), new s2.d("geofences_with_callback", 1), new s2.d("location_enabled", 1)};

    public static void a(int i6) {
        boolean z3 = true;
        if (i6 != 100 && i6 != 102 && i6 != 104) {
            if (i6 == 105) {
                i6 = 105;
            } else {
                z3 = false;
            }
        }
        v.b(z3, "priority %d must be a Priority.PRIORITY_* constant", Integer.valueOf(i6));
    }

    public static String b(int i6) {
        if (i6 != 100) {
            if (i6 != 102) {
                if (i6 != 104) {
                    if (i6 == 105) {
                        return "PASSIVE";
                    }
                    throw new IllegalArgumentException();
                }
                return "LOW_POWER";
            }
            return "BALANCED_POWER_ACCURACY";
        }
        return "HIGH_ACCURACY";
    }
}
