package com.usdk.android;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class ScaDeviceInfo {
    private String deviceAngle;
    private String deviceCookie;
    private LocalBioAuth localBioAuth;
    private Map<String, String> usdkPrompt;
    private Map<String, Object> webauthn;

    public String getDeviceAngle() {
        return this.deviceAngle;
    }

    public String getDeviceCookie() {
        return this.deviceCookie;
    }

    public LocalBioAuth getLocalBioAuth() {
        return this.localBioAuth;
    }

    public Map<String, String> getUsdkPrompt() {
        return this.usdkPrompt;
    }

    public Map<String, Object> getWebauthn() {
        return this.webauthn;
    }

    public void setDeviceAngle(String str) {
        this.deviceAngle = str;
    }

    public void setDeviceCookie(String str) {
        this.deviceCookie = str;
    }

    public void setLocalBioAuth(LocalBioAuth localBioAuth) {
        this.localBioAuth = localBioAuth;
    }

    public void setUsdkPrompt(String str, String str2) {
        HashMap map = new HashMap();
        this.usdkPrompt = map;
        map.put("input", str);
        this.usdkPrompt.put("typing", str2);
    }

    public void setWebauthn(String str, String str2) {
        HashMap map = new HashMap();
        map.put("loginId", str);
        map.put("credential", a0.f26128b.fromJson(str2, Map.class));
        HashMap map2 = new HashMap();
        this.webauthn = map2;
        map2.put("login", map);
    }
}
