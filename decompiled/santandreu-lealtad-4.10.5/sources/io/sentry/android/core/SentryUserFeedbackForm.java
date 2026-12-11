package io.sentry.android.core;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.Application;
import android.content.ContentResolver;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.DialogInterface;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.webkit.MimeTypeMap;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.media3.common.MimeTypes;
import io.sentry.Attachment;
import io.sentry.Hint;
import io.sentry.IScopes;
import io.sentry.Sentry;
import io.sentry.SentryFeedbackOptions;
import io.sentry.SentryIntegrationPackageStorage;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.android.core.SentryFeedbackScreenshotPicker;
import io.sentry.android.core.SentryShakeDetector;
import io.sentry.protocol.Feedback;
import io.sentry.protocol.SentryId;
import io.sentry.protocol.User;
import io.sentry.util.ExceptionUtils;
import io.sentry.util.FileUtils;
import java.io.IOException;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.util.concurrent.Callable;

/* loaded from: classes4.dex */
public class SentryUserFeedbackForm extends AlertDialog {
    private final SentryId associatedEventId;
    private SentryId currentReplayId;
    private DialogInterface.OnDismissListener delegate;
    private boolean isCancelable;
    private final SentryFeedbackOptions resolvedFeedbackOptions;
    private SentryFeedbackScreenshotPicker screenshotPicker;
    private Uri selectedImageUri;
    private SentryShakeDetector shakeDetector;
    private Application.ActivityLifecycleCallbacks shakeLifecycleCallbacks;

    public interface OptionsConfiguration {
        void configure(Context context, SentryFeedbackOptions sentryFeedbackOptions);
    }

    SentryUserFeedbackForm(Context context, int i, SentryId sentryId, OptionsConfiguration optionsConfiguration, SentryFeedbackOptions.OptionsConfigurator optionsConfigurator) {
        super(context, i);
        this.isCancelable = false;
        this.associatedEventId = sentryId;
        SentryFeedbackOptions sentryFeedbackOptions = new SentryFeedbackOptions(Sentry.getCurrentScopes().getOptions().getFeedbackOptions());
        this.resolvedFeedbackOptions = sentryFeedbackOptions;
        if (optionsConfiguration != null) {
            optionsConfiguration.configure(context, sentryFeedbackOptions);
        }
        if (optionsConfigurator != null) {
            optionsConfigurator.configure(sentryFeedbackOptions);
        }
        SentryIntegrationPackageStorage.getInstance().addIntegration("UserFeedbackWidget");
        maybeStartShakeDetection(context);
    }

