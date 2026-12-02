package u1;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class a {

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* renamed from: u1.a$a, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0170a extends RuntimeException {
        public C0170a(String str, Parcel parcel) {
            super(str + " Parcel: pos=" + parcel.dataPosition() + " size=" + parcel.dataSize());
        }
    }

    public static float A(Parcel parcel, int i6) {
        O(parcel, i6, 4);
        return parcel.readFloat();
    }

    public static Float B(Parcel parcel, int i6) {
        int K = K(parcel, i6);
        if (K == 0) {
            return null;
        }
        N(parcel, i6, K, 4);
        return Float.valueOf(parcel.readFloat());
    }

    public static int C(Parcel parcel) {
        return parcel.readInt();
    }

    public static IBinder D(Parcel parcel, int i6) {
        int K = K(parcel, i6);
        int dataPosition = parcel.dataPosition();
        if (K == 0) {
            return null;
        }
        IBinder readStrongBinder = parcel.readStrongBinder();
        parcel.setDataPosition(dataPosition + K);
        return readStrongBinder;
    }

    public static int E(Parcel parcel, int i6) {
        O(parcel, i6, 4);
        return parcel.readInt();
    }

    public static Integer F(Parcel parcel, int i6) {
        int K = K(parcel, i6);
        if (K == 0) {
            return null;
        }
        N(parcel, i6, K, 4);
        return Integer.valueOf(parcel.readInt());
    }

    public static void G(Parcel parcel, int i6, List list, ClassLoader classLoader) {
        int K = K(parcel, i6);
        int dataPosition = parcel.dataPosition();
        if (K == 0) {
            return;
        }
        parcel.readList(list, classLoader);
        parcel.setDataPosition(dataPosition + K);
    }

    public static long H(Parcel parcel, int i6) {
        O(parcel, i6, 8);
        return parcel.readLong();
    }

    public static Long I(Parcel parcel, int i6) {
        int K = K(parcel, i6);
        if (K == 0) {
            return null;
        }
        N(parcel, i6, K, 8);
        return Long.valueOf(parcel.readLong());
    }

    public static short J(Parcel parcel, int i6) {
        O(parcel, i6, 4);
        return (short) parcel.readInt();
    }

    public static int K(Parcel parcel, int i6) {
        if ((i6 & (-65536)) != -65536) {
            return (char) (i6 >> 16);
        }
        return parcel.readInt();
    }

    public static void L(Parcel parcel, int i6) {
        parcel.setDataPosition(parcel.dataPosition() + K(parcel, i6));
    }

    public static int M(Parcel parcel) {
        int C = C(parcel);
        int K = K(parcel, C);
        int u6 = u(C);
        int dataPosition = parcel.dataPosition();
        if (u6 == 20293) {
            int i6 = K + dataPosition;
            if (i6 >= dataPosition && i6 <= parcel.dataSize()) {
                return i6;
            }
            throw new C0170a("Size read is invalid start=" + dataPosition + " end=" + i6, parcel);
        }
        throw new C0170a("Expected object header. Got 0x".concat(String.valueOf(Integer.toHexString(C))), parcel);
    }

    private static void N(Parcel parcel, int i6, int i7, int i8) {
        if (i7 == i8) {
            return;
        }
        throw new C0170a("Expected size " + i8 + " got " + i7 + " (0x" + Integer.toHexString(i7) + ")", parcel);
    }

    private static void O(Parcel parcel, int i6, int i7) {
        int K = K(parcel, i6);
        if (K == i7) {
            return;
        }
        throw new C0170a("Expected size " + i7 + " got " + K + " (0x" + Integer.toHexString(K) + ")", parcel);
    }

    public static BigDecimal a(Parcel parcel, int i6) {
        int K = K(parcel, i6);
        int dataPosition = parcel.dataPosition();
        if (K == 0) {
            return null;
        }
        byte[] createByteArray = parcel.createByteArray();
        int readInt = parcel.readInt();
        parcel.setDataPosition(dataPosition + K);
        return new BigDecimal(new BigInteger(createByteArray), readInt);
    }

    public static BigDecimal[] b(Parcel parcel, int i6) {
        int K = K(parcel, i6);
        int dataPosition = parcel.dataPosition();
        if (K == 0) {
            return null;
        }
        int readInt = parcel.readInt();
        BigDecimal[] bigDecimalArr = new BigDecimal[readInt];
        for (int i7 = 0; i7 < readInt; i7++) {
            byte[] createByteArray = parcel.createByteArray();
            bigDecimalArr[i7] = new BigDecimal(new BigInteger(createByteArray), parcel.readInt());
        }
        parcel.setDataPosition(dataPosition + K);
        return bigDecimalArr;
    }

    public static BigInteger c(Parcel parcel, int i6) {
        int K = K(parcel, i6);
        int dataPosition = parcel.dataPosition();
        if (K == 0) {
            return null;
        }
        byte[] createByteArray = parcel.createByteArray();
        parcel.setDataPosition(dataPosition + K);
        return new BigInteger(createByteArray);
    }

    public static BigInteger[] d(Parcel parcel, int i6) {
        int K = K(parcel, i6);
        int dataPosition = parcel.dataPosition();
        if (K == 0) {
            return null;
        }
        int readInt = parcel.readInt();
        BigInteger[] bigIntegerArr = new BigInteger[readInt];
        for (int i7 = 0; i7 < readInt; i7++) {
            bigIntegerArr[i7] = new BigInteger(parcel.createByteArray());
        }
        parcel.setDataPosition(dataPosition + K);
        return bigIntegerArr;
    }

    public static boolean[] e(Parcel parcel, int i6) {
        int K = K(parcel, i6);
        int dataPosition = parcel.dataPosition();
        if (K == 0) {
            return null;
        }
        boolean[] createBooleanArray = parcel.createBooleanArray();
        parcel.setDataPosition(dataPosition + K);
        return createBooleanArray;
    }

    public static Bundle f(Parcel parcel, int i6) {
        int K = K(parcel, i6);
        int dataPosition = parcel.dataPosition();
        if (K == 0) {
            return null;
        }
        Bundle readBundle = parcel.readBundle();
        parcel.setDataPosition(dataPosition + K);
        return readBundle;
    }

    public static byte[] g(Parcel parcel, int i6) {
        int K = K(parcel, i6);
        int dataPosition = parcel.dataPosition();
        if (K == 0) {
            return null;
        }
        byte[] createByteArray = parcel.createByteArray();
        parcel.setDataPosition(dataPosition + K);
        return createByteArray;
    }

    public static double[] h(Parcel parcel, int i6) {
        int K = K(parcel, i6);
        int dataPosition = parcel.dataPosition();
        if (K == 0) {
            return null;
        }
        double[] createDoubleArray = parcel.createDoubleArray();
        parcel.setDataPosition(dataPosition + K);
        return createDoubleArray;
    }

    public static float[] i(Parcel parcel, int i6) {
        int K = K(parcel, i6);
        int dataPosition = parcel.dataPosition();
        if (K == 0) {
            return null;
        }
        float[] createFloatArray = parcel.createFloatArray();
        parcel.setDataPosition(dataPosition + K);
        return createFloatArray;
    }

    public static int[] j(Parcel parcel, int i6) {
        int K = K(parcel, i6);
        int dataPosition = parcel.dataPosition();
        if (K == 0) {
            return null;
        }
        int[] createIntArray = parcel.createIntArray();
        parcel.setDataPosition(dataPosition + K);
        return createIntArray;
    }

    public static long[] k(Parcel parcel, int i6) {
        int K = K(parcel, i6);
        int dataPosition = parcel.dataPosition();
        if (K == 0) {
            return null;
        }
        long[] createLongArray = parcel.createLongArray();
        parcel.setDataPosition(dataPosition + K);
        return createLongArray;
    }

    public static Parcel l(Parcel parcel, int i6) {
        int K = K(parcel, i6);
        int dataPosition = parcel.dataPosition();
        if (K == 0) {
            return null;
        }
        Parcel obtain = Parcel.obtain();
        obtain.appendFrom(parcel, dataPosition, K);
        parcel.setDataPosition(dataPosition + K);
        return obtain;
    }

    public static Parcel[] m(Parcel parcel, int i6) {
        int K = K(parcel, i6);
        int dataPosition = parcel.dataPosition();
        if (K == 0) {
            return null;
        }
        int readInt = parcel.readInt();
        Parcel[] parcelArr = new Parcel[readInt];
        for (int i7 = 0; i7 < readInt; i7++) {
            int readInt2 = parcel.readInt();
            if (readInt2 != 0) {
                int dataPosition2 = parcel.dataPosition();
                Parcel obtain = Parcel.obtain();
                obtain.appendFrom(parcel, dataPosition2, readInt2);
                parcelArr[i7] = obtain;
                parcel.setDataPosition(dataPosition2 + readInt2);
            } else {
                parcelArr[i7] = null;
            }
        }
        parcel.setDataPosition(dataPosition + K);
        return parcelArr;
    }

    public static Parcelable n(Parcel parcel, int i6, Parcelable.Creator creator) {
        int K = K(parcel, i6);
        int dataPosition = parcel.dataPosition();
        if (K == 0) {
            return null;
        }
        Parcelable parcelable = (Parcelable) creator.createFromParcel(parcel);
        parcel.setDataPosition(dataPosition + K);
        return parcelable;
    }

    public static String o(Parcel parcel, int i6) {
        int K = K(parcel, i6);
        int dataPosition = parcel.dataPosition();
        if (K == 0) {
            return null;
        }
        String readString = parcel.readString();
        parcel.setDataPosition(dataPosition + K);
        return readString;
    }

    public static String[] p(Parcel parcel, int i6) {
        int K = K(parcel, i6);
        int dataPosition = parcel.dataPosition();
        if (K == 0) {
            return null;
        }
        String[] createStringArray = parcel.createStringArray();
        parcel.setDataPosition(dataPosition + K);
        return createStringArray;
    }

    public static ArrayList q(Parcel parcel, int i6) {
        int K = K(parcel, i6);
        int dataPosition = parcel.dataPosition();
        if (K == 0) {
            return null;
        }
        ArrayList<String> createStringArrayList = parcel.createStringArrayList();
        parcel.setDataPosition(dataPosition + K);
        return createStringArrayList;
    }

    public static Object[] r(Parcel parcel, int i6, Parcelable.Creator creator) {
        int K = K(parcel, i6);
        int dataPosition = parcel.dataPosition();
        if (K == 0) {
            return null;
        }
        Object[] createTypedArray = parcel.createTypedArray(creator);
        parcel.setDataPosition(dataPosition + K);
        return createTypedArray;
    }

    public static ArrayList s(Parcel parcel, int i6, Parcelable.Creator creator) {
        int K = K(parcel, i6);
        int dataPosition = parcel.dataPosition();
        if (K == 0) {
            return null;
        }
        ArrayList createTypedArrayList = parcel.createTypedArrayList(creator);
        parcel.setDataPosition(dataPosition + K);
        return createTypedArrayList;
    }

    public static void t(Parcel parcel, int i6) {
        if (parcel.dataPosition() == i6) {
            return;
        }
        throw new C0170a("Overread allowed size end=" + i6, parcel);
    }

    public static int u(int i6) {
        return (char) i6;
    }

    public static boolean v(Parcel parcel, int i6) {
        O(parcel, i6, 4);
        if (parcel.readInt() != 0) {
            return true;
        }
        return false;
    }

    public static Boolean w(Parcel parcel, int i6) {
        boolean z6;
        int K = K(parcel, i6);
        if (K == 0) {
            return null;
        }
        N(parcel, i6, K, 4);
        if (parcel.readInt() != 0) {
            z6 = true;
        } else {
            z6 = false;
        }
        return Boolean.valueOf(z6);
    }

    public static byte x(Parcel parcel, int i6) {
        O(parcel, i6, 4);
        return (byte) parcel.readInt();
    }

    public static double y(Parcel parcel, int i6) {
        O(parcel, i6, 8);
        return parcel.readDouble();
    }

    public static Double z(Parcel parcel, int i6) {
        int K = K(parcel, i6);
        if (K == 0) {
            return null;
        }
        N(parcel, i6, K, 8);
        return Double.valueOf(parcel.readDouble());
    }
}
