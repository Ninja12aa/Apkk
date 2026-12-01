package com.grupopakar.zapateriaspakarapp;

import android.content.Context;
import androidx.datastore.core.DataStore;
import androidx.datastore.preferences.core.Preferences;
import com.grupopakar.zapateriaspakarapp.utils.CreateDataStoreKt;
import java.io.File;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: createDataStore.android.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\b\u001a\u00020\tJ\u0016\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\b\u001a\u00020\tH\u0002R\u0016\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/grupopakar/zapateriaspakarapp/DataStoreProvider;", "", "<init>", "()V", "dataStore", "Landroidx/datastore/core/DataStore;", "Landroidx/datastore/preferences/core/Preferences;", "getDataStore", "context", "Landroid/content/Context;", "createDataStore", "composeApp_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class DataStoreProvider {
    private static DataStore<Preferences> dataStore;
    public static final DataStoreProvider INSTANCE = new DataStoreProvider();
    public static final int $stable = 8;

    private DataStoreProvider() {
    }

    public final DataStore<Preferences> getDataStore(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (dataStore == null) {
            synchronized (this) {
                if (dataStore == null) {
                    dataStore = INSTANCE.createDataStore(context);
                }
                Unit unit = Unit.INSTANCE;
            }
        }
        DataStore<Preferences> dataStore2 = dataStore;
        Intrinsics.checkNotNull(dataStore2);
        return dataStore2;
    }

    private final DataStore<Preferences> createDataStore(final Context context) {
        return CreateDataStoreKt.createDataStore(new Function0() { // from class: com.grupopakar.zapateriaspakarapp.DataStoreProvider$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                String createDataStore$lambda$1;
                createDataStore$lambda$1 = DataStoreProvider.createDataStore$lambda$1(context);
                return createDataStore$lambda$1;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String createDataStore$lambda$1(Context context) {
        File filesDir = context.getFilesDir();
        Intrinsics.checkNotNullExpressionValue(filesDir, "getFilesDir(...)");
        String absolutePath = FilesKt.resolve(filesDir, CreateDataStoreKt.dataStore).getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
        return absolutePath;
    }
}
