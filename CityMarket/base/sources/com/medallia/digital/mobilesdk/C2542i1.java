package com.medallia.digital.mobilesdk;

/* JADX INFO: renamed from: com.medallia.digital.mobilesdk.i1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
class C2542i1 extends MedalliaDigitalError {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final MDExternalError f24850a;

    public C2542i1(int i10, MDExternalError.ExternalError externalError, String str) {
        super(i10, str);
        this.f24850a = externalError != null ? new MDExternalError(externalError) : null;
    }

    public MDExternalError a() {
        return this.f24850a;
    }
}
