package g3;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import com.google.android.gms.internal.measurement.L2;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class H extends R2.a implements J {
    public H(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.measurement.internal.IMeasurementService", 5);
    }

    @Override // g3.J
    public final void B(V1 v1) {
        Parcel K5 = K();
        L2.b(K5, v1);
        M(K5, 20);
    }

    @Override // g3.J
    public final byte[] C(C1406u c1406u, String str) {
        Parcel K5 = K();
        L2.b(K5, c1406u);
        K5.writeString(str);
        Parcel J5 = J(K5, 9);
        byte[] createByteArray = J5.createByteArray();
        J5.recycle();
        return createByteArray;
    }

    @Override // g3.J
    public final void D(V1 v1) {
        Parcel K5 = K();
        L2.b(K5, v1);
        M(K5, 6);
    }

    @Override // g3.J
    public final void E(V1 v1) {
        Parcel K5 = K();
        L2.b(K5, v1);
        M(K5, 26);
    }

    @Override // g3.J
    public final void F(C1359e c1359e, V1 v1) {
        Parcel K5 = K();
        L2.b(K5, c1359e);
        L2.b(K5, v1);
        M(K5, 12);
    }

    @Override // g3.J
    public final List G(String str, String str2, V1 v1) {
        Parcel K5 = K();
        K5.writeString(str);
        K5.writeString(str2);
        L2.b(K5, v1);
        Parcel J5 = J(K5, 16);
        ArrayList createTypedArrayList = J5.createTypedArrayList(C1359e.CREATOR);
        J5.recycle();
        return createTypedArrayList;
    }

    @Override // g3.J
    public final void g(V1 v1, C1356d c1356d) {
        Parcel K5 = K();
        L2.b(K5, v1);
        L2.b(K5, c1356d);
        M(K5, 30);
    }

    @Override // g3.J
    public final void h(Q1 q12, V1 v1) {
        Parcel K5 = K();
        L2.b(K5, q12);
        L2.b(K5, v1);
        M(K5, 2);
    }

    @Override // g3.J
    public final List i(String str, String str2, String str3, boolean z2) {
        Parcel K5 = K();
        K5.writeString(null);
        K5.writeString(str2);
        K5.writeString(str3);
        ClassLoader classLoader = L2.f7020a;
        K5.writeInt(z2 ? 1 : 0);
        Parcel J5 = J(K5, 15);
        ArrayList createTypedArrayList = J5.createTypedArrayList(Q1.CREATOR);
        J5.recycle();
        return createTypedArrayList;
    }

    @Override // g3.J
    public final void j(V1 v1) {
        Parcel K5 = K();
        L2.b(K5, v1);
        M(K5, 25);
    }

    @Override // g3.J
    public final String l(V1 v1) {
        Parcel K5 = K();
        L2.b(K5, v1);
        Parcel J5 = J(K5, 11);
        String readString = J5.readString();
        J5.recycle();
        return readString;
    }

    @Override // g3.J
    public final void m(V1 v1) {
        Parcel K5 = K();
        L2.b(K5, v1);
        M(K5, 18);
    }

    @Override // g3.J
    public final void o(V1 v1) {
        Parcel K5 = K();
        L2.b(K5, v1);
        M(K5, 4);
    }

    @Override // g3.J
    public final void p(V1 v1, Bundle bundle, L l6) {
        Parcel K5 = K();
        L2.b(K5, v1);
        L2.b(K5, bundle);
        L2.c(K5, l6);
        M(K5, 31);
    }

    @Override // g3.J
    public final List q(String str, String str2, boolean z2, V1 v1) {
        Parcel K5 = K();
        K5.writeString(str);
        K5.writeString(str2);
        ClassLoader classLoader = L2.f7020a;
        K5.writeInt(z2 ? 1 : 0);
        L2.b(K5, v1);
        Parcel J5 = J(K5, 14);
        ArrayList createTypedArrayList = J5.createTypedArrayList(Q1.CREATOR);
        J5.recycle();
        return createTypedArrayList;
    }

    @Override // g3.J
    public final void r(long j, String str, String str2, String str3) {
        Parcel K5 = K();
        K5.writeLong(j);
        K5.writeString(str);
        K5.writeString(str2);
        K5.writeString(str3);
        M(K5, 10);
    }

    @Override // g3.J
    public final void s(V1 v1, E1 e12, N n4) {
        Parcel K5 = K();
        L2.b(K5, v1);
        L2.b(K5, e12);
        L2.c(K5, n4);
        M(K5, 29);
    }

    @Override // g3.J
    public final void t(C1406u c1406u, V1 v1) {
        Parcel K5 = K();
        L2.b(K5, c1406u);
        L2.b(K5, v1);
        M(K5, 1);
    }

    @Override // g3.J
    public final void v(V1 v1) {
        Parcel K5 = K();
        L2.b(K5, v1);
        M(K5, 27);
    }

    @Override // g3.J
    public final void w(Bundle bundle, V1 v1) {
        Parcel K5 = K();
        L2.b(K5, bundle);
        L2.b(K5, v1);
        M(K5, 19);
    }

    @Override // g3.J
    public final C1371i y(V1 v1) {
        Parcel K5 = K();
        L2.b(K5, v1);
        Parcel J5 = J(K5, 21);
        C1371i c1371i = (C1371i) L2.a(J5, C1371i.CREATOR);
        J5.recycle();
        return c1371i;
    }

    @Override // g3.J
    public final List z(String str, String str2, String str3) {
        Parcel K5 = K();
        K5.writeString(null);
        K5.writeString(str2);
        K5.writeString(str3);
        Parcel J5 = J(K5, 17);
        ArrayList createTypedArrayList = J5.createTypedArrayList(C1359e.CREATOR);
        J5.recycle();
        return createTypedArrayList;
    }
}
