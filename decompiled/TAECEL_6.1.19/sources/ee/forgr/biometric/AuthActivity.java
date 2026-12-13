package ee.forgr.biometric;

import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import androidx.appcompat.app.AppCompatActivity;
import androidx.biometric.BiometricPrompt;
import com.facebook.share.internal.ShareConstants;
import ee.forgr.biometric.capacitornativebiometric.R;
import java.util.concurrent.Executor;

/* loaded from: classes2.dex */
public class AuthActivity extends AppCompatActivity {
    private int counter = 0;
    private Executor executor;
    private int maxAttempts;

    public static int convertToPluginErrorCode(int i) {
        if (i != 1) {
            if (i == 3 || i == 5) {
                return 15;
            }
            if (i == 7) {
                return 4;
            }
            switch (i) {
                case 9:
                    return 2;
                case 10:
                case 13:
                    return 16;
                case 11:
                    return 3;
                case 12:
                    break;
                case 14:
                    return 14;
                default:
                    return 0;
            }
        }
        return 1;
    }

    static /* synthetic */ int access$008(AuthActivity authActivity) {
        int i = authActivity.counter;
        authActivity.counter = i + 1;
        return i;
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        Executor mainExecutor;
        super.onCreate(bundle);
        setContentView(R.layout.activity_auth_acitivy);
        this.maxAttempts = getIntent().getIntExtra("maxAttempts", 1);
        if (Build.VERSION.SDK_INT >= 28) {
            mainExecutor = getMainExecutor();
            this.executor = mainExecutor;
        } else {
            this.executor = new Executor() { // from class: ee.forgr.biometric.AuthActivity.1
                @Override // java.util.concurrent.Executor
                public void execute(Runnable runnable) {
                    new Handler().post(runnable);
                }
            };
        }
        BiometricPrompt.PromptInfo.Builder description = new BiometricPrompt.PromptInfo.Builder().setTitle(getIntent().hasExtra(ShareConstants.WEB_DIALOG_PARAM_TITLE) ? getIntent().getStringExtra(ShareConstants.WEB_DIALOG_PARAM_TITLE) : "Authenticate").setSubtitle(getIntent().hasExtra("subtitle") ? getIntent().getStringExtra("subtitle") : null).setDescription(getIntent().hasExtra("description") ? getIntent().getStringExtra("description") : null);
        if (getIntent().getBooleanExtra("useFallback", false)) {
            description.setDeviceCredentialAllowed(true);
        } else {
            description.setNegativeButtonText(getIntent().hasExtra("negativeButtonText") ? getIntent().getStringExtra("negativeButtonText") : "Cancel");
        }
        new BiometricPrompt(this, this.executor, new BiometricPrompt.AuthenticationCallback() { // from class: ee.forgr.biometric.AuthActivity.2
            @Override // androidx.biometric.BiometricPrompt.AuthenticationCallback
            public void onAuthenticationError(int i, CharSequence charSequence) {
                super.onAuthenticationError(i, charSequence);
                AuthActivity.this.finishActivity("error", Integer.valueOf(AuthActivity.convertToPluginErrorCode(i)), charSequence.toString());
            }

            @Override // androidx.biometric.BiometricPrompt.AuthenticationCallback
            public void onAuthenticationSucceeded(BiometricPrompt.AuthenticationResult authenticationResult) {
                super.onAuthenticationSucceeded(authenticationResult);
                AuthActivity.this.finishActivity("success");
            }

            @Override // androidx.biometric.BiometricPrompt.AuthenticationCallback
            public void onAuthenticationFailed() {
                super.onAuthenticationFailed();
                AuthActivity.access$008(AuthActivity.this);
                if (AuthActivity.this.counter == AuthActivity.this.maxAttempts) {
                    AuthActivity.this.finishActivity("failed", 10, "Authentication failed.");
                }
            }
        }).authenticate(description.build());
    }

    void finishActivity(String str) {
        finishActivity(str, null, null);
    }

    void finishActivity(String str, Integer num, String str2) {
        Intent intent = new Intent();
        intent.putExtra("result", str);
        if (num != null) {
            intent.putExtra("errorCode", String.valueOf(num));
        }
        if (str2 != null) {
            intent.putExtra("errorDetails", str2);
        }
        setResult(-1, intent);
        finish();
    }
}
