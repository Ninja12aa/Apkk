package company.codeman.efectivale.injectors.components;

import company.codeman.efectivale.connection.entities.CardManagementEntity;
import dagger.internal.Factory;
import t4.s1;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public abstract class r implements Factory {
    public static s1 a(o oVar, CardManagementEntity cardManagementEntity) {
        return (s1) dagger.internal.c.e(oVar.c(cardManagementEntity));
    }
}
