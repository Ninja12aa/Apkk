package com.google.android.gms.internal.measurement;

import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.common.api.Status;
import p259q5.C3220u;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.ba, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractBinderC1577ba extends P4 implements IInterface {
    public AbstractBinderC1577ba() {
        super("com.google.android.gms.phenotype.internal.IPhenotypeCallbacks");
    }

    @Override // com.google.android.gms.internal.measurement.P4
    public final boolean l(int i10, Parcel parcel, Parcel parcel2) {
        switch (i10) {
            case 1:
                Status status = (Status) Q4.a(parcel, Status.CREATOR);
                Q4.d(parcel);
                C3220u.b(status, null, ((V9) this).f17766e);
                return true;
            case 2:
                Status status2 = (Status) Q4.a(parcel, Status.CREATOR);
                Q4.d(parcel);
                C3220u.b(status2, null, ((V9) this).f17766e);
                return true;
            case 3:
                Status status3 = (Status) Q4.a(parcel, Status.CREATOR);
                Q4.d(parcel);
                C3220u.b(status3, null, ((V9) this).f17766e);
                return true;
            case 4:
                Status status4 = (Status) Q4.a(parcel, Status.CREATOR);
                C1863s9 c1863s9 = (C1863s9) Q4.a(parcel, C1863s9.CREATOR);
                Q4.d(parcel);
                C3220u.b(status4, c1863s9, ((V9) this).f17766e);
                return true;
            case 5:
                Status status5 = (Status) Q4.a(parcel, Status.CREATOR);
                Q4.d(parcel);
                C3220u.b(status5, null, ((V9) this).f17766e);
                return true;
            case 6:
                Status status6 = (Status) Q4.a(parcel, Status.CREATOR);
                C1931w9 c1931w9 = (C1931w9) Q4.a(parcel, C1931w9.CREATOR);
                Q4.d(parcel);
                C3220u.b(status6, c1931w9, ((V9) this).f17766e);
                return true;
            case 7:
                Status status7 = (Status) Q4.a(parcel, Status.CREATOR);
                C1897u9 c1897u9 = (C1897u9) Q4.a(parcel, C1897u9.CREATOR);
                Q4.d(parcel);
                C3220u.b(status7, c1897u9, ((V9) this).f17766e);
                return true;
            case 8:
                Status status8 = (Status) Q4.a(parcel, Status.CREATOR);
                Q4.d(parcel);
                C3220u.b(status8, null, ((V9) this).f17766e);
                return true;
            case 9:
                Status status9 = (Status) Q4.a(parcel, Status.CREATOR);
                C1982z9 c1982z9 = (C1982z9) Q4.a(parcel, C1982z9.CREATOR);
                Q4.d(parcel);
                C3220u.b(status9, c1982z9, ((V9) this).f17766e);
                return true;
            case 10:
                Status status10 = (Status) Q4.a(parcel, Status.CREATOR);
                C1863s9 c1863s10 = (C1863s9) Q4.a(parcel, C1863s9.CREATOR);
                Q4.d(parcel);
                C3220u.b(status10, c1863s10, ((V9) this).f17766e);
                return true;
            case 11:
                Status status11 = (Status) Q4.a(parcel, Status.CREATOR);
                parcel.readLong();
                Q4.d(parcel);
                C3220u.b(status11, null, ((V9) this).f17766e);
                return true;
            case 12:
                Status status12 = (Status) Q4.a(parcel, Status.CREATOR);
                Q4.d(parcel);
                C3220u.b(status12, null, ((V9) this).f17766e);
                return true;
            case 13:
                Status status13 = (Status) Q4.a(parcel, Status.CREATOR);
                D9 d10 = (D9) Q4.a(parcel, D9.CREATOR);
                Q4.d(parcel);
                C3220u.b(status13, d10, ((V9) this).f17766e);
                return true;
            case 14:
                Status status14 = (Status) Q4.a(parcel, Status.CREATOR);
                Q4.d(parcel);
                C3220u.b(status14, null, ((V9) this).f17766e);
                return true;
            case 15:
                Status status15 = (Status) Q4.a(parcel, Status.CREATOR);
                Q4.d(parcel);
                C3220u.b(status15, null, ((V9) this).f17766e);
                return true;
            case 16:
                Status status16 = (Status) Q4.a(parcel, Status.CREATOR);
                long j10 = parcel.readLong();
                Q4.d(parcel);
                C3220u.b(status16, Long.valueOf(j10), ((V9) this).f17766e);
                return true;
            default:
                return false;
        }
    }
}
