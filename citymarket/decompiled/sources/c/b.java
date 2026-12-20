package c;

import android.os.Bundle;
import android.os.Handler;
import android.os.Parcel;
import android.os.Parcelable;
import c.a;

/* loaded from: classes.dex */
public class b implements Parcelable {
    public static final Parcelable.Creator<b> CREATOR = new a();

    /* renamed from: a, reason: collision with root package name */
    final boolean f5681a = false;

    /* renamed from: b, reason: collision with root package name */
    final Handler f5682b = null;

    /* renamed from: c, reason: collision with root package name */
    c.a f5683c;

    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public b createFromParcel(Parcel parcel) {
            return new b(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public b[] newArray(int i10) {
            return new b[i10];
        }
    }

    /* renamed from: c.b$b, reason: collision with other inner class name */
    class BinderC0101b extends a.AbstractBinderC0099a {
        BinderC0101b() {
        }

        @Override // c.a
        public void o(int i10, Bundle bundle) {
            b bVar = b.this;
            Handler handler = bVar.f5682b;
            if (handler != null) {
                handler.post(bVar.new c(i10, bundle));
            } else {
                bVar.a(i10, bundle);
            }
        }
    }

    class c implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final int f5685a;

        /* renamed from: b, reason: collision with root package name */
        final Bundle f5686b;

        c(int i10, Bundle bundle) {
            this.f5685a = i10;
            this.f5686b = bundle;
        }

        @Override // java.lang.Runnable
        public void run() {
            b.this.a(this.f5685a, this.f5686b);
        }
    }

    b(Parcel parcel) {
        this.f5683c = a.AbstractBinderC0099a.p(parcel.readStrongBinder());
    }

    protected void a(int i10, Bundle bundle) {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        synchronized (this) {
            try {
                if (this.f5683c == null) {
                    this.f5683c = new BinderC0101b();
                }
                parcel.writeStrongBinder(this.f5683c.asBinder());
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
