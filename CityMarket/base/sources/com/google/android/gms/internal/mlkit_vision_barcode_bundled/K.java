package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: classes.dex */
public final class K implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iX = p291s5.b.x(parcel);
        C2329u c2329u = null;
        String strG = null;
        String strG2 = null;
        C2334v[] c2334vArr = null;
        C2319s[] c2319sArr = null;
        String[] strArrH = null;
        C2295n[] c2295nArr = null;
        while (parcel.dataPosition() < iX) {
            int i10 = parcel.readInt();
            switch ((char) i10) {
                case 1:
                    c2329u = (C2329u) p291s5.b.f(parcel, i10, C2329u.CREATOR);
                    break;
                case 2:
                    strG = p291s5.b.g(parcel, i10);
                    break;
                case 3:
                    strG2 = p291s5.b.g(parcel, i10);
                    break;
                case 4:
                    c2334vArr = (C2334v[]) p291s5.b.j(parcel, i10, C2334v.CREATOR);
                    break;
                case 5:
                    c2319sArr = (C2319s[]) p291s5.b.j(parcel, i10, C2319s.CREATOR);
                    break;
                case 6:
                    strArrH = p291s5.b.h(parcel, i10);
                    break;
                case 7:
                    c2295nArr = (C2295n[]) p291s5.b.j(parcel, i10, C2295n.CREATOR);
                    break;
                default:
                    p291s5.b.w(parcel, i10);
                    break;
            }
        }
        p291s5.b.l(parcel, iX);
        return new C2310q(c2329u, strG, strG2, c2334vArr, c2319sArr, strArrH, c2295nArr);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new C2310q[i10];
    }
}
