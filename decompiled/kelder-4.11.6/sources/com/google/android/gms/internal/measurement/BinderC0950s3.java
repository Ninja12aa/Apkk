package com.google.android.gms.internal.measurement;

import android.os.Parcel;
import java.util.Objects;

/* renamed from: com.google.android.gms.internal.measurement.s3, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class BinderC0950s3 extends K2 implements InterfaceC0776a3 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ H.k f7546c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BinderC0950s3(C0915o3 c0915o3, H.k kVar) {
        super("com.google.android.gms.measurement.api.internal.IDynamiteUploadBatchesCallback");
        this.f7546c = kVar;
        Objects.requireNonNull(c0915o3);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0776a3
    public final void a() {
        this.f7546c.run();
    }

    @Override // com.google.android.gms.internal.measurement.K2
    public final boolean d(int i5, Parcel parcel, Parcel parcel2) {
        if (i5 != 2) {
            return false;
        }
        a();
        return true;
    }
}
