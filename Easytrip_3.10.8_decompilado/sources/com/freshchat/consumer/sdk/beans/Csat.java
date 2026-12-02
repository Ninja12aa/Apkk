package com.freshchat.consumer.sdk.beans;

import com.google.gson.annotations.SerializedName;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes3.dex */
public class Csat {
    private long csatId;

    @SerializedName("initiated")
    private long initiatedTime;
    private boolean isMandatory;
    private boolean mobileUserCommentsAllowed;
    private String question;
    private transient CSatStatus status = CSatStatus.NOT_RATED;

    /* loaded from: classes3.dex */
    public enum CSatStatus {
        NOT_RATED(0),
        RATED_NOT_UPLOADED(1),
        UPLOADED(2);

        private final int intValue;

        CSatStatus(int i) {
            this.intValue = i;
        }

        public static CSatStatus fromInt(int i) {
            for (CSatStatus cSatStatus : values()) {
                if (cSatStatus.asInt() == i) {
                    return cSatStatus;
                }
            }
            return NOT_RATED;
        }

        public int asInt() {
            return this.intValue;
        }
    }

    public long getCsatId() {
        return this.csatId;
    }

    public long getInitiatedTime() {
        return this.initiatedTime;
    }

    public String getQuestion() {
        return this.question;
    }

    public CSatStatus getStatus() {
        return this.status;
    }

    public boolean isMandatory() {
        return this.isMandatory;
    }

    public boolean isMobileUserCommentsAllowed() {
        return this.mobileUserCommentsAllowed;
    }

    public void setCsatId(long j) {
        this.csatId = j;
    }

    public void setInitiatedTime(long j) {
        this.initiatedTime = j;
    }

    public void setMandatory(boolean z) {
        this.isMandatory = z;
    }

    public void setMobileUserCommentsAllowed(boolean z) {
        this.mobileUserCommentsAllowed = z;
    }

    public void setQuestion(String str) {
        this.question = str;
    }

    public void setStatus(CSatStatus cSatStatus) {
        this.status = cSatStatus;
    }

    public String toString() {
        return "Csat{csatId=" + this.csatId + ", question='" + this.question + "', mobileUserCommentsAllowed=" + this.mobileUserCommentsAllowed + ", isMandatory=" + this.isMandatory + ", status=" + this.status + ", initiatedTime=" + this.initiatedTime + AbstractJsonLexerKt.END_OBJ;
    }
}
