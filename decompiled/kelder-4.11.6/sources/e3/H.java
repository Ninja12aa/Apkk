package e3;

import F2.C0130f;
import F2.C0131g;
import F2.C0132h;
import F2.C0138n;
import F2.C0140p;
import F2.C0141q;
import F2.C0142s;
import F2.K;
import H1.C0144a;
import H1.C0155l;
import H1.C0156m;
import H1.C0157n;
import H1.L;
import X2.AbstractC0353y;
import X2.AbstractC0359z;
import android.accounts.Account;
import android.app.PendingIntent;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.location.LocationRequest;
import com.google.android.gms.maps.model.LatLng;
import io.flutter.Build;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class H implements Parcelable.Creator {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8639a;

    public /* synthetic */ H(int i5) {
        this.f8639a = i5;
    }

    public static void a(C0132h c0132h, Parcel parcel, int i5) {
        int l6 = AbstractC0359z.l(parcel, 20293);
        AbstractC0359z.k(parcel, 1, 4);
        parcel.writeInt(c0132h.f1566S);
        AbstractC0359z.k(parcel, 2, 4);
        parcel.writeInt(c0132h.f1567T);
        AbstractC0359z.k(parcel, 3, 4);
        parcel.writeInt(c0132h.f1568U);
        AbstractC0359z.h(parcel, 4, c0132h.f1569V);
        AbstractC0359z.e(parcel, 5, c0132h.f1570W);
        AbstractC0359z.i(parcel, 6, c0132h.f1571X, i5);
        AbstractC0359z.a(parcel, 7, c0132h.f1572Y);
        AbstractC0359z.g(parcel, 8, c0132h.f1573Z, i5);
        AbstractC0359z.i(parcel, 10, c0132h.f1574a0, i5);
        AbstractC0359z.i(parcel, 11, c0132h.f1575b0, i5);
        AbstractC0359z.k(parcel, 12, 4);
        parcel.writeInt(c0132h.f1576c0 ? 1 : 0);
        AbstractC0359z.k(parcel, 13, 4);
        parcel.writeInt(c0132h.f1577d0);
        boolean z2 = c0132h.f1578e0;
        AbstractC0359z.k(parcel, 14, 4);
        parcel.writeInt(z2 ? 1 : 0);
        AbstractC0359z.h(parcel, 15, c0132h.f1579f0);
        AbstractC0359z.m(parcel, l6);
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel source) {
        switch (this.f8639a) {
            case 0:
                int s6 = AbstractC0353y.s(source);
                ArrayList arrayList = new ArrayList();
                float f6 = 0.0f;
                ArrayList arrayList2 = null;
                int i5 = 0;
                int i6 = 0;
                boolean z2 = false;
                boolean z6 = false;
                boolean z7 = false;
                int i7 = 0;
                float f7 = 0.0f;
                ArrayList arrayList3 = null;
                while (source.dataPosition() < s6) {
                    int readInt = source.readInt();
                    switch ((char) readInt) {
                        case 2:
                            arrayList3 = AbstractC0353y.h(source, readInt, LatLng.CREATOR);
                            break;
                        case 3:
                            ClassLoader classLoader = H.class.getClassLoader();
                            int q2 = AbstractC0353y.q(source, readInt);
                            int dataPosition = source.dataPosition();
                            if (q2 != 0) {
                                source.readList(arrayList, classLoader);
                                source.setDataPosition(dataPosition + q2);
                                break;
                            } else {
                                break;
                            }
                        case 4:
                            f6 = AbstractC0353y.l(source, readInt);
                            break;
                        case 5:
                            i5 = AbstractC0353y.o(source, readInt);
                            break;
                        case 6:
                            i6 = AbstractC0353y.o(source, readInt);
                            break;
                        case 7:
                            f7 = AbstractC0353y.l(source, readInt);
                            break;
                        case '\b':
                            z2 = AbstractC0353y.j(source, readInt);
                            break;
                        case '\t':
                            z6 = AbstractC0353y.j(source, readInt);
                            break;
                        case '\n':
                            z7 = AbstractC0353y.j(source, readInt);
                            break;
                        case 11:
                            i7 = AbstractC0353y.o(source, readInt);
                            break;
                        case '\f':
                            arrayList2 = AbstractC0353y.h(source, readInt, q.CREATOR);
                            break;
                        default:
                            AbstractC0353y.r(source, readInt);
                            break;
                    }
                }
                AbstractC0353y.i(source, s6);
                return new u(arrayList3, arrayList, f6, i5, i6, f7, z2, z6, z7, i7, arrayList2);
            case 1:
                int s7 = AbstractC0353y.s(source);
                PendingIntent pendingIntent = null;
                String str = null;
                Integer num = null;
                int i8 = 0;
                int i9 = 0;
                while (source.dataPosition() < s7) {
                    int readInt2 = source.readInt();
                    char c6 = (char) readInt2;
                    if (c6 == 1) {
                        i8 = AbstractC0353y.o(source, readInt2);
                    } else if (c6 == 2) {
                        i9 = AbstractC0353y.o(source, readInt2);
                    } else if (c6 == 3) {
                        pendingIntent = (PendingIntent) AbstractC0353y.e(source, readInt2, PendingIntent.CREATOR);
                    } else if (c6 == 4) {
                        str = AbstractC0353y.f(source, readInt2);
                    } else if (c6 != 5) {
                        AbstractC0353y.r(source, readInt2);
                    } else {
                        int q6 = AbstractC0353y.q(source, readInt2);
                        if (q6 == 0) {
                            num = null;
                        } else {
                            AbstractC0353y.u(source, q6, 4);
                            num = Integer.valueOf(source.readInt());
                        }
                    }
                }
                AbstractC0353y.i(source, s7);
                return new C2.b(i8, i9, pendingIntent, str, num);
            case 2:
                int s8 = AbstractC0353y.s(source);
                int i10 = 0;
                boolean z8 = false;
                long j = -1;
                String str2 = null;
                while (source.dataPosition() < s8) {
                    int readInt3 = source.readInt();
                    char c7 = (char) readInt3;
                    if (c7 == 1) {
                        str2 = AbstractC0353y.f(source, readInt3);
                    } else if (c7 == 2) {
                        i10 = AbstractC0353y.o(source, readInt3);
                    } else if (c7 == 3) {
                        j = AbstractC0353y.p(source, readInt3);
                    } else if (c7 != 4) {
                        AbstractC0353y.r(source, readInt3);
                    } else {
                        z8 = AbstractC0353y.j(source, readInt3);
                    }
                }
                AbstractC0353y.i(source, s8);
                return new C2.d(str2, i10, j, z8);
            case 3:
                int s9 = AbstractC0353y.s(source);
                long j6 = -1;
                int i11 = 0;
                int i12 = 0;
                boolean z9 = false;
                String str3 = null;
                while (source.dataPosition() < s9) {
                    int readInt4 = source.readInt();
                    char c8 = (char) readInt4;
                    if (c8 == 1) {
                        z9 = AbstractC0353y.j(source, readInt4);
                    } else if (c8 == 2) {
                        str3 = AbstractC0353y.f(source, readInt4);
                    } else if (c8 == 3) {
                        i11 = AbstractC0353y.o(source, readInt4);
                    } else if (c8 == 4) {
                        i12 = AbstractC0353y.o(source, readInt4);
                    } else if (c8 != 5) {
                        AbstractC0353y.r(source, readInt4);
                    } else {
                        j6 = AbstractC0353y.p(source, readInt4);
                    }
                }
                AbstractC0353y.i(source, s9);
                return new C2.t(i11, i12, j6, str3, z9);
            case 4:
                int s10 = AbstractC0353y.s(source);
                String str4 = null;
                int i13 = 0;
                while (source.dataPosition() < s10) {
                    int readInt5 = source.readInt();
                    char c9 = (char) readInt5;
                    if (c9 == 1) {
                        i13 = AbstractC0353y.o(source, readInt5);
                    } else if (c9 != 2) {
                        AbstractC0353y.r(source, readInt5);
                    } else {
                        str4 = AbstractC0353y.f(source, readInt5);
                    }
                }
                AbstractC0353y.i(source, s10);
                return new Scope(i13, str4);
            case 5:
                int s11 = AbstractC0353y.s(source);
                String str5 = null;
                C2.b bVar = null;
                int i14 = 0;
                PendingIntent pendingIntent2 = null;
                while (source.dataPosition() < s11) {
                    int readInt6 = source.readInt();
                    char c10 = (char) readInt6;
                    if (c10 == 1) {
                        i14 = AbstractC0353y.o(source, readInt6);
                    } else if (c10 == 2) {
                        str5 = AbstractC0353y.f(source, readInt6);
                    } else if (c10 == 3) {
                        pendingIntent2 = (PendingIntent) AbstractC0353y.e(source, readInt6, PendingIntent.CREATOR);
                    } else if (c10 != 4) {
                        AbstractC0353y.r(source, readInt6);
                    } else {
                        bVar = (C2.b) AbstractC0353y.e(source, readInt6, C2.b.CREATOR);
                    }
                }
                AbstractC0353y.i(source, s11);
                return new Status(i14, str5, pendingIntent2, bVar);
            case 6:
                int s12 = AbstractC0353y.s(source);
                String str6 = null;
                int i15 = 0;
                while (source.dataPosition() < s12) {
                    int readInt7 = source.readInt();
                    char c11 = (char) readInt7;
                    if (c11 == 1) {
                        i15 = AbstractC0353y.o(source, readInt7);
                    } else if (c11 != 2) {
                        AbstractC0353y.r(source, readInt7);
                    } else {
                        str6 = AbstractC0353y.f(source, readInt7);
                    }
                }
                AbstractC0353y.i(source, s12);
                return new C0130f(i15, str6);
            case 7:
                int s13 = AbstractC0353y.s(source);
                ArrayList arrayList4 = null;
                int i16 = 0;
                while (source.dataPosition() < s13) {
                    int readInt8 = source.readInt();
                    char c12 = (char) readInt8;
                    if (c12 == 1) {
                        i16 = AbstractC0353y.o(source, readInt8);
                    } else if (c12 != 2) {
                        AbstractC0353y.r(source, readInt8);
                    } else {
                        arrayList4 = AbstractC0353y.h(source, readInt8, C0138n.CREATOR);
                    }
                }
                AbstractC0353y.i(source, s13);
                return new C0141q(arrayList4, i16);
            case 8:
                int s14 = AbstractC0353y.s(source);
                int i17 = 0;
                int i18 = 0;
                boolean z10 = false;
                long j7 = 0;
                String str7 = null;
                while (source.dataPosition() < s14) {
                    int readInt9 = source.readInt();
                    char c13 = (char) readInt9;
                    if (c13 == 1) {
                        i17 = AbstractC0353y.o(source, readInt9);
                    } else if (c13 == 2) {
                        str7 = AbstractC0353y.f(source, readInt9);
                    } else if (c13 == 3) {
                        j7 = AbstractC0353y.p(source, readInt9);
                    } else if (c13 == 4) {
                        i18 = AbstractC0353y.o(source, readInt9);
                    } else if (c13 != 5) {
                        AbstractC0353y.r(source, readInt9);
                    } else {
                        z10 = AbstractC0353y.j(source, readInt9);
                    }
                }
                AbstractC0353y.i(source, s14);
                return new C0142s(i17, i18, j7, str7, z10);
            case 9:
                int s15 = AbstractC0353y.s(source);
                int i19 = -1;
                int i20 = 0;
                int i21 = 0;
                int i22 = 0;
                int i23 = 0;
                String str8 = null;
                String str9 = null;
                long j8 = 0;
                long j9 = 0;
                while (source.dataPosition() < s15) {
                    int readInt10 = source.readInt();
                    switch ((char) readInt10) {
                        case 1:
                            i20 = AbstractC0353y.o(source, readInt10);
                            break;
                        case 2:
                            i21 = AbstractC0353y.o(source, readInt10);
                            break;
                        case 3:
                            i22 = AbstractC0353y.o(source, readInt10);
                            break;
                        case 4:
                            j8 = AbstractC0353y.p(source, readInt10);
                            break;
                        case 5:
                            j9 = AbstractC0353y.p(source, readInt10);
                            break;
                        case 6:
                            str8 = AbstractC0353y.f(source, readInt10);
                            break;
                        case 7:
                            str9 = AbstractC0353y.f(source, readInt10);
                            break;
                        case '\b':
                            i23 = AbstractC0353y.o(source, readInt10);
                            break;
                        case '\t':
                            i19 = AbstractC0353y.o(source, readInt10);
                            break;
                        default:
                            AbstractC0353y.r(source, readInt10);
                            break;
                    }
                }
                AbstractC0353y.i(source, s15);
                return new C0138n(i20, i21, i22, j8, j9, str8, str9, i23, i19);
            case 10:
                int s16 = AbstractC0353y.s(source);
                Account account = null;
                int i24 = 0;
                int i25 = 0;
                GoogleSignInAccount googleSignInAccount = null;
                while (source.dataPosition() < s16) {
                    int readInt11 = source.readInt();
                    char c14 = (char) readInt11;
                    if (c14 == 1) {
                        i24 = AbstractC0353y.o(source, readInt11);
                    } else if (c14 == 2) {
                        account = (Account) AbstractC0353y.e(source, readInt11, Account.CREATOR);
                    } else if (c14 == 3) {
                        i25 = AbstractC0353y.o(source, readInt11);
                    } else if (c14 != 4) {
                        AbstractC0353y.r(source, readInt11);
                    } else {
                        googleSignInAccount = (GoogleSignInAccount) AbstractC0353y.e(source, readInt11, GoogleSignInAccount.CREATOR);
                    }
                }
                AbstractC0353y.i(source, s16);
                return new F2.v(i24, account, i25, googleSignInAccount);
            case 11:
                int s17 = AbstractC0353y.s(source);
                int i26 = 0;
                boolean z11 = false;
                boolean z12 = false;
                IBinder iBinder = null;
                C2.b bVar2 = null;
                while (source.dataPosition() < s17) {
                    int readInt12 = source.readInt();
                    char c15 = (char) readInt12;
                    if (c15 == 1) {
                        i26 = AbstractC0353y.o(source, readInt12);
                    } else if (c15 == 2) {
                        iBinder = AbstractC0353y.n(source, readInt12);
                    } else if (c15 == 3) {
                        bVar2 = (C2.b) AbstractC0353y.e(source, readInt12, C2.b.CREATOR);
                    } else if (c15 == 4) {
                        z11 = AbstractC0353y.j(source, readInt12);
                    } else if (c15 != 5) {
                        AbstractC0353y.r(source, readInt12);
                    } else {
                        z12 = AbstractC0353y.j(source, readInt12);
                    }
                }
                AbstractC0353y.i(source, s17);
                return new F2.w(i26, iBinder, bVar2, z11, z12);
            case 12:
                int s18 = AbstractC0353y.s(source);
                int i27 = 0;
                boolean z13 = false;
                boolean z14 = false;
                int i28 = 0;
                int i29 = 0;
                while (source.dataPosition() < s18) {
                    int readInt13 = source.readInt();
                    char c16 = (char) readInt13;
                    if (c16 == 1) {
                        i27 = AbstractC0353y.o(source, readInt13);
                    } else if (c16 == 2) {
                        z13 = AbstractC0353y.j(source, readInt13);
                    } else if (c16 == 3) {
                        z14 = AbstractC0353y.j(source, readInt13);
                    } else if (c16 == 4) {
                        i28 = AbstractC0353y.o(source, readInt13);
                    } else if (c16 != 5) {
                        AbstractC0353y.r(source, readInt13);
                    } else {
                        i29 = AbstractC0353y.o(source, readInt13);
                    }
                }
                AbstractC0353y.i(source, s18);
                return new C0140p(i27, z13, z14, i28, i29);
            case 13:
                int s19 = AbstractC0353y.s(source);
                Bundle bundle = null;
                C0131g c0131g = null;
                int i30 = 0;
                C2.d[] dVarArr = null;
                while (source.dataPosition() < s19) {
                    int readInt14 = source.readInt();
                    char c17 = (char) readInt14;
                    if (c17 == 1) {
                        bundle = AbstractC0353y.a(source, readInt14);
                    } else if (c17 == 2) {
                        dVarArr = (C2.d[]) AbstractC0353y.g(source, readInt14, C2.d.CREATOR);
                    } else if (c17 == 3) {
                        i30 = AbstractC0353y.o(source, readInt14);
                    } else if (c17 != 4) {
                        AbstractC0353y.r(source, readInt14);
                    } else {
                        c0131g = (C0131g) AbstractC0353y.e(source, readInt14, C0131g.CREATOR);
                    }
                }
                AbstractC0353y.i(source, s19);
                K k6 = new K();
                k6.f1504S = bundle;
                k6.f1505T = dVarArr;
                k6.f1506U = i30;
                k6.f1507V = c0131g;
                return k6;
            case 14:
                int s20 = AbstractC0353y.s(source);
                C0140p c0140p = null;
                int[] iArr = null;
                int[] iArr2 = null;
                boolean z15 = false;
                boolean z16 = false;
                int i31 = 0;
                while (source.dataPosition() < s20) {
                    int readInt15 = source.readInt();
                    switch ((char) readInt15) {
                        case 1:
                            c0140p = (C0140p) AbstractC0353y.e(source, readInt15, C0140p.CREATOR);
                            break;
                        case 2:
                            z15 = AbstractC0353y.j(source, readInt15);
                            break;
                        case 3:
                            z16 = AbstractC0353y.j(source, readInt15);
                            break;
                        case 4:
                            iArr = AbstractC0353y.d(source, readInt15);
                            break;
                        case 5:
                            i31 = AbstractC0353y.o(source, readInt15);
                            break;
                        case 6:
                            iArr2 = AbstractC0353y.d(source, readInt15);
                            break;
                        default:
                            AbstractC0353y.r(source, readInt15);
                            break;
                    }
                }
                AbstractC0353y.i(source, s20);
                return new C0131g(c0140p, z15, z16, iArr, i31, iArr2);
            case 15:
                int s21 = AbstractC0353y.s(source);
                Scope[] scopeArr = C0132h.f1564g0;
                Bundle bundle2 = new Bundle();
                C2.d[] dVarArr2 = C0132h.f1565h0;
                C2.d[] dVarArr3 = dVarArr2;
                String str10 = null;
                IBinder iBinder2 = null;
                Account account2 = null;
                String str11 = null;
                int i32 = 0;
                int i33 = 0;
                int i34 = 0;
                boolean z17 = false;
                int i35 = 0;
                boolean z18 = false;
                while (source.dataPosition() < s21) {
                    int readInt16 = source.readInt();
                    switch ((char) readInt16) {
                        case 1:
                            i32 = AbstractC0353y.o(source, readInt16);
                            break;
                        case 2:
                            i33 = AbstractC0353y.o(source, readInt16);
                            break;
                        case 3:
                            i34 = AbstractC0353y.o(source, readInt16);
                            break;
                        case 4:
                            str10 = AbstractC0353y.f(source, readInt16);
                            break;
                        case 5:
                            iBinder2 = AbstractC0353y.n(source, readInt16);
                            break;
                        case 6:
                            scopeArr = (Scope[]) AbstractC0353y.g(source, readInt16, Scope.CREATOR);
                            break;
                        case 7:
                            bundle2 = AbstractC0353y.a(source, readInt16);
                            break;
                        case '\b':
                            account2 = (Account) AbstractC0353y.e(source, readInt16, Account.CREATOR);
                            break;
                        case '\t':
                        default:
                            AbstractC0353y.r(source, readInt16);
                            break;
                        case '\n':
                            dVarArr2 = (C2.d[]) AbstractC0353y.g(source, readInt16, C2.d.CREATOR);
                            break;
                        case 11:
                            dVarArr3 = (C2.d[]) AbstractC0353y.g(source, readInt16, C2.d.CREATOR);
                            break;
                        case '\f':
                            z17 = AbstractC0353y.j(source, readInt16);
                            break;
                        case '\r':
                            i35 = AbstractC0353y.o(source, readInt16);
                            break;
                        case 14:
                            z18 = AbstractC0353y.j(source, readInt16);
                            break;
                        case 15:
                            str11 = AbstractC0353y.f(source, readInt16);
                            break;
                    }
                }
                AbstractC0353y.i(source, s21);
                return new C0132h(i32, i33, i34, str10, iBinder2, scopeArr, bundle2, account2, dVarArr2, dVarArr3, z17, i35, z18, str11);
            case 16:
                kotlin.jvm.internal.l.f(source, "source");
                return new C0144a(source);
            case 17:
                kotlin.jvm.internal.l.f(source, "source");
                return new C0155l(source);
            case IWLAN_VALUE:
                kotlin.jvm.internal.l.f(source, "source");
                return new C0156m(source);
            case LTE_CA_VALUE:
                kotlin.jvm.internal.l.f(source, "source");
                return new C0157n(source);
            case 20:
                kotlin.jvm.internal.l.f(source, "parcel");
                return new H1.t(source.readInt(), source.readInt(), source.readInt(), source.readString(), source.readString(), source.readString(), source.readString(), null, null, false);
            case Build.API_LEVELS.API_21 /* 21 */:
                kotlin.jvm.internal.l.f(source, "source");
                return new H1.D(source);
            case Build.API_LEVELS.API_22 /* 22 */:
                kotlin.jvm.internal.l.f(source, "source");
                return new L(source);
            case Build.API_LEVELS.API_23 /* 23 */:
                int s22 = AbstractC0353y.s(source);
                boolean z19 = false;
                int i36 = 0;
                while (source.dataPosition() < s22) {
                    int readInt17 = source.readInt();
                    char c18 = (char) readInt17;
                    if (c18 == 1) {
                        z19 = AbstractC0353y.j(source, readInt17);
                    } else if (c18 != 2) {
                        AbstractC0353y.r(source, readInt17);
                    } else {
                        i36 = AbstractC0353y.o(source, readInt17);
                    }
                }
                AbstractC0353y.i(source, s22);
                return new I2.a(i36, z19);
            case 24:
                int s23 = AbstractC0353y.s(source);
                PendingIntent pendingIntent3 = null;
                while (source.dataPosition() < s23) {
                    int readInt18 = source.readInt();
                    if (((char) readInt18) != 1) {
                        AbstractC0353y.r(source, readInt18);
                    } else {
                        pendingIntent3 = (PendingIntent) AbstractC0353y.e(source, readInt18, PendingIntent.CREATOR);
                    }
                }
                AbstractC0353y.i(source, s23);
                return new I2.b(pendingIntent3);
            case 25:
                int s24 = AbstractC0353y.s(source);
                int i37 = 0;
                boolean z20 = false;
                while (source.dataPosition() < s24) {
                    int readInt19 = source.readInt();
                    char c19 = (char) readInt19;
                    if (c19 == 1) {
                        i37 = AbstractC0353y.o(source, readInt19);
                    } else if (c19 != 2) {
                        AbstractC0353y.r(source, readInt19);
                    } else {
                        z20 = AbstractC0353y.j(source, readInt19);
                    }
                }
                AbstractC0353y.i(source, s24);
                return new I2.c(i37, z20);
            case Build.API_LEVELS.API_26 /* 26 */:
                int s25 = AbstractC0353y.s(source);
                ArrayList arrayList5 = null;
                String str12 = null;
                boolean z21 = false;
                String str13 = null;
                while (source.dataPosition() < s25) {
                    int readInt20 = source.readInt();
                    char c20 = (char) readInt20;
                    if (c20 == 1) {
                        arrayList5 = AbstractC0353y.h(source, readInt20, C2.d.CREATOR);
                    } else if (c20 == 2) {
                        z21 = AbstractC0353y.j(source, readInt20);
                    } else if (c20 == 3) {
                        str13 = AbstractC0353y.f(source, readInt20);
                    } else if (c20 != 4) {
                        AbstractC0353y.r(source, readInt20);
                    } else {
                        str12 = AbstractC0353y.f(source, readInt20);
                    }
                }
                AbstractC0353y.i(source, s25);
                return new J2.a(arrayList5, z21, str13, str12);
            case Build.API_LEVELS.API_27 /* 27 */:
                int s26 = AbstractC0353y.s(source);
                IBinder iBinder3 = null;
                IBinder iBinder4 = null;
                PendingIntent pendingIntent4 = null;
                String str14 = null;
                int i38 = 0;
                while (source.dataPosition() < s26) {
                    int readInt21 = source.readInt();
                    char c21 = (char) readInt21;
                    if (c21 == 1) {
                        i38 = AbstractC0353y.o(source, readInt21);
                    } else if (c21 == 2) {
                        iBinder3 = AbstractC0353y.n(source, readInt21);
                    } else if (c21 == 3) {
                        iBinder4 = AbstractC0353y.n(source, readInt21);
                    } else if (c21 == 4) {
                        pendingIntent4 = (PendingIntent) AbstractC0353y.e(source, readInt21, PendingIntent.CREATOR);
                    } else if (c21 != 6) {
                        AbstractC0353y.r(source, readInt21);
                    } else {
                        str14 = AbstractC0353y.f(source, readInt21);
                    }
                }
                AbstractC0353y.i(source, s26);
                return new U2.o(i38, iBinder3, iBinder4, pendingIntent4, str14);
            case Build.API_LEVELS.API_28 /* 28 */:
                int s27 = AbstractC0353y.s(source);
                long j10 = Long.MAX_VALUE;
                LocationRequest locationRequest = null;
                ArrayList arrayList6 = null;
                boolean z22 = false;
                boolean z23 = false;
                boolean z24 = false;
                boolean z25 = false;
                while (source.dataPosition() < s27) {
                    int readInt22 = source.readInt();
                    char c22 = (char) readInt22;
                    if (c22 == 1) {
                        locationRequest = (LocationRequest) AbstractC0353y.e(source, readInt22, LocationRequest.CREATOR);
                    } else if (c22 == 5) {
                        arrayList6 = AbstractC0353y.h(source, readInt22, C0130f.CREATOR);
                    } else if (c22 == '\b') {
                        z22 = AbstractC0353y.j(source, readInt22);
                    } else if (c22 != '\t') {
                        switch (c22) {
                            case 11:
                                z24 = AbstractC0353y.j(source, readInt22);
                                break;
                            case '\f':
                                z25 = AbstractC0353y.j(source, readInt22);
                                break;
                            case '\r':
                                AbstractC0353y.f(source, readInt22);
                                break;
                            case 14:
                                j10 = AbstractC0353y.p(source, readInt22);
                                break;
                            default:
                                AbstractC0353y.r(source, readInt22);
                                break;
                        }
                    } else {
                        z23 = AbstractC0353y.j(source, readInt22);
                    }
                }
                AbstractC0353y.i(source, s27);
                return new U2.p(locationRequest, arrayList6, z22, z23, z24, z25, j10);
            default:
                int s28 = AbstractC0353y.s(source);
                U2.p pVar = null;
                IBinder iBinder5 = null;
                IBinder iBinder6 = null;
                PendingIntent pendingIntent5 = null;
                IBinder iBinder7 = null;
                String str15 = null;
                int i39 = 1;
                while (source.dataPosition() < s28) {
                    int readInt23 = source.readInt();
                    switch ((char) readInt23) {
                        case 1:
                            i39 = AbstractC0353y.o(source, readInt23);
                            break;
                        case 2:
                            pVar = (U2.p) AbstractC0353y.e(source, readInt23, U2.p.CREATOR);
                            break;
                        case 3:
                            iBinder5 = AbstractC0353y.n(source, readInt23);
                            break;
                        case 4:
                            pendingIntent5 = (PendingIntent) AbstractC0353y.e(source, readInt23, PendingIntent.CREATOR);
                            break;
                        case 5:
                            iBinder6 = AbstractC0353y.n(source, readInt23);
                            break;
                        case 6:
                            iBinder7 = AbstractC0353y.n(source, readInt23);
                            break;
                        case 7:
                        default:
                            AbstractC0353y.r(source, readInt23);
                            break;
                        case '\b':
                            str15 = AbstractC0353y.f(source, readInt23);
                            break;
                    }
                }
                AbstractC0353y.i(source, s28);
                return new U2.q(i39, pVar, iBinder5, iBinder6, pendingIntent5, iBinder7, str15);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i5) {
        switch (this.f8639a) {
            case 0:
                return new u[i5];
            case 1:
                return new C2.b[i5];
            case 2:
                return new C2.d[i5];
            case 3:
                return new C2.t[i5];
            case 4:
                return new Scope[i5];
            case 5:
                return new Status[i5];
            case 6:
                return new C0130f[i5];
            case 7:
                return new C0141q[i5];
            case 8:
                return new C0142s[i5];
            case 9:
                return new C0138n[i5];
            case 10:
                return new F2.v[i5];
            case 11:
                return new F2.w[i5];
            case 12:
                return new C0140p[i5];
            case 13:
                return new K[i5];
            case 14:
                return new C0131g[i5];
            case 15:
                return new C0132h[i5];
            case 16:
                return new C0144a[i5];
            case 17:
                return new C0155l[i5];
            case IWLAN_VALUE:
                return new C0156m[i5];
            case LTE_CA_VALUE:
                return new C0157n[i5];
            case 20:
                return new H1.t[i5];
            case Build.API_LEVELS.API_21 /* 21 */:
                return new H1.D[i5];
            case Build.API_LEVELS.API_22 /* 22 */:
                return new L[i5];
            case Build.API_LEVELS.API_23 /* 23 */:
                return new I2.a[i5];
            case 24:
                return new I2.b[i5];
            case 25:
                return new I2.c[i5];
            case Build.API_LEVELS.API_26 /* 26 */:
                return new J2.a[i5];
            case Build.API_LEVELS.API_27 /* 27 */:
                return new U2.o[i5];
            case Build.API_LEVELS.API_28 /* 28 */:
                return new U2.p[i5];
            default:
                return new U2.q[i5];
        }
    }
}
