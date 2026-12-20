package com.medallia.digital.mobilesdk;

import com.medallia.digital.mobilesdk.MDExternalError;

/* loaded from: classes3.dex */
class y2 extends MedalliaDigitalError {

    /* renamed from: a, reason: collision with root package name */
    private final MDExternalError f24798a;

    protected y2(int i10, MDExternalError.ExternalError externalError, String str) {
        super(i10, str);
        this.f24798a = externalError != null ? new MDExternalError(externalError) : null;
    }

    protected MDExternalError a() {
        return this.f24798a;
    }
}
