package m2;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.location.ActivityRecognitionResult;
import com.google.android.gms.location.DetectedActivity;
import java.util.ArrayList;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class j implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int M = u1.a.M(parcel);
        ArrayList arrayList = null;
        Bundle bundle = null;
        long j6 = 0;
        long j7 = 0;
        int i6 = 0;
        while (parcel.dataPosition() < M) {
            int C = u1.a.C(parcel);
            int u6 = u1.a.u(C);
            if (u6 != 1) {
                if (u6 != 2) {
                    if (u6 != 3) {
                        if (u6 != 4) {
                            if (u6 != 5) {
                                u1.a.L(parcel, C);
                            } else {
                                bundle = u1.a.f(parcel, C);
                            }
                        } else {
                            i6 = u1.a.E(parcel, C);
                        }
                    } else {
                        j7 = u1.a.H(parcel, C);
                    }
                } else {
                    j6 = u1.a.H(parcel, C);
                }
            } else {
                arrayList = u1.a.s(parcel, C, DetectedActivity.CREATOR);
            }
        }
        u1.a.t(parcel, M);
        return new ActivityRecognitionResult(arrayList, j6, j7, i6, bundle);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i6) {
        return new ActivityRecognitionResult[i6];
    }
}
