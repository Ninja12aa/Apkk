package com.google.android.gms.internal.measurement;

import X2.AbstractC0353y;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* renamed from: com.google.android.gms.internal.measurement.i3, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0856i3 implements Parcelable.Creator {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7370a;

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        switch (this.f7370a) {
            case 0:
                int s6 = AbstractC0353y.s(parcel);
                Bundle bundle = null;
                String str = null;
                boolean z2 = false;
                long j = 0;
                long j6 = 0;
                while (parcel.dataPosition() < s6) {
                    int readInt = parcel.readInt();
                    char c6 = (char) readInt;
                    if (c6 == 1) {
                        j = AbstractC0353y.p(parcel, readInt);
                    } else if (c6 == 2) {
                        j6 = AbstractC0353y.p(parcel, readInt);
                    } else if (c6 == 3) {
                        z2 = AbstractC0353y.j(parcel, readInt);
                    } else if (c6 == 7) {
                        bundle = AbstractC0353y.a(parcel, readInt);
                    } else if (c6 != '\b') {
                        AbstractC0353y.r(parcel, readInt);
                    } else {
                        str = AbstractC0353y.f(parcel, readInt);
                    }
                }
                AbstractC0353y.i(parcel, s6);
                return new C0846h3(j, j6, z2, bundle, str);
            case 1:
                int s7 = AbstractC0353y.s(parcel);
                String str2 = null;
                int i5 = 0;
                Intent intent = null;
                while (parcel.dataPosition() < s7) {
                    int readInt2 = parcel.readInt();
                    char c7 = (char) readInt2;
                    if (c7 == 1) {
                        i5 = AbstractC0353y.o(parcel, readInt2);
                    } else if (c7 == 2) {
                        str2 = AbstractC0353y.f(parcel, readInt2);
                    } else if (c7 != 3) {
                        AbstractC0353y.r(parcel, readInt2);
                    } else {
                        intent = (Intent) AbstractC0353y.e(parcel, readInt2, Intent.CREATOR);
                    }
                }
                AbstractC0353y.i(parcel, s7);
                return new C0866j3(i5, str2, intent);
            case 2:
                int s8 = AbstractC0353y.s(parcel);
                int i6 = 0;
                Y4[] y4Arr = null;
                String[] strArr = null;
                while (parcel.dataPosition() < s8) {
                    int readInt3 = parcel.readInt();
                    char c8 = (char) readInt3;
                    if (c8 == 2) {
                        i6 = AbstractC0353y.o(parcel, readInt3);
                    } else if (c8 == 3) {
                        y4Arr = (Y4[]) AbstractC0353y.g(parcel, readInt3, Y4.CREATOR);
                    } else if (c8 != 4) {
                        AbstractC0353y.r(parcel, readInt3);
                    } else {
                        int q2 = AbstractC0353y.q(parcel, readInt3);
                        int dataPosition = parcel.dataPosition();
                        if (q2 == 0) {
                            strArr = null;
                        } else {
                            String[] createStringArray = parcel.createStringArray();
                            parcel.setDataPosition(dataPosition + q2);
                            strArr = createStringArray;
                        }
                    }
                }
                AbstractC0353y.i(parcel, s8);
                return new U4(i6, y4Arr, strArr);
            case 3:
                int s9 = AbstractC0353y.s(parcel);
                long j7 = 0;
                String str3 = null;
                String str4 = null;
                U4[] u4Arr = null;
                byte[] bArr = null;
                boolean z6 = false;
                while (parcel.dataPosition() < s9) {
                    int readInt4 = parcel.readInt();
                    switch ((char) readInt4) {
                        case 2:
                            str3 = AbstractC0353y.f(parcel, readInt4);
                            break;
                        case 3:
                            str4 = AbstractC0353y.f(parcel, readInt4);
                            break;
                        case 4:
                            u4Arr = (U4[]) AbstractC0353y.g(parcel, readInt4, U4.CREATOR);
                            break;
                        case 5:
                            z6 = AbstractC0353y.j(parcel, readInt4);
                            break;
                        case 6:
                            bArr = AbstractC0353y.b(parcel, readInt4);
                            break;
                        case 7:
                            j7 = AbstractC0353y.p(parcel, readInt4);
                            break;
                        default:
                            AbstractC0353y.r(parcel, readInt4);
                            break;
                    }
                }
                AbstractC0353y.i(parcel, s9);
                return new V4(str3, str4, u4Arr, z6, bArr, j7);
            case 4:
                int s10 = AbstractC0353y.s(parcel);
                byte[] bArr2 = null;
                while (parcel.dataPosition() < s10) {
                    int readInt5 = parcel.readInt();
                    if (((char) readInt5) != 2) {
                        AbstractC0353y.r(parcel, readInt5);
                    } else {
                        bArr2 = AbstractC0353y.b(parcel, readInt5);
                    }
                }
                AbstractC0353y.i(parcel, s10);
                return new W4(bArr2);
            case 5:
                int s11 = AbstractC0353y.s(parcel);
                String str5 = null;
                byte[] bArr3 = null;
                byte[][] bArr4 = null;
                byte[][] bArr5 = null;
                byte[][] bArr6 = null;
                byte[][] bArr7 = null;
                int[] iArr = null;
                byte[][] bArr8 = null;
                int[] iArr2 = null;
                byte[][] bArr9 = null;
                while (parcel.dataPosition() < s11) {
                    int readInt6 = parcel.readInt();
                    switch ((char) readInt6) {
                        case 2:
                            str5 = AbstractC0353y.f(parcel, readInt6);
                            break;
                        case 3:
                            bArr3 = AbstractC0353y.b(parcel, readInt6);
                            break;
                        case 4:
                            bArr4 = AbstractC0353y.c(parcel, readInt6);
                            break;
                        case 5:
                            bArr5 = AbstractC0353y.c(parcel, readInt6);
                            break;
                        case 6:
                            bArr6 = AbstractC0353y.c(parcel, readInt6);
                            break;
                        case 7:
                            bArr7 = AbstractC0353y.c(parcel, readInt6);
                            break;
                        case '\b':
                            iArr = AbstractC0353y.d(parcel, readInt6);
                            break;
                        case '\t':
                            bArr8 = AbstractC0353y.c(parcel, readInt6);
                            break;
                        case '\n':
                            iArr2 = AbstractC0353y.d(parcel, readInt6);
                            break;
                        case 11:
                            bArr9 = AbstractC0353y.c(parcel, readInt6);
                            break;
                        default:
                            AbstractC0353y.r(parcel, readInt6);
                            break;
                    }
                }
                AbstractC0353y.i(parcel, s11);
                return new X4(str5, bArr3, bArr4, bArr5, bArr6, bArr7, iArr, bArr8, iArr2, bArr9);
            case 6:
                int s12 = AbstractC0353y.s(parcel);
                boolean z7 = false;
                int i7 = 0;
                int i8 = 0;
                int i9 = 0;
                String str6 = null;
                String str7 = null;
                byte[] bArr10 = null;
                double d4 = 0.0d;
                long j8 = 0;
                while (parcel.dataPosition() < s12) {
                    int readInt7 = parcel.readInt();
                    switch ((char) readInt7) {
                        case 2:
                            str6 = AbstractC0353y.f(parcel, readInt7);
                            break;
                        case 3:
                            j8 = AbstractC0353y.p(parcel, readInt7);
                            break;
                        case 4:
                            z7 = AbstractC0353y.j(parcel, readInt7);
                            break;
                        case 5:
                            AbstractC0353y.t(parcel, readInt7, 8);
                            d4 = parcel.readDouble();
                            break;
                        case 6:
                            str7 = AbstractC0353y.f(parcel, readInt7);
                            break;
                        case 7:
                            bArr10 = AbstractC0353y.b(parcel, readInt7);
                            break;
                        case '\b':
                            i7 = AbstractC0353y.o(parcel, readInt7);
                            break;
                        case '\t':
                            i8 = AbstractC0353y.o(parcel, readInt7);
                            break;
                        case '\n':
                            i9 = AbstractC0353y.o(parcel, readInt7);
                            break;
                        default:
                            AbstractC0353y.r(parcel, readInt7);
                            break;
                    }
                }
                AbstractC0353y.i(parcel, s12);
                return new Y4(str6, j8, z7, d4, str7, bArr10, i7, i8, i9);
            case 7:
                int s13 = AbstractC0353y.s(parcel);
                boolean z8 = false;
                String str8 = null;
                String str9 = null;
                Y4 y42 = null;
                while (parcel.dataPosition() < s13) {
                    int readInt8 = parcel.readInt();
                    char c9 = (char) readInt8;
                    if (c9 == 2) {
                        str8 = AbstractC0353y.f(parcel, readInt8);
                    } else if (c9 == 3) {
                        str9 = AbstractC0353y.f(parcel, readInt8);
                    } else if (c9 == 4) {
                        y42 = (Y4) AbstractC0353y.e(parcel, readInt8, Y4.CREATOR);
                    } else if (c9 != 5) {
                        AbstractC0353y.r(parcel, readInt8);
                    } else {
                        z8 = AbstractC0353y.j(parcel, readInt8);
                    }
                }
                AbstractC0353y.i(parcel, s13);
                return new Z4(str8, str9, y42, z8);
            case 8:
                int s14 = AbstractC0353y.s(parcel);
                ArrayList arrayList = null;
                while (parcel.dataPosition() < s14) {
                    int readInt9 = parcel.readInt();
                    if (((char) readInt9) != 2) {
                        AbstractC0353y.r(parcel, readInt9);
                    } else {
                        arrayList = AbstractC0353y.h(parcel, readInt9, Z4.CREATOR);
                    }
                }
                AbstractC0353y.i(parcel, s14);
                return new C0778a5(arrayList);
            default:
                int s15 = AbstractC0353y.s(parcel);
                int i10 = 0;
                int i11 = 0;
                while (parcel.dataPosition() < s15) {
                    int readInt10 = parcel.readInt();
                    char c10 = (char) readInt10;
                    if (c10 == 1) {
                        i10 = AbstractC0353y.o(parcel, readInt10);
                    } else if (c10 != 2) {
                        AbstractC0353y.r(parcel, readInt10);
                    } else {
                        i11 = AbstractC0353y.o(parcel, readInt10);
                    }
                }
                AbstractC0353y.i(parcel, s15);
                return new C0788b5(i10, i11);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i5) {
        switch (this.f7370a) {
            case 0:
                return new C0846h3[i5];
            case 1:
                return new C0866j3[i5];
            case 2:
                return new U4[i5];
            case 3:
                return new V4[i5];
            case 4:
                return new W4[i5];
            case 5:
                return new X4[i5];
            case 6:
                return new Y4[i5];
            case 7:
                return new Z4[i5];
            case 8:
                return new C0778a5[i5];
            default:
                return new C0788b5[i5];
        }
    }
}
