package company.codeman.efectivale.connection.interactors;

import company.codeman.efectivale.connection.entities.CardManagementEntity;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Provider;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import t4.j2;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
/* loaded from: classes.dex */
public final class VerCvvInteractor_Factory implements Factory<j2> {
    private final Provider<CardManagementEntity> cardManagementEntityProvider;

    private VerCvvInteractor_Factory(Provider<CardManagementEntity> provider) {
        this.cardManagementEntityProvider = provider;
    }

    public static VerCvvInteractor_Factory create(Provider<CardManagementEntity> provider) {
        return new VerCvvInteractor_Factory(provider);
    }

    public static j2 newInstance(CardManagementEntity cardManagementEntity) {
        return new j2(cardManagementEntity);
    }

    @Override // javax.inject.Provider
    public j2 get() {
        return newInstance((CardManagementEntity) this.cardManagementEntityProvider.get());
    }
}
