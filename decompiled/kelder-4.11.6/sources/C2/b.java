package C2;

import B.C0009c0;
import F2.C;
import X2.AbstractC0359z;
import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import e3.H;
import io.flutter.Build;
import io.flutter.plugins.firebase.crashlytics.Constants;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class b extends G2.a {

    /* renamed from: S, reason: collision with root package name */
    public final int f806S;

    /* renamed from: T, reason: collision with root package name */
    public final int f807T;

    /* renamed from: U, reason: collision with root package name */
    public final PendingIntent f808U;

    /* renamed from: V, reason: collision with root package name */
    public final String f809V;

    /* renamed from: W, reason: collision with root package name */
    public final Integer f810W;

    /* renamed from: X, reason: collision with root package name */
    public static final b f805X = new b(0, null, null);
    public static final Parcelable.Creator<b> CREATOR = new H(1);

    public b(int i5, int i6, PendingIntent pendingIntent, String str, Integer num) {
        this.f806S = i5;
        this.f807T = i6;
        this.f808U = pendingIntent;
        this.f809V = str;
        this.f810W = num;
    }

    public static String a(int i5) {
        if (i5 == 99) {
            return "UNFINISHED";
        }
        if (i5 == 1500) {
            return "DRIVE_EXTERNAL_STORAGE_REQUIRED";
        }
        switch (i5) {
            case -1:
                return "UNKNOWN";
            case 0:
                return "SUCCESS";
            case 1:
                return "SERVICE_MISSING";
            case 2:
                return "SERVICE_VERSION_UPDATE_REQUIRED";
            case 3:
                return "SERVICE_DISABLED";
            case 4:
                return "SIGN_IN_REQUIRED";
            case 5:
                return "INVALID_ACCOUNT";
            case 6:
                return "RESOLUTION_REQUIRED";
            case 7:
                return "NETWORK_ERROR";
            case 8:
                return "INTERNAL_ERROR";
            case 9:
                return "SERVICE_INVALID";
            case 10:
                return "DEVELOPER_ERROR";
            case 11:
                return "LICENSE_CHECK_FAILED";
            default:
                switch (i5) {
                    case 13:
                        return "CANCELED";
                    case 14:
                        return "TIMEOUT";
                    case 15:
                        return "INTERRUPTED";
                    case 16:
                        return "API_UNAVAILABLE";
                    case 17:
                        return "SIGN_IN_FAILED";
                    case IWLAN_VALUE:
                        return "SERVICE_UPDATING";
                    case LTE_CA_VALUE:
                        return "SERVICE_MISSING_PERMISSION";
                    case 20:
                        return "RESTRICTED_PROFILE";
                    case Build.API_LEVELS.API_21 /* 21 */:
                        return "API_VERSION_UPDATE_REQUIRED";
                    case Build.API_LEVELS.API_22 /* 22 */:
                        return "RESOLUTION_ACTIVITY_NOT_FOUND";
                    case Build.API_LEVELS.API_23 /* 23 */:
                        return "API_DISABLED";
                    case 24:
                        return "API_DISABLED_FOR_CONNECTION";
                    case 25:
                        return "API_INSTALL_REQUIRED";
                    default:
                        StringBuilder sb = new StringBuilder(String.valueOf(i5).length() + 20);
                        sb.append("UNKNOWN_ERROR_CODE(");
                        sb.append(i5);
                        sb.append(")");
                        return sb.toString();
                }
        }
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f807T == bVar.f807T && C.l(this.f808U, bVar.f808U) && C.l(this.f809V, bVar.f809V) && C.l(this.f810W, bVar.f810W);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f807T), this.f808U, this.f809V, this.f810W});
    }

    public final String toString() {
        C0009c0 c0009c0 = new C0009c0(this);
        c0009c0.l(a(this.f807T), "statusCode");
        c0009c0.l(this.f808U, "resolution");
        c0009c0.l(this.f809V, Constants.MESSAGE);
        c0009c0.l(this.f810W, "clientMethodKey");
        return c0009c0.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int l6 = AbstractC0359z.l(parcel, 20293);
        AbstractC0359z.k(parcel, 1, 4);
        parcel.writeInt(this.f806S);
        AbstractC0359z.k(parcel, 2, 4);
        parcel.writeInt(this.f807T);
        AbstractC0359z.g(parcel, 3, this.f808U, i5);
        AbstractC0359z.h(parcel, 4, this.f809V);
        Integer num = this.f810W;
        if (num != null) {
            AbstractC0359z.k(parcel, 5, 4);
            parcel.writeInt(num.intValue());
        }
        AbstractC0359z.m(parcel, l6);
    }

    public b(int i5, PendingIntent pendingIntent, String str) {
        this(1, i5, pendingIntent, str, null);
    }
}
