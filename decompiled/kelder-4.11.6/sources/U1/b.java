package U1;

import D.X;
import D.Y;
import G.e;
import G.k;
import H1.w;
import X2.K3;
import a5.AbstractC0617a;
import a5.o;
import android.util.Base64;
import androidx.concurrent.futures.n;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.net.URL;
import java.security.KeyFactory;
import java.security.PublicKey;
import java.security.Signature;
import java.security.spec.X509EncodedKeySpec;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.u;

/* loaded from: classes.dex */
public abstract class b {
    public static final PublicKey a(String str) {
        byte[] decode = Base64.decode(o.k(o.k(o.k(str, "\n", FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING), "-----BEGIN PUBLIC KEY-----", FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING), "-----END PUBLIC KEY-----", FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING), 0);
        l.e(decode, "decode(pubKeyString, Base64.DEFAULT)");
        PublicKey generatePublic = KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(decode));
        l.e(generatePublic, "kf.generatePublic(x509publicKey)");
        return generatePublic;
    }

    public static final String b(String kid) {
        l.f(kid, "kid");
        URL url = new URL("https", "www." + w.f2002q, "/.well-known/oauth/openid/keys/");
        ReentrantLock reentrantLock = new ReentrantLock();
        Condition newCondition = reentrantLock.newCondition();
        u uVar = new u();
        w.c().execute(new a(url, uVar, kid, reentrantLock, newCondition, 0));
        reentrantLock.lock();
        try {
            newCondition.await(5000L, TimeUnit.MILLISECONDS);
            reentrantLock.unlock();
            return (String) uVar.f10558S;
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    public static n c(List list, k kVar, e eVar) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(H.l.f(((X) it.next()).c()));
        }
        return K3.a(new Y(K3.a(new H.e(H.l.i(arrayList), eVar, 5000L, 0)), kVar, list, 0));
    }

    public static final boolean d(PublicKey publicKey, String data, String signature) {
        l.f(data, "data");
        l.f(signature, "signature");
        try {
            Signature signature2 = Signature.getInstance("SHA256withRSA");
            signature2.initVerify(publicKey);
            byte[] bytes = data.getBytes(AbstractC0617a.f5265a);
            l.e(bytes, "this as java.lang.String).getBytes(charset)");
            signature2.update(bytes);
            byte[] decode = Base64.decode(signature, 8);
            l.e(decode, "decode(signature, Base64.URL_SAFE)");
            return signature2.verify(decode);
        } catch (Exception unused) {
            return false;
        }
    }
}
