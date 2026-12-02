package com.google.android.gms.common;

import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.internal.zzaa;
import com.google.android.gms.dynamic.IObjectWrapper;
import java.io.UnsupportedEncodingException;
import java.util.Arrays;
import t1.f0;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class n extends f0 {

    /* renamed from: b, reason: collision with root package name */
    private final int f7514b;

    /* JADX INFO: Access modifiers changed from: protected */
    public n(byte[] bArr) {
        boolean z6;
        if (bArr.length == 25) {
            z6 = true;
        } else {
            z6 = false;
        }
        t1.e.a(z6);
        this.f7514b = Arrays.hashCode(bArr);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static byte[] E0(String str) {
        try {
            return str.getBytes("ISO-8859-1");
        } catch (UnsupportedEncodingException e6) {
            throw new AssertionError(e6);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract byte[] F0();

    public final boolean equals(Object obj) {
        IObjectWrapper zzd;
        if (obj != null && (obj instanceof zzaa)) {
            try {
                zzaa zzaaVar = (zzaa) obj;
                if (zzaaVar.zzc() != this.f7514b || (zzd = zzaaVar.zzd()) == null) {
                    return false;
                }
                return Arrays.equals(F0(), (byte[]) com.google.android.gms.dynamic.b.E0(zzd));
            } catch (RemoteException e6) {
                Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e6);
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f7514b;
    }

    @Override // com.google.android.gms.common.internal.zzaa
    public final int zzc() {
        return this.f7514b;
    }

    @Override // com.google.android.gms.common.internal.zzaa
    public final IObjectWrapper zzd() {
        return com.google.android.gms.dynamic.b.F0(F0());
    }
}
