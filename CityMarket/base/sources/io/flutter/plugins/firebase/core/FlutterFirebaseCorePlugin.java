package io.flutter.plugins.firebase.core;

import B.r;
import K3.b;
import O.RunnableC0950a;
import W5.C1246k;
import W5.K;
import W5.m;
import android.content.Context;
import android.os.Looper;
import com.google.android.gms.tasks.Task;
import com.google.firebase.crashlytics.internal.common.RunnableC2457z;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.plugin.common.BinaryMessenger;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.collections.I;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.Intrinsics;
import p183l7.f;
import p183l7.k;
import p259q5.ComponentCallbacks2C3185c;

/* JADX INFO: compiled from: FlutterFirebaseCorePlugin.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0006\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0016J\u0010\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0016J\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0002J\u0016\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00150\u00142\u0006\u0010\u0016\u001a\u00020\u0017H\u0002J6\u0010\u0018\u001a\u00020\u000b\"\u0004\b\u0000\u0010\u00192\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u0002H\u00190\u001b2\u0018\u0010\u001c\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00190\u001e\u0012\u0004\u0012\u00020\u000b0\u001dH\u0002J2\u0010\u001f\u001a\u00020\u000b2\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\u00102\u0018\u0010\u001c\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u001e\u0012\u0004\u0012\u00020\u000b0\u001dH\u0016J(\u0010#\u001a\u00020\u000b2\u001e\u0010\u001c\u001a\u001a\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150$0\u001e\u0012\u0004\u0012\u00020\u000b0\u001dH\u0016J\"\u0010%\u001a\u00020\u000b2\u0018\u0010\u001c\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u001e\u0012\u0004\u0012\u00020\u000b0\u001dH\u0016J2\u0010&\u001a\u00020\u000b2\u0006\u0010 \u001a\u00020!2\u0006\u0010'\u001a\u00020\t2\u0018\u0010\u001c\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\u001e\u0012\u0004\u0012\u00020\u000b0\u001dH\u0016J2\u0010(\u001a\u00020\u000b2\u0006\u0010 \u001a\u00020!2\u0006\u0010'\u001a\u00020\t2\u0018\u0010\u001c\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\u001e\u0012\u0004\u0012\u00020\u000b0\u001dH\u0016J*\u0010)\u001a\u00020\u000b2\u0006\u0010 \u001a\u00020!2\u0018\u0010\u001c\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\u001e\u0012\u0004\u0012\u00020\u000b0\u001dH\u0016R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006*"}, d2 = {"Lio/flutter/plugins/firebase/core/FlutterFirebaseCorePlugin;", "Lio/flutter/embedding/engine/plugins/FlutterPlugin;", "Lio/flutter/plugins/firebase/core/FirebaseCoreHostApi;", "Lio/flutter/plugins/firebase/core/FirebaseAppHostApi;", "<init>", "()V", "applicationContext", "Landroid/content/Context;", "coreInitialized", "", "onAttachedToEngine", "", "binding", "Lio/flutter/embedding/engine/plugins/FlutterPlugin$FlutterPluginBinding;", "onDetachedFromEngine", "firebaseOptionsToPigeon", "Lio/flutter/plugins/firebase/core/CoreFirebaseOptions;", "options", "Lcom/google/firebase/FirebaseOptions;", "firebaseAppToPigeon", "Lcom/google/android/gms/tasks/Task;", "Lio/flutter/plugins/firebase/core/CoreInitializeResponse;", "firebaseApp", "Lcom/google/firebase/FirebaseApp;", "listenToResponse", "T", "taskCompletionSource", "Lcom/google/android/gms/tasks/TaskCompletionSource;", "callback", "Lkotlin/Function1;", "Lkotlin/Result;", "initializeApp", "appName", "", "initializeAppRequest", "initializeCore", "", "optionsFromResource", "setAutomaticDataCollectionEnabled", "enabled", "setAutomaticResourceManagementEnabled", "delete", "firebase_core_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class FlutterFirebaseCorePlugin implements FlutterPlugin, FirebaseCoreHostApi, FirebaseAppHostApi {

    @Nullable
    private Context applicationContext;
    private boolean coreInitialized;

    /* JADX INFO: Access modifiers changed from: private */
    public static final void delete$lambda$0(String str, C1246k c1246k) {
        try {
            f fVarF = f.f(str);
            Intrinsics.checkNotNullExpressionValue(fVarF, "getInstance(...)");
            fVarF.b();
            c1246k.b(Unit.f31176a);
        } catch (IllegalStateException unused) {
            c1246k.b(Unit.f31176a);
        } catch (Exception e10) {
            c1246k.a(e10);
        }
    }

    private final Task<CoreInitializeResponse> firebaseAppToPigeon(f fVar) {
        C1246k c1246k = new C1246k();
        FlutterFirebasePlugin.cachedThreadPool.execute(new b(6, fVar, c1246k, this));
        K k10 = c1246k.f8920a;
        Intrinsics.checkNotNullExpressionValue(k10, "getTask(...)");
        return k10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void firebaseAppToPigeon$lambda$0(f fVar, C1246k c1246k, FlutterFirebaseCorePlugin flutterFirebaseCorePlugin) {
        try {
            Map mapF = (Map) m.a(FlutterFirebasePluginRegistry.getPluginConstantsForFirebaseApp(fVar));
            if (mapF == null) {
                mapF = I.f();
            }
            HashMap map = new HashMap(mapF.size());
            for (Map.Entry entry : mapF.entrySet()) {
                map.put((String) entry.getKey(), entry.getValue());
            }
            String name = fVar.getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            fVar.a();
            k kVar = fVar.f33071c;
            Intrinsics.checkNotNullExpressionValue(kVar, "getOptions(...)");
            c1246k.b(new CoreInitializeResponse(name, flutterFirebaseCorePlugin.firebaseOptionsToPigeon(kVar), Boolean.valueOf(fVar.k()), map));
        } catch (Exception e10) {
            c1246k.a(e10);
        }
    }

    private final CoreFirebaseOptions firebaseOptionsToPigeon(k kVar) {
        String str = kVar.f33084a;
        String str2 = str == null ? "" : str;
        String str3 = kVar.f33085b;
        Intrinsics.checkNotNullExpressionValue(str3, "getApplicationId(...)");
        String str4 = kVar.f33088e;
        String str5 = str4 == null ? "" : str4;
        String str6 = kVar.f33091h;
        return new CoreFirebaseOptions(str2, str3, str5, str6 == null ? "" : str6, null, kVar.f33086c, kVar.f33089f, null, kVar.f33087d, null, null, null, null, null, 16016, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initializeApp$lambda$0(Context context, CoreFirebaseOptions coreFirebaseOptions, String str, C1246k c1246k, FlutterFirebaseCorePlugin flutterFirebaseCorePlugin) {
        try {
            if (context == null) {
                throw new IllegalStateException("FlutterFirebaseCorePlugin is not attached to an engine");
            }
            k.b bVar = new k.b();
            bVar.b(coreFirebaseOptions.getApiKey());
            bVar.c(coreFirebaseOptions.getAppId());
            bVar.f33094c = coreFirebaseOptions.getDatabaseURL();
            bVar.f33096e = coreFirebaseOptions.getMessagingSenderId();
            bVar.f33099h = coreFirebaseOptions.getProjectId();
            bVar.f33097f = coreFirebaseOptions.getStorageBucket();
            bVar.f33095d = coreFirebaseOptions.getTrackingId();
            k kVarA = bVar.a();
            Intrinsics.checkNotNullExpressionValue(kVarA, "build(...)");
            try {
                Looper.prepare();
            } catch (Exception unused) {
            }
            String authDomain = coreFirebaseOptions.getAuthDomain();
            if (authDomain != null) {
                Map<String, String> customAuthDomain = FlutterFirebasePlugin.customAuthDomain;
                Intrinsics.checkNotNullExpressionValue(customAuthDomain, "customAuthDomain");
                customAuthDomain.put(str, authDomain);
            }
            f fVarJ = f.j(context, str, kVarA);
            Intrinsics.checkNotNullExpressionValue(fVarJ, "initializeApp(...)");
            c1246k.b(m.a(flutterFirebaseCorePlugin.firebaseAppToPigeon(fVarJ)));
        } catch (Exception e10) {
            c1246k.a(e10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initializeCore$lambda$0(Context context, FlutterFirebaseCorePlugin flutterFirebaseCorePlugin, C1246k c1246k) {
        try {
            if (context == null) {
                throw new IllegalStateException("FlutterFirebaseCorePlugin is not attached to an engine");
            }
            if (flutterFirebaseCorePlugin.coreInitialized) {
                m.a(FlutterFirebasePluginRegistry.didReinitializeFirebaseCore());
            } else {
                flutterFirebaseCorePlugin.coreInitialized = true;
            }
            List<f> apps = f.getApps(context);
            Intrinsics.checkNotNullExpressionValue(apps, "getApps(...)");
            ArrayList arrayList = new ArrayList(apps.size());
            for (f fVar : apps) {
                Intrinsics.c(fVar);
                arrayList.add(m.a(flutterFirebaseCorePlugin.firebaseAppToPigeon(fVar)));
            }
            c1246k.b(arrayList);
        } catch (Exception e10) {
            c1246k.a(e10);
        }
    }

    private final <T> void listenToResponse(C1246k<T> c1246k, Function1<? super Result<? extends T>, Unit> function1) {
        c1246k.f8920a.addOnCompleteListener(new r(function1, 27));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void listenToResponse$lambda$0(Function1 function1, Task task) {
        Intrinsics.checkNotNullParameter(task, "task");
        if (task.isSuccessful()) {
            Result.a aVar = Result.f10350b;
            function1.invoke(Result.a(task.getResult()));
            return;
        }
        Result.a aVar2 = Result.f10350b;
        Exception exception = task.getException();
        if (exception == null) {
            exception = new Exception("Unknown error");
        }
        function1.invoke(Result.a(q.a(exception)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void optionsFromResource$lambda$0(Context context, C1246k c1246k, FlutterFirebaseCorePlugin flutterFirebaseCorePlugin) {
        try {
            if (context == null) {
                throw new IllegalStateException("FlutterFirebaseCorePlugin is not attached to an engine");
            }
            k kVarA = k.a(context);
            if (kVarA == null) {
                c1246k.a(new Exception("Failed to load FirebaseOptions from resource. Check that you have defined values.xml correctly."));
            } else {
                c1246k.b(flutterFirebaseCorePlugin.firebaseOptionsToPigeon(kVarA));
            }
        } catch (Exception e10) {
            c1246k.a(e10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setAutomaticDataCollectionEnabled$lambda$0(String str, boolean z10, C1246k c1246k) {
        try {
            f fVarF = f.f(str);
            Intrinsics.checkNotNullExpressionValue(fVarF, "getInstance(...)");
            fVarF.m(z10);
            c1246k.b(Unit.f31176a);
        } catch (Exception e10) {
            c1246k.a(e10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setAutomaticResourceManagementEnabled$lambda$0(String str, boolean z10, C1246k c1246k) {
        try {
            f fVarF = f.f(str);
            Intrinsics.checkNotNullExpressionValue(fVarF, "getInstance(...)");
            fVarF.a();
            if (fVarF.f33073e.compareAndSet(!z10, z10)) {
                boolean z11 = ComponentCallbacks2C3185c.f35071e.f35072a.get();
                if (z10 && z11) {
                    fVarF.l(true);
                } else if (!z10 && z11) {
                    fVarF.l(false);
                }
            }
            c1246k.b(Unit.f31176a);
        } catch (Exception e10) {
            c1246k.a(e10);
        }
    }

    @Override // io.flutter.plugins.firebase.core.FirebaseAppHostApi
    public void delete(@NotNull String appName, @NotNull Function1<? super Result<Unit>, Unit> callback) {
        Intrinsics.checkNotNullParameter(appName, "appName");
        Intrinsics.checkNotNullParameter(callback, "callback");
        C1246k c1246k = new C1246k();
        FlutterFirebasePlugin.cachedThreadPool.execute(new RunnableC2457z(3, appName, c1246k));
        listenToResponse(c1246k, callback);
    }

    @Override // io.flutter.plugins.firebase.core.FirebaseCoreHostApi
    public void initializeApp(@NotNull String appName, @NotNull CoreFirebaseOptions initializeAppRequest, @NotNull Function1<? super Result<CoreInitializeResponse>, Unit> callback) {
        Intrinsics.checkNotNullParameter(appName, "appName");
        Intrinsics.checkNotNullParameter(initializeAppRequest, "initializeAppRequest");
        Intrinsics.checkNotNullParameter(callback, "callback");
        C1246k c1246k = new C1246k();
        FlutterFirebasePlugin.cachedThreadPool.execute(new p083f3.b((Object) this.applicationContext, (Object) initializeAppRequest, appName, (Object) c1246k, (Object) this, 2));
        listenToResponse(c1246k, callback);
    }

    @Override // io.flutter.plugins.firebase.core.FirebaseCoreHostApi
    public void initializeCore(@NotNull Function1<? super Result<? extends List<CoreInitializeResponse>>, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        C1246k c1246k = new C1246k();
        FlutterFirebasePlugin.cachedThreadPool.execute(new RunnableC0950a(11, this.applicationContext, this, c1246k));
        listenToResponse(c1246k, callback);
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onAttachedToEngine(@NotNull FlutterPlugin.FlutterPluginBinding binding) {
        Intrinsics.checkNotNullParameter(binding, "binding");
        FirebaseCoreHostApi.Companion companion = FirebaseCoreHostApi.INSTANCE;
        BinaryMessenger binaryMessenger = binding.getBinaryMessenger();
        Intrinsics.checkNotNullExpressionValue(binaryMessenger, "getBinaryMessenger(...)");
        FirebaseCoreHostApi.Companion.setUp$default(companion, binaryMessenger, this, null, 4, null);
        FirebaseAppHostApi.Companion companion2 = FirebaseAppHostApi.INSTANCE;
        BinaryMessenger binaryMessenger2 = binding.getBinaryMessenger();
        Intrinsics.checkNotNullExpressionValue(binaryMessenger2, "getBinaryMessenger(...)");
        FirebaseAppHostApi.Companion.setUp$default(companion2, binaryMessenger2, this, null, 4, null);
        this.applicationContext = binding.getApplicationContext();
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onDetachedFromEngine(@NotNull FlutterPlugin.FlutterPluginBinding binding) {
        Intrinsics.checkNotNullParameter(binding, "binding");
        this.applicationContext = null;
        FirebaseCoreHostApi.Companion companion = FirebaseCoreHostApi.INSTANCE;
        BinaryMessenger binaryMessenger = binding.getBinaryMessenger();
        Intrinsics.checkNotNullExpressionValue(binaryMessenger, "getBinaryMessenger(...)");
        FirebaseCoreHostApi.Companion.setUp$default(companion, binaryMessenger, null, null, 4, null);
        FirebaseAppHostApi.Companion companion2 = FirebaseAppHostApi.INSTANCE;
        BinaryMessenger binaryMessenger2 = binding.getBinaryMessenger();
        Intrinsics.checkNotNullExpressionValue(binaryMessenger2, "getBinaryMessenger(...)");
        FirebaseAppHostApi.Companion.setUp$default(companion2, binaryMessenger2, null, null, 4, null);
    }

    @Override // io.flutter.plugins.firebase.core.FirebaseCoreHostApi
    public void optionsFromResource(@NotNull Function1<? super Result<CoreFirebaseOptions>, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        C1246k c1246k = new C1246k();
        FlutterFirebasePlugin.cachedThreadPool.execute(new b(7, this.applicationContext, c1246k, this));
        listenToResponse(c1246k, callback);
    }

    @Override // io.flutter.plugins.firebase.core.FirebaseAppHostApi
    public void setAutomaticDataCollectionEnabled(@NotNull String appName, boolean enabled, @NotNull Function1<? super Result<Unit>, Unit> callback) {
        Intrinsics.checkNotNullParameter(appName, "appName");
        Intrinsics.checkNotNullParameter(callback, "callback");
        C1246k c1246k = new C1246k();
        FlutterFirebasePlugin.cachedThreadPool.execute(new a(appName, enabled, c1246k, 1));
        listenToResponse(c1246k, callback);
    }

    @Override // io.flutter.plugins.firebase.core.FirebaseAppHostApi
    public void setAutomaticResourceManagementEnabled(@NotNull String appName, boolean enabled, @NotNull Function1<? super Result<Unit>, Unit> callback) {
        Intrinsics.checkNotNullParameter(appName, "appName");
        Intrinsics.checkNotNullParameter(callback, "callback");
        C1246k c1246k = new C1246k();
        FlutterFirebasePlugin.cachedThreadPool.execute(new a(appName, enabled, c1246k, 0));
        listenToResponse(c1246k, callback);
    }
}
