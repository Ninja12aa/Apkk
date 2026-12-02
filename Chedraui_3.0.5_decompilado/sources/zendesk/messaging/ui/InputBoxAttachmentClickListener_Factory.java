package zendesk.messaging.ui;

import androidx.appcompat.app.AppCompatActivity;
import dagger.internal.Factory;
import javax.inject.Provider;
import zendesk.belvedere.ImageStream;
import zendesk.messaging.BelvedereMediaHolder;

/* loaded from: classes3.dex */
public final class InputBoxAttachmentClickListener_Factory implements Factory<InputBoxAttachmentClickListener> {
    private final Provider<AppCompatActivity> activityProvider;
    private final Provider<BelvedereMediaHolder> belvedereMediaHolderProvider;
    private final Provider<ImageStream> imageStreamProvider;

    public InputBoxAttachmentClickListener_Factory(Provider<AppCompatActivity> provider, Provider<ImageStream> provider2, Provider<BelvedereMediaHolder> provider3) {
        this.activityProvider = provider;
        this.imageStreamProvider = provider2;
        this.belvedereMediaHolderProvider = provider3;
    }

    @Override // javax.inject.Provider
    public InputBoxAttachmentClickListener get() {
        return new InputBoxAttachmentClickListener(this.activityProvider.get(), this.imageStreamProvider.get(), this.belvedereMediaHolderProvider.get());
    }

    public static InputBoxAttachmentClickListener_Factory create(Provider<AppCompatActivity> provider, Provider<ImageStream> provider2, Provider<BelvedereMediaHolder> provider3) {
        return new InputBoxAttachmentClickListener_Factory(provider, provider2, provider3);
    }

    public static InputBoxAttachmentClickListener newInstance(AppCompatActivity appCompatActivity, ImageStream imageStream, BelvedereMediaHolder belvedereMediaHolder) {
        return new InputBoxAttachmentClickListener(appCompatActivity, imageStream, belvedereMediaHolder);
    }
}
