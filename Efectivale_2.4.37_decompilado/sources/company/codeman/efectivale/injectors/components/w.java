package company.codeman.efectivale.injectors.components;

import company.codeman.efectivale.connection.entities.MovementsEntity;
import dagger.internal.Factory;
import t4.h2;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class w implements Factory {
    public static h2 a(q qVar, MovementsEntity movementsEntity) {
        return (h2) dagger.internal.c.e(qVar.f(movementsEntity));
    }
}
