package androidx.window.area;

import android.content.Context;
import android.view.Window;
import androidx.window.area.utils.PresentationWindowCompatUtils;
import androidx.window.extensions.area.ExtensionWindowAreaPresentation;
import androidx.window.extensions.area.WindowAreaComponent;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: RearDisplayPresentationSessionPresenterImpl.kt */
/* loaded from: classes.dex */
public final class RearDisplayPresentationSessionPresenterImpl implements WindowAreaSessionPresenter {
    private final Context context;
    private final ExtensionWindowAreaPresentation presentation;
    private final Window window;
    private final WindowAreaComponent windowAreaComponent;

    public RearDisplayPresentationSessionPresenterImpl(WindowAreaComponent windowAreaComponent, ExtensionWindowAreaPresentation presentation, int i) {
        Window windowBeforeVendorApiLevel4;
        Intrinsics.checkNotNullParameter(windowAreaComponent, "windowAreaComponent");
        Intrinsics.checkNotNullParameter(presentation, "presentation");
        this.windowAreaComponent = windowAreaComponent;
        this.presentation = presentation;
        Context presentationContext = presentation.getPresentationContext();
        Intrinsics.checkNotNullExpressionValue(presentationContext, "getPresentationContext(...)");
        this.context = presentationContext;
        if (i >= 4) {
            windowBeforeVendorApiLevel4 = presentation.getWindow();
        } else {
            windowBeforeVendorApiLevel4 = PresentationWindowCompatUtils.INSTANCE.getWindowBeforeVendorApiLevel4(presentation);
        }
        this.window = windowBeforeVendorApiLevel4;
    }
}
