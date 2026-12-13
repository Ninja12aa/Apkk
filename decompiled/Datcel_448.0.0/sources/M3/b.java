package M3;

import J3.Y;
import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.s;
import v3.AbstractC1390a;

/* loaded from: classes.dex */
public final class b extends AbstractC1390a implements s {
    public static final Parcelable.Creator<b> CREATOR = new Y(20);

    /* renamed from: a, reason: collision with root package name */
    public final int f4371a;

    /* renamed from: b, reason: collision with root package name */
    public final int f4372b;

    /* renamed from: c, reason: collision with root package name */
    public final Intent f4373c;

    public b(int i9, int i10, Intent intent) {
        this.f4371a = i9;
        this.f4372b = i10;
        this.f4373c = intent;
    }

    @Override // com.google.android.gms.common.api.s
    public final Status getStatus() {
        return this.f4372b == 0 ? Status.f9974e : Status.f9978v;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        int R8 = p8.a.R(20293, parcel);
        p8.a.Q(parcel, 1, 4);
        parcel.writeInt(this.f4371a);
        p8.a.Q(parcel, 2, 4);
        parcel.writeInt(this.f4372b);
        p8.a.K(parcel, 3, this.f4373c, i9, false);
        p8.a.S(R8, parcel);
    }
}
