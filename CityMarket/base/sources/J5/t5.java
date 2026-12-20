package J5;

import android.content.Context;
import com.google.android.datatransport.Priority;
import java.io.UnsupportedEncodingException;
import java.util.HashMap;

/* JADX INFO: compiled from: com.google.mlkit:vision-common@@17.3.0 */
/* JADX INFO: loaded from: classes.dex */
public final class t5 implements InterfaceC0731g5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p261q7.n f3750a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p261q7.n f3751b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AbstractC0745i5 f3752c;

    public t5(Context context, AbstractC0745i5 abstractC0745i5) {
        this.f3752c = abstractC0745i5;
        V4.a aVar = V4.a.f8501e;
        X4.r.b(context);
        final X4.o oVarC = X4.r.a().c(aVar);
        if (V4.a.f8500d.contains(U4.c.a("json"))) {
            this.f3750a = new p261q7.n(new N7.b() { // from class: J5.q5
                @Override // N7.b
                public final Object get() {
                    return oVarC.a("FIREBASE_ML_SDK", U4.c.a("json"), new U4.h() { // from class: J5.s5
                        @Override // U4.h
                        public final Object apply(Object obj) {
                            return (byte[]) obj;
                        }
                    });
                }
            });
        }
        this.f3751b = new p261q7.n(new N7.b() { // from class: J5.r5
            @Override // N7.b
            public final Object get() {
                return oVarC.a("FIREBASE_ML_SDK", U4.c.a("proto"), new U4.h() { // from class: J5.p5
                    @Override // U4.h
                    public final Object apply(Object obj) {
                        return (byte[]) obj;
                    }
                });
            }
        });
    }

    public static U4.a b(AbstractC0745i5 abstractC0745i5, InterfaceC0724f5 interfaceC0724f5) {
        byte[] bArrA;
        int iA = abstractC0745i5.a();
        o5 o5Var = (o5) interfaceC0724f5;
        o5Var.f3626b.f3411i = Boolean.valueOf(1 == (iA ^ 1));
        A4 a10 = o5Var.f3626b;
        a10.f3409g = Boolean.FALSE;
        D4 d10 = new D4(a10, null);
        C0829w3 c0829w3 = o5Var.f3625a;
        c0829w3.f3776a = d10;
        try {
            z5.a();
            if (iA == 0) {
                C0841y3 c0841y3 = new C0841y3(c0829w3, null);
                I7.e eVar = new I7.e();
                H2.f3460a.configure(eVar);
                eVar.f2936d = true;
                bArrA = new I7.d(eVar).a(c0841y3).getBytes("utf-8");
            } else {
                C0841y3 c0841y4 = new C0841y3(c0829w3, null);
                C0753k c0753k = new C0753k();
                H2.f3460a.configure(c0753k);
                bArrA = new C0760l(new HashMap(c0753k.f3576a), new HashMap(c0753k.f3577b), c0753k.f3578c).a(c0841y4);
            }
            return new U4.a(null, bArrA, Priority.VERY_LOW, null, null);
        } catch (UnsupportedEncodingException e10) {
            throw new UnsupportedOperationException("Failed to covert logging to UTF-8 byte array", e10);
        }
    }

    @Override // J5.InterfaceC0731g5
    public final void a(InterfaceC0724f5 interfaceC0724f5) {
        AbstractC0745i5 abstractC0745i5 = this.f3752c;
        if (abstractC0745i5.a() != 0) {
            ((U4.i) this.f3751b.get()).b(b(abstractC0745i5, interfaceC0724f5));
            return;
        }
        p261q7.n nVar = this.f3750a;
        if (nVar != null) {
            ((U4.i) nVar.get()).b(b(abstractC0745i5, interfaceC0724f5));
        }
    }
}
