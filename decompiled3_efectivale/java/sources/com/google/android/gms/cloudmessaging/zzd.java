package com.google.android.gms.cloudmessaging;

import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public final class zzd implements Parcelable {
    public static final Parcelable.Creator<zzd> CREATOR = new e();

    /* renamed from: b, reason: collision with root package name */
    Messenger f7019b;

    /* renamed from: e, reason: collision with root package name */
    IMessengerCompat f7020e;

    public zzd(IBinder iBinder) {
        this.f7019b = new Messenger(iBinder);
    }

    public final IBinder a() {
        Messenger messenger = this.f7019b;
        if (messenger != null) {
            return messenger.getBinder();
        }
        return this.f7020e.asBinder();
    }

    public final void d(Message message) {
        Messenger messenger = this.f7019b;
        if (messenger != null) {
            messenger.send(message);
        } else {
            this.f7020e.n(message);
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        try {
            return a().equals(((zzd) obj).a());
        } catch (ClassCastException unused) {
            return false;
        }
    }

    public final int hashCode() {
        return a().hashCode();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        Messenger messenger = this.f7019b;
        if (messenger != null) {
            parcel.writeStrongBinder(messenger.getBinder());
        } else {
            parcel.writeStrongBinder(this.f7020e.asBinder());
        }
    }
}
