package d;

import X2.u;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: d.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C0901d implements Parcelable {
    public static final Parcelable.Creator<C0901d> CREATOR = new u(27);

    /* renamed from: H, reason: collision with root package name */
    public InterfaceC0899b f7113H;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        synchronized (this) {
            try {
                if (this.f7113H == null) {
                    this.f7113H = new BinderC0900c(this);
                }
                parcel.writeStrongBinder(this.f7113H.asBinder());
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void a(int i6, Bundle bundle) {
    }
}
