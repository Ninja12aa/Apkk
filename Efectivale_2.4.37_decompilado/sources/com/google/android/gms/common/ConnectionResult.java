package com.google.android.gms.common;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.onesignal.OneSignalDbContract;
import t1.d;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@SafeParcelable.Class
/* loaded from: classes.dex */
public final class ConnectionResult extends AbstractSafeParcelable {

    /* renamed from: b, reason: collision with root package name */
    final int f7022b;

    /* renamed from: e, reason: collision with root package name */
    private final int f7023e;

    /* renamed from: f, reason: collision with root package name */
    private final PendingIntent f7024f;

    /* renamed from: g, reason: collision with root package name */
    private final String f7025g;

    /* renamed from: h, reason: collision with root package name */
    public static final ConnectionResult f7021h = new ConnectionResult(0);

    @NonNull
    public static final Parcelable.Creator<ConnectionResult> CREATOR = new g();

    /* JADX INFO: Access modifiers changed from: package-private */
    public ConnectionResult(int i6, int i7, PendingIntent pendingIntent, String str) {
        this.f7022b = i6;
        this.f7023e = i7;
        this.f7024f = pendingIntent;
        this.f7025g = str;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static String y0(int i6) {
        if (i6 != 99) {
            if (i6 != 1500) {
                switch (i6) {
                    case androidx.viewpager.widget.a.POSITION_UNCHANGED /* -1 */:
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
                        switch (i6) {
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
                            default:
                                return "UNKNOWN_ERROR_CODE(" + i6 + ")";
                        }
                }
            }
            return "DRIVE_EXTERNAL_STORAGE_REQUIRED";
        }
        return "UNFINISHED";
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ConnectionResult)) {
            return false;
        }
        ConnectionResult connectionResult = (ConnectionResult) obj;
        if (this.f7023e == connectionResult.f7023e && t1.d.a(this.f7024f, connectionResult.f7024f) && t1.d.a(this.f7025g, connectionResult.f7025g)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return t1.d.b(Integer.valueOf(this.f7023e), this.f7024f, this.f7025g);
    }

    public int t0() {
        return this.f7023e;
    }

    public String toString() {
        d.a c7 = t1.d.c(this);
        c7.a("statusCode", y0(this.f7023e));
        c7.a("resolution", this.f7024f);
        c7.a(OneSignalDbContract.NotificationTable.COLUMN_NAME_MESSAGE, this.f7025g);
        return c7.toString();
    }

    public String u0() {
        return this.f7025g;
    }

    public PendingIntent v0() {
        return this.f7024f;
    }

    public boolean w0() {
        if (this.f7023e != 0 && this.f7024f != null) {
            return true;
        }
        return false;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i6) {
        int i7 = this.f7022b;
        int a7 = u1.b.a(parcel);
        u1.b.m(parcel, 1, i7);
        u1.b.m(parcel, 2, t0());
        u1.b.t(parcel, 3, v0(), i6, false);
        u1.b.v(parcel, 4, u0(), false);
        u1.b.b(parcel, a7);
    }

    public boolean x0() {
        if (this.f7023e == 0) {
            return true;
        }
        return false;
    }

    public ConnectionResult(int i6) {
        this(i6, null, null);
    }

    public ConnectionResult(int i6, PendingIntent pendingIntent) {
        this(i6, pendingIntent, null);
    }

    public ConnectionResult(int i6, PendingIntent pendingIntent, String str) {
        this(1, i6, pendingIntent, str);
    }
}
