package C0;

import S0.C0273x;
import android.content.Context;
import java.util.HashMap;
import w0.AbstractC1404c;

/* renamed from: C0.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C0011d implements w4.h {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f837a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f838b;

    public /* synthetic */ C0011d(Context context, int i9) {
        this.f837a = i9;
        this.f838b = context;
    }

    @Override // w4.h
    public final Object get() {
        W0.g gVar;
        switch (this.f837a) {
            case 0:
                return AbstractC1404c.k(this.f838b);
            case 1:
                return new C0273x(this.f838b, new a1.o());
            case 2:
                return new C0273x(this.f838b, new a1.o());
            case 3:
                return new V0.p(this.f838b);
            case 4:
                Context context = this.f838b;
                x4.i0 i0Var = W0.g.f7185p;
                synchronized (W0.g.class) {
                    try {
                        if (W0.g.f7191v == null) {
                            Context applicationContext = context == null ? null : context.getApplicationContext();
                            HashMap hashMap = new HashMap(8);
                            hashMap.put(0, 1000000L);
                            hashMap.put(2, -9223372036854775807L);
                            hashMap.put(3, -9223372036854775807L);
                            hashMap.put(4, -9223372036854775807L);
                            hashMap.put(5, -9223372036854775807L);
                            hashMap.put(10, -9223372036854775807L);
                            hashMap.put(9, -9223372036854775807L);
                            hashMap.put(7, -9223372036854775807L);
                            W0.g.f7191v = new W0.g(applicationContext, hashMap);
                        }
                        gVar = W0.g.f7191v;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return gVar;
            default:
                return new C0020m(this.f838b);
        }
    }
}
