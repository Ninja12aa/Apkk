package com.onesignal;

import android.content.Context;
import com.onesignal.OneSignal;
import com.onesignal.PushRegistrator;
import java.io.IOException;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class PushRegistratorAbstractGoogle implements PushRegistrator {
    private static int REGISTRATION_RETRY_BACKOFF_MS = 10000;
    private static int REGISTRATION_RETRY_COUNT = 5;
    private boolean firedCallback;
    private Thread registerThread;
    private PushRegistrator.RegisteredHandler registeredHandler;

    /* JADX INFO: Access modifiers changed from: private */
    public boolean attemptRegistration(String str, int i6) {
        try {
            String token = getToken(str);
            OneSignal.Log(OneSignal.LOG_LEVEL.INFO, "Device registered, push token = " + token);
            this.registeredHandler.complete(token, 1);
            return true;
        } catch (IOException e6) {
            int pushStatusFromThrowable = pushStatusFromThrowable(e6);
            String rootCauseMessage = OSUtils.getRootCauseMessage(e6);
            if (!"SERVICE_NOT_AVAILABLE".equals(rootCauseMessage) && !"AUTHENTICATION_FAILED".equals(rootCauseMessage)) {
                Exception exc = new Exception(e6);
                OneSignal.Log(OneSignal.LOG_LEVEL.ERROR, "Error Getting " + getProviderName() + " Token", exc);
                if (!this.firedCallback) {
                    this.registeredHandler.complete(null, pushStatusFromThrowable);
                }
                return true;
            }
            Exception exc2 = new Exception(e6);
            if (i6 >= REGISTRATION_RETRY_COUNT - 1) {
                OneSignal.Log(OneSignal.LOG_LEVEL.ERROR, "Retry count of " + REGISTRATION_RETRY_COUNT + " exceed! Could not get a " + getProviderName() + " Token.", exc2);
                return false;
            }
            OneSignal.Log(OneSignal.LOG_LEVEL.INFO, "'Google Play services' returned " + rootCauseMessage + " error. Current retry count: " + i6, exc2);
            if (i6 == 2) {
                this.registeredHandler.complete(null, pushStatusFromThrowable);
                this.firedCallback = true;
                return true;
            }
            return false;
        } catch (Throwable th) {
            Exception exc3 = new Exception(th);
            int pushStatusFromThrowable2 = pushStatusFromThrowable(th);
            OneSignal.Log(OneSignal.LOG_LEVEL.ERROR, "Unknown error getting " + getProviderName() + " Token", exc3);
            this.registeredHandler.complete(null, pushStatusFromThrowable2);
            return true;
        }
    }

    private void internalRegisterForPush(String str) {
        try {
            if (OSUtils.isGMSInstalledAndEnabled()) {
                registerInBackground(str);
                return;
            }
            GooglePlayServicesUpgradePrompt.showUpdateGPSDialog();
            OneSignal.Log(OneSignal.LOG_LEVEL.ERROR, "'Google Play services' app not installed or disabled on the device.");
            this.registeredHandler.complete(null, -7);
        } catch (Throwable th) {
            OneSignal.Log(OneSignal.LOG_LEVEL.ERROR, "Could not register with " + getProviderName() + " due to an issue with your AndroidManifest.xml or with 'Google Play services'.", th);
            this.registeredHandler.complete(null, -8);
        }
    }

    private boolean isValidProjectNumber(String str, PushRegistrator.RegisteredHandler registeredHandler) {
        try {
            Float.parseFloat(str);
            return true;
        } catch (Throwable unused) {
            OneSignal.Log(OneSignal.LOG_LEVEL.ERROR, "Missing Google Project number!\nPlease enter a Google Project number / Sender ID on under App Settings > Android > Configuration on the OneSignal dashboard.");
            registeredHandler.complete(null, -6);
            return false;
        }
    }

    private static int pushStatusFromThrowable(Throwable th) {
        String rootCauseMessage = OSUtils.getRootCauseMessage(th);
        if (th instanceof IOException) {
            if ("SERVICE_NOT_AVAILABLE".equals(rootCauseMessage)) {
                return -9;
            }
            if ("AUTHENTICATION_FAILED".equals(rootCauseMessage)) {
                return -29;
            }
            return -11;
        }
        return -12;
    }

    private synchronized void registerInBackground(final String str) {
        Thread thread = this.registerThread;
        if (thread != null && thread.isAlive()) {
            return;
        }
        Thread thread2 = new Thread(new Runnable() { // from class: com.onesignal.PushRegistratorAbstractGoogle.1
            @Override // java.lang.Runnable
            public void run() {
                int i6 = 0;
                while (i6 < PushRegistratorAbstractGoogle.REGISTRATION_RETRY_COUNT && !PushRegistratorAbstractGoogle.this.attemptRegistration(str, i6)) {
                    i6++;
                    OSUtils.sleep(PushRegistratorAbstractGoogle.REGISTRATION_RETRY_BACKOFF_MS * i6);
                }
            }
        });
        this.registerThread = thread2;
        thread2.start();
    }

    abstract String getProviderName();

    abstract String getToken(String str);

    @Override // com.onesignal.PushRegistrator
    public void registerForPush(Context context, String str, PushRegistrator.RegisteredHandler registeredHandler) {
        this.registeredHandler = registeredHandler;
        if (isValidProjectNumber(str, registeredHandler)) {
            internalRegisterForPush(str);
        }
    }
}
