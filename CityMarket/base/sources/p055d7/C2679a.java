package p055d7;

import java.security.Provider;
import java.security.Security;

/* JADX INFO: renamed from: d7.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ConscryptUtil.java */
/* JADX INFO: loaded from: classes.dex */
public final class C2679a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String[] f26516a = {"GmsCore_OpenSSL", "AndroidOpenSSL", "Conscrypt"};

    private C2679a() {
    }

    public static Provider a() {
        String[] strArr = f26516a;
        for (int i10 = 0; i10 < 3; i10++) {
            Provider provider = Security.getProvider(strArr[i10]);
            if (provider != null) {
                return provider;
            }
        }
        return null;
    }
}
