package com.onesignal;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONObject;
import s5.h;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@Metadata
/* loaded from: classes.dex */
public final class OSNotificationIntentExtras {

    @Nullable
    private JSONArray dataArray;

    @Nullable
    private JSONObject jsonData;

    public OSNotificationIntentExtras(@Nullable JSONArray jSONArray, @Nullable JSONObject jSONObject) {
        this.dataArray = jSONArray;
        this.jsonData = jSONObject;
    }

    public static /* synthetic */ OSNotificationIntentExtras copy$default(OSNotificationIntentExtras oSNotificationIntentExtras, JSONArray jSONArray, JSONObject jSONObject, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            jSONArray = oSNotificationIntentExtras.dataArray;
        }
        if ((i6 & 2) != 0) {
            jSONObject = oSNotificationIntentExtras.jsonData;
        }
        return oSNotificationIntentExtras.copy(jSONArray, jSONObject);
    }

    @Nullable
    public final JSONArray component1() {
        return this.dataArray;
    }

    @Nullable
    public final JSONObject component2() {
        return this.jsonData;
    }

    @NotNull
    public final OSNotificationIntentExtras copy(@Nullable JSONArray jSONArray, @Nullable JSONObject jSONObject) {
        return new OSNotificationIntentExtras(jSONArray, jSONObject);
    }

    public boolean equals(@Nullable Object obj) {
        if (this != obj) {
            if (obj instanceof OSNotificationIntentExtras) {
                OSNotificationIntentExtras oSNotificationIntentExtras = (OSNotificationIntentExtras) obj;
                if (!h.a(this.dataArray, oSNotificationIntentExtras.dataArray) || !h.a(this.jsonData, oSNotificationIntentExtras.jsonData)) {
                    return false;
                }
                return true;
            }
            return false;
        }
        return true;
    }

    @Nullable
    public final JSONArray getDataArray() {
        return this.dataArray;
    }

    @Nullable
    public final JSONObject getJsonData() {
        return this.jsonData;
    }

    public int hashCode() {
        int i6;
        JSONArray jSONArray = this.dataArray;
        int i7 = 0;
        if (jSONArray != null) {
            i6 = jSONArray.hashCode();
        } else {
            i6 = 0;
        }
        int i8 = i6 * 31;
        JSONObject jSONObject = this.jsonData;
        if (jSONObject != null) {
            i7 = jSONObject.hashCode();
        }
        return i8 + i7;
    }

    public final void setDataArray(@Nullable JSONArray jSONArray) {
        this.dataArray = jSONArray;
    }

    public final void setJsonData(@Nullable JSONObject jSONObject) {
        this.jsonData = jSONObject;
    }

    @NotNull
    public String toString() {
        return "OSNotificationIntentExtras(dataArray=" + this.dataArray + ", jsonData=" + this.jsonData + ")";
    }
}
