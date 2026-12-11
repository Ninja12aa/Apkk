package io.sentry;

import io.sentry.protocol.Feedback;
import io.sentry.protocol.SentryId;
import io.sentry.util.LoadClass;

/* loaded from: classes4.dex */
public final class SentryFeedbackOptions {
    private CharSequence addScreenshotButtonLabel;
    private CharSequence cancelButtonLabel;
    private CharSequence emailLabel;
    private CharSequence emailPlaceholder;
    private boolean enableAttachScreenshot;
    private CharSequence formTitle;
    private IFormHandler iFormHandler;
    private boolean isEmailRequired;
    private boolean isNameRequired;
    private CharSequence isRequiredLabel;
    private LoadClass loadClass;
    private CharSequence messageLabel;
    private CharSequence messagePlaceholder;
    private CharSequence nameLabel;
    private CharSequence namePlaceholder;
    private Runnable onFormClose;
    private Runnable onFormOpen;
    private SentryFeedbackCallback onSubmitError;
    private SentryFeedbackCallback onSubmitSuccess;
    private CharSequence removeScreenshotButtonLabel;
    private CharSequence screenshotTooLargeMessageText;
    private IShakeController shakeController;
    private boolean showBranding;
    private boolean showEmail;
    private boolean showName;
    private CharSequence submitButtonLabel;
    private CharSequence successMessageText;
    private boolean useSentryUser;
    private boolean useShakeGesture;

    public interface IFormHandler {
        void showForm(SentryId sentryId, OptionsConfigurator optionsConfigurator);
    }

    public interface IShakeController {
        void disableOnShake();

        void enableOnShake();

        boolean isOnShakeEnabled();
    }

    public interface OptionsConfigurator {
        void configure(SentryFeedbackOptions sentryFeedbackOptions);
    }

    public interface SentryFeedbackCallback {
        void call(Feedback feedback);
    }

    SentryFeedbackOptions(IFormHandler iFormHandler, IShakeController iShakeController, LoadClass loadClass) {
        this.isNameRequired = false;
        this.showName = true;
        this.isEmailRequired = false;
        this.showEmail = true;
        this.useSentryUser = true;
        this.showBranding = true;
        this.useShakeGesture = false;
        this.enableAttachScreenshot = true;
        this.formTitle = "Report a Bug";
        this.submitButtonLabel = "Send Bug Report";
        this.cancelButtonLabel = "Cancel";
        this.nameLabel = "Name";
        this.namePlaceholder = "Your Name";
        this.emailLabel = "Email";
        this.emailPlaceholder = "your.email@example.org";
        this.isRequiredLabel = " (Required)";
        this.messageLabel = "Description";
        this.messagePlaceholder = "What's the bug? What did you expect?";
        this.successMessageText = "Thank you for your report!";
        this.addScreenshotButtonLabel = "Add a screenshot";
        this.removeScreenshotButtonLabel = "Remove screenshot";
        this.screenshotTooLargeMessageText = "Screenshot is too large";
        this.iFormHandler = iFormHandler;
        this.shakeController = iShakeController;
        this.loadClass = loadClass;
    }

