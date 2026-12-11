package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

import X2.AbstractC0353y;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class W3 implements Parcelable.Creator {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7789a;

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        switch (this.f7789a) {
            case 0:
                int s6 = AbstractC0353y.s(parcel);
                long j = 0;
                int i5 = 0;
                int i6 = 0;
                int i7 = 0;
                int i8 = 0;
                while (parcel.dataPosition() < s6) {
                    int readInt = parcel.readInt();
                    char c6 = (char) readInt;
                    if (c6 == 1) {
                        i5 = AbstractC0353y.o(parcel, readInt);
                    } else if (c6 == 2) {
                        i6 = AbstractC0353y.o(parcel, readInt);
                    } else if (c6 == 3) {
                        i7 = AbstractC0353y.o(parcel, readInt);
                    } else if (c6 == 4) {
                        i8 = AbstractC0353y.o(parcel, readInt);
                    } else if (c6 != 5) {
                        AbstractC0353y.r(parcel, readInt);
                    } else {
                        j = AbstractC0353y.p(parcel, readInt);
                    }
                }
                AbstractC0353y.i(parcel, s6);
                return new V3(i5, i6, i7, i8, j);
            case 1:
                int s7 = AbstractC0353y.s(parcel);
                String str = null;
                Rect rect = null;
                ArrayList arrayList = null;
                String str2 = null;
                ArrayList arrayList2 = null;
                while (parcel.dataPosition() < s7) {
                    int readInt2 = parcel.readInt();
                    char c7 = (char) readInt2;
                    if (c7 == 1) {
                        str = AbstractC0353y.f(parcel, readInt2);
                    } else if (c7 == 2) {
                        rect = (Rect) AbstractC0353y.e(parcel, readInt2, Rect.CREATOR);
                    } else if (c7 == 3) {
                        arrayList = AbstractC0353y.h(parcel, readInt2, Point.CREATOR);
                    } else if (c7 == 4) {
                        str2 = AbstractC0353y.f(parcel, readInt2);
                    } else if (c7 != 5) {
                        AbstractC0353y.r(parcel, readInt2);
                    } else {
                        arrayList2 = AbstractC0353y.h(parcel, readInt2, C1047d4.CREATOR);
                    }
                }
                AbstractC0353y.i(parcel, s7);
                return new C1031b4(str, rect, arrayList, str2, arrayList2);
            case 2:
                int s8 = AbstractC0353y.s(parcel);
                Rect rect2 = null;
                String str3 = null;
                String str4 = null;
                ArrayList arrayList3 = null;
                ArrayList arrayList4 = null;
                float f6 = 0.0f;
                float f7 = 0.0f;
                while (parcel.dataPosition() < s8) {
                    int readInt3 = parcel.readInt();
                    switch ((char) readInt3) {
                        case 1:
                            str3 = AbstractC0353y.f(parcel, readInt3);
                            break;
                        case 2:
                            rect2 = (Rect) AbstractC0353y.e(parcel, readInt3, Rect.CREATOR);
                            break;
                        case 3:
                            arrayList3 = AbstractC0353y.h(parcel, readInt3, Point.CREATOR);
                            break;
                        case 4:
                            str4 = AbstractC0353y.f(parcel, readInt3);
                            break;
                        case 5:
                            f6 = AbstractC0353y.l(parcel, readInt3);
                            break;
                        case 6:
                            f7 = AbstractC0353y.l(parcel, readInt3);
                            break;
                        case 7:
                            arrayList4 = AbstractC0353y.h(parcel, readInt3, C1071g4.CREATOR);
                            break;
                        default:
                            AbstractC0353y.r(parcel, readInt3);
                            break;
                    }
                }
                AbstractC0353y.i(parcel, s8);
                return new C1039c4(f6, f7, rect2, str3, str4, arrayList3, arrayList4);
            case 3:
                int s9 = AbstractC0353y.s(parcel);
                float f8 = 0.0f;
                float f9 = 0.0f;
                Rect rect3 = null;
                String str5 = null;
                String str6 = null;
                ArrayList arrayList5 = null;
                ArrayList arrayList6 = null;
                while (parcel.dataPosition() < s9) {
                    int readInt4 = parcel.readInt();
                    switch ((char) readInt4) {
                        case 1:
                            str5 = AbstractC0353y.f(parcel, readInt4);
                            break;
                        case 2:
                            rect3 = (Rect) AbstractC0353y.e(parcel, readInt4, Rect.CREATOR);
                            break;
                        case 3:
                            arrayList5 = AbstractC0353y.h(parcel, readInt4, Point.CREATOR);
                            break;
                        case 4:
                            str6 = AbstractC0353y.f(parcel, readInt4);
                            break;
                        case 5:
                            arrayList6 = AbstractC0353y.h(parcel, readInt4, C1039c4.CREATOR);
                            break;
                        case 6:
                            f8 = AbstractC0353y.l(parcel, readInt4);
                            break;
                        case 7:
                            f9 = AbstractC0353y.l(parcel, readInt4);
                            break;
                        default:
                            AbstractC0353y.r(parcel, readInt4);
                            break;
                    }
                }
                AbstractC0353y.i(parcel, s9);
                return new C1047d4(f8, f9, rect3, str5, str6, arrayList5, arrayList6);
            case 4:
                int s10 = AbstractC0353y.s(parcel);
                String str7 = null;
                ArrayList arrayList7 = null;
                while (parcel.dataPosition() < s10) {
                    int readInt5 = parcel.readInt();
                    char c8 = (char) readInt5;
                    if (c8 == 1) {
                        str7 = AbstractC0353y.f(parcel, readInt5);
                    } else if (c8 != 2) {
                        AbstractC0353y.r(parcel, readInt5);
                    } else {
                        arrayList7 = AbstractC0353y.h(parcel, readInt5, C1031b4.CREATOR);
                    }
                }
                AbstractC0353y.i(parcel, s10);
                return new C1055e4(str7, arrayList7);
            case 5:
                int s11 = AbstractC0353y.s(parcel);
                boolean z2 = false;
                int i9 = 0;
                boolean z6 = false;
                String str8 = null;
                String str9 = null;
                String str10 = null;
                String str11 = null;
                while (parcel.dataPosition() < s11) {
                    int readInt6 = parcel.readInt();
                    switch ((char) readInt6) {
                        case 1:
                            str8 = AbstractC0353y.f(parcel, readInt6);
                            break;
                        case 2:
                            str9 = AbstractC0353y.f(parcel, readInt6);
                            break;
                        case 3:
                            str10 = AbstractC0353y.f(parcel, readInt6);
                            break;
                        case 4:
                            z2 = AbstractC0353y.j(parcel, readInt6);
                            break;
                        case 5:
                            i9 = AbstractC0353y.o(parcel, readInt6);
                            break;
                        case 6:
                            str11 = AbstractC0353y.f(parcel, readInt6);
                            break;
                        case 7:
                            z6 = AbstractC0353y.j(parcel, readInt6);
                            break;
                        default:
                            AbstractC0353y.r(parcel, readInt6);
                            break;
                    }
                }
                AbstractC0353y.i(parcel, s11);
                return new C1063f4(str8, str9, str10, z2, i9, str11, z6);
            default:
                int s12 = AbstractC0353y.s(parcel);
                float f10 = 0.0f;
                float f11 = 0.0f;
                String str12 = null;
                Rect rect4 = null;
                ArrayList arrayList8 = null;
                while (parcel.dataPosition() < s12) {
                    int readInt7 = parcel.readInt();
                    char c9 = (char) readInt7;
                    if (c9 == 1) {
                        str12 = AbstractC0353y.f(parcel, readInt7);
                    } else if (c9 == 2) {
                        rect4 = (Rect) AbstractC0353y.e(parcel, readInt7, Rect.CREATOR);
                    } else if (c9 == 3) {
                        arrayList8 = AbstractC0353y.h(parcel, readInt7, Point.CREATOR);
                    } else if (c9 == 4) {
                        f10 = AbstractC0353y.l(parcel, readInt7);
                    } else if (c9 != 5) {
                        AbstractC0353y.r(parcel, readInt7);
                    } else {
                        f11 = AbstractC0353y.l(parcel, readInt7);
                    }
                }
                AbstractC0353y.i(parcel, s12);
                return new C1071g4(str12, rect4, arrayList8, f10, f11);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i5) {
        switch (this.f7789a) {
            case 0:
                return new V3[i5];
            case 1:
                return new C1031b4[i5];
            case 2:
                return new C1039c4[i5];
            case 3:
                return new C1047d4[i5];
            case 4:
                return new C1055e4[i5];
            case 5:
                return new C1063f4[i5];
            default:
                return new C1071g4[i5];
        }
    }
}
