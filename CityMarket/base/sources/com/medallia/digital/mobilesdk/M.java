package com.medallia.digital.mobilesdk;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'PropertyId' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByField(EnumVisitor.java:399)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByWrappedInsn(EnumVisitor.java:364)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:349)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInvoke(EnumVisitor.java:315)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:288)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:153)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes3.dex */
final class M {
    private static final /* synthetic */ M[] $VALUES;
    public static final M AccountId;
    public static final M AppRatingLastAcceptedTimestamp;
    public static final M AppRatingLastDeclineTimestamp;
    public static final M AppRatingLastTriggerTimestamp;
    public static final M CSAT;
    public static final M IsOCQRulesValid;
    public static final M IsOCQUserSet;
    public static final M IsSessionSampledEvents;
    public static final M LocalNotificationsEnabled;
    public static final M NPS;
    public static final M PromptDisplayed;
    public static final M PropertyId;
    public static final M SDKFramework;
    public static final M SdkVersion;
    public static final M SessionCalculatedPercentage;
    public static final M SessionId;
    public static final M SessionNumber;
    public static final M SessionPercentageSampledEvents;
    public static final M TimeInCurrentForeground;
    public static final M Timezone;
    public static final M UserEmail;
    public static final M UserId;
    public static final M UserName;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private final int f23951id;
    private final Lifetime lifetime;
    private final String name;
    public static final M Unknown = new M("Unknown", 0, "", -1, null);
    public static final M AppId = new M("AppId", 1, "AppId", 0, U.a.f24369p.getLifetime());
    public static final M AppName = new M("AppName", 2, "AppName", 1, U.a.f24368o.getLifetime());
    public static final M AppVersion = new M("AppVersion", 3, "AppVersion", 2, U.a.f24370q.getLifetime());
    public static final M CustomParameters = new M("CustomParameters", 4, "CustomParameters", 4, U.a.f24335E.getLifetime());
    public static final M DeviceFreeMemoryCollector = new M("DeviceFreeMemoryCollector", 5, "DeviceFreeMemory", 6, U.a.f24354a.getLifetime());
    public static final M DeviceId = new M("DeviceId", 6, "DeviceId", 7, U.a.f24367n.getLifetime());
    public static final M DeviceModel = new M("DeviceModel", 7, "DeviceModel", 8, U.a.f24355b.getLifetime());
    public static final M DeviceResolution = new M("DeviceResolution", 8, "DeviceResolution", 9, U.a.f24356c.getLifetime());
    public static final M DeviceUsedMemory = new M("DeviceUsedMemory", 9, "DeviceUsedMemory", 11, U.a.f24357d.getLifetime());
    public static final M DeviceVendor = new M("DeviceVendor", 10, "DeviceVendor", 12, U.a.f24358e.getLifetime());
    public static final M InvitationDisplayed = new M("InvitationDisplayed", 11, "InvitationDisplayed", 15, U.a.f24336F.getLifetime());
    public static final M InterceptEnabled = new M("InterceptEnabled", 12, "InterceptEnabled", 16, U.a.f24339I.getLifetime());
    public static final M InterceptDisabled = new M("InterceptDisabled", 13, "InterceptDisabled", 17, U.a.f24340J.getLifetime());
    public static final M IP = new M("IP", 14, "IP", 18, U.a.f24365l.getLifetime());
    public static final M Language = new M("Language", 15, "Language", 19, U.a.f24363j.getLifetime());
    public static final M LastDeclineTimestamp = new M("LastDeclineTimestamp", 16, "LastDeclineTimestamp", 20, U.a.f24379z.getLifetime());
    public static final M LastSubmitTimestamp = new M("LastSubmitTimestamp", 17, "LastSubmitTimestamp", 21, U.a.f24331A.getLifetime());
    public static final M TimeInBackground = new M("TimeInBackground", 18, "TimeInBackground", 22, U.a.f24337G.getLifetime());
    public static final M TimeInForeground = new M("TimeInForeground", 19, "TimeInForeground", 23, U.a.f24338H.getLifetime());
    public static final M NetworkCarrier = new M("NetworkCarrier", 20, "NetworkCarrier", 24, U.a.f24362i.getLifetime());
    public static final M NetworkProvider = new M("NetworkProvider", 21, "NetworkProvider", 25, U.a.f24361h.getLifetime());
    public static final M NetworkSpeed = new M("NetworkSpeed", 22, "NetworkSpeed", 26, U.a.f24366m.getLifetime());
    public static final M NetworkType = new M("NetworkType", 23, "NetworkType", 27, U.a.f24375v.getLifetime());
    public static final M Orientation = new M("Orientation", 24, "Orientation", 28, U.a.f24378y.getLifetime());
    public static final M OsName = new M("OsName", 25, "OsName", 29, U.a.f24359f.getLifetime());
    public static final M OsVersion = new M("OsVersion", 26, "OsVersion", 30, U.a.f24360g.getLifetime());

