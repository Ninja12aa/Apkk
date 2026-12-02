package android.support.customtabs;

import android.net.Uri;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import java.util.List;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public interface ICustomTabsService extends IInterface {

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static abstract class a extends Binder implements ICustomTabsService {

        /* JADX INFO: Access modifiers changed from: private */
        /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
        /* renamed from: android.support.customtabs.ICustomTabsService$a$a, reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public static class C0004a implements ICustomTabsService {

            /* renamed from: e, reason: collision with root package name */
            public static ICustomTabsService f423e;

            /* renamed from: b, reason: collision with root package name */
            private IBinder f424b;

            C0004a(IBinder iBinder) {
                this.f424b = iBinder;
            }

            @Override // android.support.customtabs.ICustomTabsService
            public boolean K(long j6) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("android.support.customtabs.ICustomTabsService");
                    obtain.writeLong(j6);
                    boolean z6 = false;
                    if (!this.f424b.transact(2, obtain, obtain2, 0) && a.D0() != null) {
                        return a.D0().K(j6);
                    }
                    obtain2.readException();
                    if (obtain2.readInt() != 0) {
                        z6 = true;
                    }
                    return z6;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // android.support.customtabs.ICustomTabsService
            public boolean Z(ICustomTabsCallback iCustomTabsCallback) {
                IBinder iBinder;
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("android.support.customtabs.ICustomTabsService");
                    if (iCustomTabsCallback != null) {
                        iBinder = iCustomTabsCallback.asBinder();
                    } else {
                        iBinder = null;
                    }
                    obtain.writeStrongBinder(iBinder);
                    boolean z6 = false;
                    if (!this.f424b.transact(3, obtain, obtain2, 0) && a.D0() != null) {
                        boolean Z = a.D0().Z(iCustomTabsCallback);
                        obtain2.recycle();
                        obtain.recycle();
                        return Z;
                    }
                    obtain2.readException();
                    if (obtain2.readInt() != 0) {
                        z6 = true;
                    }
                    obtain2.recycle();
                    obtain.recycle();
                    return z6;
                } catch (Throwable th) {
                    obtain2.recycle();
                    obtain.recycle();
                    throw th;
                }
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f424b;
            }

            @Override // android.support.customtabs.ICustomTabsService
            public boolean b0(ICustomTabsCallback iCustomTabsCallback, Bundle bundle) {
                IBinder iBinder;
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("android.support.customtabs.ICustomTabsService");
                    if (iCustomTabsCallback != null) {
                        iBinder = iCustomTabsCallback.asBinder();
                    } else {
                        iBinder = null;
                    }
                    obtain.writeStrongBinder(iBinder);
                    boolean z6 = true;
                    if (bundle != null) {
                        obtain.writeInt(1);
                        bundle.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    if (!this.f424b.transact(10, obtain, obtain2, 0) && a.D0() != null) {
                        boolean b02 = a.D0().b0(iCustomTabsCallback, bundle);
                        obtain2.recycle();
                        obtain.recycle();
                        return b02;
                    }
                    obtain2.readException();
                    if (obtain2.readInt() == 0) {
                        z6 = false;
                    }
                    obtain2.recycle();
                    obtain.recycle();
                    return z6;
                } catch (Throwable th) {
                    obtain2.recycle();
                    obtain.recycle();
                    throw th;
                }
            }

            @Override // android.support.customtabs.ICustomTabsService
            public boolean f(ICustomTabsCallback iCustomTabsCallback, Uri uri, Bundle bundle, List list) {
                IBinder iBinder;
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("android.support.customtabs.ICustomTabsService");
                    if (iCustomTabsCallback != null) {
                        iBinder = iCustomTabsCallback.asBinder();
                    } else {
                        iBinder = null;
                    }
                    obtain.writeStrongBinder(iBinder);
                    boolean z6 = true;
                    if (uri != null) {
                        obtain.writeInt(1);
                        uri.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    if (bundle != null) {
                        obtain.writeInt(1);
                        bundle.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    obtain.writeTypedList(list);
                    if (!this.f424b.transact(4, obtain, obtain2, 0) && a.D0() != null) {
                        boolean f6 = a.D0().f(iCustomTabsCallback, uri, bundle, list);
                        obtain2.recycle();
                        obtain.recycle();
                        return f6;
                    }
                    obtain2.readException();
                    if (obtain2.readInt() == 0) {
                        z6 = false;
                    }
                    obtain2.recycle();
                    obtain.recycle();
                    return z6;
                } catch (Throwable th) {
                    obtain2.recycle();
                    obtain.recycle();
                    throw th;
                }
            }
        }

        public static ICustomTabsService D0() {
            return C0004a.f423e;
        }

        public static ICustomTabsService O(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface("android.support.customtabs.ICustomTabsService");
            if (queryLocalInterface != null && (queryLocalInterface instanceof ICustomTabsService)) {
                return (ICustomTabsService) queryLocalInterface;
            }
            return new C0004a(iBinder);
        }
    }

    boolean K(long j6);

    boolean Z(ICustomTabsCallback iCustomTabsCallback);

    boolean b0(ICustomTabsCallback iCustomTabsCallback, Bundle bundle);

    boolean f(ICustomTabsCallback iCustomTabsCallback, Uri uri, Bundle bundle, List list);
}
