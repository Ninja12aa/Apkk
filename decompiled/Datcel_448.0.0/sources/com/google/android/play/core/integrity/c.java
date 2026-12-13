package com.google.android.play.core.integrity;

import com.google.android.play.core.integrity.StandardIntegrityManager;

/* loaded from: classes.dex */
final class c extends StandardIntegrityManager.PrepareIntegrityTokenRequest.Builder {

    /* renamed from: a, reason: collision with root package name */
    private long f10719a;

    /* renamed from: b, reason: collision with root package name */
    private byte f10720b;

    public final StandardIntegrityManager.PrepareIntegrityTokenRequest.Builder a(int i9) {
        this.f10720b = (byte) (this.f10720b | 2);
        return this;
    }

    @Override // com.google.android.play.core.integrity.StandardIntegrityManager.PrepareIntegrityTokenRequest.Builder
    public final StandardIntegrityManager.PrepareIntegrityTokenRequest build() {
        if (this.f10720b == 3) {
            return new e(this.f10719a, 0, null);
        }
        StringBuilder sb = new StringBuilder();
        if ((this.f10720b & 1) == 0) {
            sb.append(" cloudProjectNumber");
        }
        if ((this.f10720b & 2) == 0) {
            sb.append(" webViewRequestMode");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
    }

    @Override // com.google.android.play.core.integrity.StandardIntegrityManager.PrepareIntegrityTokenRequest.Builder
    public final StandardIntegrityManager.PrepareIntegrityTokenRequest.Builder setCloudProjectNumber(long j9) {
        this.f10719a = j9;
        this.f10720b = (byte) (this.f10720b | 1);
        return this;
    }
}
