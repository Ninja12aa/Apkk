package com.google.android.gms.location;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import java.lang.reflect.Array;
import java.util.List;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@SafeParcelable.Class
@SafeParcelable.Reserved
/* loaded from: classes.dex */
public class ActivityRecognitionResult extends AbstractSafeParcelable implements ReflectedParcelable {

    @NonNull
    public static final Parcelable.Creator<ActivityRecognitionResult> CREATOR = new m2.j();

    /* renamed from: b, reason: collision with root package name */
    List f7702b;

    /* renamed from: e, reason: collision with root package name */
    long f7703e;

    /* renamed from: f, reason: collision with root package name */
    long f7704f;

    /* renamed from: g, reason: collision with root package name */
    int f7705g;

    /* renamed from: h, reason: collision with root package name */
    Bundle f7706h;

    public ActivityRecognitionResult(List list, long j6, long j7, int i6, Bundle bundle) {
        boolean z6;
        if (list != null && list.size() > 0) {
            z6 = true;
        } else {
            z6 = false;
        }
        t1.e.b(z6, "Must have at least 1 detected activity");
        t1.e.b(j6 > 0 && j7 > 0, "Must set times");
        this.f7702b = list;
        this.f7703e = j6;
        this.f7704f = j7;
        this.f7705g = i6;
        this.f7706h = bundle;
    }

    private static boolean t0(Bundle bundle, Bundle bundle2) {
        int length;
        if (bundle == null) {
            if (bundle2 == null) {
                return true;
            }
            return false;
        }
        if (bundle2 == null || bundle.size() != bundle2.size()) {
            return false;
        }
        for (String str : bundle.keySet()) {
            if (!bundle2.containsKey(str)) {
                return false;
            }
            Object obj = bundle.get(str);
            Object obj2 = bundle2.get(str);
            if (obj == null) {
                if (obj2 != null) {
                    return false;
                }
            } else if (obj instanceof Bundle) {
                if (!t0(bundle.getBundle(str), bundle2.getBundle(str))) {
                    return false;
                }
            } else {
                if (obj.getClass().isArray()) {
                    if (obj2 != null && obj2.getClass().isArray() && (length = Array.getLength(obj)) == Array.getLength(obj2)) {
                        for (int i6 = 0; i6 < length; i6++) {
                            if (t1.d.a(Array.get(obj, i6), Array.get(obj2, i6))) {
                            }
                        }
                    }
                    return false;
                }
                if (!obj.equals(obj2)) {
                    return false;
                }
            }
        }
        return true;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            ActivityRecognitionResult activityRecognitionResult = (ActivityRecognitionResult) obj;
            if (this.f7703e == activityRecognitionResult.f7703e && this.f7704f == activityRecognitionResult.f7704f && this.f7705g == activityRecognitionResult.f7705g && t1.d.a(this.f7702b, activityRecognitionResult.f7702b) && t0(this.f7706h, activityRecognitionResult.f7706h)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return t1.d.b(Long.valueOf(this.f7703e), Long.valueOf(this.f7704f), Integer.valueOf(this.f7705g), this.f7702b, this.f7706h);
    }

    public String toString() {
        return "ActivityRecognitionResult [probableActivities=" + String.valueOf(this.f7702b) + ", timeMillis=" + this.f7703e + ", elapsedRealtimeMillis=" + this.f7704f + "]";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i6) {
        int a7 = u1.b.a(parcel);
        u1.b.z(parcel, 1, this.f7702b, false);
        u1.b.q(parcel, 2, this.f7703e);
        u1.b.q(parcel, 3, this.f7704f);
        u1.b.m(parcel, 4, this.f7705g);
        u1.b.e(parcel, 5, this.f7706h, false);
        u1.b.b(parcel, a7);
    }
}
