package com.dynatrace.android.agent;

import androidx.recyclerview.widget.ItemTouchHelper;
import com.dynatrace.agent.common.InstrumentationFlavor;
import com.dynatrace.agent.metrics.AppVersion;
import com.dynatrace.android.agent.comm.MonitoringDataPacket;
import com.dynatrace.android.agent.conf.PrivacyRules;
import com.dynatrace.android.agent.conf.UserPrivacyOptions;
import com.dynatrace.android.agent.crash.CrashCatcher;
import com.dynatrace.android.agent.data.Session;
import com.dynatrace.android.agent.metrics.AndroidMetrics;
import com.dynatrace.android.agent.metrics.ConnectionType;
import com.dynatrace.android.agent.util.Utility;
import com.dynatrace.android.lifecycle.activitytracking.metrics.ScreenMetrics;
import java.util.Iterator;
import java.util.Locale;

/* loaded from: classes.dex */
public class BasicSegment {
    private static final String TAG = Global.LOG_PREFIX + "BasicSegment";
    private final InstrumentationFlavor instrumentationFlavor;
    protected AndroidMetrics metrics = AndroidMetrics.getInstance();

    /* JADX INFO: Access modifiers changed from: protected */
    public BasicSegment(InstrumentationFlavor instrumentationFlavor) {
        this.instrumentationFlavor = instrumentationFlavor;
    }

    public static boolean addNewVisitorInfoToDataChunk(MonitoringDataPacket monitoringDataPacket) {
        Iterator it = monitoringDataPacket.events.iterator();
        while (it.hasNext()) {
            if (((String) it.next()).contains("&pa=0")) {
                monitoringDataPacket.basicData += "&nu=1";
                return true;
            }
        }
        return false;
    }

    public void update(boolean z) {
        if (z) {
            this.metrics.updateBasicMetrics();
        }
        if (this.metrics.getCommonMetricsAge() <= 6000) {
            return;
        }
        this.metrics.updateCommonMetrics();
    }

    public StringBuilder createEventData(Session session) {
        String str;
        StringBuilder sb = new StringBuilder();
        ScreenMetrics screenMetrics = this.metrics.getScreenMetrics();
        sb.append("vv=");
        sb.append("3");
        sb.append("&va=");
        sb.append(Version.getFullVersion());
        sb.append("&ap=");
        sb.append(AdkSettings.appIdEncoded);
        sb.append("&an=");
        sb.append(Utility.urlEncode(AdkSettings.applName));
        sb.append("&ai=");
        sb.append(Utility.urlEncode(AdkSettings.applIdentifier));
        AppVersion appVersion = this.metrics.getAppVersion();
        if (appVersion == null) {
            sb.append("&vb=");
            sb.append(0);
        } else {
            sb.append("&vb=");
            sb.append(appVersion.getVersionCode());
            if (appVersion.getVersionName() != null) {
                String truncateString = Utility.truncateString(appVersion.getVersionName(), 50);
                sb.append("&vn=");
                sb.append(Utility.urlEncode(truncateString));
            }
        }
        sb.append("&vi=");
        sb.append(session.visitorId);
        sb.append("&sn=");
        sb.append(session.sessionId);
        sb.append("&ss=");
        sb.append(session.sequenceNumber);
        sb.append("&rm=");
        sb.append(this.metrics.deviceMemorySize.intValue());
        sb.append("&cp=");
        sb.append(Utility.urlEncode(this.metrics.cpuInformation));
        sb.append("&os=");
        sb.append(Utility.urlEncode(this.metrics.operatingSystem));
        sb.append("&mf=");
        String str2 = this.metrics.manufacturer;
        if (str2 == null) {
            str2 = "unknown";
        }
        sb.append(Utility.urlEncode(Utility.truncateString(str2, ItemTouchHelper.Callback.DEFAULT_SWIPE_ANIMATION_DURATION)));
        sb.append("&md=");
        sb.append(Utility.urlEncode(this.metrics.modelId));
        sb.append("&rj=");
        sb.append(this.metrics.deviceRooted ? "r" : "g");
        sb.append("&ul=");
        sb.append(this.metrics.userLang);
        if (screenMetrics != null) {
            if (screenMetrics.getScreenWidth() > screenMetrics.getScreenHeight()) {
                sb.append("&sw=");
                sb.append(screenMetrics.getScreenHeight());
                sb.append("&sh=");
                sb.append(screenMetrics.getScreenWidth());
            } else {
                sb.append("&sw=");
                sb.append(screenMetrics.getScreenWidth());
                sb.append("&sh=");
                sb.append(screenMetrics.getScreenHeight());
            }
            sb.append("&sd=");
            sb.append(screenMetrics.getScreenDensityDpi());
        }
        sb.append("&pt=");
        sb.append("0");
        int i = this.metrics.deviceOrientation;
        if (i == 2) {
            str = "l";
        } else {
            str = i == 1 ? "p" : null;
        }
        if (str != null) {
            sb.append("&so=");
            sb.append(str);
        }
        if (this.metrics.batteryLevel >= 0) {
            sb.append("&bl=");
            sb.append(this.metrics.batteryLevel);
        }
        if (this.metrics.deviceMemoryFree != null) {
            sb.append("&fm=");
            sb.append(this.metrics.deviceMemoryFree.intValue());
        }
        if (this.metrics.deviceCarrier != null) {
            sb.append("&cr=");
            sb.append(Utility.urlEncode(this.metrics.deviceCarrier));
        }
        if (this.metrics.connectionType != ConnectionType.OTHER) {
            sb.append("&ct=");
            sb.append(this.metrics.connectionType.getProtocolValue());
            String str3 = this.metrics.networkProtocol;
            if (str3 != null && str3.length() > 0) {
                sb.append("&np=");
                sb.append(Utility.urlEncode(this.metrics.networkProtocol));
            }
        }
        PrivacyRules privacyRules = session.getPrivacyRules();
        if (this.metrics.mockDeviceLocation != null && privacyRules.allowLocationReporting()) {
            String format = String.format(Locale.US, "%3.3fx%3.3f", Double.valueOf(this.metrics.mockDeviceLocation.getLatitude()), Double.valueOf(this.metrics.mockDeviceLocation.getLongitude()));
            sb.append("&lx=");
            sb.append(Utility.urlEncode(format));
        }
        sb.append("&tt=");
        sb.append("maandroid");
        sb.append("&dl=");
        sb.append(privacyRules.getPrivacySettings().getDataCollectionLevel().ordinal());
        sb.append("&cl=");
        sb.append(determineCrashReportingLevel(privacyRules.getPrivacySettings()));
        sb.append("&fv=");
        sb.append(this.instrumentationFlavor.getProtocolValue());
        return sb;
    }

    private String determineCrashReportingLevel(UserPrivacyOptions userPrivacyOptions) {
        if (CrashCatcher.registered) {
            return userPrivacyOptions.isCrashReportingOptedIn() ? "2" : "1";
        }
        return "0";
    }

    /* loaded from: classes.dex */
    public static class UpdatableDataGenerator {
        public String generateUpdatableData(long j, int i, String str) {
            StringBuilder sb = new StringBuilder();
            sb.append("&tv=");
            sb.append(j);
            sb.append("&tx=");
            sb.append("__tsNow__");
            sb.append("&mp=");
            if (i < 0) {
                i = 1;
            }
            sb.append(i);
            if (str != null) {
                sb.append("&sr=");
                sb.append(str);
            }
            return sb.toString();
        }
    }
}
