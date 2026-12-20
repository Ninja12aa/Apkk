package a7;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* loaded from: classes3.dex */
public interface a extends IInterface {

    /* renamed from: a7.a$a, reason: collision with other inner class name */
    public static abstract class AbstractBinderC0005a extends Binder implements a {

        /* renamed from: a7.a$a$a, reason: collision with other inner class name */
        private static class C0006a implements a {

            /* renamed from: b, reason: collision with root package name */
            public static a f501b;

            /* renamed from: a, reason: collision with root package name */
            private IBinder f502a;

            C0006a(IBinder iBinder) {
                this.f502a = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f502a;
            }

            @Override // a7.a
            public Bundle e(Bundle bundle) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.miui.referrer.IGetAppsReferrerService");
                    if (bundle != null) {
                        obtain.writeInt(1);
                        bundle.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    if (!this.f502a.transact(1, obtain, obtain2, 0) && AbstractBinderC0005a.q() != null) {
                        Bundle e10 = AbstractBinderC0005a.q().e(bundle);
                        obtain2.recycle();
                        obtain.recycle();
                        return e10;
                    }
                    obtain2.readException();
                    Bundle bundle2 = obtain2.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(obtain2) : null;
                    obtain2.recycle();
                    obtain.recycle();
                    return bundle2;
                } catch (Throwable th) {
                    obtain2.recycle();
                    obtain.recycle();
                    throw th;
                }
            }
        }

        public static a p(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.miui.referrer.IGetAppsReferrerService");
            return (queryLocalInterface == null || !(queryLocalInterface instanceof a)) ? new C0006a(iBinder) : (a) queryLocalInterface;
        }

        public static a q() {
            return C0006a.f501b;
        }
    }

    Bundle e(Bundle bundle);
}
