package com.capacitorjs.plugins.camera;

import com.facebook.share.internal.ShareConstants;

/* loaded from: classes.dex */
public enum CameraSource {
    PROMPT("PROMPT"),
    CAMERA("CAMERA"),
    PHOTOS(ShareConstants.PHOTOS);

    private String source;

    public String getSource() {
        return this.source;
    }

    CameraSource(String str) {
        this.source = str;
    }
}
