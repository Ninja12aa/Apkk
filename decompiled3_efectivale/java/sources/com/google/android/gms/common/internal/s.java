package com.google.android.gms.common.internal;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.Feature;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public final class s implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int M = u1.a.M(parcel);
        Bundle bundle = null;
        ConnectionTelemetryConfiguration connectionTelemetryConfiguration = null;
        int i6 = 0;
        Feature[] featureArr = null;
        while (parcel.dataPosition() < M) {
            int C = u1.a.C(parcel);
            int u6 = u1.a.u(C);
            if (u6 != 1) {
                if (u6 != 2) {
                    if (u6 != 3) {
                        if (u6 != 4) {
                            u1.a.L(parcel, C);
                        } else {
                            connectionTelemetryConfiguration = (ConnectionTelemetryConfiguration) u1.a.n(parcel, C, ConnectionTelemetryConfiguration.CREATOR);
                        }
                    } else {
                        i6 = u1.a.E(parcel, C);
                    }
                } else {
                    featureArr = (Feature[]) u1.a.r(parcel, C, Feature.CREATOR);
                }
            } else {
                bundle = u1.a.f(parcel, C);
            }
        }
        u1.a.t(parcel, M);
        return new zzk(bundle, featureArr, i6, connectionTelemetryConfiguration);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i6) {
        return new zzk[i6];
    }
}