    private void maybeStartShakeDetection(Context context) {
        Activity activity;
        SentryFeedbackOptions feedbackOptions = Sentry.getCurrentScopes().getOptions().getFeedbackOptions();
        if (!this.resolvedFeedbackOptions.isUseShakeGesture() || feedbackOptions.getShakeController().isOnShakeEnabled() || (activity = getActivity(context)) == null) {
            return;
        }
        this.shakeDetector = new SentryShakeDetector(Sentry.getCurrentScopes().getOptions().getLogger());
        WeakReference<Activity> weakReference = new WeakReference<>(activity);
        this.shakeDetector.start(activity, shakeListener(weakReference));
        Application application = activity.getApplication();
        ShakeLifecycleCallbacks shakeLifecycleCallbacks = new ShakeLifecycleCallbacks(weakReference);
        this.shakeLifecycleCallbacks = shakeLifecycleCallbacks;
        application.registerActivityLifecycleCallbacks(shakeLifecycleCallbacks);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void stopShakeDetection() {
        SentryShakeDetector sentryShakeDetector = this.shakeDetector;
        if (sentryShakeDetector != null) {
            sentryShakeDetector.close();
            this.shakeDetector = null;
        }
        if (this.shakeLifecycleCallbacks != null) {
            Activity activity = getActivity(getContext());
            if (activity != null) {
                activity.getApplication().unregisterActivityLifecycleCallbacks(this.shakeLifecycleCallbacks);
            }
            this.shakeLifecycleCallbacks = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public SentryShakeDetector.Listener shakeListener(final WeakReference<Activity> weakReference) {
        return new SentryShakeDetector.Listener() { // from class: io.sentry.android.core.SentryUserFeedbackForm$$ExternalSyntheticLambda0
            @Override // io.sentry.android.core.SentryShakeDetector.Listener
            public final void onShake() {
                SentryUserFeedbackForm.this.m1793xee1b1d02(weakReference);
            }
        };
    }

    /* renamed from: lambda$shakeListener$1$io-sentry-android-core-SentryUserFeedbackForm, reason: not valid java name */
    /* synthetic */ void m1793xee1b1d02(WeakReference weakReference) {
        final Activity activity;
        if (Sentry.getCurrentScopes().getOptions().getFeedbackOptions().getShakeController().isOnShakeEnabled() || (activity = (Activity) weakReference.get()) == null || activity.isFinishing() || activity.isDestroyed()) {
            return;
        }
        activity.runOnUiThread(new Runnable() { // from class: io.sentry.android.core.SentryUserFeedbackForm$$ExternalSyntheticLambda4
            @Override // java.lang.Runnable
            public final void run() {
                SentryUserFeedbackForm.this.m1792x78a0f6c1(activity);
            }
        });
    }

    /* renamed from: lambda$shakeListener$0$io-sentry-android-core-SentryUserFeedbackForm, reason: not valid java name */
    /* synthetic */ void m1792x78a0f6c1(Activity activity) {
        if (activity.isFinishing() || activity.isDestroyed()) {
            return;
        }
        show();
    }

    private static Activity getActivity(Context context) {
        while (context instanceof ContextWrapper) {
            if (context instanceof Activity) {
                return (Activity) context;
            }
            context = ((ContextWrapper) context).getBaseContext();
        }
        return null;
    }

    private class ShakeLifecycleCallbacks implements Application.ActivityLifecycleCallbacks {
        private final WeakReference<Activity> activityRef;

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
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

        ShakeLifecycleCallbacks(WeakReference<Activity> weakReference) {
            this.activityRef = weakReference;
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
            if (activity != this.activityRef.get() || SentryUserFeedbackForm.this.shakeDetector == null) {
                return;
            }
            SentryUserFeedbackForm.this.shakeDetector.start(activity, SentryUserFeedbackForm.this.shakeListener(this.activityRef));
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
            if (activity != this.activityRef.get() || SentryUserFeedbackForm.this.shakeDetector == null) {
                return;
            }
            SentryUserFeedbackForm.this.shakeDetector.stop();
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
            if (activity == this.activityRef.get()) {
                SentryUserFeedbackForm.this.stopShakeDetection();
            }
        }
    }

    @Override // android.app.Dialog
    public void setCancelable(boolean z) {
        super.setCancelable(z);
        this.isCancelable = z;
    }

    @Override // android.app.AlertDialog, android.app.Dialog
    protected void onCreate(Bundle bundle) {
        User user;
        super.onCreate(bundle);
        setContentView(R.layout.sentry_dialog_user_feedback);
        Window window = getWindow();
        if (window != null) {
            window.clearFlags(131072);
        }
        setCancelable(this.isCancelable);
        final SentryFeedbackOptions sentryFeedbackOptions = this.resolvedFeedbackOptions;
        TextView textView = (TextView) findViewById(R.id.sentry_dialog_user_feedback_title);
        ImageView imageView = (ImageView) findViewById(R.id.sentry_dialog_user_feedback_logo);
        final TextView textView2 = (TextView) findViewById(R.id.sentry_dialog_user_feedback_txt_name);
        final EditText editText = (EditText) findViewById(R.id.sentry_dialog_user_feedback_edt_name);
        final TextView textView3 = (TextView) findViewById(R.id.sentry_dialog_user_feedback_txt_email);
        final EditText editText2 = (EditText) findViewById(R.id.sentry_dialog_user_feedback_edt_email);
        final TextView textView4 = (TextView) findViewById(R.id.sentry_dialog_user_feedback_txt_description);
        final EditText editText3 = (EditText) findViewById(R.id.sentry_dialog_user_feedback_edt_description);
        Button button = (Button) findViewById(R.id.sentry_dialog_user_feedback_btn_send);
        Button button2 = (Button) findViewById(R.id.sentry_dialog_user_feedback_btn_cancel);
        final Button button3 = (Button) findViewById(R.id.sentry_dialog_user_feedback_btn_add_screenshot);
        button3.setVisibility(8);
        button3.setOnClickListener(new View.OnClickListener() { // from class: io.sentry.android.core.SentryUserFeedbackForm$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SentryUserFeedbackForm.this.m1788lambda$onCreate$2$iosentryandroidcoreSentryUserFeedbackForm(button3, sentryFeedbackOptions, view);
            }
        });
        if (sentryFeedbackOptions.isShowBranding()) {
            imageView.setVisibility(0);
        } else {
            imageView.setVisibility(8);
        }
        if (!sentryFeedbackOptions.isShowName() && !sentryFeedbackOptions.isNameRequired()) {
            textView2.setVisibility(8);
            editText.setVisibility(8);
        } else {
            textView2.setVisibility(0);
            editText.setVisibility(0);
            textView2.setText(sentryFeedbackOptions.getNameLabel());
            editText.setHint(sentryFeedbackOptions.getNamePlaceholder());
            if (sentryFeedbackOptions.isNameRequired()) {
                textView2.append(sentryFeedbackOptions.getIsRequiredLabel());
            }
        }
        if (!sentryFeedbackOptions.isShowEmail() && !sentryFeedbackOptions.isEmailRequired()) {
            textView3.setVisibility(8);
            editText2.setVisibility(8);
        } else {
            textView3.setVisibility(0);
            editText2.setVisibility(0);
            textView3.setText(sentryFeedbackOptions.getEmailLabel());
            editText2.setHint(sentryFeedbackOptions.getEmailPlaceholder());
            if (sentryFeedbackOptions.isEmailRequired()) {
                textView3.append(sentryFeedbackOptions.getIsRequiredLabel());
            }
        }
        if (sentryFeedbackOptions.isUseSentryUser() && (user = Sentry.getCurrentScopes().getScope().getUser()) != null) {
            editText.setText(user.getUsername());
            editText2.setText(user.getEmail());
        }
        textView4.setText(sentryFeedbackOptions.getMessageLabel());
        textView4.append(sentryFeedbackOptions.getIsRequiredLabel());
        editText3.setHint(sentryFeedbackOptions.getMessagePlaceholder());
        textView.setText(sentryFeedbackOptions.getFormTitle());
        button.setText(sentryFeedbackOptions.getSubmitButtonLabel());
        button.setOnClickListener(new View.OnClickListener() { // from class: io.sentry.android.core.SentryUserFeedbackForm$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SentryUserFeedbackForm.this.m1789lambda$onCreate$3$iosentryandroidcoreSentryUserFeedbackForm(editText, editText2, editText3, sentryFeedbackOptions, textView2, textView3, textView4, view);
            }
        });
        button2.setText(sentryFeedbackOptions.getCancelButtonLabel());
        button2.setOnClickListener(new View.OnClickListener() { // from class: io.sentry.android.core.SentryUserFeedbackForm$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SentryUserFeedbackForm.this.m1790lambda$onCreate$4$iosentryandroidcoreSentryUserFeedbackForm(view);
            }
        });
        setOnDismissListener(this.delegate);
    }

