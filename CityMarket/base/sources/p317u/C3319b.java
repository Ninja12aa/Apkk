package p317u;

import android.hardware.biometrics.BiometricPrompt;
import android.hardware.biometrics.BiometricPrompt$AuthenticationCallback;
import android.os.Build;
import android.security.identity.IdentityCredential;
import androidx.annotation.NonNull;
import java.security.Signature;
import javax.crypto.Cipher;
import javax.crypto.Mac;

/* JADX INFO: renamed from: u.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AuthenticationCallbackProvider.java */
/* JADX INFO: loaded from: classes.dex */
public class C3319b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public BiometricPrompt$AuthenticationCallback f36380a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public C3318a f36381b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final c f36382c;

    /* JADX INFO: renamed from: u.b$a */
    /* JADX INFO: compiled from: AuthenticationCallbackProvider.java */
    public static class a {

        /* JADX INFO: renamed from: u.b$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: AuthenticationCallbackProvider.java */
        public class C0469a extends BiometricPrompt$AuthenticationCallback {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ c f36383a;

            public C0469a(c cVar) {
                this.f36383a = cVar;
            }

            public void onAuthenticationError(int i10, CharSequence charSequence) {
                this.f36383a.a(i10, charSequence);
            }

            public void onAuthenticationFailed() {
                this.f36383a.b();
            }

            public void onAuthenticationHelp(int i10, CharSequence charSequence) {
            }

            public void onAuthenticationSucceeded(BiometricPrompt.AuthenticationResult authenticationResult) {
                BiometricPrompt.CryptoObject cryptoObject;
                IdentityCredential identityCredentialB;
                q.c cVar = null;
                if (authenticationResult != null && (cryptoObject = authenticationResult.getCryptoObject()) != null) {
                    Cipher cipherD = u.b.d(cryptoObject);
                    if (cipherD != null) {
                        cVar = new q.c(cipherD);
                    } else {
                        Signature signatureF = u.b.f(cryptoObject);
                        if (signatureF != null) {
                            cVar = new q.c(signatureF);
                        } else {
                            Mac macE = u.b.e(cryptoObject);
                            if (macE != null) {
                                cVar = new q.c(macE);
                            } else if (Build.VERSION.SDK_INT >= 30 && (identityCredentialB = u.c.b(cryptoObject)) != null) {
                                cVar = new q.c(identityCredentialB);
                            }
                        }
                    }
                }
                int i10 = Build.VERSION.SDK_INT;
                int iA = -1;
                if (i10 >= 30) {
                    if (authenticationResult != null) {
                        iA = C0470b.a(authenticationResult);
                    }
                } else if (i10 != 29) {
                    iA = 2;
                }
                this.f36383a.d(new q.b(cVar, iA));
            }
        }

        private a() {
        }

        @NonNull
        public static BiometricPrompt$AuthenticationCallback a(@NonNull c cVar) {
            return new C0469a(cVar);
        }
    }

    /* JADX INFO: renamed from: u.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AuthenticationCallbackProvider.java */
    public static class C0470b {
        private C0470b() {
        }

        public static int a(@NonNull BiometricPrompt.AuthenticationResult authenticationResult) {
            return authenticationResult.getAuthenticationType();
        }
    }

    /* JADX INFO: renamed from: u.b$c */
    /* JADX INFO: compiled from: AuthenticationCallbackProvider.java */
    public static class c {
        public void a(int i10, CharSequence charSequence) {
        }

        public void b() {
        }

        public void c(CharSequence charSequence) {
        }

        public void d(@NonNull q.b bVar) {
        }
    }

    public C3319b(@NonNull c cVar) {
        this.f36382c = cVar;
    }
}
