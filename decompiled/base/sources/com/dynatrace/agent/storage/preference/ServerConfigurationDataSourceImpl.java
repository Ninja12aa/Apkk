package com.dynatrace.agent.storage.preference;

import androidx.datastore.core.DataStore;
import androidx.datastore.preferences.core.Preferences;
import androidx.datastore.preferences.core.PreferencesKeys;
import androidx.datastore.preferences.core.PreferencesKt;
import com.dynatrace.agent.storage.preference.ServerConfigurationDataSourceImpl;
import com.dynatrace.android.agent.util.Utility;
import java.util.ArrayList;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: ServerConfigurationDataSourceImpl.kt */
/* loaded from: classes.dex */
public final class ServerConfigurationDataSourceImpl implements ServerConfigurationDataSource {
    private final DataStore dataStore;
    private volatile ServerConfigurationV4 serverConfiguration;

    public ServerConfigurationDataSourceImpl(DataStore dataStore) {
        Intrinsics.checkNotNullParameter(dataStore, "dataStore");
        this.dataStore = dataStore;
        this.serverConfiguration = ServerConfigurationV4.Companion.getDEFAULT_CONFIG();
    }

    @Override // com.dynatrace.agent.storage.preference.ServerConfigurationDataSource
    public ServerConfigurationV4 getServerConfiguration() {
        return this.serverConfiguration;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    @Override // com.dynatrace.agent.storage.preference.ServerConfigurationDataSource
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object preloadServerConfiguration(Continuation continuation) {
        ServerConfigurationDataSourceImpl$preloadServerConfiguration$1 serverConfigurationDataSourceImpl$preloadServerConfiguration$1;
        int i;
        ServerConfigurationDataSourceImpl serverConfigurationDataSourceImpl;
        if (continuation instanceof ServerConfigurationDataSourceImpl$preloadServerConfiguration$1) {
            serverConfigurationDataSourceImpl$preloadServerConfiguration$1 = (ServerConfigurationDataSourceImpl$preloadServerConfiguration$1) continuation;
            int i2 = serverConfigurationDataSourceImpl$preloadServerConfiguration$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                serverConfigurationDataSourceImpl$preloadServerConfiguration$1.label = i2 - Integer.MIN_VALUE;
                Object obj = serverConfigurationDataSourceImpl$preloadServerConfiguration$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = serverConfigurationDataSourceImpl$preloadServerConfiguration$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    final Flow m514catch = FlowKt.m514catch(this.dataStore.getData(), new ServerConfigurationDataSourceImpl$preloadServerConfiguration$2(null));
                    Flow m514catch2 = FlowKt.m514catch(new Flow() { // from class: com.dynatrace.agent.storage.preference.ServerConfigurationDataSourceImpl$preloadServerConfiguration$$inlined$map$1

                        /* compiled from: Emitters.kt */
                        /* renamed from: com.dynatrace.agent.storage.preference.ServerConfigurationDataSourceImpl$preloadServerConfiguration$$inlined$map$1$2, reason: invalid class name */
                        /* loaded from: classes.dex */
                        public static final class AnonymousClass2 implements FlowCollector {
                            final /* synthetic */ FlowCollector $this_unsafeFlow;

                            /* renamed from: com.dynatrace.agent.storage.preference.ServerConfigurationDataSourceImpl$preloadServerConfiguration$$inlined$map$1$2$1, reason: invalid class name */
                            /* loaded from: classes.dex */
                            public static final class AnonymousClass1 extends ContinuationImpl {
                                int label;
                                /* synthetic */ Object result;

                                public AnonymousClass1(Continuation continuation) {
                                    super(continuation);
                                }

                                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                public final Object invokeSuspend(Object obj) {
                                    this.result = obj;
                                    this.label |= Integer.MIN_VALUE;
                                    return AnonymousClass2.this.emit(null, this);
                                }
                            }

                            public AnonymousClass2(FlowCollector flowCollector) {
                                this.$this_unsafeFlow = flowCollector;
                            }

                            /* JADX WARN: Removed duplicated region for block: B:15:0x0036  */
                            /* JADX WARN: Removed duplicated region for block: B:8:0x0027  */
                            @Override // kotlinx.coroutines.flow.FlowCollector
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                            */
                            public final Object emit(Object obj, Continuation continuation) {
                                AnonymousClass1 anonymousClass1;
                                int i;
                                List emptyList;
                                List split$default;
                                if (continuation instanceof AnonymousClass1) {
                                    anonymousClass1 = (AnonymousClass1) continuation;
                                    int i2 = anonymousClass1.label;
                                    if ((i2 & Integer.MIN_VALUE) != 0) {
                                        anonymousClass1.label = i2 - Integer.MIN_VALUE;
                                        Object obj2 = anonymousClass1.result;
                                        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                        i = anonymousClass1.label;
                                        if (i != 0) {
                                            ResultKt.throwOnFailure(obj2);
                                            FlowCollector flowCollector = this.$this_unsafeFlow;
                                            Preferences preferences = (Preferences) obj;
                                            ServerConfigurationDataSourceImpl.Keys keys = ServerConfigurationDataSourceImpl.Keys.INSTANCE;
                                            Integer num = (Integer) preferences.get(keys.getMAX_BEACON_SIZE_KIB());
                                            int intValue = num != null ? num.intValue() : 1024;
                                            Integer num2 = (Integer) preferences.get(keys.getMAX_EVENT_SIZE_KIB());
                                            int intValue2 = num2 != null ? num2.intValue() : 256;
                                            Boolean bool = (Boolean) preferences.get(keys.getCAPTURE());
                                            boolean booleanValue = bool != null ? bool.booleanValue() : true;
                                            String str = (String) preferences.get(keys.getUSER_INTERACTION_CAPTURE());
                                            if (str == null || (split$default = StringsKt.split$default((CharSequence) str, new String[]{","}, false, 0, 6, (Object) null)) == null) {
                                                emptyList = CollectionsKt.emptyList();
                                            } else {
                                                emptyList = new ArrayList();
                                                for (Object obj3 : split$default) {
                                                    if (((String) obj3).length() > 0) {
                                                        emptyList.add(obj3);
                                                    }
                                                }
                                            }
                                            List list = emptyList;
                                            String str2 = (String) preferences.get(ServerConfigurationDataSourceImpl.Keys.INSTANCE.getTRACESTATE_PREFIX());
                                            if (str2 == null) {
                                                str2 = "";
                                            }
                                            ServerConfigurationV4 serverConfigurationV4 = new ServerConfigurationV4(0L, intValue, intValue2, booleanValue, list, str2);
                                            anonymousClass1.label = 1;
                                            if (flowCollector.emit(serverConfigurationV4, anonymousClass1) == coroutine_suspended) {
                                                return coroutine_suspended;
                                            }
                                        } else {
                                            if (i != 1) {
                                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                            }
                                            ResultKt.throwOnFailure(obj2);
                                        }
                                        return Unit.INSTANCE;
                                    }
                                }
                                anonymousClass1 = new AnonymousClass1(continuation);
                                Object obj22 = anonymousClass1.result;
                                Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                i = anonymousClass1.label;
                                if (i != 0) {
                                }
                                return Unit.INSTANCE;
                            }
                        }

                        @Override // kotlinx.coroutines.flow.Flow
                        public Object collect(FlowCollector flowCollector, Continuation continuation2) {
                            Object collect = Flow.this.collect(new AnonymousClass2(flowCollector), continuation2);
                            return collect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? collect : Unit.INSTANCE;
                        }
                    }, new ServerConfigurationDataSourceImpl$preloadServerConfiguration$4(null));
                    serverConfigurationDataSourceImpl$preloadServerConfiguration$1.L$0 = this;
                    serverConfigurationDataSourceImpl$preloadServerConfiguration$1.L$1 = this;
                    serverConfigurationDataSourceImpl$preloadServerConfiguration$1.label = 1;
                    obj = FlowKt.first(m514catch2, serverConfigurationDataSourceImpl$preloadServerConfiguration$1);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    serverConfigurationDataSourceImpl = this;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    this = (ServerConfigurationDataSourceImpl) serverConfigurationDataSourceImpl$preloadServerConfiguration$1.L$1;
                    serverConfigurationDataSourceImpl = (ServerConfigurationDataSourceImpl) serverConfigurationDataSourceImpl$preloadServerConfiguration$1.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                this.serverConfiguration = (ServerConfigurationV4) obj;
                Utility.devLog("dtxStorage", "preloading of ServerConfiguration complete: " + serverConfigurationDataSourceImpl.getServerConfiguration());
                return Unit.INSTANCE;
            }
        }
        serverConfigurationDataSourceImpl$preloadServerConfiguration$1 = new ServerConfigurationDataSourceImpl$preloadServerConfiguration$1(this, continuation);
        Object obj2 = serverConfigurationDataSourceImpl$preloadServerConfiguration$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = serverConfigurationDataSourceImpl$preloadServerConfiguration$1.label;
        if (i != 0) {
        }
        this.serverConfiguration = (ServerConfigurationV4) obj2;
        Utility.devLog("dtxStorage", "preloading of ServerConfiguration complete: " + serverConfigurationDataSourceImpl.getServerConfiguration());
        return Unit.INSTANCE;
    }