    public SentryFeedbackOptions(SentryFeedbackOptions sentryFeedbackOptions) {
        this.isNameRequired = false;
        this.showName = true;
        this.isEmailRequired = false;
        this.showEmail = true;
        this.useSentryUser = true;
        this.showBranding = true;
        this.useShakeGesture = false;
        this.enableAttachScreenshot = true;
        this.formTitle = "Report a Bug";
        this.submitButtonLabel = "Send Bug Report";
        this.cancelButtonLabel = "Cancel";
        this.nameLabel = "Name";
        this.namePlaceholder = "Your Name";
        this.emailLabel = "Email";
        this.emailPlaceholder = "your.email@example.org";
        this.isRequiredLabel = " (Required)";
        this.messageLabel = "Description";
        this.messagePlaceholder = "What's the bug? What did you expect?";
        this.successMessageText = "Thank you for your report!";
        this.addScreenshotButtonLabel = "Add a screenshot";
        this.removeScreenshotButtonLabel = "Remove screenshot";
        this.screenshotTooLargeMessageText = "Screenshot is too large";
        this.isNameRequired = sentryFeedbackOptions.isNameRequired;
        this.showName = sentryFeedbackOptions.showName;
        this.isEmailRequired = sentryFeedbackOptions.isEmailRequired;
        this.showEmail = sentryFeedbackOptions.showEmail;
        this.useSentryUser = sentryFeedbackOptions.useSentryUser;
        this.showBranding = sentryFeedbackOptions.showBranding;
        this.useShakeGesture = sentryFeedbackOptions.useShakeGesture;
        this.enableAttachScreenshot = sentryFeedbackOptions.enableAttachScreenshot;
        this.formTitle = sentryFeedbackOptions.formTitle;
        this.submitButtonLabel = sentryFeedbackOptions.submitButtonLabel;
        this.cancelButtonLabel = sentryFeedbackOptions.cancelButtonLabel;
        this.nameLabel = sentryFeedbackOptions.nameLabel;
        this.namePlaceholder = sentryFeedbackOptions.namePlaceholder;
        this.emailLabel = sentryFeedbackOptions.emailLabel;
        this.emailPlaceholder = sentryFeedbackOptions.emailPlaceholder;
        this.isRequiredLabel = sentryFeedbackOptions.isRequiredLabel;
        this.messageLabel = sentryFeedbackOptions.messageLabel;
        this.messagePlaceholder = sentryFeedbackOptions.messagePlaceholder;
        this.successMessageText = sentryFeedbackOptions.successMessageText;
        this.addScreenshotButtonLabel = sentryFeedbackOptions.addScreenshotButtonLabel;
        this.removeScreenshotButtonLabel = sentryFeedbackOptions.removeScreenshotButtonLabel;
        this.screenshotTooLargeMessageText = sentryFeedbackOptions.screenshotTooLargeMessageText;
        this.onFormOpen = sentryFeedbackOptions.onFormOpen;
        this.onFormClose = sentryFeedbackOptions.onFormClose;
        this.onSubmitSuccess = sentryFeedbackOptions.onSubmitSuccess;
        this.onSubmitError = sentryFeedbackOptions.onSubmitError;
        this.iFormHandler = sentryFeedbackOptions.iFormHandler;
        this.shakeController = sentryFeedbackOptions.shakeController;
        this.loadClass = sentryFeedbackOptions.loadClass;
    }

    public boolean isNameRequired() {
        return this.isNameRequired;
    }

    public void setNameRequired(boolean z) {
        this.isNameRequired = z;
    }

    public boolean isShowName() {
        return this.showName;
    }

    public void setShowName(boolean z) {
        this.showName = z;
    }

    public boolean isEmailRequired() {
        return this.isEmailRequired;
    }

    public void setEmailRequired(boolean z) {
        this.isEmailRequired = z;
    }

    public boolean isShowEmail() {
        return this.showEmail;
    }

    public void setShowEmail(boolean z) {
        this.showEmail = z;
    }

    public boolean isUseSentryUser() {
        return this.useSentryUser;
    }

    public void setUseSentryUser(boolean z) {
        this.useSentryUser = z;
    }

    public boolean isShowBranding() {
        return this.showBranding;
    }

    public void setShowBranding(boolean z) {
        this.showBranding = z;
    }

    public boolean isUseShakeGesture() {
        return this.useShakeGesture;
    }

    public void setUseShakeGesture(boolean z) {
        this.useShakeGesture = z;
    }

    public boolean isEnableAttachScreenshot() {
        return this.enableAttachScreenshot;
    }

    public void setEnableAttachScreenshot(boolean z) {
        this.enableAttachScreenshot = z;
    }

    public CharSequence getFormTitle() {
        return this.formTitle;
    }

    public void setFormTitle(CharSequence charSequence) {
        this.formTitle = charSequence;
    }

    public CharSequence getSubmitButtonLabel() {
        return this.submitButtonLabel;
    }

    public void setSubmitButtonLabel(CharSequence charSequence) {
        this.submitButtonLabel = charSequence;
    }

    public CharSequence getCancelButtonLabel() {
        return this.cancelButtonLabel;
    }

    public void setCancelButtonLabel(CharSequence charSequence) {
        this.cancelButtonLabel = charSequence;
    }

    public CharSequence getNameLabel() {
        return this.nameLabel;
    }

    public void setNameLabel(CharSequence charSequence) {
        this.nameLabel = charSequence;
    }

    public CharSequence getNamePlaceholder() {
        return this.namePlaceholder;
    }

    public void setNamePlaceholder(CharSequence charSequence) {
        this.namePlaceholder = charSequence;
    }

    public CharSequence getEmailLabel() {
        return this.emailLabel;
    }

    public void setEmailLabel(CharSequence charSequence) {
        this.emailLabel = charSequence;
    }

    public CharSequence getEmailPlaceholder() {
        return this.emailPlaceholder;
    }

