package A3;

import android.app.Application;
import android.content.SharedPreferences;
import android.os.Handler;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p257q3.j;

/* JADX INFO: compiled from: EmarsysMethodCallHandler.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u0018\u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u0012\u0010\u0004\u001a\u00020\u00072\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/emarsys/emarsys_sdk/flutter/EmarsysMethodCallHandler;", "Lio/flutter/plugin/common/MethodChannel$MethodCallHandler;", "application", "Landroid/app/Application;", "onInitialized", "Lkotlin/Function1;", "", "", "uiHandler", "Landroid/os/Handler;", "<init>", "(Landroid/app/Application;Lkotlin/jvm/functions/Function1;Landroid/os/Handler;)V", "onMethodCall", "call", "Lio/flutter/plugin/common/MethodCall;", "result", "Lio/flutter/plugin/common/MethodChannel$Result;", "methodName", "", "emarsys_sdk_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class e implements MethodChannel.MethodCallHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final Application f104a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final Function1<Boolean, Unit> f105b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final Handler f106c;

    /* JADX WARN: Multi-variable type inference failed */
    public e(@NotNull Application application, @NotNull Function1<? super Boolean, Unit> onInitialized, @NotNull Handler uiHandler) {
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(onInitialized, "onInitialized");
        Intrinsics.checkNotNullParameter(uiHandler, "uiHandler");
        this.f104a = application;
        this.f105b = onInitialized;
        this.f106c = uiHandler;
    }

    public /* synthetic */ e(Application application, Function1 function1, Handler handler, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(application, (i10 & 2) != 0 ? new a(0) : function1, handler);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:160:0x02c3  */
    @Override // io.flutter.plugin.common.MethodChannel.MethodCallHandler
    public final void onMethodCall(@NotNull MethodCall call, @NotNull MethodChannel.Result result) {
        p241p3.a cVar;
        p241p3.a aVar;
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(result, "result");
        Object obj = call.arguments;
        if (!(obj == null ? true : obj instanceof Map)) {
            throw new IllegalArgumentException("Call arguments is not a map!");
        }
        p241p3.b bVar = (p241p3.b) ((p400z3.b) p400z3.d.a()).f38233k.getValue();
        String methodName = call.method;
        Intrinsics.checkNotNullExpressionValue(methodName, "method");
        bVar.getClass();
        Intrinsics.checkNotNullParameter(methodName, "methodName");
        Application application = bVar.f34387a;
        SharedPreferences sharedPreferences = bVar.f34389c;
        E3.b bVar2 = bVar.f34388b;
        switch (methodName) {
            case "inbox.removeTag":
                cVar = new p337v3.c();
                break;
            case "push.setPushToken":
                cVar = new p353w3.e(bVar2);
                break;
            case "inApp.pause":
                cVar = new p289s3.b();
                break;
            case "inApp.isPaused":
                cVar = new p289s3.a();
                break;
            case "config.contactFieldId":
                cVar = new p257q3.e();
                break;
            case "config.changeMerchantId":
                cVar = new p257q3.d(sharedPreferences);
                break;
            case "predict.trackCart":
                cVar = new p368x3.b();
                break;
            case "inApp.resume":
                cVar = new p289s3.c();
                break;
            case "inbox.addTag":
                cVar = new p337v3.a();
                break;
            case "config.sdkVersion":
                cVar = new j();
                break;
            case "config.notificationSettings":
                cVar = new p257q3.i();
                break;
            case "predict.trackItemView":
                cVar = new p368x3.d();
                break;
            case "push.pushSendingEnabled":
                cVar = new p353w3.c(bVar2);
                break;
            case "setContact":
                cVar = new p321u3.c();
                break;
            case "predict.recommendProducts":
                aVar = new p368x3.a(bVar.f34396j, bVar.f34397k, bVar.f34398l);
                cVar = aVar;
                break;
            case "geofence.enable":
                cVar = new p273r3.b();
                break;
            case "predict.trackPurchase":
                cVar = new p368x3.e();
                break;
            case "android.initialize":
                aVar = new p384y3.a(bVar.f34390d, bVar.f34393g);
                cVar = aVar;
                break;
            case "setup":
                cVar = new p384y3.b(application, bVar2, sharedPreferences, false);
                break;
            case "config.changeApplicationCode":
                cVar = new p257q3.c(sharedPreferences);
                break;
            case "geofence.registeredGeofences":
                aVar = new p273r3.e(bVar.f34394h);
                cVar = aVar;
                break;
            case "predict.trackRecommendationClick":
                aVar = new p368x3.f(bVar.f34395i);
                cVar = aVar;
                break;
            case "push.getPushToken":
                cVar = new p353w3.a();
                break;
            case "geofence.disable":
                cVar = new p273r3.a();
                break;
            case "clearContact":
                cVar = new p321u3.a();
                break;
            case "config.merchantId":
                cVar = new p257q3.h();
                break;
            case "geofence.isEnabled":
                cVar = new p273r3.d();
                break;
            case "trackCustomEvent":
                cVar = new p305t3.b();
                break;
            case "geofence.initialEnterTriggerEnabled":
                cVar = new p273r3.c();
                break;
            case "config.applicationCode":
                cVar = new p257q3.a();
                break;
            case "predict.trackTag":
                cVar = new p368x3.h();
                break;
            case "predict.trackCategoryView":
                cVar = new p368x3.c();
                break;
            case "inbox.fetchMessages":
                aVar = new p337v3.b(bVar.f34392f);
                cVar = aVar;
                break;
            case "push.android.registerNotificationChannels":
                aVar = new p353w3.d(application, bVar.f34391e);
                cVar = aVar;
                break;
            case "config.languageCode":
                cVar = new p257q3.g();
                break;
            case "config.hardwareId":
                cVar = new p257q3.f();
                break;
            case "predict.trackSearchTerm":
                cVar = new p368x3.g();
                break;
            case "android.setupFromCache":
                cVar = new p384y3.b(application, bVar2, sharedPreferences, true);
                break;
            default:
                cVar = null;
                break;
        }
        if (cVar != null) {
            cVar.a((Map) call.arguments, new b(this, call, result));
        } else {
            result.notImplemented();
        }
    }
}
