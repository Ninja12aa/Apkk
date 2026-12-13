package e7;

import java.util.HashMap;
import java.util.Locale;
import org.apache.tika.utils.StringUtils;
import r2.AbstractC1198l;

/* loaded from: classes.dex */
public final class U extends X4.x {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ V f11755a;

    public U(V v9) {
        this.f11755a = v9;
    }

    @Override // X4.x
    public final void onCodeAutoRetrievalTimeOut(String str) {
        HashMap hashMap = new HashMap();
        hashMap.put("verificationId", str);
        hashMap.put("name", "Auth#phoneCodeAutoRetrievalTimeout");
        Z6.h hVar = this.f11755a.f11766w;
        if (hVar != null) {
            hVar.b(hashMap);
        }
    }

    @Override // X4.x
    public final void onCodeSent(String str, X4.w wVar) {
        int hashCode = wVar.hashCode();
        V.f11756x.put(Integer.valueOf(hashCode), wVar);
        HashMap hashMap = new HashMap();
        hashMap.put("verificationId", str);
        hashMap.put("forceResendingToken", Integer.valueOf(hashCode));
        hashMap.put("name", "Auth#phoneCodeSent");
        Z6.h hVar = this.f11755a.f11766w;
        if (hVar != null) {
            hVar.b(hashMap);
        }
    }

    @Override // X4.x
    public final void onVerificationCompleted(X4.u uVar) {
        int hashCode = uVar.hashCode();
        V v9 = this.f11755a;
        v9.f11762f.getClass();
        HashMap hashMap = C0692d.f11775v;
        C0692d.f11775v.put(Integer.valueOf(uVar.hashCode()), uVar);
        HashMap hashMap2 = new HashMap();
        hashMap2.put("token", Integer.valueOf(hashCode));
        String str = uVar.f7569b;
        if (str != null) {
            hashMap2.put("smsCode", str);
        }
        hashMap2.put("name", "Auth#phoneVerificationCompleted");
        Z6.h hVar = v9.f11766w;
        if (hVar != null) {
            hVar.b(hashMap2);
        }
    }

    @Override // X4.x
    public final void onVerificationFailed(Q4.j jVar) {
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = new HashMap();
        C0707t v9 = AbstractC1198l.v(jVar);
        hashMap2.put("code", v9.f11822a.replaceAll("ERROR_", StringUtils.EMPTY).toLowerCase(Locale.ROOT).replaceAll("_", "-"));
        hashMap2.put("message", v9.getMessage());
        hashMap2.put("details", v9.f11823b);
        hashMap.put("error", hashMap2);
        hashMap.put("name", "Auth#phoneVerificationFailed");
        Z6.h hVar = this.f11755a.f11766w;
        if (hVar != null) {
            hVar.b(hashMap);
        }
    }
}
