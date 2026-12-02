package H2;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import u0.j;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract class a implements IInterface {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f1414e;

    /* renamed from: f, reason: collision with root package name */
    public final IBinder f1415f;

    /* renamed from: g, reason: collision with root package name */
    public final String f1416g;

    public /* synthetic */ a(IBinder iBinder, String str, int i6) {
        this.f1414e = i6;
        this.f1415f = iBinder;
        this.f1416g = str;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        switch (this.f1414e) {
            case 0:
                return this.f1415f;
            case 1:
                return this.f1415f;
            case 2:
                return this.f1415f;
            case 3:
                return this.f1415f;
            case 4:
                return this.f1415f;
            case 5:
                return this.f1415f;
            case j.STRING_SET_FIELD_NUMBER /* 6 */:
                return this.f1415f;
            default:
                return this.f1415f;
        }
    }

    public void c(Parcel parcel, int i6) {
        Parcel obtain = Parcel.obtain();
        try {
            this.f1415f.transact(i6, parcel, obtain, 0);
            obtain.readException();
        } finally {
            parcel.recycle();
            obtain.recycle();
        }
    }

    public void f(Parcel parcel, int i6) {
        Parcel obtain = Parcel.obtain();
        try {
            this.f1415f.transact(i6, parcel, obtain, 0);
            obtain.readException();
        } finally {
            parcel.recycle();
            obtain.recycle();
        }
    }

    public Parcel k(Parcel parcel, int i6) {
        Parcel obtain = Parcel.obtain();
        try {
            try {
                this.f1415f.transact(i6, parcel, obtain, 0);
                obtain.readException();
                return obtain;
            } catch (RuntimeException e5) {
                obtain.recycle();
                throw e5;
            }
        } finally {
            parcel.recycle();
        }
    }

    public Parcel n(Parcel parcel, int i6) {
        Parcel obtain = Parcel.obtain();
        try {
            try {
                this.f1415f.transact(i6, parcel, obtain, 0);
                obtain.readException();
                return obtain;
            } catch (RuntimeException e5) {
                obtain.recycle();
                throw e5;
            }
        } finally {
            parcel.recycle();
        }
    }

    public Parcel o() {
        switch (this.f1414e) {
            case 2:
                Parcel obtain = Parcel.obtain();
                obtain.writeInterfaceToken(this.f1416g);
                return obtain;
            case 3:
                Parcel obtain2 = Parcel.obtain();
                obtain2.writeInterfaceToken(this.f1416g);
                return obtain2;
            case 4:
                Parcel obtain3 = Parcel.obtain();
                obtain3.writeInterfaceToken(this.f1416g);
                return obtain3;
            default:
                Parcel obtain4 = Parcel.obtain();
                obtain4.writeInterfaceToken(this.f1416g);
                return obtain4;
        }
    }

    public Parcel p(Parcel parcel, int i6) {
        switch (this.f1414e) {
            case 5:
                Parcel obtain = Parcel.obtain();
                try {
                    try {
                        this.f1415f.transact(i6, parcel, obtain, 0);
                        obtain.readException();
                        return obtain;
                    } finally {
                    }
                } catch (RuntimeException e5) {
                    obtain.recycle();
                    throw e5;
                }
            default:
                Parcel obtain2 = Parcel.obtain();
                try {
                    try {
                        this.f1415f.transact(i6, parcel, obtain2, 0);
                        obtain2.readException();
                        return obtain2;
                    } catch (RuntimeException e6) {
                        obtain2.recycle();
                        throw e6;
                    }
                } finally {
                }
        }
    }

    public void q(Parcel parcel, int i6) {
        Parcel obtain = Parcel.obtain();
        try {
            this.f1415f.transact(i6, parcel, obtain, 0);
            obtain.readException();
        } finally {
            parcel.recycle();
            obtain.recycle();
        }
    }

    public void r(Parcel parcel, int i6) {
        Parcel obtain;
        switch (this.f1414e) {
            case 3:
                obtain = Parcel.obtain();
                try {
                    this.f1415f.transact(i6, parcel, obtain, 0);
                    obtain.readException();
                    return;
                } finally {
                }
            case 4:
                obtain = Parcel.obtain();
                try {
                    this.f1415f.transact(i6, parcel, obtain, 0);
                    obtain.readException();
                    return;
                } finally {
                }
            case 5:
                obtain = Parcel.obtain();
                try {
                    this.f1415f.transact(i6, parcel, obtain, 0);
                    obtain.readException();
                    return;
                } finally {
                }
            default:
                obtain = Parcel.obtain();
                try {
                    this.f1415f.transact(i6, parcel, obtain, 0);
                    obtain.readException();
                    return;
                } finally {
                }
        }
    }
}
