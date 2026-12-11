package com.google.android.gms.common.api;

import B.AbstractC0020i;
import B.C0009c0;
import C2.b;
import F2.C;
import G2.a;
import X2.AbstractC0359z;
import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import e3.H;
import io.flutter.Build;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class Status extends a implements ReflectedParcelable {
    public static final Parcelable.Creator<Status> CREATOR = new H(5);

    /* renamed from: S, reason: collision with root package name */
    public final int f6718S;

    /* renamed from: T, reason: collision with root package name */
    public final String f6719T;

    /* renamed from: U, reason: collision with root package name */
    public final PendingIntent f6720U;

    /* renamed from: V, reason: collision with root package name */
    public final b f6721V;

    public Status(int i5, String str, PendingIntent pendingIntent, b bVar) {
        this.f6718S = i5;
        this.f6719T = str;
        this.f6720U = pendingIntent;
        this.f6721V = bVar;
    }

    public final String a() {
        String str = this.f6719T;
        if (str != null) {
            return str;
        }
        int i5 = this.f6718S;
        switch (i5) {
            case -1:
                return "SUCCESS_CACHE";
            case 0:
                return "SUCCESS";
            case 1:
            case 9:
            case 11:
            case 12:
            default:
                return AbstractC0020i.l(new StringBuilder(String.valueOf(i5).length() + 21), "unknown status code: ", i5);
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
            case 10:
                return "DEVELOPER_ERROR";
            case 13:
                return "ERROR";
            case 14:
                return "INTERRUPTED";
            case 15:
                return "TIMEOUT";
            case 16:
                return "CANCELED";
            case 17:
                return "API_NOT_CONNECTED";
            case IWLAN_VALUE:
                return "DEAD_CLIENT";
            case LTE_CA_VALUE:
                return "REMOTE_EXCEPTION";
            case 20:
                return "CONNECTION_SUSPENDED_DURING_CALL";
            case Build.API_LEVELS.API_21 /* 21 */:
                return "RECONNECTION_TIMED_OUT_DURING_UPDATE";
            case Build.API_LEVELS.API_22 /* 22 */:
                return "RECONNECTION_TIMED_OUT";
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof Status)) {
            return false;
        }
        Status status = (Status) obj;
        return this.f6718S == status.f6718S && C.l(this.f6719T, status.f6719T) && C.l(this.f6720U, status.f6720U) && C.l(this.f6721V, status.f6721V);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f6718S), this.f6719T, this.f6720U, this.f6721V});
    }

    public final String toString() {
        C0009c0 c0009c0 = new C0009c0(this);
        c0009c0.l(a(), "statusCode");
        c0009c0.l(this.f6720U, "resolution");
        return c0009c0.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int l6 = AbstractC0359z.l(parcel, 20293);
        AbstractC0359z.k(parcel, 1, 4);
        parcel.writeInt(this.f6718S);
        AbstractC0359z.h(parcel, 2, this.f6719T);
        AbstractC0359z.g(parcel, 3, this.f6720U, i5);
        AbstractC0359z.g(parcel, 4, this.f6721V, i5);
        AbstractC0359z.m(parcel, l6);
    }
}
