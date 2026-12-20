package S5;

import android.os.Parcel;
import android.os.Parcelable;
import com.appsflyer.attribution.RequestError;
import com.huawei.hms.api.ConnectionResult;
import io.flutter.Build;
import java.util.ArrayList;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class F6 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iX = p291s5.b.x(parcel);
        long jT = 0;
        long jT2 = 0;
        long jT3 = 0;
        long jT4 = 0;
        long jT5 = 0;
        long jT6 = 0;
        long jT7 = 0;
        long jT8 = 0;
        long jT9 = 0;
        long jT10 = 0;
        boolean zM = false;
        int iS = 0;
        boolean zM2 = false;
        boolean zM3 = false;
        int iS2 = 0;
        int iS3 = 0;
        boolean zM4 = false;
        String strG = "";
        String strG2 = strG;
        String strG3 = strG2;
        String strG4 = strG3;
        String strG5 = null;
        String strG6 = null;
        String strG7 = null;
        String strG8 = null;
        String strG9 = null;
        String strG10 = null;
        Boolean boolValueOf = null;
        ArrayList<String> arrayListI = null;
        String strG11 = null;
        String strG12 = null;
        int iS4 = 100;
        boolean zM5 = true;
        boolean zM6 = true;
        long jT11 = -2147483648L;
        while (parcel.dataPosition() < iX) {
            int i10 = parcel.readInt();
            switch ((char) i10) {
                case 2:
                    strG5 = p291s5.b.g(parcel, i10);
                    break;
                case 3:
                    strG6 = p291s5.b.g(parcel, i10);
                    break;
                case 4:
                    strG7 = p291s5.b.g(parcel, i10);
                    break;
                case 5:
                    strG8 = p291s5.b.g(parcel, i10);
                    break;
                case 6:
                    jT = p291s5.b.t(parcel, i10);
                    break;
                case 7:
                    jT2 = p291s5.b.t(parcel, i10);
                    break;
                case '\b':
                    strG9 = p291s5.b.g(parcel, i10);
                    break;
                case '\t':
                    zM5 = p291s5.b.m(parcel, i10);
                    break;
                case '\n':
                    zM = p291s5.b.m(parcel, i10);
                    break;
                case 11:
                    jT11 = p291s5.b.t(parcel, i10);
                    break;
                case '\f':
                    strG10 = p291s5.b.g(parcel, i10);
                    break;
                case '\r':
                case 17:
                case ConnectionResult.SERVICE_MISSING_PERMISSION /* 19 */:
                case 20:
                case 24:
                case Build.API_LEVELS.API_33 /* 33 */:
                default:
                    p291s5.b.w(parcel, i10);
                    break;
                case 14:
                    jT3 = p291s5.b.t(parcel, i10);
                    break;
                case 15:
                    iS = p291s5.b.s(parcel, i10);
                    break;
                case 16:
                    zM6 = p291s5.b.m(parcel, i10);
                    break;
                case 18:
                    zM2 = p291s5.b.m(parcel, i10);
                    break;
                case 21:
                    int iV = p291s5.b.v(parcel, i10);
                    if (iV != 0) {
                        p291s5.b.z(parcel, iV, 4);
                        boolValueOf = Boolean.valueOf(parcel.readInt() != 0);
                    } else {
                        boolValueOf = null;
                    }
                    break;
                case Build.API_LEVELS.API_22 /* 22 */:
                    jT4 = p291s5.b.t(parcel, i10);
                    break;
                case Build.API_LEVELS.API_23 /* 23 */:
                    arrayListI = p291s5.b.i(parcel, i10);
                    break;
                case 25:
                    strG = p291s5.b.g(parcel, i10);
                    break;
                case 26:
                    strG2 = p291s5.b.g(parcel, i10);
                    break;
                case 27:
                    strG11 = p291s5.b.g(parcel, i10);
                    break;
                case 28:
                    zM3 = p291s5.b.m(parcel, i10);
                    break;
                case 29:
                    jT5 = p291s5.b.t(parcel, i10);
                    break;
                case 30:
                    iS4 = p291s5.b.s(parcel, i10);
                    break;
                case 31:
                    strG3 = p291s5.b.g(parcel, i10);
                    break;
                case ' ':
                    iS2 = p291s5.b.s(parcel, i10);
                    break;
                case Build.API_LEVELS.API_34 /* 34 */:
                    jT6 = p291s5.b.t(parcel, i10);
                    break;
                case '#':
                    strG12 = p291s5.b.g(parcel, i10);
                    break;
                case Build.API_LEVELS.API_36 /* 36 */:
                    strG4 = p291s5.b.g(parcel, i10);
                    break;
                case '%':
                    jT7 = p291s5.b.t(parcel, i10);
                    break;
                case '&':
                    iS3 = p291s5.b.s(parcel, i10);
                    break;
                case '\'':
                    jT8 = p291s5.b.t(parcel, i10);
                    break;
                case RequestError.NETWORK_FAILURE /* 40 */:
                    jT9 = p291s5.b.t(parcel, i10);
                    break;
                case RequestError.NO_DEV_KEY /* 41 */:
                    zM4 = p291s5.b.m(parcel, i10);
                    break;
                case '*':
                    jT10 = p291s5.b.t(parcel, i10);
                    break;
            }
        }
        p291s5.b.l(parcel, iX);
        return new E6(strG5, strG6, strG7, strG8, jT, jT2, strG9, zM5, zM, jT11, strG10, jT3, iS, zM6, zM2, boolValueOf, jT4, arrayListI, strG, strG2, strG11, zM3, jT5, iS4, strG3, iS2, jT6, strG12, strG4, jT7, iS3, jT8, jT9, zM4, jT10);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new E6[i10];
    }
}
