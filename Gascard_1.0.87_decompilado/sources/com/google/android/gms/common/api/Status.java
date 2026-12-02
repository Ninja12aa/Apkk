package com.google.android.gms.common.api;

import O2.AbstractC0332r8;
import android.app.Activity;
import android.app.ActivityOptions;
import android.app.PendingIntent;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.libraries.barhopper.RecognitionOptions;
import io.sentry.util.q;
import java.util.Arrays;
import n2.C1483f;
import s2.b;
import t2.InterfaceC1718n;
import u0.j;
import v2.v;
import w2.AbstractC1868a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class Status extends AbstractC1868a implements InterfaceC1718n, ReflectedParcelable {

    /* renamed from: H, reason: collision with root package name */
    public final int f6536H;

    /* renamed from: L, reason: collision with root package name */
    public final String f6537L;

    /* renamed from: M, reason: collision with root package name */
    public final PendingIntent f6538M;

    /* renamed from: Q, reason: collision with root package name */
    public final b f6539Q;

    /* renamed from: X, reason: collision with root package name */
    public static final Status f6531X = new Status(0, null, null, null);

    /* renamed from: Y, reason: collision with root package name */
    public static final Status f6532Y = new Status(14, null, null, null);

    /* renamed from: Z, reason: collision with root package name */
    public static final Status f6533Z = new Status(8, null, null, null);

    /* renamed from: a0, reason: collision with root package name */
    public static final Status f6534a0 = new Status(15, null, null, null);

    /* renamed from: b0, reason: collision with root package name */
    public static final Status f6535b0 = new Status(16, null, null, null);
    public static final Parcelable.Creator<Status> CREATOR = new C1483f(14);

    public Status(int i6, String str, PendingIntent pendingIntent, b bVar) {
        this.f6536H = i6;
        this.f6537L = str;
        this.f6538M = pendingIntent;
        this.f6539Q = bVar;
    }

    public final boolean b() {
        if (this.f6536H <= 0) {
            return true;
        }
        return false;
    }

    public final void c(Activity activity, int i6) {
        Bundle bundle;
        PendingIntent pendingIntent = this.f6538M;
        if (pendingIntent != null) {
            if (Build.VERSION.SDK_INT >= 34) {
                bundle = ActivityOptions.makeBasic().setPendingIntentBackgroundActivityStartMode(1).toBundle();
            } else {
                bundle = null;
            }
            Bundle bundle2 = bundle;
            v.g(pendingIntent);
            activity.startIntentSenderForResult(pendingIntent.getIntentSender(), i6, null, 0, 0, 0, bundle2);
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof Status)) {
            return false;
        }
        Status status = (Status) obj;
        if (this.f6536H != status.f6536H || !v.k(this.f6537L, status.f6537L) || !v.k(this.f6538M, status.f6538M) || !v.k(this.f6539Q, status.f6539Q)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f6536H), this.f6537L, this.f6538M, this.f6539Q});
    }

    public final String toString() {
        q qVar = new q(this);
        String str = this.f6537L;
        if (str == null) {
            int i6 = this.f6536H;
            switch (i6) {
                case -1:
                    str = "SUCCESS_CACHE";
                    break;
                case 0:
                    str = "SUCCESS";
                    break;
                case 1:
                case 9:
                case 11:
                case 12:
                default:
                    StringBuilder sb = new StringBuilder(String.valueOf(i6).length() + 21);
                    sb.append("unknown status code: ");
                    sb.append(i6);
                    str = sb.toString();
                    break;
                case 2:
                    str = "SERVICE_VERSION_UPDATE_REQUIRED";
                    break;
                case 3:
                    str = "SERVICE_DISABLED";
                    break;
                case 4:
                    str = "SIGN_IN_REQUIRED";
                    break;
                case 5:
                    str = "INVALID_ACCOUNT";
                    break;
                case j.STRING_SET_FIELD_NUMBER /* 6 */:
                    str = "RESOLUTION_REQUIRED";
                    break;
                case j.DOUBLE_FIELD_NUMBER /* 7 */:
                    str = "NETWORK_ERROR";
                    break;
                case 8:
                    str = "INTERNAL_ERROR";
                    break;
                case 10:
                    str = "DEVELOPER_ERROR";
                    break;
                case 13:
                    str = "ERROR";
                    break;
                case 14:
                    str = "INTERRUPTED";
                    break;
                case 15:
                    str = "TIMEOUT";
                    break;
                case RecognitionOptions.DATA_MATRIX /* 16 */:
                    str = "CANCELED";
                    break;
                case 17:
                    str = "API_NOT_CONNECTED";
                    break;
                case 18:
                    str = "DEAD_CLIENT";
                    break;
                case 19:
                    str = "REMOTE_EXCEPTION";
                    break;
                case 20:
                    str = "CONNECTION_SUSPENDED_DURING_CALL";
                    break;
                case 21:
                    str = "RECONNECTION_TIMED_OUT_DURING_UPDATE";
                    break;
                case 22:
                    str = "RECONNECTION_TIMED_OUT";
                    break;
            }
        }
        qVar.n("statusCode", str);
        qVar.n("resolution", this.f6538M);
        return qVar.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int l4 = AbstractC0332r8.l(parcel, 20293);
        AbstractC0332r8.k(parcel, 1, 4);
        parcel.writeInt(this.f6536H);
        AbstractC0332r8.g(parcel, 2, this.f6537L);
        AbstractC0332r8.f(parcel, 3, this.f6538M, i6);
        AbstractC0332r8.f(parcel, 4, this.f6539Q, i6);
        AbstractC0332r8.m(parcel, l4);
    }

    @Override // t2.InterfaceC1718n
    public final Status a() {
        return this;
    }
}
