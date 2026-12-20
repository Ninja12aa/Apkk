package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import android.graphics.Point;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: classes.dex */
public final class A implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iX = p291s5.b.x(parcel);
        String strG = null;
        String strG2 = null;
        byte[] bArrB = null;
        Point[] pointArr = null;
        C2319s c2319s = null;
        C2334v c2334v = null;
        C2339w c2339w = null;
        C2349y c2349y = null;
        C2344x c2344x = null;
        C2324t c2324t = null;
        C2305p c2305p = null;
        C2310q c2310q = null;
        r rVar = null;
        int iS = 0;
        int iS2 = 0;
        while (parcel.dataPosition() < iX) {
            int i10 = parcel.readInt();
            switch ((char) i10) {
                case 1:
                    iS = p291s5.b.s(parcel, i10);
                    break;
                case 2:
                    strG = p291s5.b.g(parcel, i10);
                    break;
                case 3:
                    strG2 = p291s5.b.g(parcel, i10);
                    break;
                case 4:
                    bArrB = p291s5.b.b(parcel, i10);
                    break;
                case 5:
                    pointArr = (Point[]) p291s5.b.j(parcel, i10, Point.CREATOR);
                    break;
                case 6:
                    iS2 = p291s5.b.s(parcel, i10);
                    break;
                case 7:
                    c2319s = (C2319s) p291s5.b.f(parcel, i10, C2319s.CREATOR);
                    break;
                case '\b':
                    c2334v = (C2334v) p291s5.b.f(parcel, i10, C2334v.CREATOR);
                    break;
                case '\t':
                    c2339w = (C2339w) p291s5.b.f(parcel, i10, C2339w.CREATOR);
                    break;
                case '\n':
                    c2349y = (C2349y) p291s5.b.f(parcel, i10, C2349y.CREATOR);
                    break;
                case 11:
                    c2344x = (C2344x) p291s5.b.f(parcel, i10, C2344x.CREATOR);
                    break;
                case '\f':
                    c2324t = (C2324t) p291s5.b.f(parcel, i10, C2324t.CREATOR);
                    break;
                case '\r':
                    c2305p = (C2305p) p291s5.b.f(parcel, i10, C2305p.CREATOR);
                    break;
                case 14:
                    c2310q = (C2310q) p291s5.b.f(parcel, i10, C2310q.CREATOR);
                    break;
                case 15:
                    rVar = (r) p291s5.b.f(parcel, i10, r.CREATOR);
                    break;
                default:
                    p291s5.b.w(parcel, i10);
                    break;
            }
        }
        p291s5.b.l(parcel, iX);
        return new C2354z(iS, strG, strG2, bArrB, pointArr, iS2, c2319s, c2334v, c2339w, c2349y, c2344x, c2324t, c2305p, c2310q, rVar);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new C2354z[i10];
    }
}
