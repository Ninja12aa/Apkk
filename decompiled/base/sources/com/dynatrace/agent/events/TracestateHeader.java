package com.dynatrace.agent.events;

import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* compiled from: TracestateHeader.kt */
/* loaded from: classes.dex */
public final class TracestateHeader {
    public static final TracestateHeader INSTANCE = new TracestateHeader();
    private static String tracestateKeyPrefix = "";
    private static String instanceId = "";
    private static String userSessionId = "";
    private static String applicationId = "";

    private TracestateHeader() {
    }

    public final void setTracestateContext(String tracestateKeyPrefix2, String instanceId2, String userSessionId2, String applicationId2) {
        Intrinsics.checkNotNullParameter(tracestateKeyPrefix2, "tracestateKeyPrefix");
        Intrinsics.checkNotNullParameter(instanceId2, "instanceId");
        Intrinsics.checkNotNullParameter(userSessionId2, "userSessionId");
        Intrinsics.checkNotNullParameter(applicationId2, "applicationId");
        tracestateKeyPrefix = tracestateKeyPrefix2;
        instanceId = instanceId2;
        userSessionId = userSessionId2;
        applicationId = applicationId2;
    }

    public final String calculateTracestateHeader(String str, String parentId) {
        Intrinsics.checkNotNullParameter(parentId, "parentId");
        if (tracestateKeyPrefix.length() == 0 || instanceId.length() == 0 || userSessionId.length() == 0 || applicationId.length() == 0 || parentId.length() == 0) {
            return null;
        }
        String str2 = tracestateKeyPrefix + "@dtr=1;" + parentId + ";0;" + formatUuid$default(this, applicationId, 0, 2, null) + ';' + instanceId + ';' + userSessionId;
        if (str != null) {
            str2 = str2 + ',' + str;
        }
        return truncateFinalTracestate$default(this, str2, 0, 0, 6, null);
    }

    static /* synthetic */ String truncateFinalTracestate$default(TracestateHeader tracestateHeader, String str, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 512;
        }
        if ((i3 & 4) != 0) {
            i2 = 128;
        }
        return tracestateHeader.truncateFinalTracestate(str, i, i2);
    }

    private final String truncateFinalTracestate(String str, int i, int i2) {
        if (str.length() <= i) {
            return str;
        }
        List<String> mutableList = CollectionsKt.toMutableList((Collection) StringsKt.split$default((CharSequence) str, new String[]{","}, false, 0, 6, (Object) null));
        List mutableList2 = CollectionsKt.toMutableList((Collection) mutableList);
        String joinToString$default = CollectionsKt.joinToString$default(mutableList2, ",", null, null, 0, null, null, 62, null);
        for (String str2 : mutableList) {
            if (joinToString$default.length() <= i) {
                break;
            }
            if (str2.length() > i2) {
                mutableList2.remove(str2);
                joinToString$default = CollectionsKt.joinToString$default(mutableList2, ",", null, null, 0, null, null, 62, null);
            }
        }
        while (joinToString$default.length() > i && !mutableList2.isEmpty()) {
            mutableList2.remove(mutableList2.size() - 1);
            joinToString$default = CollectionsKt.joinToString$default(mutableList2, ",", null, null, 0, null, null, 62, null);
        }
        return joinToString$default;
    }

    static /* synthetic */ String formatUuid$default(TracestateHeader tracestateHeader, String str, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 3;
        }
        return tracestateHeader.formatUuid(str, i);
    }

    private final String formatUuid(String str, int i) {
        return CollectionsKt.joinToString$default(CollectionsKt.take(StringsKt.split$default((CharSequence) str, new String[]{"-"}, false, 0, 6, (Object) null), i), "", null, null, 0, null, null, 62, null);
    }
}
