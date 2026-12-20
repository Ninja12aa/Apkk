package com.medallia.digital.medallia_digital;

import L7.j;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.util.Log;
import com.medallia.digital.mobilesdk.MDAppearanceMode;
import com.medallia.digital.mobilesdk.MDCallback;
import com.medallia.digital.mobilesdk.MDExternalError;
import com.medallia.digital.mobilesdk.MDInterceptActionType;
import com.medallia.digital.mobilesdk.MDLogLevel;
import com.medallia.digital.mobilesdk.MDResultCallback;
import com.medallia.digital.mobilesdk.MDSdkFrameworkType;
import com.medallia.digital.mobilesdk.MedalliaDigital;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.embedding.engine.plugins.activity.ActivityAware;
import io.flutter.embedding.engine.plugins.activity.ActivityPluginBinding;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugins.firebase.analytics.Constants;
import java.util.HashMap;
import java.util.Map;
import kotlin.Result;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.C2986p;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.text.StringsKt;

/* JADX INFO: compiled from: MedalliaDigitalPlugin.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0017\u0018\u0000 R2\u00020\u00012\u00020\u00022\u00020\u0003:\u0001RB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0007H\u0016J\u0010\u0010\u0019\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u0007H\u0016J\u0010\u0010\u001b\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u001cH\u0016J\b\u0010\u001d\u001a\u00020\u0017H\u0016J\u0010\u0010\u001e\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u001cH\u0016J\b\u0010\u001f\u001a\u00020\u0017H\u0016J\u0010\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#H\u0002J\"\u0010$\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170&\u0012\u0004\u0012\u00020\u00170%2\u0006\u0010'\u001a\u00020(H\u0002J,\u0010)\u001a\u00020\u00172\u0006\u0010*\u001a\u00020(2\u001a\u0010+\u001a\u0016\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010!0&\u0012\u0004\u0012\u00020\u00170%H\u0016J,\u0010,\u001a\u00020\u00172\u0006\u0010-\u001a\u00020(2\u001a\u0010+\u001a\u0016\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010!0&\u0012\u0004\u0012\u00020\u00170%H\u0016J,\u0010.\u001a\u00020\u00172\u0006\u0010-\u001a\u00020(2\u001a\u0010+\u001a\u0016\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010!0&\u0012\u0004\u0012\u00020\u00170%H\u0016J\u0018\u0010/\u001a\u00020\u00172\u0006\u00100\u001a\u00020(2\u0006\u00101\u001a\u000202H\u0016J\u001c\u00103\u001a\u00020\u00172\u0012\u00104\u001a\u000e\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u00020205H\u0016J\b\u00106\u001a\u00020\u0017H\u0016J\b\u00107\u001a\u00020\u0017H\u0016J\u0010\u00108\u001a\u00020\u00172\u0006\u00109\u001a\u00020(H\u0016J\u0010\u0010:\u001a\u00020\u00172\u0006\u0010;\u001a\u00020<H\u0016J\b\u0010=\u001a\u00020\u0017H\u0016J4\u0010>\u001a\u00020\u00172\u0006\u0010?\u001a\u00020(2\u0006\u0010@\u001a\u00020(2\u001a\u0010+\u001a\u0016\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010!0&\u0012\u0004\u0012\u00020\u00170%H\u0016J\u0010\u0010A\u001a\u00020\u00172\u0006\u0010B\u001a\u00020(H\u0016J\u0010\u0010C\u001a\u00020\u00172\u0006\u0010D\u001a\u00020<H\u0016J$\u0010E\u001a\u00020\u00172\u001a\u0010+\u001a\u0016\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010!0&\u0012\u0004\u0012\u00020\u00170%H\u0016J.\u0010F\u001a\u00020\u00172\b\u0010G\u001a\u0004\u0018\u00010(2\u001a\u0010+\u001a\u0016\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010!0&\u0012\u0004\u0012\u00020\u00170%H\u0016J\u0010\u0010H\u001a\u00020\u00172\u0006\u0010I\u001a\u00020(H\u0016J\b\u0010J\u001a\u00020\u0017H\u0016J\b\u0010K\u001a\u00020\u0017H\u0016J\b\u0010L\u001a\u00020\u0017H\u0016J\b\u0010M\u001a\u00020\u0017H\u0016J\b\u0010N\u001a\u00020\u0017H\u0016J\b\u0010O\u001a\u00020\u0017H\u0016J\b\u0010P\u001a\u00020\u0017H\u0016J\b\u0010Q\u001a\u00020\u0017H\u0016R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082.¢\u0006\u0002\n\u0000¨\u0006S"}, d2 = {"Lcom/medallia/digital/medallia_digital/MedalliaDigitalPlugin;", "Lio/flutter/embedding/engine/plugins/FlutterPlugin;", "Lio/flutter/embedding/engine/plugins/activity/ActivityAware;", "Lcom/medallia/digital/medallia_digital/MedalliaDigitalNativeBindingApi;", "<init>", "()V", "pluginBinding", "Lio/flutter/embedding/engine/plugins/FlutterPlugin$FlutterPluginBinding;", "context", "Landroid/content/Context;", "activity", "Landroid/app/Activity;", "formCallback", "Lcom/medallia/digital/medallia_digital/MedalliaFormCallback;", "interceptCallback", "Lcom/medallia/digital/medallia_digital/MedalliaInterceptCallback;", "feedbackCallback", "Lcom/medallia/digital/medallia_digital/MedalliaFeedbackCallback;", "customInterceptCallback", "Lcom/medallia/digital/medallia_digital/MedalliaCustomInterceptCallback;", "touchEventCallback", "Lcom/medallia/digital/medallia_digital/MedalliaTouchEventCallback;", "onAttachedToEngine", "", "flutterPluginBinding", "onDetachedFromEngine", "binding", "onAttachedToActivity", "Lio/flutter/embedding/engine/plugins/activity/ActivityPluginBinding;", "onDetachedFromActivity", "onReattachedToActivityForConfigChanges", "onDetachedFromActivityForConfigChanges", "createMedalliaError", "Lcom/medallia/digital/medallia_digital/MedalliaError;", "error", "Lcom/medallia/digital/mobilesdk/MDExternalError;", "createLoggedCallback", "Lkotlin/Function1;", "Lkotlin/Result;", "methodName", "", "sdkInit", "token", "callback", "showForm", "id", "handleNotification", "setCustomParameter", Constants.NAME, "value", "", "setCustomParameters", Constants.PARAMETERS, "", "enableIntercept", "disableIntercept", "setLogLevel", "logLevel", "stopSDK", "clearData", "", "revertStopSDK", "customInterceptTrigger", "engagementId", "actionType", "setCustomAppearance", "appearanceMode", "setDebugForm", "debug", "closeEngagement", "updateCustomLocale", "locale", "setUserId", Constants.USER_ID, "setFormMixin", "resetFormMixin", "setInterceptMixin", "resetInterceptMixin", "setFeedbackMixin", "resetFeedbackMixin", "setCustomInterceptMixin", "setTouchEventMixin", "Companion", "medallia_digital_flutter_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class MedalliaDigitalPlugin implements FlutterPlugin, ActivityAware, MedalliaDigitalNativeBindingApi {

    @NotNull
    private static final String TAG = "MedalliaDigital";

    @Nullable
    private Activity activity;
    private Context context;
    private MedalliaCustomInterceptCallback customInterceptCallback;
    private MedalliaFeedbackCallback feedbackCallback;
    private MedalliaFormCallback formCallback;
    private MedalliaInterceptCallback interceptCallback;
    private FlutterPlugin.FlutterPluginBinding pluginBinding;
    private MedalliaTouchEventCallback touchEventCallback;

    /* JADX INFO: renamed from: com.medallia.digital.medallia_digital.MedalliaDigitalPlugin$setCustomInterceptMixin$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MedalliaDigitalPlugin.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class C24851 extends C2986p implements Function1<String, Function1<? super Result<? extends Unit>, ? extends Unit>> {
        public C24851(Object obj) {
            super(1, obj, MedalliaDigitalPlugin.class, "createLoggedCallback", "createLoggedCallback(Ljava/lang/String;)Lkotlin/jvm/functions/Function1;", 0);
        }

        @Override // p174kotlin.jvm.functions.Function1
        public final Function1<Result<Unit>, Unit> invoke(String p10) {
            Intrinsics.checkNotNullParameter(p10, "p0");
            return ((MedalliaDigitalPlugin) this.receiver).createLoggedCallback(p10);
        }
    }

    /* JADX INFO: renamed from: com.medallia.digital.medallia_digital.MedalliaDigitalPlugin$setFeedbackMixin$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MedalliaDigitalPlugin.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class C24861 extends C2986p implements Function1<String, Function1<? super Result<? extends Unit>, ? extends Unit>> {
        public C24861(Object obj) {
            super(1, obj, MedalliaDigitalPlugin.class, "createLoggedCallback", "createLoggedCallback(Ljava/lang/String;)Lkotlin/jvm/functions/Function1;", 0);
        }

        @Override // p174kotlin.jvm.functions.Function1
        public final Function1<Result<Unit>, Unit> invoke(String p10) {
            Intrinsics.checkNotNullParameter(p10, "p0");
            return ((MedalliaDigitalPlugin) this.receiver).createLoggedCallback(p10);
        }
    }

    /* JADX INFO: renamed from: com.medallia.digital.medallia_digital.MedalliaDigitalPlugin$setFormMixin$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MedalliaDigitalPlugin.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class C24871 extends C2986p implements Function1<String, Function1<? super Result<? extends Unit>, ? extends Unit>> {
        public C24871(Object obj) {
            super(1, obj, MedalliaDigitalPlugin.class, "createLoggedCallback", "createLoggedCallback(Ljava/lang/String;)Lkotlin/jvm/functions/Function1;", 0);
        }

        @Override // p174kotlin.jvm.functions.Function1
        public final Function1<Result<Unit>, Unit> invoke(String p10) {
            Intrinsics.checkNotNullParameter(p10, "p0");
            return ((MedalliaDigitalPlugin) this.receiver).createLoggedCallback(p10);
        }
    }

    /* JADX INFO: renamed from: com.medallia.digital.medallia_digital.MedalliaDigitalPlugin$setInterceptMixin$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MedalliaDigitalPlugin.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class C24881 extends C2986p implements Function1<String, Function1<? super Result<? extends Unit>, ? extends Unit>> {
        public C24881(Object obj) {
            super(1, obj, MedalliaDigitalPlugin.class, "createLoggedCallback", "createLoggedCallback(Ljava/lang/String;)Lkotlin/jvm/functions/Function1;", 0);
        }

        @Override // p174kotlin.jvm.functions.Function1
        public final Function1<Result<Unit>, Unit> invoke(String p10) {
            Intrinsics.checkNotNullParameter(p10, "p0");
            return ((MedalliaDigitalPlugin) this.receiver).createLoggedCallback(p10);
        }
    }

    /* JADX INFO: renamed from: com.medallia.digital.medallia_digital.MedalliaDigitalPlugin$setTouchEventMixin$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MedalliaDigitalPlugin.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class C24891 extends C2986p implements Function1<String, Function1<? super Result<? extends Unit>, ? extends Unit>> {
        public C24891(Object obj) {
            super(1, obj, MedalliaDigitalPlugin.class, "createLoggedCallback", "createLoggedCallback(Ljava/lang/String;)Lkotlin/jvm/functions/Function1;", 0);
        }

        @Override // p174kotlin.jvm.functions.Function1
        public final Function1<Result<Unit>, Unit> invoke(String p10) {
            Intrinsics.checkNotNullParameter(p10, "p0");
            return ((MedalliaDigitalPlugin) this.receiver).createLoggedCallback(p10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Function1<Result<Unit>, Unit> createLoggedCallback(String methodName) {
        return new j(methodName);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit createLoggedCallback$lambda$0(String str, Result result) {
        Throwable thB = Result.b(result.f10351a);
        if (thB != null) {
            Log.e(TAG, "Error in " + str + " callback: " + thB);
        }
        return Unit.f31176a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MedalliaError createMedalliaError(MDExternalError error) {
        return new MedalliaError(String.valueOf(error.getErrorCode()), error.getMessage());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void customInterceptTrigger$lambda$0(Function1 function1, MedalliaDigitalPlugin medalliaDigitalPlugin, MDExternalError mDExternalError) {
        if (mDExternalError == null) {
            function1.invoke(Result.a(null));
        } else {
            Result.a aVar = Result.f10350b;
            function1.invoke(Result.a(medalliaDigitalPlugin.createMedalliaError(mDExternalError)));
        }
    }

    @Override // com.medallia.digital.medallia_digital.MedalliaDigitalNativeBindingApi
    public void closeEngagement(@NotNull final Function1<? super Result<MedalliaError>, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        MedalliaDigital.closeEngagement(new MDResultCallback() { // from class: com.medallia.digital.medallia_digital.MedalliaDigitalPlugin.closeEngagement.1
            @Override // com.medallia.digital.mobilesdk.MDResultCallback
            public void onError(MDExternalError error) {
                if (error == null) {
                    callback.invoke(Result.a(null));
                    return;
                }
                Function1<Result<MedalliaError>, Unit> function1 = callback;
                MedalliaDigitalPlugin medalliaDigitalPlugin = this;
                Result.a aVar = Result.f10350b;
                function1.invoke(Result.a(medalliaDigitalPlugin.createMedalliaError(error)));
            }

            @Override // com.medallia.digital.mobilesdk.MDResultCallback
            public void onSuccess() {
                callback.invoke(Result.a(null));
            }
        });
    }

    @Override // com.medallia.digital.medallia_digital.MedalliaDigitalNativeBindingApi
    public void customInterceptTrigger(@NotNull String engagementId, @NotNull String actionType, @NotNull Function1<? super Result<MedalliaError>, Unit> callback) {
        Intrinsics.checkNotNullParameter(engagementId, "engagementId");
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        Intrinsics.checkNotNullParameter(callback, "callback");
        MedalliaDigital.customInterceptTrigger(engagementId, MDInterceptActionType.fromString(actionType), new D.e(11, callback, this));
    }

    @Override // com.medallia.digital.medallia_digital.MedalliaDigitalNativeBindingApi
    public void disableIntercept() {
        MedalliaDigital.disableIntercept();
    }

    @Override // com.medallia.digital.medallia_digital.MedalliaDigitalNativeBindingApi
    public void enableIntercept() {
        MedalliaDigital.enableIntercept();
    }

    @Override // com.medallia.digital.medallia_digital.MedalliaDigitalNativeBindingApi
    public void handleNotification(@NotNull String id2, @NotNull final Function1<? super Result<MedalliaError>, Unit> callback) {
        Intrinsics.checkNotNullParameter(id2, "id");
        Intrinsics.checkNotNullParameter(callback, "callback");
        MedalliaDigital.handleNotification(id2, new MDResultCallback() { // from class: com.medallia.digital.medallia_digital.MedalliaDigitalPlugin.handleNotification.1
            @Override // com.medallia.digital.mobilesdk.MDResultCallback
            public void onError(MDExternalError error) {
                if (error == null) {
                    callback.invoke(Result.a(null));
                    return;
                }
                Function1<Result<MedalliaError>, Unit> function1 = callback;
                MedalliaDigitalPlugin medalliaDigitalPlugin = this;
                Result.a aVar = Result.f10350b;
                function1.invoke(Result.a(medalliaDigitalPlugin.createMedalliaError(error)));
            }

            @Override // com.medallia.digital.mobilesdk.MDResultCallback
            public void onSuccess() {
                callback.invoke(Result.a(null));
            }
        });
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onAttachedToActivity(@NotNull ActivityPluginBinding binding) {
        Intrinsics.checkNotNullParameter(binding, "binding");
        Activity activity = binding.getActivity();
        this.activity = activity;
        if (activity != null) {
            MedalliaDigital.setActivity(activity);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onAttachedToEngine(@NotNull FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        Intrinsics.checkNotNullParameter(flutterPluginBinding, "flutterPluginBinding");
        this.pluginBinding = flutterPluginBinding;
        Context applicationContext = flutterPluginBinding.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        this.context = applicationContext;
        MedalliaDigitalNativeBindingApi.Companion companion = MedalliaDigitalNativeBindingApi.INSTANCE;
        BinaryMessenger binaryMessenger = flutterPluginBinding.getBinaryMessenger();
        Intrinsics.checkNotNullExpressionValue(binaryMessenger, "getBinaryMessenger(...)");
        MedalliaDigitalNativeBindingApi.Companion.setUp$default(companion, binaryMessenger, this, null, 4, null);
        BinaryMessenger binaryMessenger2 = flutterPluginBinding.getBinaryMessenger();
        Intrinsics.checkNotNullExpressionValue(binaryMessenger2, "getBinaryMessenger(...)");
        int i10 = 2;
        this.formCallback = new MedalliaFormCallback(binaryMessenger2, null, i10, 0 == true ? 1 : 0);
        BinaryMessenger binaryMessenger3 = flutterPluginBinding.getBinaryMessenger();
        Intrinsics.checkNotNullExpressionValue(binaryMessenger3, "getBinaryMessenger(...)");
        this.interceptCallback = new MedalliaInterceptCallback(binaryMessenger3, 0 == true ? 1 : 0, i10, 0 == true ? 1 : 0);
        BinaryMessenger binaryMessenger4 = flutterPluginBinding.getBinaryMessenger();
        Intrinsics.checkNotNullExpressionValue(binaryMessenger4, "getBinaryMessenger(...)");
        this.feedbackCallback = new MedalliaFeedbackCallback(binaryMessenger4, 0 == true ? 1 : 0, i10, 0 == true ? 1 : 0);
        BinaryMessenger binaryMessenger5 = flutterPluginBinding.getBinaryMessenger();
        Intrinsics.checkNotNullExpressionValue(binaryMessenger5, "getBinaryMessenger(...)");
        this.customInterceptCallback = new MedalliaCustomInterceptCallback(binaryMessenger5, 0 == true ? 1 : 0, i10, 0 == true ? 1 : 0);
        BinaryMessenger binaryMessenger6 = flutterPluginBinding.getBinaryMessenger();
        Intrinsics.checkNotNullExpressionValue(binaryMessenger6, "getBinaryMessenger(...)");
        this.touchEventCallback = new MedalliaTouchEventCallback(binaryMessenger6, 0 == true ? 1 : 0, i10, 0 == true ? 1 : 0);
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onDetachedFromActivity() {
        this.activity = null;
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onDetachedFromActivityForConfigChanges() {
        this.activity = null;
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onDetachedFromEngine(@NotNull FlutterPlugin.FlutterPluginBinding binding) {
        Intrinsics.checkNotNullParameter(binding, "binding");
        MedalliaDigitalNativeBindingApi.Companion companion = MedalliaDigitalNativeBindingApi.INSTANCE;
        BinaryMessenger binaryMessenger = binding.getBinaryMessenger();
        Intrinsics.checkNotNullExpressionValue(binaryMessenger, "getBinaryMessenger(...)");
        MedalliaDigitalNativeBindingApi.Companion.setUp$default(companion, binaryMessenger, null, null, 4, null);
        this.activity = null;
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onReattachedToActivityForConfigChanges(@NotNull ActivityPluginBinding binding) {
        Intrinsics.checkNotNullParameter(binding, "binding");
        this.activity = binding.getActivity();
    }

    @Override // com.medallia.digital.medallia_digital.MedalliaDigitalNativeBindingApi
    public void resetFeedbackMixin() {
        MedalliaDigital.setFeedbackListener(null);
    }

    @Override // com.medallia.digital.medallia_digital.MedalliaDigitalNativeBindingApi
    public void resetFormMixin() {
        MedalliaDigital.setFormListener(null);
    }

    @Override // com.medallia.digital.medallia_digital.MedalliaDigitalNativeBindingApi
    public void resetInterceptMixin() {
        MedalliaDigital.setInterceptListener(null);
    }

    @Override // com.medallia.digital.medallia_digital.MedalliaDigitalNativeBindingApi
    public void revertStopSDK() {
        MedalliaDigital.revertStopSDK();
    }

    @Override // com.medallia.digital.medallia_digital.MedalliaDigitalNativeBindingApi
    public void sdkInit(@NotNull String token, @NotNull final Function1<? super Result<MedalliaError>, Unit> callback) {
        Intrinsics.checkNotNullParameter(token, "token");
        Intrinsics.checkNotNullParameter(callback, "callback");
        MedalliaDigital.setSdkFramework(MDSdkFrameworkType.Flutter);
        Context context = this.context;
        if (context != null) {
            MedalliaDigital.init((Application) context, token, new MDResultCallback() { // from class: com.medallia.digital.medallia_digital.MedalliaDigitalPlugin.sdkInit.1
                @Override // com.medallia.digital.mobilesdk.MDResultCallback
                public void onError(MDExternalError error) {
                    if (error == null) {
                        callback.invoke(Result.a(null));
                        return;
                    }
                    Function1<Result<MedalliaError>, Unit> function1 = callback;
                    MedalliaDigitalPlugin medalliaDigitalPlugin = this;
                    Result.a aVar = Result.f10350b;
                    function1.invoke(Result.a(medalliaDigitalPlugin.createMedalliaError(error)));
                }

                @Override // com.medallia.digital.mobilesdk.MDResultCallback
                public void onSuccess() {
                    callback.invoke(Result.a(null));
                }
            });
        } else {
            Intrinsics.l("context");
            throw null;
        }
    }

    @Override // com.medallia.digital.medallia_digital.MedalliaDigitalNativeBindingApi
    public void setCustomAppearance(@NotNull String appearanceMode) {
        Intrinsics.checkNotNullParameter(appearanceMode, "appearanceMode");
        MedalliaDigital.setCustomAppearance(MDAppearanceMode.fromString(appearanceMode));
    }

    @Override // com.medallia.digital.medallia_digital.MedalliaDigitalNativeBindingApi
    public void setCustomInterceptMixin() {
        MedalliaCustomInterceptCallback medalliaCustomInterceptCallback = this.customInterceptCallback;
        if (medalliaCustomInterceptCallback != null) {
            MedalliaDigital.setCustomInterceptListener(new MedalliaCustomInterceptAdapter(medalliaCustomInterceptCallback, new C24851(this)));
        } else {
            Intrinsics.l("customInterceptCallback");
            throw null;
        }
    }

    @Override // com.medallia.digital.medallia_digital.MedalliaDigitalNativeBindingApi
    public void setCustomParameter(@NotNull String name, @NotNull Object value) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(value, "value");
        MedalliaDigital.setCustomParameter(name, value);
    }

    @Override // com.medallia.digital.medallia_digital.MedalliaDigitalNativeBindingApi
    public void setCustomParameters(@NotNull Map<String, ? extends Object> parameters) {
        Intrinsics.checkNotNullParameter(parameters, "parameters");
        MedalliaDigital.setCustomParameters((HashMap) parameters);
    }

    @Override // com.medallia.digital.medallia_digital.MedalliaDigitalNativeBindingApi
    public void setDebugForm(boolean debug) {
        MedalliaDigital.setDebugForm(debug);
    }

    @Override // com.medallia.digital.medallia_digital.MedalliaDigitalNativeBindingApi
    public void setFeedbackMixin() {
        MedalliaFeedbackCallback medalliaFeedbackCallback = this.feedbackCallback;
        if (medalliaFeedbackCallback != null) {
            MedalliaDigital.setFeedbackListener(new MedalliaFeedbackAdapter(medalliaFeedbackCallback, new C24861(this)));
        } else {
            Intrinsics.l("feedbackCallback");
            throw null;
        }
    }

    @Override // com.medallia.digital.medallia_digital.MedalliaDigitalNativeBindingApi
    public void setFormMixin() {
        MedalliaFormCallback medalliaFormCallback = this.formCallback;
        if (medalliaFormCallback != null) {
            MedalliaDigital.setFormListener(new MedalliaFormAdapter(medalliaFormCallback, new C24871(this)));
        } else {
            Intrinsics.l("formCallback");
            throw null;
        }
    }

    @Override // com.medallia.digital.medallia_digital.MedalliaDigitalNativeBindingApi
    public void setInterceptMixin() {
        MedalliaInterceptCallback medalliaInterceptCallback = this.interceptCallback;
        if (medalliaInterceptCallback != null) {
            MedalliaDigital.setInterceptListener(new MedalliaInterceptAdapter(medalliaInterceptCallback, new C24881(this)));
        } else {
            Intrinsics.l("interceptCallback");
            throw null;
        }
    }

    @Override // com.medallia.digital.medallia_digital.MedalliaDigitalNativeBindingApi
    public void setLogLevel(@NotNull String logLevel) {
        Intrinsics.checkNotNullParameter(logLevel, "logLevel");
        MedalliaDigital.setLogLevel(MDLogLevel.getMDLogLevelFromString(logLevel));
    }

    @Override // com.medallia.digital.medallia_digital.MedalliaDigitalNativeBindingApi
    public void setTouchEventMixin() {
        MedalliaTouchEventCallback medalliaTouchEventCallback = this.touchEventCallback;
        if (medalliaTouchEventCallback != null) {
            MedalliaDigital.setTouchEventListener(new MedalliaTouchEventAdapter(medalliaTouchEventCallback, new C24891(this)));
        } else {
            Intrinsics.l("touchEventCallback");
            throw null;
        }
    }

    @Override // com.medallia.digital.medallia_digital.MedalliaDigitalNativeBindingApi
    public void setUserId(@NotNull String userId) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        MedalliaDigital.setUserId(userId);
    }

    @Override // com.medallia.digital.medallia_digital.MedalliaDigitalNativeBindingApi
    public void showForm(@NotNull String id2, @NotNull final Function1<? super Result<MedalliaError>, Unit> callback) {
        Intrinsics.checkNotNullParameter(id2, "id");
        Intrinsics.checkNotNullParameter(callback, "callback");
        MedalliaDigital.showForm(id2, new MDResultCallback() { // from class: com.medallia.digital.medallia_digital.MedalliaDigitalPlugin.showForm.1
            @Override // com.medallia.digital.mobilesdk.MDResultCallback
            public void onError(MDExternalError error) {
                if (error == null) {
                    callback.invoke(Result.a(null));
                    return;
                }
                Function1<Result<MedalliaError>, Unit> function1 = callback;
                MedalliaDigitalPlugin medalliaDigitalPlugin = this;
                Result.a aVar = Result.f10350b;
                function1.invoke(Result.a(medalliaDigitalPlugin.createMedalliaError(error)));
            }

            @Override // com.medallia.digital.mobilesdk.MDResultCallback
            public void onSuccess() {
                callback.invoke(Result.a(null));
            }
        });
    }

    @Override // com.medallia.digital.medallia_digital.MedalliaDigitalNativeBindingApi
    public void stopSDK(boolean clearData) {
        MedalliaDigital.stopSDK(clearData);
    }

    @Override // com.medallia.digital.medallia_digital.MedalliaDigitalNativeBindingApi
    public void updateCustomLocale(@Nullable String locale, @NotNull final Function1<? super Result<MedalliaError>, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        MedalliaDigital.updateCustomLocale(locale, new MDCallback() { // from class: com.medallia.digital.medallia_digital.MedalliaDigitalPlugin.updateCustomLocale.1
            @Override // com.medallia.digital.mobilesdk.MDCallback
            public void onError(MDExternalError error) {
                Intrinsics.checkNotNullParameter(error, "error");
                Function1<Result<MedalliaError>, Unit> function1 = callback;
                Result.a aVar = Result.f10350b;
                function1.invoke(Result.a(this.createMedalliaError(error)));
            }

            @Override // com.medallia.digital.mobilesdk.MDCallback
            public void onSuccess(String message) {
                Intrinsics.checkNotNullParameter(message, "message");
                if (StringsKt.B(message, "PreInit", false)) {
                    return;
                }
                callback.invoke(Result.a(null));
            }
        });
    }
}
