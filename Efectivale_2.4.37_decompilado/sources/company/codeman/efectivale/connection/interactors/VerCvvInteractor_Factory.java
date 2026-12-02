package company.codeman.efectivale.connection.interactors;

import company.codeman.efectivale.connection.entities.CardManagementEntity;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Provider;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import t4.p2;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
/* loaded from: classes.dex */
public final class VerCvvInteractor_Factory implements Factory<p2> {
    private final Provider<CardManagementEntity> cardManagementEntityProvider;

    private VerCvvInteractor_Factory(Provider<CardManagementEntity> provider) {
        this.cardManagementEntityProvider = provider;
    }

    public static VerCvvInteractor_Factory create(Provider<CardManagementEntity> provider) {
        return new VerCvvInteractor_Factory(provider);
    }

    public static p2 newInstance(CardManagementEntity cardManagementEntity) {
        return new p2(cardManagementEntity);
    }

    @Override // javax.inject.Provider
    public p2 get() {
        return newInstance((CardManagementEntity) this.cardManagementEntityProvider.get());
    }
}
