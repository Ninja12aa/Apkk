package com.google.android.gms.dynamite;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.dynamic.IObjectWrapper;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class n extends h2.a implements IInterface {
    /* JADX INFO: Access modifiers changed from: package-private */
    public n(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.dynamite.IDynamiteLoaderV2");
    }

    public final IObjectWrapper E0(IObjectWrapper iObjectWrapper, String str, int i6, IObjectWrapper iObjectWrapper2) {
        Parcel D0 = D0();
        h2.c.d(D0, iObjectWrapper);
        D0.writeString(str);
        D0.writeInt(i6);
        h2.c.d(D0, iObjectWrapper2);
        Parcel O = O(2, D0);
        IObjectWrapper D02 = IObjectWrapper.a.D0(O.readStrongBinder());
        O.recycle();
        return D02;
    }

    public final IObjectWrapper F0(IObjectWrapper iObjectWrapper, String str, int i6, IObjectWrapper iObjectWrapper2) {
        Parcel D0 = D0();
        h2.c.d(D0, iObjectWrapper);
        D0.writeString(str);
        D0.writeInt(i6);
        h2.c.d(D0, iObjectWrapper2);
        Parcel O = O(3, D0);
        IObjectWrapper D02 = IObjectWrapper.a.D0(O.readStrongBinder());
        O.recycle();
        return D02;
    }
}
