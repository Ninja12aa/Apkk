package company.codeman.efectivale.injectors.components;

import company.codeman.efectivale.connection.entities.CardManagementEntity;
import dagger.internal.Factory;
import t4.s1;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class t implements Factory {
    public static s1 a(q qVar, CardManagementEntity cardManagementEntity) {
        return (s1) dagger.internal.c.e(qVar.c(cardManagementEntity));
    }
}
