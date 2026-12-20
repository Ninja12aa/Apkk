package io.flutter.plugins.localauth;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.AlertDialog;
import android.app.Application;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.fragment.app.ActivityC1473j;
import androidx.fragment.app.t;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.InterfaceC1494q;
import androidx.lifecycle.Lifecycle;
import java.util.concurrent.Executor;
import p317u.q;

/* JADX INFO: loaded from: classes3.dex */
class AuthenticationHelper extends q.a implements Application.ActivityLifecycleCallbacks, DefaultLifecycleObserver {
    private final ActivityC1473j activity;
    private q biometricPrompt;
    private final AuthCompletionHandler completionHandler;
    private final boolean isAuthSticky;
    private final Lifecycle lifecycle;
    private final q.d promptInfo;
    private final Messages.AuthStrings strings;
    private final boolean useErrorDialogs;
    private boolean activityPaused = false;
    private final UiThreadExecutor uiThreadExecutor = new UiThreadExecutor();

    public interface AuthCompletionHandler {
        void complete(Messages.AuthResult authResult);
    }

    public static class UiThreadExecutor implements Executor {
        final Handler handler = new Handler(Looper.getMainLooper());

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            this.handler.post(runnable);
        }
    }

    public AuthenticationHelper(Lifecycle lifecycle, ActivityC1473j activityC1473j, @NonNull Messages.AuthOptions authOptions, @NonNull Messages.AuthStrings authStrings, @NonNull AuthCompletionHandler authCompletionHandler, boolean z10) {
        int i10;
        String strValueOf;
        this.lifecycle = lifecycle;
        this.activity = activityC1473j;
        this.completionHandler = authCompletionHandler;
        this.strings = authStrings;
        this.isAuthSticky = authOptions.getSticky().booleanValue();
        this.useErrorDialogs = authOptions.getUseErrorDialgs().booleanValue();
        q.d.a aVar = new q.d.a();
        aVar.f36428c = authStrings.getReason();
        aVar.f36426a = authStrings.getSignInTitle();
        aVar.f36427b = authStrings.getBiometricHint();
        aVar.f36430e = authOptions.getSensitiveTransaction().booleanValue();
        if (z10) {
            i10 = 33023;
        } else {
            aVar.f36429d = authStrings.getCancelButton();
            i10 = 255;
        }
        aVar.f36431f = i10;
        if (TextUtils.isEmpty(aVar.f36426a)) {
            throw new IllegalArgumentException("Title must be set and non-empty.");
        }
        if (p317u.c.b(aVar.f36431f)) {
            int i11 = aVar.f36431f;
            boolean zA = i11 != 0 ? p317u.c.a(i11) : false;
            if (TextUtils.isEmpty(aVar.f36429d) && !zA) {
                throw new IllegalArgumentException("Negative text must be set and non-empty.");
            }
            if (!TextUtils.isEmpty(aVar.f36429d) && zA) {
                throw new IllegalArgumentException("Negative text must not be set if device credential authentication is allowed.");
            }
            this.promptInfo = new q.d(aVar.f36426a, aVar.f36427b, aVar.f36428c, aVar.f36429d, aVar.f36430e, false, aVar.f36431f);
            return;
        }
        StringBuilder sb2 = new StringBuilder("Authenticator combination is unsupported on API ");
        sb2.append(Build.VERSION.SDK_INT);
        sb2.append(": ");
        int i12 = aVar.f36431f;
        if (i12 == 15) {
            strValueOf = "BIOMETRIC_STRONG";
        } else if (i12 == 255) {
            strValueOf = "BIOMETRIC_WEAK";
        } else if (i12 == 32768) {
            strValueOf = "DEVICE_CREDENTIAL";
        } else if (i12 != 32783) {
            strValueOf = i12 != 33023 ? String.valueOf(i12) : "BIOMETRIC_WEAK | DEVICE_CREDENTIAL";
        } else {
            strValueOf = "BIOMETRIC_STRONG | DEVICE_CREDENTIAL";
        }
        sb2.append(strValueOf);
        throw new IllegalArgumentException(sb2.toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onActivityResumed$0(q qVar) {
        qVar.a(this.promptInfo);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showGoToSettingsDialog$1(DialogInterface dialogInterface, int i10) {
        this.completionHandler.complete(Messages.AuthResult.FAILURE);
        stop();
        this.activity.startActivity(new Intent("android.settings.SECURITY_SETTINGS"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showGoToSettingsDialog$2(DialogInterface dialogInterface, int i10) {
        this.completionHandler.complete(Messages.AuthResult.FAILURE);
        stop();
    }

    @SuppressLint({"InflateParams"})
    private void showGoToSettingsDialog(String str, String str2) {
        View viewInflate = LayoutInflater.from(this.activity).inflate(R.layout.go_to_setting, (ViewGroup) null, false);
        TextView textView = (TextView) viewInflate.findViewById(R.id.fingerprint_required);
        TextView textView2 = (TextView) viewInflate.findViewById(R.id.go_to_setting_description);
        textView.setText(str);
        textView2.setText(str2);
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(this.activity, R.style.AlertDialogCustom);
        DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() { // from class: io.flutter.plugins.localauth.a
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i10) {
                this.f29046a.lambda$showGoToSettingsDialog$1(dialogInterface, i10);
            }
        };
        new AlertDialog.Builder(contextThemeWrapper).setView(viewInflate).setPositiveButton(this.strings.getGoToSettingsButton(), onClickListener).setNegativeButton(this.strings.getCancelButton(), new DialogInterface.OnClickListener() { // from class: io.flutter.plugins.localauth.b
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i10) {
                this.f29047a.lambda$showGoToSettingsDialog$2(dialogInterface, i10);
            }
        }).setCancelable(false).show();
    }

    private void stop() {
        Lifecycle lifecycle = this.lifecycle;
        if (lifecycle != null) {
            lifecycle.c(this);
        } else {
            this.activity.getApplication().unregisterActivityLifecycleCallbacks(this);
        }
    }

    public void authenticate() {
        Lifecycle lifecycle = this.lifecycle;
        if (lifecycle != null) {
            lifecycle.a(this);
        } else {
            this.activity.getApplication().registerActivityLifecycleCallbacks(this);
        }
        q qVar = new q(this.activity, this.uiThreadExecutor, this);
        this.biometricPrompt = qVar;
        qVar.a(this.promptInfo);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        if (this.isAuthSticky) {
            this.activityPaused = true;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        if (this.isAuthSticky) {
            this.activityPaused = false;
            final q qVar = new q(this.activity, this.uiThreadExecutor, this);
            this.uiThreadExecutor.handler.post(new Runnable() { // from class: io.flutter.plugins.localauth.c
                @Override // java.lang.Runnable
                public final void run() {
                    this.f29048a.lambda$onActivityResumed$0(qVar);
                }
            });
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0035  */
    /* JADX WARN: Code duplicated, block: B:27:0x0039  */
    /* JADX WARN: Code duplicated, block: B:29:0x0049  */
    /* JADX WARN: Code duplicated, block: B:37:0x007d  */
    @Override // u.q.a
    @SuppressLint({"SwitchIntDef"})
    public void onAuthenticationError(int i10, @NonNull CharSequence charSequence) {
        if (i10 == 1) {
            this.completionHandler.complete(Messages.AuthResult.ERROR_NOT_AVAILABLE);
        } else if (i10 == 7) {
            this.completionHandler.complete(Messages.AuthResult.ERROR_LOCKED_OUT_TEMPORARILY);
        } else if (i10 == 9) {
            this.completionHandler.complete(Messages.AuthResult.ERROR_LOCKED_OUT_PERMANENTLY);
        } else if (i10 != 14) {
            if (i10 == 4) {
                if (this.useErrorDialogs) {
                    showGoToSettingsDialog(this.strings.getBiometricRequiredTitle(), this.strings.getGoToSettingsDescription());
                    return;
                }
                this.completionHandler.complete(Messages.AuthResult.ERROR_NOT_ENROLLED);
            } else if (i10 != 5) {
                if (i10 != 11) {
                    if (i10 != 12) {
                        this.completionHandler.complete(Messages.AuthResult.FAILURE);
                    } else {
                        this.completionHandler.complete(Messages.AuthResult.ERROR_NOT_AVAILABLE);
                    }
                } else {
                    if (this.useErrorDialogs) {
                        showGoToSettingsDialog(this.strings.getBiometricRequiredTitle(), this.strings.getGoToSettingsDescription());
                        return;
                    }
                    this.completionHandler.complete(Messages.AuthResult.ERROR_NOT_ENROLLED);
                }
            } else if (this.activityPaused && this.isAuthSticky) {
                return;
            } else {
                this.completionHandler.complete(Messages.AuthResult.FAILURE);
            }
        } else {
            if (this.useErrorDialogs) {
                showGoToSettingsDialog(this.strings.getDeviceCredentialsRequiredTitle(), this.strings.getDeviceCredentialsSetupDescription());
                return;
            }
            this.completionHandler.complete(Messages.AuthResult.ERROR_NOT_AVAILABLE);
        }
        stop();
    }

    @Override // u.q.a
    public void onAuthenticationFailed() {
    }

    @Override // u.q.a
    public void onAuthenticationSucceeded(@NonNull q.b bVar) {
        this.completionHandler.complete(Messages.AuthResult.SUCCESS);
        stop();
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public void onCreate(@NonNull InterfaceC1494q interfaceC1494q) {
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public void onDestroy(@NonNull InterfaceC1494q interfaceC1494q) {
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public void onPause(@NonNull InterfaceC1494q interfaceC1494q) {
        onActivityPaused(null);
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public void onResume(@NonNull InterfaceC1494q interfaceC1494q) {
        onActivityResumed(null);
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public void onStart(@NonNull InterfaceC1494q interfaceC1494q) {
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public void onStop(@NonNull InterfaceC1494q interfaceC1494q) {
    }

    public void stopAuthentication() {
        q qVar = this.biometricPrompt;
        if (qVar != null) {
            t tVar = qVar.f36412a;
            if (tVar == null) {
                Log.e("BiometricPromptCompat", "Unable to start authentication. Client fragment manager was null.");
            } else {
                p317u.e eVar = (p317u.e) tVar.E("androidx.biometric.BiometricFragment");
                if (eVar == null) {
                    Log.e("BiometricPromptCompat", "Unable to cancel authentication. BiometricFragment not found.");
                } else {
                    eVar.e(3);
                }
            }
            this.biometricPrompt = null;
        }
    }
}
