package com.onesignal.influence;

import com.onesignal.influence.data.OSInAppMessageTracker;
import com.onesignal.influence.data.OSNotificationTracker;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@Metadata
/* loaded from: classes.dex */
public final class OSInfluenceConstants {

    @NotNull
    public static final String DIRECT_TAG = "direct";

    @NotNull
    public static final String IAM_ID_TAG = "iam_id";

    @NotNull
    private static final String IAM_TAG;

    @NotNull
    public static final String INFLUENCE_CHANNEL = "influence_channel";

    @NotNull
    public static final String INFLUENCE_IDS = "influence_ids";

    @NotNull
    public static final String INFLUENCE_TYPE = "influence_type";

    @NotNull
    public static final OSInfluenceConstants INSTANCE = new OSInfluenceConstants();

    @NotNull
    public static final String NOTIFICATIONS_IDS = "notification_ids";

    @NotNull
    public static final String NOTIFICATION_ID_TAG = "notification_id";

    @NotNull
    private static final String NOTIFICATION_TAG;

    @NotNull
    public static final String PREFS_OS_DIRECT_ENABLED = "PREFS_OS_DIRECT_ENABLED";

    @NotNull
    public static final String PREFS_OS_IAM_INDIRECT_ATTRIBUTION_WINDOW = "PREFS_OS_IAM_INDIRECT_ATTRIBUTION_WINDOW";

    @NotNull
    public static final String PREFS_OS_IAM_LIMIT = "PREFS_OS_IAM_LIMIT";

    @NotNull
    public static final String PREFS_OS_INDIRECT_ENABLED = "PREFS_OS_INDIRECT_ENABLED";

    @NotNull
    public static final String PREFS_OS_LAST_ATTRIBUTED_NOTIFICATION_OPEN = "PREFS_OS_LAST_ATTRIBUTED_NOTIFICATION_OPEN";

    @NotNull
    public static final String PREFS_OS_LAST_IAMS_RECEIVED = "PREFS_OS_LAST_IAMS_RECEIVED";

    @NotNull
    public static final String PREFS_OS_LAST_NOTIFICATIONS_RECEIVED = "PREFS_OS_LAST_NOTIFICATIONS_RECEIVED";

    @NotNull
    public static final String PREFS_OS_NOTIFICATION_INDIRECT_ATTRIBUTION_WINDOW = "PREFS_OS_INDIRECT_ATTRIBUTION_WINDOW";

    @NotNull
    public static final String PREFS_OS_NOTIFICATION_LIMIT = "PREFS_OS_NOTIFICATION_LIMIT";

    @NotNull
    public static final String PREFS_OS_OUTCOMES_CURRENT_IAM_INFLUENCE = "PREFS_OS_OUTCOMES_CURRENT_IAM_INFLUENCE";

    @NotNull
    public static final String PREFS_OS_OUTCOMES_CURRENT_NOTIFICATION_INFLUENCE = "PREFS_OS_OUTCOMES_CURRENT_SESSION";

    @NotNull
    public static final String PREFS_OS_UNATTRIBUTED_ENABLED = "PREFS_OS_UNATTRIBUTED_ENABLED";

    @NotNull
    public static final String TIME = "time";

    static {
        String canonicalName = OSInAppMessageTracker.class.getCanonicalName();
        if (canonicalName != null) {
            IAM_TAG = canonicalName;
            String canonicalName2 = OSNotificationTracker.class.getCanonicalName();
            if (canonicalName2 != null) {
                NOTIFICATION_TAG = canonicalName2;
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
    }

    private OSInfluenceConstants() {
    }

    @NotNull
    public final String getIAM_TAG() {
        return IAM_TAG;
    }

    @NotNull
    public final String getNOTIFICATION_TAG() {
        return NOTIFICATION_TAG;
    }
}
