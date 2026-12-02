package W2;

import B0.C0039b;
import B0.C0040c;
import B0.U;
import B0.Z;
import B0.c0;
import L0.C0125l;
import L0.I;
import L0.K;
import android.os.Parcelable;
import androidx.versionedparcelable.ParcelImpl;
import com.google.android.gms.location.LocationAvailability;
import com.google.android.gms.location.LocationRequest;
import com.google.android.gms.location.LocationResult;
import com.google.android.gms.maps.GoogleMapOptions;
import com.google.android.gms.maps.model.CameraPosition;
import com.google.android.libraries.barhopper.RecognitionOptions;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class F implements Parcelable.Creator {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4828a;

    public /* synthetic */ F(int i6) {
        this.f4828a = i6;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: CFG modification limit reached, blocks count: 669
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:64)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:44)
        */
    @Override // android.os.Parcelable.Creator
    public final java.lang.Object createFromParcel(android.os.Parcel r43) {
        /*
            Method dump skipped, instructions count: 2412
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: W2.F.createFromParcel(android.os.Parcel):java.lang.Object");
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i6) {
        switch (this.f4828a) {
            case 0:
                return new r[i6];
            case 1:
                return new C0039b[i6];
            case 2:
                return new C0040c[i6];
            case 3:
                return new U[i6];
            case 4:
                return new Z[i6];
            case 5:
                return new c0[i6];
            case u0.j.STRING_SET_FIELD_NUMBER /* 6 */:
                return new C0125l[i6];
            case u0.j.DOUBLE_FIELD_NUMBER /* 7 */:
                return new I[i6];
            case 8:
                return new K[i6];
            case 9:
                return new L2.j[i6];
            case 10:
                return new L2.k[i6];
            case 11:
                return new L2.l[i6];
            case 12:
                return new L2.i[i6];
            case 13:
                return new L2.s[i6];
            case 14:
                return new O3.w[i6];
            case 15:
                return new ParcelImpl[i6];
            case RecognitionOptions.DATA_MATRIX /* 16 */:
                return new T2.a[i6];
            case 17:
                return new LocationAvailability[i6];
            case 18:
                return new LocationRequest[i6];
            case 19:
                return new LocationResult[i6];
            case 20:
                return new T2.c[i6];
            case 21:
                return new T2.e[i6];
            case 22:
                return new T2.f[i6];
            case 23:
                return new T2.h[i6];
            case 24:
                return new GoogleMapOptions[i6];
            case 25:
                return new CameraPosition[i6];
            case 26:
                return new w[i6];
            case 27:
                return new x[i6];
            case 28:
                return new y[i6];
            default:
                return new A[i6];
        }
    }
}
