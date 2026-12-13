package com.capacitorjs.plugins.camera;

import com.facebook.share.internal.ShareConstants;

/* loaded from: classes.dex */
public enum CameraResultType {
    BASE64("base64"),
    URI(ShareConstants.MEDIA_URI),
    DATAURL("dataUrl");

    private String type;

    public String getType() {
        return this.type;
    }

    CameraResultType(String str) {
        this.type = str;
    }
}
