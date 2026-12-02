package io.sentry.android.replay;

import io.sentry.ScreenshotStrategyType;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract /* synthetic */ class r {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f9630a;

    static {
        int[] iArr = new int[ScreenshotStrategyType.values().length];
        try {
            iArr[ScreenshotStrategyType.CANVAS.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[ScreenshotStrategyType.PIXEL_COPY.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        f9630a = iArr;
    }
}
