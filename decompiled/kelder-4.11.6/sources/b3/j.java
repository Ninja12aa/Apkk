package b3;

import X2.AbstractC0245f4;
import X2.AbstractC0353y;
import android.content.Intent;
import android.content.IntentSender;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.WorkSource;
import android.view.View;
import androidx.versionedparcelable.ParcelImpl;
import com.google.android.gms.maps.GoogleMapOptions;
import com.google.android.gms.maps.model.CameraPosition;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;
import d.BinderC1269c;
import d.C1267a;
import d.C1270d;
import d.InterfaceC1268b;
import e3.C1304A;
import e3.C1305B;
import e3.C1308c;
import e3.C1310e;
import e3.C1312g;
import e3.D;
import e3.F;
import e3.G;
import e3.s;
import e3.w;
import e3.y;
import e3.z;
import g.C1330a;
import g.C1339j;
import g3.C1356d;
import g3.C1359e;
import g3.C1371i;
import g3.C1403t;
import g3.C1406u;
import g3.Q1;
import io.flutter.Build;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class j implements Parcelable.Creator {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6377a;

    public /* synthetic */ j(int i5) {
        this.f6377a = i5;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v7, types: [d.b] */
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        C1267a c1267a;
        V2.q pVar;
        double d4 = 0.0d;
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        int i8 = 0;
        boolean z2 = false;
        switch (this.f6377a) {
            case 0:
                int s6 = AbstractC0353y.s(parcel);
                boolean z6 = false;
                boolean z7 = false;
                boolean z8 = false;
                boolean z9 = false;
                boolean z10 = false;
                boolean z11 = false;
                while (parcel.dataPosition() < s6) {
                    int readInt = parcel.readInt();
                    switch ((char) readInt) {
                        case 1:
                            z6 = AbstractC0353y.j(parcel, readInt);
                            break;
                        case 2:
                            z7 = AbstractC0353y.j(parcel, readInt);
                            break;
                        case 3:
                            z8 = AbstractC0353y.j(parcel, readInt);
                            break;
                        case 4:
                            z9 = AbstractC0353y.j(parcel, readInt);
                            break;
                        case 5:
                            z10 = AbstractC0353y.j(parcel, readInt);
                            break;
                        case 6:
                            z11 = AbstractC0353y.j(parcel, readInt);
                            break;
                        default:
                            AbstractC0353y.r(parcel, readInt);
                            break;
                    }
                }
                AbstractC0353y.i(parcel, s6);
                return new i(z6, z7, z8, z9, z10, z11);
            case 1:
                int s7 = AbstractC0353y.s(parcel);
                long j = -1;
                long j6 = -1;
                int i9 = 1;
                int i10 = 1;
                while (parcel.dataPosition() < s7) {
                    int readInt2 = parcel.readInt();
                    char c6 = (char) readInt2;
                    if (c6 == 1) {
                        i9 = AbstractC0353y.o(parcel, readInt2);
                    } else if (c6 == 2) {
                        i10 = AbstractC0353y.o(parcel, readInt2);
                    } else if (c6 == 3) {
                        j = AbstractC0353y.p(parcel, readInt2);
                    } else if (c6 != 4) {
                        AbstractC0353y.r(parcel, readInt2);
                    } else {
                        j6 = AbstractC0353y.p(parcel, readInt2);
                    }
                }
                AbstractC0353y.i(parcel, s7);
                return new l(i9, i10, j, j6);
            case 2:
                int s8 = AbstractC0353y.s(parcel);
                int i11 = 0;
                boolean z12 = false;
                int i12 = 0;
                U2.m mVar = null;
                WorkSource workSource = new WorkSource();
                long j7 = Long.MAX_VALUE;
                long j8 = Long.MAX_VALUE;
                int i13 = 102;
                while (parcel.dataPosition() < s8) {
                    int readInt3 = parcel.readInt();
                    switch ((char) readInt3) {
                        case 1:
                            j7 = AbstractC0353y.p(parcel, readInt3);
                            break;
                        case 2:
                            i11 = AbstractC0353y.o(parcel, readInt3);
                            break;
                        case 3:
                            i13 = AbstractC0353y.o(parcel, readInt3);
                            break;
                        case 4:
                            j8 = AbstractC0353y.p(parcel, readInt3);
                            break;
                        case 5:
                            z12 = AbstractC0353y.j(parcel, readInt3);
                            break;
                        case 6:
                            workSource = (WorkSource) AbstractC0353y.e(parcel, readInt3, WorkSource.CREATOR);
                            break;
                        case 7:
                            i12 = AbstractC0353y.o(parcel, readInt3);
                            break;
                        case '\b':
                        default:
                            AbstractC0353y.r(parcel, readInt3);
                            break;
                        case '\t':
                            mVar = (U2.m) AbstractC0353y.e(parcel, readInt3, U2.m.CREATOR);
                            break;
                    }
                }
                AbstractC0353y.i(parcel, s8);
                return new C0703a(j7, i11, i13, j8, z12, i12, workSource, mVar);
            case 3:
                int s9 = AbstractC0353y.s(parcel);
                int i14 = 0;
                int i15 = 0;
                CameraPosition cameraPosition = null;
                Float f6 = null;
                Float f7 = null;
                LatLngBounds latLngBounds = null;
                Integer num = null;
                String str = null;
                byte b2 = -1;
                byte b4 = -1;
                byte b6 = -1;
                byte b7 = -1;
                byte b8 = -1;
                byte b9 = -1;
                byte b10 = -1;
                byte b11 = -1;
                byte b12 = -1;
                byte b13 = -1;
                byte b14 = -1;
                byte b15 = -1;
                while (parcel.dataPosition() < s9) {
                    int readInt4 = parcel.readInt();
                    switch ((char) readInt4) {
                        case 2:
                            b2 = AbstractC0353y.k(parcel, readInt4);
                            break;
                        case 3:
                            b4 = AbstractC0353y.k(parcel, readInt4);
                            break;
                        case 4:
                            i15 = AbstractC0353y.o(parcel, readInt4);
                            break;
                        case 5:
                            cameraPosition = (CameraPosition) AbstractC0353y.e(parcel, readInt4, CameraPosition.CREATOR);
                            break;
                        case 6:
                            b6 = AbstractC0353y.k(parcel, readInt4);
                            break;
                        case 7:
                            b7 = AbstractC0353y.k(parcel, readInt4);
                            break;
                        case '\b':
                            b8 = AbstractC0353y.k(parcel, readInt4);
                            break;
                        case '\t':
                            b9 = AbstractC0353y.k(parcel, readInt4);
                            break;
                        case '\n':
                            b10 = AbstractC0353y.k(parcel, readInt4);
                            break;
                        case 11:
                            b11 = AbstractC0353y.k(parcel, readInt4);
                            break;
                        case '\f':
                            b12 = AbstractC0353y.k(parcel, readInt4);
                            break;
                        case '\r':
                        case Build.API_LEVELS.API_22 /* 22 */:
                        default:
                            AbstractC0353y.r(parcel, readInt4);
                            break;
                        case 14:
                            b13 = AbstractC0353y.k(parcel, readInt4);
                            break;
                        case 15:
                            b14 = AbstractC0353y.k(parcel, readInt4);
                            break;
                        case 16:
                            f6 = AbstractC0353y.m(parcel, readInt4);
                            break;
                        case 17:
                            f7 = AbstractC0353y.m(parcel, readInt4);
                            break;
                        case IWLAN_VALUE:
                            latLngBounds = (LatLngBounds) AbstractC0353y.e(parcel, readInt4, LatLngBounds.CREATOR);
                            break;
                        case LTE_CA_VALUE:
                            b15 = AbstractC0353y.k(parcel, readInt4);
                            break;
                        case 20:
                            int q2 = AbstractC0353y.q(parcel, readInt4);
                            if (q2 != 0) {
                                AbstractC0353y.u(parcel, q2, 4);
                                num = Integer.valueOf(parcel.readInt());
                                break;
                            } else {
                                num = null;
                                break;
                            }
                        case Build.API_LEVELS.API_21 /* 21 */:
                            str = AbstractC0353y.f(parcel, readInt4);
                            break;
                        case Build.API_LEVELS.API_23 /* 23 */:
                            i14 = AbstractC0353y.o(parcel, readInt4);
                            break;
                    }
                }
                AbstractC0353y.i(parcel, s9);
                GoogleMapOptions googleMapOptions = new GoogleMapOptions();
                googleMapOptions.f7991U = -1;
                googleMapOptions.f8002f0 = null;
                googleMapOptions.f8003g0 = null;
                googleMapOptions.f8004h0 = null;
                googleMapOptions.f8006j0 = null;
                googleMapOptions.f8007k0 = null;
                googleMapOptions.f7989S = AbstractC0245f4.b(b2);
                googleMapOptions.f7990T = AbstractC0245f4.b(b4);
                googleMapOptions.f7991U = i15;
                googleMapOptions.f7992V = cameraPosition;
                googleMapOptions.f7993W = AbstractC0245f4.b(b6);
                googleMapOptions.f7994X = AbstractC0245f4.b(b7);
                googleMapOptions.f7995Y = AbstractC0245f4.b(b8);
                googleMapOptions.f7996Z = AbstractC0245f4.b(b9);
                googleMapOptions.f7997a0 = AbstractC0245f4.b(b10);
                googleMapOptions.f7998b0 = AbstractC0245f4.b(b11);
                googleMapOptions.f7999c0 = AbstractC0245f4.b(b12);
                googleMapOptions.f8000d0 = AbstractC0245f4.b(b13);
                googleMapOptions.f8001e0 = AbstractC0245f4.b(b14);
                googleMapOptions.f8002f0 = f6;
                googleMapOptions.f8003g0 = f7;
                googleMapOptions.f8004h0 = latLngBounds;
                googleMapOptions.f8005i0 = AbstractC0245f4.b(b15);
                googleMapOptions.f8006j0 = num;
                googleMapOptions.f8007k0 = str;
                googleMapOptions.f8008l0 = i14;
                return googleMapOptions;
            case 4:
                C1270d c1270d = new C1270d();
                IBinder readStrongBinder = parcel.readStrongBinder();
                int i16 = BinderC1269c.f8439d;
                if (readStrongBinder == null) {
                    c1267a = null;
                } else {
                    IInterface queryLocalInterface = readStrongBinder.queryLocalInterface(InterfaceC1268b.f8438b);
                    if (queryLocalInterface == null || !(queryLocalInterface instanceof InterfaceC1268b)) {
                        C1267a c1267a2 = new C1267a();
                        c1267a2.f8437c = readStrongBinder;
                        c1267a = c1267a2;
                    } else {
                        c1267a = (InterfaceC1268b) queryLocalInterface;
                    }
                }
                c1270d.f8441S = c1267a;
                return c1270d;
            case 5:
                float f8 = 0.0f;
                int s10 = AbstractC0353y.s(parcel);
                float f9 = 0.0f;
                float f10 = 0.0f;
                LatLng latLng = null;
                while (parcel.dataPosition() < s10) {
                    int readInt5 = parcel.readInt();
                    char c7 = (char) readInt5;
                    if (c7 == 2) {
                        latLng = (LatLng) AbstractC0353y.e(parcel, readInt5, LatLng.CREATOR);
                    } else if (c7 == 3) {
                        f10 = AbstractC0353y.l(parcel, readInt5);
                    } else if (c7 == 4) {
                        f8 = AbstractC0353y.l(parcel, readInt5);
                    } else if (c7 != 5) {
                        AbstractC0353y.r(parcel, readInt5);
                    } else {
                        f9 = AbstractC0353y.l(parcel, readInt5);
                    }
                }
                AbstractC0353y.i(parcel, s10);
                return new CameraPosition(latLng, f10, f8, f9);
            case 6:
                int s11 = AbstractC0353y.s(parcel);
                int i17 = 0;
                int i18 = 0;
                boolean z13 = false;
                float f11 = 0.0f;
                y yVar = null;
                while (parcel.dataPosition() < s11) {
                    int readInt6 = parcel.readInt();
                    char c8 = (char) readInt6;
                    if (c8 == 2) {
                        f11 = AbstractC0353y.l(parcel, readInt6);
                    } else if (c8 == 3) {
                        i17 = AbstractC0353y.o(parcel, readInt6);
                    } else if (c8 == 4) {
                        i18 = AbstractC0353y.o(parcel, readInt6);
                    } else if (c8 == 5) {
                        z13 = AbstractC0353y.j(parcel, readInt6);
                    } else if (c8 != 6) {
                        AbstractC0353y.r(parcel, readInt6);
                    } else {
                        yVar = (y) AbstractC0353y.e(parcel, readInt6, y.CREATOR);
                    }
                }
                AbstractC0353y.i(parcel, s11);
                return new z(f11, i17, i18, z13, yVar);
            case 7:
                int s12 = AbstractC0353y.s(parcel);
                z zVar = null;
                while (parcel.dataPosition() < s12) {
                    int readInt7 = parcel.readInt();
                    char c9 = (char) readInt7;
                    if (c9 == 2) {
                        zVar = (z) AbstractC0353y.e(parcel, readInt7, z.CREATOR);
                    } else if (c9 != 3) {
                        AbstractC0353y.r(parcel, readInt7);
                    } else {
                        AbstractC0353y.t(parcel, readInt7, 8);
                        d4 = parcel.readDouble();
                    }
                }
                AbstractC0353y.i(parcel, s12);
                return new C1304A(zVar, d4);
            case 8:
                int i19 = 0;
                int s13 = AbstractC0353y.s(parcel);
                byte[] bArr = null;
                while (parcel.dataPosition() < s13) {
                    int readInt8 = parcel.readInt();
                    char c10 = (char) readInt8;
                    if (c10 == 2) {
                        i5 = AbstractC0353y.o(parcel, readInt8);
                    } else if (c10 == 3) {
                        i19 = AbstractC0353y.o(parcel, readInt8);
                    } else if (c10 != 4) {
                        AbstractC0353y.r(parcel, readInt8);
                    } else {
                        bArr = AbstractC0353y.b(parcel, readInt8);
                    }
                }
                AbstractC0353y.i(parcel, s13);
                return new C1305B(bArr, i5, i19);
            case 9:
                int s14 = AbstractC0353y.s(parcel);
                boolean z14 = true;
                IBinder iBinder = null;
                float f12 = 0.0f;
                float f13 = 0.0f;
                while (parcel.dataPosition() < s14) {
                    int readInt9 = parcel.readInt();
                    char c11 = (char) readInt9;
                    if (c11 == 2) {
                        iBinder = AbstractC0353y.n(parcel, readInt9);
                    } else if (c11 == 3) {
                        z2 = AbstractC0353y.j(parcel, readInt9);
                    } else if (c11 == 4) {
                        f12 = AbstractC0353y.l(parcel, readInt9);
                    } else if (c11 == 5) {
                        z14 = AbstractC0353y.j(parcel, readInt9);
                    } else if (c11 != 6) {
                        AbstractC0353y.r(parcel, readInt9);
                    } else {
                        f13 = AbstractC0353y.l(parcel, readInt9);
                    }
                }
                AbstractC0353y.i(parcel, s14);
                D d6 = new D();
                d6.f8627T = true;
                d6.f8629V = true;
                d6.f8630W = 0.0f;
                int i20 = G.f8637e;
                if (iBinder == null) {
                    pVar = null;
                } else {
                    IInterface queryLocalInterface2 = iBinder.queryLocalInterface("com.google.android.gms.maps.model.internal.ITileProviderDelegate");
                    pVar = queryLocalInterface2 instanceof V2.q ? (V2.q) queryLocalInterface2 : new V2.p(iBinder, "com.google.android.gms.maps.model.internal.ITileProviderDelegate", 3);
                }
                d6.f8626S = pVar;
                d6.f8627T = z2;
                d6.f8628U = f12;
                d6.f8629V = z14;
                d6.f8630W = f13;
                return d6;
            case 10:
                int s15 = AbstractC0353y.s(parcel);
                LatLng latLng2 = null;
                LatLng latLng3 = null;
                LatLng latLng4 = null;
                LatLng latLng5 = null;
                LatLngBounds latLngBounds2 = null;
                while (parcel.dataPosition() < s15) {
                    int readInt10 = parcel.readInt();
                    char c12 = (char) readInt10;
                    if (c12 == 2) {
                        latLng2 = (LatLng) AbstractC0353y.e(parcel, readInt10, LatLng.CREATOR);
                    } else if (c12 == 3) {
                        latLng3 = (LatLng) AbstractC0353y.e(parcel, readInt10, LatLng.CREATOR);
                    } else if (c12 == 4) {
                        latLng4 = (LatLng) AbstractC0353y.e(parcel, readInt10, LatLng.CREATOR);
                    } else if (c12 == 5) {
                        latLng5 = (LatLng) AbstractC0353y.e(parcel, readInt10, LatLng.CREATOR);
                    } else if (c12 != 6) {
                        AbstractC0353y.r(parcel, readInt10);
                    } else {
                        latLngBounds2 = (LatLngBounds) AbstractC0353y.e(parcel, readInt10, LatLngBounds.CREATOR);
                    }
                }
                AbstractC0353y.i(parcel, s15);
                return new F(latLng2, latLng3, latLng4, latLng5, latLngBounds2);
            case 11:
                int s16 = AbstractC0353y.s(parcel);
                IBinder iBinder2 = null;
                Float f14 = null;
                while (parcel.dataPosition() < s16) {
                    int readInt11 = parcel.readInt();
                    char c13 = (char) readInt11;
                    if (c13 == 2) {
                        i8 = AbstractC0353y.o(parcel, readInt11);
                    } else if (c13 == 3) {
                        iBinder2 = AbstractC0353y.n(parcel, readInt11);
                    } else if (c13 != 4) {
                        AbstractC0353y.r(parcel, readInt11);
                    } else {
                        f14 = AbstractC0353y.m(parcel, readInt11);
                    }
                }
                AbstractC0353y.i(parcel, s16);
                return new C1310e(i8, iBinder2 == null ? null : new C1308c(O2.b.M(iBinder2)), f14);
            case 12:
                int s17 = AbstractC0353y.s(parcel);
                int i21 = 0;
                boolean z15 = false;
                boolean z16 = false;
                int i22 = 0;
                float f15 = 0.0f;
                float f16 = 0.0f;
                ArrayList arrayList = null;
                LatLng latLng6 = null;
                while (parcel.dataPosition() < s17) {
                    int readInt12 = parcel.readInt();
                    switch ((char) readInt12) {
                        case 2:
                            latLng6 = (LatLng) AbstractC0353y.e(parcel, readInt12, LatLng.CREATOR);
                            break;
                        case 3:
                            AbstractC0353y.t(parcel, readInt12, 8);
                            d4 = parcel.readDouble();
                            break;
                        case 4:
                            f16 = AbstractC0353y.l(parcel, readInt12);
                            break;
                        case 5:
                            i22 = AbstractC0353y.o(parcel, readInt12);
                            break;
                        case 6:
                            i21 = AbstractC0353y.o(parcel, readInt12);
                            break;
                        case 7:
                            f15 = AbstractC0353y.l(parcel, readInt12);
                            break;
                        case '\b':
                            z15 = AbstractC0353y.j(parcel, readInt12);
                            break;
                        case '\t':
                            z16 = AbstractC0353y.j(parcel, readInt12);
                            break;
                        case '\n':
                            arrayList = AbstractC0353y.h(parcel, readInt12, e3.q.CREATOR);
                            break;
                        default:
                            AbstractC0353y.r(parcel, readInt12);
                            break;
                    }
                }
                AbstractC0353y.i(parcel, s17);
                C1312g c1312g = new C1312g();
                c1312g.f8646S = latLng6;
                c1312g.f8647T = d4;
                c1312g.f8648U = f16;
                c1312g.f8649V = i22;
                c1312g.f8650W = i21;
                c1312g.f8651X = f15;
                c1312g.f8652Y = z15;
                c1312g.f8653Z = z16;
                c1312g.f8654a0 = arrayList;
                return c1312g;
            case 13:
                int s18 = AbstractC0353y.s(parcel);
                int i23 = 0;
                int i24 = 0;
                String str2 = null;
                IBinder iBinder3 = null;
                while (parcel.dataPosition() < s18) {
                    int readInt13 = parcel.readInt();
                    char c14 = (char) readInt13;
                    if (c14 == 2) {
                        str2 = AbstractC0353y.f(parcel, readInt13);
                    } else if (c14 == 3) {
                        iBinder3 = AbstractC0353y.n(parcel, readInt13);
                    } else if (c14 == 4) {
                        i24 = AbstractC0353y.o(parcel, readInt13);
                    } else if (c14 != 5) {
                        AbstractC0353y.r(parcel, readInt13);
                    } else {
                        i23 = AbstractC0353y.o(parcel, readInt13);
                    }
                }
                AbstractC0353y.i(parcel, s18);
                e3.r rVar = new e3.r();
                rVar.f8700U = -5041134;
                rVar.f8701V = -16777216;
                rVar.f8698S = str2;
                rVar.f8699T = iBinder3 == null ? null : new C1308c(O2.b.M(iBinder3));
                rVar.f8700U = i24;
                rVar.f8701V = i23;
                return rVar;
            case 14:
                int s19 = AbstractC0353y.s(parcel);
                boolean z17 = false;
                boolean z18 = false;
                LatLng latLng7 = null;
                LatLngBounds latLngBounds3 = null;
                float f17 = 0.0f;
                float f18 = 0.0f;
                float f19 = 0.0f;
                float f20 = 0.0f;
                float f21 = 0.0f;
                float f22 = 0.0f;
                float f23 = 0.0f;
                IBinder iBinder4 = null;
                while (parcel.dataPosition() < s19) {
                    int readInt14 = parcel.readInt();
                    switch ((char) readInt14) {
                        case 2:
                            iBinder4 = AbstractC0353y.n(parcel, readInt14);
                            break;
                        case 3:
                            latLng7 = (LatLng) AbstractC0353y.e(parcel, readInt14, LatLng.CREATOR);
                            break;
                        case 4:
                            f17 = AbstractC0353y.l(parcel, readInt14);
                            break;
                        case 5:
                            f18 = AbstractC0353y.l(parcel, readInt14);
                            break;
                        case 6:
                            latLngBounds3 = (LatLngBounds) AbstractC0353y.e(parcel, readInt14, LatLngBounds.CREATOR);
                            break;
                        case 7:
                            f19 = AbstractC0353y.l(parcel, readInt14);
                            break;
                        case '\b':
                            f20 = AbstractC0353y.l(parcel, readInt14);
                            break;
                        case '\t':
                            z17 = AbstractC0353y.j(parcel, readInt14);
                            break;
                        case '\n':
                            f21 = AbstractC0353y.l(parcel, readInt14);
                            break;
                        case 11:
                            f22 = AbstractC0353y.l(parcel, readInt14);
                            break;
                        case '\f':
                            f23 = AbstractC0353y.l(parcel, readInt14);
                            break;
                        case '\r':
                            z18 = AbstractC0353y.j(parcel, readInt14);
                            break;
                        default:
                            AbstractC0353y.r(parcel, readInt14);
                            break;
                    }
                }
                AbstractC0353y.i(parcel, s19);
                e3.l lVar = new e3.l();
                lVar.f8667Z = true;
                lVar.f8668a0 = 0.0f;
                lVar.f8669b0 = 0.5f;
                lVar.f8670c0 = 0.5f;
                lVar.f8671d0 = false;
                lVar.f8660S = new C1308c(O2.b.M(iBinder4));
                lVar.f8661T = latLng7;
                lVar.f8662U = f17;
                lVar.f8663V = f18;
                lVar.f8664W = latLngBounds3;
                lVar.f8665X = f19;
                lVar.f8666Y = f20;
                lVar.f8667Z = z17;
                lVar.f8668a0 = f21;
                lVar.f8669b0 = f22;
                lVar.f8670c0 = f23;
                lVar.f8671d0 = z18;
                return lVar;
            case 15:
                int s20 = AbstractC0353y.s(parcel);
                LatLng latLng8 = null;
                LatLng latLng9 = null;
                while (parcel.dataPosition() < s20) {
                    int readInt15 = parcel.readInt();
                    char c15 = (char) readInt15;
                    if (c15 == 2) {
                        latLng9 = (LatLng) AbstractC0353y.e(parcel, readInt15, LatLng.CREATOR);
                    } else if (c15 != 3) {
                        AbstractC0353y.r(parcel, readInt15);
                    } else {
                        latLng8 = (LatLng) AbstractC0353y.e(parcel, readInt15, LatLng.CREATOR);
                    }
                }
                AbstractC0353y.i(parcel, s20);
                return new LatLngBounds(latLng9, latLng8);
            case 16:
                int s21 = AbstractC0353y.s(parcel);
                double d7 = 0.0d;
                while (parcel.dataPosition() < s21) {
                    int readInt16 = parcel.readInt();
                    char c16 = (char) readInt16;
                    if (c16 == 2) {
                        AbstractC0353y.t(parcel, readInt16, 8);
                        d4 = parcel.readDouble();
                    } else if (c16 != 3) {
                        AbstractC0353y.r(parcel, readInt16);
                    } else {
                        AbstractC0353y.t(parcel, readInt16, 8);
                        d7 = parcel.readDouble();
                    }
                }
                AbstractC0353y.i(parcel, s21);
                return new LatLng(d4, d7);
            case 17:
                int s22 = AbstractC0353y.s(parcel);
                String str3 = null;
                while (parcel.dataPosition() < s22) {
                    int readInt17 = parcel.readInt();
                    if (((char) readInt17) != 2) {
                        AbstractC0353y.r(parcel, readInt17);
                    } else {
                        str3 = AbstractC0353y.f(parcel, readInt17);
                    }
                }
                AbstractC0353y.i(parcel, s22);
                return new e3.n(str3);
            case IWLAN_VALUE:
                int s23 = AbstractC0353y.s(parcel);
                float f24 = 0.5f;
                float f25 = 1.0f;
                boolean z19 = false;
                boolean z20 = false;
                boolean z21 = false;
                int i25 = 0;
                int i26 = 0;
                LatLng latLng10 = null;
                String str4 = null;
                String str5 = null;
                IBinder iBinder5 = null;
                float f26 = 0.0f;
                float f27 = 0.0f;
                IBinder iBinder6 = null;
                float f28 = 0.0f;
                float f29 = 0.0f;
                float f30 = 0.0f;
                String str6 = null;
                while (parcel.dataPosition() < s23) {
                    int readInt18 = parcel.readInt();
                    switch ((char) readInt18) {
                        case 2:
                            latLng10 = (LatLng) AbstractC0353y.e(parcel, readInt18, LatLng.CREATOR);
                            break;
                        case 3:
                            str4 = AbstractC0353y.f(parcel, readInt18);
                            break;
                        case 4:
                            str5 = AbstractC0353y.f(parcel, readInt18);
                            break;
                        case 5:
                            iBinder5 = AbstractC0353y.n(parcel, readInt18);
                            break;
                        case 6:
                            f26 = AbstractC0353y.l(parcel, readInt18);
                            break;
                        case 7:
                            f27 = AbstractC0353y.l(parcel, readInt18);
                            break;
                        case '\b':
                            z19 = AbstractC0353y.j(parcel, readInt18);
                            break;
                        case '\t':
                            z20 = AbstractC0353y.j(parcel, readInt18);
                            break;
                        case '\n':
                            z21 = AbstractC0353y.j(parcel, readInt18);
                            break;
                        case 11:
                            f28 = AbstractC0353y.l(parcel, readInt18);
                            break;
                        case '\f':
                            f24 = AbstractC0353y.l(parcel, readInt18);
                            break;
                        case '\r':
                            f29 = AbstractC0353y.l(parcel, readInt18);
                            break;
                        case 14:
                            f25 = AbstractC0353y.l(parcel, readInt18);
                            break;
                        case 15:
                            f30 = AbstractC0353y.l(parcel, readInt18);
                            break;
                        case 16:
                        default:
                            AbstractC0353y.r(parcel, readInt18);
                            break;
                        case 17:
                            i25 = AbstractC0353y.o(parcel, readInt18);
                            break;
                        case IWLAN_VALUE:
                            iBinder6 = AbstractC0353y.n(parcel, readInt18);
                            break;
                        case LTE_CA_VALUE:
                            i26 = AbstractC0353y.o(parcel, readInt18);
                            break;
                        case 20:
                            str6 = AbstractC0353y.f(parcel, readInt18);
                            break;
                    }
                }
                AbstractC0353y.i(parcel, s23);
                e3.p pVar2 = new e3.p();
                pVar2.f8682W = 0.5f;
                pVar2.f8683X = 1.0f;
                pVar2.f8685Z = true;
                pVar2.f8686a0 = false;
                pVar2.f8687b0 = 0.0f;
                pVar2.f8688c0 = 0.5f;
                pVar2.f8689d0 = 0.0f;
                pVar2.f8690e0 = 1.0f;
                pVar2.f8692g0 = 0;
                pVar2.f8678S = latLng10;
                pVar2.f8679T = str4;
                pVar2.f8680U = str5;
                if (iBinder5 == null) {
                    pVar2.f8681V = null;
                } else {
                    pVar2.f8681V = new C1308c(O2.b.M(iBinder5));
                }
                pVar2.f8682W = f26;
                pVar2.f8683X = f27;
                pVar2.f8684Y = z19;
                pVar2.f8685Z = z20;
                pVar2.f8686a0 = z21;
                pVar2.f8687b0 = f28;
                pVar2.f8688c0 = f24;
                pVar2.f8689d0 = f29;
                pVar2.f8690e0 = f25;
                pVar2.f8691f0 = f30;
                pVar2.f8694i0 = i26;
                pVar2.f8692g0 = i25;
                O2.a M5 = O2.b.M(iBinder6);
                pVar2.f8693h0 = M5 == null ? null : (View) O2.b.N(M5);
                pVar2.f8695j0 = str6;
                return pVar2;
            case LTE_CA_VALUE:
                int s24 = AbstractC0353y.s(parcel);
                Float f31 = null;
                while (parcel.dataPosition() < s24) {
                    int readInt19 = parcel.readInt();
                    char c17 = (char) readInt19;
                    if (c17 == 2) {
                        i7 = AbstractC0353y.o(parcel, readInt19);
                    } else if (c17 != 3) {
                        AbstractC0353y.r(parcel, readInt19);
                    } else {
                        f31 = AbstractC0353y.m(parcel, readInt19);
                    }
                }
                AbstractC0353y.i(parcel, s24);
                return new e3.q(i7, f31);
            case 20:
                int s25 = AbstractC0353y.s(parcel);
                int i27 = 0;
                e3.r rVar2 = null;
                while (parcel.dataPosition() < s25) {
                    int readInt20 = parcel.readInt();
                    char c18 = (char) readInt20;
                    if (c18 == 2) {
                        i6 = AbstractC0353y.o(parcel, readInt20);
                    } else if (c18 == 3) {
                        i27 = AbstractC0353y.o(parcel, readInt20);
                    } else if (c18 != 4) {
                        AbstractC0353y.r(parcel, readInt20);
                    } else {
                        rVar2 = (e3.r) AbstractC0353y.e(parcel, readInt20, e3.r.CREATOR);
                    }
                }
                AbstractC0353y.i(parcel, s25);
                return new s(i6, i27, rVar2);
            case Build.API_LEVELS.API_21 /* 21 */:
                int s26 = AbstractC0353y.s(parcel);
                int i28 = 0;
                boolean z22 = false;
                boolean z23 = false;
                boolean z24 = false;
                int i29 = 0;
                ArrayList arrayList2 = null;
                float f32 = 0.0f;
                float f33 = 0.0f;
                C1310e c1310e = null;
                C1310e c1310e2 = null;
                ArrayList arrayList3 = null;
                ArrayList arrayList4 = null;
                while (parcel.dataPosition() < s26) {
                    int readInt21 = parcel.readInt();
                    switch ((char) readInt21) {
                        case 2:
                            arrayList2 = AbstractC0353y.h(parcel, readInt21, LatLng.CREATOR);
                            break;
                        case 3:
                            f32 = AbstractC0353y.l(parcel, readInt21);
                            break;
                        case 4:
                            i28 = AbstractC0353y.o(parcel, readInt21);
                            break;
                        case 5:
                            f33 = AbstractC0353y.l(parcel, readInt21);
                            break;
                        case 6:
                            z22 = AbstractC0353y.j(parcel, readInt21);
                            break;
                        case 7:
                            z23 = AbstractC0353y.j(parcel, readInt21);
                            break;
                        case '\b':
                            z24 = AbstractC0353y.j(parcel, readInt21);
                            break;
                        case '\t':
                            c1310e = (C1310e) AbstractC0353y.e(parcel, readInt21, C1310e.CREATOR);
                            break;
                        case '\n':
                            c1310e2 = (C1310e) AbstractC0353y.e(parcel, readInt21, C1310e.CREATOR);
                            break;
                        case 11:
                            i29 = AbstractC0353y.o(parcel, readInt21);
                            break;
                        case '\f':
                            arrayList3 = AbstractC0353y.h(parcel, readInt21, e3.q.CREATOR);
                            break;
                        case '\r':
                            arrayList4 = AbstractC0353y.h(parcel, readInt21, C1304A.CREATOR);
                            break;
                        default:
                            AbstractC0353y.r(parcel, readInt21);
                            break;
                    }
                }
                AbstractC0353y.i(parcel, s26);
                return new w(arrayList2, f32, i28, f33, z22, z23, z24, c1310e, c1310e2, i29, arrayList3, arrayList4);
            case Build.API_LEVELS.API_22 /* 22 */:
                int s27 = AbstractC0353y.s(parcel);
                IBinder iBinder7 = null;
                while (parcel.dataPosition() < s27) {
                    int readInt22 = parcel.readInt();
                    if (((char) readInt22) != 2) {
                        AbstractC0353y.r(parcel, readInt22);
                    } else {
                        iBinder7 = AbstractC0353y.n(parcel, readInt22);
                    }
                }
                AbstractC0353y.i(parcel, s27);
                return new y(iBinder7);
            case Build.API_LEVELS.API_23 /* 23 */:
                kotlin.jvm.internal.l.f(parcel, "parcel");
                return new C1330a(parcel.readInt(), parcel.readInt() == 0 ? null : (Intent) Intent.CREATOR.createFromParcel(parcel));
            case 24:
                kotlin.jvm.internal.l.f(parcel, "inParcel");
                Parcelable readParcelable = parcel.readParcelable(IntentSender.class.getClassLoader());
                kotlin.jvm.internal.l.c(readParcelable);
                return new C1339j((IntentSender) readParcelable, (Intent) parcel.readParcelable(Intent.class.getClassLoader()), parcel.readInt(), parcel.readInt());
            case 25:
                return new ParcelImpl(parcel);
            case Build.API_LEVELS.API_26 /* 26 */:
                int s28 = AbstractC0353y.s(parcel);
                int i30 = 0;
                long j9 = 0;
                long j10 = 0;
                while (parcel.dataPosition() < s28) {
                    int readInt23 = parcel.readInt();
                    char c19 = (char) readInt23;
                    if (c19 == 1) {
                        j9 = AbstractC0353y.p(parcel, readInt23);
                    } else if (c19 == 2) {
                        i30 = AbstractC0353y.o(parcel, readInt23);
                    } else if (c19 != 3) {
                        AbstractC0353y.r(parcel, readInt23);
                    } else {
                        j10 = AbstractC0353y.p(parcel, readInt23);
                    }
                }
                AbstractC0353y.i(parcel, s28);
                return new C1356d(i30, j9, j10);
            case Build.API_LEVELS.API_27 /* 27 */:
                int s29 = AbstractC0353y.s(parcel);
                boolean z25 = false;
                String str7 = null;
                String str8 = null;
                Q1 q12 = null;
                long j11 = 0;
                String str9 = null;
                C1406u c1406u = null;
                long j12 = 0;
                C1406u c1406u2 = null;
                long j13 = 0;
                C1406u c1406u3 = null;
                while (parcel.dataPosition() < s29) {
                    int readInt24 = parcel.readInt();
                    switch ((char) readInt24) {
                        case 2:
                            str7 = AbstractC0353y.f(parcel, readInt24);
                            break;
                        case 3:
                            str8 = AbstractC0353y.f(parcel, readInt24);
                            break;
                        case 4:
                            q12 = (Q1) AbstractC0353y.e(parcel, readInt24, Q1.CREATOR);
                            break;
                        case 5:
                            j11 = AbstractC0353y.p(parcel, readInt24);
                            break;
                        case 6:
                            z25 = AbstractC0353y.j(parcel, readInt24);
                            break;
                        case 7:
                            str9 = AbstractC0353y.f(parcel, readInt24);
                            break;
                        case '\b':
                            c1406u = (C1406u) AbstractC0353y.e(parcel, readInt24, C1406u.CREATOR);
                            break;
                        case '\t':
                            j12 = AbstractC0353y.p(parcel, readInt24);
                            break;
                        case '\n':
                            c1406u2 = (C1406u) AbstractC0353y.e(parcel, readInt24, C1406u.CREATOR);
                            break;
                        case 11:
                            j13 = AbstractC0353y.p(parcel, readInt24);
                            break;
                        case '\f':
                            c1406u3 = (C1406u) AbstractC0353y.e(parcel, readInt24, C1406u.CREATOR);
                            break;
                        default:
                            AbstractC0353y.r(parcel, readInt24);
                            break;
                    }
                }
                AbstractC0353y.i(parcel, s29);
                return new C1359e(str7, str8, q12, j11, z25, str9, c1406u, j12, c1406u2, j13, c1406u3);
            case Build.API_LEVELS.API_28 /* 28 */:
                int s30 = AbstractC0353y.s(parcel);
                Bundle bundle = null;
                while (parcel.dataPosition() < s30) {
                    int readInt25 = parcel.readInt();
                    if (((char) readInt25) != 1) {
                        AbstractC0353y.r(parcel, readInt25);
                    } else {
                        bundle = AbstractC0353y.a(parcel, readInt25);
                    }
                }
                AbstractC0353y.i(parcel, s30);
                return new C1371i(bundle);
            default:
                int s31 = AbstractC0353y.s(parcel);
                Bundle bundle2 = null;
                while (parcel.dataPosition() < s31) {
                    int readInt26 = parcel.readInt();
                    if (((char) readInt26) != 2) {
                        AbstractC0353y.r(parcel, readInt26);
                    } else {
                        bundle2 = AbstractC0353y.a(parcel, readInt26);
                    }
                }
                AbstractC0353y.i(parcel, s31);
                return new C1403t(bundle2);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i5) {
        switch (this.f6377a) {
            case 0:
                return new i[i5];
            case 1:
                return new l[i5];
            case 2:
                return new C0703a[i5];
            case 3:
                return new GoogleMapOptions[i5];
            case 4:
                return new C1270d[i5];
            case 5:
                return new CameraPosition[i5];
            case 6:
                return new z[i5];
            case 7:
                return new C1304A[i5];
            case 8:
                return new C1305B[i5];
            case 9:
                return new D[i5];
            case 10:
                return new F[i5];
            case 11:
                return new C1310e[i5];
            case 12:
                return new C1312g[i5];
            case 13:
                return new e3.r[i5];
            case 14:
                return new e3.l[i5];
            case 15:
                return new LatLngBounds[i5];
            case 16:
                return new LatLng[i5];
            case 17:
                return new e3.n[i5];
            case IWLAN_VALUE:
                return new e3.p[i5];
            case LTE_CA_VALUE:
                return new e3.q[i5];
            case 20:
                return new s[i5];
            case Build.API_LEVELS.API_21 /* 21 */:
                return new w[i5];
            case Build.API_LEVELS.API_22 /* 22 */:
                return new y[i5];
            case Build.API_LEVELS.API_23 /* 23 */:
                return new C1330a[i5];
            case 24:
                return new C1339j[i5];
            case 25:
                return new ParcelImpl[i5];
            case Build.API_LEVELS.API_26 /* 26 */:
                return new C1356d[i5];
            case Build.API_LEVELS.API_27 /* 27 */:
                return new C1359e[i5];
            case Build.API_LEVELS.API_28 /* 28 */:
                return new C1371i[i5];
            default:
                return new C1403t[i5];
        }
    }
}
