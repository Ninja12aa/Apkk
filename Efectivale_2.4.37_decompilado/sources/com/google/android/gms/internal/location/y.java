package com.google.android.gms.internal.location;

import android.app.PendingIntent;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class y implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int M = u1.a.M(parcel);
        int i6 = 1;
        zzdd zzddVar = null;
        IBinder iBinder = null;
        IBinder iBinder2 = null;
        PendingIntent pendingIntent = null;
        IBinder iBinder3 = null;
        String str = null;
        while (parcel.dataPosition() < M) {
            int C = u1.a.C(parcel);
            switch (u1.a.u(C)) {
                case 1:
                    i6 = u1.a.E(parcel, C);
                    break;
                case 2:
                    zzddVar = (zzdd) u1.a.n(parcel, C, zzdd.CREATOR);
                    break;
                case 3:
                    iBinder = u1.a.D(parcel, C);
                    break;
                case 4:
                    pendingIntent = (PendingIntent) u1.a.n(parcel, C, PendingIntent.CREATOR);
                    break;
                case 5:
                    iBinder2 = u1.a.D(parcel, C);
                    break;
                case 6:
                    iBinder3 = u1.a.D(parcel, C);
                    break;
                case 7:
                default:
                    u1.a.L(parcel, C);
                    break;
                case 8:
                    str = u1.a.o(parcel, C);
                    break;
            }
        }
        u1.a.t(parcel, M);
        return new zzdf(i6, zzddVar, iBinder, iBinder2, pendingIntent, iBinder3, str);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i6) {
        return new zzdf[i6];
    }
}
