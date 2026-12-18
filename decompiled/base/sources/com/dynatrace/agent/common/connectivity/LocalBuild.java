package com.dynatrace.agent.common.connectivity;

import android.os.Build;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: LocalBuild.kt */
/* loaded from: classes.dex */
public final class LocalBuild {
    public static final LocalBuild INSTANCE = new LocalBuild();

    private LocalBuild() {
    }

    public final int getVersionSdk() {
        return Build.VERSION.SDK_INT;
    }

    public final String getTestTags() {
        return Build.TAGS;
    }

    public final String getManufacturer() {
        String MANUFACTURER = Build.MANUFACTURER;
        Intrinsics.checkNotNullExpressionValue(MANUFACTURER, "MANUFACTURER");
        return MANUFACTURER;
    }

    public final String getModel() {
        String MODEL = Build.MODEL;
        Intrinsics.checkNotNullExpressionValue(MODEL, "MODEL");
        return MODEL;
    }

    public final String getOs() {
        String RELEASE = Build.VERSION.RELEASE;
        Intrinsics.checkNotNullExpressionValue(RELEASE, "RELEASE");
        return RELEASE;
    }
}
