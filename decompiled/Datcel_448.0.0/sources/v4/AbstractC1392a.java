package v4;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* renamed from: v4.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1392a implements IInterface {

    /* renamed from: a, reason: collision with root package name */
    public final IBinder f17108a;

    /* renamed from: b, reason: collision with root package name */
    public final String f17109b;

    public AbstractC1392a(IBinder iBinder, String str) {
        this.f17108a = iBinder;
        this.f17109b = str;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f17108a;
    }

    public final void d(int i9, Parcel parcel) {
        try {
            this.f17108a.transact(i9, parcel, null, 1);
        } finally {
            parcel.recycle();
        }
    }
}
