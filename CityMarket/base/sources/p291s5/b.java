package p291s5;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import java.util.ArrayList;
import p183l7.h;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.9.0 */
/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.9.0 */
    public static class a extends RuntimeException {
        public a(@NonNull String str, @NonNull Parcel parcel) {
            int iDataPosition = parcel.dataPosition();
            int iDataSize = parcel.dataSize();
            int length = String.valueOf(str).length();
            StringBuilder sb2 = new StringBuilder(length + 13 + String.valueOf(iDataPosition).length() + 6 + String.valueOf(iDataSize).length());
            sb2.append(str);
            sb2.append(" Parcel: pos=");
            sb2.append(iDataPosition);
            sb2.append(" size=");
            sb2.append(iDataSize);
            super(sb2.toString());
        }
    }

    private b() {
    }

    @NonNull
    public static Bundle a(@NonNull Parcel parcel, int i10) {
        int iV = v(parcel, i10);
        int iDataPosition = parcel.dataPosition();
        if (iV == 0) {
            return null;
        }
        Bundle bundle = parcel.readBundle();
        parcel.setDataPosition(iDataPosition + iV);
        return bundle;
    }

    @NonNull
    public static byte[] b(@NonNull Parcel parcel, int i10) {
        int iV = v(parcel, i10);
        int iDataPosition = parcel.dataPosition();
        if (iV == 0) {
            return null;
        }
        byte[] bArrCreateByteArray = parcel.createByteArray();
        parcel.setDataPosition(iDataPosition + iV);
        return bArrCreateByteArray;
    }

    @NonNull
    public static byte[][] c(@NonNull Parcel parcel, int i10) {
        int iV = v(parcel, i10);
        int iDataPosition = parcel.dataPosition();
        if (iV == 0) {
            return null;
        }
        int i11 = parcel.readInt();
        byte[][] bArr = new byte[i11][];
        for (int i12 = 0; i12 < i11; i12++) {
            bArr[i12] = parcel.createByteArray();
        }
        parcel.setDataPosition(iDataPosition + iV);
        return bArr;
    }

    @NonNull
    public static int[] d(@NonNull Parcel parcel, int i10) {
        int iV = v(parcel, i10);
        int iDataPosition = parcel.dataPosition();
        if (iV == 0) {
            return null;
        }
        int[] iArrCreateIntArray = parcel.createIntArray();
        parcel.setDataPosition(iDataPosition + iV);
        return iArrCreateIntArray;
    }

    @NonNull
    public static ArrayList<Integer> e(@NonNull Parcel parcel, int i10) {
        int iV = v(parcel, i10);
        int iDataPosition = parcel.dataPosition();
        if (iV == 0) {
            return null;
        }
        ArrayList<Integer> arrayList = new ArrayList<>();
        int i11 = parcel.readInt();
        for (int i12 = 0; i12 < i11; i12++) {
            arrayList.add(Integer.valueOf(parcel.readInt()));
        }
        parcel.setDataPosition(iDataPosition + iV);
        return arrayList;
    }

    @NonNull
    public static <T extends Parcelable> T f(@NonNull Parcel parcel, int i10, @NonNull Parcelable.Creator<T> creator) {
        int iV = v(parcel, i10);
        int iDataPosition = parcel.dataPosition();
        if (iV == 0) {
            return null;
        }
        T tCreateFromParcel = creator.createFromParcel(parcel);
        parcel.setDataPosition(iDataPosition + iV);
        return tCreateFromParcel;
    }

    @NonNull
    public static String g(@NonNull Parcel parcel, int i10) {
        int iV = v(parcel, i10);
        int iDataPosition = parcel.dataPosition();
        if (iV == 0) {
            return null;
        }
        String string = parcel.readString();
        parcel.setDataPosition(iDataPosition + iV);
        return string;
    }

    @NonNull
    public static String[] h(@NonNull Parcel parcel, int i10) {
        int iV = v(parcel, i10);
        int iDataPosition = parcel.dataPosition();
        if (iV == 0) {
            return null;
        }
        String[] strArrCreateStringArray = parcel.createStringArray();
        parcel.setDataPosition(iDataPosition + iV);
        return strArrCreateStringArray;
    }

    @NonNull
    public static ArrayList<String> i(@NonNull Parcel parcel, int i10) {
        int iV = v(parcel, i10);
        int iDataPosition = parcel.dataPosition();
        if (iV == 0) {
            return null;
        }
        ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
        parcel.setDataPosition(iDataPosition + iV);
        return arrayListCreateStringArrayList;
    }

    @NonNull
    public static <T> T[] j(@NonNull Parcel parcel, int i10, @NonNull Parcelable.Creator<T> creator) {
        int iV = v(parcel, i10);
        int iDataPosition = parcel.dataPosition();
        if (iV == 0) {
            return null;
        }
        T[] tArr = (T[]) parcel.createTypedArray(creator);
        parcel.setDataPosition(iDataPosition + iV);
        return tArr;
    }

    @NonNull
    public static <T> ArrayList<T> k(@NonNull Parcel parcel, int i10, @NonNull Parcelable.Creator<T> creator) {
        int iV = v(parcel, i10);
        int iDataPosition = parcel.dataPosition();
        if (iV == 0) {
            return null;
        }
        ArrayList<T> arrayListCreateTypedArrayList = parcel.createTypedArrayList(creator);
        parcel.setDataPosition(iDataPosition + iV);
        return arrayListCreateTypedArrayList;
    }

    public static void l(@NonNull Parcel parcel, int i10) {
        if (parcel.dataPosition() != i10) {
            throw new a(h.i(new StringBuilder(String.valueOf(i10).length() + 26), "Overread allowed size end=", i10), parcel);
        }
    }

    public static boolean m(@NonNull Parcel parcel, int i10) {
        y(parcel, i10, 4);
        return parcel.readInt() != 0;
    }

    public static byte n(@NonNull Parcel parcel, int i10) {
        y(parcel, i10, 4);
        return (byte) parcel.readInt();
    }

    public static double o(@NonNull Parcel parcel, int i10) {
        y(parcel, i10, 8);
        return parcel.readDouble();
    }

    public static float p(@NonNull Parcel parcel, int i10) {
        y(parcel, i10, 4);
        return parcel.readFloat();
    }

    @NonNull
    public static Float q(@NonNull Parcel parcel, int i10) {
        int iV = v(parcel, i10);
        if (iV == 0) {
            return null;
        }
        z(parcel, iV, 4);
        return Float.valueOf(parcel.readFloat());
    }

    @NonNull
    public static IBinder r(@NonNull Parcel parcel, int i10) {
        int iV = v(parcel, i10);
        int iDataPosition = parcel.dataPosition();
        if (iV == 0) {
            return null;
        }
        IBinder strongBinder = parcel.readStrongBinder();
        parcel.setDataPosition(iDataPosition + iV);
        return strongBinder;
    }

    public static int s(@NonNull Parcel parcel, int i10) {
        y(parcel, i10, 4);
        return parcel.readInt();
    }

    public static long t(@NonNull Parcel parcel, int i10) {
        y(parcel, i10, 8);
        return parcel.readLong();
    }

    @NonNull
    public static Long u(@NonNull Parcel parcel, int i10) {
        int iV = v(parcel, i10);
        if (iV == 0) {
            return null;
        }
        z(parcel, iV, 8);
        return Long.valueOf(parcel.readLong());
    }

    public static int v(@NonNull Parcel parcel, int i10) {
        return (i10 & (-65536)) != -65536 ? (char) (i10 >> 16) : parcel.readInt();
    }

    public static void w(@NonNull Parcel parcel, int i10) {
        parcel.setDataPosition(parcel.dataPosition() + v(parcel, i10));
    }

    public static int x(@NonNull Parcel parcel) {
        int i10 = parcel.readInt();
        int iV = v(parcel, i10);
        char c10 = (char) i10;
        int iDataPosition = parcel.dataPosition();
        if (c10 != 20293) {
            throw new a("Expected object header. Got 0x".concat(String.valueOf(Integer.toHexString(i10))), parcel);
        }
        int i11 = iV + iDataPosition;
        if (i11 >= iDataPosition && i11 <= parcel.dataSize()) {
            return i11;
        }
        StringBuilder sb2 = new StringBuilder(String.valueOf(iDataPosition).length() + 32 + String.valueOf(i11).length());
        sb2.append("Size read is invalid start=");
        sb2.append(iDataPosition);
        sb2.append(" end=");
        sb2.append(i11);
        throw new a(sb2.toString(), parcel);
    }

    public static void y(Parcel parcel, int i10, int i11) {
        int iV = v(parcel, i10);
        if (iV == i11) {
            return;
        }
        String hexString = Integer.toHexString(iV);
        int length = String.valueOf(i11).length();
        StringBuilder sb2 = new StringBuilder(String.valueOf(hexString).length() + length + 19 + String.valueOf(iV).length() + 4 + 1);
        sb2.append("Expected size ");
        sb2.append(i11);
        sb2.append(" got ");
        sb2.append(iV);
        throw new a(Dc.a.m(sb2, " (0x", hexString, ")"), parcel);
    }

    public static void z(Parcel parcel, int i10, int i11) {
        if (i10 == i11) {
            return;
        }
        String hexString = Integer.toHexString(i10);
        int length = String.valueOf(i11).length();
        StringBuilder sb2 = new StringBuilder(String.valueOf(hexString).length() + length + 19 + String.valueOf(i10).length() + 4 + 1);
        sb2.append("Expected size ");
        sb2.append(i11);
        sb2.append(" got ");
        sb2.append(i10);
        throw new a(Dc.a.m(sb2, " (0x", hexString, ")"), parcel);
    }
}
