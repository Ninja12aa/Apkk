package com.dynatrace.agent.storage.preference;

import androidx.datastore.core.DataStore;
import androidx.datastore.preferences.core.MutablePreferences;
import androidx.datastore.preferences.core.Preferences;
import androidx.datastore.preferences.core.PreferencesKeys;
import androidx.datastore.preferences.core.PreferencesKt;
import com.dynatrace.agent.metrics.AppVersion;
import com.dynatrace.agent.storage.preference.MetricsDiskDataSource;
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

/* compiled from: MetricsDiskDataSource.kt */
/* loaded from: classes.dex */
public final class MetricsDiskDataSource {
    private final DataStore dataStore;

    public MetricsDiskDataSource(DataStore dataStore) {
        Intrinsics.checkNotNullParameter(dataStore, "dataStore");
        this.dataStore = dataStore;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object getMetrics(Continuation continuation) {
        MetricsDiskDataSource$getMetrics$1 metricsDiskDataSource$getMetrics$1;
        int i;
        try {
            if (continuation instanceof MetricsDiskDataSource$getMetrics$1) {
                metricsDiskDataSource$getMetrics$1 = (MetricsDiskDataSource$getMetrics$1) continuation;
                int i2 = metricsDiskDataSource$getMetrics$1.label;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    metricsDiskDataSource$getMetrics$1.label = i2 - Integer.MIN_VALUE;
                    Object obj = metricsDiskDataSource$getMetrics$1.result;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    i = metricsDiskDataSource$getMetrics$1.label;
                    if (i != 0) {
                        ResultKt.throwOnFailure(obj);
                        final Flow m514catch = FlowKt.m514catch(this.dataStore.getData(), new MetricsDiskDataSource$getMetrics$2(null));
                        Flow m514catch2 = FlowKt.m514catch(new Flow() { // from class: com.dynatrace.agent.storage.preference.MetricsDiskDataSource$getMetrics$$inlined$map$1

                            /* compiled from: Emitters.kt */
                            /* renamed from: com.dynatrace.agent.storage.preference.MetricsDiskDataSource$getMetrics$$inlined$map$1$2, reason: invalid class name */
                            /* loaded from: classes.dex */
                            public static final class AnonymousClass2 implements FlowCollector {
                                final /* synthetic */ FlowCollector $this_unsafeFlow;
                                final /* synthetic */ MetricsDiskDataSource this$0;

                                /* renamed from: com.dynatrace.agent.storage.preference.MetricsDiskDataSource$getMetrics$$inlined$map$1$2$1, reason: invalid class name */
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

                                public AnonymousClass2(FlowCollector flowCollector, MetricsDiskDataSource metricsDiskDataSource) {
                                    this.$this_unsafeFlow = flowCollector;
                                    this.this$0 = metricsDiskDataSource;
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
                                    AppVersion createAppVersion;
                                    MetricsData metricsData;
                                    int i2;
                                    if (continuation instanceof AnonymousClass1) {
                                        anonymousClass1 = (AnonymousClass1) continuation;
                                        int i3 = anonymousClass1.label;
                                        if ((i3 & Integer.MIN_VALUE) != 0) {
                                            anonymousClass1.label = i3 - Integer.MIN_VALUE;
                                            Object obj2 = anonymousClass1.result;
                                            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                            i = anonymousClass1.label;
                                            if (i != 0) {
                                                ResultKt.throwOnFailure(obj2);
                                                FlowCollector flowCollector = this.$this_unsafeFlow;
                                                Preferences preferences = (Preferences) obj;
                                                MetricsDiskDataSource.Keys keys = MetricsDiskDataSource.Keys.INSTANCE;
                                                String str = (String) preferences.get(keys.getSESSION_ID());
                                                String str2 = str == null ? "" : str;
                                                if (str2.length() == 0) {
                                                    metricsData = null;
                                                    i2 = 1;
                                                } else {
                                                    Integer num = (Integer) preferences.get(keys.getDEVICE_SCREEN_WIDTH());
                                                    int intValue = num != null ? num.intValue() : -1;
                                                    Integer num2 = (Integer) preferences.get(keys.getDEVICE_SCREEN_HEIGHT());
                                                    int intValue2 = num2 != null ? num2.intValue() : -1;
                                                    Integer num3 = (Integer) preferences.get(keys.getDEVICE_ORIENTATION());
                                                    int intValue3 = num3 != null ? num3.intValue() : -1;
                                                    Integer num4 = (Integer) preferences.get(keys.getDEVICE_BATTERY_LEVEL());
                                                    int intValue4 = num4 != null ? num4.intValue() : -1;
                                                    Double d = (Double) preferences.get(keys.getLOCATION_LATITUDE());
                                                    Double d2 = (Double) preferences.get(keys.getLOCATION_LONGITUDE());
                                                    String str3 = (String) preferences.get(keys.getDEVICE_MANUFACTURER());
                                                    String str4 = (String) preferences.get(keys.getDEVICE_MODEL_IDENTIFIER());
                                                    Boolean bool = (Boolean) preferences.get(keys.getDEVICE_IS_ROOTED());
                                                    boolean booleanValue = bool != null ? bool.booleanValue() : false;
                                                    String str5 = (String) preferences.get(keys.getOS_NAME());
                                                    String str6 = str5 == null ? "" : str5;
                                                    String str7 = (String) preferences.get(keys.getOS_VERSION());
                                                    String str8 = (String) preferences.get(keys.getBUNDLE());
                                                    createAppVersion = this.this$0.createAppVersion((Long) preferences.get(keys.getAPP_VERSION_CODE()), (String) preferences.get(keys.getAPP_VERSION_NAME()));
                                                    String str9 = (String) preferences.get(keys.getINSTANCE_ID());
                                                    String str10 = str9 == null ? "" : str9;
                                                    String str11 = (String) preferences.get(keys.getNETWORK_TYPE());
                                                    String str12 = str11 == null ? "" : str11;
                                                    Boolean bool2 = (Boolean) preferences.get(keys.getCRASH_REPORTING());
                                                    boolean booleanValue2 = bool2 != null ? bool2.booleanValue() : false;
                                                    Boolean bool3 = (Boolean) preferences.get(keys.getSESSION_ACTIVE());
                                                    metricsData = new MetricsData(intValue, intValue2, intValue3, intValue4, d, d2, str3, str4, booleanValue, str6, str7, str8, createAppVersion, str10, str2, str12, booleanValue2, bool3 != null ? bool3.booleanValue() : false);
                                                    i2 = 1;
                                                }
                                                anonymousClass1.label = i2;
                                                if (flowCollector.emit(metricsData, anonymousClass1) == coroutine_suspended) {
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
                                Object collect = Flow.this.collect(new AnonymousClass2(flowCollector, this), continuation2);
                                return collect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? collect : Unit.INSTANCE;
                            }
                        }, new MetricsDiskDataSource$getMetrics$4(null));
                        metricsDiskDataSource$getMetrics$1.label = 1;
                        obj = FlowKt.first(m514catch2, metricsDiskDataSource$getMetrics$1);
                        if (obj == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    return (MetricsData) obj;
                }
            }
            if (i != 0) {
            }
            return (MetricsData) obj;
        } catch (Exception e) {
            Utility.devLog("dtxStorage", "there is no metrics available", e);
            return null;
        }
        metricsDiskDataSource$getMetrics$1 = new MetricsDiskDataSource$getMetrics$1(this, continuation);
        Object obj2 = metricsDiskDataSource$getMetrics$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = metricsDiskDataSource$getMetrics$1.label;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final AppVersion createAppVersion(Long l, String str) {
        if (l == null || l.longValue() < 1) {
            return null;
        }
        return new AppVersion(l.longValue(), str);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(9:1|(2:3|(7:5|6|7|(1:(1:10)(2:16|17))(3:18|19|(1:21))|11|12|13))|24|6|7|(0)(0)|11|12|13) */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x002b, code lost:
    
        r6 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x005d, code lost:
    
        com.dynatrace.android.agent.util.Utility.devLog("dtxStorage", "metrics preferences can't be stored", r6);
     */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object setMetrics(MetricsData metricsData, Continuation continuation) {
        MetricsDiskDataSource$setMetrics$1 metricsDiskDataSource$setMetrics$1;
        int i;
        if (continuation instanceof MetricsDiskDataSource$setMetrics$1) {
            metricsDiskDataSource$setMetrics$1 = (MetricsDiskDataSource$setMetrics$1) continuation;
            int i2 = metricsDiskDataSource$setMetrics$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                metricsDiskDataSource$setMetrics$1.label = i2 - Integer.MIN_VALUE;
                Object obj = metricsDiskDataSource$setMetrics$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = metricsDiskDataSource$setMetrics$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    Utility.devLog("dtxStorage", "metrics are updated: " + metricsData);
                    DataStore dataStore = this.dataStore;
                    MetricsDiskDataSource$setMetrics$2 metricsDiskDataSource$setMetrics$2 = new MetricsDiskDataSource$setMetrics$2(metricsData, this, null);
                    metricsDiskDataSource$setMetrics$1.label = 1;
                    if (PreferencesKt.edit(dataStore, metricsDiskDataSource$setMetrics$2, metricsDiskDataSource$setMetrics$1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }
        }
        metricsDiskDataSource$setMetrics$1 = new MetricsDiskDataSource$setMetrics$1(this, continuation);
        Object obj2 = metricsDiskDataSource$setMetrics$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = metricsDiskDataSource$setMetrics$1.label;
        if (i != 0) {
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setOrRemove(MutablePreferences mutablePreferences, Preferences.Key key, Object obj) {
        if (obj != null) {
            mutablePreferences.set(key, obj);
        } else {
            mutablePreferences.remove(key);
        }
    }

    /* compiled from: MetricsDiskDataSource.kt */
    /* loaded from: classes.dex */
    public static final class Keys {
        public static final Keys INSTANCE = new Keys();
        private static final Preferences.Key DEVICE_SCREEN_WIDTH = PreferencesKeys.intKey("mt_deviceScreenWidth");
        private static final Preferences.Key DEVICE_SCREEN_HEIGHT = PreferencesKeys.intKey("mt_deviceScreenHeight");
        private static final Preferences.Key DEVICE_ORIENTATION = PreferencesKeys.intKey("mt_deviceOrientation");
        private static final Preferences.Key DEVICE_BATTERY_LEVEL = PreferencesKeys.intKey("mt_deviceBatteryLevel");
        private static final Preferences.Key DEVICE_MANUFACTURER = PreferencesKeys.stringKey("mt_deviceManufacturer");
        private static final Preferences.Key DEVICE_MODEL_IDENTIFIER = PreferencesKeys.stringKey("mt_deviceModelIdentifier");
        private static final Preferences.Key DEVICE_IS_ROOTED = PreferencesKeys.booleanKey("mt_deviceIsRooted");
        private static final Preferences.Key LOCATION_LATITUDE = PreferencesKeys.doubleKey("mt_locationLatitude");
        private static final Preferences.Key LOCATION_LONGITUDE = PreferencesKeys.doubleKey("mt_locationLongitude");
        private static final Preferences.Key OS_NAME = PreferencesKeys.stringKey("mt_osName");
        private static final Preferences.Key OS_VERSION = PreferencesKeys.stringKey("mt_osVersion");
        private static final Preferences.Key BUNDLE = PreferencesKeys.stringKey("mt_bundle");
        private static final Preferences.Key APP_VERSION_CODE = PreferencesKeys.longKey("mt_versionCode");
        private static final Preferences.Key APP_VERSION_NAME = PreferencesKeys.stringKey("mt_versionName");
        private static final Preferences.Key INSTANCE_ID = PreferencesKeys.stringKey("mt_instanceId");
        private static final Preferences.Key SESSION_ID = PreferencesKeys.stringKey("mt_sessionId");
        private static final Preferences.Key SESSION_ACTIVE = PreferencesKeys.booleanKey("mt_sessionActive");
        private static final Preferences.Key CRASH_REPORTING = PreferencesKeys.booleanKey("mt_crashReporting");
        private static final Preferences.Key NETWORK_TYPE = PreferencesKeys.stringKey("mt_networkType");

        private Keys() {
        }

        public final Preferences.Key getDEVICE_SCREEN_WIDTH() {
            return DEVICE_SCREEN_WIDTH;
        }

        public final Preferences.Key getDEVICE_SCREEN_HEIGHT() {
            return DEVICE_SCREEN_HEIGHT;
        }

        public final Preferences.Key getDEVICE_ORIENTATION() {
            return DEVICE_ORIENTATION;
        }

        public final Preferences.Key getDEVICE_BATTERY_LEVEL() {
            return DEVICE_BATTERY_LEVEL;
        }

        public final Preferences.Key getDEVICE_MANUFACTURER() {
            return DEVICE_MANUFACTURER;
        }

        public final Preferences.Key getDEVICE_MODEL_IDENTIFIER() {
            return DEVICE_MODEL_IDENTIFIER;
        }

        public final Preferences.Key getDEVICE_IS_ROOTED() {
            return DEVICE_IS_ROOTED;
        }

        public final Preferences.Key getLOCATION_LATITUDE() {
            return LOCATION_LATITUDE;
        }

        public final Preferences.Key getLOCATION_LONGITUDE() {
            return LOCATION_LONGITUDE;
        }

        public final Preferences.Key getOS_NAME() {
            return OS_NAME;
        }

        public final Preferences.Key getOS_VERSION() {
            return OS_VERSION;
        }

        public final Preferences.Key getBUNDLE() {
            return BUNDLE;
        }

        public final Preferences.Key getAPP_VERSION_CODE() {
            return APP_VERSION_CODE;
        }

        public final Preferences.Key getAPP_VERSION_NAME() {
            return APP_VERSION_NAME;
        }

        public final Preferences.Key getINSTANCE_ID() {
            return INSTANCE_ID;
        }

        public final Preferences.Key getSESSION_ID() {
            return SESSION_ID;
        }

        public final Preferences.Key getSESSION_ACTIVE() {
            return SESSION_ACTIVE;
        }

        public final Preferences.Key getCRASH_REPORTING() {
            return CRASH_REPORTING;
        }

        public final Preferences.Key getNETWORK_TYPE() {
            return NETWORK_TYPE;
        }
    }
}