    /* renamed from: lambda$onCreate$2$io-sentry-android-core-SentryUserFeedbackForm, reason: not valid java name */
    /* synthetic */ void m1788lambda$onCreate$2$iosentryandroidcoreSentryUserFeedbackForm(Button button, SentryFeedbackOptions sentryFeedbackOptions, View view) {
        if (this.selectedImageUri == null) {
            SentryFeedbackScreenshotPicker sentryFeedbackScreenshotPicker = this.screenshotPicker;
            if (sentryFeedbackScreenshotPicker != null) {
                try {
                    sentryFeedbackScreenshotPicker.launch();
                    return;
                } catch (LinkageError e) {
                    Sentry.getCurrentScopes().getOptions().getLogger().log(SentryLevel.ERROR, "Failed to launch the screenshot picker.", e);
                    return;
                } catch (Throwable th) {
                    ExceptionUtils.rethrowIfFatal(th);
                    Sentry.getCurrentScopes().getOptions().getLogger().log(SentryLevel.ERROR, "Failed to launch the screenshot picker.", th);
                    return;
                }
            }
            return;
        }
        this.selectedImageUri = null;
        button.setText(sentryFeedbackOptions.getAddScreenshotButtonLabel());
    }

    /* renamed from: lambda$onCreate$3$io-sentry-android-core-SentryUserFeedbackForm, reason: not valid java name */
    /* synthetic */ void m1789lambda$onCreate$3$iosentryandroidcoreSentryUserFeedbackForm(EditText editText, EditText editText2, EditText editText3, SentryFeedbackOptions sentryFeedbackOptions, TextView textView, TextView textView2, TextView textView3, View view) {
        String trim = editText.getText().toString().trim();
        String trim2 = editText2.getText().toString().trim();
        String trim3 = editText3.getText().toString().trim();
        if (trim.isEmpty() && sentryFeedbackOptions.isNameRequired()) {
            editText.setError(textView.getText());
            return;
        }
        if (trim2.isEmpty() && sentryFeedbackOptions.isEmailRequired()) {
            editText2.setError(textView2.getText());
            return;
        }
        if (trim3.isEmpty()) {
            editText3.setError(textView3.getText());
            return;
        }
        Feedback feedback = new Feedback(trim3);
        feedback.setName(trim);
        feedback.setContactEmail(trim2);
        SentryId sentryId = this.associatedEventId;
        if (sentryId != null) {
            feedback.setAssociatedEventId(sentryId);
        }
        SentryId sentryId2 = this.currentReplayId;
        if (sentryId2 != null) {
            feedback.setReplayId(sentryId2);
        }
        Hint hint = new Hint();
        maybeAddImageAttachment(hint);
        if (!Sentry.feedback().capture(feedback, hint).equals(SentryId.EMPTY_ID)) {
            Toast.makeText(getContext(), sentryFeedbackOptions.getSuccessMessageText(), 0).show();
            SentryFeedbackOptions.SentryFeedbackCallback onSubmitSuccess = sentryFeedbackOptions.getOnSubmitSuccess();
            if (onSubmitSuccess != null) {
                try {
                    onSubmitSuccess.call(feedback);
                } catch (Exception e) {
                    Sentry.getCurrentScopes().getOptions().getLogger().log(SentryLevel.ERROR, "onSubmitSuccess callback threw an exception.", e);
                }
            }
        } else {
            SentryFeedbackOptions.SentryFeedbackCallback onSubmitError = sentryFeedbackOptions.getOnSubmitError();
            if (onSubmitError != null) {
                try {
                    onSubmitError.call(feedback);
                } catch (Exception e2) {
                    Sentry.getCurrentScopes().getOptions().getLogger().log(SentryLevel.ERROR, "onSubmitError callback threw an exception.", e2);
                }
            }
        }
        cancel();
    }

