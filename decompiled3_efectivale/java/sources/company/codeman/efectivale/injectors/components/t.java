package company.codeman.efectivale.injectors.components;

import company.codeman.efectivale.connection.entities.MovementsEntity;
import dagger.internal.Factory;
import t4.e2;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public abstract class t implements Factory {
    public static e2 a(o oVar, MovementsEntity movementsEntity) {
        return (e2) dagger.internal.c.e(oVar.e(movementsEntity));
    }
}
