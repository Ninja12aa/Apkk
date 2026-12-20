package p384y3;

import G.r;
import Je.z;
import android.app.Activity;
import android.app.Application;
import android.content.SharedPreferences;
import com.emarsys.common.feature.InnerFeature;
import com.emarsys.core.activity.ActivityLifecycleAction;
import com.emarsys.core.activity.ActivityLifecycleActionRegistry;
import com.medallia.digital.mobilesdk.S0;
import io.flutter.plugins.firebase.analytics.Constants;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import p161k2.c;
import p174kotlin.Metadata;
import p174kotlin.Pair;
import p174kotlin.collections.H;
import p174kotlin.collections.N;
import p174kotlin.collections.p;
import p174kotlin.jvm.internal.Intrinsics;
import p192m2.d;
import p192m2.k;
import p193m3.j;
import p193m3.m;
import p193m3.n;
import p241p3.a;

/* JADX INFO: compiled from: SetupCommand.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ`\u0010\f\u001a\u00020\r2\u0016\u0010\u000e\u001a\u0012\u0012\u0004\u0012\u00020\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0011\u0018\u00010\u000f2>\u0010\u0012\u001a:\u0012\u0015\u0012\u0013\u0018\u00010\u0011¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0016\u0012\u0015\u0012\u0013\u0018\u00010\u0017¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0018\u0012\u0004\u0012\u00020\r0\u0013j\u0002`\u0019H\u0016J\u001e\u0010\u001a\u001a\u00020\u001b2\u0014\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u000fH\u0002J\u0013\u0010\u001c\u001a\u00020\t2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0011H\u0096\u0002J\b\u0010\u001e\u001a\u00020\u001fH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lcom/emarsys/emarsys_sdk/command/setup/SetupCommand;", "Lcom/emarsys/emarsys_sdk/command/EmarsysCommand;", "application", "Landroid/app/Application;", "pushTokenStorage", "Lcom/emarsys/emarsys_sdk/storage/PushTokenStorage;", "sharedPreferences", "Landroid/content/SharedPreferences;", "fromCache", "", "<init>", "(Landroid/app/Application;Lcom/emarsys/emarsys_sdk/storage/PushTokenStorage;Landroid/content/SharedPreferences;Z)V", "execute", "", Constants.PARAMETERS, "", "", "", "resultCallback", "Lkotlin/Function2;", "Lkotlin/ParameterName;", Constants.NAME, "success", "", "error", "Lcom/emarsys/emarsys_sdk/command/ResultCallback;", "configFromParameters", "Lcom/emarsys/config/EmarsysConfig$Builder;", "equals", "other", "hashCode", "", "emarsys_sdk_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class b implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final Application f37799a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final E3.b f37800b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final SharedPreferences f37801c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f37802d;

    public b(@NotNull Application application, @NotNull E3.b pushTokenStorage, @NotNull SharedPreferences sharedPreferences, boolean z10) {
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(pushTokenStorage, "pushTokenStorage");
        Intrinsics.checkNotNullParameter(sharedPreferences, "sharedPreferences");
        this.f37799a = application;
        this.f37800b = pushTokenStorage;
        this.f37801c = sharedPreferences;
        this.f37802d = z10;
    }

    @Override // p241p3.a
    public final void a(@Nullable Map map, @NotNull A3.b resultCallback) throws JSONException {
        k.a aVarA;
        Intrinsics.checkNotNullParameter(resultCallback, "resultCallback");
        T2.a.f7943a.getClass();
        T2.a.f7944b = "flutter";
        Application application = this.f37799a;
        boolean z10 = this.f37802d;
        if (z10) {
            new d();
            aVarA = d.a(application);
        } else {
            if (map == null) {
                resultCallback.invoke(null, new IllegalArgumentException("parameterMap must not be null!"));
                return;
            }
            k.a aVar = new k.a();
            SharedPreferences.Editor editorEdit = this.f37801c.edit();
            Intrinsics.checkNotNullParameter(application, "application");
            aVar.f33209a = application;
            String str = (String) map.get("applicationCode");
            aVar.f33210b = str;
            editorEdit.putString("MOBILE_ENGAGE_APPLICATION_CODE", str);
            String str2 = (String) map.get("merchantId");
            aVar.f33211c = str2;
            editorEdit.putString("PREDICT_MERCHANT_ID", str2);
            List list = (List) map.get("androidSharedPackageNames");
            if (list != null) {
                Object obj = map.get("androidSharedPackageNames");
                Intrinsics.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                List<String> sharedPackageNames = (List) obj;
                Intrinsics.checkNotNullParameter(sharedPackageNames, "sharedPackageNames");
                aVar.f33215g = sharedPackageNames;
                String[] strArr = (String[]) list.toArray(new String[0]);
                editorEdit.putStringSet("ANDROID_SHARED_PACKAGE_NAMES", N.c(Arrays.copyOf(strArr, strArr.length)));
            }
            String str3 = (String) map.get("androidSharedSecret");
            if (str3 != null) {
                Object obj2 = map.get("androidSharedSecret");
                Intrinsics.d(obj2, "null cannot be cast to non-null type kotlin.String");
                aVar.b((String) obj2);
                editorEdit.putString("ANDROID_SHARED_SECRET", str3);
            }
            Boolean bool = (Boolean) map.get("androidVerboseConsoleLoggingEnabled");
            boolean zBooleanValue = bool != null ? bool.booleanValue() : false;
            if (zBooleanValue) {
                aVar.f33216h = true;
            }
            editorEdit.putBoolean("ANDROID_VERBOSE_CONSOLE_LOGGING_ENABLED", zBooleanValue);
            editorEdit.apply();
            aVarA = aVar;
        }
        boolean zB = m.b();
        c.g(aVarA.a());
        I2.a.b(InnerFeature.APP_EVENT_CACHE);
        if (!z10) {
            n.b().b(((p400z3.b) p400z3.d.a()).f());
            n.b().a(((p400z3.b) p400z3.d.a()).h());
            c.d().a(((p400z3.b) p400z3.d.a()).e());
            c.c().a(((p400z3.b) p400z3.d.a()).d());
        }
        if (!zB) {
            c.h("wrapper:init", H.d(new Pair(S0.f24292a, "flutter")), null);
        }
        E3.b bVar = this.f37800b;
        if (bVar.f1658a.getBoolean("push_sending_enabled", true)) {
            SharedPreferences sharedPreferences = bVar.f1658a;
            if (sharedPreferences.getString("push_token", null) != null) {
                n.b().f(sharedPreferences.getString("push_token", null));
            } else {
                bVar.f1659b = new r(18);
            }
        }
        if (((p400z3.b) p400z3.d.a()).b().f1657b != null) {
            N2.a aVarH = ((j) m.a()).h();
            WeakReference<Activity> weakReference = ((p400z3.b) p400z3.d.a()).b().f1657b;
            Activity activity = weakReference != null ? weakReference.get() : null;
            aVarH.getClass();
            aVarH.f4976a = new WeakReference<>(activity);
            ActivityLifecycleActionRegistry activityLifecycleActionRegistryA = ((j) m.a()).a();
            WeakReference<Activity> weakReference2 = ((p400z3.b) p400z3.d.a()).b().f1657b;
            activityLifecycleActionRegistryA.a(weakReference2 != null ? weakReference2.get() : null, p.g(ActivityLifecycleAction.ActivityLifecycle.CREATE, ActivityLifecycleAction.ActivityLifecycle.RESUME));
        } else {
            ((p400z3.b) p400z3.d.a()).b().f1656a = new z(7);
        }
        resultCallback.invoke(null, null);
    }

    public final boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return b.class.equals(other != null ? other.getClass() : null);
    }

    public final int hashCode() {
        return b.class.hashCode();
    }
}
