package E2;

import D.C0102q0;
import D.InterfaceC0070a0;
import java.util.HashMap;
import java.util.Objects;

/* loaded from: classes.dex */
public final class x implements InterfaceC0070a0 {

    /* renamed from: S, reason: collision with root package name */
    public final boolean f1402S;

    /* renamed from: T, reason: collision with root package name */
    public final int f1403T;

    /* renamed from: U, reason: collision with root package name */
    public final Object f1404U;

    /* renamed from: V, reason: collision with root package name */
    public final Object f1405V;

    /* renamed from: W, reason: collision with root package name */
    public final Object f1406W;

    public x(C0102q0 c0102q0, C2.k kVar, C2.d[] dVarArr, boolean z2, int i5) {
        Objects.requireNonNull(c0102q0);
        this.f1406W = c0102q0;
        this.f1404U = kVar;
        this.f1405V = dVarArr;
        this.f1402S = z2;
        this.f1403T = i5;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:10|(7:12|(2:44|(1:46)(7:47|48|(1:50)(1:(1:52)(2:53|54))|(4:16|(2:40|(2:42|(1:(5:21|(3:24|(4:26|27|28|29)(1:30)|22)|31|28|29)(3:(3:33|(2:35|(2:38|27)(1:37))|39)|28|29))))|18|(0))|43|28|29))|14|(0)|43|28|29)|58|59|(15:61|(1:63)|64|65|67|68|(2:70|(1:(1:73)(1:74)))(1:88)|75|76|78|79|(0)|43|28|29)|14|(0)|43|28|29) */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x008e, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x008f, code lost:
    
        B5.a.i("Camera2EncoderProfilesProvider", "Unable to get CamcorderProfile by quality: " + r20, r0);
        r0 = null;
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0174  */
    @Override // D.InterfaceC0070a0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public D.InterfaceC0072b0 b(int r20) {
        /*
            Method dump skipped, instructions count: 476
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: E2.x.b(int):D.b0");
    }

    @Override // D.InterfaceC0070a0
    public boolean e(int i5) {
        return this.f1402S && b(i5) != null;
    }

    public x(String str, B.D d4) {
        boolean z2;
        int i5;
        this.f1405V = new HashMap();
        this.f1404U = str;
        try {
            i5 = Integer.parseInt(str);
            z2 = true;
        } catch (NumberFormatException unused) {
            B5.a.h("Camera2EncoderProfilesProvider", "Camera id is not an integer: " + str + ", unable to create Camera2EncoderProfilesProvider");
            z2 = false;
            i5 = -1;
        }
        this.f1402S = z2;
        this.f1403T = i5;
        this.f1406W = d4;
    }
}
