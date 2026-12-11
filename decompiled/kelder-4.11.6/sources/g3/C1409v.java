package g3;

import X2.AbstractC0353y;
import X2.AbstractC0359z;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.api.Scope;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import io.flutter.Build;
import java.util.ArrayList;

/* renamed from: g3.v, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1409v implements Parcelable.Creator {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9785a;

    public /* synthetic */ C1409v(int i5) {
        this.f9785a = i5;
    }

    public static void a(C1406u c1406u, Parcel parcel, int i5) {
        int l6 = AbstractC0359z.l(parcel, 20293);
        AbstractC0359z.h(parcel, 2, c1406u.f9773S);
        AbstractC0359z.g(parcel, 3, c1406u.f9774T, i5);
        AbstractC0359z.h(parcel, 4, c1406u.f9775U);
        AbstractC0359z.k(parcel, 5, 8);
        parcel.writeLong(c1406u.f9776V);
        AbstractC0359z.k(parcel, 6, 8);
        parcel.writeLong(c1406u.f9777W);
        AbstractC0359z.m(parcel, l6);
    }

    public static void b(Q1 q12, Parcel parcel) {
        int l6 = AbstractC0359z.l(parcel, 20293);
        AbstractC0359z.k(parcel, 1, 4);
        parcel.writeInt(q12.f9291S);
        AbstractC0359z.h(parcel, 2, q12.f9292T);
        AbstractC0359z.k(parcel, 3, 8);
        parcel.writeLong(q12.f9293U);
        Long l7 = q12.f9294V;
        if (l7 != null) {
            AbstractC0359z.k(parcel, 4, 8);
            parcel.writeLong(l7.longValue());
        }
        AbstractC0359z.h(parcel, 6, q12.f9295W);
        AbstractC0359z.h(parcel, 7, q12.f9296X);
        Double d4 = q12.f9297Y;
        if (d4 != null) {
            AbstractC0359z.k(parcel, 8, 8);
            parcel.writeDouble(d4.doubleValue());
        }
        AbstractC0359z.m(parcel, l6);
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        Long valueOf;
        switch (this.f9785a) {
            case 0:
                int s6 = AbstractC0353y.s(parcel);
                long j = 0;
                long j6 = 0;
                String str = null;
                C1403t c1403t = null;
                String str2 = null;
                while (parcel.dataPosition() < s6) {
                    int readInt = parcel.readInt();
                    char c6 = (char) readInt;
                    if (c6 == 2) {
                        str = AbstractC0353y.f(parcel, readInt);
                    } else if (c6 == 3) {
                        c1403t = (C1403t) AbstractC0353y.e(parcel, readInt, C1403t.CREATOR);
                    } else if (c6 == 4) {
                        str2 = AbstractC0353y.f(parcel, readInt);
                    } else if (c6 == 5) {
                        j = AbstractC0353y.p(parcel, readInt);
                    } else if (c6 != 6) {
                        AbstractC0353y.r(parcel, readInt);
                    } else {
                        j6 = AbstractC0353y.p(parcel, readInt);
                    }
                }
                AbstractC0353y.i(parcel, s6);
                return new C1406u(str, c1403t, str2, j, j6);
            case 1:
                int s7 = AbstractC0353y.s(parcel);
                int i5 = 0;
                long j7 = 0;
                String str3 = null;
                while (parcel.dataPosition() < s7) {
                    int readInt2 = parcel.readInt();
                    char c7 = (char) readInt2;
                    if (c7 == 1) {
                        str3 = AbstractC0353y.f(parcel, readInt2);
                    } else if (c7 == 2) {
                        j7 = AbstractC0353y.p(parcel, readInt2);
                    } else if (c7 != 3) {
                        AbstractC0353y.r(parcel, readInt2);
                    } else {
                        i5 = AbstractC0353y.o(parcel, readInt2);
                    }
                }
                AbstractC0353y.i(parcel, s7);
                return new A1(j7, str3, i5);
            case 2:
                int s8 = AbstractC0353y.s(parcel);
                byte[] bArr = null;
                String str4 = null;
                Bundle bundle = null;
                String str5 = null;
                long j8 = 0;
                long j9 = 0;
                int i6 = 0;
                while (parcel.dataPosition() < s8) {
                    int readInt3 = parcel.readInt();
                    switch ((char) readInt3) {
                        case 1:
                            j8 = AbstractC0353y.p(parcel, readInt3);
                            break;
                        case 2:
                            bArr = AbstractC0353y.b(parcel, readInt3);
                            break;
                        case 3:
                            str4 = AbstractC0353y.f(parcel, readInt3);
                            break;
                        case 4:
                            bundle = AbstractC0353y.a(parcel, readInt3);
                            break;
                        case 5:
                            i6 = AbstractC0353y.o(parcel, readInt3);
                            break;
                        case 6:
                            j9 = AbstractC0353y.p(parcel, readInt3);
                            break;
                        case 7:
                            str5 = AbstractC0353y.f(parcel, readInt3);
                            break;
                        default:
                            AbstractC0353y.r(parcel, readInt3);
                            break;
                    }
                }
                AbstractC0353y.i(parcel, s8);
                return new D1(j8, bArr, str4, bundle, i6, j9, str5);
            case 3:
                int s9 = AbstractC0353y.s(parcel);
                while (true) {
                    ArrayList arrayList = null;
                    while (parcel.dataPosition() < s9) {
                        int readInt4 = parcel.readInt();
                        if (((char) readInt4) != 1) {
                            AbstractC0353y.r(parcel, readInt4);
                        } else {
                            int q2 = AbstractC0353y.q(parcel, readInt4);
                            int dataPosition = parcel.dataPosition();
                            if (q2 == 0) {
                                break;
                            }
                            ArrayList arrayList2 = new ArrayList();
                            int readInt5 = parcel.readInt();
                            for (int i7 = 0; i7 < readInt5; i7++) {
                                arrayList2.add(Integer.valueOf(parcel.readInt()));
                            }
                            parcel.setDataPosition(dataPosition + q2);
                            arrayList = arrayList2;
                        }
                    }
                    AbstractC0353y.i(parcel, s9);
                    return new E1(arrayList);
                    break;
                }
            case 4:
                int s10 = AbstractC0353y.s(parcel);
                ArrayList arrayList3 = null;
                while (parcel.dataPosition() < s10) {
                    int readInt6 = parcel.readInt();
                    if (((char) readInt6) != 1) {
                        AbstractC0353y.r(parcel, readInt6);
                    } else {
                        arrayList3 = AbstractC0353y.h(parcel, readInt6, D1.CREATOR);
                    }
                }
                AbstractC0353y.i(parcel, s10);
                return new F1(arrayList3);
            case 5:
                int s11 = AbstractC0353y.s(parcel);
                String str6 = null;
                Long l6 = null;
                Float f6 = null;
                String str7 = null;
                String str8 = null;
                Double d4 = null;
                long j10 = 0;
                int i8 = 0;
                while (parcel.dataPosition() < s11) {
                    int readInt7 = parcel.readInt();
                    switch ((char) readInt7) {
                        case 1:
                            i8 = AbstractC0353y.o(parcel, readInt7);
                            break;
                        case 2:
                            str6 = AbstractC0353y.f(parcel, readInt7);
                            break;
                        case 3:
                            j10 = AbstractC0353y.p(parcel, readInt7);
                            break;
                        case 4:
                            int q6 = AbstractC0353y.q(parcel, readInt7);
                            if (q6 == 0) {
                                valueOf = null;
                            } else {
                                AbstractC0353y.u(parcel, q6, 8);
                                valueOf = Long.valueOf(parcel.readLong());
                            }
                            l6 = valueOf;
                            break;
                        case 5:
                            f6 = AbstractC0353y.m(parcel, readInt7);
                            break;
                        case 6:
                            str7 = AbstractC0353y.f(parcel, readInt7);
                            break;
                        case 7:
                            str8 = AbstractC0353y.f(parcel, readInt7);
                            break;
                        case '\b':
                            int q7 = AbstractC0353y.q(parcel, readInt7);
                            if (q7 == 0) {
                                d4 = null;
                                break;
                            } else {
                                AbstractC0353y.u(parcel, q7, 8);
                                d4 = Double.valueOf(parcel.readDouble());
                                break;
                            }
                        default:
                            AbstractC0353y.r(parcel, readInt7);
                            break;
                    }
                }
                AbstractC0353y.i(parcel, s11);
                return new Q1(i8, str6, j10, l6, f6, str7, str8, d4);
            case 6:
                int s12 = AbstractC0353y.s(parcel);
                long j11 = 0;
                long j12 = 0;
                long j13 = 0;
                long j14 = 0;
                long j15 = 0;
                long j16 = 0;
                long j17 = 0;
                long j18 = 0;
                boolean z2 = false;
                int i9 = 0;
                boolean z6 = false;
                boolean z7 = false;
                int i10 = 0;
                int i11 = 0;
                String str9 = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
                String str10 = str9;
                String str11 = str10;
                String str12 = str11;
                String str13 = null;
                String str14 = null;
                String str15 = null;
                String str16 = null;
                String str17 = null;
                String str18 = null;
                Boolean bool = null;
                ArrayList<String> arrayList4 = null;
                String str19 = null;
                String str20 = null;
                int i12 = 100;
                boolean z8 = true;
                boolean z9 = true;
                long j19 = -2147483648L;
                while (parcel.dataPosition() < s12) {
                    int readInt8 = parcel.readInt();
                    switch ((char) readInt8) {
                        case 2:
                            str13 = AbstractC0353y.f(parcel, readInt8);
                            break;
                        case 3:
                            str14 = AbstractC0353y.f(parcel, readInt8);
                            break;
                        case 4:
                            str15 = AbstractC0353y.f(parcel, readInt8);
                            break;
                        case 5:
                            str16 = AbstractC0353y.f(parcel, readInt8);
                            break;
                        case 6:
                            j11 = AbstractC0353y.p(parcel, readInt8);
                            break;
                        case 7:
                            j12 = AbstractC0353y.p(parcel, readInt8);
                            break;
                        case '\b':
                            str17 = AbstractC0353y.f(parcel, readInt8);
                            break;
                        case '\t':
                            z8 = AbstractC0353y.j(parcel, readInt8);
                            break;
                        case '\n':
                            z2 = AbstractC0353y.j(parcel, readInt8);
                            break;
                        case 11:
                            j19 = AbstractC0353y.p(parcel, readInt8);
                            break;
                        case '\f':
                            str18 = AbstractC0353y.f(parcel, readInt8);
                            break;
                        case '\r':
                        case 17:
                        case LTE_CA_VALUE:
                        case 20:
                        case 24:
                        case Build.API_LEVELS.API_33 /* 33 */:
                        default:
                            AbstractC0353y.r(parcel, readInt8);
                            break;
                        case 14:
                            j13 = AbstractC0353y.p(parcel, readInt8);
                            break;
                        case 15:
                            i9 = AbstractC0353y.o(parcel, readInt8);
                            break;
                        case 16:
                            z9 = AbstractC0353y.j(parcel, readInt8);
                            break;
                        case IWLAN_VALUE:
                            z6 = AbstractC0353y.j(parcel, readInt8);
                            break;
                        case Build.API_LEVELS.API_21 /* 21 */:
                            int q8 = AbstractC0353y.q(parcel, readInt8);
                            if (q8 == 0) {
                                bool = null;
                                break;
                            } else {
                                AbstractC0353y.u(parcel, q8, 4);
                                bool = Boolean.valueOf(parcel.readInt() != 0);
                                break;
                            }
                        case Build.API_LEVELS.API_22 /* 22 */:
                            j14 = AbstractC0353y.p(parcel, readInt8);
                            break;
                        case Build.API_LEVELS.API_23 /* 23 */:
                            int q9 = AbstractC0353y.q(parcel, readInt8);
                            int dataPosition2 = parcel.dataPosition();
                            if (q9 == 0) {
                                arrayList4 = null;
                                break;
                            } else {
                                ArrayList<String> createStringArrayList = parcel.createStringArrayList();
                                parcel.setDataPosition(dataPosition2 + q9);
                                arrayList4 = createStringArrayList;
                                break;
                            }
                        case 25:
                            str9 = AbstractC0353y.f(parcel, readInt8);
                            break;
                        case Build.API_LEVELS.API_26 /* 26 */:
                            str10 = AbstractC0353y.f(parcel, readInt8);
                            break;
                        case Build.API_LEVELS.API_27 /* 27 */:
                            str19 = AbstractC0353y.f(parcel, readInt8);
                            break;
                        case Build.API_LEVELS.API_28 /* 28 */:
                            z7 = AbstractC0353y.j(parcel, readInt8);
                            break;
                        case Build.API_LEVELS.API_29 /* 29 */:
                            j15 = AbstractC0353y.p(parcel, readInt8);
                            break;
                        case Build.API_LEVELS.API_30 /* 30 */:
                            i12 = AbstractC0353y.o(parcel, readInt8);
                            break;
                        case Build.API_LEVELS.API_31 /* 31 */:
                            str11 = AbstractC0353y.f(parcel, readInt8);
                            break;
                        case ' ':
                            i10 = AbstractC0353y.o(parcel, readInt8);
                            break;
                        case Build.API_LEVELS.API_34 /* 34 */:
                            j16 = AbstractC0353y.p(parcel, readInt8);
                            break;
                        case Build.API_LEVELS.API_35 /* 35 */:
                            str20 = AbstractC0353y.f(parcel, readInt8);
                            break;
                        case Build.API_LEVELS.API_36 /* 36 */:
                            str12 = AbstractC0353y.f(parcel, readInt8);
                            break;
                        case '%':
                            j17 = AbstractC0353y.p(parcel, readInt8);
                            break;
                        case '&':
                            i11 = AbstractC0353y.o(parcel, readInt8);
                            break;
                        case '\'':
                            j18 = AbstractC0353y.p(parcel, readInt8);
                            break;
                    }
                }
                AbstractC0353y.i(parcel, s12);
                return new V1(str13, str14, str15, str16, j11, j12, str17, z8, z2, j19, str18, j13, i9, z9, z6, bool, j14, arrayList4, str9, str10, str19, z7, j15, i12, str11, i10, j16, str20, str12, j17, i11, j18);
            case 7:
                int s13 = AbstractC0353y.s(parcel);
                Intent intent = null;
                int i13 = 0;
                int i14 = 0;
                while (parcel.dataPosition() < s13) {
                    int readInt9 = parcel.readInt();
                    char c8 = (char) readInt9;
                    if (c8 == 1) {
                        i13 = AbstractC0353y.o(parcel, readInt9);
                    } else if (c8 == 2) {
                        i14 = AbstractC0353y.o(parcel, readInt9);
                    } else if (c8 != 3) {
                        AbstractC0353y.r(parcel, readInt9);
                    } else {
                        intent = (Intent) AbstractC0353y.e(parcel, readInt9, Intent.CREATOR);
                    }
                }
                AbstractC0353y.i(parcel, s13);
                return new i3.b(i13, i14, intent);
            case 8:
                int s14 = AbstractC0353y.s(parcel);
                ArrayList<String> arrayList5 = null;
                String str21 = null;
                while (parcel.dataPosition() < s14) {
                    int readInt10 = parcel.readInt();
                    char c9 = (char) readInt10;
                    if (c9 == 1) {
                        int q10 = AbstractC0353y.q(parcel, readInt10);
                        int dataPosition3 = parcel.dataPosition();
                        if (q10 == 0) {
                            arrayList5 = null;
                        } else {
                            ArrayList<String> createStringArrayList2 = parcel.createStringArrayList();
                            parcel.setDataPosition(dataPosition3 + q10);
                            arrayList5 = createStringArrayList2;
                        }
                    } else if (c9 != 2) {
                        AbstractC0353y.r(parcel, readInt10);
                    } else {
                        str21 = AbstractC0353y.f(parcel, readInt10);
                    }
                }
                AbstractC0353y.i(parcel, s14);
                return new i3.e(str21, arrayList5);
            case 9:
                int s15 = AbstractC0353y.s(parcel);
                F2.v vVar = null;
                int i15 = 0;
                while (parcel.dataPosition() < s15) {
                    int readInt11 = parcel.readInt();
                    char c10 = (char) readInt11;
                    if (c10 == 1) {
                        i15 = AbstractC0353y.o(parcel, readInt11);
                    } else if (c10 != 2) {
                        AbstractC0353y.r(parcel, readInt11);
                    } else {
                        vVar = (F2.v) AbstractC0353y.e(parcel, readInt11, F2.v.CREATOR);
                    }
                }
                AbstractC0353y.i(parcel, s15);
                return new i3.f(i15, vVar);
            case 10:
                int s16 = AbstractC0353y.s(parcel);
                C2.b bVar = null;
                int i16 = 0;
                F2.w wVar = null;
                while (parcel.dataPosition() < s16) {
                    int readInt12 = parcel.readInt();
                    char c11 = (char) readInt12;
                    if (c11 == 1) {
                        i16 = AbstractC0353y.o(parcel, readInt12);
                    } else if (c11 == 2) {
                        bVar = (C2.b) AbstractC0353y.e(parcel, readInt12, C2.b.CREATOR);
                    } else if (c11 != 3) {
                        AbstractC0353y.r(parcel, readInt12);
                    } else {
                        wVar = (F2.w) AbstractC0353y.e(parcel, readInt12, F2.w.CREATOR);
                    }
                }
                AbstractC0353y.i(parcel, s16);
                return new i3.g(i16, bVar, wVar);
            case 11:
                z0.f fVar = new z0.f(parcel);
                fVar.f12701S = parcel.readInt();
                return fVar;
            default:
                int s17 = AbstractC0353y.s(parcel);
                String str22 = null;
                String str23 = null;
                String str24 = null;
                String str25 = null;
                Uri uri = null;
                String str26 = null;
                String str27 = null;
                ArrayList arrayList6 = null;
                String str28 = null;
                String str29 = null;
                long j20 = 0;
                while (parcel.dataPosition() < s17) {
                    int readInt13 = parcel.readInt();
                    switch ((char) readInt13) {
                        case 2:
                            str22 = AbstractC0353y.f(parcel, readInt13);
                            break;
                        case 3:
                            str23 = AbstractC0353y.f(parcel, readInt13);
                            break;
                        case 4:
                            str24 = AbstractC0353y.f(parcel, readInt13);
                            break;
                        case 5:
                            str25 = AbstractC0353y.f(parcel, readInt13);
                            break;
                        case 6:
                            uri = (Uri) AbstractC0353y.e(parcel, readInt13, Uri.CREATOR);
                            break;
                        case 7:
                            str26 = AbstractC0353y.f(parcel, readInt13);
                            break;
                        case '\b':
                            j20 = AbstractC0353y.p(parcel, readInt13);
                            break;
                        case '\t':
                            str27 = AbstractC0353y.f(parcel, readInt13);
                            break;
                        case '\n':
                            arrayList6 = AbstractC0353y.h(parcel, readInt13, Scope.CREATOR);
                            break;
                        case 11:
                            str28 = AbstractC0353y.f(parcel, readInt13);
                            break;
                        case '\f':
                            str29 = AbstractC0353y.f(parcel, readInt13);
                            break;
                        default:
                            AbstractC0353y.r(parcel, readInt13);
                            break;
                    }
                }
                AbstractC0353y.i(parcel, s17);
                return new GoogleSignInAccount(str22, str23, str24, str25, uri, str26, j20, str27, arrayList6, str28, str29);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i5) {
        switch (this.f9785a) {
            case 0:
                return new C1406u[i5];
            case 1:
                return new A1[i5];
            case 2:
                return new D1[i5];
            case 3:
                return new E1[i5];
            case 4:
                return new F1[i5];
            case 5:
                return new Q1[i5];
            case 6:
                return new V1[i5];
            case 7:
                return new i3.b[i5];
            case 8:
                return new i3.e[i5];
            case 9:
                return new i3.f[i5];
            case 10:
                return new i3.g[i5];
            case 11:
                return new z0.f[i5];
            default:
                return new GoogleSignInAccount[i5];
        }
    }
}
