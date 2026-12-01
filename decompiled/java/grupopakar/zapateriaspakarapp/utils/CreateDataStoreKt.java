package com.grupopakar.zapateriaspakarapp.utils;

import androidx.datastore.core.DataStore;
import androidx.datastore.preferences.core.PreferenceDataStoreFactory;
import androidx.datastore.preferences.core.Preferences;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import okio.Path;

/* compiled from: createDataStore.kt */
@Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u001a\u001a\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\"\u000e\u0010\u0006\u001a\u00020\u0005X\u0080T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"createDataStore", "Landroidx/datastore/core/DataStore;", "Landroidx/datastore/preferences/core/Preferences;", "producePath", "Lkotlin/Function0;", "", "dataStore", "composeApp_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class CreateDataStoreKt {
    public static final String dataStore = "dice.preferences_pb";

    public static final DataStore<Preferences> createDataStore(final Function0<String> producePath) {
        Intrinsics.checkNotNullParameter(producePath, "producePath");
        return PreferenceDataStoreFactory.createWithPath$default(PreferenceDataStoreFactory.INSTANCE, null, null, null, new Function0() { // from class: com.grupopakar.zapateriaspakarapp.utils.CreateDataStoreKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Path createDataStore$lambda$0;
                createDataStore$lambda$0 = CreateDataStoreKt.createDataStore$lambda$0(Function0.this);
                return createDataStore$lambda$0;
            }
        }, 7, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Path createDataStore$lambda$0(Function0 function0) {
        return Path.Companion.get$default(Path.INSTANCE, (String) function0.invoke(), false, 1, (Object) null);
    }
}
