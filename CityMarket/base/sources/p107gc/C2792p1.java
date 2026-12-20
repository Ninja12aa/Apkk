package p107gc;

import java.security.Provider;
import java.security.SecureRandom;

/* JADX INFO: renamed from: gc.p1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public class C2792p1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Provider f28372a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final SecureRandom f28373b;

    public C2792p1() {
        this(null, null);
    }

    public C2792p1(Provider provider, SecureRandom secureRandom) {
        this.f28372a = provider;
        this.f28373b = secureRandom;
    }

    public final SecureRandom a() {
        SecureRandom secureRandom = this.f28373b;
        return secureRandom != null ? secureRandom : new SecureRandom();
    }
}
