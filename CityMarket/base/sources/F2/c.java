package F2;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.os.Build;
import android.util.DisplayMetrics;
import com.huawei.hms.android.SystemUtils;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Locale;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;
import p174kotlin.Metadata;
import p174kotlin.Pair;
import p174kotlin.collections.I;
import p174kotlin.collections.q;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p183l7.h;

/* JADX INFO: compiled from: DeviceInfo.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0003\b\u0097\b\u0018\u0000 @2\u00020\u0001:\u0001@B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0014\u00101\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u000102H\u0012J\t\u00103\u001a\u00020\u0003HÂ\u0003J\t\u00104\u001a\u00020\u0005HÂ\u0003J\t\u00105\u001a\u00020\u0007HÂ\u0003J\t\u00106\u001a\u00020\tHÂ\u0003J\t\u00107\u001a\u00020\u000bHÆ\u0003J\t\u00108\u001a\u00020\rHÆ\u0003J\t\u00109\u001a\u00020\rHÆ\u0003JO\u0010:\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\rHÆ\u0001J\u0013\u0010;\u001a\u00020\r2\b\u0010<\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010=\u001a\u00020>HÖ\u0001J\t\u0010?\u001a\u00020\u0015HÖ\u0001R\u000e\u0010\u0002\u001a\u00020\u0003X\u0092\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0092\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0092\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0092\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\u00020\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\f\u001a\u00020\rX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u0013R\u0014\u0010\u000e\u001a\u00020\rX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u0013R\u0014\u0010\u0014\u001a\u00020\u0015X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0018\u001a\u00020\u00158VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u0017R\u0014\u0010\u001a\u001a\u00020\u0015X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0017R\u0014\u0010\u001c\u001a\u00020\u0015X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0017R\u0014\u0010\u001e\u001a\u00020\u0015X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0017R\u0014\u0010 \u001a\u00020\u0015X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0017R\u0014\u0010\"\u001a\u00020\u0015X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0017R\u0014\u0010$\u001a\u00020%X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0014\u0010(\u001a\u00020\rX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u0013R\u001a\u0010)\u001a\u00020\u0015X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010\u0017\"\u0004\b+\u0010,R\u0016\u0010-\u001a\u0004\u0018\u00010\u00158VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b.\u0010\u0017R\u0014\u0010/\u001a\u00020\u00158VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b0\u0010\u0017¨\u0006A"}, d2 = {"Lcom/emarsys/core/device/DeviceInfo;", "", "context", "Landroid/content/Context;", "clientIdProvider", "Lcom/emarsys/core/provider/clientid/ClientIdProvider;", "versionProvider", "Lcom/emarsys/core/provider/version/VersionProvider;", "languageProvider", "Lcom/emarsys/core/device/LanguageProvider;", "notificationSettings", "Lcom/emarsys/core/api/notification/NotificationSettings;", "isAutomaticPushSendingEnabled", "", "isGooglePlayAvailable", "<init>", "(Landroid/content/Context;Lcom/emarsys/core/provider/clientid/ClientIdProvider;Lcom/emarsys/core/provider/version/VersionProvider;Lcom/emarsys/core/device/LanguageProvider;Lcom/emarsys/core/api/notification/NotificationSettings;ZZ)V", "getNotificationSettings", "()Lcom/emarsys/core/api/notification/NotificationSettings;", "()Z", "clientId", "", "getClientId", "()Ljava/lang/String;", "platform", "getPlatform", "language", "getLanguage", "timezone", "getTimezone", "manufacturer", "getManufacturer", "model", "getModel", "osVersion", "getOsVersion", "displayMetrics", "Landroid/util/DisplayMetrics;", "getDisplayMetrics", "()Landroid/util/DisplayMetrics;", "isDebugMode", "sdkVersion", "getSdkVersion", "setSdkVersion", "(Ljava/lang/String;)V", "applicationVersion", "getApplicationVersion", "deviceInfoPayload", "getDeviceInfoPayload", "parseChannelSettings", "Lkotlin/Pair;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "hashCode", "", "toString", "Companion", "core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public /* data */ class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final Context f1971a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final O2.a f1972b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final S2.a f1973c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final e f1974d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final p288s2.b f1975e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f1976f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f1977g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    public final String f1978h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NotNull
    public final String f1979i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NotNull
    public final String f1980j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NotNull
    public final String f1981k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @NotNull
    public final String f1982l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @NotNull
    public final String f1983m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @NotNull
    public final DisplayMetrics f1984n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final boolean f1985o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NotNull
    public final String f1986p;

    /* JADX INFO: compiled from: DeviceInfo.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/emarsys/core/device/DeviceInfo$Companion;", "", "<init>", "()V", "UNKNOWN_VERSION_NAME", "", "core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        new a(null);
    }

    public c(@NotNull Context context, @NotNull O2.a clientIdProvider, @NotNull S2.a versionProvider, @NotNull e languageProvider, @NotNull p288s2.b notificationSettings, boolean z10, boolean z11) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(clientIdProvider, "clientIdProvider");
        Intrinsics.checkNotNullParameter(versionProvider, "versionProvider");
        Intrinsics.checkNotNullParameter(languageProvider, "languageProvider");
        Intrinsics.checkNotNullParameter(notificationSettings, "notificationSettings");
        this.f1971a = context;
        this.f1972b = clientIdProvider;
        this.f1973c = versionProvider;
        this.f1974d = languageProvider;
        this.f1975e = notificationSettings;
        this.f1976f = z10;
        this.f1977g = z11;
        this.f1978h = clientIdProvider.a();
        Locale locale = Locale.getDefault();
        languageProvider.getClass();
        p051d3.b.b(locale, "Locale must not be null!");
        String languageTag = locale.toLanguageTag();
        Intrinsics.checkNotNullExpressionValue(languageTag, "provideLanguage(...)");
        this.f1979i = languageTag;
        String str = new SimpleDateFormat("Z", Locale.ENGLISH).format(Calendar.getInstance().getTime());
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        this.f1980j = str;
        String MANUFACTURER = Build.MANUFACTURER;
        Intrinsics.checkNotNullExpressionValue(MANUFACTURER, "MANUFACTURER");
        this.f1981k = MANUFACTURER;
        String MODEL = Build.MODEL;
        Intrinsics.checkNotNullExpressionValue(MODEL, "MODEL");
        this.f1982l = MODEL;
        String RELEASE = Build.VERSION.RELEASE;
        Intrinsics.checkNotNullExpressionValue(RELEASE, "RELEASE");
        this.f1983m = RELEASE;
        DisplayMetrics displayMetrics = Resources.getSystem().getDisplayMetrics();
        Intrinsics.checkNotNullExpressionValue(displayMetrics, "getDisplayMetrics(...)");
        this.f1984n = displayMetrics;
        this.f1985o = (context.getApplicationInfo().flags & 2) != 0;
        versionProvider.getClass();
        Intrinsics.checkNotNullExpressionValue("3.11.1", "provideSdkVersion(...)");
        this.f1986p = "3.11.1";
    }

    @Nullable
    public final String a() {
        String str;
        Context context = this.f1971a;
        try {
            str = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
        } catch (PackageManager.NameNotFoundException unused) {
            str = null;
        }
        return str == null ? SystemUtils.UNKNOWN : str;
    }

    @NotNull
    public final String b() {
        p051d3.a.f26437a.getClass();
        p288s2.b bVar = this.f1975e;
        ArrayList<p288s2.a> arrayListA = bVar.a();
        ArrayList arrayList = new ArrayList(q.m(arrayListA, 10));
        for (p288s2.a aVar : arrayListA) {
            arrayList.add(new JSONObject(I.h(new Pair("channelId", aVar.f35753a), new Pair("importance", Integer.valueOf(aVar.f35754b)), new Pair("isCanBypassDnd", Boolean.valueOf(aVar.f35755c)), new Pair("isCanShowBadge", Boolean.valueOf(aVar.f35756d)), new Pair("isShouldVibrate", Boolean.valueOf(aVar.f35757e)))));
        }
        Pair pair = new Pair("notificationSettings", I.h(new Pair("channelSettings", arrayList), new Pair("importance", Integer.valueOf(bVar.b())), new Pair("areNotificationsEnabled", Boolean.valueOf(bVar.c()))));
        Pair pair2 = new Pair("hwid", this.f1978h);
        Pair pair3 = new Pair("platform", this.f1977g ? "android" : "android-huawei");
        Pair pair4 = new Pair("language", this.f1979i);
        Pair pair5 = new Pair("timezone", this.f1980j);
        Pair pair6 = new Pair("manufacturer", this.f1981k);
        Pair pair7 = new Pair("model", this.f1982l);
        Pair pair8 = new Pair("osVersion", this.f1983m);
        DisplayMetrics displayMetrics = this.f1984n;
        String string = new JSONObject(I.h(pair, pair2, pair3, pair4, pair5, pair6, pair7, pair8, new Pair("displayMetrics", displayMetrics.widthPixels + "x" + displayMetrics.heightPixels), new Pair("sdkVersion", this.f1986p), new Pair("appVersion", a()))).toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public final boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof c)) {
            return false;
        }
        c cVar = (c) other;
        return Intrinsics.a(this.f1971a, cVar.f1971a) && Intrinsics.a(this.f1972b, cVar.f1972b) && Intrinsics.a(this.f1973c, cVar.f1973c) && Intrinsics.a(this.f1974d, cVar.f1974d) && Intrinsics.a(this.f1975e, cVar.f1975e) && this.f1976f == cVar.f1976f && this.f1977g == cVar.f1977g;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f1977g) + h.f((this.f1975e.hashCode() + ((this.f1974d.hashCode() + ((this.f1973c.hashCode() + ((this.f1972b.hashCode() + (this.f1971a.hashCode() * 31)) * 31)) * 31)) * 31)) * 31, 31, this.f1976f);
    }

    @NotNull
    public final String toString() {
        return "DeviceInfo(context=" + this.f1971a + ", clientIdProvider=" + this.f1972b + ", versionProvider=" + this.f1973c + ", languageProvider=" + this.f1974d + ", notificationSettings=" + this.f1975e + ", isAutomaticPushSendingEnabled=" + this.f1976f + ", isGooglePlayAvailable=" + this.f1977g + ")";
    }
}
