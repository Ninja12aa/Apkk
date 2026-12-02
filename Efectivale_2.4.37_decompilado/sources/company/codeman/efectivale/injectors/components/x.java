package company.codeman.efectivale.injectors.components;

import company.codeman.efectivale.connection.entities.ReceiptsEntity;
import dagger.internal.Factory;
import t4.k2;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class x implements Factory {
    public static k2 a(q qVar, ReceiptsEntity receiptsEntity) {
        return (k2) dagger.internal.c.e(qVar.g(receiptsEntity));
    }
}
