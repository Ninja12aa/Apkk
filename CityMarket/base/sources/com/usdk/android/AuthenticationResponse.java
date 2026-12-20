package com.usdk.android;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import org.emvco.threeds.core.MessageExtension;

/* JADX INFO: loaded from: classes3.dex */
class AuthenticationResponse {

    @SerializedName("acsReferenceNumber")
    private String acsReferenceNumber;

    @SerializedName("acsSignedContent")
    private String acsSignedContent;

    @SerializedName("acsTransID")
    private String acsTransID;

    @SerializedName("messageExtension")
    private List<MessageExtension> messageExtensions;

    @SerializedName("messageType")
    private String messageType;

    @SerializedName("messageVersion")
    private String messageVersion;

    @SerializedName("threeDSServerTransID")
    private String threeDSServerTransID;

    @SerializedName("transStatus")
    private String transStatus;

    public String getAcsReferenceNumber() {
        return this.acsReferenceNumber;
    }

    public String getAcsSignedContent() {
        return this.acsSignedContent;
    }

    public String getAcsTransID() {
        return this.acsTransID;
    }

    public List<MessageExtension> getMessageExtensions() {
        return this.messageExtensions;
    }

    public String getMessageType() {
        return this.messageType;
    }

    public String getMessageVersion() {
        return this.messageVersion;
    }

    public String getThreeDSServerTransID() {
        return this.threeDSServerTransID;
    }

    public String getTransStatus() {
        return this.transStatus;
    }

    public void setAcsReferenceNumber(String str) {
        this.acsReferenceNumber = str;
    }

    public void setAcsSignedContent(String str) {
        this.acsSignedContent = str;
    }

    public void setAcsTransID(String str) {
        this.acsTransID = str;
    }

    public void setMessageExtensions(List<MessageExtension> list) {
        this.messageExtensions = list;
    }

    public void setMessageType(String str) {
        this.messageType = str;
    }

    public void setMessageVersion(String str) {
        this.messageVersion = str;
    }

    public void setThreeDSServerTransID(String str) {
        this.threeDSServerTransID = str;
    }

    public void setTransStatus(String str) {
        this.transStatus = str;
    }
}
