package U2;

import a1.C0613l;
import a1.I;
import a1.J;
import android.os.Parcelable;
import android.support.v4.media.MediaBrowserCompat$MediaItem;
import android.support.v4.media.MediaDescriptionCompat;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.RatingCompat;
import androidx.fragment.app.C0645b;
import androidx.fragment.app.C0647c;
import androidx.fragment.app.C0654f0;
import androidx.fragment.app.l0;
import androidx.fragment.app.o0;
import com.google.android.gms.location.LocationAvailability;
import com.google.android.gms.location.LocationRequest;
import com.google.android.gms.location.LocationResult;
import io.flutter.Build;

/* loaded from: classes.dex */
public final class x implements Parcelable.Creator {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3191a;

    public /* synthetic */ x(int i5) {
        this.f3191a = i5;
    }

    /* JADX WARN: Removed duplicated region for block: B:216:0x02e8  */
    @Override // android.os.Parcelable.Creator
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object createFromParcel(final android.os.Parcel r42) {
        /*
            Method dump skipped, instructions count: 1422
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: U2.x.createFromParcel(android.os.Parcel):java.lang.Object");
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i5) {
        switch (this.f3191a) {
            case 0:
                return new m[i5];
            case 1:
                return new z[i5];
            case 2:
                return new V1.a[i5];
            case 3:
                return new V1.f[i5];
            case 4:
                return new V1.i[i5];
            case 5:
                return new V1.k[i5];
            case 6:
                return new V1.l[i5];
            case 7:
                return new V1.m[i5];
            case 8:
                return new V1.p[i5];
            case 9:
                return new V1.n[i5];
            case 10:
                return new V1.o[i5];
            case 11:
                return new V1.x[i5];
            case 12:
                return new C0613l[i5];
            case 13:
                return new I[i5];
            case 14:
                return new J[i5];
            case 15:
                return new MediaBrowserCompat$MediaItem[i5];
            case 16:
                return new MediaDescriptionCompat[i5];
            case 17:
                return new MediaMetadataCompat[i5];
            case IWLAN_VALUE:
                return new RatingCompat[i5];
            case LTE_CA_VALUE:
                return new C0645b[i5];
            case 20:
                return new C0647c[i5];
            case Build.API_LEVELS.API_21 /* 21 */:
                return new C0654f0[i5];
            case Build.API_LEVELS.API_22 /* 22 */:
                return new l0[i5];
            case Build.API_LEVELS.API_23 /* 23 */:
                return new o0[i5];
            case 24:
                return new b3.b[i5];
            case 25:
                return new LocationAvailability[i5];
            case Build.API_LEVELS.API_26 /* 26 */:
                return new LocationRequest[i5];
            case Build.API_LEVELS.API_27 /* 27 */:
                return new LocationResult[i5];
            case Build.API_LEVELS.API_28 /* 28 */:
                return new b3.f[i5];
            default:
                return new b3.h[i5];
        }
    }
}
