package com.google.android.gms.common.api.internal;

import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.common.api.Status;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public interface IStatusCallback extends IInterface {

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static abstract class a extends f2.b implements IStatusCallback {
        public a() {
            super("com.google.android.gms.common.api.internal.IStatusCallback");
        }

        @Override // f2.b
        protected final boolean D0(int i6, Parcel parcel, Parcel parcel2, int i7) {
            if (i6 == 1) {
                Status status = (Status) f2.c.a(parcel, Status.CREATOR);
                f2.c.b(parcel);
                C(status);
                return true;
            }
            return false;
        }
    }

    void C(Status status);
}
