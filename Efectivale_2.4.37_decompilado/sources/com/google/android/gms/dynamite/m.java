package com.google.android.gms.dynamite;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.dynamic.IObjectWrapper;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class m extends h2.a implements IInterface {
    /* JADX INFO: Access modifiers changed from: package-private */
    public m(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.dynamite.IDynamiteLoader");
    }

    public final int E0() {
        Parcel O = O(6, D0());
        int readInt = O.readInt();
        O.recycle();
        return readInt;
    }

    public final int F0(IObjectWrapper iObjectWrapper, String str, boolean z6) {
        Parcel D0 = D0();
        h2.c.d(D0, iObjectWrapper);
        D0.writeString(str);
        D0.writeInt(z6 ? 1 : 0);
        Parcel O = O(3, D0);
        int readInt = O.readInt();
        O.recycle();
        return readInt;
    }

    public final int G0(IObjectWrapper iObjectWrapper, String str, boolean z6) {
        Parcel D0 = D0();
        h2.c.d(D0, iObjectWrapper);
        D0.writeString(str);
        D0.writeInt(z6 ? 1 : 0);
        Parcel O = O(5, D0);
        int readInt = O.readInt();
        O.recycle();
        return readInt;
    }

    public final IObjectWrapper H0(IObjectWrapper iObjectWrapper, String str, int i6) {
        Parcel D0 = D0();
        h2.c.d(D0, iObjectWrapper);
        D0.writeString(str);
        D0.writeInt(i6);
        Parcel O = O(2, D0);
        IObjectWrapper D02 = IObjectWrapper.a.D0(O.readStrongBinder());
        O.recycle();
        return D02;
    }

    public final IObjectWrapper I0(IObjectWrapper iObjectWrapper, String str, int i6, IObjectWrapper iObjectWrapper2) {
        Parcel D0 = D0();
        h2.c.d(D0, iObjectWrapper);
        D0.writeString(str);
        D0.writeInt(i6);
        h2.c.d(D0, iObjectWrapper2);
        Parcel O = O(8, D0);
        IObjectWrapper D02 = IObjectWrapper.a.D0(O.readStrongBinder());
        O.recycle();
        return D02;
    }

    public final IObjectWrapper J0(IObjectWrapper iObjectWrapper, String str, int i6) {
        Parcel D0 = D0();
        h2.c.d(D0, iObjectWrapper);
        D0.writeString(str);
        D0.writeInt(i6);
        Parcel O = O(4, D0);
        IObjectWrapper D02 = IObjectWrapper.a.D0(O.readStrongBinder());
        O.recycle();
        return D02;
    }

    public final IObjectWrapper K0(IObjectWrapper iObjectWrapper, String str, boolean z6, long j6) {
        Parcel D0 = D0();
        h2.c.d(D0, iObjectWrapper);
        D0.writeString(str);
        D0.writeInt(z6 ? 1 : 0);
        D0.writeLong(j6);
        Parcel O = O(7, D0);
        IObjectWrapper D02 = IObjectWrapper.a.D0(O.readStrongBinder());
        O.recycle();
        return D02;
    }
}
