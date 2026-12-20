package p107gc;

import java.util.Map;

/* JADX INFO: renamed from: gc.t3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2817t3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Z0 f28427a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f28428b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f28429c;

    public C2817t3(int i10, InterfaceC2821u1 interfaceC2821u1) {
        if (i10 < 2) {
            throw new IllegalArgumentException("height must be >= 2");
        }
        if (interfaceC2821u1 == null) {
            throw new NullPointerException("digest == null");
        }
        Z0 z10 = new Z0(new C2762k1(interfaceC2821u1));
        this.f28427a = z10;
        this.f28428b = i10;
        int i11 = 2;
        while (true) {
            int i12 = this.f28428b;
            if (i11 > i12) {
                throw new IllegalStateException("should never happen...");
            }
            if ((i12 - i11) % 2 == 0) {
                this.f28429c = i11;
                String strA = this.f28427a.f28106a.f28308a.a();
                int iA = a();
                int i13 = this.f28427a.f28106a.f28310c;
                int i14 = z10.f28106a.f28311d;
                if (strA != null) {
                    C2708b1.f28143b.get(C2708b1.a(strA, iA, i13, i14, i10));
                    return;
                } else {
                    Map<String, C2708b1> map = C2708b1.f28143b;
                    throw new NullPointerException("algorithmName == null");
                }
            }
            i11++;
        }
    }

    public final int a() {
        return this.f28427a.f28106a.f28309b;
    }
}
