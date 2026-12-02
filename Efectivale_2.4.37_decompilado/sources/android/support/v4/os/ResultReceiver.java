package android.support.v4.os;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.os.Handler;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.v4.os.IResultReceiver;
import androidx.annotation.RestrictTo;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@SuppressLint({"BanParcelableUsage"})
@RestrictTo
/* loaded from: classes.dex */
public class ResultReceiver implements Parcelable {
    public static final Parcelable.Creator<ResultReceiver> CREATOR = new a();

    /* renamed from: b, reason: collision with root package name */
    final boolean f480b = false;

    /* renamed from: e, reason: collision with root package name */
    final Handler f481e = null;

    /* renamed from: f, reason: collision with root package name */
    IResultReceiver f482f;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ResultReceiver createFromParcel(Parcel parcel) {
            return new ResultReceiver(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ResultReceiver[] newArray(int i6) {
            return new ResultReceiver[i6];
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class b extends IResultReceiver.a {
        b() {
        }

        @Override // android.support.v4.os.IResultReceiver
        public void C0(int i6, Bundle bundle) {
            ResultReceiver resultReceiver = ResultReceiver.this;
            Handler handler = resultReceiver.f481e;
            if (handler != null) {
                handler.post(new c(i6, bundle));
            } else {
                resultReceiver.a(i6, bundle);
            }
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class c implements Runnable {

        /* renamed from: b, reason: collision with root package name */
        final int f484b;

        /* renamed from: e, reason: collision with root package name */
        final Bundle f485e;

        c(int i6, Bundle bundle) {
            this.f484b = i6;
            this.f485e = bundle;
        }

        @Override // java.lang.Runnable
        public void run() {
            ResultReceiver.this.a(this.f484b, this.f485e);
        }
    }

    ResultReceiver(Parcel parcel) {
        this.f482f = IResultReceiver.a.O(parcel.readStrongBinder());
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i6) {
        synchronized (this) {
            try {
                if (this.f482f == null) {
                    this.f482f = new b();
                }
                parcel.writeStrongBinder(this.f482f.asBinder());
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    protected void a(int i6, Bundle bundle) {
    }
}