    @Override // com.dynatrace.agent.storage.preference.ServerConfigurationDataSource
    public Object setServerConfiguration(ServerConfigurationV4 serverConfigurationV4, Continuation continuation) {
        Utility.devLog("dtxStorage", "configuration is updated: " + serverConfigurationV4);
        this.serverConfiguration = serverConfigurationV4;
        Object edit = PreferencesKt.edit(this.dataStore, new ServerConfigurationDataSourceImpl$setServerConfiguration$2(serverConfigurationV4, null), continuation);
        return edit == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? edit : Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    @Override // com.dynatrace.agent.storage.preference.ServerConfigurationDataSource
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object resetServerConfiguration(Continuation continuation) {
        ServerConfigurationDataSourceImpl$resetServerConfiguration$1 serverConfigurationDataSourceImpl$resetServerConfiguration$1;
        int i;
        if (continuation instanceof ServerConfigurationDataSourceImpl$resetServerConfiguration$1) {
            serverConfigurationDataSourceImpl$resetServerConfiguration$1 = (ServerConfigurationDataSourceImpl$resetServerConfiguration$1) continuation;
            int i2 = serverConfigurationDataSourceImpl$resetServerConfiguration$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                serverConfigurationDataSourceImpl$resetServerConfiguration$1.label = i2 - Integer.MIN_VALUE;
                Object obj = serverConfigurationDataSourceImpl$resetServerConfiguration$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = serverConfigurationDataSourceImpl$resetServerConfiguration$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    Utility.devLog("dtxStorage", "configuration preferences are cleared");
                    DataStore dataStore = this.dataStore;
                    ServerConfigurationDataSourceImpl$resetServerConfiguration$2 serverConfigurationDataSourceImpl$resetServerConfiguration$2 = new ServerConfigurationDataSourceImpl$resetServerConfiguration$2(null);
                    serverConfigurationDataSourceImpl$resetServerConfiguration$1.L$0 = this;
                    serverConfigurationDataSourceImpl$resetServerConfiguration$1.label = 1;
                    if (PreferencesKt.edit(dataStore, serverConfigurationDataSourceImpl$resetServerConfiguration$2, serverConfigurationDataSourceImpl$resetServerConfiguration$1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    this = (ServerConfigurationDataSourceImpl) serverConfigurationDataSourceImpl$resetServerConfiguration$1.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                this.serverConfiguration = ServerConfigurationV4.Companion.getDEFAULT_CONFIG();
                return Unit.INSTANCE;
            }
        }
        serverConfigurationDataSourceImpl$resetServerConfiguration$1 = new ServerConfigurationDataSourceImpl$resetServerConfiguration$1(this, continuation);
        Object obj2 = serverConfigurationDataSourceImpl$resetServerConfiguration$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = serverConfigurationDataSourceImpl$resetServerConfiguration$1.label;
        if (i != 0) {
        }
        this.serverConfiguration = ServerConfigurationV4.Companion.getDEFAULT_CONFIG();
        return Unit.INSTANCE;
    }

    /* compiled from: ServerConfigurationDataSourceImpl.kt */
    /* loaded from: classes.dex */
    public static final class Keys {
        public static final Keys INSTANCE = new Keys();
        private static final Preferences.Key REVISION = PreferencesKeys.longKey("sc_revision");
        private static final Preferences.Key MAX_BEACON_SIZE_KIB = PreferencesKeys.intKey("sc_max_beacon_size_kib");
        private static final Preferences.Key MAX_EVENT_SIZE_KIB = PreferencesKeys.intKey("sc_max_event_size_kib");
        private static final Preferences.Key CAPTURE = PreferencesKeys.booleanKey("sc_capture");
        private static final Preferences.Key USER_INTERACTION_CAPTURE = PreferencesKeys.stringKey("sc_user_interaction_capture");
        private static final Preferences.Key TRACESTATE_PREFIX = PreferencesKeys.stringKey("sc_tracestate_key_prefix");

        private Keys() {
        }

        public final Preferences.Key getREVISION() {
            return REVISION;
        }

        public final Preferences.Key getMAX_BEACON_SIZE_KIB() {
            return MAX_BEACON_SIZE_KIB;
        }

        public final Preferences.Key getMAX_EVENT_SIZE_KIB() {
            return MAX_EVENT_SIZE_KIB;
        }

        public final Preferences.Key getCAPTURE() {
            return CAPTURE;
        }

        public final Preferences.Key getUSER_INTERACTION_CAPTURE() {
            return USER_INTERACTION_CAPTURE;
        }

        public final Preferences.Key getTRACESTATE_PREFIX() {
            return TRACESTATE_PREFIX;
        }
    }
}
