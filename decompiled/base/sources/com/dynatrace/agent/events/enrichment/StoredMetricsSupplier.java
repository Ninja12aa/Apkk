package com.dynatrace.agent.events.enrichment;

import com.dynatrace.agent.common.connectivity.NetworkType;
import com.dynatrace.agent.metrics.AppVersion;
import com.dynatrace.agent.storage.preference.MetricsData;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: StoredMetricsSupplier.kt */
/* loaded from: classes.dex */
public final class StoredMetricsSupplier extends BaseMetricsSupplier {
    private final MetricsData metricsData;

    public StoredMetricsSupplier(MetricsData metricsData) {
        Intrinsics.checkNotNullParameter(metricsData, "metricsData");
        this.metricsData = metricsData;
    }

    @Override // com.dynatrace.agent.events.enrichment.AttributeSupplier
    public List supply() {
        List createListBuilder = CollectionsKt.createListBuilder();
        addDeviceMetrics(createListBuilder);
        addOsMetrics(createListBuilder);
        addAppMetrics(createListBuilder);
        addGeoLocationMetrics(createListBuilder);
        addNetworkType(createListBuilder);
        return CollectionsKt.build(createListBuilder);
    }

    private final void addDeviceMetrics(List list) {
        Integer validScreenDimensionOrNull$com_dynatrace_agent_release = validScreenDimensionOrNull$com_dynatrace_agent_release(this.metricsData.getDeviceScreenWidth());
        Integer validScreenDimensionOrNull$com_dynatrace_agent_release2 = validScreenDimensionOrNull$com_dynatrace_agent_release(this.metricsData.getDeviceScreenHeight());
        if (validScreenDimensionOrNull$com_dynatrace_agent_release2 != null && validScreenDimensionOrNull$com_dynatrace_agent_release != null) {
            AttributeSupplierKt.addAttribute(list, "device.screen.width", validScreenDimensionOrNull$com_dynatrace_agent_release);
            AttributeSupplierKt.addAttribute(list, "device.screen.height", validScreenDimensionOrNull$com_dynatrace_agent_release2);
        }
        String deviceManufacturer = this.metricsData.getDeviceManufacturer();
        if (deviceManufacturer == null) {
            deviceManufacturer = "unknown";
        }
        AttributeSupplierKt.addAttribute(list, "device.manufacturer", deviceManufacturer);
        String deviceModelIdentifier = this.metricsData.getDeviceModelIdentifier();
        AttributeSupplierKt.addAttribute(list, "device.model.identifier", deviceModelIdentifier != null ? deviceModelIdentifier : "unknown");
        AttributeSupplierKt.addAttribute(list, "device.is_rooted", Boolean.valueOf(this.metricsData.getDeviceIsRooted()));
        AttributeSupplierKt.addAttributeIfValueNotNull(list, "device.orientation", toDeviceOrientation$com_dynatrace_agent_release(this.metricsData.getDeviceOrientation()));
        AttributeSupplierKt.addAttributeIfValueNotNull(list, "device.battery.level", validBatteryLevelOrNull$com_dynatrace_agent_release(Integer.valueOf(this.metricsData.getDeviceBatteryLevel())));
    }

    private final void addOsMetrics(List list) {
        AttributeSupplierKt.addAttribute(list, "os.name", this.metricsData.getOsName());
        String osVersion = this.metricsData.getOsVersion();
        if (osVersion == null) {
            osVersion = "unknown";
        }
        AttributeSupplierKt.addAttribute(list, "os.version", osVersion);
    }

    private final void addAppMetrics(List list) {
        AppVersion appVersion = this.metricsData.getAppVersion();
        if (appVersion != null) {
            AttributeSupplierKt.addAttribute(list, "app.version", String.valueOf(appVersion.getVersionCode()));
            AttributeSupplierKt.addAttribute(list, "app.short_version", appVersion.getVersionName());
        }
        AttributeSupplierKt.addAttribute(list, "app.bundle", this.metricsData.getBundle());
    }

    private final void addGeoLocationMetrics(List list) {
        Double locationLatitude = this.metricsData.getLocationLatitude();
        Double locationLongitude = this.metricsData.getLocationLongitude();
        if (locationLatitude == null || locationLongitude == null) {
            return;
        }
        BigDecimal bigDecimal = new BigDecimal(locationLatitude.doubleValue());
        RoundingMode roundingMode = RoundingMode.HALF_UP;
        AttributeSupplierKt.addAttribute(list, "geo.location.latitude", Double.valueOf(bigDecimal.setScale(2, roundingMode).doubleValue()));
        AttributeSupplierKt.addAttribute(list, "geo.location.longitude", Double.valueOf(new BigDecimal(locationLongitude.doubleValue()).setScale(2, roundingMode).doubleValue()));
    }

    private final void addNetworkType(List list) {
        AttributeSupplierKt.addAttribute(list, "network.connection.type", NetworkType.Companion.fromString(this.metricsData.getNetworkType()).toStringRepresentation());
    }
}
