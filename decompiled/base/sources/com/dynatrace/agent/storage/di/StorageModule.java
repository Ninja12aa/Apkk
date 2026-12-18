package com.dynatrace.agent.storage.di;

import android.content.Context;
import androidx.datastore.core.CorruptionException;
import androidx.datastore.core.DataStore;
import androidx.datastore.core.handlers.ReplaceFileCorruptionHandler;
import androidx.datastore.preferences.PreferenceDataStoreDelegateKt;
import androidx.datastore.preferences.core.Preferences;
import androidx.datastore.preferences.core.PreferencesFactory;
import androidx.room.Room;
import com.dynatrace.agent.storage.db.EventDatabaseDataSource;
import com.dynatrace.agent.storage.db.EventDatabaseDataSourceImpl;
import com.dynatrace.agent.storage.db.OneAgentDatabase;
import com.dynatrace.agent.storage.memory.DynamicConfigDataSource;
import com.dynatrace.agent.storage.memory.DynamicConfigDataSourceImpl;
import com.dynatrace.agent.storage.preference.DataStoreExitReasonTimestampDataSource;
import com.dynatrace.agent.storage.preference.EndPointInfoDataSource;
import com.dynatrace.agent.storage.preference.EndPointInfoDataSourceImpl;
import com.dynatrace.agent.storage.preference.MetricsDiskDataSource;
import com.dynatrace.agent.storage.preference.ServerConfigurationDataSource;
import com.dynatrace.agent.storage.preference.ServerConfigurationDataSourceImpl;
import com.dynatrace.android.agent.util.Utility;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference2Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: StorageModule.kt */
/* loaded from: classes.dex */
public final class StorageModule {
    static final /* synthetic */ KProperty[] $$delegatedProperties = {Reflection.property2(new PropertyReference2Impl(StorageModule.class, "dataStore", "getDataStore(Landroid/content/Context;)Landroidx/datastore/core/DataStore;", 0))};
    private final Context context;
    private final ReadOnlyProperty dataStore$delegate;
    private final OneAgentDatabase db;

    public StorageModule(Context context, CoroutineScope externalScope) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(externalScope, "externalScope");
        this.context = context;
        this.dataStore$delegate = PreferenceDataStoreDelegateKt.preferencesDataStore$default("dynatrace-preferences", new ReplaceFileCorruptionHandler(new Function1() { // from class: com.dynatrace.agent.storage.di.StorageModule$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Preferences dataStore_delegate$lambda$0;
                dataStore_delegate$lambda$0 = StorageModule.dataStore_delegate$lambda$0((CorruptionException) obj);
                return dataStore_delegate$lambda$0;
            }
        }), null, externalScope, 4, null);
        this.db = (OneAgentDatabase) Room.databaseBuilder(context, OneAgentDatabase.class, "dynatrace-database").build();
    }

    private final DataStore getDataStore(Context context) {
        return (DataStore) this.dataStore$delegate.getValue(context, $$delegatedProperties[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Preferences dataStore_delegate$lambda$0(CorruptionException it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return PreferencesFactory.createEmpty();
    }

    public final EventDatabaseDataSource provideEventDatabaseDataSource$com_dynatrace_agent_release() {
        return new EventDatabaseDataSourceImpl(this.db.eventDao());
    }

    public final ServerConfigurationDataSource provideServerConfigurationDataSource$com_dynatrace_agent_release() {
        return new ServerConfigurationDataSourceImpl(getDataStore(this.context));
    }

    public final EndPointInfoDataSource provideStartupConfigurationDataSource$com_dynatrace_agent_release() {
        return new EndPointInfoDataSourceImpl(getDataStore(this.context));
    }

    public final DynamicConfigDataSource provideDynamicConfigurationDataSource$com_dynatrace_agent_release() {
        return new DynamicConfigDataSourceImpl();
    }

    public final DataStoreExitReasonTimestampDataSource provideExitReasonDataSource$com_dynatrace_agent_release() {
        return new DataStoreExitReasonTimestampDataSource(getDataStore(this.context));
    }

    public final MetricsDiskDataSource provideMetricsDataSource$com_dynatrace_agent_release() {
        return new MetricsDiskDataSource(getDataStore(this.context));
    }

    public final void tearDown() {
        Utility.devLog("dtxStorage", "close DB connection");
        this.db.close();
    }
}