    /* renamed from: lambda$onCreate$4$io-sentry-android-core-SentryUserFeedbackForm, reason: not valid java name */
    /* synthetic */ void m1790lambda$onCreate$4$iosentryandroidcoreSentryUserFeedbackForm(View view) {
        cancel();
    }

    @Override // android.app.Dialog
    public void setOnDismissListener(DialogInterface.OnDismissListener onDismissListener) {
        this.delegate = onDismissListener;
        final SentryOptions options = Sentry.getCurrentScopes().getOptions();
        final Runnable onFormClose = options.getFeedbackOptions().getOnFormClose();
        if (onFormClose != null) {
            super.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: io.sentry.android.core.SentryUserFeedbackForm$$ExternalSyntheticLambda7
                @Override // android.content.DialogInterface.OnDismissListener
                public final void onDismiss(DialogInterface dialogInterface) {
                    SentryUserFeedbackForm.this.m1791xaf430a43(onFormClose, options, dialogInterface);
                }
            });
        } else {
            super.setOnDismissListener(this.delegate);
        }
    }

    /* renamed from: lambda$setOnDismissListener$5$io-sentry-android-core-SentryUserFeedbackForm, reason: not valid java name */
    /* synthetic */ void m1791xaf430a43(Runnable runnable, SentryOptions sentryOptions, DialogInterface dialogInterface) {
        try {
            runnable.run();
        } catch (Exception e) {
            sentryOptions.getLogger().log(SentryLevel.ERROR, "onFormClose callback threw an exception.", e);
        }
        this.currentReplayId = null;
        DialogInterface.OnDismissListener onDismissListener = this.delegate;
        if (onDismissListener != null) {
            onDismissListener.onDismiss(dialogInterface);
        }
    }

    @Override // android.app.Dialog
    protected void onStart() {
        super.onStart();
        EditText editText = (EditText) findViewById(R.id.sentry_dialog_user_feedback_edt_description);
        editText.getText().clear();
        editText.setError(null);
        SentryOptions options = Sentry.getCurrentScopes().getOptions();
        maybeRegisterScreenshotPicker(options);
        SentryFeedbackOptions feedbackOptions = options.getFeedbackOptions();
        FeedbackShakeIntegration feedbackShakeIntegration = getFeedbackShakeIntegration();
        Activity activity = getActivity(getContext());
        if (feedbackShakeIntegration != null && activity != null) {
            feedbackShakeIntegration.onDialogVisible(activity, this);
        }
        Runnable onFormOpen = feedbackOptions.getOnFormOpen();
        if (onFormOpen != null) {
            try {
                onFormOpen.run();
            } catch (Exception e) {
                options.getLogger().log(SentryLevel.ERROR, "onFormOpen callback threw an exception.", e);
            }
        }
        options.getReplayController().captureReplay(false);
        this.currentReplayId = options.getReplayController().getReplayId();
    }

    @Override // android.app.Dialog
    protected void onStop() {
        super.onStop();
        SentryFeedbackScreenshotPicker sentryFeedbackScreenshotPicker = this.screenshotPicker;
        if (sentryFeedbackScreenshotPicker != null) {
            sentryFeedbackScreenshotPicker.unregister();
            this.screenshotPicker = null;
        }
        FeedbackShakeIntegration feedbackShakeIntegration = getFeedbackShakeIntegration();
        if (feedbackShakeIntegration != null) {
            feedbackShakeIntegration.onDialogGone(this);
        }
    }

    private void maybeRegisterScreenshotPicker(final SentryOptions sentryOptions) {
        final Button button = (Button) findViewById(R.id.sentry_dialog_user_feedback_btn_add_screenshot);
        this.selectedImageUri = null;
        button.setText(this.resolvedFeedbackOptions.getAddScreenshotButtonLabel());
        if (this.resolvedFeedbackOptions.isEnableAttachScreenshot()) {
            Activity activity = getActivity(getContext());
            if (activity != null && isScreenshotPickerAvailable(sentryOptions)) {
                try {
                    this.screenshotPicker = SentryFeedbackScreenshotPicker.register(activity, new SentryFeedbackScreenshotPicker.OnScreenshotPicked() { // from class: io.sentry.android.core.SentryUserFeedbackForm$$ExternalSyntheticLambda5
                        @Override // io.sentry.android.core.SentryFeedbackScreenshotPicker.OnScreenshotPicked
                        public final void onScreenshotPicked(Uri uri) {
                            SentryUserFeedbackForm.this.m1787xdfa9214c(sentryOptions, button, uri);
                        }
                    });
                } catch (LinkageError e) {
                    sentryOptions.getLogger().log(SentryLevel.INFO, "androidx.activity is too old for the screenshot picker.", e);
                } catch (Throwable th) {
                    ExceptionUtils.rethrowIfFatal(th);
                    sentryOptions.getLogger().log(SentryLevel.ERROR, "Failed to register the screenshot picker.", th);
                }
            }
            if (this.screenshotPicker != null) {
                button.setVisibility(0);
            } else {
                button.setVisibility(8);
                sentryOptions.getLogger().log(SentryLevel.WARNING, "Feedback screenshot button won't be shown. It requires the androidx.activity dependency and the feedback form being shown from a ComponentActivity.", new Object[0]);
            }
        }
    }

    private boolean isScreenshotPickerAvailable(SentryOptions sentryOptions) {
        io.sentry.util.LoadClass loadClass = this.resolvedFeedbackOptions.getLoadClass();
        return loadClass.isClassAvailable("androidx.activity.ComponentActivity", sentryOptions) && loadClass.isClassAvailable("androidx.activity.result.contract.ActivityResultContracts$PickVisualMedia", sentryOptions);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: onScreenshotPicked, reason: merged with bridge method [inline-methods] */
    public void m1787xdfa9214c(SentryOptions sentryOptions, Button button, Uri uri) {
        if (getUriSize(sentryOptions, getContext().getContentResolver(), uri) > sentryOptions.getMaxAttachmentSize()) {
            sentryOptions.getLogger().log(SentryLevel.WARNING, "Selected screenshot is larger than the maxAttachmentSize of %d bytes, dropping it.", Long.valueOf(sentryOptions.getMaxAttachmentSize()));
            Toast.makeText(getContext(), this.resolvedFeedbackOptions.getScreenshotTooLargeMessageText(), 0).show();
        } else {
            this.selectedImageUri = uri;
            button.setText(this.resolvedFeedbackOptions.getRemoveScreenshotButtonLabel());
        }
    }

    private void maybeAddImageAttachment(Hint hint) {
        final Uri uri = this.selectedImageUri;
        if (uri == null) {
            return;
        }
        try {
            final ContentResolver contentResolver = getContext().getContentResolver();
            String type = contentResolver.getType(uri);
            if (type == null) {
                type = MimeTypes.IMAGE_PNG;
            }
            String str = type;
            String extensionFromMimeType = MimeTypeMap.getSingleton().getExtensionFromMimeType(str);
            if (extensionFromMimeType == null) {
                extensionFromMimeType = "png";
            }
            hint.addAttachment(new Attachment((Callable<byte[]>) new Callable() { // from class: io.sentry.android.core.SentryUserFeedbackForm$$ExternalSyntheticLambda6
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    byte[] readUriBytes;
                    readUriBytes = SentryUserFeedbackForm.readUriBytes(contentResolver, uri, Sentry.getCurrentScopes().getOptions().getMaxAttachmentSize());
                    return readUriBytes;
                }
            }, "screenshot." + extensionFromMimeType, str, "event.attachment", false));
        } catch (Throwable th) {
            ExceptionUtils.rethrowIfFatal(th);
            Sentry.getCurrentScopes().getOptions().getLogger().log(SentryLevel.ERROR, "Failed to attach image to feedback.", th);
        }
    }

    private static long getUriSize(SentryOptions sentryOptions, ContentResolver contentResolver, Uri uri) {
        int columnIndex;
        try {
            Cursor query = contentResolver.query(uri, null, null, null, null);
            if (query != null) {
                try {
                    if (query.moveToFirst() && (columnIndex = query.getColumnIndex("_size")) != -1 && !query.isNull(columnIndex)) {
                        long j = query.getLong(columnIndex);
                        if (query != null) {
                            query.close();
                        }
                        return j;
                    }
                } finally {
                }
            }
            if (query == null) {
                return -1L;
            }
            query.close();
            return -1L;
        } catch (Throwable th) {
            ExceptionUtils.rethrowIfFatal(th);
            sentryOptions.getLogger().log(SentryLevel.WARNING, "Unable to determine the size of the selected screenshot, the attachment size limit is applied when the feedback is captured.", th);
            return -1L;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static byte[] readUriBytes(ContentResolver contentResolver, Uri uri, long j) throws IOException {
        InputStream openInputStream = contentResolver.openInputStream(uri);
        if (openInputStream == null) {
            throw new IOException("Unable to open image attachment: " + uri);
        }
        return FileUtils.inputStreamToByteArray(openInputStream, j);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        FeedbackShakeIntegration feedbackShakeIntegration = getFeedbackShakeIntegration();
        if (feedbackShakeIntegration != null) {
            feedbackShakeIntegration.onDialogGone(this);
        }
    }

    private FeedbackShakeIntegration getFeedbackShakeIntegration() {
        SentryFeedbackOptions.IShakeController shakeController = Sentry.getCurrentScopes().getOptions().getFeedbackOptions().getShakeController();
        if (shakeController instanceof FeedbackShakeIntegration) {
            return (FeedbackShakeIntegration) shakeController;
        }
        return null;
    }

    @Override // android.app.Dialog
    public void show() {
        IScopes currentScopes = Sentry.getCurrentScopes();
        SentryOptions options = currentScopes.getOptions();
        if (!currentScopes.isEnabled() || !options.isEnabled()) {
            options.getLogger().log(SentryLevel.WARNING, "Sentry is disabled. Feedback dialog won't be shown.", new Object[0]);
        } else {
            super.show();
        }
    }

    public static class Builder {
        SentryId associatedEventId;
        OptionsConfiguration configuration;
        SentryFeedbackOptions.OptionsConfigurator configurator;
        final Context context;
        final int themeResId;

        public Builder(Context context) {
            this(context, 0);
        }

        public Builder(Context context, int i) {
            this(context, i, null);
        }

        public Builder(Context context, OptionsConfiguration optionsConfiguration) {
            this(context, 0, optionsConfiguration);
        }

        public Builder(Context context, int i, OptionsConfiguration optionsConfiguration) {
            this.context = context;
            this.themeResId = i;
            this.configuration = optionsConfiguration;
        }

        public Builder configurator(SentryFeedbackOptions.OptionsConfigurator optionsConfigurator) {
            this.configurator = optionsConfigurator;
            return this;
        }

        public Builder associatedEventId(SentryId sentryId) {
            this.associatedEventId = sentryId;
            return this;
        }

        public SentryUserFeedbackForm create() {
            return new SentryUserFeedbackForm(this.context, this.themeResId, this.associatedEventId, this.configuration, this.configurator);
        }
    }
}
