package io.sentry.android.core;

import android.app.Activity;
import android.net.Uri;
import androidx.activity.ComponentActivity;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.PickVisualMediaRequest;
import androidx.activity.result.contract.ActivityResultContracts;
import io.sentry.android.core.SentryFeedbackScreenshotPicker;

/* loaded from: classes4.dex */
final class SentryFeedbackScreenshotPicker {
    private final ActivityResultLauncher<PickVisualMediaRequest> launcher;

    interface OnScreenshotPicked {
        void onScreenshotPicked(Uri uri);
    }

    private SentryFeedbackScreenshotPicker(ActivityResultLauncher<PickVisualMediaRequest> activityResultLauncher) {
        this.launcher = activityResultLauncher;
    }

    static SentryFeedbackScreenshotPicker register(Activity activity, final OnScreenshotPicked onScreenshotPicked) {
        if (activity instanceof ComponentActivity) {
            return new SentryFeedbackScreenshotPicker(((ComponentActivity) activity).getActivityResultRegistry().register("sentry_user_feedback_screenshot_picker", new ActivityResultContracts.PickVisualMedia(), new ActivityResultCallback() { // from class: io.sentry.android.core.SentryFeedbackScreenshotPicker$$ExternalSyntheticLambda0
                @Override // androidx.activity.result.ActivityResultCallback
                public final void onActivityResult(Object obj) {
                    SentryFeedbackScreenshotPicker.lambda$register$0(SentryFeedbackScreenshotPicker.OnScreenshotPicked.this, (Uri) obj);
                }
            }));
        }
        return null;
    }

    static /* synthetic */ void lambda$register$0(OnScreenshotPicked onScreenshotPicked, Uri uri) {
        if (uri != null) {
            onScreenshotPicked.onScreenshotPicked(uri);
        }
    }

    void launch() {
        this.launcher.launch(new PickVisualMediaRequest.Builder().setMediaType(ActivityResultContracts.PickVisualMedia.ImageOnly.INSTANCE).build());
    }

    void unregister() {
        this.launcher.unregister();
    }
}
