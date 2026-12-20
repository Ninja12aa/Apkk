package T9;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.SystemClock;
import androidx.datastore.preferences.protobuf.C1443e;
import com.onesignal.debug.LogLevel;
import java.util.List;
import java.util.Map;
import kotlin.KotlinVersion;
import kotlin.SynchronizedLazyImpl;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONObject;
import p174kotlin.Metadata;
import p174kotlin.collections.EmptyList;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.jvm.internal.Lambda;
import p174kotlin.jvm.internal.v;

/* JADX INFO: compiled from: LoggerPlatformProvider.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001:\u0001\tB\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\n"}, d2 = {"LT9/o;", "LCa/k;", "LT9/p;", "config", "Lkotlin/Function0;", "Lz9/b;", "featureManagerProvider", "<init>", "(LT9/p;Lkotlin/jvm/functions/Function0;)V", "a", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class o implements Ca.k {

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final long f8000z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final Function0<p406z9.b> f8001a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final String f8002b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final String f8003c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public final Context f8004d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    public final Function0<Boolean> f8005e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final k f8006f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public final String f8007g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    public final String f8008h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NotNull
    public final String f8009i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NotNull
    public final String f8010j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NotNull
    public final String f8011k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @NotNull
    public final String f8012l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @NotNull
    public final String f8013m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @Nullable
    public final String f8014n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Nullable
    public final String f8015o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Nullable
    public final String f8016p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NotNull
    public final Map<String, String> f8017q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NotNull
    public final SynchronizedLazyImpl f8018r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @NotNull
    public final SynchronizedLazyImpl f8019s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @NotNull
    public final SynchronizedLazyImpl f8020t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @NotNull
    public final SynchronizedLazyImpl f8021u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final long f8022v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @NotNull
    public final SynchronizedLazyImpl f8023w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @NotNull
    public final SynchronizedLazyImpl f8024x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @NotNull
    public final String f8025y;

    /* JADX INFO: compiled from: LoggerPlatformProvider.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"LT9/o$a;", "", "<init>", "()V", "", "processStartUptimeMs", "J", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: compiled from: LoggerPlatformProvider.kt */
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 9, 0}, xi = 48)
    public static final class b extends Lambda implements Function0<String> {
        public b() {
            super(0);
        }

        /* JADX WARN: Code duplicated, block: B:5:0x000e  */
        @Override // p174kotlin.jvm.functions.Function0
        public final String invoke() {
            String string;
            k kVar = o.this.f8006f;
            kVar.getClass();
            try {
                JSONObject jSONObjectB = kVar.b();
                if (jSONObjectB == null) {
                    string = null;
                } else {
                    l lVar = new v() { // from class: T9.l
                        @Override // p174kotlin.jvm.internal.v, p174kotlin.reflect.l
                        @Nullable
                        public final Object get(@Nullable Object obj) {
                            return ((p311t9.a) obj).getAppId();
                        }
                    };
                    if (jSONObjectB.has(lVar.getF31306h())) {
                        string = jSONObjectB.getString(lVar.getF31306h());
                        if (string.length() == 0) {
                            string = null;
                        }
                    } else {
                        string = null;
                    }
                }
                return string == null ? kVar.c(jSONObjectB) : string;
            } catch (Exception e10) {
                S9.a.c("Trying resolve the app Id" + e10.getMessage(), null);
                return "00000000-0000-4000-a000-000000000000";
            }
        }
    }

    /* JADX INFO: compiled from: LoggerPlatformProvider.kt */
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 9, 0}, xi = 48)
    public static final class c extends Lambda implements Function0<String> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p f8027a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(p pVar) {
            super(0);
            this.f8027a = pVar;
        }

        @Override // p174kotlin.jvm.functions.Function0
        public final String invoke() {
            String str = this.f8027a.f8032a;
            S9.a.d("OneSignal: Crash logs stored at: " + str, null);
            return str;
        }
    }

    /* JADX INFO: compiled from: LoggerPlatformProvider.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    public static final class d extends Lambda implements Function0<Boolean> {
        public d() {
            super(0);
        }

        /* JADX WARN: Code duplicated, block: B:5:0x000f  */
        @Override // p174kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            JSONObject jSONObject;
            k kVar = o.this.f8006f;
            kVar.getClass();
            boolean z10 = false;
            try {
                JSONObject jSONObjectB = kVar.b();
                if (jSONObjectB == null) {
                    jSONObject = null;
                } else {
                    m mVar = m.f7998b;
                    if (jSONObjectB.has(mVar.getF31306h())) {
                        jSONObject = jSONObjectB.getJSONObject(mVar.getF31306h());
                    } else {
                        jSONObject = null;
                    }
                }
                if (jSONObject != null) {
                    LogLevel.Companion companion = LogLevel.INSTANCE;
                    String string = jSONObject.has("logLevel") ? jSONObject.getString("logLevel") : null;
                    companion.getClass();
                    LogLevel logLevelA = LogLevel.Companion.a(string);
                    if ((!jSONObject.has("isEnabled") || jSONObject.optBoolean("isEnabled", true)) && logLevelA != null && logLevelA != LogLevel.NONE) {
                        z10 = true;
                    }
                }
            } catch (Exception unused) {
            }
            return Boolean.valueOf(z10);
        }
    }

    /* JADX INFO: compiled from: LoggerPlatformProvider.kt */
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 9, 0}, xi = 48)
    public static final class e extends Lambda implements Function0<String> {
        public e() {
            super(0);
        }

        @Override // p174kotlin.jvm.functions.Function0
        public final String invoke() {
            k kVar = o.this.f8006f;
            kVar.getClass();
            try {
                SharedPreferences sharedPreferencesA = kVar.a();
                String string = sharedPreferencesA != null ? sharedPreferencesA.getString("MODEL_STORE_identity", null) : null;
                if (string == null || string.length() <= 0) {
                    return null;
                }
                JSONArray jSONArray = new JSONArray(string);
                if (jSONArray.length() <= 0) {
                    return null;
                }
                JSONObject jSONObject = jSONArray.getJSONObject(0);
                if (!jSONObject.has("onesignal_id")) {
                    return null;
                }
                String string2 = jSONObject.getString("onesignal_id");
                Intrinsics.c(string2);
                if (string2.length() <= 0) {
                    return null;
                }
                p041c9.d.f16542a.getClass();
                if (p041c9.d.b(string2)) {
                    return null;
                }
                return string2;
            } catch (Exception unused) {
                return null;
            }
        }
    }

    /* JADX INFO: compiled from: LoggerPlatformProvider.kt */
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 9, 0}, xi = 48)
    public static final class f extends Lambda implements Function0<String> {
        public f() {
            super(0);
        }

        @Override // p174kotlin.jvm.functions.Function0
        public final String invoke() {
            k kVar = o.this.f8006f;
            kVar.getClass();
            try {
                JSONObject jSONObjectB = kVar.b();
                n nVar = new v() { // from class: T9.n
                    @Override // p174kotlin.jvm.internal.v, p174kotlin.reflect.l
                    @Nullable
                    public final Object get(@Nullable Object obj) {
                        return ((p311t9.a) obj).getPushSubscriptionId();
                    }
                };
                if (jSONObjectB == null || !jSONObjectB.has(nVar.getF31306h())) {
                    return null;
                }
                String string = jSONObjectB.getString(nVar.getF31306h());
                Intrinsics.c(string);
                if (string.length() <= 0) {
                    return null;
                }
                p041c9.d.f16542a.getClass();
                if (p041c9.d.b(string)) {
                    return null;
                }
                return string;
            } catch (Exception unused) {
                return null;
            }
        }
    }

    /* JADX INFO: compiled from: LoggerPlatformProvider.kt */
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 9, 0}, xi = 48)
    public static final class g extends Lambda implements Function0<String> {
        public g() {
            super(0);
        }

        /* JADX WARN: Code duplicated, block: B:6:0x000e  */
        @Override // p174kotlin.jvm.functions.Function0
        public final String invoke() {
            LogLevel logLevelA;
            JSONObject jSONObject;
            try {
                k kVar = o.this.f8006f;
                kVar.getClass();
                try {
                    JSONObject jSONObjectB = kVar.b();
                    if (jSONObjectB == null) {
                        jSONObject = null;
                    } else {
                        m mVar = m.f7998b;
                        if (jSONObjectB.has(mVar.getF31306h())) {
                            jSONObject = jSONObjectB.getJSONObject(mVar.getF31306h());
                        } else {
                            jSONObject = null;
                        }
                    }
                    if (jSONObject != null) {
                        LogLevel.Companion companion = LogLevel.INSTANCE;
                        String string = jSONObject.has("logLevel") ? jSONObject.getString("logLevel") : null;
                        companion.getClass();
                        logLevelA = LogLevel.Companion.a(string);
                    } else {
                        logLevelA = null;
                    }
                } catch (Exception unused) {
                }
                if (logLevelA != null) {
                    return logLevelA.name();
                }
                return null;
            } catch (Exception unused2) {
                return null;
            }
        }
    }

    static {
        new a(null);
        f8000z = SystemClock.uptimeMillis();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public o(@NotNull p config, @NotNull Function0<? extends p406z9.b> featureManagerProvider) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(featureManagerProvider, "featureManagerProvider");
        this.f8001a = featureManagerProvider;
        this.f8002b = config.f8033b;
        this.f8003c = config.f8034c;
        Context context = config.f8035d;
        this.f8004d = context;
        this.f8005e = config.f8036e;
        this.f8006f = new k(context);
        this.f8007g = "android";
        p041c9.j.f16545a.getClass();
        this.f8008h = p041c9.j.a();
        String MANUFACTURER = Build.MANUFACTURER;
        Intrinsics.checkNotNullExpressionValue(MANUFACTURER, "MANUFACTURER");
        this.f8009i = MANUFACTURER;
        String MODEL = Build.MODEL;
        Intrinsics.checkNotNullExpressionValue(MODEL, "MODEL");
        this.f8010j = MODEL;
        this.f8011k = "Android";
        String RELEASE = Build.VERSION.RELEASE;
        Intrinsics.checkNotNullExpressionValue(RELEASE, "RELEASE");
        this.f8012l = RELEASE;
        String ID = Build.ID;
        Intrinsics.checkNotNullExpressionValue(ID, "ID");
        this.f8013m = ID;
        this.f8014n = p041c9.k.f16548a;
        this.f8015o = p041c9.k.f16549b;
        this.f8016p = KotlinVersion.f10343f.toString();
        this.f8017q = C1443e.r("android_api_level", String.valueOf(Build.VERSION.SDK_INT));
        this.f8018r = kotlin.m.b(new b());
        this.f8019s = kotlin.m.b(new e());
        this.f8020t = kotlin.m.b(new f());
        this.f8021u = kotlin.m.b(new c(config));
        this.f8022v = 5000L;
        this.f8023w = kotlin.m.b(new d());
        this.f8024x = kotlin.m.b(new g());
        this.f8025y = "https://api.onesignal.com/";
    }

    @Override // Ca.k
    @Nullable
    public final String b() {
        return (String) this.f8019s.getValue();
    }

    @Override // Ca.k
    @NotNull
    public final String c() {
        String appId = getAppId();
        return appId == null ? "" : appId;
    }

    @Override // Ca.k
    @Nullable
    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getF8015o() {
        return this.f8015o;
    }

    @Override // Ca.k
    @Nullable
    public final String e() {
        return (String) this.f8024x.getValue();
    }

    @Override // Ca.k
    public final boolean f() {
        return ((Boolean) this.f8023w.getValue()).booleanValue();
    }

    @Override // Ca.k
    @Nullable
    public final String g() {
        return (String) this.f8020t.getValue();
    }

    @Override // Ca.k
    @Nullable
    public final String getAppId() {
        return (String) this.f8018r.getValue();
    }

    @Override // Ca.k
    @NotNull
    /* JADX INFO: renamed from: getAppVersion, reason: from getter */
    public final String getF8003c() {
        return this.f8003c;
    }

    @Override // Ca.k
    @NotNull
    /* JADX INFO: renamed from: getDeviceModel, reason: from getter */
    public final String getF8010j() {
        return this.f8010j;
    }

    @Override // Ca.k
    @NotNull
    public final String h() {
        return (String) this.f8021u.getValue();
    }

    @Override // Ca.k
    @NotNull
    /* JADX INFO: renamed from: i, reason: from getter */
    public final String getF8007g() {
        return this.f8007g;
    }

    @Override // Ca.k
    @NotNull
    /* JADX INFO: renamed from: j, reason: from getter */
    public final String getF8009i() {
        return this.f8009i;
    }

    @Override // Ca.k
    @NotNull
    public final String k() {
        String name = Thread.currentThread().getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        return name;
    }

    @Override // Ca.k
    @NotNull
    /* JADX INFO: renamed from: l, reason: from getter */
    public final String getF8025y() {
        return this.f8025y;
    }

    @Override // Ca.k
    @NotNull
    public final Map<String, String> m() {
        return this.f8017q;
    }

    @Override // Ca.k
    @NotNull
    /* JADX INFO: renamed from: n, reason: from getter */
    public final String getF8013m() {
        return this.f8013m;
    }

    @Override // Ca.k
    @NotNull
    public final List<String> o() {
        try {
            return this.f8001a.invoke().c();
        } catch (Throwable unused) {
            return EmptyList.f31207a;
        }
    }

    @Override // Ca.k
    @Nullable
    /* JADX INFO: renamed from: p, reason: from getter */
    public final String getF8016p() {
        return this.f8016p;
    }

    @Override // Ca.k
    @NotNull
    /* JADX INFO: renamed from: q, reason: from getter */
    public final String getF8011k() {
        return this.f8011k;
    }

    @Override // Ca.k
    @Nullable
    public final String r() {
        k kVar = this.f8006f;
        kVar.getClass();
        try {
            SharedPreferences sharedPreferencesA = kVar.a();
            String string = sharedPreferencesA != null ? sharedPreferencesA.getString("PREFS_OS_INSTALL_ID", "InstallId-Null") : null;
            return string == null ? "InstallId-Null" : string;
        } catch (Exception unused) {
            return "InstallId-NotFound";
        }
    }

    @Override // Ca.k
    /* JADX INFO: renamed from: s, reason: from getter */
    public final long getF8022v() {
        return this.f8022v;
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x0076, code lost:
    
        if (r5.intValue() != 200) goto L43;
     */
    @Override // Ca.k
    @org.jetbrains.annotations.NotNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String t() {
        /*
            r8 = this;
            java.lang.String r0 = "unknown"
            kotlin.jvm.functions.Function0<java.lang.Boolean> r1 = r8.f8005e     // Catch: java.lang.Exception -> L7b
            java.lang.String r2 = "background"
            java.lang.String r3 = "foreground"
            if (r1 == 0) goto L1b
            java.lang.Object r1 = r1.invoke()     // Catch: java.lang.Exception -> L7b
            java.lang.Boolean r1 = (java.lang.Boolean) r1     // Catch: java.lang.Exception -> L7b
            if (r1 == 0) goto L1b
            boolean r0 = r1.booleanValue()     // Catch: java.lang.Exception -> L7b
            if (r0 == 0) goto L7a
            r2 = r3
            goto L7a
        L1b:
            android.content.Context r1 = r8.f8004d     // Catch: java.lang.Exception -> L7b
            if (r1 == 0) goto L7b
            java.lang.String r4 = "activity"
            java.lang.Object r1 = r1.getSystemService(r4)     // Catch: java.lang.Exception -> L7b
            boolean r4 = r1 instanceof android.app.ActivityManager     // Catch: java.lang.Exception -> L7b
            r5 = 0
            if (r4 == 0) goto L2d
            android.app.ActivityManager r1 = (android.app.ActivityManager) r1     // Catch: java.lang.Exception -> L7b
            goto L2e
        L2d:
            r1 = r5
        L2e:
            if (r1 == 0) goto L35
            java.util.List r1 = r1.getRunningAppProcesses()     // Catch: java.lang.Exception -> L7b
            goto L36
        L35:
            r1 = r5
        L36:
            if (r1 == 0) goto L58
            java.lang.Iterable r1 = (java.lang.Iterable) r1     // Catch: java.lang.Exception -> L7b
            java.util.Iterator r1 = r1.iterator()     // Catch: java.lang.Exception -> L7b
        L3e:
            boolean r4 = r1.hasNext()     // Catch: java.lang.Exception -> L7b
            if (r4 == 0) goto L54
            java.lang.Object r4 = r1.next()     // Catch: java.lang.Exception -> L7b
            r6 = r4
            android.app.ActivityManager$RunningAppProcessInfo r6 = (android.app.ActivityManager.RunningAppProcessInfo) r6     // Catch: java.lang.Exception -> L7b
            int r6 = r6.pid     // Catch: java.lang.Exception -> L7b
            int r7 = android.os.Process.myPid()     // Catch: java.lang.Exception -> L7b
            if (r6 != r7) goto L3e
            goto L55
        L54:
            r4 = r5
        L55:
            android.app.ActivityManager$RunningAppProcessInfo r4 = (android.app.ActivityManager.RunningAppProcessInfo) r4     // Catch: java.lang.Exception -> L7b
            goto L59
        L58:
            r4 = r5
        L59:
            if (r4 == 0) goto L61
            int r1 = r4.importance     // Catch: java.lang.Exception -> L7b
            java.lang.Integer r5 = java.lang.Integer.valueOf(r1)     // Catch: java.lang.Exception -> L7b
        L61:
            if (r5 != 0) goto L64
            goto L6d
        L64:
            int r1 = r5.intValue()     // Catch: java.lang.Exception -> L7b
            r4 = 100
            if (r1 != r4) goto L6d
            goto L78
        L6d:
            if (r5 != 0) goto L70
            goto L7a
        L70:
            int r0 = r5.intValue()     // Catch: java.lang.Exception -> L7b
            r1 = 200(0xc8, float:2.8E-43)
            if (r0 != r1) goto L7a
        L78:
            r0 = r3
            goto L7b
        L7a:
            r0 = r2
        L7b:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: T9.o.t():java.lang.String");
    }

    @Override // Ca.k
    @NotNull
    /* JADX INFO: renamed from: u, reason: from getter */
    public final String getF8012l() {
        return this.f8012l;
    }

    @Override // Ca.k
    public final long v() {
        return SystemClock.uptimeMillis() - f8000z;
    }

    @Override // Ca.k
    @NotNull
    /* JADX INFO: renamed from: w, reason: from getter */
    public final String getF8002b() {
        return this.f8002b;
    }

    @Override // Ca.k
    @Nullable
    /* JADX INFO: renamed from: x, reason: from getter */
    public final String getF8014n() {
        return this.f8014n;
    }

    @Override // Ca.k
    @NotNull
    /* JADX INFO: renamed from: y, reason: from getter */
    public final String getF8008h() {
        return this.f8008h;
    }
}
