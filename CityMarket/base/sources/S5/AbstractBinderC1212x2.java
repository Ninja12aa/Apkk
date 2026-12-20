package S5;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.huawei.hms.api.ConnectionResult;
import io.flutter.Build;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ExecutionException;
import p275r5.C3247p;

/* JADX INFO: renamed from: S5.x2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractBinderC1212x2 extends com.google.android.gms.internal.measurement.P4 implements InterfaceC1219y2 {
    public AbstractBinderC1212x2() {
        super("com.google.android.gms.measurement.internal.IMeasurementService");
    }

    @Override // com.google.android.gms.internal.measurement.P4
    public final boolean l(int i10, Parcel parcel, Parcel parcel2) {
        boolean z10;
        ArrayList arrayList = null;
        final C1226z2 c1226z2 = null;
        C2 a10 = null;
        switch (i10) {
            case 1:
                C c10 = (C) com.google.android.gms.internal.measurement.Q4.a(parcel, C.CREATOR);
                E6 e10 = (E6) com.google.android.gms.internal.measurement.Q4.a(parcel, E6.CREATOR);
                com.google.android.gms.internal.measurement.Q4.d(parcel);
                ((U3) this).m1(c10, e10);
                parcel2.writeNoException();
                return true;
            case 2:
                u6 u6Var = (u6) com.google.android.gms.internal.measurement.Q4.a(parcel, u6.CREATOR);
                E6 e11 = (E6) com.google.android.gms.internal.measurement.Q4.a(parcel, E6.CREATOR);
                com.google.android.gms.internal.measurement.Q4.d(parcel);
                ((U3) this).Z0(u6Var, e11);
                parcel2.writeNoException();
                return true;
            case 3:
            case 8:
            case Build.API_LEVELS.API_22 /* 22 */:
            case Build.API_LEVELS.API_23 /* 23 */:
            case 28:
            default:
                return false;
            case 4:
                E6 e12 = (E6) com.google.android.gms.internal.measurement.Q4.a(parcel, E6.CREATOR);
                com.google.android.gms.internal.measurement.Q4.d(parcel);
                ((U3) this).L3(e12);
                parcel2.writeNoException();
                return true;
            case 5:
                C c11 = (C) com.google.android.gms.internal.measurement.Q4.a(parcel, C.CREATOR);
                String string = parcel.readString();
                parcel.readString();
                com.google.android.gms.internal.measurement.Q4.d(parcel);
                U3 u10 = (U3) this;
                C3247p.h(c11);
                C3247p.e(string);
                u10.U3(string, true);
                u10.V3(new H3(u10, c11, string));
                parcel2.writeNoException();
                return true;
            case 6:
                E6 e13 = (E6) com.google.android.gms.internal.measurement.Q4.a(parcel, E6.CREATOR);
                com.google.android.gms.internal.measurement.Q4.d(parcel);
                ((U3) this).Q2(e13);
                parcel2.writeNoException();
                return true;
            case 7:
                E6 e14 = (E6) com.google.android.gms.internal.measurement.Q4.a(parcel, E6.CREATOR);
                z10 = parcel.readInt() != 0;
                com.google.android.gms.internal.measurement.Q4.d(parcel);
                U3 u11 = (U3) this;
                u11.T3(e14);
                String str = e14.f6838a;
                C3247p.h(str);
                p6 p6Var = u11.f7108e;
                try {
                    List<w6> list = (List) p6Var.e().o(new L3(u11, str)).get();
                    ArrayList arrayList2 = new ArrayList(list.size());
                    for (w6 w6Var : list) {
                        if (z10 || !z6.N(w6Var.f7807c)) {
                            arrayList2.add(new u6(w6Var));
                        }
                        break;
                    }
                    arrayList = arrayList2;
                } catch (InterruptedException e15) {
                    e = e15;
                    p6Var.c().f6995f.c(N2.p(str), e, "Failed to get user properties. appId");
                } catch (ExecutionException e16) {
                    e = e16;
                    p6Var.c().f6995f.c(N2.p(str), e, "Failed to get user properties. appId");
                }
                parcel2.writeNoException();
                parcel2.writeTypedList(arrayList);
                return true;
            case 9:
                C c12 = (C) com.google.android.gms.internal.measurement.Q4.a(parcel, C.CREATOR);
                String string2 = parcel.readString();
                com.google.android.gms.internal.measurement.Q4.d(parcel);
                byte[] bArrT2 = ((U3) this).t2(c12, string2);
                parcel2.writeNoException();
                parcel2.writeByteArray(bArrT2);
                return true;
            case 10:
                long j10 = parcel.readLong();
                String string3 = parcel.readString();
                String string4 = parcel.readString();
                String string5 = parcel.readString();
                com.google.android.gms.internal.measurement.Q4.d(parcel);
                ((U3) this).t0(j10, string3, string4, string5);
                parcel2.writeNoException();
                return true;
            case 11:
                E6 e17 = (E6) com.google.android.gms.internal.measurement.Q4.a(parcel, E6.CREATOR);
                com.google.android.gms.internal.measurement.Q4.d(parcel);
                String strU0 = ((U3) this).u0(e17);
                parcel2.writeNoException();
                parcel2.writeString(strU0);
                return true;
            case 12:
                C1102i c1102i = (C1102i) com.google.android.gms.internal.measurement.Q4.a(parcel, C1102i.CREATOR);
                E6 e18 = (E6) com.google.android.gms.internal.measurement.Q4.a(parcel, E6.CREATOR);
                com.google.android.gms.internal.measurement.Q4.d(parcel);
                ((U3) this).n2(c1102i, e18);
                parcel2.writeNoException();
                return true;
            case 13:
                C1102i c1102i2 = (C1102i) com.google.android.gms.internal.measurement.Q4.a(parcel, C1102i.CREATOR);
                com.google.android.gms.internal.measurement.Q4.d(parcel);
                U3 u12 = (U3) this;
                C3247p.h(c1102i2);
                C3247p.h(c1102i2.f7368c);
                C3247p.e(c1102i2.f7366a);
                u12.U3(c1102i2.f7366a, true);
                u12.V3(new RunnableC1213x3(u12, new C1102i(c1102i2)));
                parcel2.writeNoException();
                return true;
            case 14:
                String string6 = parcel.readString();
                String string7 = parcel.readString();
                ClassLoader classLoader = com.google.android.gms.internal.measurement.Q4.f17647a;
                z10 = parcel.readInt() != 0;
                E6 e19 = (E6) com.google.android.gms.internal.measurement.Q4.a(parcel, E6.CREATOR);
                com.google.android.gms.internal.measurement.Q4.d(parcel);
                List listM2 = ((U3) this).m2(string6, string7, z10, e19);
                parcel2.writeNoException();
                parcel2.writeTypedList(listM2);
                return true;
            case 15:
                String string8 = parcel.readString();
                String string9 = parcel.readString();
                String string10 = parcel.readString();
                ClassLoader classLoader2 = com.google.android.gms.internal.measurement.Q4.f17647a;
                z10 = parcel.readInt() != 0;
                com.google.android.gms.internal.measurement.Q4.d(parcel);
                List listH = ((U3) this).H(string8, string9, string10, z10);
                parcel2.writeNoException();
                parcel2.writeTypedList(listH);
                return true;
            case 16:
                String string11 = parcel.readString();
                String string12 = parcel.readString();
                E6 e20 = (E6) com.google.android.gms.internal.measurement.Q4.a(parcel, E6.CREATOR);
                com.google.android.gms.internal.measurement.Q4.d(parcel);
                List listR0 = ((U3) this).r0(string11, string12, e20);
                parcel2.writeNoException();
                parcel2.writeTypedList(listR0);
                return true;
            case 17:
                String string13 = parcel.readString();
                String string14 = parcel.readString();
                String string15 = parcel.readString();
                com.google.android.gms.internal.measurement.Q4.d(parcel);
                List listS0 = ((U3) this).S0(string13, string14, string15);
                parcel2.writeNoException();
                parcel2.writeTypedList(listS0);
                return true;
            case 18:
                E6 e21 = (E6) com.google.android.gms.internal.measurement.Q4.a(parcel, E6.CREATOR);
                com.google.android.gms.internal.measurement.Q4.d(parcel);
                ((U3) this).s1(e21);
                parcel2.writeNoException();
                return true;
            case ConnectionResult.SERVICE_MISSING_PERMISSION /* 19 */:
                Bundle bundle = (Bundle) com.google.android.gms.internal.measurement.Q4.a(parcel, Bundle.CREATOR);
                E6 e22 = (E6) com.google.android.gms.internal.measurement.Q4.a(parcel, E6.CREATOR);
                com.google.android.gms.internal.measurement.Q4.d(parcel);
                ((U3) this).O0(bundle, e22);
                parcel2.writeNoException();
                return true;
            case 20:
                E6 e23 = (E6) com.google.android.gms.internal.measurement.Q4.a(parcel, E6.CREATOR);
                com.google.android.gms.internal.measurement.Q4.d(parcel);
                ((U3) this).I0(e23);
                parcel2.writeNoException();
                return true;
            case 21:
                E6 e24 = (E6) com.google.android.gms.internal.measurement.Q4.a(parcel, E6.CREATOR);
                com.google.android.gms.internal.measurement.Q4.d(parcel);
                C1140n c1140nT3 = ((U3) this).t3(e24);
                parcel2.writeNoException();
                if (c1140nT3 == null) {
                    parcel2.writeInt(0);
                } else {
                    parcel2.writeInt(1);
                    c1140nT3.writeToParcel(parcel2, 1);
                }
                return true;
            case 24:
                E6 e25 = (E6) com.google.android.gms.internal.measurement.Q4.a(parcel, E6.CREATOR);
                com.google.android.gms.internal.measurement.Q4.d(parcel);
                ((U3) this).T3(e25);
                C3247p.h(e25.f6838a);
                List listEmptyList = Collections.emptyList();
                parcel2.writeNoException();
                parcel2.writeTypedList(listEmptyList);
                return true;
            case 25:
                E6 e26 = (E6) com.google.android.gms.internal.measurement.Q4.a(parcel, E6.CREATOR);
                com.google.android.gms.internal.measurement.Q4.d(parcel);
                ((U3) this).p2(e26);
                parcel2.writeNoException();
                return true;
            case 26:
                E6 e27 = (E6) com.google.android.gms.internal.measurement.Q4.a(parcel, E6.CREATOR);
                com.google.android.gms.internal.measurement.Q4.d(parcel);
                ((U3) this).M2(e27);
                parcel2.writeNoException();
                return true;
            case 27:
                E6 e28 = (E6) com.google.android.gms.internal.measurement.Q4.a(parcel, E6.CREATOR);
                com.google.android.gms.internal.measurement.Q4.d(parcel);
                ((U3) this).y1(e28);
                parcel2.writeNoException();
                return true;
            case 29:
                E6 e29 = (E6) com.google.android.gms.internal.measurement.Q4.a(parcel, E6.CREATOR);
                V5 v10 = (V5) com.google.android.gms.internal.measurement.Q4.a(parcel, V5.CREATOR);
                IBinder strongBinder = parcel.readStrongBinder();
                if (strongBinder != null) {
                    IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.measurement.internal.IUploadBatchesCallback");
                    a10 = iInterfaceQueryLocalInterface instanceof C2 ? (C2) iInterfaceQueryLocalInterface : new A2(strongBinder);
                }
                com.google.android.gms.internal.measurement.Q4.d(parcel);
                ((U3) this).J0(e29, v10, a10);
                parcel2.writeNoException();
                return true;
            case 30:
                E6 e30 = (E6) com.google.android.gms.internal.measurement.Q4.a(parcel, E6.CREATOR);
                C1086g c1086g = (C1086g) com.google.android.gms.internal.measurement.Q4.a(parcel, C1086g.CREATOR);
                com.google.android.gms.internal.measurement.Q4.d(parcel);
                ((U3) this).y(e30, c1086g);
                parcel2.writeNoException();
                return true;
            case 31:
                E6 e31 = (E6) com.google.android.gms.internal.measurement.Q4.a(parcel, E6.CREATOR);
                IBinder strongBinder2 = parcel.readStrongBinder();
                if (strongBinder2 != null) {
                    IInterface iInterfaceQueryLocalInterface2 = strongBinder2.queryLocalInterface("com.google.android.gms.measurement.internal.ITriggerUrisCallback");
                    c1226z2 = iInterfaceQueryLocalInterface2 instanceof C1226z2 ? (C1226z2) iInterfaceQueryLocalInterface2 : new C1226z2(strongBinder2);
                }
                com.google.android.gms.internal.measurement.Q4.d(parcel);
                final U3 u13 = (U3) this;
                u13.T3(e31);
                final String str2 = e31.f6838a;
                C3247p.h(str2);
                u13.f7108e.e().q(new Runnable() { // from class: S5.O3
                    @Override // java.lang.Runnable
                    public final void run() {
                        C1226z2 c1226z3 = c1226z2;
                        p6 p6Var2 = u13.f7108e;
                        p6Var2.W();
                        List listEmptyList2 = Collections.emptyList();
                        try {
                            Parcel parcelM3 = c1226z3.M3();
                            parcelM3.writeTypedList(listEmptyList2);
                            c1226z3.U3(parcelM3);
                        } catch (RemoteException e32) {
                            p6Var2.c().f6995f.c(str2, e32, "Failed to return trigger URIs for app");
                        }
                    }
                });
                parcel2.writeNoException();
                return true;
            case 32:
                E6 e32 = (E6) com.google.android.gms.internal.measurement.Q4.a(parcel, E6.CREATOR);
                ArrayList arrayListCreateTypedArrayList = parcel.createTypedArrayList(C1181t.CREATOR);
                com.google.android.gms.internal.measurement.Q4.d(parcel);
                ((U3) this).F(e32, arrayListCreateTypedArrayList);
                parcel2.writeNoException();
                return true;
            case Build.API_LEVELS.API_33 /* 33 */:
                E6 e33 = (E6) com.google.android.gms.internal.measurement.Q4.a(parcel, E6.CREATOR);
                com.google.android.gms.internal.measurement.Q4.d(parcel);
                ((U3) this).R3(e33);
                parcel2.writeNoException();
                return true;
        }
    }
}
