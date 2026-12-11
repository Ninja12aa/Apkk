package g3;

import java.io.IOException;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/* renamed from: g3.a0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class RunnableC1348a0 implements Runnable {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f9420S = 1;

    /* renamed from: T, reason: collision with root package name */
    public final URL f9421T;

    /* renamed from: U, reason: collision with root package name */
    public final byte[] f9422U;

    /* renamed from: V, reason: collision with root package name */
    public final String f9423V;

    /* renamed from: W, reason: collision with root package name */
    public final Object f9424W;

    /* renamed from: X, reason: collision with root package name */
    public final Map f9425X;

    /* renamed from: Y, reason: collision with root package name */
    public final /* synthetic */ K3.e f9426Y;

    public RunnableC1348a0(C1351b0 c1351b0, String str, URL url, byte[] bArr, Map map, Z z2) {
        Objects.requireNonNull(c1351b0);
        this.f9426Y = c1351b0;
        F2.C.e(str);
        F2.C.h(url);
        this.f9421T = url;
        this.f9422U = bArr;
        this.f9424W = z2;
        this.f9423V = str;
        this.f9425X = map;
    }

    public void a(int i5, IOException iOException, byte[] bArr, Map map) {
        C1390o0 c1390o0 = ((C1396q0) ((X0) this.f9426Y).f2277S).f9714Y;
        C1396q0.i(c1390o0);
        c1390o0.L(new W0(this, i5, iOException, bArr, map));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 13, insn: 0x0287: MOVE (r11 I:??[OBJECT, ARRAY]) = (r13 I:??[OBJECT, ARRAY]) (LINE:648), block:B:178:0x0285 */
    /* JADX WARN: Not initialized variable reg: 13, insn: 0x028a: MOVE (r12 I:??[OBJECT, ARRAY]) = (r13 I:??[OBJECT, ARRAY]) (LINE:651), block:B:175:0x0289 */
    /* JADX WARN: Removed duplicated region for block: B:126:0x02fa  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x02e5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:139:0x02c5  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x02b0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0163 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0141 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r8v25, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r8v26, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r8v35, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r8v37 */
    /* JADX WARN: Type inference failed for: r8v38 */
    /* JADX WARN: Type inference failed for: r8v39 */
    /* JADX WARN: Type inference failed for: r8v40 */
    /* JADX WARN: Type inference failed for: r8v42, types: [boolean] */
    /* JADX WARN: Type inference failed for: r8v49 */
    /* JADX WARN: Type inference failed for: r8v50 */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void run() {
        /*
            Method dump skipped, instructions count: 794
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: g3.RunnableC1348a0.run():void");
    }

    public RunnableC1348a0(X0 x02, String str, URL url, byte[] bArr, HashMap hashMap, V0 v02) {
        Objects.requireNonNull(x02);
        this.f9426Y = x02;
        F2.C.e(str);
        this.f9421T = url;
        this.f9422U = bArr;
        this.f9424W = v02;
        this.f9423V = str;
        this.f9425X = hashMap;
    }
}
