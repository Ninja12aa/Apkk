package Y7;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import com.google.firebase.sessions.LogEnvironment;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SessionEvents.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"LY7/G;", "", "<init>", "()V", "com.google.firebase-firebase-sessions"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class G {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final G f9924a = new G();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final I7.d f9925b;

    static {
        I7.e eVar = new I7.e();
        C1281c.f9991a.configure(eVar);
        eVar.f2936d = true;
        I7.d dVar = new I7.d(eVar);
        Intrinsics.checkNotNullExpressionValue(dVar, "build(...)");
        f9925b = dVar;
    }

    private G() {
    }

    @NotNull
    public static C1280b a(@NotNull p183l7.f firebaseApp) throws PackageManager.NameNotFoundException {
        Intrinsics.checkNotNullParameter(firebaseApp, "firebaseApp");
        firebaseApp.a();
        Context context = firebaseApp.f33069a;
        Intrinsics.checkNotNullExpressionValue(context, "getApplicationContext(...)");
        String packageName = context.getPackageName();
        PackageInfo packageInfo = context.getPackageManager().getPackageInfo(packageName, 0);
        String strValueOf = Build.VERSION.SDK_INT >= 28 ? String.valueOf(packageInfo.getLongVersionCode()) : String.valueOf(packageInfo.versionCode);
        firebaseApp.a();
        String str = firebaseApp.f33071c.f33085b;
        Intrinsics.checkNotNullExpressionValue(str, "getApplicationId(...)");
        String MODEL = Build.MODEL;
        Intrinsics.checkNotNullExpressionValue(MODEL, "MODEL");
        String RELEASE = Build.VERSION.RELEASE;
        Intrinsics.checkNotNullExpressionValue(RELEASE, "RELEASE");
        LogEnvironment logEnvironment = LogEnvironment.LOG_ENVIRONMENT_PROD;
        Intrinsics.c(packageName);
        String str2 = packageInfo.versionName;
        String str3 = str2 == null ? strValueOf : str2;
        String MANUFACTURER = Build.MANUFACTURER;
        Intrinsics.checkNotNullExpressionValue(MANUFACTURER, "MANUFACTURER");
        A a10 = A.f9908a;
        firebaseApp.a();
        Intrinsics.checkNotNullExpressionValue(context, "getApplicationContext(...)");
        a10.getClass();
        z zVarB = A.b(context);
        firebaseApp.a();
        Intrinsics.checkNotNullExpressionValue(context, "getApplicationContext(...)");
        return new C1280b(str, MODEL, "4.0.1", RELEASE, logEnvironment, new C1279a(packageName, str3, strValueOf, MANUFACTURER, zVarB, A.a(context)));
    }
}
