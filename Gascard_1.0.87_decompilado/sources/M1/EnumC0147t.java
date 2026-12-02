package M1;

import android.R;
import com.google.android.libraries.barhopper.RecognitionOptions;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: M1.t, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public enum EnumC0147t {
    Unknown(-1),
    Core(0),
    AppEvents(65536),
    CodelessEvents(65792),
    CloudBridge(67584),
    RestrictiveDataFiltering(66048),
    AAM(66304),
    PrivacyProtection(66560),
    SuggestedEvents(66561),
    IntelligentIntegrity(66562),
    ModelRequest(66563),
    ProtectedMode(66564),
    MACARuleMatching(66565),
    BlocklistEvents(66566),
    FilterRedactedEvents(66567),
    FilterSensitiveParams(66568),
    StdParamEnforcement(R.attr.trimPathEnd),
    BannedParamFiltering(R.attr.trimPathOffset),
    EventDeactivation(66816),
    OnDeviceEventProcessing(67072),
    OnDevicePostInstallEventProcessing(67073),
    IapLogging(67328),
    IapLoggingLib2(67329),
    IapLoggingLib5To7(67330),
    AndroidManualImplicitPurchaseDedupe(67331),
    AndroidManualImplicitSubsDedupe(67332),
    AndroidIAPSubscriptionAutoLogging(67333),
    Instrument(131072),
    CrashReport(131328),
    CrashShield(131329),
    ThreadCheck(131330),
    ErrorReport(131584),
    AnrReport(131840),
    Monitoring(196608),
    ServiceUpdateCompliance(196864),
    Megatron(262144),
    Elora(327680),
    GPSARATriggers(393216),
    GPSPACAProcessing(458752),
    GPSTopicsObservation(524288),
    Login(16777216),
    ChromeCustomTabsPrefetching(R.attr.theme),
    IgnoreAppSwitchToLoggedOut(R.id.background),
    BypassAppSwitch(R.style.Animation),
    Share(33554432);

    public static final r Companion = new Object();
    private final int code;

    EnumC0147t(int i6) {
        this.code = i6;
    }

    public final EnumC0147t b() {
        int i6 = this.code;
        if ((i6 & 255) > 0) {
            Companion.getClass();
            return r.a(i6 & (-256));
        }
        if ((65280 & i6) > 0) {
            Companion.getClass();
            return r.a(i6 & (-65536));
        }
        if ((16711680 & i6) > 0) {
            Companion.getClass();
            return r.a(i6 & (-16777216));
        }
        Companion.getClass();
        return r.a(0);
    }

    @Override // java.lang.Enum
    public final String toString() {
        switch (AbstractC0146s.f2090a[ordinal()]) {
            case 1:
                return "CoreKit";
            case 2:
                return "AppEvents";
            case 3:
                return "CodelessEvents";
            case 4:
                return "RestrictiveDataFiltering";
            case 5:
                return "Instrument";
            case u0.j.STRING_SET_FIELD_NUMBER /* 6 */:
                return "CrashReport";
            case u0.j.DOUBLE_FIELD_NUMBER /* 7 */:
                return "CrashShield";
            case 8:
                return "ThreadCheck";
            case 9:
                return "ErrorReport";
            case 10:
                return "AnrReport";
            case 11:
                return "AAM";
            case 12:
                return "AppEventsCloudbridge";
            case 13:
                return "PrivacyProtection";
            case 14:
                return "SuggestedEvents";
            case 15:
                return "IntelligentIntegrity";
            case RecognitionOptions.DATA_MATRIX /* 16 */:
                return "StdParamEnforcement";
            case 17:
                return "ProtectedMode";
            case 18:
                return "BannedParamFiltering";
            case 19:
                return "MACARuleMatching";
            case 20:
                return "BlocklistEvents";
            case 21:
                return "FilterRedactedEvents";
            case 22:
                return "FilterSensitiveParams";
            case 23:
                return "ModelRequest";
            case 24:
                return "EventDeactivation";
            case 25:
                return "OnDeviceEventProcessing";
            case 26:
                return "OnDevicePostInstallEventProcessing";
            case 27:
                return "IAPLogging";
            case 28:
                return "IAPLoggingLib2";
            case 29:
                return "IAPLoggingLib5To7";
            case 30:
                return "AndroidManualImplicitPurchaseDedupe";
            case 31:
                return "AndroidManualImplicitSubsDedupe";
            case RecognitionOptions.EAN_13 /* 32 */:
                return "AndroidIAPSubscriptionAutoLogging";
            case 33:
                return "Monitoring";
            case 34:
                return "Megatron";
            case 35:
                return "Elora";
            case 36:
                return "GPSARATriggers";
            case 37:
                return "GPSPACAProcessing";
            case 38:
                return "GPSTopicsObservation";
            case 39:
                return "ServiceUpdateCompliance";
            case 40:
                return "LoginKit";
            case 41:
                return "ChromeCustomTabsPrefetching";
            case 42:
                return "IgnoreAppSwitchToLoggedOut";
            case 43:
                return "BypassAppSwitch";
            case 44:
                return "ShareKit";
            default:
                return "unknown";
        }
    }
}
