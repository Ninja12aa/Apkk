package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import java.util.Comparator;
import m2.n;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@SafeParcelable.Class
@SafeParcelable.Reserved
/* loaded from: classes.dex */
public class DetectedActivity extends AbstractSafeParcelable {

    /* renamed from: b, reason: collision with root package name */
    int f7729b;

    /* renamed from: e, reason: collision with root package name */
    int f7730e;

    /* renamed from: f, reason: collision with root package name */
    public static final Comparator f7728f = new f();

    @NonNull
    public static final Parcelable.Creator<DetectedActivity> CREATOR = new n();

    public DetectedActivity(int i6, int i7) {
        this.f7729b = i6;
        this.f7730e = i7;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof DetectedActivity) {
            DetectedActivity detectedActivity = (DetectedActivity) obj;
            if (this.f7729b == detectedActivity.f7729b && this.f7730e == detectedActivity.f7730e) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return t1.d.b(Integer.valueOf(this.f7729b), Integer.valueOf(this.f7730e));
    }

    public int t0() {
        return this.f7730e;
    }

    public String toString() {
        String str;
        int u02 = u0();
        if (u02 != 0) {
            if (u02 != 1) {
                if (u02 != 2) {
                    if (u02 != 3) {
                        if (u02 != 4) {
                            if (u02 != 5) {
                                if (u02 != 7) {
                                    if (u02 != 8) {
                                        if (u02 != 16) {
                                            if (u02 != 17) {
                                                str = Integer.toString(u02);
                                            } else {
                                                str = "IN_RAIL_VEHICLE";
                                            }
                                        } else {
                                            str = "IN_ROAD_VEHICLE";
                                        }
                                    } else {
                                        str = "RUNNING";
                                    }
                                } else {
                                    str = "WALKING";
                                }
                            } else {
                                str = "TILTING";
                            }
                        } else {
                            str = "UNKNOWN";
                        }
                    } else {
                        str = "STILL";
                    }
                } else {
                    str = "ON_FOOT";
                }
            } else {
                str = "ON_BICYCLE";
            }
        } else {
            str = "IN_VEHICLE";
        }
        return "DetectedActivity [type=" + str + ", confidence=" + this.f7730e + "]";
    }

    public int u0() {
        int i6 = this.f7729b;
        if (i6 <= 22 && i6 >= 0) {
            return i6;
        }
        return 4;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i6) {
        t1.e.m(parcel);
        int a7 = u1.b.a(parcel);
        u1.b.m(parcel, 1, this.f7729b);
        u1.b.m(parcel, 2, this.f7730e);
        u1.b.b(parcel, a7);
    }
}
