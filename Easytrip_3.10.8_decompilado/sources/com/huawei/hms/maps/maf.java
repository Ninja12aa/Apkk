package com.huawei.hms.maps;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;

/* loaded from: classes5.dex */
public interface maf extends IInterface {

    /* loaded from: classes5.dex */
    public static abstract class maa extends Binder implements maf {

        /* renamed from: com.huawei.hms.maps.maf$maa$maa, reason: collision with other inner class name */
        /* loaded from: classes5.dex */
        private static class C0099maa implements maf {
            private IBinder a;

            C0099maa(IBinder iBinder) {
                this.a = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.a;
            }
        }

        public static maf a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.huawei.hms.search.api.IPlaceDelegate");
            return (queryLocalInterface == null || !(queryLocalInterface instanceof maf)) ? new C0099maa(iBinder) : (maf) queryLocalInterface;
        }
    }
}
