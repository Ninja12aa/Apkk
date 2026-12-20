package io.flutter.plugins.localauth;

import android.app.Activity;
import android.app.KeyguardManager;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import androidx.annotation.NonNull;
import androidx.fragment.app.ActivityC1473j;
import androidx.lifecycle.Lifecycle;
import com.google.android.libraries.barhopper.RecognitionOptions;
import com.medallia.digital.mobilesdk.C2606t1;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.embedding.engine.plugins.activity.ActivityAware;
import io.flutter.embedding.engine.plugins.activity.ActivityPluginBinding;
import io.flutter.embedding.engine.plugins.lifecycle.FlutterLifecycleAdapter;
import io.flutter.plugin.common.PluginRegistry;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import p317u.p;

/* JADX INFO: loaded from: classes3.dex */
public class LocalAuthPlugin implements FlutterPlugin, ActivityAware, Messages.LocalAuthApi {
    private static final int LOCK_REQUEST_CODE = 221;
    private Activity activity;
    private AuthenticationHelper authHelper;
    private p biometricManager;
    private KeyguardManager keyguardManager;
    private Lifecycle lifecycle;
    Messages.Result<Messages.AuthResult> lockRequestResult;
    final AtomicBoolean authInProgress = new AtomicBoolean(false);
    private final PluginRegistry.ActivityResultListener resultListener = new PluginRegistry.ActivityResultListener() { // from class: io.flutter.plugins.localauth.LocalAuthPlugin.1
        @Override // io.flutter.plugin.common.PluginRegistry.ActivityResultListener
        public boolean onActivityResult(int i10, int i11, Intent intent) {
            LocalAuthPlugin localAuthPlugin;
            Messages.Result<Messages.AuthResult> result;
            if (i10 != LocalAuthPlugin.LOCK_REQUEST_CODE) {
                return false;
            }
            if (i11 != -1 || (result = (localAuthPlugin = LocalAuthPlugin.this).lockRequestResult) == null) {
                LocalAuthPlugin localAuthPlugin2 = LocalAuthPlugin.this;
                localAuthPlugin2.lambda$createAuthCompletionHandler$0(localAuthPlugin2.lockRequestResult, Messages.AuthResult.FAILURE);
            } else {
                localAuthPlugin.lambda$createAuthCompletionHandler$0(result, Messages.AuthResult.SUCCESS);
            }
            LocalAuthPlugin.this.lockRequestResult = null;
            return false;
        }
    };

    private boolean canAuthenticateWithBiometrics() {
        p pVar = this.biometricManager;
        return pVar != null && pVar.a(C2606t1.f25309c) == 0;
    }

    private boolean hasBiometricHardware() {
        p pVar = this.biometricManager;
        return (pVar == null || pVar.a(C2606t1.f25309c) == 12) ? false : true;
    }

    private void setServicesFromActivity(Activity activity) {
        if (activity == null) {
            return;
        }
        this.activity = activity;
        Context baseContext = activity.getBaseContext();
        this.biometricManager = new p(new p.c(activity));
        this.keyguardManager = (KeyguardManager) baseContext.getSystemService("keyguard");
    }

    @Override // io.flutter.plugins.localauth.Messages.LocalAuthApi
    public void authenticate(@NonNull Messages.AuthOptions authOptions, @NonNull Messages.AuthStrings authStrings, @NonNull Messages.Result<Messages.AuthResult> result) {
        if (this.authInProgress.get()) {
            result.success(Messages.AuthResult.ERROR_ALREADY_IN_PROGRESS);
            return;
        }
        Activity activity = this.activity;
        if (activity == null || activity.isFinishing()) {
            result.success(Messages.AuthResult.ERROR_NO_ACTIVITY);
            return;
        }
        if (!(this.activity instanceof ActivityC1473j)) {
            result.success(Messages.AuthResult.ERROR_NOT_FRAGMENT_ACTIVITY);
        } else {
            if (!isDeviceSupported().booleanValue()) {
                result.success(Messages.AuthResult.ERROR_NOT_AVAILABLE);
                return;
            }
            this.authInProgress.set(true);
            sendAuthenticationRequest(authOptions, authStrings, !authOptions.getBiometricOnly().booleanValue() && canAuthenticateWithDeviceCredential(), createAuthCompletionHandler(result));
        }
    }

    public boolean canAuthenticateWithDeviceCredential() {
        if (Build.VERSION.SDK_INT < 30) {
            return isDeviceSecure();
        }
        p pVar = this.biometricManager;
        return pVar != null && pVar.a(RecognitionOptions.TEZ_CODE) == 0;
    }

