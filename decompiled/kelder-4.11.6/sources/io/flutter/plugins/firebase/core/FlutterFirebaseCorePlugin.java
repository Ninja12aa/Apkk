package io.flutter.plugins.firebase.core;

import B.J;
import B.Y;
import D.RunnableC0092l0;
import X2.AbstractC0352x4;
import android.content.Context;
import android.os.Looper;
import com.google.firebase.FirebaseApp;
import com.google.firebase.FirebaseOptions;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.plugins.firebase.core.GeneratedAndroidFirebaseCore;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import k3.AbstractC1497j;
import k3.C1498k;

/* loaded from: classes.dex */
public class FlutterFirebaseCorePlugin implements FlutterPlugin, GeneratedAndroidFirebaseCore.FirebaseCoreHostApi, GeneratedAndroidFirebaseCore.FirebaseAppHostApi {
    public static Map<String, String> customAuthDomain = new HashMap();
    private Context applicationContext;
    private boolean coreInitialized = false;

    private AbstractC1497j firebaseAppToMap(FirebaseApp firebaseApp) {
        C1498k c1498k = new C1498k();
        FlutterFirebasePlugin.cachedThreadPool.execute(new RunnableC0092l0(this, firebaseApp, c1498k, 28));
        return c1498k.f10495a;
    }

