package p227o5;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.huawei.hms.adapter.internal.CommonCode;
import com.huawei.hms.api.ConnectionResult;
import com.huawei.hms.framework.network.grs.GrsBaseInfo;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import io.flutter.Build;
import java.util.Arrays;
import p275r5.C3246o;
import p291s5.a;
import p291s5.c;

/* JADX INFO: renamed from: o5.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.9.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C3125b extends a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f33887a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f33888b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final PendingIntent f33889c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f33890d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Integer f33891e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public static final C3125b f33886f = new C3125b(0);

    @NonNull
    public static final Parcelable.Creator<C3125b> CREATOR = new m();

    public C3125b(int i10) {
        this(i10, null, null);
    }

    public C3125b(int i10, int i11, PendingIntent pendingIntent, String str, Integer num) {
        this.f33887a = i10;
        this.f33888b = i11;
        this.f33889c = pendingIntent;
        this.f33890d = str;
        this.f33891e = num;
    }

    public C3125b(int i10, PendingIntent pendingIntent) {
        this(i10, pendingIntent, null);
    }

    public C3125b(int i10, PendingIntent pendingIntent, String str) {
        this(1, i10, pendingIntent, str, null);
    }

    public C3125b(int i10, PendingIntent pendingIntent, String str, Integer num) {
        this(1, i10, pendingIntent, str, num);
    }

    @NonNull
    public static String x(int i10) {
        if (i10 == 99) {
            return "UNFINISHED";
        }
        if (i10 == 1500) {
            return "DRIVE_EXTERNAL_STORAGE_REQUIRED";
        }
        switch (i10) {
            case -1:
                return GrsBaseInfo.CountryCodeSource.UNKNOWN;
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
                switch (i10) {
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
                    case 18:
                        return "SERVICE_UPDATING";
                    case ConnectionResult.SERVICE_MISSING_PERMISSION /* 19 */:
                        return "SERVICE_MISSING_PERMISSION";
                    case 20:
                        return "RESTRICTED_PROFILE";
                    case 21:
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
                        StringBuilder sb2 = new StringBuilder(String.valueOf(i10).length() + 20);
                        sb2.append("UNKNOWN_ERROR_CODE(");
                        sb2.append(i10);
                        sb2.append(")");
                        return sb2.toString();
                }
        }
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C3125b)) {
            return false;
        }
        C3125b c3125b = (C3125b) obj;
        return this.f33888b == c3125b.f33888b && C3246o.a(this.f33889c, c3125b.f33889c) && C3246o.a(this.f33890d, c3125b.f33890d) && C3246o.a(this.f33891e, c3125b.f33891e);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f33888b), this.f33889c, this.f33890d, this.f33891e});
    }

    public final boolean t() {
        return (this.f33888b == 0 || this.f33889c == null) ? false : true;
    }

    @NonNull
    public final String toString() {
        C3246o.a aVarB = C3246o.b(this);
        aVarB.a(x(this.f33888b), HiAnalyticsConstant.HaKey.BI_KEY_RESULT);
        aVarB.a(this.f33889c, CommonCode.MapKey.HAS_RESOLUTION);
        aVarB.a(this.f33890d, "message");
        aVarB.a(this.f33891e, "clientMethodKey");
        return aVarB.toString();
    }

    public final boolean v() {
        return this.f33888b == 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i10) {
        int iP = c.p(20293, parcel);
        c.o(parcel, 1, 4);
        parcel.writeInt(this.f33887a);
        c.o(parcel, 2, 4);
        parcel.writeInt(this.f33888b);
        c.i(parcel, 3, this.f33889c, i10);
        c.j(parcel, 4, this.f33890d);
        Integer num = this.f33891e;
        if (num != null) {
            c.o(parcel, 5, 4);
            parcel.writeInt(num.intValue());
        }
        c.q(iP, parcel);
    }
}
