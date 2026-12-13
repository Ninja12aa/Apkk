package Y4;

import android.os.Parcel;
import android.os.Parcelable;
import v3.InterfaceC1391b;
import x.C1427e;

/* loaded from: classes.dex */
public final class V implements InterfaceC1391b {
    public static final Parcelable.Creator<V> CREATOR = new C0325c(6);

    /* renamed from: a, reason: collision with root package name */
    public final String f7936a;

    /* renamed from: b, reason: collision with root package name */
    public final String f7937b;

    /* renamed from: c, reason: collision with root package name */
    public final C1427e f7938c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f7939d;

    public V(boolean z8) {
        this.f7939d = z8;
        this.f7937b = null;
        this.f7936a = null;
        this.f7938c = null;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        int R8 = p8.a.R(20293, parcel);
        p8.a.L(parcel, 1, this.f7936a, false);
        p8.a.L(parcel, 2, this.f7937b, false);
        p8.a.Q(parcel, 3, 4);
        parcel.writeInt(this.f7939d ? 1 : 0);
        p8.a.S(R8, parcel);
    }

    public V(String str, String str2, boolean z8) {
        com.google.android.gms.common.internal.D.d(str);
        com.google.android.gms.common.internal.D.d(str2);
        this.f7936a = str;
        this.f7937b = str2;
        this.f7938c = AbstractC0344w.d(str2);
        this.f7939d = z8;
    }
}