    @NonNull
    public AuthenticationHelper.AuthCompletionHandler createAuthCompletionHandler(@NonNull final Messages.Result<Messages.AuthResult> result) {
        return new AuthenticationHelper.AuthCompletionHandler() { // from class: io.flutter.plugins.localauth.d
            @Override // io.flutter.plugins.localauth.AuthenticationHelper.AuthCompletionHandler
            public final void complete(Messages.AuthResult authResult) {
                this.f29050a.lambda$createAuthCompletionHandler$0(result, authResult);
            }
        };
    }

    @Override // io.flutter.plugins.localauth.Messages.LocalAuthApi
    @NonNull
    public Boolean deviceCanSupportBiometrics() {
        return Boolean.valueOf(hasBiometricHardware());
    }

    public final Activity getActivity() {
        return this.activity;
    }

    @Override // io.flutter.plugins.localauth.Messages.LocalAuthApi
    @NonNull
    public List<Messages.AuthClassification> getEnrolledBiometrics() {
        ArrayList arrayList = new ArrayList();
        if (this.biometricManager.a(C2606t1.f25309c) == 0) {
            arrayList.add(Messages.AuthClassification.WEAK);
        }
        if (this.biometricManager.a(15) == 0) {
            arrayList.add(Messages.AuthClassification.STRONG);
        }
        return arrayList;
    }

    public boolean isDeviceSecure() {
        KeyguardManager keyguardManager = this.keyguardManager;
        if (keyguardManager == null) {
            return false;
        }
        return keyguardManager.isDeviceSecure();
    }

    @Override // io.flutter.plugins.localauth.Messages.LocalAuthApi
    @NonNull
    public Boolean isDeviceSupported() {
        return Boolean.valueOf(isDeviceSecure() || canAuthenticateWithBiometrics());
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onAttachedToActivity(@NonNull ActivityPluginBinding activityPluginBinding) {
        activityPluginBinding.addActivityResultListener(this.resultListener);
        setServicesFromActivity(activityPluginBinding.getActivity());
        this.lifecycle = FlutterLifecycleAdapter.getActivityLifecycle(activityPluginBinding);
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onAttachedToEngine(@NonNull FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        Messages.LocalAuthApi.setUp(flutterPluginBinding.getBinaryMessenger(), this);
    }

    /* JADX INFO: renamed from: onAuthenticationCompleted, reason: merged with bridge method [inline-methods] */
    public void lambda$createAuthCompletionHandler$0(Messages.Result<Messages.AuthResult> result, Messages.AuthResult authResult) {
        if (this.authInProgress.compareAndSet(true, false)) {
            result.success(authResult);
        }
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onDetachedFromActivity() {
        this.lifecycle = null;
        this.activity = null;
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onDetachedFromActivityForConfigChanges() {
        this.lifecycle = null;
        this.activity = null;
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onDetachedFromEngine(@NonNull FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        Messages.LocalAuthApi.setUp(flutterPluginBinding.getBinaryMessenger(), null);
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onReattachedToActivityForConfigChanges(@NonNull ActivityPluginBinding activityPluginBinding) {
        activityPluginBinding.addActivityResultListener(this.resultListener);
        setServicesFromActivity(activityPluginBinding.getActivity());
        this.lifecycle = FlutterLifecycleAdapter.getActivityLifecycle(activityPluginBinding);
    }

    public void sendAuthenticationRequest(@NonNull Messages.AuthOptions authOptions, @NonNull Messages.AuthStrings authStrings, boolean z10, @NonNull AuthenticationHelper.AuthCompletionHandler authCompletionHandler) {
        AuthenticationHelper authenticationHelper = new AuthenticationHelper(this.lifecycle, (ActivityC1473j) this.activity, authOptions, authStrings, authCompletionHandler, z10);
        this.authHelper = authenticationHelper;
        authenticationHelper.authenticate();
    }

    public void setBiometricManager(p pVar) {
        this.biometricManager = pVar;
    }

    public void setKeyguardManager(KeyguardManager keyguardManager) {
        this.keyguardManager = keyguardManager;
    }

    @Override // io.flutter.plugins.localauth.Messages.LocalAuthApi
    @NonNull
    public Boolean stopAuthentication() {
        try {
            if (this.authHelper != null && this.authInProgress.get()) {
                this.authHelper.stopAuthentication();
                this.authHelper = null;
            }
            this.authInProgress.set(false);
            return Boolean.TRUE;
        } catch (Exception unused) {
            return Boolean.FALSE;
        }
    }
}
