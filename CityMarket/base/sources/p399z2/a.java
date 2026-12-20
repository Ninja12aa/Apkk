package p399z2;

import android.util.Base64;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.Pair;
import p174kotlin.collections.I;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.text.Charsets;

/* JADX INFO: compiled from: ClientIdentificationCrypto.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0017\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0016J\"\u0010\u000b\u001a\u0004\u0018\u00010\u00032\u0006\u0010\f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u0003H\u0016R\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0092\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0092\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/emarsys/core/crypto/ClientIdentificationCrypto;", "", "secret", "", "crypto", "Lcom/emarsys/core/crypto/Crypto;", "<init>", "(Ljava/lang/String;Lcom/emarsys/core/crypto/Crypto;)V", "encrypt", "Lcom/emarsys/core/device/ClientIdentification;", "clientIdentification", "decrypt", "encryptedClientId", "salt", "iv", "core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public final String f38216a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final b f38217b;

    public a(@Nullable String str, @NotNull b crypto) {
        Intrinsics.checkNotNullParameter(crypto, "crypto");
        this.f38216a = str;
        this.f38217b = crypto;
    }

    @NotNull
    public final F2.a a(@NotNull F2.a clientIdentification) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        Intrinsics.checkNotNullParameter(clientIdentification, "clientIdentification");
        String secret = this.f38216a;
        if (secret == null) {
            return clientIdentification;
        }
        b.a aVar = b.f38218b;
        this.f38217b.getClass();
        String clientId = clientIdentification.f1967a;
        Intrinsics.checkNotNullParameter(clientId, "value");
        Intrinsics.checkNotNullParameter(secret, "secret");
        b.f38218b.getClass();
        p051d3.a aVar2 = p051d3.a.f26437a;
        aVar2.getClass();
        Cipher cipher = Cipher.getInstance("AES_256/GCM/NoPadding");
        SecureRandom secureRandom = new SecureRandom();
        aVar2.getClass();
        byte[] bArr = new byte[12];
        secureRandom.nextBytes(bArr);
        byte[] bArr2 = new byte[16];
        secureRandom.nextBytes(bArr2);
        cipher.init(1, b.a(bArr2, secret, 131072), new IvParameterSpec(bArr));
        byte[] bytes = clientId.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        Map mapH = I.h(new Pair("encryptedValue", Base64.encodeToString(cipher.doFinal(bytes), 0)), new Pair("salt", Base64.encodeToString(bArr2, 0)), new Pair("iv", Base64.encodeToString(bArr, 0)));
        String str = (String) mapH.get("encryptedValue");
        String str2 = (String) mapH.get("salt");
        String str3 = (String) mapH.get("iv");
        Intrinsics.checkNotNullParameter(clientId, "clientId");
        return new F2.a(clientId, str, str2, str3);
    }
}
