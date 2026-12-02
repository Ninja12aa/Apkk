package t1;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ConnectionTelemetryConfiguration;
import com.google.android.gms.common.internal.RootTelemetryConfiguration;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class b0 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int M = u1.a.M(parcel);
        RootTelemetryConfiguration rootTelemetryConfiguration = null;
        int[] iArr = null;
        int[] iArr2 = null;
        boolean z6 = false;
        boolean z7 = false;
        int i6 = 0;
        while (parcel.dataPosition() < M) {
            int C = u1.a.C(parcel);
            switch (u1.a.u(C)) {
                case 1:
                    rootTelemetryConfiguration = (RootTelemetryConfiguration) u1.a.n(parcel, C, RootTelemetryConfiguration.CREATOR);
                    break;
                case 2:
                    z6 = u1.a.v(parcel, C);
                    break;
                case 3:
                    z7 = u1.a.v(parcel, C);
                    break;
                case 4:
                    iArr = u1.a.j(parcel, C);
                    break;
                case 5:
                    i6 = u1.a.E(parcel, C);
                    break;
                case 6:
                    iArr2 = u1.a.j(parcel, C);
                    break;
                default:
                    u1.a.L(parcel, C);
                    break;
            }
        }
        u1.a.t(parcel, M);
        return new ConnectionTelemetryConfiguration(rootTelemetryConfiguration, z6, z7, iArr, i6, iArr2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i6) {
        return new ConnectionTelemetryConfiguration[i6];
    }
}
