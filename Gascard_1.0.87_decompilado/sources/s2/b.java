package s2;

import O2.AbstractC0332r8;
import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.libraries.barhopper.RecognitionOptions;
import java.util.Arrays;
import n2.C1483f;
import v2.v;
import w2.AbstractC1868a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class b extends AbstractC1868a {

    /* renamed from: H, reason: collision with root package name */
    public final int f12764H;

    /* renamed from: L, reason: collision with root package name */
    public final int f12765L;

    /* renamed from: M, reason: collision with root package name */
    public final PendingIntent f12766M;

    /* renamed from: Q, reason: collision with root package name */
    public final String f12767Q;

    /* renamed from: X, reason: collision with root package name */
    public final Integer f12768X;

    /* renamed from: Y, reason: collision with root package name */
    public static final b f12763Y = new b(0, null, null);
    public static final Parcelable.Creator<b> CREATOR = new C1483f(4);

    public b(int i6, int i7, PendingIntent pendingIntent, String str, Integer num) {
        this.f12764H = i6;
        this.f12765L = i7;
        this.f12766M = pendingIntent;
        this.f12767Q = str;
        this.f12768X = num;
    }

    public static String c(int i6) {
        if (i6 != 99) {
            if (i6 != 1500) {
                switch (i6) {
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
                    case u0.j.STRING_SET_FIELD_NUMBER /* 6 */:
                        return "RESOLUTION_REQUIRED";
                    case u0.j.DOUBLE_FIELD_NUMBER /* 7 */:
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
                        switch (i6) {
                            case 13:
                                return "CANCELED";
                            case 14:
                                return "TIMEOUT";
                            case 15:
                                return "INTERRUPTED";
                            case RecognitionOptions.DATA_MATRIX /* 16 */:
                                return "API_UNAVAILABLE";
                            case 17:
                                return "SIGN_IN_FAILED";
                            case 18:
                                return "SERVICE_UPDATING";
                            case 19:
                                return "SERVICE_MISSING_PERMISSION";
                            case 20:
                                return "RESTRICTED_PROFILE";
                            case 21:
                                return "API_VERSION_UPDATE_REQUIRED";
                            case 22:
                                return "RESOLUTION_ACTIVITY_NOT_FOUND";
                            case 23:
                                return "API_DISABLED";
                            case 24:
                                return "API_DISABLED_FOR_CONNECTION";
                            case 25:
                                return "API_INSTALL_REQUIRED";
                            default:
                                StringBuilder sb = new StringBuilder(String.valueOf(i6).length() + 20);
                                sb.append("UNKNOWN_ERROR_CODE(");
                                sb.append(i6);
                                sb.append(")");
                                return sb.toString();
                        }
                }
            }
            return "DRIVE_EXTERNAL_STORAGE_REQUIRED";
        }
        return "UNFINISHED";
    }

    public final boolean b() {
        if (this.f12765L == 0) {
            return true;
        }
        return false;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        if (this.f12765L == bVar.f12765L && v.k(this.f12766M, bVar.f12766M) && v.k(this.f12767Q, bVar.f12767Q) && v.k(this.f12768X, bVar.f12768X)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f12765L), this.f12766M, this.f12767Q, this.f12768X});
    }

    public final String toString() {
        io.sentry.util.q qVar = new io.sentry.util.q(this);
        qVar.n("statusCode", c(this.f12765L));
        qVar.n("resolution", this.f12766M);
        qVar.n("message", this.f12767Q);
        qVar.n("clientMethodKey", this.f12768X);
        return qVar.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int l4 = AbstractC0332r8.l(parcel, 20293);
        AbstractC0332r8.k(parcel, 1, 4);
        parcel.writeInt(this.f12764H);
        AbstractC0332r8.k(parcel, 2, 4);
        parcel.writeInt(this.f12765L);
        AbstractC0332r8.f(parcel, 3, this.f12766M, i6);
        AbstractC0332r8.g(parcel, 4, this.f12767Q);
        Integer num = this.f12768X;
        if (num != null) {
            AbstractC0332r8.k(parcel, 5, 4);
            parcel.writeInt(num.intValue());
        }
        AbstractC0332r8.m(parcel, l4);
    }

    public b(int i6, PendingIntent pendingIntent, String str) {
        this(1, i6, pendingIntent, str, null);
    }
}
