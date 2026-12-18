package com.dynatrace.agent.metrics;

import android.content.Context;
import com.dynatrace.agent.common.connectivity.LocalBuild;
import com.dynatrace.agent.common.connectivity.NetworkConnectivityChecker;
import com.dynatrace.agent.util.RootDetector;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: OneAgentMetricsProvider.kt */
/* loaded from: classes.dex */
public final class OneAgentMetricsProvider {
    private final Context applicationContext;
    private final Function1 isDeviceRooted;
    private final String manufacturer;
    private final String model;
    private final NetworkConnectivityChecker networkConnectivityChecker;
    private final String osVersion;

    public OneAgentMetricsProvider(NetworkConnectivityChecker networkConnectivityChecker, Context applicationContext, Function1 isDeviceRooted) {
        Intrinsics.checkNotNullParameter(networkConnectivityChecker, "networkConnectivityChecker");
        Intrinsics.checkNotNullParameter(applicationContext, "applicationContext");
        Intrinsics.checkNotNullParameter(isDeviceRooted, "isDeviceRooted");
        this.networkConnectivityChecker = networkConnectivityChecker;
        this.applicationContext = applicationContext;
        this.isDeviceRooted = isDeviceRooted;
        LocalBuild localBuild = LocalBuild.INSTANCE;
        this.manufacturer = localBuild.getManufacturer();
        this.model = localBuild.getModel();
        this.osVersion = localBuild.getOs();
    }

    public /* synthetic */ OneAgentMetricsProvider(NetworkConnectivityChecker networkConnectivityChecker, Context context, Function1 function1, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(networkConnectivityChecker, context, (i & 4) != 0 ? new Function1() { // from class: com.dynatrace.agent.metrics.OneAgentMetricsProvider$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                boolean _init_$lambda$0;
                _init_$lambda$0 = OneAgentMetricsProvider._init_$lambda$0((Context) obj);
                return Boolean.valueOf(_init_$lambda$0);
            }
        } : function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean _init_$lambda$0(Context it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return RootDetector.INSTANCE.isDeviceRooted(it);
    }

    public final String getManufacturer() {
        return this.manufacturer;
    }

    public final String getModel() {
        return this.model;
    }

    public final String getOsVersion() {
        return this.osVersion;
    }

    public final boolean isDeviceRooted() {
        return ((Boolean) this.isDeviceRooted.invoke(this.applicationContext)).booleanValue();
    }

    public final String networkState() {
        return this.networkConnectivityChecker.currentNetworkState().getNetworkType().toStringRepresentation();
    }

    public final int deviceOrientation() {
        return this.applicationContext.getResources().getConfiguration().orientation;
    }

    public final String packageName() {
        String packageName = this.applicationContext.getPackageName();
        Intrinsics.checkNotNullExpressionValue(packageName, "getPackageName(...)");
        return packageName;
    }
}
