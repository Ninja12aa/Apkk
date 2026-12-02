package com.onesignal.influence.domain;

import com.onesignal.influence.OSInfluenceConstants;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONObject;
import s5.h;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@Metadata
/* loaded from: classes.dex */
public final class OSInfluence {

    @Nullable
    private JSONArray ids;

    @NotNull
    private OSInfluenceChannel influenceChannel;

    @NotNull
    private OSInfluenceType influenceType;

    public OSInfluence(@NotNull String str) {
        h.f(str, "jsonString");
        JSONObject jSONObject = new JSONObject(str);
        String string = jSONObject.getString(OSInfluenceConstants.INFLUENCE_CHANNEL);
        String string2 = jSONObject.getString(OSInfluenceConstants.INFLUENCE_TYPE);
        String string3 = jSONObject.getString(OSInfluenceConstants.INFLUENCE_IDS);
        this.influenceChannel = OSInfluenceChannel.Companion.fromString(string);
        this.influenceType = OSInfluenceType.Companion.fromString(string2);
        h.e(string3, "ids");
        this.ids = string3.length() == 0 ? null : new JSONArray(string3);
    }

    @NotNull
    public final OSInfluence copy() {
        return new OSInfluence(this.influenceChannel, this.influenceType, this.ids);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && h.a(OSInfluence.class, obj.getClass())) {
            OSInfluence oSInfluence = (OSInfluence) obj;
            if (this.influenceChannel == oSInfluence.influenceChannel && this.influenceType == oSInfluence.influenceType) {
                return true;
            }
        }
        return false;
    }

    @Nullable
    public final String getDirectId() {
        JSONArray jSONArray = this.ids;
        if (jSONArray == null || jSONArray.length() <= 0) {
            return null;
        }
        return jSONArray.getString(0);
    }

    @Nullable
    public final JSONArray getIds() {
        return this.ids;
    }

    @NotNull
    public final OSInfluenceChannel getInfluenceChannel() {
        return this.influenceChannel;
    }

    @NotNull
    public final OSInfluenceType getInfluenceType() {
        return this.influenceType;
    }

    public int hashCode() {
        return (this.influenceChannel.hashCode() * 31) + this.influenceType.hashCode();
    }

    public final void setIds(@Nullable JSONArray jSONArray) {
        this.ids = jSONArray;
    }

    public final void setInfluenceType(@NotNull OSInfluenceType oSInfluenceType) {
        h.f(oSInfluenceType, "<set-?>");
        this.influenceType = oSInfluenceType;
    }

    @NotNull
    public final String toJSONString() {
        String str;
        JSONObject put = new JSONObject().put(OSInfluenceConstants.INFLUENCE_CHANNEL, this.influenceChannel.toString()).put(OSInfluenceConstants.INFLUENCE_TYPE, this.influenceType.toString());
        JSONArray jSONArray = this.ids;
        if (jSONArray != null) {
            str = String.valueOf(jSONArray);
        } else {
            str = "";
        }
        String jSONObject = put.put(OSInfluenceConstants.INFLUENCE_IDS, str).toString();
        h.e(jSONObject, "JSONObject()\n        .pu…e \"\")\n        .toString()");
        return jSONObject;
    }

    @NotNull
    public String toString() {
        return "SessionInfluence{influenceChannel=" + this.influenceChannel + ", influenceType=" + this.influenceType + ", ids=" + this.ids + '}';
    }

    public OSInfluence(@NotNull OSInfluenceChannel oSInfluenceChannel, @NotNull OSInfluenceType oSInfluenceType, @Nullable JSONArray jSONArray) {
        h.f(oSInfluenceChannel, "influenceChannel");
        h.f(oSInfluenceType, "influenceType");
        this.influenceChannel = oSInfluenceChannel;
        this.influenceType = oSInfluenceType;
        this.ids = jSONArray;
    }
}
