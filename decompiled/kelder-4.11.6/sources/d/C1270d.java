package d;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import b3.j;

/* renamed from: d.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C1270d implements Parcelable {
    public static final Parcelable.Creator<C1270d> CREATOR = new j(4);

    /* renamed from: S, reason: collision with root package name */
    public InterfaceC1268b f8441S;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        synchronized (this) {
            try {
                if (this.f8441S == null) {
                    this.f8441S = new BinderC1269c(this);
                }
                parcel.writeStrongBinder(this.f8441S.asBinder());
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void a(int i5, Bundle bundle) {
    }
}
