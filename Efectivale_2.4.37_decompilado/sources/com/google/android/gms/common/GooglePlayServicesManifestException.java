package com.google.android.gms.common;

import com.google.android.gms.common.annotation.KeepName;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@KeepName
/* loaded from: classes.dex */
public abstract class GooglePlayServicesManifestException extends IllegalStateException {

    /* renamed from: b, reason: collision with root package name */
    private final int f7029b;

    public GooglePlayServicesManifestException(int i6, String str) {
        super(str);
        this.f7029b = i6;
    }
}
