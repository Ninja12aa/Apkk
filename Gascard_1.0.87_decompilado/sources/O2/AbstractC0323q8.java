package O2;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import w2.C1869b;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: O2.q8, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0323q8 {
    public static Bundle a(Parcel parcel, int i6) {
        int r6 = r(parcel, i6);
        int dataPosition = parcel.dataPosition();
        if (r6 == 0) {
            return null;
        }
        Bundle readBundle = parcel.readBundle();
        parcel.setDataPosition(dataPosition + r6);
        return readBundle;
    }

    public static byte[] b(Parcel parcel, int i6) {
        int r6 = r(parcel, i6);
        int dataPosition = parcel.dataPosition();
        if (r6 == 0) {
            return null;
        }
        byte[] createByteArray = parcel.createByteArray();
        parcel.setDataPosition(dataPosition + r6);
        return createByteArray;
    }

    public static int[] c(Parcel parcel, int i6) {
        int r6 = r(parcel, i6);
        int dataPosition = parcel.dataPosition();
        if (r6 == 0) {
            return null;
        }
        int[] createIntArray = parcel.createIntArray();
        parcel.setDataPosition(dataPosition + r6);
        return createIntArray;
    }

    public static Parcelable d(Parcel parcel, int i6, Parcelable.Creator creator) {
        int r6 = r(parcel, i6);
        int dataPosition = parcel.dataPosition();
        if (r6 == 0) {
            return null;
        }
        Parcelable parcelable = (Parcelable) creator.createFromParcel(parcel);
        parcel.setDataPosition(dataPosition + r6);
        return parcelable;
    }

    public static String e(Parcel parcel, int i6) {
        int r6 = r(parcel, i6);
        int dataPosition = parcel.dataPosition();
        if (r6 == 0) {
            return null;
        }
        String readString = parcel.readString();
        parcel.setDataPosition(dataPosition + r6);
        return readString;
    }

    public static String[] f(Parcel parcel, int i6) {
        int r6 = r(parcel, i6);
        int dataPosition = parcel.dataPosition();
        if (r6 == 0) {
            return null;
        }
        String[] createStringArray = parcel.createStringArray();
        parcel.setDataPosition(dataPosition + r6);
        return createStringArray;
    }

    public static Object[] g(Parcel parcel, int i6, Parcelable.Creator creator) {
        int r6 = r(parcel, i6);
        int dataPosition = parcel.dataPosition();
        if (r6 == 0) {
            return null;
        }
        Object[] createTypedArray = parcel.createTypedArray(creator);
        parcel.setDataPosition(dataPosition + r6);
        return createTypedArray;
    }

    public static ArrayList h(Parcel parcel, int i6, Parcelable.Creator creator) {
        int r6 = r(parcel, i6);
        int dataPosition = parcel.dataPosition();
        if (r6 == 0) {
            return null;
        }
        ArrayList createTypedArrayList = parcel.createTypedArrayList(creator);
        parcel.setDataPosition(dataPosition + r6);
        return createTypedArrayList;
    }

    public static void i(Parcel parcel, int i6) {
        if (parcel.dataPosition() == i6) {
            return;
        }
        StringBuilder sb = new StringBuilder(String.valueOf(i6).length() + 26);
        sb.append("Overread allowed size end=");
        sb.append(i6);
        throw new C1869b(sb.toString(), parcel);
    }

    public static boolean j(Parcel parcel, int i6) {
        u(parcel, i6, 4);
        if (parcel.readInt() != 0) {
            return true;
        }
        return false;
    }

    public static byte k(Parcel parcel, int i6) {
        u(parcel, i6, 4);
        return (byte) parcel.readInt();
    }

    public static double l(Parcel parcel, int i6) {
        u(parcel, i6, 8);
        return parcel.readDouble();
    }

    public static float m(Parcel parcel, int i6) {
        u(parcel, i6, 4);
        return parcel.readFloat();
    }

    public static Float n(Parcel parcel, int i6) {
        int r6 = r(parcel, i6);
        if (r6 == 0) {
            return null;
        }
        v(parcel, r6, 4);
        return Float.valueOf(parcel.readFloat());
    }

    public static IBinder o(Parcel parcel, int i6) {
        int r6 = r(parcel, i6);
        int dataPosition = parcel.dataPosition();
        if (r6 == 0) {
            return null;
        }
        IBinder readStrongBinder = parcel.readStrongBinder();
        parcel.setDataPosition(dataPosition + r6);
        return readStrongBinder;
    }

    public static int p(Parcel parcel, int i6) {
        u(parcel, i6, 4);
        return parcel.readInt();
    }

    public static long q(Parcel parcel, int i6) {
        u(parcel, i6, 8);
        return parcel.readLong();
    }

    public static int r(Parcel parcel, int i6) {
        if ((i6 & (-65536)) != -65536) {
            return (char) (i6 >> 16);
        }
        return parcel.readInt();
    }

    public static void s(Parcel parcel, int i6) {
        parcel.setDataPosition(parcel.dataPosition() + r(parcel, i6));
    }

    public static int t(Parcel parcel) {
        int readInt = parcel.readInt();
        int r6 = r(parcel, readInt);
        char c6 = (char) readInt;
        int dataPosition = parcel.dataPosition();
        if (c6 == 20293) {
            int i6 = r6 + dataPosition;
            if (i6 >= dataPosition && i6 <= parcel.dataSize()) {
                return i6;
            }
            StringBuilder sb = new StringBuilder(String.valueOf(dataPosition).length() + 32 + String.valueOf(i6).length());
            sb.append("Size read is invalid start=");
            sb.append(dataPosition);
            sb.append(" end=");
            sb.append(i6);
            throw new C1869b(sb.toString(), parcel);
        }
        throw new C1869b("Expected object header. Got 0x".concat(String.valueOf(Integer.toHexString(readInt))), parcel);
    }

    public static void u(Parcel parcel, int i6, int i7) {
        int r6 = r(parcel, i6);
        if (r6 == i7) {
            return;
        }
        String hexString = Integer.toHexString(r6);
        int length = String.valueOf(i7).length();
        StringBuilder sb = new StringBuilder(String.valueOf(hexString).length() + length + 19 + String.valueOf(r6).length() + 4 + 1);
        sb.append("Expected size ");
        sb.append(i7);
        sb.append(" got ");
        sb.append(r6);
        sb.append(" (0x");
        sb.append(hexString);
        sb.append(")");
        throw new C1869b(sb.toString(), parcel);
    }

    public static void v(Parcel parcel, int i6, int i7) {
        if (i6 == i7) {
            return;
        }
        String hexString = Integer.toHexString(i6);
        int length = String.valueOf(i7).length();
        StringBuilder sb = new StringBuilder(String.valueOf(hexString).length() + length + 19 + String.valueOf(i6).length() + 4 + 1);
        sb.append("Expected size ");
        sb.append(i7);
        sb.append(" got ");
        sb.append(i6);
        sb.append(" (0x");
        sb.append(hexString);
        sb.append(")");
        throw new C1869b(sb.toString(), parcel);
    }
}
