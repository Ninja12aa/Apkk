package com.google.android.gms.common;

import com.google.android.gms.common.annotation.KeepName;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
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
