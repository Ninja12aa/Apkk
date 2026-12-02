package com.onesignal;

import com.onesignal.WebViewManager;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;
import s5.h;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@Metadata
/* loaded from: classes.dex */
public class OSInAppMessageContent {

    @Nullable
    private String contentHtml;

    @Nullable
    private Double displayDuration;

    @Nullable
    private WebViewManager.Position displayLocation;
    private boolean isFullBleed;
    private int pageHeight;
    private boolean useHeightMargin;
    private boolean useWidthMargin;

    public OSInAppMessageContent(@NotNull JSONObject jSONObject) {
        boolean z6;
        h.f(jSONObject, "jsonObject");
        this.useHeightMargin = true;
        this.useWidthMargin = true;
        this.contentHtml = jSONObject.optString(OSInAppMessageContentKt.HTML);
        this.displayDuration = Double.valueOf(jSONObject.optDouble(OSInAppMessageContentKt.DISPLAY_DURATION));
        JSONObject optJSONObject = jSONObject.optJSONObject(OSInAppMessageContentKt.STYLES);
        if (optJSONObject != null) {
            z6 = optJSONObject.optBoolean(OSInAppMessageContentKt.REMOVE_HEIGHT_MARGIN, false);
        } else {
            z6 = false;
        }
        this.useHeightMargin = !z6;
        this.useWidthMargin = !(optJSONObject != null ? optJSONObject.optBoolean(OSInAppMessageContentKt.REMOVE_WIDTH_MARGIN, false) : false);
        this.isFullBleed = !this.useHeightMargin;
    }

    @Nullable
    public final String getContentHtml() {
        return this.contentHtml;
    }

    @Nullable
    public final Double getDisplayDuration() {
        return this.displayDuration;
    }

    @Nullable
    public final WebViewManager.Position getDisplayLocation() {
        return this.displayLocation;
    }

    public final int getPageHeight() {
        return this.pageHeight;
    }

    public final boolean getUseHeightMargin() {
        return this.useHeightMargin;
    }

    public final boolean getUseWidthMargin() {
        return this.useWidthMargin;
    }

    public final boolean isFullBleed() {
        return this.isFullBleed;
    }

    public final void setContentHtml(@Nullable String str) {
        this.contentHtml = str;
    }

    public final void setDisplayDuration(@Nullable Double d6) {
        this.displayDuration = d6;
    }

    public final void setDisplayLocation(@Nullable WebViewManager.Position position) {
        this.displayLocation = position;
    }

    public final void setFullBleed(boolean z6) {
        this.isFullBleed = z6;
    }

    public final void setPageHeight(int i6) {
        this.pageHeight = i6;
    }

    public final void setUseHeightMargin(boolean z6) {
        this.useHeightMargin = z6;
    }

    public final void setUseWidthMargin(boolean z6) {
        this.useWidthMargin = z6;
    }
}