    public void setEmailPlaceholder(CharSequence charSequence) {
        this.emailPlaceholder = charSequence;
    }

    public CharSequence getIsRequiredLabel() {
        return this.isRequiredLabel;
    }

    public void setIsRequiredLabel(CharSequence charSequence) {
        this.isRequiredLabel = charSequence;
    }

    public CharSequence getMessageLabel() {
        return this.messageLabel;
    }

    public void setMessageLabel(CharSequence charSequence) {
        this.messageLabel = charSequence;
    }

    public CharSequence getMessagePlaceholder() {
        return this.messagePlaceholder;
    }

    public void setMessagePlaceholder(CharSequence charSequence) {
        this.messagePlaceholder = charSequence;
    }

    public CharSequence getSuccessMessageText() {
        return this.successMessageText;
    }

    public void setSuccessMessageText(CharSequence charSequence) {
        this.successMessageText = charSequence;
    }

    public CharSequence getAddScreenshotButtonLabel() {
        return this.addScreenshotButtonLabel;
    }

    public void setAddScreenshotButtonLabel(CharSequence charSequence) {
        this.addScreenshotButtonLabel = charSequence;
    }

    public CharSequence getRemoveScreenshotButtonLabel() {
        return this.removeScreenshotButtonLabel;
    }

    public void setRemoveScreenshotButtonLabel(CharSequence charSequence) {
        this.removeScreenshotButtonLabel = charSequence;
    }

    public CharSequence getScreenshotTooLargeMessageText() {
        return this.screenshotTooLargeMessageText;
    }

    public void setScreenshotTooLargeMessageText(CharSequence charSequence) {
        this.screenshotTooLargeMessageText = charSequence;
    }

    public Runnable getOnFormOpen() {
        return this.onFormOpen;
    }

    public void setOnFormOpen(Runnable runnable) {
        this.onFormOpen = runnable;
    }

    public Runnable getOnFormClose() {
        return this.onFormClose;
    }

    public void setOnFormClose(Runnable runnable) {
        this.onFormClose = runnable;
    }

    public SentryFeedbackCallback getOnSubmitSuccess() {
        return this.onSubmitSuccess;
    }

    public void setOnSubmitSuccess(SentryFeedbackCallback sentryFeedbackCallback) {
        this.onSubmitSuccess = sentryFeedbackCallback;
    }

    public SentryFeedbackCallback getOnSubmitError() {
        return this.onSubmitError;
    }

    public void setOnSubmitError(SentryFeedbackCallback sentryFeedbackCallback) {
        this.onSubmitError = sentryFeedbackCallback;
    }

    public void setFormHandler(IFormHandler iFormHandler) {
        this.iFormHandler = iFormHandler;
    }

    public IFormHandler getFormHandler() {
        return this.iFormHandler;
    }

    public void setShakeController(IShakeController iShakeController) {
        this.shakeController = iShakeController;
    }

    public IShakeController getShakeController() {
        return this.shakeController;
    }

    public String toString() {
        return "SentryFeedbackOptions{isNameRequired=" + this.isNameRequired + ", showName=" + this.showName + ", isEmailRequired=" + this.isEmailRequired + ", showEmail=" + this.showEmail + ", useSentryUser=" + this.useSentryUser + ", showBranding=" + this.showBranding + ", useShakeGesture=" + this.useShakeGesture + ", enableScreenshot=" + this.enableAttachScreenshot + ", formTitle='" + ((Object) this.formTitle) + "', submitButtonLabel='" + ((Object) this.submitButtonLabel) + "', cancelButtonLabel='" + ((Object) this.cancelButtonLabel) + "', nameLabel='" + ((Object) this.nameLabel) + "', namePlaceholder='" + ((Object) this.namePlaceholder) + "', emailLabel='" + ((Object) this.emailLabel) + "', emailPlaceholder='" + ((Object) this.emailPlaceholder) + "', isRequiredLabel='" + ((Object) this.isRequiredLabel) + "', messageLabel='" + ((Object) this.messageLabel) + "', messagePlaceholder='" + ((Object) this.messagePlaceholder) + "', addScreenshotButtonLabel='" + ((Object) this.addScreenshotButtonLabel) + "', removeScreenshotButtonLabel='" + ((Object) this.removeScreenshotButtonLabel) + "', screenshotTooLargeMessageText='" + ((Object) this.screenshotTooLargeMessageText) + "'}";
    }

    public LoadClass getLoadClass() {
        return this.loadClass;
    }

    public void setLoadClass(LoadClass loadClass) {
        this.loadClass = loadClass;
    }
}
