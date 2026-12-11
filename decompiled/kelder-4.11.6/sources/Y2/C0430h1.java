package Y2;

import X2.AbstractC0353y;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* renamed from: Y2.h1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0430h1 implements Parcelable.Creator {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4730a;

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        switch (this.f4730a) {
            case 0:
                int s6 = AbstractC0353y.s(parcel);
                float f6 = 0.0f;
                int i5 = 0;
                int i6 = 0;
                int i7 = 0;
                int i8 = 0;
                while (parcel.dataPosition() < s6) {
                    int readInt = parcel.readInt();
                    char c6 = (char) readInt;
                    if (c6 == 2) {
                        i5 = AbstractC0353y.o(parcel, readInt);
                    } else if (c6 == 3) {
                        i6 = AbstractC0353y.o(parcel, readInt);
                    } else if (c6 == 4) {
                        i7 = AbstractC0353y.o(parcel, readInt);
                    } else if (c6 == 5) {
                        i8 = AbstractC0353y.o(parcel, readInt);
                    } else if (c6 != 6) {
                        AbstractC0353y.r(parcel, readInt);
                    } else {
                        f6 = AbstractC0353y.l(parcel, readInt);
                    }
                }
                AbstractC0353y.i(parcel, s6);
                return new G0(i5, i6, i7, i8, f6);
            case 1:
                int s7 = AbstractC0353y.s(parcel);
                int i9 = 0;
                boolean z2 = false;
                int i10 = 0;
                int i11 = 0;
                F6[] f6Arr = null;
                G0 g02 = null;
                G0 g03 = null;
                G0 g04 = null;
                String str = null;
                String str2 = null;
                float f7 = 0.0f;
                while (parcel.dataPosition() < s7) {
                    int readInt2 = parcel.readInt();
                    switch ((char) readInt2) {
                        case 2:
                            f6Arr = (F6[]) AbstractC0353y.g(parcel, readInt2, F6.CREATOR);
                            break;
                        case 3:
                            g02 = (G0) AbstractC0353y.e(parcel, readInt2, G0.CREATOR);
                            break;
                        case 4:
                            g03 = (G0) AbstractC0353y.e(parcel, readInt2, G0.CREATOR);
                            break;
                        case 5:
                            g04 = (G0) AbstractC0353y.e(parcel, readInt2, G0.CREATOR);
                            break;
                        case 6:
                            str = AbstractC0353y.f(parcel, readInt2);
                            break;
                        case 7:
                            f7 = AbstractC0353y.l(parcel, readInt2);
                            break;
                        case '\b':
                            str2 = AbstractC0353y.f(parcel, readInt2);
                            break;
                        case '\t':
                            i9 = AbstractC0353y.o(parcel, readInt2);
                            break;
                        case '\n':
                            z2 = AbstractC0353y.j(parcel, readInt2);
                            break;
                        case 11:
                            i10 = AbstractC0353y.o(parcel, readInt2);
                            break;
                        case '\f':
                            i11 = AbstractC0353y.o(parcel, readInt2);
                            break;
                        default:
                            AbstractC0353y.r(parcel, readInt2);
                            break;
                    }
                }
                AbstractC0353y.i(parcel, s7);
                return new M3(f6Arr, g02, g03, g04, str, f7, str2, i9, z2, i10, i11);
            case 2:
                int s8 = AbstractC0353y.s(parcel);
                while (parcel.dataPosition() < s8) {
                    AbstractC0353y.r(parcel, parcel.readInt());
                }
                AbstractC0353y.i(parcel, s8);
                return new M4();
            case 3:
                int s9 = AbstractC0353y.s(parcel);
                String str3 = null;
                while (parcel.dataPosition() < s9) {
                    int readInt3 = parcel.readInt();
                    if (((char) readInt3) != 2) {
                        AbstractC0353y.r(parcel, readInt3);
                    } else {
                        str3 = AbstractC0353y.f(parcel, readInt3);
                    }
                }
                AbstractC0353y.i(parcel, s9);
                return new E5(str3);
            case 4:
                int s10 = AbstractC0353y.s(parcel);
                boolean z6 = false;
                M4[] m4Arr = null;
                G0 g05 = null;
                G0 g06 = null;
                String str4 = null;
                String str5 = null;
                float f8 = 0.0f;
                while (parcel.dataPosition() < s10) {
                    int readInt4 = parcel.readInt();
                    switch ((char) readInt4) {
                        case 2:
                            m4Arr = (M4[]) AbstractC0353y.g(parcel, readInt4, M4.CREATOR);
                            break;
                        case 3:
                            g05 = (G0) AbstractC0353y.e(parcel, readInt4, G0.CREATOR);
                            break;
                        case 4:
                            g06 = (G0) AbstractC0353y.e(parcel, readInt4, G0.CREATOR);
                            break;
                        case 5:
                            str4 = AbstractC0353y.f(parcel, readInt4);
                            break;
                        case 6:
                            f8 = AbstractC0353y.l(parcel, readInt4);
                            break;
                        case 7:
                            str5 = AbstractC0353y.f(parcel, readInt4);
                            break;
                        case '\b':
                            z6 = AbstractC0353y.j(parcel, readInt4);
                            break;
                        default:
                            AbstractC0353y.r(parcel, readInt4);
                            break;
                    }
                }
                AbstractC0353y.i(parcel, s10);
                return new F6(m4Arr, g05, g06, str4, f8, str5, z6);
            case 5:
                int s11 = AbstractC0353y.s(parcel);
                String str6 = null;
                Rect rect = null;
                ArrayList arrayList = null;
                String str7 = null;
                ArrayList arrayList2 = null;
                while (parcel.dataPosition() < s11) {
                    int readInt5 = parcel.readInt();
                    char c7 = (char) readInt5;
                    if (c7 == 1) {
                        str6 = AbstractC0353y.f(parcel, readInt5);
                    } else if (c7 == 2) {
                        rect = (Rect) AbstractC0353y.e(parcel, readInt5, Rect.CREATOR);
                    } else if (c7 == 3) {
                        arrayList = AbstractC0353y.h(parcel, readInt5, Point.CREATOR);
                    } else if (c7 == 4) {
                        str7 = AbstractC0353y.f(parcel, readInt5);
                    } else if (c7 != 5) {
                        AbstractC0353y.r(parcel, readInt5);
                    } else {
                        arrayList2 = AbstractC0353y.h(parcel, readInt5, h8.CREATOR);
                    }
                }
                AbstractC0353y.i(parcel, s11);
                return new f8(str6, rect, arrayList, str7, arrayList2);
            case 6:
                int s12 = AbstractC0353y.s(parcel);
                Rect rect2 = null;
                String str8 = null;
                String str9 = null;
                ArrayList arrayList3 = null;
                ArrayList arrayList4 = null;
                float f9 = 0.0f;
                float f10 = 0.0f;
                while (parcel.dataPosition() < s12) {
                    int readInt6 = parcel.readInt();
                    switch ((char) readInt6) {
                        case 1:
                            str8 = AbstractC0353y.f(parcel, readInt6);
                            break;
                        case 2:
                            rect2 = (Rect) AbstractC0353y.e(parcel, readInt6, Rect.CREATOR);
                            break;
                        case 3:
                            arrayList3 = AbstractC0353y.h(parcel, readInt6, Point.CREATOR);
                            break;
                        case 4:
                            str9 = AbstractC0353y.f(parcel, readInt6);
                            break;
                        case 5:
                            f9 = AbstractC0353y.l(parcel, readInt6);
                            break;
                        case 6:
                            f10 = AbstractC0353y.l(parcel, readInt6);
                            break;
                        case 7:
                            arrayList4 = AbstractC0353y.h(parcel, readInt6, k8.CREATOR);
                            break;
                        default:
                            AbstractC0353y.r(parcel, readInt6);
                            break;
                    }
                }
                AbstractC0353y.i(parcel, s12);
                return new g8(f9, f10, rect2, str8, str9, arrayList3, arrayList4);
            case 7:
                int s13 = AbstractC0353y.s(parcel);
                float f11 = 0.0f;
                float f12 = 0.0f;
                Rect rect3 = null;
                String str10 = null;
                String str11 = null;
                ArrayList arrayList5 = null;
                ArrayList arrayList6 = null;
                while (parcel.dataPosition() < s13) {
                    int readInt7 = parcel.readInt();
                    switch ((char) readInt7) {
                        case 1:
                            str10 = AbstractC0353y.f(parcel, readInt7);
                            break;
                        case 2:
                            rect3 = (Rect) AbstractC0353y.e(parcel, readInt7, Rect.CREATOR);
                            break;
                        case 3:
                            arrayList5 = AbstractC0353y.h(parcel, readInt7, Point.CREATOR);
                            break;
                        case 4:
                            str11 = AbstractC0353y.f(parcel, readInt7);
                            break;
                        case 5:
                            arrayList6 = AbstractC0353y.h(parcel, readInt7, g8.CREATOR);
                            break;
                        case 6:
                            f11 = AbstractC0353y.l(parcel, readInt7);
                            break;
                        case 7:
                            f12 = AbstractC0353y.l(parcel, readInt7);
                            break;
                        default:
                            AbstractC0353y.r(parcel, readInt7);
                            break;
                    }
                }
                AbstractC0353y.i(parcel, s13);
                return new h8(f11, f12, rect3, str10, str11, arrayList5, arrayList6);
            case 8:
                int s14 = AbstractC0353y.s(parcel);
                String str12 = null;
                ArrayList arrayList7 = null;
                while (parcel.dataPosition() < s14) {
                    int readInt8 = parcel.readInt();
                    char c8 = (char) readInt8;
                    if (c8 == 1) {
                        str12 = AbstractC0353y.f(parcel, readInt8);
                    } else if (c8 != 2) {
                        AbstractC0353y.r(parcel, readInt8);
                    } else {
                        arrayList7 = AbstractC0353y.h(parcel, readInt8, f8.CREATOR);
                    }
                }
                AbstractC0353y.i(parcel, s14);
                return new i8(str12, arrayList7);
            case 9:
                int s15 = AbstractC0353y.s(parcel);
                boolean z7 = false;
                int i12 = 0;
                boolean z8 = false;
                String str13 = null;
                String str14 = null;
                String str15 = null;
                String str16 = null;
                while (parcel.dataPosition() < s15) {
                    int readInt9 = parcel.readInt();
                    switch ((char) readInt9) {
                        case 1:
                            str13 = AbstractC0353y.f(parcel, readInt9);
                            break;
                        case 2:
                            str14 = AbstractC0353y.f(parcel, readInt9);
                            break;
                        case 3:
                            str15 = AbstractC0353y.f(parcel, readInt9);
                            break;
                        case 4:
                            z7 = AbstractC0353y.j(parcel, readInt9);
                            break;
                        case 5:
                            i12 = AbstractC0353y.o(parcel, readInt9);
                            break;
                        case 6:
                            str16 = AbstractC0353y.f(parcel, readInt9);
                            break;
                        case 7:
                            z8 = AbstractC0353y.j(parcel, readInt9);
                            break;
                        default:
                            AbstractC0353y.r(parcel, readInt9);
                            break;
                    }
                }
                AbstractC0353y.i(parcel, s15);
                return new j8(str13, str14, str15, z7, i12, str16, z8);
            default:
                int s16 = AbstractC0353y.s(parcel);
                float f13 = 0.0f;
                float f14 = 0.0f;
                String str17 = null;
                Rect rect4 = null;
                ArrayList arrayList8 = null;
                while (parcel.dataPosition() < s16) {
                    int readInt10 = parcel.readInt();
                    char c9 = (char) readInt10;
                    if (c9 == 1) {
                        str17 = AbstractC0353y.f(parcel, readInt10);
                    } else if (c9 == 2) {
                        rect4 = (Rect) AbstractC0353y.e(parcel, readInt10, Rect.CREATOR);
                    } else if (c9 == 3) {
                        arrayList8 = AbstractC0353y.h(parcel, readInt10, Point.CREATOR);
                    } else if (c9 == 4) {
                        f13 = AbstractC0353y.l(parcel, readInt10);
                    } else if (c9 != 5) {
                        AbstractC0353y.r(parcel, readInt10);
                    } else {
                        f14 = AbstractC0353y.l(parcel, readInt10);
                    }
                }
                AbstractC0353y.i(parcel, s16);
                return new k8(str17, rect4, arrayList8, f13, f14);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i5) {
        switch (this.f4730a) {
            case 0:
                return new G0[i5];
            case 1:
                return new M3[i5];
            case 2:
                return new M4[i5];
            case 3:
                return new E5[i5];
            case 4:
                return new F6[i5];
            case 5:
                return new f8[i5];
            case 6:
                return new g8[i5];
            case 7:
                return new h8[i5];
            case 8:
                return new i8[i5];
            case 9:
                return new j8[i5];
            default:
                return new k8[i5];
        }
    }
}
