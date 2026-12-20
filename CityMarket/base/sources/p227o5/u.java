package p227o5;

import A5.b;
import A5.c;
import android.os.RemoteException;
import android.util.Log;
import java.io.UnsupportedEncodingException;
import java.util.Arrays;
import p275r5.C3247p;
import p275r5.r0;
import p275r5.s0;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.9.0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class u extends r0 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f33918f;

    public u(byte[] bArr) {
        C3247p.b(bArr.length == 25);
        this.f33918f = Arrays.hashCode(bArr);
    }

    public static byte[] T3(String str) {
        try {
            return str.getBytes("ISO-8859-1");
        } catch (UnsupportedEncodingException e10) {
            throw new AssertionError(e10);
        }
    }

    public abstract byte[] M3();

    public final boolean equals(Object obj) {
        b bVarZzd;
        if (!(obj instanceof s0)) {
            return false;
        }
        try {
            s0 s0Var = (s0) obj;
            if (s0Var.zze() == this.f33918f && (bVarZzd = s0Var.zzd()) != null) {
                return Arrays.equals(M3(), (byte[]) c.T3(bVarZzd));
            }
            return false;
        } catch (RemoteException e10) {
            Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e10);
            return false;
        }
    }

    public final int hashCode() {
        return this.f33918f;
    }

    @Override // p275r5.s0
    public final b zzd() {
        return c.U3(M3());
    }

    @Override // p275r5.s0
    public final int zze() {
        return this.f33918f;
    }
}
