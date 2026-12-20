package p390y9;

import android.content.Context;
import android.content.pm.ProviderInfo;
import android.os.Bundle;
import com.google.firebase.messaging.E;
import com.google.firebase.messaging.FirebaseMessaging;
import com.onesignal.common.AndroidUtils;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.StringReader;
import java.lang.reflect.Method;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Properties;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import kotlin.SynchronizedLazyImpl;
import kotlin.m;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.jvm.internal.Lambda;
import p174kotlin.text.Charsets;
import p174kotlin.text.StringsKt;
import p183l7.f;

/* JADX INFO: compiled from: FidEnv.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0006B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0007"}, d2 = {"Ly9/a;", "", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "a", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ int f37888d = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final Context f37889a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final SynchronizedLazyImpl f37890b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final SynchronizedLazyImpl f37891c;

    /* JADX INFO: renamed from: y9.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: FidEnv.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\n\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\b\u0010\u0006R\u0014\u0010\t\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\t\u0010\u0006R\u0014\u0010\n\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\u0006R\u0014\u0010\u000b\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000b\u0010\u0006R\u0014\u0010\f\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\u0006R\u0014\u0010\r\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\r\u0010\u0006¨\u0006\u000e"}, d2 = {"Ly9/a$a;", "", "<init>", "()V", "", "AGP_METADATA_PATH", "Ljava/lang/String;", "DEFAULT_APP_NAME", "FID_FLAG", "FIREBASE_APP", "FIREBASE_INIT_PROVIDER", "FIREBASE_MESSAGING", "GCM_SENDER_ID", "GOOGLE_APP_ID", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class C0505a {
        private C0505a() {
        }

        public /* synthetic */ C0505a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: compiled from: FidEnv.kt */
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 9, 0}, xi = 48)
    public static final class b extends Lambda implements Function0<String> {
        public b() {
            super(0);
        }

        @Override // p174kotlin.jvm.functions.Function0
        public final String invoke() {
            AndroidUtils androidUtils = AndroidUtils.f25600a;
            Context context = a.this.f37889a;
            androidUtils.getClass();
            return AndroidUtils.d(context, "gcm_defaultSenderId", null);
        }
    }

    /* JADX INFO: compiled from: FidEnv.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Ly9/e;", "invoke", "()Ly9/e;", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    public static final class c extends Lambda implements Function0<e> {
        public c() {
            super(0);
        }

        @Override // p174kotlin.jvm.functions.Function0
        public final e invoke() {
            String propertiesText;
            String str;
            boolean z10;
            boolean z11;
            boolean z12;
            String property;
            String strB;
            boolean z13 = true;
            int i10 = a.f37888d;
            a aVar = a.this;
            aVar.getClass();
            AndroidUtils.f25600a.getClass();
            Context context = aVar.f37889a;
            String strD = AndroidUtils.d(context, "google_app_id", null);
            boolean z14 = !(strD == null || StringsKt.G(strD));
            try {
                InputStream resourceAsStream = context.getClassLoader().getResourceAsStream("META-INF/com/android/build/gradle/app-metadata.properties");
                if (resourceAsStream != null) {
                    try {
                        propertiesText = p156jd.b.c(new BufferedReader(new InputStreamReader(resourceAsStream, Charsets.UTF_8), Segment.SIZE));
                        p156jd.c.a(resourceAsStream, null);
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            p156jd.c.a(resourceAsStream, th);
                            throw th2;
                        }
                    }
                } else {
                    String str2 = context.getApplicationInfo().sourceDir;
                    if (str2 == null) {
                        propertiesText = null;
                    } else {
                        try {
                            strB = a.b(str2);
                        } catch (Exception unused) {
                            strB = null;
                        }
                        propertiesText = strB;
                    }
                }
            } catch (Exception unused2) {
            }
            if (propertiesText != null) {
                Intrinsics.checkNotNullParameter(propertiesText, "propertiesText");
                try {
                    Properties properties = new Properties();
                    properties.load(new StringReader(propertiesText));
                    property = properties.getProperty("androidGradlePluginVersion");
                    if (property == null || StringsKt.G(property)) {
                        property = null;
                    }
                } catch (Exception unused3) {
                }
                str = property;
            } else {
                str = null;
            }
            try {
                Bundle bundle = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData;
                if (bundle == null) {
                    z10 = false;
                } else {
                    boolean z15 = bundle.containsKey("firebase_messaging_installation_id_enabled") && bundle.getBoolean("firebase_messaging_installation_id_enabled");
                    z10 = z15;
                }
            } catch (Throwable unused4) {
            }
            Intrinsics.checkNotNullParameter("com.google.firebase.messaging.FirebaseMessaging", "className");
            Intrinsics.checkNotNullParameter("register", "methodName");
            try {
                E e10 = FirebaseMessaging.f22232n;
                FirebaseMessaging.class.getMethod("register", null);
                z11 = true;
            } catch (Throwable unused5) {
                z11 = false;
            }
            try {
                ProviderInfo[] providerInfoArr = context.getPackageManager().getPackageInfo(context.getPackageName(), 8).providers;
                if (providerInfoArr == null) {
                    z13 = false;
                    break;
                }
                int length = providerInfoArr.length;
                int i11 = 0;
                while (true) {
                    if (i11 >= length) {
                        z13 = false;
                        break;
                    }
                    if (Intrinsics.a(providerInfoArr[i11].name, "com.google.firebase.provider.FirebaseInitProvider")) {
                        break;
                    }
                    i11++;
                }
                z12 = z13;
            } catch (Throwable unused6) {
                z12 = false;
            }
            return new e(z14, str, z10, z11, false, z12, Integer.valueOf(context.getApplicationInfo().minSdkVersion), Integer.valueOf(context.getApplicationInfo().targetSdkVersion), null);
        }
    }

    static {
        new C0505a(null);
    }

    public a(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f37889a = context;
        this.f37890b = m.b(new b());
        this.f37891c = m.b(new c());
    }

    public static String b(String str) {
        ZipFile zipFile = new ZipFile(str);
        try {
            ZipEntry entry = zipFile.getEntry("META-INF/com/android/build/gradle/app-metadata.properties");
            if (entry == null) {
                p156jd.c.a(zipFile, null);
                return null;
            }
            InputStream inputStream = zipFile.getInputStream(entry);
            Intrinsics.checkNotNullExpressionValue(inputStream, "getInputStream(...)");
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, Charsets.UTF_8), Segment.SIZE);
            try {
                String strC = p156jd.b.c(bufferedReader);
                p156jd.c.a(bufferedReader, null);
                p156jd.c.a(zipFile, null);
                return strC;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    p156jd.c.a(bufferedReader, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            try {
                throw th3;
            } catch (Throwable th4) {
                p156jd.c.a(zipFile, th3);
                throw th4;
            }
        }
    }

    @NotNull
    public final e a(@Nullable String str) {
        e eVar = (e) this.f37891c.getValue();
        Boolean boolValueOf = null;
        boolean z10 = false;
        try {
            Object obj = f.f33067k;
            Object objInvoke = f.class.getMethod("getApps", Context.class).invoke(null, this.f37889a);
            List list = objInvoke instanceof List ? (List) objInvoke : null;
            if (list != null) {
                Method method = f.class.getMethod("getName", null);
                List list2 = list;
                if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                    Iterator it = list2.iterator();
                    while (it.hasNext()) {
                        if (Intrinsics.a(method.invoke(it.next(), null), "[DEFAULT]")) {
                            z10 = true;
                            break;
                        }
                    }
                }
            }
        } catch (Throwable unused) {
        }
        boolean z11 = z10;
        String str2 = (String) this.f37890b.getValue();
        if (str != null && !StringsKt.G(str)) {
            boolValueOf = (str2 == null || StringsKt.G(str2)) ? Boolean.FALSE : Boolean.valueOf(str2.equals(str));
        }
        return new e(eVar.f37904a, eVar.f37905b, eVar.f37906c, eVar.f37907d, z11, eVar.f37909f, eVar.f37910g, eVar.f37911h, boolValueOf);
    }
}
