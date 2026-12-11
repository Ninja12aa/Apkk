package C2;

import F2.C;
import F2.T;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import java.io.UnsupportedEncodingException;
import java.util.Arrays;

/* loaded from: classes.dex */
public abstract class o extends R2.b implements T {

    /* renamed from: d, reason: collision with root package name */
    public final int f840d;

    public o(byte[] bArr) {
        super("com.google.android.gms.common.internal.ICertData", 1);
        C.a(bArr.length == 25);
        this.f840d = Arrays.hashCode(bArr);
    }

    public static byte[] N(String str) {
        try {
            return str.getBytes("ISO-8859-1");
        } catch (UnsupportedEncodingException e6) {
            throw new AssertionError(e6);
        }
    }

    @Override // R2.b
    public final boolean K(int i5, Parcel parcel, Parcel parcel2) {
        if (i5 == 1) {
            O2.a c6 = c();
            parcel2.writeNoException();
            T2.h.b(parcel2, c6);
            return true;
        }
        if (i5 != 2) {
            return false;
        }
        parcel2.writeNoException();
        parcel2.writeInt(this.f840d);
        return true;
    }

    public abstract byte[] M();

    @Override // F2.T
    public final int a() {
        return this.f840d;
    }

    @Override // F2.T
    public final O2.a c() {
        return new O2.b(M());
    }

    public final boolean equals(Object obj) {
        O2.a c6;
        if (obj instanceof T) {
            try {
                T t3 = (T) obj;
                if (t3.a() == this.f840d && (c6 = t3.c()) != null) {
                    return Arrays.equals(M(), (byte[]) O2.b.N(c6));
                }
            } catch (RemoteException e6) {
                Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e6);
                return false;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f840d;
    }
}
