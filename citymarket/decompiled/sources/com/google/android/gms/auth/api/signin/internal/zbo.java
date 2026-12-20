package com.google.android.gms.auth.api.signin.internal;

import android.os.Parcel;

/* loaded from: classes.dex */
public abstract class zbo extends com.google.android.gms.internal.p000authapi.zbb implements zbp {
    public zbo() {
        super("com.google.android.gms.auth.api.signin.internal.IRevocationService");
    }

    @Override // com.google.android.gms.internal.p000authapi.zbb
    protected final boolean zba(int i10, Parcel parcel, Parcel parcel2, int i11) {
        if (i10 == 1) {
            zbc();
        } else {
            if (i10 != 2) {
                return false;
            }
            zbb();
        }
        return true;
    }
}
