package p009a9;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import android.webkit.MimeTypeMap;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.InterfaceC1494q;
import androidx.lifecycle.Lifecycle;
import com.appsflyer.AppsFlyerProperties;
import com.medallia.digital.mobilesdk.S0;
import com.medallia.digital.mobilesdk.W0;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.embedding.engine.plugins.activity.ActivityAware;
import io.flutter.embedding.engine.plugins.activity.ActivityPluginBinding;
import io.flutter.embedding.engine.plugins.lifecycle.FlutterLifecycleAdapter;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugin.common.EventChannel;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.text.StringsKt;

/* JADX INFO: compiled from: FilePickerPlugin.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 '2\u00020\u00012\u00020\u00022\u00020\u0003:\u0002'(B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bH\u0016J(\u0010\u001c\u001a\u00020\u00172\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\b\u0010\u001f\u001a\u00020\u0017H\u0002J\u0010\u0010 \u001a\u00020\u00172\u0006\u0010!\u001a\u00020\rH\u0016J\u0010\u0010\"\u001a\u00020\u00172\u0006\u0010!\u001a\u00020\rH\u0016J\u0010\u0010#\u001a\u00020\u00172\u0006\u0010!\u001a\u00020\u0007H\u0016J\b\u0010$\u001a\u00020\u0017H\u0016J\u0010\u0010%\u001a\u00020\u00172\u0006\u0010!\u001a\u00020\u0007H\u0016J\b\u0010&\u001a\u00020\u0017H\u0016R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0010\u001a\b\u0018\u00010\u0011R\u00020\u0000X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006)"}, d2 = {"Lcom/mr/flutter/plugin/filepicker/FilePickerPlugin;", "Lio/flutter/plugin/common/MethodChannel$MethodCallHandler;", "Lio/flutter/embedding/engine/plugins/FlutterPlugin;", "Lio/flutter/embedding/engine/plugins/activity/ActivityAware;", "<init>", "()V", "activityBinding", "Lio/flutter/embedding/engine/plugins/activity/ActivityPluginBinding;", "delegate", "Lcom/mr/flutter/plugin/filepicker/FilePickerDelegate;", "application", "Landroid/app/Application;", "pluginBinding", "Lio/flutter/embedding/engine/plugins/FlutterPlugin$FlutterPluginBinding;", "lifecycle", "Landroidx/lifecycle/Lifecycle;", "observer", "Lcom/mr/flutter/plugin/filepicker/FilePickerPlugin$LifeCycleObserver;", "activity", "Landroid/app/Activity;", AppsFlyerProperties.CHANNEL, "Lio/flutter/plugin/common/MethodChannel;", "onMethodCall", "", "call", "Lio/flutter/plugin/common/MethodCall;", "rawResult", "Lio/flutter/plugin/common/MethodChannel$Result;", "setup", "messenger", "Lio/flutter/plugin/common/BinaryMessenger;", "tearDown", "onAttachedToEngine", "binding", "onDetachedFromEngine", "onAttachedToActivity", "onDetachedFromActivityForConfigChanges", "onReattachedToActivityForConfigChanges", "onDetachedFromActivity", "Companion", "LifeCycleObserver", "file_picker_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class d implements MethodChannel.MethodCallHandler, FlutterPlugin, ActivityAware {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NotNull
    public static final a f10627i = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public ActivityPluginBinding f10628a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public c f10629b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public Application f10630c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public FlutterPlugin.FlutterPluginBinding f10631d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    public Lifecycle f10632e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    public b f10633f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    public Activity f10634g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @Nullable
    public MethodChannel f10635h;

    /* JADX INFO: compiled from: FilePickerPlugin.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\b\u001a\u0004\u0018\u00010\u00052\u0006\u0010\t\u001a\u00020\u0005H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/mr/flutter/plugin/filepicker/FilePickerPlugin$Companion;", "", "<init>", "()V", "TAG", "", "CHANNEL", "EVENT_CHANNEL", "resolveType", S0.f24292a, "file_picker_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Code duplicated, block: B:28:0x0052 A[RETURN, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:29:0x0054 A[ORIG_RETURN, RETURN] */
        public static final String a(a aVar, String str) {
            aVar.getClass();
            switch (str) {
                case "custom":
                case "any":
                    return "*/*";
                case "dir":
                    return "dir";
                case "audio":
                    return "audio/*";
                case "image":
                    return "image/*";
                case "media":
                    return "media";
                case "video":
                    return "video/*";
                default:
                    return null;
            }
        }
    }

    /* JADX INFO: compiled from: FilePickerPlugin.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\b\u0082\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016J\u0010\u0010\u000b\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016J\u0010\u0010\f\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016J\u0010\u0010\r\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016J\u0010\u0010\u000e\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016J\u0010\u0010\u000f\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016J\u001a\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u00042\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0016J\u0010\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u0004H\u0016J\u0010\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u0004H\u0016J\u0010\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u0004H\u0016J\u0018\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u0013H\u0016J\u0010\u0010\u0019\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u0004H\u0016J\u0010\u0010\u001a\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u0004H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/mr/flutter/plugin/filepicker/FilePickerPlugin$LifeCycleObserver;", "Landroid/app/Application$ActivityLifecycleCallbacks;", "Landroidx/lifecycle/DefaultLifecycleObserver;", "thisActivity", "Landroid/app/Activity;", "<init>", "(Lcom/mr/flutter/plugin/filepicker/FilePickerPlugin;Landroid/app/Activity;)V", "onCreate", "", "owner", "Landroidx/lifecycle/LifecycleOwner;", "onStart", "onResume", "onPause", "onStop", "onDestroy", "onActivityCreated", "activity", "savedInstanceState", "Landroid/os/Bundle;", "onActivityStarted", "onActivityResumed", "onActivityPaused", "onActivitySaveInstanceState", "outState", "onActivityDestroyed", "onActivityStopped", "file_picker_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public final class b implements Application.ActivityLifecycleCallbacks, DefaultLifecycleObserver {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final Activity f10636a;

        public b(@NotNull d dVar, Activity thisActivity) {
            Intrinsics.checkNotNullParameter(thisActivity, "thisActivity");
            this.f10636a = thisActivity;
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityCreated(@NotNull Activity activity, @Nullable Bundle savedInstanceState) {
            Intrinsics.checkNotNullParameter(activity, "activity");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityDestroyed(@NotNull Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            if (this.f10636a != activity || activity.getApplicationContext() == null) {
                return;
            }
            Context applicationContext = activity.getApplicationContext();
            Intrinsics.d(applicationContext, "null cannot be cast to non-null type android.app.Application");
            ((Application) applicationContext).unregisterActivityLifecycleCallbacks(this);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityPaused(@NotNull Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityResumed(@NotNull Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivitySaveInstanceState(@NotNull Activity activity, @NotNull Bundle outState) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(outState, "outState");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityStarted(@NotNull Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityStopped(@NotNull Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
        }

        @Override // androidx.lifecycle.DefaultLifecycleObserver
        public final void onCreate(@NotNull InterfaceC1494q owner) {
            Intrinsics.checkNotNullParameter(owner, "owner");
        }

        @Override // androidx.lifecycle.DefaultLifecycleObserver
        public final void onDestroy(@NotNull InterfaceC1494q owner) {
            Intrinsics.checkNotNullParameter(owner, "owner");
            onActivityDestroyed(this.f10636a);
        }

        @Override // androidx.lifecycle.DefaultLifecycleObserver
        public final void onPause(@NotNull InterfaceC1494q owner) {
            Intrinsics.checkNotNullParameter(owner, "owner");
        }

        @Override // androidx.lifecycle.DefaultLifecycleObserver
        public final void onResume(@NotNull InterfaceC1494q owner) {
            Intrinsics.checkNotNullParameter(owner, "owner");
        }

        @Override // androidx.lifecycle.DefaultLifecycleObserver
        public final void onStart(@NotNull InterfaceC1494q owner) {
            Intrinsics.checkNotNullParameter(owner, "owner");
        }

        @Override // androidx.lifecycle.DefaultLifecycleObserver
        public final void onStop(@NotNull InterfaceC1494q owner) {
            Intrinsics.checkNotNullParameter(owner, "owner");
            onActivityStopped(this.f10636a);
        }
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public final void onAttachedToActivity(@NotNull ActivityPluginBinding binding) {
        Intrinsics.checkNotNullParameter(binding, "binding");
        this.f10628a = binding;
        FlutterPlugin.FlutterPluginBinding flutterPluginBinding = this.f10631d;
        if (flutterPluginBinding != null) {
            BinaryMessenger binaryMessenger = flutterPluginBinding.getBinaryMessenger();
            Intrinsics.checkNotNullExpressionValue(binaryMessenger, "getBinaryMessenger(...)");
            Context applicationContext = flutterPluginBinding.getApplicationContext();
            Intrinsics.d(applicationContext, "null cannot be cast to non-null type android.app.Application");
            ActivityPluginBinding activityPluginBinding = this.f10628a;
            Intrinsics.c(activityPluginBinding);
            Activity activity = activityPluginBinding.getActivity();
            Intrinsics.checkNotNullExpressionValue(activity, "getActivity(...)");
            ActivityPluginBinding activityPluginBinding2 = this.f10628a;
            Intrinsics.c(activityPluginBinding2);
            this.f10634g = activity;
            this.f10630c = (Application) applicationContext;
            this.f10629b = new c(activity, null, 2, null);
            MethodChannel methodChannel = new MethodChannel(binaryMessenger, "miguelruivo.flutter.plugins.filepicker");
            this.f10635h = methodChannel;
            methodChannel.setMethodCallHandler(this);
            c cVar = this.f10629b;
            if (cVar != null) {
                new EventChannel(binaryMessenger, "miguelruivo.flutter.plugins.filepickerevent").setStreamHandler(new e(cVar));
                this.f10633f = new b(this, activity);
                activityPluginBinding2.addActivityResultListener(cVar);
                Lifecycle activityLifecycle = FlutterLifecycleAdapter.getActivityLifecycle(activityPluginBinding2);
                this.f10632e = activityLifecycle;
                b bVar = this.f10633f;
                if (bVar == null || activityLifecycle == null) {
                    return;
                }
                activityLifecycle.a(bVar);
            }
        }
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public final void onAttachedToEngine(@NotNull FlutterPlugin.FlutterPluginBinding binding) {
        Intrinsics.checkNotNullParameter(binding, "binding");
        this.f10631d = binding;
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public final void onDetachedFromActivity() {
        ActivityPluginBinding activityPluginBinding;
        c cVar = this.f10629b;
        if (cVar != null && (activityPluginBinding = this.f10628a) != null) {
            activityPluginBinding.removeActivityResultListener(cVar);
        }
        this.f10628a = null;
        b bVar = this.f10633f;
        if (bVar != null) {
            Lifecycle lifecycle = this.f10632e;
            if (lifecycle != null) {
                lifecycle.c(bVar);
            }
            Application application = this.f10630c;
            if (application != null) {
                application.unregisterActivityLifecycleCallbacks(bVar);
            }
        }
        this.f10632e = null;
        c cVar2 = this.f10629b;
        if (cVar2 != null) {
            cVar2.f10625h = null;
        }
        this.f10629b = null;
        MethodChannel methodChannel = this.f10635h;
        if (methodChannel != null) {
            methodChannel.setMethodCallHandler(null);
        }
        this.f10635h = null;
        this.f10630c = null;
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public final void onDetachedFromActivityForConfigChanges() {
        onDetachedFromActivity();
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public final void onDetachedFromEngine(@NotNull FlutterPlugin.FlutterPluginBinding binding) {
        Intrinsics.checkNotNullParameter(binding, "binding");
        this.f10631d = null;
    }

    @Override // io.flutter.plugin.common.MethodChannel.MethodCallHandler
    public final void onMethodCall(@NotNull MethodCall call, @NotNull MethodChannel.Result rawResult) {
        Context context;
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(rawResult, "rawResult");
        Object objValueOf = null;
        if (this.f10634g == null) {
            rawResult.error("no_activity", "file picker plugin requires a foreground activity", null);
            return;
        }
        h result = new h(rawResult);
        Object obj = call.arguments;
        HashMap map = obj instanceof HashMap ? (HashMap) obj : null;
        String str = call.method;
        a aVar = f10627i;
        if (str != null) {
            int iHashCode = str.hashCode();
            if (iHashCode != -1349088399) {
                boolean z10 = false;
                if (iHashCode != 3522941) {
                    if (iHashCode == 94746189 && str.equals("clear")) {
                        Activity activity = this.f10634g;
                        if (activity != null && (context = activity.getApplicationContext()) != null) {
                            f fVar = f.f10638a;
                            Intrinsics.checkNotNullParameter(context, "context");
                            try {
                                File file = new File(context.getCacheDir().toString() + "/file_picker/");
                                f.f10638a.getClass();
                                f.j(file);
                                z10 = true;
                            } catch (Exception e10) {
                                Log.e("FilePickerUtils", "There was an error while clearing cached files: " + e10);
                            }
                            objValueOf = Boolean.valueOf(z10);
                        }
                        result.success(objValueOf);
                        return;
                    }
                } else if (str.equals("save")) {
                    Object obj2 = map != null ? map.get("fileType") : null;
                    Intrinsics.d(obj2, "null cannot be cast to non-null type kotlin.String");
                    String strA = a.a(aVar, (String) obj2);
                    String str2 = (String) (map != null ? map.get("initialDirectory") : null);
                    byte[] bArr = (byte[]) (map != null ? map.get("bytes") : null);
                    String strValueOf = String.valueOf(map != null ? map.get("fileName") : null);
                    if (strValueOf.length() > 0 && !StringsKt.B(strValueOf, ".", false)) {
                        f.f10638a.getClass();
                        String strI = f.i(bArr);
                        if (strI == null) {
                            strI = "application/octet-stream";
                        }
                        String extensionFromMimeType = MimeTypeMap.getSingleton().getExtensionFromMimeType(strI);
                        if (extensionFromMimeType == null) {
                            extensionFromMimeType = StringsKt.R(strI, W0.f24417c);
                        }
                        strValueOf = Dc.a.l(strValueOf, ".", extensionFromMimeType);
                    }
                    c cVar = this.f10629b;
                    if (cVar != null) {
                        f.f10638a.getClass();
                        Intrinsics.checkNotNullParameter(cVar, "<this>");
                        Intrinsics.checkNotNullParameter(result, "result");
                        Intrinsics.checkNotNullParameter(result, "result");
                        if (cVar.f10619b != null) {
                            c.f10615j.getClass();
                            Intrinsics.checkNotNullParameter(result, "result");
                            result.error("already_active", "File picker is already active", null);
                            return;
                        }
                        cVar.f10619b = result;
                        Intent intent = new Intent("android.intent.action.CREATE_DOCUMENT");
                        intent.addCategory("android.intent.category.OPENABLE");
                        if (strValueOf != null && strValueOf.length() != 0) {
                            intent.putExtra("android.intent.extra.TITLE", strValueOf);
                        }
                        cVar.f10626i = bArr;
                        if (!"dir".equals(strA)) {
                            try {
                                intent.setType(f.g(strValueOf, bArr));
                            } catch (Throwable th) {
                                intent.setType("*/*");
                                Log.e("FilePickerDelegate", "Failed to detect mime type. " + th);
                            }
                        }
                        if (str2 != null && str2.length() != 0) {
                            intent.putExtra("android.provider.extra.INITIAL_URI", Uri.parse(str2));
                        }
                        Activity activity2 = cVar.f10618a;
                        if (intent.resolveActivity(activity2.getPackageManager()) != null) {
                            c.f10615j.getClass();
                            activity2.startActivityForResult(intent, c.f10617l);
                            return;
                        } else {
                            Log.e("FilePickerDelegate", "Can't find a valid activity to handle the request. Make sure you've a file explorer installed.");
                            cVar.b("invalid_format_type", "Can't handle the provided file type.");
                            return;
                        }
                    }
                    return;
                }
            } else if (str.equals("custom")) {
                f fVar2 = f.f10638a;
                Object obj3 = map != null ? map.get("allowedExtensions") : null;
                fVar2.getClass();
                ArrayList arrayListH = f.h((ArrayList) obj3);
                c cVar2 = this.f10629b;
                if (cVar2 != null) {
                    f.k(cVar2, a.a(aVar, str), (Boolean) (map != null ? map.get("allowMultipleSelection") : null), (Boolean) (map != null ? map.get("withData") : null), arrayListH, (Integer) (map != null ? map.get("compressionQuality") : null), result);
                    return;
                }
                return;
            }
        }
        Intrinsics.c(str);
        String strA2 = a.a(aVar, str);
        if (strA2 == null) {
            result.notImplemented();
            return;
        }
        c cVar3 = this.f10629b;
        if (cVar3 != null) {
            f fVar3 = f.f10638a;
            Boolean bool = (Boolean) (map != null ? map.get("allowMultipleSelection") : null);
            Boolean bool2 = (Boolean) (map != null ? map.get("withData") : null);
            Object obj4 = map != null ? map.get("allowedExtensions") : null;
            fVar3.getClass();
            f.k(cVar3, strA2, bool, bool2, f.h((ArrayList) obj4), (Integer) (map != null ? map.get("compressionQuality") : null), result);
        }
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public final void onReattachedToActivityForConfigChanges(@NotNull ActivityPluginBinding binding) {
        Intrinsics.checkNotNullParameter(binding, "binding");
        onAttachedToActivity(binding);
    }
}
