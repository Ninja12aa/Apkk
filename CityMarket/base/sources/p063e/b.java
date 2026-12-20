package p063e;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;

/* JADX INFO: compiled from: ResultReceiver.java */
/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"BanParcelableUsage"})
public class b implements Parcelable {
    public static final Parcelable.Creator<b> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Handler f26615a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public p063e.a f26616b;

    /* JADX INFO: compiled from: ResultReceiver.java */
    public class a implements Parcelable.Creator<b> {
        @Override // android.os.Parcelable.Creator
        public final b createFromParcel(Parcel parcel) {
            return new b(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final b[] newArray(int i10) {
            return new b[i10];
        }
    }

    /* JADX INFO: renamed from: e.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ResultReceiver.java */
    public class BinderC0317b extends p063e.a.AbstractBinderC0315a {
        public BinderC0317b() {
        }
    }

    /* JADX INFO: compiled from: ResultReceiver.java */
    public class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f26618a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Bundle f26619b;

        public c(int i10, Bundle bundle) {
            this.f26618a = i10;
            this.f26619b = bundle;
        }

        @Override // java.lang.Runnable
        public final void run() {
            b.this.a(this.f26618a, this.f26619b);
        }
    }

    public b(Handler handler) {
        this.f26615a = handler;
    }

    public b(Parcel parcel) {
        p063e.a c0316a = null;
        this.f26615a = null;
        IBinder strongBinder = parcel.readStrongBinder();
        int i10 = p063e.a.AbstractBinderC0315a.f26613e;
        if (strongBinder != null) {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface(p063e.a.f26612d);
            c0316a = (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof p063e.a)) ? new p063e.a.AbstractBinderC0315a.C0316a(strongBinder) : (p063e.a) iInterfaceQueryLocalInterface;
        }
        this.f26616b = c0316a;
    }

    public void a(int i10, Bundle bundle) {
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i10) {
        synchronized (this) {
            try {
                if (this.f26616b == null) {
                    this.f26616b = new BinderC0317b();
                }
                parcel.writeStrongBinder(this.f26616b.asBinder());
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
