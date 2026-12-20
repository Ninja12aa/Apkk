package com.google.android.gms.internal.identity;

import N5.k;
import N5.l;
import android.os.IInterface;
import android.os.Parcel;
import p259q5.C3220u;

/* JADX INFO: renamed from: com.google.android.gms.internal.location.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@21.2.0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractBinderC1526b extends BinderC1530f implements IInterface {
    public AbstractBinderC1526b() {
        super("com.google.android.gms.location.internal.ISettingsCallbacks");
    }

    @Override // com.google.android.gms.internal.identity.BinderC1530f
    public final boolean l(int i10, Parcel parcel) {
        if (i10 != 1) {
            return false;
        }
        l lVar = (l) u.a(parcel, l.CREATOR);
        u.c(parcel);
        C3220u.a(lVar.f5040a, new k(lVar), ((E) this).f17175e);
        return true;
    }
}
