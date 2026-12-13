package e;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.material.datepicker.n;

/* renamed from: e.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C0663d implements Parcelable {
    public static final Parcelable.Creator<C0663d> CREATOR = new n(1);

    /* renamed from: a, reason: collision with root package name */
    public InterfaceC0661b f11503a;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        synchronized (this) {
            try {
                if (this.f11503a == null) {
                    this.f11503a = new BinderC0662c(this);
                }
                parcel.writeStrongBinder(this.f11503a.asBinder());
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void a(int i9, Bundle bundle) {
    }
}
