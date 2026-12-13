package com.google.firebase.storage;

import C0.C0030x;
import Y4.InterfaceC0323a;
import androidx.annotation.Keep;
import com.google.firebase.components.ComponentRegistrar;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Executor;

@Keep
/* loaded from: classes.dex */
public class StorageRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-gcs";
    Z4.p blockingExecutor = new Z4.p(S4.b.class, Executor.class);
    Z4.p uiExecutor = new Z4.p(S4.d.class, Executor.class);

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ g lambda$getComponents$0(Z4.b bVar) {
        return new g((Q4.i) bVar.a(Q4.i.class), bVar.d(InterfaceC0323a.class), bVar.d(W4.b.class), (Executor) bVar.f(this.blockingExecutor), (Executor) bVar.f(this.uiExecutor));
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<Z4.a> getComponents() {
        D6.i b9 = Z4.a.b(g.class);
        b9.f1555c = LIBRARY_NAME;
        b9.d(Z4.h.b(Q4.i.class));
        b9.d(new Z4.h(this.blockingExecutor, 1, 0));
        b9.d(new Z4.h(this.uiExecutor, 1, 0));
        b9.d(Z4.h.a(InterfaceC0323a.class));
        b9.d(Z4.h.a(W4.b.class));
        b9.f1556d = new C0030x(this, 26);
        return Arrays.asList(b9.e(), P7.i.f(LIBRARY_NAME, "21.0.2"));
    }
}
