package O2;

import A2.b;
import C2.c;
import C2.d;
import android.database.Cursor;
import android.net.Uri;
import android.util.Base64;
import com.emarsys.core.storage.i;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import org.jetbrains.annotations.NotNull;
import p098g3.k;
import p174kotlin.Metadata;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.text.Charsets;

/* JADX INFO: compiled from: ClientIdProvider.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0017\u0018\u00002\u00020\u0001BE\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0014\u0010\u0004\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0012\u0004\u0012\u00020\u00070\u0005\u0012\u000e\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\t\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\b\u0010\u0011\u001a\u00020\nH\u0016J\b\u0010\u0012\u001a\u00020\u0006H\u0012J\b\u0010\u0013\u001a\u00020\nH\u0012J\f\u0010\u0014\u001a\u00020\u0006*\u00020\nH\u0012R\u000e\u0010\u0002\u001a\u00020\u0003X\u0092\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0004\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0012\u0004\u0012\u00020\u00070\u0005X\u0092\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\tX\u0092\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0092\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0092\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/emarsys/core/provider/clientid/ClientIdProvider;", "", "uuidProvider", "Lcom/emarsys/core/provider/uuid/UUIDProvider;", "repository", "Lcom/emarsys/core/database/repository/Repository;", "Lcom/emarsys/core/device/ClientIdentification;", "Lcom/emarsys/core/database/repository/SqlSpecification;", "clientIdStorage", "Lcom/emarsys/core/storage/Storage;", "", "clientIdContentResolver", "Lcom/emarsys/core/contentresolver/clientid/ClientIdContentResolver;", "clientIdentificationCrypto", "Lcom/emarsys/core/crypto/ClientIdentificationCrypto;", "<init>", "(Lcom/emarsys/core/provider/uuid/UUIDProvider;Lcom/emarsys/core/database/repository/Repository;Lcom/emarsys/core/storage/Storage;Lcom/emarsys/core/contentresolver/clientid/ClientIdContentResolver;Lcom/emarsys/core/crypto/ClientIdentificationCrypto;)V", "provideClientId", "getClientIdentification", "generateNewClientId", "asEncryptedClientIdentification", "core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final R2.a f5438a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final c<F2.a, d> f5439b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final i<String> f5440c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final p383y2.a f5441d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final p399z2.a f5442e;

    public a(@NotNull R2.a uuidProvider, @NotNull c<F2.a, d> repository, @NotNull i<String> clientIdStorage, @NotNull p383y2.a clientIdContentResolver, @NotNull p399z2.a clientIdentificationCrypto) {
        Intrinsics.checkNotNullParameter(uuidProvider, "uuidProvider");
        Intrinsics.checkNotNullParameter(repository, "repository");
        Intrinsics.checkNotNullParameter(clientIdStorage, "clientIdStorage");
        Intrinsics.checkNotNullParameter(clientIdContentResolver, "clientIdContentResolver");
        Intrinsics.checkNotNullParameter(clientIdentificationCrypto, "clientIdentificationCrypto");
        this.f5438a = uuidProvider;
        this.f5439b = repository;
        this.f5440c = clientIdStorage;
        this.f5441d = clientIdContentResolver;
        this.f5442e = clientIdentificationCrypto;
    }

    @NotNull
    public final String a() {
        F2.a aVar;
        String str;
        String str2;
        p383y2.a aVar2;
        char c10;
        byte[] bArrDoFinal;
        c<F2.a, d> cVar = this.f5439b;
        try {
            aVar = (F2.a) CollectionsKt.firstOrNull(cVar.c(new D2.a()));
        } catch (Exception e10) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            String message = e10.getMessage();
            if (message == null) {
                message = "";
            }
            linkedHashMap.put("message", message);
            StackTraceElement[] stackTrace = e10.getStackTrace();
            Intrinsics.checkNotNullExpressionValue(stackTrace, "getStackTrace(...)");
            ArrayList arrayList = new ArrayList(stackTrace.length);
            for (StackTraceElement stackTraceElement : stackTrace) {
                arrayList.add(stackTraceElement.toString());
            }
            linkedHashMap.put("stackTrace", arrayList);
            f3.d.a aVar3 = p083f3.d.f27256h;
            k kVar = new k(getClass(), "provideClientId", null, linkedHashMap);
            aVar3.getClass();
            f3.d.a.b(kVar);
            aVar = null;
        }
        p399z2.a aVar4 = this.f5442e;
        if (aVar != null) {
            String str3 = aVar.f1968b;
            String str4 = aVar.f1967a;
            if (str3 != null) {
                return str4;
            }
            F2.a aVarA = aVar4.a(aVar);
            cVar.a(aVarA, new F2.d(aVarA.f1967a, null, 2, null));
            return str4;
        }
        String strA = this.f5440c.get();
        if (strA != null) {
            str = strA;
        } else {
            p383y2.a aVar5 = this.f5441d;
            List<String> list = aVar5.f37796c;
            if (list != null) {
                String encrypted = null;
                String str5 = null;
                int i10 = 0;
                while (encrypted == null && i10 < list.size()) {
                    b bVar = b.f89a;
                    String authority = list.get(i10);
                    bVar.getClass();
                    Intrinsics.checkNotNullParameter(authority, "authority");
                    Uri uri = Uri.parse("content://" + authority).buildUpon().appendPath("hardware_identification").build();
                    Intrinsics.checkNotNullExpressionValue(uri, "build(...)");
                    p367x2.a aVar6 = aVar5.f37794a;
                    aVar6.getClass();
                    Intrinsics.checkNotNullParameter(uri, "uri");
                    Cursor cursorQuery = aVar6.f37322a.getContentResolver().query(uri, new String[]{"encrypted_hardware_id", "salt", "iv"}, null, null, null);
                    if (cursorQuery == null || !cursorQuery.moveToFirst()) {
                        aVar2 = aVar5;
                        c10 = 2;
                    } else {
                        encrypted = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("encrypted_hardware_id"));
                        String salt = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("salt"));
                        String iv = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("iv"));
                        Intrinsics.c(encrypted);
                        Intrinsics.c(salt);
                        Intrinsics.c(iv);
                        p399z2.a aVar7 = aVar5.f37795b;
                        aVar7.getClass();
                        Intrinsics.checkNotNullParameter(encrypted, "encryptedClientId");
                        Intrinsics.checkNotNullParameter(salt, "salt");
                        Intrinsics.checkNotNullParameter(iv, "iv");
                        String secret = aVar7.f38216a;
                        if (secret != null) {
                            aVar7.f38217b.getClass();
                            Intrinsics.checkNotNullParameter(encrypted, "encrypted");
                            Intrinsics.checkNotNullParameter(secret, "secret");
                            Intrinsics.checkNotNullParameter(salt, "salt");
                            Intrinsics.checkNotNullParameter(iv, "iv");
                            p399z2.b.f38218b.getClass();
                            p051d3.a.f26437a.getClass();
                            Cipher cipher = Cipher.getInstance("AES_256/GCM/NoPadding");
                            Charset charset = Charsets.UTF_8;
                            byte[] bytes = iv.getBytes(charset);
                            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                            byte[] bArrDecode = Base64.decode(bytes, 0);
                            byte[] bytes2 = salt.getBytes(charset);
                            Intrinsics.checkNotNullExpressionValue(bytes2, "getBytes(...)");
                            byte[] bArrDecode2 = Base64.decode(bytes2, 0);
                            try {
                                Intrinsics.c(bArrDecode2);
                                aVar2 = aVar5;
                                try {
                                    cipher.init(2, p399z2.b.a(bArrDecode2, secret, 131072), new IvParameterSpec(bArrDecode));
                                    byte[] bytes3 = encrypted.getBytes(charset);
                                    Intrinsics.checkNotNullExpressionValue(bytes3, "getBytes(...)");
                                    bArrDoFinal = cipher.doFinal(Base64.decode(bytes3, 0));
                                    c10 = 2;
                                } catch (Exception unused) {
                                    Intrinsics.c(bArrDecode2);
                                    SecretKeySpec secretKeySpecA = p399z2.b.a(bArrDecode2, secret, 65536);
                                    IvParameterSpec ivParameterSpec = new IvParameterSpec(bArrDecode);
                                    c10 = 2;
                                    cipher.init(2, secretKeySpecA, ivParameterSpec);
                                    byte[] bytes4 = encrypted.getBytes(Charsets.UTF_8);
                                    Intrinsics.checkNotNullExpressionValue(bytes4, "getBytes(...)");
                                    bArrDoFinal = cipher.doFinal(Base64.decode(bytes4, 0));
                                }
                            } catch (Exception unused2) {
                                aVar2 = aVar5;
                            }
                            str5 = bArrDoFinal != null ? new String(bArrDoFinal, Charsets.UTF_8) : null;
                        } else {
                            aVar2 = aVar5;
                            c10 = 2;
                            str5 = null;
                        }
                        cursorQuery.close();
                    }
                    i10++;
                    aVar5 = aVar2;
                }
                str2 = str5;
            } else {
                str2 = null;
            }
            if (str2 == null) {
                this.f5438a.getClass();
                strA = R2.a.a();
                Intrinsics.checkNotNullExpressionValue(strA, "provideId(...)");
                str = strA;
            } else {
                str = str2;
            }
        }
        F2.a aVarA2 = aVar4.a(new F2.a(str, null, null, null, 14, null));
        cVar.add(aVarA2);
        return aVarA2.f1967a;
    }
}
