package nl.raphael.settings;

import com.facebook.share.internal.ShareConstants;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.twilio.voice.EventGroupType;

/* loaded from: classes2.dex */
public enum AndroidSettings {
    Accessibility("accessibility", "android.settings.ACCESSIBILITY_SETTINGS"),
    Account("account", "android.settings.ADD_ACCOUNT_SETTINGS"),
    AirplaneMode("airplane_mode", "android.settings.AIRPLANE_MODE_SETTINGS"),
    Apn("apn", "android.settings.APN_SETTINGS"),
    ApplicationDetails("application_details", "android.settings.APPLICATION_DETAILS_SETTINGS"),
    ApplicationDevelopment("application_development", "android.settings.APPLICATION_DEVELOPMENT_SETTINGS"),
    Application("application", "android.settings.APPLICATION_SETTINGS"),
    AppNotification("app_notification", "android.settings.APP_NOTIFICATION_SETTINGS"),
    BatteryOptimization("battery_optimization", "android.settings.IGNORE_BATTERY_OPTIMIZATION_SETTINGS"),
    Bluetooth("bluetooth", "android.settings.BLUETOOTH_SETTINGS"),
    Captioning("captioning", "android.settings.CAPTIONING_SETTINGS"),
    Cast("cast", "android.settings.CAST_SETTINGS"),
    DataRoaming("data_roaming", "android.settings.DATA_ROAMING_SETTINGS"),
    Date("date", "android.settings.DATE_SETTINGS"),
    Display("display", "android.settings.DISPLAY_SETTINGS"),
    Dream("dream", "android.settings.DREAM_SETTINGS"),
    Home("home", "android.settings.HOME_SETTINGS"),
    Keyboard("keyboard", "android.settings.INPUT_METHOD_SETTINGS"),
    KeyboardSubType("keyboard_subtype", "android.settings.INPUT_METHOD_SUBTYPE_SETTINGS"),
    Locale("locale", "android.settings.LOCALE_SETTINGS"),
    Location(FirebaseAnalytics.Param.LOCATION, "android.settings.LOCATION_SOURCE_SETTINGS"),
    ManageApplications("manage_applications", "android.settings.MANAGE_APPLICATIONS_SETTINGS"),
    ManageAllApplications("manage_all_applications", "android.settings.MANAGE_ALL_APPLICATIONS_SETTINGS"),
    MemoryCard("memory_card", "android.settings.MEMORY_CARD_SETTINGS"),
    Network("network", "android.settings.NETWORK_OPERATOR_SETTINGS"),
    NfcSharing("nfcsharing", "android.settings.NFCSHARING_SETTINGS"),
    NfcPayment("nfc_payment", "android.settings.NFC_PAYMENT_SETTINGS"),
    NfcSettings("nfc_settings", "android.settings.NFC_SETTINGS"),
    Print("print", "android.settings.ACTION_PRINT_SETTINGS"),
    Privacy(ShareConstants.WEB_DIALOG_PARAM_PRIVACY, "android.settings.PRIVACY_SETTINGS"),
    QuickLaunch("quick_launch", "android.settings.QUICK_LAUNCH_SETTINGS"),
    Search(FirebaseAnalytics.Event.SEARCH, "android.search.action.SEARCH_SETTINGS"),
    Security("security", "android.settings.SECURITY_SETTINGS"),
    Settings(EventGroupType.SETTINGS_GROUP, "android.settings.SETTINGS"),
    ShowRegulatoryInfo("show_regulatory_info", "android.settings.SHOW_REGULATORY_INFO"),
    Sound("sound", "android.settings.SOUND_SETTINGS"),
    Storage("storage", "android.settings.INTERNAL_STORAGE_SETTINGS"),
    Sync("sync", "android.settings.SYNC_SETTINGS"),
    Usage("usage", "android.settings.USAGE_ACCESS_SETTINGS"),
    UserDictionary("user_dictionary", "android.settings.USER_DICTIONARY_SETTINGS"),
    VoiceInput("voice_input", "android.settings.VOICE_INPUT_SETTINGS"),
    Wifi("wifi", "android.settings.WIFI_SETTINGS"),
    WifiIp("wifi_ip", "android.settings.WIFI_IP_SETTINGS"),
    Wireless("wireless", "android.settings.WIRELESS_SETTINGS");

    private final String setting;
    private final String value;

    AndroidSettings(String str, String str2) {
        this.value = str;
        this.setting = str2;
    }

    public static String getAction(String str) {
        for (AndroidSettings androidSettings : values()) {
            if (androidSettings.value.equals(str)) {
                return androidSettings.setting;
            }
        }
        return null;
    }
}
