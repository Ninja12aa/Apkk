package p291s5;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.9.0 */
/* JADX INFO: loaded from: classes.dex */
public class c {
    private c() {
    }

    public static void a(@NonNull Parcel parcel, int i10, @NonNull Bundle bundle) {
        if (bundle == null) {
            return;
        }
        int iP = p(i10, parcel);
        parcel.writeBundle(bundle);
        q(iP, parcel);
    }

    public static void b(@NonNull Parcel parcel, int i10, @NonNull byte[] bArr) {
        if (bArr == null) {
            return;
        }
        int iP = p(i10, parcel);
        parcel.writeByteArray(bArr);
        q(iP, parcel);
    }

    public static void c(@NonNull Parcel parcel, int i10, @NonNull byte[][] bArr) {
        if (bArr == null) {
            return;
        }
        int iP = p(i10, parcel);
        parcel.writeInt(bArr.length);
        for (byte[] bArr2 : bArr) {
            parcel.writeByteArray(bArr2);
        }
        q(iP, parcel);
    }

    public static void d(@NonNull Parcel parcel, int i10, @NonNull Float f10) {
        if (f10 == null) {
            return;
        }
        o(parcel, i10, 4);
        parcel.writeFloat(f10.floatValue());
    }

    public static void e(@NonNull Parcel parcel, int i10, @NonNull IBinder iBinder) {
        if (iBinder == null) {
            return;
        }
        int iP = p(i10, parcel);
        parcel.writeStrongBinder(iBinder);
        q(iP, parcel);
    }

    public static void f(@NonNull Parcel parcel, int i10, @NonNull int[] iArr) {
        if (iArr == null) {
            return;
        }
        int iP = p(i10, parcel);
        parcel.writeIntArray(iArr);
        q(iP, parcel);
    }

    public static void g(@NonNull Parcel parcel, int i10, @NonNull List list) {
        if (list == null) {
            return;
        }
        int iP = p(i10, parcel);
        int size = list.size();
        parcel.writeInt(size);
        for (int i11 = 0; i11 < size; i11++) {
            parcel.writeInt(((Integer) list.get(i11)).intValue());
        }
        q(iP, parcel);
    }

    public static void h(@NonNull Parcel parcel, int i10, @NonNull Long l9) {
        if (l9 == null) {
            return;
        }
        o(parcel, i10, 8);
        parcel.writeLong(l9.longValue());
    }

    public static void i(@NonNull Parcel parcel, int i10, @NonNull Parcelable parcelable, int i11) {
        if (parcelable == null) {
            return;
        }
        int iP = p(i10, parcel);
        parcelable.writeToParcel(parcel, i11);
        q(iP, parcel);
    }

    public static void j(@NonNull Parcel parcel, int i10, @NonNull String str) {
        if (str == null) {
            return;
        }
        int iP = p(i10, parcel);
        parcel.writeString(str);
        q(iP, parcel);
    }

    public static void k(@NonNull Parcel parcel, int i10, @NonNull String[] strArr) {
        if (strArr == null) {
            return;
        }
        int iP = p(i10, parcel);
        parcel.writeStringArray(strArr);
        q(iP, parcel);
    }

    public static void l(@NonNull Parcel parcel, int i10, @NonNull List list) {
        if (list == null) {
            return;
        }
        int iP = p(i10, parcel);
        parcel.writeStringList(list);
        q(iP, parcel);
    }

    public static void m(@NonNull Parcel parcel, int i10, @NonNull Parcelable[] parcelableArr, int i11) {
        if (parcelableArr == null) {
            return;
        }
        int iP = p(i10, parcel);
        parcel.writeInt(parcelableArr.length);
        for (Parcelable parcelable : parcelableArr) {
            if (parcelable == null) {
                parcel.writeInt(0);
            } else {
                int iDataPosition = parcel.dataPosition();
                parcel.writeInt(1);
                int iDataPosition2 = parcel.dataPosition();
                parcelable.writeToParcel(parcel, i11);
                int iDataPosition3 = parcel.dataPosition();
                parcel.setDataPosition(iDataPosition);
                parcel.writeInt(iDataPosition3 - iDataPosition2);
                parcel.setDataPosition(iDataPosition3);
            }
        }
        q(iP, parcel);
    }

    public static void n(@NonNull Parcel parcel, int i10, @NonNull List list) {
        if (list == null) {
            return;
        }
        int iP = p(i10, parcel);
        int size = list.size();
        parcel.writeInt(size);
        for (int i11 = 0; i11 < size; i11++) {
            Parcelable parcelable = (Parcelable) list.get(i11);
            if (parcelable == null) {
                parcel.writeInt(0);
            } else {
                int iDataPosition = parcel.dataPosition();
                parcel.writeInt(1);
                int iDataPosition2 = parcel.dataPosition();
                parcelable.writeToParcel(parcel, 0);
                int iDataPosition3 = parcel.dataPosition();
                parcel.setDataPosition(iDataPosition);
                parcel.writeInt(iDataPosition3 - iDataPosition2);
                parcel.setDataPosition(iDataPosition3);
            }
        }
        q(iP, parcel);
    }

    public static void o(Parcel parcel, int i10, int i11) {
        parcel.writeInt(i10 | (i11 << 16));
    }

    public static int p(int i10, Parcel parcel) {
        parcel.writeInt(i10 | (-65536));
        parcel.writeInt(0);
        return parcel.dataPosition();
    }

    public static void q(int i10, Parcel parcel) {
        int iDataPosition = parcel.dataPosition();
        parcel.setDataPosition(i10 - 4);
        parcel.writeInt(iDataPosition - i10);
        parcel.setDataPosition(iDataPosition);
    }
}
