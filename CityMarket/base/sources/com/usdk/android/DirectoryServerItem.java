package com.usdk.android;

import com.google.gson.annotations.SerializedName;

/* JADX INFO: loaded from: classes3.dex */
class DirectoryServerItem {

    @SerializedName("directoryServerID")
    private String dsIdentifier;

    @SerializedName("messageVersion")
    private String messageVersion;

    @SerializedName("threeDSMethodURL")
    private String threeDSMethodURL;

    @SerializedName("threeDSServerTransID")
    private String threeDSServerTransID;

    public String getDsIdentifier() {
        return this.dsIdentifier;
    }

    public String getMessageVersion() {
        return this.messageVersion;
    }

    public String getThreeDSMethodURL() {
        return this.threeDSMethodURL;
    }

    public String getThreeDSServerTransID() {
        return this.threeDSServerTransID;
    }

    public void setDsIdentifier(String str) {
        this.dsIdentifier = str;
    }

    public void setMessageVersion(String str) {
        this.messageVersion = str;
    }

    public void setThreeDSMethodURL(String str) {
        this.threeDSMethodURL = str;
    }

    public void setThreeDSServerTransID(String str) {
        this.threeDSServerTransID = str;
    }
}
