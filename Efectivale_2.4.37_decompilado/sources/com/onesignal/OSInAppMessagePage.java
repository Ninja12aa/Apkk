package com.onesignal;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;
import s5.h;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@Metadata
/* loaded from: classes.dex */
public class OSInAppMessagePage {

    @Nullable
    private String pageId;

    @Nullable
    private String pageIndex;

    public OSInAppMessagePage(@NotNull JSONObject jSONObject) {
        h.f(jSONObject, "jsonObject");
        this.pageId = jSONObject.optString(OSInAppMessagePageKt.PAGE_ID, null);
        this.pageIndex = jSONObject.optString(OSInAppMessagePageKt.PAGE_INDEX, null);
    }

    @Nullable
    public final String getPageId() {
        return this.pageId;
    }

    @Nullable
    public final String getPageIndex() {
        return this.pageIndex;
    }

    public final void setPageId(@Nullable String str) {
        this.pageId = str;
    }

    public final void setPageIndex(@Nullable String str) {
        this.pageIndex = str;
    }

    @NotNull
    public final JSONObject toJSONObject() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(OSInAppMessagePageKt.PAGE_ID, this.pageId);
            jSONObject.put(OSInAppMessagePageKt.PAGE_INDEX, this.pageIndex);
            return jSONObject;
        } catch (JSONException e6) {
            e6.printStackTrace();
            return jSONObject;
        }
    }
}
