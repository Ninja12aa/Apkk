package com.google.firebase.iid.internal;

import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.tasks.c;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@KeepForSdk
/* loaded from: classes.dex */
public interface FirebaseInstanceIdInternal {

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    @KeepForSdk
    /* loaded from: classes.dex */
    public interface NewTokenListener {
    }

    c a();

    void b(NewTokenListener newTokenListener);

    String c();
}