    private GeneratedAndroidFirebaseCore.CoreFirebaseOptions firebaseOptionsToMap(FirebaseOptions firebaseOptions) {
        GeneratedAndroidFirebaseCore.CoreFirebaseOptions.Builder builder = new GeneratedAndroidFirebaseCore.CoreFirebaseOptions.Builder();
        builder.setApiKey(firebaseOptions.getApiKey());
        builder.setAppId(firebaseOptions.getApplicationId());
        if (firebaseOptions.getGcmSenderId() != null) {
            builder.setMessagingSenderId(firebaseOptions.getGcmSenderId());
        }
        if (firebaseOptions.getProjectId() != null) {
            builder.setProjectId(firebaseOptions.getProjectId());
        }
        builder.setDatabaseURL(firebaseOptions.getDatabaseUrl());
        builder.setStorageBucket(firebaseOptions.getStorageBucket());
        builder.setTrackingId(firebaseOptions.getGaTrackingId());
        return builder.build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$delete$8(String str, C1498k c1498k) {
        try {
            try {
                FirebaseApp.getInstance(str).delete();
            } catch (IllegalStateException unused) {
            }
            c1498k.b(null);
        } catch (Exception e6) {
            c1498k.a(e6);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$firebaseAppToMap$0(FirebaseApp firebaseApp, C1498k c1498k) {
        try {
            GeneratedAndroidFirebaseCore.CoreInitializeResponse.Builder builder = new GeneratedAndroidFirebaseCore.CoreInitializeResponse.Builder();
            builder.setName(firebaseApp.getName());
            builder.setOptions(firebaseOptionsToMap(firebaseApp.getOptions()));
            builder.setIsAutomaticDataCollectionEnabled(Boolean.valueOf(firebaseApp.isDataCollectionDefaultEnabled()));
            builder.setPluginConstants((Map) AbstractC0352x4.a(FlutterFirebasePluginRegistry.getPluginConstantsForFirebaseApp(firebaseApp)));
            c1498k.b(builder.build());
        } catch (Exception e6) {
            c1498k.a(e6);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initializeApp$3(GeneratedAndroidFirebaseCore.CoreFirebaseOptions coreFirebaseOptions, String str, C1498k c1498k) {
        try {
            FirebaseOptions build = new FirebaseOptions.Builder().setApiKey(coreFirebaseOptions.getApiKey()).setApplicationId(coreFirebaseOptions.getAppId()).setDatabaseUrl(coreFirebaseOptions.getDatabaseURL()).setGcmSenderId(coreFirebaseOptions.getMessagingSenderId()).setProjectId(coreFirebaseOptions.getProjectId()).setStorageBucket(coreFirebaseOptions.getStorageBucket()).setGaTrackingId(coreFirebaseOptions.getTrackingId()).build();
            try {
                Looper.prepare();
            } catch (Exception unused) {
            }
            if (coreFirebaseOptions.getAuthDomain() != null) {
                customAuthDomain.put(str, coreFirebaseOptions.getAuthDomain());
            }
            c1498k.b((GeneratedAndroidFirebaseCore.CoreInitializeResponse) AbstractC0352x4.a(firebaseAppToMap(FirebaseApp.initializeApp(this.applicationContext, build, str))));
        } catch (Exception e6) {
            c1498k.a(e6);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initializeCore$4(C1498k c1498k) {
        try {
            if (this.coreInitialized) {
                AbstractC0352x4.a(FlutterFirebasePluginRegistry.didReinitializeFirebaseCore());
            } else {
                this.coreInitialized = true;
            }
            List<FirebaseApp> apps = FirebaseApp.getApps(this.applicationContext);
            ArrayList arrayList = new ArrayList(apps.size());
            Iterator<FirebaseApp> it = apps.iterator();
            while (it.hasNext()) {
                arrayList.add((GeneratedAndroidFirebaseCore.CoreInitializeResponse) AbstractC0352x4.a(firebaseAppToMap(it.next())));
            }
            c1498k.b(arrayList);
        } catch (Exception e6) {
            c1498k.a(e6);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$listenToResponse$1(GeneratedAndroidFirebaseCore.Result result, AbstractC1497j abstractC1497j) {
        if (abstractC1497j.k()) {
            result.success(abstractC1497j.i());
        } else {
            result.error(abstractC1497j.h());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$listenToVoidResponse$2(GeneratedAndroidFirebaseCore.VoidResult voidResult, AbstractC1497j abstractC1497j) {
        if (abstractC1497j.k()) {
            voidResult.success();
        } else {
            voidResult.error(abstractC1497j.h());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$optionsFromResource$5(C1498k c1498k) {
        try {
            FirebaseOptions fromResource = FirebaseOptions.fromResource(this.applicationContext);
            if (fromResource == null) {
                c1498k.a(new Exception("Failed to load FirebaseOptions from resource. Check that you have defined values.xml correctly."));
            } else {
                c1498k.b(firebaseOptionsToMap(fromResource));
            }
        } catch (Exception e6) {
            c1498k.a(e6);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$setAutomaticDataCollectionEnabled$6(String str, Boolean bool, C1498k c1498k) {
        try {
            FirebaseApp.getInstance(str).setDataCollectionDefaultEnabled(bool);
            c1498k.b(null);
        } catch (Exception e6) {
            c1498k.a(e6);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$setAutomaticResourceManagementEnabled$7(String str, Boolean bool, C1498k c1498k) {
        try {
            FirebaseApp.getInstance(str).setAutomaticResourceManagementEnabled(bool.booleanValue());
            c1498k.b(null);
        } catch (Exception e6) {
            c1498k.a(e6);
        }
    }

    private <T> void listenToResponse(C1498k c1498k, GeneratedAndroidFirebaseCore.Result<T> result) {
        c1498k.f10495a.c(new J(29, result));
    }

    private void listenToVoidResponse(C1498k c1498k, GeneratedAndroidFirebaseCore.VoidResult voidResult) {
        c1498k.f10495a.c(new J(28, voidResult));
    }

    @Override // io.flutter.plugins.firebase.core.GeneratedAndroidFirebaseCore.FirebaseAppHostApi
    public void delete(String str, GeneratedAndroidFirebaseCore.VoidResult voidResult) {
        C1498k c1498k = new C1498k();
        FlutterFirebasePlugin.cachedThreadPool.execute(new e.c(1, str, c1498k));
        listenToVoidResponse(c1498k, voidResult);
    }

    @Override // io.flutter.plugins.firebase.core.GeneratedAndroidFirebaseCore.FirebaseCoreHostApi
    public void initializeApp(String str, GeneratedAndroidFirebaseCore.CoreFirebaseOptions coreFirebaseOptions, GeneratedAndroidFirebaseCore.Result<GeneratedAndroidFirebaseCore.CoreInitializeResponse> result) {
        C1498k c1498k = new C1498k();
        FlutterFirebasePlugin.cachedThreadPool.execute(new Y(this, coreFirebaseOptions, str, c1498k, 6));
        listenToResponse(c1498k, result);
    }

    @Override // io.flutter.plugins.firebase.core.GeneratedAndroidFirebaseCore.FirebaseCoreHostApi
    public void initializeCore(GeneratedAndroidFirebaseCore.Result<List<GeneratedAndroidFirebaseCore.CoreInitializeResponse>> result) {
        C1498k c1498k = new C1498k();
        FlutterFirebasePlugin.cachedThreadPool.execute(new b(this, c1498k, 1));
        listenToResponse(c1498k, result);
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onAttachedToEngine(FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        GeneratedAndroidFirebaseCore.FirebaseCoreHostApi.setUp(flutterPluginBinding.getBinaryMessenger(), this);
        GeneratedAndroidFirebaseCore.FirebaseAppHostApi.setUp(flutterPluginBinding.getBinaryMessenger(), this);
        this.applicationContext = flutterPluginBinding.getApplicationContext();
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onDetachedFromEngine(FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        this.applicationContext = null;
        GeneratedAndroidFirebaseCore.FirebaseCoreHostApi.setUp(flutterPluginBinding.getBinaryMessenger(), null);
        GeneratedAndroidFirebaseCore.FirebaseAppHostApi.setUp(flutterPluginBinding.getBinaryMessenger(), null);
    }

    @Override // io.flutter.plugins.firebase.core.GeneratedAndroidFirebaseCore.FirebaseCoreHostApi
    public void optionsFromResource(GeneratedAndroidFirebaseCore.Result<GeneratedAndroidFirebaseCore.CoreFirebaseOptions> result) {
        C1498k c1498k = new C1498k();
        FlutterFirebasePlugin.cachedThreadPool.execute(new b(this, c1498k, 0));
        listenToResponse(c1498k, result);
    }

    @Override // io.flutter.plugins.firebase.core.GeneratedAndroidFirebaseCore.FirebaseAppHostApi
    public void setAutomaticDataCollectionEnabled(String str, Boolean bool, GeneratedAndroidFirebaseCore.VoidResult voidResult) {
        C1498k c1498k = new C1498k();
        FlutterFirebasePlugin.cachedThreadPool.execute(new a(str, bool, c1498k, 1));
        listenToVoidResponse(c1498k, voidResult);
    }

    @Override // io.flutter.plugins.firebase.core.GeneratedAndroidFirebaseCore.FirebaseAppHostApi
    public void setAutomaticResourceManagementEnabled(String str, Boolean bool, GeneratedAndroidFirebaseCore.VoidResult voidResult) {
        C1498k c1498k = new C1498k();
        FlutterFirebasePlugin.cachedThreadPool.execute(new a(str, bool, c1498k, 0));
        listenToVoidResponse(c1498k, voidResult);
    }
}