    private static /* synthetic */ M[] $values() {
        return new M[]{Unknown, AppId, AppName, AppVersion, CustomParameters, DeviceFreeMemoryCollector, DeviceId, DeviceModel, DeviceResolution, DeviceUsedMemory, DeviceVendor, InvitationDisplayed, InterceptEnabled, InterceptDisabled, IP, Language, LastDeclineTimestamp, LastSubmitTimestamp, TimeInBackground, TimeInForeground, NetworkCarrier, NetworkProvider, NetworkSpeed, NetworkType, Orientation, OsName, OsVersion, PropertyId, AccountId, SdkVersion, SessionCalculatedPercentage, SessionNumber, SessionId, Timezone, UserEmail, UserId, UserName, NPS, CSAT, AppRatingLastDeclineTimestamp, PromptDisplayed, AppRatingLastAcceptedTimestamp, SDKFramework, AppRatingLastTriggerTimestamp, IsOCQUserSet, IsOCQRulesValid, LocalNotificationsEnabled, TimeInCurrentForeground, IsSessionSampledEvents, SessionPercentageSampledEvents};
    }

    static {
        CollectorContract collectorContract = U.a.f24376w;
        PropertyId = new M("PropertyId", 27, "PropertyId", 32, collectorContract.getLifetime());
        AccountId = new M("AccountId", 28, "AccountId", 55, collectorContract.getLifetime());
        SdkVersion = new M("SdkVersion", 29, "SdkVersion", 33, U.a.f24371r.getLifetime());
        SessionCalculatedPercentage = new M("SessionCalculatedPercentage", 30, "SessionCalculatedPercentage", 34, U.a.f24372s.getLifetime());
        SessionNumber = new M("SessionNumber", 31, "SessionNumber", 35, U.a.f24373t.getLifetime());
        SessionId = new M("SessionId", 32, "SessionId", 36, U.a.f24374u.getLifetime());
        Timezone = new M("Timezone", 33, "Timezone", 37, U.a.f24364k.getLifetime());
        UserEmail = new M("UserEmail", 34, "UserEmail", 38, U.a.f24333C.getLifetime());
        UserId = new M("UserId", 35, "UserId", 39, U.a.f24332B.getLifetime());
        UserName = new M("UserName", 36, "UserName", 40, U.a.f24334D.getLifetime());
        NPS = new M("NPS", 37, "NPS", 41, U.a.f24341K.getLifetime());
        CSAT = new M("CSAT", 38, "CSAT", 42, U.a.f24342L.getLifetime());
        AppRatingLastDeclineTimestamp = new M("AppRatingLastDeclineTimestamp", 39, "AppRatingLastDeclineTimestamp", 43, U.a.f24343M.getLifetime());
        PromptDisplayed = new M("PromptDisplayed", 40, "PromptDisplayed", 44, U.a.f24344N.getLifetime());
        AppRatingLastAcceptedTimestamp = new M("AppRatingLastAcceptedTimestamp", 41, "AppRatingLastAcceptedTimestamp", 45, U.a.f24345O.getLifetime());
        SDKFramework = new M("SDKFramework", 42, "SDKFrameworkCollector", 47, U.a.f24346P.getLifetime());
        AppRatingLastTriggerTimestamp = new M("AppRatingLastTriggerTimestamp", 43, "AppRatingLastTriggerTimestamp", 48, U.a.f24347Q.getLifetime());
        IsOCQUserSet = new M("IsOCQUserSet", 44, "IsOCQUserSet", 49, U.a.f24350T.getLifetime());
        IsOCQRulesValid = new M("IsOCQRulesValid", 45, "IsOCQRulesValid", 50, U.a.f24351U.getLifetime());
        LocalNotificationsEnabled = new M("LocalNotificationsEnabled", 46, "LocalNotificationsEnabled", 53, U.a.f24348R.getLifetime());
        TimeInCurrentForeground = new M("TimeInCurrentForeground", 47, "TimeInCurrentForeground", 54, U.a.f24349S.getLifetime());
        IsSessionSampledEvents = new M("IsSessionSampledEvents", 48, "IsSessionSampledEvents", 51, U.a.f24352V.getLifetime());
        SessionPercentageSampledEvents = new M("SessionPercentageSampledEvents", 49, "SessionPercentageSampledEvents", 52, U.a.f24353W.getLifetime());
        $VALUES = $values();
    }

    private M(String str, int i10, String str2, int i11, Lifetime lifetime) {
        super(str, i10);
        this.name = str2;
        this.f23951id = i11;
        this.lifetime = lifetime;
    }

    public static M valueOf(String str) {
        return (M) Enum.valueOf(M.class, str);
    }

    public static M[] values() {
        return (M[]) $VALUES.clone();
    }

    public int getId() {
        return this.f23951id;
    }

    public Lifetime getLifetime() {
        return this.lifetime;
    }

    public String getName() {
        return this.name;
    }
}
