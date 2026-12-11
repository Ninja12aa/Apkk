package X2;

import B.AbstractC0020i;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import u.AbstractC1781v;

/* renamed from: X2.y, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0353y {
    public static Bundle a(Parcel parcel, int i5) {
        int q2 = q(parcel, i5);
        int dataPosition = parcel.dataPosition();
        if (q2 == 0) {
            return null;
        }
        Bundle readBundle = parcel.readBundle();
        parcel.setDataPosition(dataPosition + q2);
        return readBundle;
    }

    public static byte[] b(Parcel parcel, int i5) {
        int q2 = q(parcel, i5);
        int dataPosition = parcel.dataPosition();
        if (q2 == 0) {
            return null;
        }
        byte[] createByteArray = parcel.createByteArray();
        parcel.setDataPosition(dataPosition + q2);
        return createByteArray;
    }

    public static byte[][] c(Parcel parcel, int i5) {
        int q2 = q(parcel, i5);
        int dataPosition = parcel.dataPosition();
        if (q2 == 0) {
            return null;
        }
        int readInt = parcel.readInt();
        byte[][] bArr = new byte[readInt][];
        for (int i6 = 0; i6 < readInt; i6++) {
            bArr[i6] = parcel.createByteArray();
        }
        parcel.setDataPosition(dataPosition + q2);
        return bArr;
    }

    public static int[] d(Parcel parcel, int i5) {
        int q2 = q(parcel, i5);
        int dataPosition = parcel.dataPosition();
        if (q2 == 0) {
            return null;
        }
        int[] createIntArray = parcel.createIntArray();
        parcel.setDataPosition(dataPosition + q2);
        return createIntArray;
    }

    public static Parcelable e(Parcel parcel, int i5, Parcelable.Creator creator) {
        int q2 = q(parcel, i5);
        int dataPosition = parcel.dataPosition();
        if (q2 == 0) {
            return null;
        }
        Parcelable parcelable = (Parcelable) creator.createFromParcel(parcel);
        parcel.setDataPosition(dataPosition + q2);
        return parcelable;
    }

    public static String f(Parcel parcel, int i5) {
        int q2 = q(parcel, i5);
        int dataPosition = parcel.dataPosition();
        if (q2 == 0) {
            return null;
        }
        String readString = parcel.readString();
        parcel.setDataPosition(dataPosition + q2);
        return readString;
    }

    public static Object[] g(Parcel parcel, int i5, Parcelable.Creator creator) {
        int q2 = q(parcel, i5);
        int dataPosition = parcel.dataPosition();
        if (q2 == 0) {
            return null;
        }
        Object[] createTypedArray = parcel.createTypedArray(creator);
        parcel.setDataPosition(dataPosition + q2);
        return createTypedArray;
    }

    public static ArrayList h(Parcel parcel, int i5, Parcelable.Creator creator) {
        int q2 = q(parcel, i5);
        int dataPosition = parcel.dataPosition();
        if (q2 == 0) {
            return null;
        }
        ArrayList createTypedArrayList = parcel.createTypedArrayList(creator);
        parcel.setDataPosition(dataPosition + q2);
        return createTypedArrayList;
    }

    public static void i(Parcel parcel, int i5) {
        if (parcel.dataPosition() != i5) {
            throw new G2.b(AbstractC0020i.l(new StringBuilder(String.valueOf(i5).length() + 26), "Overread allowed size end=", i5), parcel);
        }
    }

    public static boolean j(Parcel parcel, int i5) {
        t(parcel, i5, 4);
        return parcel.readInt() != 0;
    }

    public static byte k(Parcel parcel, int i5) {
        t(parcel, i5, 4);
        return (byte) parcel.readInt();
    }

    public static float l(Parcel parcel, int i5) {
        t(parcel, i5, 4);
        return parcel.readFloat();
    }

    public static Float m(Parcel parcel, int i5) {
        int q2 = q(parcel, i5);
        if (q2 == 0) {
            return null;
        }
        u(parcel, q2, 4);
        return Float.valueOf(parcel.readFloat());
    }

    public static IBinder n(Parcel parcel, int i5) {
        int q2 = q(parcel, i5);
        int dataPosition = parcel.dataPosition();
        if (q2 == 0) {
            return null;
        }
        IBinder readStrongBinder = parcel.readStrongBinder();
        parcel.setDataPosition(dataPosition + q2);
        return readStrongBinder;
    }

    public static int o(Parcel parcel, int i5) {
        t(parcel, i5, 4);
        return parcel.readInt();
    }

    public static long p(Parcel parcel, int i5) {
        t(parcel, i5, 8);
        return parcel.readLong();
    }

    public static int q(Parcel parcel, int i5) {
        return (i5 & (-65536)) != -65536 ? (char) (i5 >> 16) : parcel.readInt();
    }

    public static void r(Parcel parcel, int i5) {
        parcel.setDataPosition(parcel.dataPosition() + q(parcel, i5));
    }

    public static int s(Parcel parcel) {
        int readInt = parcel.readInt();
        int q2 = q(parcel, readInt);
        char c6 = (char) readInt;
        int dataPosition = parcel.dataPosition();
        if (c6 != 20293) {
            throw new G2.b("Expected object header. Got 0x".concat(String.valueOf(Integer.toHexString(readInt))), parcel);
        }
        int i5 = q2 + dataPosition;
        if (i5 >= dataPosition && i5 <= parcel.dataSize()) {
            return i5;
        }
        StringBuilder sb = new StringBuilder(String.valueOf(dataPosition).length() + 32 + String.valueOf(i5).length());
        sb.append("Size read is invalid start=");
        sb.append(dataPosition);
        sb.append(" end=");
        sb.append(i5);
        throw new G2.b(sb.toString(), parcel);
    }

    public static void t(Parcel parcel, int i5, int i6) {
        int q2 = q(parcel, i5);
        if (q2 == i6) {
            return;
        }
        String hexString = Integer.toHexString(q2);
        int length = String.valueOf(i6).length();
        StringBuilder sb = new StringBuilder(String.valueOf(hexString).length() + length + 19 + String.valueOf(q2).length() + 4 + 1);
        sb.append("Expected size ");
        sb.append(i6);
        sb.append(" got ");
        sb.append(q2);
        throw new G2.b(AbstractC1781v.f(sb, " (0x", hexString, ")"), parcel);
    }

    public static void u(Parcel parcel, int i5, int i6) {
        if (i5 == i6) {
            return;
        }
        String hexString = Integer.toHexString(i5);
        int length = String.valueOf(i6).length();
        StringBuilder sb = new StringBuilder(String.valueOf(hexString).length() + length + 19 + String.valueOf(i5).length() + 4 + 1);
        sb.append("Expected size ");
        sb.append(i6);
        sb.append(" got ");
        sb.append(i5);
        throw new G2.b(AbstractC1781v.f(sb, " (0x", hexString, ")"), parcel);
    }
}
