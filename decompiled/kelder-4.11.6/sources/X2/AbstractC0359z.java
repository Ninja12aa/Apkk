package X2;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* renamed from: X2.z, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0359z {
    public static void a(Parcel parcel, int i5, Bundle bundle) {
        if (bundle == null) {
            return;
        }
        int l6 = l(parcel, i5);
        parcel.writeBundle(bundle);
        m(parcel, l6);
    }

    public static void b(Parcel parcel, int i5, byte[] bArr) {
        if (bArr == null) {
            return;
        }
        int l6 = l(parcel, i5);
        parcel.writeByteArray(bArr);
        m(parcel, l6);
    }

    public static void c(Parcel parcel, int i5, byte[][] bArr) {
        if (bArr == null) {
            return;
        }
        int l6 = l(parcel, i5);
        parcel.writeInt(bArr.length);
        for (byte[] bArr2 : bArr) {
            parcel.writeByteArray(bArr2);
        }
        m(parcel, l6);
    }

    public static void d(Parcel parcel, int i5, Float f6) {
        if (f6 == null) {
            return;
        }
        k(parcel, i5, 4);
        parcel.writeFloat(f6.floatValue());
    }

    public static void e(Parcel parcel, int i5, IBinder iBinder) {
        if (iBinder == null) {
            return;
        }
        int l6 = l(parcel, i5);
        parcel.writeStrongBinder(iBinder);
        m(parcel, l6);
    }

    public static void f(Parcel parcel, int i5, int[] iArr) {
        if (iArr == null) {
            return;
        }
        int l6 = l(parcel, i5);
        parcel.writeIntArray(iArr);
        m(parcel, l6);
    }

    public static void g(Parcel parcel, int i5, Parcelable parcelable, int i6) {
        if (parcelable == null) {
            return;
        }
        int l6 = l(parcel, i5);
        parcelable.writeToParcel(parcel, i6);
        m(parcel, l6);
    }

    public static void h(Parcel parcel, int i5, String str) {
        if (str == null) {
            return;
        }
        int l6 = l(parcel, i5);
        parcel.writeString(str);
        m(parcel, l6);
    }

    public static void i(Parcel parcel, int i5, Parcelable[] parcelableArr, int i6) {
        if (parcelableArr == null) {
            return;
        }
        int l6 = l(parcel, i5);
        parcel.writeInt(parcelableArr.length);
        for (Parcelable parcelable : parcelableArr) {
            if (parcelable == null) {
                parcel.writeInt(0);
            } else {
                int dataPosition = parcel.dataPosition();
                parcel.writeInt(1);
                int dataPosition2 = parcel.dataPosition();
                parcelable.writeToParcel(parcel, i6);
                int dataPosition3 = parcel.dataPosition();
                parcel.setDataPosition(dataPosition);
                parcel.writeInt(dataPosition3 - dataPosition2);
                parcel.setDataPosition(dataPosition3);
            }
        }
        m(parcel, l6);
    }

    public static void j(Parcel parcel, int i5, List list) {
        if (list == null) {
            return;
        }
        int l6 = l(parcel, i5);
        int size = list.size();
        parcel.writeInt(size);
        for (int i6 = 0; i6 < size; i6++) {
            Parcelable parcelable = (Parcelable) list.get(i6);
            if (parcelable == null) {
                parcel.writeInt(0);
            } else {
                int dataPosition = parcel.dataPosition();
                parcel.writeInt(1);
                int dataPosition2 = parcel.dataPosition();
                parcelable.writeToParcel(parcel, 0);
                int dataPosition3 = parcel.dataPosition();
                parcel.setDataPosition(dataPosition);
                parcel.writeInt(dataPosition3 - dataPosition2);
                parcel.setDataPosition(dataPosition3);
            }
        }
        m(parcel, l6);
    }

    public static void k(Parcel parcel, int i5, int i6) {
        parcel.writeInt(i5 | (i6 << 16));
    }

    public static int l(Parcel parcel, int i5) {
        parcel.writeInt(i5 | (-65536));
        parcel.writeInt(0);
        return parcel.dataPosition();
    }

    public static void m(Parcel parcel, int i5) {
        int dataPosition = parcel.dataPosition();
        parcel.setDataPosition(i5 - 4);
        parcel.writeInt(dataPosition - i5);
        parcel.setDataPosition(dataPosition);
    }
}
