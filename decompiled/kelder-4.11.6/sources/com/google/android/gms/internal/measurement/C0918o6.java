package com.google.android.gms.internal.measurement;

import android.net.Uri;
import com.google.common.util.concurrent.ListenableFuture;
import java.io.IOException;
import java.util.concurrent.Callable;
import java.util.logging.Level;
import r3.InterfaceC1721z;

/* renamed from: com.google.android.gms.internal.measurement.o6, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C0918o6 implements InterfaceC1721z {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7477a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f7478b;

    public /* synthetic */ C0918o6(int i5, Object obj) {
        this.f7477a = i5;
        this.f7478b = obj;
    }

    @Override // r3.InterfaceC1721z
    public final ListenableFuture apply(Object obj) {
        switch (this.f7477a) {
            case 0:
                C0962t6 c0962t6 = (C0962t6) this.f7478b;
                c0962t6.getClass();
                int i5 = ((G5) obj).f6851S;
                if ((i5 == 29501 || i5 == 29537 || i5 == 29538 || i5 == 29539 || i5 == 29540 || i5 == 29541 || i5 == 29542 || i5 == 29543 || i5 == 29544) && !c0962t6.f7580h.L()) {
                    c0962t6.b();
                }
                return r3.N.f11627T;
            case 1:
                final N6 n6 = (N6) obj;
                final B.B0 b02 = (B.B0) this.f7478b;
                b02.getClass();
                Callable callable = new Callable() { // from class: com.google.android.gms.internal.measurement.K6
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        N6 n62 = n6;
                        B.B0 b03 = B.B0.this;
                        C0952s5 c0952s5 = (C0952s5) b03.f63T;
                        G2 g2 = new G2(6);
                        try {
                            Y6 y6 = (Y6) c0952s5.f7555f.get();
                            Uri uri = (Uri) b03.f64U;
                            G2 g22 = new G2(n62);
                            g22.f6845U = new G2[]{g2};
                            return null;
                        } catch (IOException | RuntimeException e6) {
                            AbstractC0868j5.g(Level.WARNING, c0952s5.a(), e6, "Failed to update snapshot for %s flags may be stale.", (String) b03.f65V);
                            return null;
                        }
                    }
                };
                r3.S a3 = ((C0952s5) b02.f63T).a();
                r3.a0 a0Var = new r3.a0(callable);
                ((r3.W) a3).execute(a0Var);
                return a0Var;
            case 2:
                return r3.K.e((ListenableFuture) ((Q6) this.f7478b).f7101e.get());
            case 3:
                return r3.K.d(((C0944r6) this.f7478b).apply(obj));
            case 4:
                return ((C0937q7) this.f7478b).f7521e.j();
            default:
                IOException iOException = (IOException) this.f7478b;
                iOException.addSuppressed((IOException) obj);
                throw iOException;
        }
    }
}
