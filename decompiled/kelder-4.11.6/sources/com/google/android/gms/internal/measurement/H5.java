package com.google.android.gms.internal.measurement;

import com.google.common.util.concurrent.ListenableFuture;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import r3.InterfaceC1721z;

/* loaded from: classes.dex */
public final /* synthetic */ class H5 implements InterfaceC1721z {

    /* renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ H5 f6874b = new H5(0);

    /* renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ H5 f6875c = new H5(2);

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6876a;

    public /* synthetic */ H5(int i5) {
        this.f6876a = i5;
    }

    @Override // r3.InterfaceC1721z
    public final ListenableFuture apply(Object obj) {
        switch (this.f6876a) {
            case 0:
                D2.d dVar = (D2.d) obj;
                throw new G5(dVar.f1196S.f6718S, dVar.getMessage(), dVar);
            case 1:
                throw null;
            default:
                return r3.K.d(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING);
        }
    }
}
