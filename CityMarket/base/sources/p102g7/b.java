package p102g7;

import java.security.InvalidAlgorithmParameterException;
import java.util.Objects;
import p183l7.h;

/* JADX INFO: compiled from: AesCmacPrfParameters.java */
/* JADX INFO: loaded from: classes.dex */
public final class b extends e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f27531a;

    private b(int i10) {
        this.f27531a = i10;
    }

    public static b b(int i10) throws InvalidAlgorithmParameterException {
        if (i10 == 16 || i10 == 32) {
            return new b(i10);
        }
        throw new InvalidAlgorithmParameterException(String.format("Invalid key size %d; only 128-bit and 256-bit are supported", Integer.valueOf(i10 * 8)));
    }

    @Override // V6.m
    public final boolean a() {
        return false;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof b) && ((b) obj).f27531a == this.f27531a;
    }

    public final int hashCode() {
        return Objects.hash(b.class, Integer.valueOf(this.f27531a));
    }

    public final String toString() {
        return h.g(new StringBuilder("AesCmac PRF Parameters ("), this.f27531a, "-byte key)");
    }
}
