package S5;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: S5.w2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1205w2 extends com.google.android.gms.internal.measurement.O4 implements InterfaceC1219y2 {
    public C1205w2(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.measurement.internal.IMeasurementService");
    }

    @Override // S5.InterfaceC1219y2
    public final void F(E6 e10, List list) {
        Parcel parcelM3 = M3();
        com.google.android.gms.internal.measurement.Q4.b(parcelM3, e10);
        parcelM3.writeTypedList(list);
        T3(32, parcelM3);
    }

    @Override // S5.InterfaceC1219y2
    public final List H(String str, String str2, String str3, boolean z10) {
        Parcel parcelM3 = M3();
        parcelM3.writeString(null);
        parcelM3.writeString(str2);
        parcelM3.writeString(str3);
        ClassLoader classLoader = com.google.android.gms.internal.measurement.Q4.f17647a;
        parcelM3.writeInt(z10 ? 1 : 0);
        Parcel parcelL = l(15, parcelM3);
        ArrayList arrayListCreateTypedArrayList = parcelL.createTypedArrayList(u6.CREATOR);
        parcelL.recycle();
        return arrayListCreateTypedArrayList;
    }

    @Override // S5.InterfaceC1219y2
    public final void I0(E6 e10) {
        Parcel parcelM3 = M3();
        com.google.android.gms.internal.measurement.Q4.b(parcelM3, e10);
        T3(20, parcelM3);
    }

    @Override // S5.InterfaceC1219y2
    public final void J0(E6 e10, V5 v10, C2 c10) {
        Parcel parcelM3 = M3();
        com.google.android.gms.internal.measurement.Q4.b(parcelM3, e10);
        com.google.android.gms.internal.measurement.Q4.b(parcelM3, v10);
        com.google.android.gms.internal.measurement.Q4.c(parcelM3, c10);
        T3(29, parcelM3);
    }

    @Override // S5.InterfaceC1219y2
    public final void L3(E6 e10) {
        Parcel parcelM3 = M3();
        com.google.android.gms.internal.measurement.Q4.b(parcelM3, e10);
        T3(4, parcelM3);
    }

    @Override // S5.InterfaceC1219y2
    public final void M2(E6 e10) {
        Parcel parcelM3 = M3();
        com.google.android.gms.internal.measurement.Q4.b(parcelM3, e10);
        T3(26, parcelM3);
    }

    @Override // S5.InterfaceC1219y2
    public final void O0(Bundle bundle, E6 e10) {
        Parcel parcelM3 = M3();
        com.google.android.gms.internal.measurement.Q4.b(parcelM3, bundle);
        com.google.android.gms.internal.measurement.Q4.b(parcelM3, e10);
        T3(19, parcelM3);
    }

    @Override // S5.InterfaceC1219y2
    public final void Q2(E6 e10) {
        Parcel parcelM3 = M3();
        com.google.android.gms.internal.measurement.Q4.b(parcelM3, e10);
        T3(6, parcelM3);
    }

    @Override // S5.InterfaceC1219y2
    public final void R3(E6 e10) {
        Parcel parcelM3 = M3();
        com.google.android.gms.internal.measurement.Q4.b(parcelM3, e10);
        T3(33, parcelM3);
    }

    @Override // S5.InterfaceC1219y2
    public final List S0(String str, String str2, String str3) {
        Parcel parcelM3 = M3();
        parcelM3.writeString(null);
        parcelM3.writeString(str2);
        parcelM3.writeString(str3);
        Parcel parcelL = l(17, parcelM3);
        ArrayList arrayListCreateTypedArrayList = parcelL.createTypedArrayList(C1102i.CREATOR);
        parcelL.recycle();
        return arrayListCreateTypedArrayList;
    }

    @Override // S5.InterfaceC1219y2
    public final void Z0(u6 u6Var, E6 e10) {
        Parcel parcelM3 = M3();
        com.google.android.gms.internal.measurement.Q4.b(parcelM3, u6Var);
        com.google.android.gms.internal.measurement.Q4.b(parcelM3, e10);
        T3(2, parcelM3);
    }

    @Override // S5.InterfaceC1219y2
    public final void m1(C c10, E6 e10) {
        Parcel parcelM3 = M3();
        com.google.android.gms.internal.measurement.Q4.b(parcelM3, c10);
        com.google.android.gms.internal.measurement.Q4.b(parcelM3, e10);
        T3(1, parcelM3);
    }

    @Override // S5.InterfaceC1219y2
    public final List m2(String str, String str2, boolean z10, E6 e10) {
        Parcel parcelM3 = M3();
        parcelM3.writeString(str);
        parcelM3.writeString(str2);
        ClassLoader classLoader = com.google.android.gms.internal.measurement.Q4.f17647a;
        parcelM3.writeInt(z10 ? 1 : 0);
        com.google.android.gms.internal.measurement.Q4.b(parcelM3, e10);
        Parcel parcelL = l(14, parcelM3);
        ArrayList arrayListCreateTypedArrayList = parcelL.createTypedArrayList(u6.CREATOR);
        parcelL.recycle();
        return arrayListCreateTypedArrayList;
    }

    @Override // S5.InterfaceC1219y2
    public final void n2(C1102i c1102i, E6 e10) {
        Parcel parcelM3 = M3();
        com.google.android.gms.internal.measurement.Q4.b(parcelM3, c1102i);
        com.google.android.gms.internal.measurement.Q4.b(parcelM3, e10);
        T3(12, parcelM3);
    }

    @Override // S5.InterfaceC1219y2
    public final void p2(E6 e10) {
        Parcel parcelM3 = M3();
        com.google.android.gms.internal.measurement.Q4.b(parcelM3, e10);
        T3(25, parcelM3);
    }

    @Override // S5.InterfaceC1219y2
    public final List r0(String str, String str2, E6 e10) {
        Parcel parcelM3 = M3();
        parcelM3.writeString(str);
        parcelM3.writeString(str2);
        com.google.android.gms.internal.measurement.Q4.b(parcelM3, e10);
        Parcel parcelL = l(16, parcelM3);
        ArrayList arrayListCreateTypedArrayList = parcelL.createTypedArrayList(C1102i.CREATOR);
        parcelL.recycle();
        return arrayListCreateTypedArrayList;
    }

    @Override // S5.InterfaceC1219y2
    public final void s1(E6 e10) {
        Parcel parcelM3 = M3();
        com.google.android.gms.internal.measurement.Q4.b(parcelM3, e10);
        T3(18, parcelM3);
    }

    @Override // S5.InterfaceC1219y2
    public final void t0(long j10, String str, String str2, String str3) {
        Parcel parcelM3 = M3();
        parcelM3.writeLong(j10);
        parcelM3.writeString(str);
        parcelM3.writeString(str2);
        parcelM3.writeString(str3);
        T3(10, parcelM3);
    }

    @Override // S5.InterfaceC1219y2
    public final byte[] t2(C c10, String str) {
        Parcel parcelM3 = M3();
        com.google.android.gms.internal.measurement.Q4.b(parcelM3, c10);
        parcelM3.writeString(str);
        Parcel parcelL = l(9, parcelM3);
        byte[] bArrCreateByteArray = parcelL.createByteArray();
        parcelL.recycle();
        return bArrCreateByteArray;
    }

    @Override // S5.InterfaceC1219y2
    public final C1140n t3(E6 e10) {
        Parcel parcelM3 = M3();
        com.google.android.gms.internal.measurement.Q4.b(parcelM3, e10);
        Parcel parcelL = l(21, parcelM3);
        C1140n c1140n = (C1140n) com.google.android.gms.internal.measurement.Q4.a(parcelL, C1140n.CREATOR);
        parcelL.recycle();
        return c1140n;
    }

    @Override // S5.InterfaceC1219y2
    public final String u0(E6 e10) {
        Parcel parcelM3 = M3();
        com.google.android.gms.internal.measurement.Q4.b(parcelM3, e10);
        Parcel parcelL = l(11, parcelM3);
        String string = parcelL.readString();
        parcelL.recycle();
        return string;
    }

    @Override // S5.InterfaceC1219y2
    public final void y(E6 e10, C1086g c1086g) {
        Parcel parcelM3 = M3();
        com.google.android.gms.internal.measurement.Q4.b(parcelM3, e10);
        com.google.android.gms.internal.measurement.Q4.b(parcelM3, c1086g);
        T3(30, parcelM3);
    }

    @Override // S5.InterfaceC1219y2
    public final void y1(E6 e10) {
        Parcel parcelM3 = M3();
        com.google.android.gms.internal.measurement.Q4.b(parcelM3, e10);
        T3(27, parcelM3);
    }
}
