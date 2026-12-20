package p210n4;

import android.app.ActivityOptions;
import android.app.Application;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import com.huawei.hms.support.api.entity.core.CommonCode;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import org.jetbrains.annotations.NotNull;
import p051d3.a;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.jvm.internal.Intrinsics;
import p194m4.b;
import p194m4.c;
import p290s4.d;

/* JADX INFO: compiled from: LaunchApplicationCommand.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\b\u0010\n\u001a\u00020\u000bH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/emarsys/mobileengage/notification/command/LaunchApplicationCommand;", "Ljava/lang/Runnable;", CommonCode.Resolution.HAS_RESOLUTION_FROM_APK, "Landroid/content/Intent;", "context", "Landroid/content/Context;", "launchActivityCommandLifecycleCallbacksFactory", "Lcom/emarsys/mobileengage/notification/LaunchActivityCommandLifecycleCallbacksFactory;", "<init>", "(Landroid/content/Intent;Landroid/content/Context;Lcom/emarsys/mobileengage/notification/LaunchActivityCommandLifecycleCallbacksFactory;)V", "run", "", "mobile-engage_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class e implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final Intent f33580a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final Context f33581b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final c f33582c;

    public e(@NotNull Intent intent, @NotNull Context context, @NotNull c launchActivityCommandLifecycleCallbacksFactory) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(launchActivityCommandLifecycleCallbacksFactory, "launchActivityCommandLifecycleCallbacksFactory");
        this.f33580a = intent;
        this.f33581b = context;
        this.f33582c = launchActivityCommandLifecycleCallbacksFactory;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Bundle bundle;
        CountDownLatch latch = new CountDownLatch(1);
        this.f33582c.getClass();
        Intrinsics.checkNotNullParameter(latch, "latch");
        b bVar = new b(latch);
        Context context = this.f33581b;
        Context applicationContext = context.getApplicationContext();
        Intrinsics.d(applicationContext, "null cannot be cast to non-null type android.app.Application");
        ((Application) applicationContext).registerActivityLifecycleCallbacks(bVar);
        d dVar = d.f35762a;
        Intent remoteIntent = this.f33580a;
        Intrinsics.checkNotNullParameter(remoteIntent, "remoteIntent");
        Intrinsics.checkNotNullParameter(context, "context");
        Intent launchIntentForPackage = context.getPackageManager().getLaunchIntentForPackage(context.getPackageName());
        if (remoteIntent.getExtras() != null && launchIntentForPackage != null) {
            Bundle extras = remoteIntent.getExtras();
            Intrinsics.c(extras);
            launchIntentForPackage.putExtras(extras);
        }
        a.f26437a.getClass();
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 34) {
            ActivityOptions activityOptionsMakeBasic = ActivityOptions.makeBasic();
            if (i10 == 34) {
                activityOptionsMakeBasic.setPendingIntentBackgroundActivityStartMode(1);
            } else {
                activityOptionsMakeBasic.setPendingIntentCreatorBackgroundActivityStartMode(1);
            }
            bundle = activityOptionsMakeBasic.toBundle();
        } else {
            bundle = null;
        }
        PendingIntent activity = launchIntentForPackage != null ? PendingIntent.getActivity(context, 0, launchIntentForPackage, 201326592, bundle) : null;
        if (activity != null) {
            try {
                activity.send();
                latch.await(5L, TimeUnit.SECONDS);
            } catch (PendingIntent.CanceledException e10) {
                f3.d.a aVar = p083f3.d.f27256h;
                p098g3.b bVar2 = new p098g3.b(e10, null);
                aVar.getClass();
                f3.d.a.b(bVar2);
                Unit unit = Unit.f31176a;
            } catch (InterruptedException e11) {
                f3.d.a aVar2 = p083f3.d.f27256h;
                p098g3.b bVar3 = new p098g3.b(e11, null);
                aVar2.getClass();
                f3.d.a.b(bVar3);
                Unit unit2 = Unit.f31176a;
            } catch (Throwable th) {
                f3.d.a aVar3 = p083f3.d.f27256h;
                p098g3.b bVar4 = new p098g3.b(th, null);
                aVar3.getClass();
                f3.d.a.b(bVar4);
                Unit unit3 = Unit.f31176a;
            }
        }
        Context applicationContext2 = context.getApplicationContext();
        Intrinsics.d(applicationContext2, "null cannot be cast to non-null type android.app.Application");
        ((Application) applicationContext2).unregisterActivityLifecycleCallbacks(bVar);
    }
}
