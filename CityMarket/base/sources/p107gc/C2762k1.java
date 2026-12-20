package p107gc;

import java.util.Map;

/* JADX INFO: renamed from: gc.k1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2762k1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InterfaceC2821u1 f28308a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f28309b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f28310c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f28311d;

    public C2762k1(InterfaceC2821u1 interfaceC2821u1) {
        if (interfaceC2821u1 == null) {
            throw new NullPointerException("digest == null");
        }
        this.f28308a = interfaceC2821u1;
        String strA = interfaceC2821u1.a();
        int iD = strA.equals("SHAKE128") ? 32 : strA.equals("SHAKE256") ? 64 : interfaceC2821u1.d();
        this.f28309b = iD;
        int i10 = 16;
        this.f28310c = 16;
        double d10 = iD * 8;
        int i11 = 0;
        int i12 = 16;
        int i13 = 0;
        while (true) {
            i12 >>= 1;
            if (i12 == 0) {
                break;
            } else {
                i13++;
            }
        }
        int iCeil = (int) Math.ceil(d10 / ((double) i13));
        int i14 = iCeil * 15;
        int i15 = 0;
        while (true) {
            i14 >>= 1;
            if (i14 == 0) {
                break;
            } else {
                i15++;
            }
        }
        while (true) {
            i10 >>= 1;
            if (i10 == 0) {
                break;
            } else {
                i11++;
            }
        }
        int iFloor = ((int) Math.floor(i15 / i11)) + 1 + iCeil;
        this.f28311d = iFloor;
        String strA2 = interfaceC2821u1.a();
        if (strA2 == null) {
            Map<String, C2726e1> map = C2726e1.f28213b;
            throw new NullPointerException("algorithmName == null");
        }
        if (C2726e1.f28213b.get(C2726e1.a(iD, iFloor, strA2)) != null) {
            return;
        }
        throw new IllegalArgumentException("cannot find OID for digest algorithm: " + interfaceC2821u1.a());
    }
}
