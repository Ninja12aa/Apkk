package com.easytrip.user.ui;

import android.app.Application;
import android.content.Context;
import androidx.appcompat.app.AppCompatDelegate;
import com.bugsnag.android.Bugsnag;
import com.bugsnag.android.Configuration;
import com.easytrip.user.R;
import com.easytrip.user.core.Constants;
import com.easytrip.user.core.data.TokenManager;
import com.freshchat.consumer.sdk.Freshchat;
import com.freshchat.consumer.sdk.FreshchatConfig;
import com.getkeepsafe.relinker.ReLinker;
import com.google.android.gms.common.moduleinstall.ModuleAvailabilityResponse;
import com.google.android.gms.common.moduleinstall.ModuleInstall;
import com.google.android.gms.common.moduleinstall.ModuleInstallClient;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.google.mlkit.vision.codescanner.GmsBarcodeScanner;
import com.google.mlkit.vision.codescanner.GmsBarcodeScanning;
import com.onesignal.OneSignal;
import com.stripe.android.PaymentConfiguration;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import lib.android.paypal.com.magnessdk.MagnesResult;
import lib.android.paypal.com.magnessdk.MagnesSDK;
import lib.android.paypal.com.magnessdk.MagnesSettings;

/* compiled from: EasyTripApp.kt */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016¨\u0006\u0005"}, d2 = {"Lcom/easytrip/user/ui/EasyTripApp;", "Landroid/app/Application;", "()V", "onCreate", "", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class EasyTripApp extends Application {
    /* JADX WARN: Type inference failed for: r2v2, types: [com.google.android.gms.common.moduleinstall.ModuleInstallClient, T, java.lang.Object] */
    @Override // android.app.Application
    public void onCreate() {
        super.onCreate();
        AppCompatDelegate.setDefaultNightMode(1);
        EasyTripApp easyTripApp = this;
        MagnesSDK.getInstance().setUp(new MagnesSettings.Builder(easyTripApp).build());
        MagnesResult collectAndSubmit = MagnesSDK.getInstance().collectAndSubmit(easyTripApp);
        Intrinsics.checkNotNullExpressionValue(collectAndSubmit, "collectAndSubmit(...)");
        TokenManager tokenManager = new TokenManager(easyTripApp);
        String paypalClientMetaDataId = collectAndSubmit.getPaypalClientMetaDataId();
        Intrinsics.checkNotNullExpressionValue(paypalClientMetaDataId, "getPaypalClientMetaDataId(...)");
        tokenManager.saveStringDataInPreferences(Constants.KEY_VALUE_ID_MAGNES, paypalClientMetaDataId);
        PaymentConfiguration.Companion companion = PaymentConfiguration.INSTANCE;
        Context applicationContext = getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        PaymentConfiguration.Companion.init$default(companion, applicationContext, "REDACTED_STRIPE_PUBLISHABLE_KEY", null, 4, null);
        FreshchatConfig freshchatConfig = new FreshchatConfig(getString(R.string.fresh_app_id), getString(R.string.fresh_app_key));
        freshchatConfig.setDomain(getString(R.string.fresh_domain));
        Freshchat.getInstance(getApplicationContext()).init(freshchatConfig);
        String string = getResources().getString(R.string.onesignal_app_id);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        OneSignal.initWithContext(easyTripApp, string);
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getIO()), null, null, new EasyTripApp$onCreate$1(null), 3, null);
        Configuration load = Configuration.load(easyTripApp);
        Intrinsics.checkNotNullExpressionValue(load, "load(...)");
        load.getEnabledErrorTypes().setAnrs(false);
        ReLinker.loadLibrary(easyTripApp, "bugsnag-ndk");
        ReLinker.loadLibrary(easyTripApp, "bugsnag-plugin-android-anr");
        Bugsnag.start(easyTripApp, load);
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        ?? client = ModuleInstall.getClient(easyTripApp);
        Intrinsics.checkNotNullExpressionValue(client, "getClient(...)");
        objectRef.element = client;
        GmsBarcodeScanner client2 = GmsBarcodeScanning.getClient(this);
        Intrinsics.checkNotNullExpressionValue(client2, "let(...)");
        Task<ModuleAvailabilityResponse> areModulesAvailable = ((ModuleInstallClient) objectRef.element).areModulesAvailable(client2);
        final EasyTripApp$onCreate$2 easyTripApp$onCreate$2 = new EasyTripApp$onCreate$2(this, objectRef);
        areModulesAvailable.addOnSuccessListener(new OnSuccessListener() { // from class: com.easytrip.user.ui.EasyTripApp$$ExternalSyntheticLambda0
            @Override // com.google.android.gms.tasks.OnSuccessListener
            public final void onSuccess(Object obj) {
                EasyTripApp.onCreate$lambda$2(Function1.this, obj);
            }
        }).addOnFailureListener(new OnFailureListener() { // from class: com.easytrip.user.ui.EasyTripApp$$ExternalSyntheticLambda1
            @Override // com.google.android.gms.tasks.OnFailureListener
            public final void onFailure(Exception exc) {
                Intrinsics.checkNotNullParameter(exc, "it");
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$2(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }
}
