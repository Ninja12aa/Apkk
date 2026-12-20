package com.usdk.android;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
class SupportedVersionResponse {

    @SerializedName("directoryServers")
    private List<DirectoryServerItem> directoryServers;

    @SerializedName("extraAuthParams")
    private Map<String, Object> extraAuthParams;

    public List<DirectoryServerItem> getDirectoryServers() {
        return this.directoryServers;
    }

    public Map<String, Object> getExtraAuthParams() {
        return this.extraAuthParams;
    }

    public void setDirectoryServers(List<DirectoryServerItem> list) {
        this.directoryServers = list;
    }

    public void setExtraAuthParams(Map<String, Object> map) {
        this.extraAuthParams = map;
    }
}
