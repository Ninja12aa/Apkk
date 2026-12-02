package u1;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class b {
    private static int A(Parcel parcel, int i6) {
        parcel.writeInt(i6 | (-65536));
        parcel.writeInt(0);
        return parcel.dataPosition();
    }

    private static void B(Parcel parcel, int i6) {
        int dataPosition = parcel.dataPosition();
        parcel.setDataPosition(i6 - 4);
        parcel.writeInt(dataPosition - i6);
        parcel.setDataPosition(dataPosition);
    }

    private static void C(Parcel parcel, int i6, int i7) {
        parcel.writeInt(i6 | (i7 << 16));
    }

    private static void D(Parcel parcel, Parcelable parcelable, int i6) {
        int dataPosition = parcel.dataPosition();
        parcel.writeInt(1);
        int dataPosition2 = parcel.dataPosition();
        parcelable.writeToParcel(parcel, i6);
        int dataPosition3 = parcel.dataPosition();
        parcel.setDataPosition(dataPosition);
        parcel.writeInt(dataPosition3 - dataPosition2);
        parcel.setDataPosition(dataPosition3);
    }

    public static int a(Parcel parcel) {
        return A(parcel, 20293);
    }

    public static void b(Parcel parcel, int i6) {
        B(parcel, i6);
    }

    public static void c(Parcel parcel, int i6, boolean z6) {
        C(parcel, i6, 4);
        parcel.writeInt(z6 ? 1 : 0);
    }

    public static void d(Parcel parcel, int i6, Boolean bool, boolean z6) {
        if (bool == null) {
            if (z6) {
                C(parcel, i6, 0);
            }
        } else {
            C(parcel, i6, 4);
            parcel.writeInt(bool.booleanValue() ? 1 : 0);
        }
    }

    public static void e(Parcel parcel, int i6, Bundle bundle, boolean z6) {
        if (bundle == null) {
            if (z6) {
                C(parcel, i6, 0);
            }
        } else {
            int A = A(parcel, i6);
            parcel.writeBundle(bundle);
            B(parcel, A);
        }
    }

    public static void f(Parcel parcel, int i6, byte b7) {
        C(parcel, i6, 4);
        parcel.writeInt(b7);
    }

    public static void g(Parcel parcel, int i6, byte[] bArr, boolean z6) {
        if (bArr == null) {
            if (z6) {
                C(parcel, i6, 0);
            }
        } else {
            int A = A(parcel, i6);
            parcel.writeByteArray(bArr);
            B(parcel, A);
        }
    }

    public static void h(Parcel parcel, int i6, double d6) {
        C(parcel, i6, 8);
        parcel.writeDouble(d6);
    }

    public static void i(Parcel parcel, int i6, Double d6, boolean z6) {
        if (d6 == null) {
            if (z6) {
                C(parcel, i6, 0);
            }
        } else {
            C(parcel, i6, 8);
            parcel.writeDouble(d6.doubleValue());
        }
    }

    public static void j(Parcel parcel, int i6, float f6) {
        C(parcel, i6, 4);
        parcel.writeFloat(f6);
    }

    public static void k(Parcel parcel, int i6, Float f6, boolean z6) {
        if (f6 == null) {
            if (z6) {
                C(parcel, i6, 0);
            }
        } else {
            C(parcel, i6, 4);
            parcel.writeFloat(f6.floatValue());
        }
    }

    public static void l(Parcel parcel, int i6, IBinder iBinder, boolean z6) {
        if (iBinder == null) {
            if (z6) {
                C(parcel, i6, 0);
            }
        } else {
            int A = A(parcel, i6);
            parcel.writeStrongBinder(iBinder);
            B(parcel, A);
        }
    }

    public static void m(Parcel parcel, int i6, int i7) {
        C(parcel, i6, 4);
        parcel.writeInt(i7);
    }

    public static void n(Parcel parcel, int i6, int[] iArr, boolean z6) {
        if (iArr == null) {
            if (z6) {
                C(parcel, i6, 0);
            }
        } else {
            int A = A(parcel, i6);
            parcel.writeIntArray(iArr);
            B(parcel, A);
        }
    }

    public static void o(Parcel parcel, int i6, Integer num, boolean z6) {
        if (num == null) {
            if (z6) {
                C(parcel, i6, 0);
            }
        } else {
            C(parcel, i6, 4);
            parcel.writeInt(num.intValue());
        }
    }

    public static void p(Parcel parcel, int i6, List list, boolean z6) {
        if (list == null) {
            if (z6) {
                C(parcel, i6, 0);
            }
        } else {
            int A = A(parcel, i6);
            parcel.writeList(list);
            B(parcel, A);
        }
    }

    public static void q(Parcel parcel, int i6, long j6) {
        C(parcel, i6, 8);
        parcel.writeLong(j6);
    }

    public static void r(Parcel parcel, int i6, Long l6, boolean z6) {
        if (l6 == null) {
            if (z6) {
                C(parcel, i6, 0);
            }
        } else {
            C(parcel, i6, 8);
            parcel.writeLong(l6.longValue());
        }
    }

    public static void s(Parcel parcel, int i6, Parcel parcel2, boolean z6) {
        if (parcel2 == null) {
            if (z6) {
                C(parcel, i6, 0);
            }
        } else {
            int A = A(parcel, i6);
            parcel.appendFrom(parcel2, 0, parcel2.dataSize());
            B(parcel, A);
        }
    }

    public static void t(Parcel parcel, int i6, Parcelable parcelable, int i7, boolean z6) {
        if (parcelable == null) {
            if (z6) {
                C(parcel, i6, 0);
            }
        } else {
            int A = A(parcel, i6);
            parcelable.writeToParcel(parcel, i7);
            B(parcel, A);
        }
    }

    public static void u(Parcel parcel, int i6, short s6) {
        C(parcel, i6, 4);
        parcel.writeInt(s6);
    }

    public static void v(Parcel parcel, int i6, String str, boolean z6) {
        if (str == null) {
            if (z6) {
                C(parcel, i6, 0);
            }
        } else {
            int A = A(parcel, i6);
            parcel.writeString(str);
            B(parcel, A);
        }
    }

    public static void w(Parcel parcel, int i6, String[] strArr, boolean z6) {
        if (strArr == null) {
            if (z6) {
                C(parcel, i6, 0);
            }
        } else {
            int A = A(parcel, i6);
            parcel.writeStringArray(strArr);
            B(parcel, A);
        }
    }

    public static void x(Parcel parcel, int i6, List list, boolean z6) {
        if (list == null) {
            if (z6) {
                C(parcel, i6, 0);
            }
        } else {
            int A = A(parcel, i6);
            parcel.writeStringList(list);
            B(parcel, A);
        }
    }

    public static void y(Parcel parcel, int i6, Parcelable[] parcelableArr, int i7, boolean z6) {
        if (parcelableArr == null) {
            if (z6) {
                C(parcel, i6, 0);
                return;
            }
            return;
        }
        int A = A(parcel, i6);
        parcel.writeInt(parcelableArr.length);
        for (Parcelable parcelable : parcelableArr) {
            if (parcelable == null) {
                parcel.writeInt(0);
            } else {
                D(parcel, parcelable, i7);
            }
        }
        B(parcel, A);
    }

    public static void z(Parcel parcel, int i6, List list, boolean z6) {
        if (list == null) {
            if (z6) {
                C(parcel, i6, 0);
                return;
            }
            return;
        }
        int A = A(parcel, i6);
        int size = list.size();
        parcel.writeInt(size);
        for (int i7 = 0; i7 < size; i7++) {
            Parcelable parcelable = (Parcelable) list.get(i7);
            if (parcelable == null) {
                parcel.writeInt(0);
            } else {
                D(parcel, parcelable, 0);
            }
        }
        B(parcel, A);
    }
}
