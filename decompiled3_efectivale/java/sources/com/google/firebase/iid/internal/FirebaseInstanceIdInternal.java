package com.google.firebase.iid.internal;

import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.tasks.c;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
@KeepForSdk
/* loaded from: classes.dex */
public interface FirebaseInstanceIdInternal {

    /* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
    @KeepForSdk
    /* loaded from: classes.dex */
    public interface NewTokenListener {
    }

    c a();

    void b(NewTokenListener newTokenListener);

    String c();
}
