package O2;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: O2.r8, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0332r8 {
    public static void a(Parcel parcel, int i6, Bundle bundle) {
        if (bundle == null) {
            return;
        }
        int l4 = l(parcel, i6);
        parcel.writeBundle(bundle);
        m(parcel, l4);
    }

    public static void b(Parcel parcel, int i6, byte[] bArr) {
        if (bArr == null) {
            return;
        }
        int l4 = l(parcel, i6);
        parcel.writeByteArray(bArr);
        m(parcel, l4);
    }

    public static void c(Parcel parcel, int i6, Float f2) {
        if (f2 == null) {
            return;
        }
        k(parcel, i6, 4);
        parcel.writeFloat(f2.floatValue());
    }

    public static void d(Parcel parcel, int i6, IBinder iBinder) {
        if (iBinder == null) {
            return;
        }
        int l4 = l(parcel, i6);
        parcel.writeStrongBinder(iBinder);
        m(parcel, l4);
    }

    public static void e(Parcel parcel, int i6, int[] iArr) {
        if (iArr == null) {
            return;
        }
        int l4 = l(parcel, i6);
        parcel.writeIntArray(iArr);
        m(parcel, l4);
    }

    public static void f(Parcel parcel, int i6, Parcelable parcelable, int i7) {
        if (parcelable == null) {
            return;
        }
        int l4 = l(parcel, i6);
        parcelable.writeToParcel(parcel, i7);
        m(parcel, l4);
    }

    public static void g(Parcel parcel, int i6, String str) {
        if (str == null) {
            return;
        }
        int l4 = l(parcel, i6);
        parcel.writeString(str);
        m(parcel, l4);
    }

    public static void h(Parcel parcel, int i6, String[] strArr) {
        if (strArr == null) {
            return;
        }
        int l4 = l(parcel, i6);
        parcel.writeStringArray(strArr);
        m(parcel, l4);
    }

    public static void i(Parcel parcel, int i6, Parcelable[] parcelableArr, int i7) {
        if (parcelableArr == null) {
            return;
        }
        int l4 = l(parcel, i6);
        parcel.writeInt(parcelableArr.length);
        for (Parcelable parcelable : parcelableArr) {
            if (parcelable == null) {
                parcel.writeInt(0);
            } else {
                int dataPosition = parcel.dataPosition();
                parcel.writeInt(1);
                int dataPosition2 = parcel.dataPosition();
                parcelable.writeToParcel(parcel, i7);
                int dataPosition3 = parcel.dataPosition();
                parcel.setDataPosition(dataPosition);
                parcel.writeInt(dataPosition3 - dataPosition2);
                parcel.setDataPosition(dataPosition3);
            }
        }
        m(parcel, l4);
    }

    public static void j(Parcel parcel, int i6, List list) {
        if (list == null) {
            return;
        }
        int l4 = l(parcel, i6);
        int size = list.size();
        parcel.writeInt(size);
        for (int i7 = 0; i7 < size; i7++) {
            Parcelable parcelable = (Parcelable) list.get(i7);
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
        m(parcel, l4);
    }

    public static void k(Parcel parcel, int i6, int i7) {
        parcel.writeInt(i6 | (i7 << 16));
    }

    public static int l(Parcel parcel, int i6) {
        parcel.writeInt(i6 | (-65536));
        parcel.writeInt(0);
        return parcel.dataPosition();
    }

    public static void m(Parcel parcel, int i6) {
        int dataPosition = parcel.dataPosition();
        parcel.setDataPosition(i6 - 4);
        parcel.writeInt(dataPosition - i6);
        parcel.setDataPosition(dataPosition);
    }
}
