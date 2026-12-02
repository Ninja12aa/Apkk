package com.onesignal;

import com.onesignal.OneSignal;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class OSInAppMessagePushPrompt extends OSInAppMessagePrompt {
    static final String PUSH_PROMPT_KEY = "push";

    public static /* synthetic */ void a(OneSignal.OSPromptActionCompletionCallback oSPromptActionCompletionCallback, boolean z6) {
        OneSignal.PromptActionResult promptActionResult;
        if (z6) {
            promptActionResult = OneSignal.PromptActionResult.PERMISSION_GRANTED;
        } else {
            promptActionResult = OneSignal.PromptActionResult.PERMISSION_DENIED;
        }
        oSPromptActionCompletionCallback.onCompleted(promptActionResult);
    }

    @Override // com.onesignal.OSInAppMessagePrompt
    String getPromptKey() {
        return PUSH_PROMPT_KEY;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.onesignal.OSInAppMessagePrompt
    public void handlePrompt(final OneSignal.OSPromptActionCompletionCallback oSPromptActionCompletionCallback) {
        OneSignal.promptForPushNotifications(true, new OneSignal.PromptForPushNotificationPermissionResponseHandler() { // from class: com.onesignal.d
            @Override // com.onesignal.OneSignal.PromptForPushNotificationPermissionResponseHandler
            public final void response(boolean z6) {
                OSInAppMessagePushPrompt.a(OneSignal.OSPromptActionCompletionCallback.this, z6);
            }
        });
    }
}
