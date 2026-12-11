package com.google.android.gms.internal.measurement;

import X2.AbstractC0270k;
import android.os.Parcel;
import com.google.android.gms.common.api.Status;
import k3.C1498k;

/* renamed from: com.google.android.gms.internal.measurement.c5, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class BinderC0798c5 extends K2 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f7277c = 2;

    /* renamed from: d, reason: collision with root package name */
    public final Object f7278d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BinderC0798c5(C0818e5 c0818e5, C2.k kVar) {
        super("com.google.android.gms.phenotype.internal.IFlagUpdateListener");
        this.f7278d = kVar;
    }

    @Override // com.google.android.gms.internal.measurement.K2
    public final boolean d(int i5, Parcel parcel, Parcel parcel2) {
        switch (this.f7277c) {
            case 0:
                if (i5 == 2) {
                    Status status = (Status) L2.a(parcel, Status.CREATOR);
                    byte[] createByteArray = parcel.createByteArray();
                    L2.d(parcel);
                    boolean z2 = status.f6718S <= 0;
                    C1498k c1498k = (C1498k) this.f7278d;
                    if (z2) {
                        try {
                            C0783b0 c0783b0 = C0783b0.f7248a;
                            int i6 = O.f7054a;
                            AbstractC0270k.a(status, X5.v(createByteArray, C0783b0.f7249b), c1498k);
                        } catch (C0974v0 e6) {
                            c1498k.a(e6);
                        }
                    } else {
                        AbstractC0270k.a(status, null, c1498k);
                    }
                    break;
                }
                break;
            case 1:
                C1498k c1498k2 = (C1498k) this.f7278d;
                switch (i5) {
                    case 1:
                        Status status2 = (Status) L2.a(parcel, Status.CREATOR);
                        L2.d(parcel);
                        AbstractC0270k.a(status2, null, c1498k2);
                        break;
                    case 2:
                        Status status3 = (Status) L2.a(parcel, Status.CREATOR);
                        L2.d(parcel);
                        AbstractC0270k.a(status3, null, c1498k2);
                        break;
                    case 3:
                        Status status4 = (Status) L2.a(parcel, Status.CREATOR);
                        L2.d(parcel);
                        AbstractC0270k.a(status4, null, c1498k2);
                        break;
                    case 4:
                        Status status5 = (Status) L2.a(parcel, Status.CREATOR);
                        V4 v4 = (V4) L2.a(parcel, V4.CREATOR);
                        L2.d(parcel);
                        AbstractC0270k.a(status5, v4, c1498k2);
                        break;
                    case 5:
                        Status status6 = (Status) L2.a(parcel, Status.CREATOR);
                        L2.d(parcel);
                        AbstractC0270k.a(status6, null, c1498k2);
                        break;
                    case 6:
                        Status status7 = (Status) L2.a(parcel, Status.CREATOR);
                        X4 x42 = (X4) L2.a(parcel, X4.CREATOR);
                        L2.d(parcel);
                        AbstractC0270k.a(status7, x42, c1498k2);
                        break;
                    case 7:
                        Status status8 = (Status) L2.a(parcel, Status.CREATOR);
                        W4 w42 = (W4) L2.a(parcel, W4.CREATOR);
                        L2.d(parcel);
                        AbstractC0270k.a(status8, w42, c1498k2);
                        break;
                    case 8:
                        Status status9 = (Status) L2.a(parcel, Status.CREATOR);
                        L2.d(parcel);
                        AbstractC0270k.a(status9, null, c1498k2);
                        break;
                    case 9:
                        Status status10 = (Status) L2.a(parcel, Status.CREATOR);
                        Y4 y42 = (Y4) L2.a(parcel, Y4.CREATOR);
                        L2.d(parcel);
                        AbstractC0270k.a(status10, y42, c1498k2);
                        break;
                    case 10:
                        Status status11 = (Status) L2.a(parcel, Status.CREATOR);
                        V4 v42 = (V4) L2.a(parcel, V4.CREATOR);
                        L2.d(parcel);
                        AbstractC0270k.a(status11, v42, c1498k2);
                        break;
                    case 11:
                        Status status12 = (Status) L2.a(parcel, Status.CREATOR);
                        parcel.readLong();
                        L2.d(parcel);
                        AbstractC0270k.a(status12, null, c1498k2);
                        break;
                    case 12:
                        Status status13 = (Status) L2.a(parcel, Status.CREATOR);
                        L2.d(parcel);
                        AbstractC0270k.a(status13, null, c1498k2);
                        break;
                    case 13:
                        Status status14 = (Status) L2.a(parcel, Status.CREATOR);
                        C0778a5 c0778a5 = (C0778a5) L2.a(parcel, C0778a5.CREATOR);
                        L2.d(parcel);
                        AbstractC0270k.a(status14, c0778a5, c1498k2);
                        break;
                    case 14:
                        Status status15 = (Status) L2.a(parcel, Status.CREATOR);
                        L2.d(parcel);
                        AbstractC0270k.a(status15, null, c1498k2);
                        break;
                    case 15:
                        Status status16 = (Status) L2.a(parcel, Status.CREATOR);
                        L2.d(parcel);
                        AbstractC0270k.a(status16, null, c1498k2);
                        break;
                    case 16:
                        Status status17 = (Status) L2.a(parcel, Status.CREATOR);
                        long readLong = parcel.readLong();
                        L2.d(parcel);
                        AbstractC0270k.a(status17, Long.valueOf(readLong), c1498k2);
                        break;
                }
                break;
            default:
                if (i5 == 2) {
                    byte[] createByteArray2 = parcel.createByteArray();
                    L2.d(parcel);
                    ((C2.k) this.f7278d).c(new P2(this, createByteArray2));
                    break;
                }
                break;
        }
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BinderC0798c5(C0818e5 c0818e5, C1498k c1498k) {
        super("com.google.android.gms.phenotype.internal.IGetStorageInfoCallbacks");
        this.f7278d = c1498k;
    }

    public BinderC0798c5(C1498k c1498k) {
        super("com.google.android.gms.phenotype.internal.IPhenotypeCallbacks");
        this.f7278d = c1498k;
    }
}
