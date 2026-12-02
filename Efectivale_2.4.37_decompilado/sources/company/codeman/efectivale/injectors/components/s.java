package company.codeman.efectivale.injectors.components;

import company.codeman.efectivale.connection.entities.AdministrationEntity;
import dagger.internal.Factory;
import t4.b1;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class s implements Factory {
    public static b1 a(q qVar, AdministrationEntity administrationEntity) {
        return (b1) dagger.internal.c.e(qVar.b(administrationEntity));
    }
}
