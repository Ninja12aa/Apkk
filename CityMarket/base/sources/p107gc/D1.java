package p107gc;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes3.dex */
public class D1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public W1 f27659a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f27660b;

    public final int a() {
        int iBitLength = (this.f27659a.f28062a.bitLength() + 7) / 8;
        return this.f27660b ? iBitLength : iBitLength - 1;
    }

    public final BigInteger b(BigInteger bigInteger) {
        W1 w10 = this.f27659a;
        if (!(w10 instanceof C2721d2)) {
            return bigInteger.modPow(w10.f28063b, w10.f28062a);
        }
        C2721d2 c2721d2 = (C2721d2) w10;
        BigInteger bigInteger2 = c2721d2.f28185e;
        BigInteger bigIntegerModPow = bigInteger.remainder(bigInteger2).modPow(c2721d2.f28187g, bigInteger2);
        BigInteger bigInteger3 = c2721d2.f28186f;
        BigInteger bigIntegerModPow2 = bigInteger.remainder(bigInteger3).modPow(c2721d2.f28188h, bigInteger3);
        return bigIntegerModPow.subtract(bigIntegerModPow2).multiply(c2721d2.f28189i).mod(bigInteger2).multiply(bigInteger3).add(bigIntegerModPow2);
    }
}
