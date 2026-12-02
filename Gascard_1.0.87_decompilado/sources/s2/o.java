package s2;

import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import java.io.UnsupportedEncodingException;
import java.util.Arrays;
import v2.J;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract class o extends H2.c implements J {

    /* renamed from: f, reason: collision with root package name */
    public final int f12797f;

    public o(byte[] bArr) {
        super("com.google.android.gms.common.internal.ICertData", 2);
        if (bArr.length == 25) {
            this.f12797f = Arrays.hashCode(bArr);
            return;
        }
        throw new IllegalArgumentException();
    }

    public static byte[] s(String str) {
        try {
            return str.getBytes("ISO-8859-1");
        } catch (UnsupportedEncodingException e5) {
            throw new AssertionError(e5);
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof J) {
            try {
                J j = (J) obj;
                if (((o) j).f12797f == this.f12797f) {
                    return Arrays.equals(r(), (byte[]) F2.b.s(new F2.b(((o) j).r())));
                }
            } catch (RemoteException e5) {
                Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e5);
                return false;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f12797f;
    }

    @Override // H2.c
    public final boolean p(int i6, Parcel parcel, Parcel parcel2) {
        if (i6 != 1) {
            if (i6 != 2) {
                return false;
            }
            parcel2.writeNoException();
            parcel2.writeInt(this.f12797f);
            return true;
        }
        F2.b bVar = new F2.b(r());
        parcel2.writeNoException();
        K2.h.b(parcel2, bVar);
        return true;
    }

    public abstract byte[] r();
}
