package io.flutter.plugins.firebase.crashlytics;

import A3.d;
import Cc.b;
import Cc.c;
import Cc.g;
import Cc.i;
import Cc.j;
import W5.C1246k;
import W5.K;
import W5.m;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import com.google.android.gms.tasks.Task;
import com.google.firebase.crashlytics.FirebaseCrashlytics;
import com.google.firebase.crashlytics.internal.common.B;
import com.google.firebase.crashlytics.internal.common.RunnableC2455x;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugin.common.EventChannel;
import io.flutter.plugins.firebase.core.FlutterFirebasePlugin;
import io.flutter.plugins.firebase.core.FlutterFirebasePluginRegistry;
import io.flutter.plugins.firebase.crashlytics.FlutterFirebaseCrashlyticsPlugin;
import io.flutter.plugins.firebase.crashlytics.generated.CrashlyticsStackFrame;
import io.flutter.plugins.firebase.crashlytics.generated.FirebaseCrashlyticsHostApi;
import io.flutter.plugins.firebase.crashlytics.generated.RecordErrorRequest;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import kotlin.Result;
import kotlin.q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p277r7.e;
import p293s7.f;

/* JADX INFO: compiled from: FlutterFirebaseCrashlyticsPlugin.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u009c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 H2\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0001HB\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\bH\u0002J\u0010\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0014H\u0016J\u001d\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\bH\u0001¢\u0006\u0002\b\u0017J\u0010\u0010\u0018\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0014H\u0016J\"\u0010\u0019\u001a\u00020\u00102\u0018\u0010\u001a\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001d0\u001c\u0012\u0004\u0012\u00020\u00100\u001bH\u0016J\"\u0010\u001e\u001a\u00020\u00102\u0018\u0010\u001a\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u001c\u0012\u0004\u0012\u00020\u00100\u001bH\u0016J\"\u0010\u001f\u001a\u00020\u00102\u0018\u0010\u001a\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u001c\u0012\u0004\u0012\u00020\u00100\u001bH\u0016J\"\u0010 \u001a\u00020\u00102\u0018\u0010\u001a\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001d0\u001c\u0012\u0004\u0012\u00020\u00100\u001bH\u0016J*\u0010!\u001a\u00020\u00102\u0006\u0010\"\u001a\u00020#2\u0018\u0010\u001a\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u001c\u0012\u0004\u0012\u00020\u00100\u001bH\u0016J*\u0010$\u001a\u00020\u00102\u0006\u0010%\u001a\u00020&2\u0018\u0010\u001a\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u001c\u0012\u0004\u0012\u00020\u00100\u001bH\u0016J\"\u0010'\u001a\u00020\u00102\u0018\u0010\u001a\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u001c\u0012\u0004\u0012\u00020\u00100\u001bH\u0016J*\u0010(\u001a\u00020\u00102\u0006\u0010)\u001a\u00020\u001d2\u0018\u0010\u001a\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001d0\u001c\u0012\u0004\u0012\u00020\u00100\u001bH\u0016J*\u0010*\u001a\u00020\u00102\u0006\u0010+\u001a\u00020&2\u0018\u0010\u001a\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u001c\u0012\u0004\u0012\u00020\u00100\u001bH\u0016J2\u0010,\u001a\u00020\u00102\u0006\u0010-\u001a\u00020&2\u0006\u0010.\u001a\u00020&2\u0018\u0010\u001a\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u001c\u0012\u0004\u0012\u00020\u00100\u001bH\u0016J8\u0010/\u001a\u00020\u0010\"\u0004\b\u0000\u001002\u0018\u0010\u001a\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u0002H00\u001c\u0012\u0004\u0012\u00020\u00100\u001b2\u000e\u00101\u001a\n\u0018\u000102j\u0004\u0018\u0001`3H\u0002J\u0012\u00104\u001a\u0004\u0018\u0001052\u0006\u00106\u001a\u000207H\u0002J\u0010\u00108\u001a\u0002092\u0006\u0010\u0016\u001a\u00020\u000eH\u0002J\u0010\u0010:\u001a\u00020\u001d2\u0006\u0010;\u001a\u00020<H\u0002J\"\u0010=\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020@0?0>2\u0006\u0010A\u001a\u00020<H\u0016J\u000e\u0010B\u001a\b\u0012\u0004\u0012\u00020C0>H\u0016J\u001a\u0010D\u001a\u00020\u00102\b\u0010E\u001a\u0004\u0018\u00010@2\u0006\u0010F\u001a\u00020\fH\u0016J\u0012\u0010G\u001a\u00020\u00102\b\u0010E\u001a\u0004\u0018\u00010@H\u0016R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082.¢\u0006\u0002\n\u0000¨\u0006I"}, d2 = {"Lio/flutter/plugins/firebase/crashlytics/FlutterFirebaseCrashlyticsPlugin;", "Lio/flutter/plugins/firebase/core/FlutterFirebasePlugin;", "Lio/flutter/embedding/engine/plugins/FlutterPlugin;", "Lio/flutter/plugins/firebase/crashlytics/generated/FirebaseCrashlyticsHostApi;", "Lio/flutter/plugin/common/EventChannel$StreamHandler;", "<init>", "()V", "binaryMessenger", "Lio/flutter/plugin/common/BinaryMessenger;", "testEventChannel", "Lio/flutter/plugin/common/EventChannel;", "testEventSink", "Lio/flutter/plugin/common/EventChannel$EventSink;", "applicationContext", "Landroid/content/Context;", "initInstance", "", "messenger", "onAttachedToEngine", "binding", "Lio/flutter/embedding/engine/plugins/FlutterPlugin$FlutterPluginBinding;", "attachToEngine", "context", "attachToEngine$firebase_crashlytics_release", "onDetachedFromEngine", "checkForUnsentReports", "callback", "Lkotlin/Function1;", "Lkotlin/Result;", "", CrashHianalyticsData.EVENT_ID_CRASH, "deleteUnsentReports", Constants.DID_CRASH_ON_PREVIOUS_EXECUTION, "recordError", "request", "Lio/flutter/plugins/firebase/crashlytics/generated/RecordErrorRequest;", "log", "message", "", "sendUnsentReports", "setCrashlyticsCollectionEnabled", "enabled", "setUserIdentifier", Constants.IDENTIFIER, "setCustomKey", Constants.KEY, "value", "handleFailure", "T", Constants.EXCEPTION, "Ljava/lang/Exception;", "Lkotlin/Exception;", "generateStackTraceElement", "Ljava/lang/StackTraceElement;", "errorElement", "Lio/flutter/plugins/firebase/crashlytics/generated/CrashlyticsStackFrame;", "getCrashlyticsSharedPrefs", "Landroid/content/SharedPreferences;", Constants.IS_CRASHLYTICS_COLLECTION_ENABLED, "app", "Lcom/google/firebase/FirebaseApp;", "getPluginConstantsForFirebaseApp", "Lcom/google/android/gms/tasks/Task;", "", "", "firebaseApp", "didReinitializeFirebaseCore", "Ljava/lang/Void;", "onListen", "arguments", "events", "onCancel", "Companion", "firebase_crashlytics_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class FlutterFirebaseCrashlyticsPlugin implements FlutterFirebasePlugin, FlutterPlugin, FirebaseCrashlyticsHostApi, EventChannel.StreamHandler {

    @NotNull
    private static final String CHANNEL_NAME = "plugins.flutter.io/firebase_crashlytics";

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final String FIREBASE_CRASHLYTICS_COLLECTION_ENABLED = "firebase_crashlytics_collection_enabled";

    @NotNull
    public static final String TAG = "FLTFirebaseCrashlytics";

    @NotNull
    private static final String TEST_EVENT_CHANNEL_NAME = "plugins.flutter.io/firebase_crashlytics_test_stream";

    @NotNull
    private static Executor buildIdExecutor;
    private Context applicationContext;

    @Nullable
    private BinaryMessenger binaryMessenger;

    @Nullable
    private EventChannel testEventChannel;

    @Nullable
    private EventChannel.EventSink testEventSink;

    /* JADX INFO: compiled from: FlutterFirebaseCrashlyticsPlugin.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R$\u0010\t\u001a\u00020\n8\u0000@\u0000X\u0081\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\u000b\u0010\u0003\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0014"}, d2 = {"Lio/flutter/plugins/firebase/crashlytics/FlutterFirebaseCrashlyticsPlugin$Companion;", "", "<init>", "()V", "TAG", "", "CHANNEL_NAME", "TEST_EVENT_CHANNEL_NAME", "FIREBASE_CRASHLYTICS_COLLECTION_ENABLED", "buildIdExecutor", "Ljava/util/concurrent/Executor;", "getBuildIdExecutor$firebase_crashlytics_release$annotations", "getBuildIdExecutor$firebase_crashlytics_release", "()Ljava/util/concurrent/Executor;", "setBuildIdExecutor$firebase_crashlytics_release", "(Ljava/util/concurrent/Executor;)V", "readCrashlyticsDataCollectionEnabledFromManifest", "", "applicationContext", "Landroid/content/Context;", "firebase_crashlytics_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ void getBuildIdExecutor$firebase_crashlytics_release$annotations() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean readCrashlyticsDataCollectionEnabledFromManifest(Context applicationContext) {
            try {
                ApplicationInfo applicationInfo = applicationContext.getPackageManager().getApplicationInfo(applicationContext.getPackageName(), 128);
                Intrinsics.checkNotNullExpressionValue(applicationInfo, "getApplicationInfo(...)");
                Bundle bundle = applicationInfo.metaData;
                if (bundle == null || !bundle.containsKey(FlutterFirebaseCrashlyticsPlugin.FIREBASE_CRASHLYTICS_COLLECTION_ENABLED)) {
                    return true;
                }
                return bundle.getBoolean(FlutterFirebaseCrashlyticsPlugin.FIREBASE_CRASHLYTICS_COLLECTION_ENABLED);
            } catch (PackageManager.NameNotFoundException e10) {
                f.f35828b.c("Could not read data collection permission from manifest", e10);
                return true;
            }
        }

        @NotNull
        public final Executor getBuildIdExecutor$firebase_crashlytics_release() {
            return FlutterFirebaseCrashlyticsPlugin.buildIdExecutor;
        }

        public final void setBuildIdExecutor$firebase_crashlytics_release(@NotNull Executor executor) {
            Intrinsics.checkNotNullParameter(executor, "<set-?>");
            FlutterFirebaseCrashlyticsPlugin.buildIdExecutor = executor;
        }
    }

    static {
        ExecutorService cachedThreadPool = FlutterFirebasePlugin.cachedThreadPool;
        Intrinsics.checkNotNullExpressionValue(cachedThreadPool, "cachedThreadPool");
        buildIdExecutor = cachedThreadPool;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void attachToEngine$lambda$0(Context context) {
        ElfBuildIdReader.INSTANCE.cachedBuildId(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void checkForUnsentReports$lambda$0(Function1 function1, FlutterFirebaseCrashlyticsPlugin flutterFirebaseCrashlyticsPlugin) {
        try {
            function1.invoke(Result.a((Boolean) m.a(FirebaseCrashlytics.getInstance().checkForUnsentReports())));
        } catch (Exception e10) {
            flutterFirebaseCrashlyticsPlugin.handleFailure(function1, e10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void crash$lambda$0() {
        throw new FirebaseCrashlyticsTestCrash();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void deleteUnsentReports$lambda$0(Function1 function1, FlutterFirebaseCrashlyticsPlugin flutterFirebaseCrashlyticsPlugin) {
        try {
            FirebaseCrashlytics.getInstance().deleteUnsentReports();
            Result.a aVar = Result.f10350b;
            function1.invoke(Result.a(Unit.f31176a));
        } catch (Exception e10) {
            flutterFirebaseCrashlyticsPlugin.handleFailure(function1, e10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void didCrashOnPreviousExecution$lambda$0(Function1 function1, FlutterFirebaseCrashlyticsPlugin flutterFirebaseCrashlyticsPlugin) {
        try {
            boolean zDidCrashOnPreviousExecution = FirebaseCrashlytics.getInstance().didCrashOnPreviousExecution();
            Result.a aVar = Result.f10350b;
            function1.invoke(Result.a(Boolean.valueOf(zDidCrashOnPreviousExecution)));
        } catch (Exception e10) {
            flutterFirebaseCrashlyticsPlugin.handleFailure(function1, e10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void didReinitializeFirebaseCore$lambda$0(C1246k c1246k) {
        try {
            c1246k.b(null);
        } catch (Exception e10) {
            c1246k.a(e10);
        }
    }

    private final StackTraceElement generateStackTraceElement(CrashlyticsStackFrame errorElement) {
        try {
            String className = errorElement.getClassName();
            if (className == null) {
                className = "";
            }
            return new StackTraceElement(className, errorElement.getMethod(), errorElement.getFile(), Integer.parseInt(errorElement.getLine()));
        } catch (Exception unused) {
            Log.e(TAG, "Unable to generate stack trace element from Dart error.");
            return null;
        }
    }

    private final SharedPreferences getCrashlyticsSharedPrefs(Context context) {
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.google.firebase.crashlytics", 0);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
        return sharedPreferences;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getPluginConstantsForFirebaseApp$lambda$0(p183l7.f fVar, FlutterFirebaseCrashlyticsPlugin flutterFirebaseCrashlyticsPlugin, C1246k c1246k) {
        try {
            HashMap map = new HashMap();
            if (Intrinsics.a(fVar.getName(), "[DEFAULT]")) {
                p183l7.f fVarE = p183l7.f.e();
                Intrinsics.checkNotNullExpressionValue(fVarE, "getInstance(...)");
                map.put(Constants.IS_CRASHLYTICS_COLLECTION_ENABLED, Boolean.valueOf(flutterFirebaseCrashlyticsPlugin.isCrashlyticsCollectionEnabled(fVarE)));
            }
            c1246k.b(map);
        } catch (Exception e10) {
            c1246k.a(e10);
        }
    }

    private final <T> void handleFailure(Function1<? super Result<? extends T>, Unit> callback, Exception exception) {
        String message;
        if (exception == null || (message = exception.getMessage()) == null) {
            message = "An unknown error occurred";
        }
        Result.a aVar = Result.f10350b;
        callback.invoke(Result.a(q.a(new io.flutter.plugins.firebase.crashlytics.generated.FlutterError("firebase_crashlytics", message, null))));
    }

    private final void initInstance(BinaryMessenger messenger) {
        FlutterFirebasePluginRegistry.registerPlugin(CHANNEL_NAME, this);
        this.binaryMessenger = messenger;
        FirebaseCrashlyticsHostApi.Companion.setUp$default(FirebaseCrashlyticsHostApi.INSTANCE, messenger, this, null, 4, null);
        EventChannel eventChannel = new EventChannel(messenger, TEST_EVENT_CHANNEL_NAME);
        eventChannel.setStreamHandler(this);
        this.testEventChannel = eventChannel;
    }

    private final boolean isCrashlyticsCollectionEnabled(p183l7.f fVar) {
        fVar.a();
        Context context = fVar.f33069a;
        Intrinsics.checkNotNullExpressionValue(context, "getApplicationContext(...)");
        SharedPreferences crashlyticsSharedPrefs = getCrashlyticsSharedPrefs(context);
        if (crashlyticsSharedPrefs.contains(FIREBASE_CRASHLYTICS_COLLECTION_ENABLED)) {
            return crashlyticsSharedPrefs.getBoolean(FIREBASE_CRASHLYTICS_COLLECTION_ENABLED, true);
        }
        Companion companion = INSTANCE;
        fVar.a();
        Intrinsics.checkNotNullExpressionValue(context, "getApplicationContext(...)");
        boolean crashlyticsDataCollectionEnabledFromManifest = companion.readCrashlyticsDataCollectionEnabledFromManifest(context);
        FirebaseCrashlytics.getInstance().setCrashlyticsCollectionEnabled(crashlyticsDataCollectionEnabledFromManifest);
        return crashlyticsDataCollectionEnabledFromManifest;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void log$lambda$0(String str, Function1 function1, FlutterFirebaseCrashlyticsPlugin flutterFirebaseCrashlyticsPlugin) {
        try {
            FirebaseCrashlytics.getInstance().log(str);
            Result.a aVar = Result.f10350b;
            function1.invoke(Result.a(Unit.f31176a));
        } catch (Exception e10) {
            flutterFirebaseCrashlyticsPlugin.handleFailure(function1, e10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void recordError$lambda$0(RecordErrorRequest recordErrorRequest, FlutterFirebaseCrashlyticsPlugin flutterFirebaseCrashlyticsPlugin, Function1 function1, Handler handler) {
        FlutterError flutterError;
        try {
            FirebaseCrashlytics firebaseCrashlytics = FirebaseCrashlytics.getInstance();
            Intrinsics.checkNotNullExpressionValue(firebaseCrashlytics, "getInstance(...)");
            String exception = recordErrorRequest.getException();
            String reason = recordErrorRequest.getReason();
            String information = recordErrorRequest.getInformation();
            boolean fatal = recordErrorRequest.getFatal();
            String buildId = recordErrorRequest.getBuildId();
            List<String> loadingUnits = recordErrorRequest.getLoadingUnits();
            ElfBuildIdReader.Companion companion = ElfBuildIdReader.INSTANCE;
            Context context = flutterFirebaseCrashlyticsPlugin.applicationContext;
            if (context == null) {
                Intrinsics.l("applicationContext");
                throw null;
            }
            String strCachedBuildId = companion.cachedBuildId(context);
            if (strCachedBuildId != null) {
                buildId = strCachedBuildId;
            }
            if (buildId.length() > 0) {
                e.f35669a.getClass();
                Intrinsics.checkNotNullParameter(buildId, "buildId");
                B b10 = FirebaseCrashlytics.getInstance().f21472a;
                b10.f21491p.f36690a.a(new RunnableC2455x(b10, "com.crashlytics.flutter.build-id.0", buildId, 1));
            }
            e.f35669a.getClass();
            e.a.b(loadingUnits);
            if (reason != null) {
                String strConcat = "thrown ".concat(reason);
                EventChannel.EventSink eventSink = flutterFirebaseCrashlyticsPlugin.testEventSink;
                if (eventSink != null) {
                    handler.post(new d(2, eventSink, strConcat));
                }
                firebaseCrashlytics.setCustomKey(Constants.FLUTTER_ERROR_REASON, strConcat);
                flutterError = new FlutterError(exception + ". Error thrown " + reason + ".");
            } else {
                flutterError = new FlutterError(exception);
            }
            firebaseCrashlytics.setCustomKey(Constants.FLUTTER_ERROR_EXCEPTION, exception);
            List<CrashlyticsStackFrame> stackTraceElements = recordErrorRequest.getStackTraceElements();
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = stackTraceElements.iterator();
            while (it.hasNext()) {
                StackTraceElement stackTraceElementGenerateStackTraceElement = flutterFirebaseCrashlyticsPlugin.generateStackTraceElement((CrashlyticsStackFrame) it.next());
                if (stackTraceElementGenerateStackTraceElement != null) {
                    arrayList.add(stackTraceElementGenerateStackTraceElement);
                }
            }
            flutterError.setStackTrace((StackTraceElement[]) arrayList.toArray(new StackTraceElement[0]));
            if (information.length() > 0) {
                firebaseCrashlytics.log(information);
            }
            if (fatal) {
                e.f35669a.getClass();
                e.a.a(flutterError);
            } else {
                firebaseCrashlytics.recordException(flutterError);
            }
            Result.a aVar = Result.f10350b;
            function1.invoke(Result.a(Unit.f31176a));
        } catch (Exception e10) {
            flutterFirebaseCrashlyticsPlugin.handleFailure(function1, e10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void sendUnsentReports$lambda$0(Function1 function1, FlutterFirebaseCrashlyticsPlugin flutterFirebaseCrashlyticsPlugin) {
        try {
            FirebaseCrashlytics.getInstance().sendUnsentReports();
            Result.a aVar = Result.f10350b;
            function1.invoke(Result.a(Unit.f31176a));
        } catch (Exception e10) {
            flutterFirebaseCrashlyticsPlugin.handleFailure(function1, e10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setCrashlyticsCollectionEnabled$lambda$0(boolean z10, Function1 function1, FlutterFirebaseCrashlyticsPlugin flutterFirebaseCrashlyticsPlugin) {
        try {
            FirebaseCrashlytics.getInstance().setCrashlyticsCollectionEnabled(z10);
            Result.a aVar = Result.f10350b;
            p183l7.f fVarE = p183l7.f.e();
            Intrinsics.checkNotNullExpressionValue(fVarE, "getInstance(...)");
            function1.invoke(Result.a(Boolean.valueOf(flutterFirebaseCrashlyticsPlugin.isCrashlyticsCollectionEnabled(fVarE))));
        } catch (Exception e10) {
            flutterFirebaseCrashlyticsPlugin.handleFailure(function1, e10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setCustomKey$lambda$0(String str, String str2, Function1 function1, FlutterFirebaseCrashlyticsPlugin flutterFirebaseCrashlyticsPlugin) {
        try {
            FirebaseCrashlytics.getInstance().setCustomKey(str, str2);
            Result.a aVar = Result.f10350b;
            function1.invoke(Result.a(Unit.f31176a));
        } catch (Exception e10) {
            flutterFirebaseCrashlyticsPlugin.handleFailure(function1, e10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setUserIdentifier$lambda$0(String str, Function1 function1, FlutterFirebaseCrashlyticsPlugin flutterFirebaseCrashlyticsPlugin) {
        try {
            FirebaseCrashlytics.getInstance().setUserId(str);
            Result.a aVar = Result.f10350b;
            function1.invoke(Result.a(Unit.f31176a));
        } catch (Exception e10) {
            flutterFirebaseCrashlyticsPlugin.handleFailure(function1, e10);
        }
    }

    public final void attachToEngine$firebase_crashlytics_release(@NotNull Context context, @NotNull BinaryMessenger messenger) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(messenger, "messenger");
        this.applicationContext = context;
        initInstance(messenger);
        buildIdExecutor.execute(new Cc.f(context, 0));
    }

    @Override // io.flutter.plugins.firebase.crashlytics.generated.FirebaseCrashlyticsHostApi
    public void checkForUnsentReports(@NotNull Function1<? super Result<Boolean>, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        FlutterFirebasePlugin.cachedThreadPool.execute(new c(callback, this, 1));
    }

    @Override // io.flutter.plugins.firebase.crashlytics.generated.FirebaseCrashlyticsHostApi
    public void crash(@NotNull Function1<? super Result<Unit>, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        Looper looperMyLooper = Looper.myLooper();
        Intrinsics.c(looperMyLooper);
        new Handler(looperMyLooper).postDelayed(new Cc.d(0), 50L);
    }

    @Override // io.flutter.plugins.firebase.crashlytics.generated.FirebaseCrashlyticsHostApi
    public void deleteUnsentReports(@NotNull Function1<? super Result<Unit>, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        FlutterFirebasePlugin.cachedThreadPool.execute(new c(callback, this, 0));
    }

    @Override // io.flutter.plugins.firebase.crashlytics.generated.FirebaseCrashlyticsHostApi
    public void didCrashOnPreviousExecution(@NotNull Function1<? super Result<Boolean>, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        FlutterFirebasePlugin.cachedThreadPool.execute(new c(callback, this, 2));
    }

    @Override // io.flutter.plugins.firebase.core.FlutterFirebasePlugin
    @NotNull
    public Task<Void> didReinitializeFirebaseCore() {
        C1246k c1246k = new C1246k();
        FlutterFirebasePlugin.cachedThreadPool.execute(new j(0, c1246k));
        K k10 = c1246k.f8920a;
        Intrinsics.checkNotNullExpressionValue(k10, "getTask(...)");
        return k10;
    }

    @Override // io.flutter.plugins.firebase.core.FlutterFirebasePlugin
    @NotNull
    public Task<Map<String, Object>> getPluginConstantsForFirebaseApp(@NotNull p183l7.f firebaseApp) {
        Intrinsics.checkNotNullParameter(firebaseApp, "firebaseApp");
        C1246k c1246k = new C1246k();
        FlutterFirebasePlugin.cachedThreadPool.execute(new g(0, firebaseApp, this, c1246k));
        K k10 = c1246k.f8920a;
        Intrinsics.checkNotNullExpressionValue(k10, "getTask(...)");
        return k10;
    }

    @Override // io.flutter.plugins.firebase.crashlytics.generated.FirebaseCrashlyticsHostApi
    public void log(@NotNull String message, @NotNull Function1<? super Result<Unit>, Unit> callback) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(callback, "callback");
        FlutterFirebasePlugin.cachedThreadPool.execute(new b(message, callback, this, 1));
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onAttachedToEngine(@NotNull FlutterPlugin.FlutterPluginBinding binding) {
        Intrinsics.checkNotNullParameter(binding, "binding");
        Context applicationContext = binding.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        BinaryMessenger binaryMessenger = binding.getBinaryMessenger();
        Intrinsics.checkNotNullExpressionValue(binaryMessenger, "getBinaryMessenger(...)");
        attachToEngine$firebase_crashlytics_release(applicationContext, binaryMessenger);
    }

    @Override // io.flutter.plugin.common.EventChannel.StreamHandler
    public void onCancel(@Nullable Object arguments) {
        this.testEventSink = null;
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onDetachedFromEngine(@NotNull FlutterPlugin.FlutterPluginBinding binding) {
        Intrinsics.checkNotNullParameter(binding, "binding");
        FirebaseCrashlyticsHostApi.Companion companion = FirebaseCrashlyticsHostApi.INSTANCE;
        BinaryMessenger binaryMessenger = binding.getBinaryMessenger();
        Intrinsics.checkNotNullExpressionValue(binaryMessenger, "getBinaryMessenger(...)");
        FirebaseCrashlyticsHostApi.Companion.setUp$default(companion, binaryMessenger, null, null, 4, null);
        this.binaryMessenger = null;
        EventChannel eventChannel = this.testEventChannel;
        if (eventChannel != null) {
            eventChannel.setStreamHandler(null);
        }
        this.testEventChannel = null;
    }

    @Override // io.flutter.plugin.common.EventChannel.StreamHandler
    public void onListen(@Nullable Object arguments, @NotNull EventChannel.EventSink events) {
        Intrinsics.checkNotNullParameter(events, "events");
        this.testEventSink = events;
    }

    @Override // io.flutter.plugins.firebase.crashlytics.generated.FirebaseCrashlyticsHostApi
    public void recordError(@NotNull RecordErrorRequest request, @NotNull Function1<? super Result<Unit>, Unit> callback) {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(callback, "callback");
        FlutterFirebasePlugin.cachedThreadPool.execute(new i(request, this, callback, new Handler(Looper.getMainLooper()), 0));
    }

    @Override // io.flutter.plugins.firebase.crashlytics.generated.FirebaseCrashlyticsHostApi
    public void sendUnsentReports(@NotNull Function1<? super Result<Unit>, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        FlutterFirebasePlugin.cachedThreadPool.execute(new d(1, callback, this));
    }

    @Override // io.flutter.plugins.firebase.crashlytics.generated.FirebaseCrashlyticsHostApi
    public void setCrashlyticsCollectionEnabled(final boolean enabled, @NotNull final Function1<? super Result<Boolean>, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        FlutterFirebasePlugin.cachedThreadPool.execute(new Runnable() { // from class: Cc.h
            @Override // java.lang.Runnable
            public final void run() {
                FlutterFirebaseCrashlyticsPlugin.setCrashlyticsCollectionEnabled$lambda$0(enabled, callback, this);
            }
        });
    }

    @Override // io.flutter.plugins.firebase.crashlytics.generated.FirebaseCrashlyticsHostApi
    public void setCustomKey(@NotNull String key, @NotNull String value, @NotNull Function1<? super Result<Unit>, Unit> callback) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(callback, "callback");
        FlutterFirebasePlugin.cachedThreadPool.execute(new Cc.e(key, value, callback, this, 0));
    }

    @Override // io.flutter.plugins.firebase.crashlytics.generated.FirebaseCrashlyticsHostApi
    public void setUserIdentifier(@NotNull String identifier, @NotNull Function1<? super Result<Unit>, Unit> callback) {
        Intrinsics.checkNotNullParameter(identifier, "identifier");
        Intrinsics.checkNotNullParameter(callback, "callback");
        FlutterFirebasePlugin.cachedThreadPool.execute(new b(identifier, callback, this, 0));
    }
}
