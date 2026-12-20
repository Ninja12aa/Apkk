package p107gc;

import java.security.Provider;
import java.security.SecureRandom;

/* JADX INFO: loaded from: classes3.dex */
public final class P2 extends C2792p1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Provider f27913c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Provider f27914d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Provider f27915e;

    public P2() {
        this(null, null, null, null, null);
    }

    public P2(Provider provider, Provider provider2, Provider provider3, Provider provider4, SecureRandom secureRandom) {
        super(provider, secureRandom);
        this.f27913c = provider2;
        this.f27914d = provider3;
        this.f27915e = provider4;
    }

    public final Provider b() {
        Provider provider = this.f27914d;
        return provider != null ? provider : this.f28372a;
    }
}
