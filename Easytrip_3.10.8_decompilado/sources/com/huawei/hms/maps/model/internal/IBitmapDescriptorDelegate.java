package com.huawei.hms.maps.model.internal;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.huawei.hms.feature.dynamic.IObjectWrapper;

/* loaded from: classes5.dex */
public interface IBitmapDescriptorDelegate extends IInterface {

    /* loaded from: classes5.dex */
    public static abstract class Stub extends Binder implements IBitmapDescriptorDelegate {

        /* loaded from: classes5.dex */
        private static class Proxy implements IBitmapDescriptorDelegate {
            private IBinder a;

            Proxy(IBinder iBinder) {
                this.a = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.a;
            }

            @Override // com.huawei.hms.maps.model.internal.IBitmapDescriptorDelegate
            public IObjectWrapper defaultMarker() {
                return IObjectWrapper.Stub.asInterface(mab.j(this.a, "com.huawei.hms.maps.model.internal.IBitmapDescriptorDelegate", 1));
            }

            @Override // com.huawei.hms.maps.model.internal.IBitmapDescriptorDelegate
            public IObjectWrapper defaultMarkerWithHue(float f) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.huawei.hms.maps.model.internal.IBitmapDescriptorDelegate");
                    obtain.writeFloat(f);
                    this.a.transact(2, obtain, obtain2, 0);
                    obtain2.readException();
                    return IObjectWrapper.Stub.asInterface(obtain2.readStrongBinder());
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            public String getInterfaceDescriptor() {
                return "com.huawei.hms.maps.model.internal.IBitmapDescriptorDelegate";
            }
        }

        public static IBitmapDescriptorDelegate asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.huawei.hms.maps.model.internal.IBitmapDescriptorDelegate");
            return (queryLocalInterface == null || !(queryLocalInterface instanceof IBitmapDescriptorDelegate)) ? new Proxy(iBinder) : (IBitmapDescriptorDelegate) queryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }
    }

    IObjectWrapper defaultMarker();

    IObjectWrapper defaultMarkerWithHue(float f);
}
