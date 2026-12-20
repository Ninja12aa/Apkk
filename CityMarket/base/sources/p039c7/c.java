package p039c7;

import V6.a;
import android.util.Log;
import java.io.IOException;
import java.security.GeneralSecurityException;
import java.security.KeyStore;
import java.security.ProviderException;
import javax.crypto.BadPaddingException;

/* JADX INFO: compiled from: AndroidKeystoreAesGcm.java */
/* JADX INFO: loaded from: classes.dex */
public final class c implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b.a f16531a;

    public c(String str) throws GeneralSecurityException {
        try {
            KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
            keyStore.load(null);
            this.f16531a = new b.a(str, keyStore);
        } catch (IOException e10) {
            throw new GeneralSecurityException(e10);
        }
    }

    @Override // V6.a
    public final byte[] a(byte[] bArr, byte[] bArr2) {
        b.a aVar = this.f16531a;
        try {
            return aVar.a(bArr, bArr2);
        } catch (GeneralSecurityException | ProviderException e10) {
            Log.w("c", "encountered a potentially transient KeyStore error, will wait and retry", e10);
            try {
                Thread.sleep((int) (Math.random() * 100.0d));
            } catch (InterruptedException unused) {
            }
            return aVar.a(bArr, bArr2);
        }
    }

    @Override // V6.a
    public final byte[] b(byte[] bArr, byte[] bArr2) throws BadPaddingException {
        b.a aVar = this.f16531a;
        try {
            return aVar.b(bArr, bArr2);
        } catch (ProviderException e10) {
            e = e10;
            Log.w("c", "encountered a potentially transient KeyStore error, will wait and retry", e);
            try {
                Thread.sleep((int) (Math.random() * 100.0d));
            } catch (InterruptedException unused) {
            }
            return aVar.b(bArr, bArr2);
        } catch (BadPaddingException e11) {
            throw e11;
        } catch (GeneralSecurityException e12) {
            e = e12;
            Log.w("c", "encountered a potentially transient KeyStore error, will wait and retry", e);
            Thread.sleep((int) (Math.random() * 100.0d));
            return aVar.b(bArr, bArr2);
        }
    }
}
