package com.dynatrace.agent.storage.preference;

import androidx.datastore.core.DataStore;
import androidx.datastore.preferences.core.Preferences;
import androidx.datastore.preferences.core.PreferencesKeys;
import androidx.datastore.preferences.core.PreferencesKt;
import com.dynatrace.agent.storage.db.EndPointInfo;
import com.dynatrace.agent.storage.preference.EndPointInfoDataSourceImpl;
import com.dynatrace.android.agent.util.Utility;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: EndPointInfoDataSourceImpl.kt */
/* loaded from: classes.dex */
public final class EndPointInfoDataSourceImpl implements EndPointInfoDataSource {
    private final DataStore dataStore;

    public EndPointInfoDataSourceImpl(DataStore dataStore) {
        Intrinsics.checkNotNullParameter(dataStore, "dataStore");
        this.dataStore = dataStore;
    }

    @Override // com.dynatrace.agent.storage.preference.EndPointInfoDataSource
    public Object getEndPointInfo(Continuation continuation) {
        final Flow m514catch = FlowKt.m514catch(this.dataStore.getData(), new EndPointInfoDataSourceImpl$getEndPointInfo$2(null));
        return FlowKt.first(FlowKt.m514catch(new Flow() { // from class: com.dynatrace.agent.storage.preference.EndPointInfoDataSourceImpl$getEndPointInfo$$inlined$map$1

            /* compiled from: Emitters.kt */
            /* renamed from: com.dynatrace.agent.storage.preference.EndPointInfoDataSourceImpl$getEndPointInfo$$inlined$map$1$2, reason: invalid class name */
            /* loaded from: classes.dex */
            public static final class AnonymousClass2 implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;

                /* renamed from: com.dynatrace.agent.storage.preference.EndPointInfoDataSourceImpl$getEndPointInfo$$inlined$map$1$2$1, reason: invalid class name */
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

                /* JADX WARN: Removed duplicated region for block: B:15:0x0031  */
                /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
                @Override // kotlinx.coroutines.flow.FlowCollector
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final Object emit(Object obj, Continuation continuation) {
                    AnonymousClass1 anonymousClass1;
                    int i;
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
                                EndPointInfoDataSourceImpl.Keys keys = EndPointInfoDataSourceImpl.Keys.INSTANCE;
                                String str = (String) preferences.get(keys.getAPP_ID());
                                if (str == null) {
                                    str = "";
                                }
                                String str2 = (String) preferences.get(keys.getBEACON_URL());
                                EndPointInfo endPointInfo = new EndPointInfo(str, str2 != null ? str2 : "");
                                anonymousClass1.label = 1;
                                if (flowCollector.emit(endPointInfo, anonymousClass1) == coroutine_suspended) {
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
        }, new EndPointInfoDataSourceImpl$getEndPointInfo$4(null)), continuation);
    }

    @Override // com.dynatrace.agent.storage.preference.EndPointInfoDataSource
    public Object setEndPointInfo(EndPointInfo endPointInfo, Continuation continuation) {
        Utility.devLog("dtxStorage", "endpoint info is updated: " + endPointInfo);
        Object edit = PreferencesKt.edit(this.dataStore, new EndPointInfoDataSourceImpl$setEndPointInfo$2(endPointInfo, null), continuation);
        return edit == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? edit : Unit.INSTANCE;
    }

    @Override // com.dynatrace.agent.storage.preference.EndPointInfoDataSource
    public Object clearPreferences(Continuation continuation) {
        Utility.devLog("dtxStorage", "endpoint preferences are cleared");
        Object edit = PreferencesKt.edit(this.dataStore, new EndPointInfoDataSourceImpl$clearPreferences$2(null), continuation);
        return edit == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? edit : Unit.INSTANCE;
    }

    /* compiled from: EndPointInfoDataSourceImpl.kt */
    /* loaded from: classes.dex */
    public static final class Keys {
        public static final Keys INSTANCE = new Keys();
        private static final Preferences.Key APP_ID = PreferencesKeys.stringKey("ep_app_id");
        private static final Preferences.Key BEACON_URL = PreferencesKeys.stringKey("ep_beacon_url");

        private Keys() {
        }

        public final Preferences.Key getAPP_ID() {
            return APP_ID;
        }

        public final Preferences.Key getBEACON_URL() {
            return BEACON_URL;
        }
    }
}
