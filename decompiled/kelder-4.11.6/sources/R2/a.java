package R2;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* loaded from: classes.dex */
public abstract class a implements IInterface {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f2989c;

    /* renamed from: d, reason: collision with root package name */
    public final IBinder f2990d;

    /* renamed from: e, reason: collision with root package name */
    public final String f2991e;

    public /* synthetic */ a(IBinder iBinder, String str, int i5) {
        this.f2989c = i5;
        this.f2990d = iBinder;
        this.f2991e = str;
    }

    public Parcel J(Parcel parcel, int i5) {
        Parcel obtain = Parcel.obtain();
        try {
            try {
                this.f2990d.transact(i5, parcel, obtain, 0);
                obtain.readException();
                return obtain;
            } catch (RuntimeException e6) {
                obtain.recycle();
                throw e6;
            }
        } finally {
            parcel.recycle();
        }
    }

    public Parcel K() {
        switch (this.f2989c) {
            case 1:
                Parcel obtain = Parcel.obtain();
                obtain.writeInterfaceToken(this.f2991e);
                return obtain;
            case 2:
                Parcel obtain2 = Parcel.obtain();
                obtain2.writeInterfaceToken(this.f2991e);
                return obtain2;
            case 3:
                Parcel obtain3 = Parcel.obtain();
                obtain3.writeInterfaceToken(this.f2991e);
                return obtain3;
            case 4:
                Parcel obtain4 = Parcel.obtain();
                obtain4.writeInterfaceToken(this.f2991e);
                return obtain4;
            default:
                Parcel obtain5 = Parcel.obtain();
                obtain5.writeInterfaceToken(this.f2991e);
                return obtain5;
        }
    }

    public Parcel L(Parcel parcel, int i5) {
        switch (this.f2989c) {
            case 2:
                Parcel obtain = Parcel.obtain();
                try {
                    try {
                        this.f2990d.transact(i5, parcel, obtain, 0);
                        obtain.readException();
                        return obtain;
                    } finally {
                    }
                } catch (RuntimeException e6) {
                    obtain.recycle();
                    throw e6;
                }
            default:
                Parcel obtain2 = Parcel.obtain();
                try {
                    try {
                        this.f2990d.transact(i5, parcel, obtain2, 0);
                        obtain2.readException();
                        return obtain2;
                    } catch (RuntimeException e7) {
                        obtain2.recycle();
                        throw e7;
                    }
                } finally {
                }
        }
    }

    public void M(Parcel parcel, int i5) {
        Parcel obtain;
        switch (this.f2989c) {
            case 2:
                obtain = Parcel.obtain();
                try {
                    this.f2990d.transact(i5, parcel, obtain, 0);
                    obtain.readException();
                    return;
                } finally {
                }
            case 3:
                obtain = Parcel.obtain();
                try {
                    this.f2990d.transact(i5, parcel, obtain, 0);
                    obtain.readException();
                    return;
                } finally {
                }
            case 4:
                obtain = Parcel.obtain();
                try {
                    this.f2990d.transact(i5, parcel, obtain, 0);
                    obtain.readException();
                    return;
                } finally {
                }
            default:
                obtain = Parcel.obtain();
                try {
                    this.f2990d.transact(i5, parcel, obtain, 0);
                    obtain.readException();
                    return;
                } finally {
                }
        }
    }

    public void N(Parcel parcel) {
        try {
            this.f2990d.transact(2, parcel, null, 1);
        } finally {
            parcel.recycle();
        }
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        switch (this.f2989c) {
        }
        return this.f2990d;
    }

    public void d(Parcel parcel, int i5) {
        Parcel obtain = Parcel.obtain();
        try {
            this.f2990d.transact(i5, parcel, obtain, 0);
            obtain.readException();
        } finally {
            parcel.recycle();
            obtain.recycle();
        }
    }

    public Parcel e(Parcel parcel, int i5) {
        Parcel obtain = Parcel.obtain();
        try {
            try {
                this.f2990d.transact(i5, parcel, obtain, 0);
                obtain.readException();
                return obtain;
            } catch (RuntimeException e6) {
                obtain.recycle();
                throw e6;
            }
        } finally {
            parcel.recycle();
        }
    }

    public Parcel f(Parcel parcel, int i5) {
        Parcel obtain = Parcel.obtain();
        try {
            try {
                this.f2990d.transact(i5, parcel, obtain, 0);
                obtain.readException();
                return obtain;
            } catch (RuntimeException e6) {
                obtain.recycle();
                throw e6;
            }
        } finally {
            parcel.recycle();
        }
    }
}
