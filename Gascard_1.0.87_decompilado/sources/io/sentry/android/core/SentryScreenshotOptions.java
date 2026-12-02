package io.sentry.android.core;

import io.sentry.k1;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class SentryScreenshotOptions extends k1 {
    @Override // io.sentry.k1
    public final void setMaskAllImages(boolean z3) {
        super.setMaskAllImages(z3);
        if (z3) {
            addMaskViewClass(k1.WEB_VIEW_CLASS_NAME);
            addMaskViewClass(k1.VIDEO_VIEW_CLASS_NAME);
            addMaskViewClass(k1.CAMERAX_PREVIEW_VIEW_CLASS_NAME);
            addMaskViewClass(k1.ANDROIDX_MEDIA_VIEW_CLASS_NAME);
            addMaskViewClass(k1.EXOPLAYER_CLASS_NAME);
            addMaskViewClass(k1.EXOPLAYER_STYLED_CLASS_NAME);
            return;
        }
        getMaskViewClasses().remove(k1.WEB_VIEW_CLASS_NAME);
        getMaskViewClasses().remove(k1.VIDEO_VIEW_CLASS_NAME);
        getMaskViewClasses().remove(k1.CAMERAX_PREVIEW_VIEW_CLASS_NAME);
        getMaskViewClasses().remove(k1.ANDROIDX_MEDIA_VIEW_CLASS_NAME);
        getMaskViewClasses().remove(k1.EXOPLAYER_CLASS_NAME);
        getMaskViewClasses().remove(k1.EXOPLAYER_STYLED_CLASS_NAME);
    }

    @Override // io.sentry.k1
    public final void trackCustomMasking() {
    }
}
