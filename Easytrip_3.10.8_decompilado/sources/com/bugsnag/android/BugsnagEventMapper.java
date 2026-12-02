package com.bugsnag.android;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.exifinterface.media.ExifInterface;
import com.bugsnag.android.ThreadType;
import com.bugsnag.android.internal.DateUtils;
import com.bugsnag.android.internal.InternalMetricsImpl;
import com.facebook.devicerequests.internal.DeviceRequestsHelper;
import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import com.facebook.internal.ServerProtocol;
import com.onesignal.session.internal.outcomes.impl.OutcomeEventsTable;
import com.stripe.android.model.Stripe3ds2AuthParams;
import j$.util.DesugarTimeZone;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.TypeIntrinsics;

/* compiled from: BugsnagEventMapper.kt */
@kotlin.Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0093\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000*\u0001\u0006\b\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J#\u0010\b\u001a\u00020\t2\u0014\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u000bH\u0000¢\u0006\u0002\b\rJ#\u0010\u000e\u001a\u00020\u000f2\u0014\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u000bH\u0000¢\u0006\u0002\b\u0011J#\u0010\u0012\u001a\u00020\u00132\u0014\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u000bH\u0000¢\u0006\u0002\b\u0015J%\u0010\u0016\u001a\u00020\u00172\u0016\u0010\u0018\u001a\u0012\u0012\u0006\b\u0000\u0012\u00020\f\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u000bH\u0000¢\u0006\u0002\b\u0019J%\u0010\u001a\u001a\u00020\u001b2\u0016\u0010\u0018\u001a\u0012\u0012\u0006\b\u0000\u0012\u00020\f\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u000bH\u0000¢\u0006\u0002\b\u001cJ)\u0010\u001d\u001a\u00020\u001e2\u001a\u0010\u001f\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\f\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u000b0 H\u0000¢\u0006\u0002\b!J#\u0010\"\u001a\u00020#2\u0014\u0010$\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u000bH\u0000¢\u0006\u0002\b%J-\u0010&\u001a\u00020'2\u0016\u0010(\u001a\u0012\u0012\u0006\b\u0000\u0012\u00020\f\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u000b2\u0006\u0010)\u001a\u00020\fH\u0000¢\u0006\u0002\b*J-\u0010+\u001a\u00020,2\u0016\u0010(\u001a\u0012\u0012\u0006\b\u0000\u0012\u00020\f\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u000b2\u0006\u0010)\u001a\u00020\fH\u0000¢\u0006\u0002\b-J#\u0010.\u001a\u00020/2\u0014\u00100\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u000bH\u0000¢\u0006\u0002\b1J7\u00102\u001a\u0002032\u0016\u0010(\u001a\u0012\u0012\u0006\b\u0000\u0012\u00020\f\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u000b2\u0006\u00104\u001a\u0002052\b\u00106\u001a\u0004\u0018\u000107H\u0000¢\u0006\u0002\b8J*\u00109\u001a\u0002H:\"\u0006\b\u0000\u0010:\u0018\u0001*\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u000b2\u0006\u0010;\u001a\u00020\fH\u0082\b¢\u0006\u0002\u0010<J\f\u0010=\u001a\u00020>*\u00020\fH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0007¨\u0006?"}, d2 = {"Lcom/bugsnag/android/BugsnagEventMapper;", "", "logger", "Lcom/bugsnag/android/Logger;", "(Lcom/bugsnag/android/Logger;)V", "ndkDateFormatHolder", "com/bugsnag/android/BugsnagEventMapper$ndkDateFormatHolder$1", "Lcom/bugsnag/android/BugsnagEventMapper$ndkDateFormatHolder$1;", "convertAppWithState", "Lcom/bugsnag/android/AppWithState;", Stripe3ds2AuthParams.FIELD_APP, "", "", "convertAppWithState$bugsnag_android_core_release", "convertBreadcrumbInternal", "Lcom/bugsnag/android/BreadcrumbInternal;", "breadcrumb", "convertBreadcrumbInternal$bugsnag_android_core_release", "convertDeviceWithState", "Lcom/bugsnag/android/DeviceWithState;", DeviceRequestsHelper.DEVICE_INFO_DEVICE, "convertDeviceWithState$bugsnag_android_core_release", "convertError", "Lcom/bugsnag/android/Error;", "error", "convertError$bugsnag_android_core_release", "convertErrorInternal", "Lcom/bugsnag/android/ErrorInternal;", "convertErrorInternal$bugsnag_android_core_release", "convertStacktrace", "Lcom/bugsnag/android/Stacktrace;", "trace", "", "convertStacktrace$bugsnag_android_core_release", "convertThread", "Lcom/bugsnag/android/ThreadInternal;", "thread", "convertThread$bugsnag_android_core_release", "convertToEvent", "Lcom/bugsnag/android/Event;", "map", "apiKey", "convertToEvent$bugsnag_android_core_release", "convertToEventImpl", "Lcom/bugsnag/android/EventInternal;", "convertToEventImpl$bugsnag_android_core_release", "convertUser", "Lcom/bugsnag/android/User;", "user", "convertUser$bugsnag_android_core_release", "deserializeSeverityReason", "Lcom/bugsnag/android/SeverityReason;", "unhandled", "", SDKConstants.PARAM_DEBUG_MESSAGE_SEVERITY, "Lcom/bugsnag/android/Severity;", "deserializeSeverityReason$bugsnag_android_core_release", "readEntry", ExifInterface.GPS_DIRECTION_TRUE, SDKConstants.PARAM_KEY, "(Ljava/util/Map;Ljava/lang/String;)Ljava/lang/Object;", "toDate", "Ljava/util/Date;", "bugsnag-android-core_release"}, k = 1, mv = {1, 4, 2})
/* loaded from: classes3.dex */
public final class BugsnagEventMapper {
    private final Logger logger;
    private final BugsnagEventMapper$ndkDateFormatHolder$1 ndkDateFormatHolder;

    /* JADX WARN: Type inference failed for: r2v1, types: [com.bugsnag.android.BugsnagEventMapper$ndkDateFormatHolder$1] */
    public BugsnagEventMapper(Logger logger) {
        kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(logger, "logger");
        this.logger = logger;
        this.ndkDateFormatHolder = new ThreadLocal<DateFormat>() { // from class: com.bugsnag.android.BugsnagEventMapper$ndkDateFormatHolder$1
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // java.lang.ThreadLocal
            public DateFormat initialValue() {
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss'Z'", Locale.US);
                simpleDateFormat.setTimeZone(DesugarTimeZone.getTimeZone("UTC"));
                return simpleDateFormat;
            }
        };
    }

    public final Event convertToEvent$bugsnag_android_core_release(Map<? super String, ? extends Object> map, String apiKey) {
        kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(map, "map");
        kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(apiKey, "apiKey");
        return new Event(convertToEventImpl$bugsnag_android_core_release(map, apiKey), this.logger);
    }

    public final EventInternal convertToEventImpl$bugsnag_android_core_release(Map<? super String, ? extends Object> map, String apiKey) {
        kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(map, "map");
        kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(apiKey, "apiKey");
        EventInternal eventInternal = new EventInternal(apiKey, this.logger, null, null, null, null, null, null, null, null, null, null, null, 8188, null);
        Object obj = map.get("exceptions");
        if (!(obj instanceof List)) {
            obj = null;
        }
        List list = (List) obj;
        if (list != null) {
            List<Error> errors = eventInternal.getErrors();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                errors.add(new Error(convertErrorInternal$bugsnag_android_core_release((Map) it.next()), this.logger));
            }
        }
        Object obj2 = map.get("user");
        if (!(obj2 instanceof Map)) {
            if (obj2 == null) {
                throw new IllegalStateException("cannot find json property 'user'");
            }
            throw new IllegalArgumentException("json property 'user' not of expected type, found " + obj2.getClass().getName());
        }
        eventInternal.setUserImpl$bugsnag_android_core_release(convertUser$bugsnag_android_core_release((Map) obj2));
        Object obj3 = map.get("metaData");
        if (!(obj3 instanceof Map)) {
            if (obj3 == null) {
                throw new IllegalStateException("cannot find json property 'metaData'");
            }
            throw new IllegalArgumentException("json property 'metaData' not of expected type, found " + obj3.getClass().getName());
        }
        for (Map.Entry entry : ((Map) obj3).entrySet()) {
            eventInternal.addMetadata((String) entry.getKey(), (Map) entry.getValue());
        }
        Object obj4 = map.get("featureFlags");
        if (!(obj4 instanceof List)) {
            if (obj4 == null) {
                throw new IllegalStateException("cannot find json property 'featureFlags'");
            }
            throw new IllegalArgumentException("json property 'featureFlags' not of expected type, found " + obj4.getClass().getName());
        }
        for (Map map2 : (List) obj4) {
            Object obj5 = map2.get("featureFlag");
            if (!(obj5 instanceof String)) {
                if (obj5 == null) {
                    throw new IllegalStateException("cannot find json property 'featureFlag'");
                }
                throw new IllegalArgumentException("json property 'featureFlag' not of expected type, found " + obj5.getClass().getName());
            }
            String str = (String) obj5;
            Object obj6 = map2.get("variant");
            if (!(obj6 instanceof String)) {
                obj6 = null;
            }
            eventInternal.addFeatureFlag(str, (String) obj6);
        }
        Object obj7 = map.get("breadcrumbs");
        if (!(obj7 instanceof List)) {
            if (obj7 == null) {
                throw new IllegalStateException("cannot find json property 'breadcrumbs'");
            }
            throw new IllegalArgumentException("json property 'breadcrumbs' not of expected type, found " + obj7.getClass().getName());
        }
        List<Breadcrumb> breadcrumbs = eventInternal.getBreadcrumbs();
        Iterator it2 = ((List) obj7).iterator();
        while (it2.hasNext()) {
            breadcrumbs.add(new Breadcrumb(convertBreadcrumbInternal$bugsnag_android_core_release((Map) it2.next()), this.logger));
        }
        Object obj8 = map.get("context");
        if (!(obj8 instanceof String)) {
            obj8 = null;
        }
        eventInternal.setContext((String) obj8);
        Object obj9 = map.get("groupingHash");
        if (!(obj9 instanceof String)) {
            obj9 = null;
        }
        eventInternal.setGroupingHash((String) obj9);
        Object obj10 = map.get(Stripe3ds2AuthParams.FIELD_APP);
        if (!(obj10 instanceof Map)) {
            if (obj10 == null) {
                throw new IllegalStateException("cannot find json property 'app'");
            }
            throw new IllegalArgumentException("json property 'app' not of expected type, found " + obj10.getClass().getName());
        }
        eventInternal.setApp(convertAppWithState$bugsnag_android_core_release((Map) obj10));
        Object obj11 = map.get(DeviceRequestsHelper.DEVICE_INFO_DEVICE);
        if (!(obj11 instanceof Map)) {
            if (obj11 == null) {
                throw new IllegalStateException("cannot find json property 'device'");
            }
            throw new IllegalArgumentException("json property 'device' not of expected type, found " + obj11.getClass().getName());
        }
        eventInternal.setDevice(convertDeviceWithState$bugsnag_android_core_release((Map) obj11));
        Object obj12 = map.get(OutcomeEventsTable.COLUMN_NAME_SESSION);
        if (!(obj12 instanceof Map)) {
            obj12 = null;
        }
        Map map3 = (Map) obj12;
        if (map3 != null) {
            eventInternal.session = new Session(map3, this.logger);
            Unit unit = Unit.INSTANCE;
        }
        Object obj13 = map.get("threads");
        if (!(obj13 instanceof List)) {
            obj13 = null;
        }
        List list2 = (List) obj13;
        if (list2 != null) {
            List<Thread> threads = eventInternal.getThreads();
            Iterator it3 = list2.iterator();
            while (it3.hasNext()) {
                threads.add(new Thread(convertThread$bugsnag_android_core_release((Map) it3.next()), this.logger));
            }
        }
        Object obj14 = map.get("projectPackages");
        List list3 = (List) (obj14 instanceof List ? obj14 : null);
        if (list3 != null) {
            eventInternal.setProjectPackages$bugsnag_android_core_release(list3);
            Unit unit2 = Unit.INSTANCE;
        }
        Object obj15 = map.get(SDKConstants.PARAM_DEBUG_MESSAGE_SEVERITY);
        if (!(obj15 instanceof String)) {
            if (obj15 == null) {
                throw new IllegalStateException("cannot find json property 'severity'");
            }
            throw new IllegalArgumentException("json property 'severity' not of expected type, found " + obj15.getClass().getName());
        }
        Severity fromDescriptor$bugsnag_android_core_release = Severity.INSTANCE.fromDescriptor$bugsnag_android_core_release((String) obj15);
        Object obj16 = map.get("unhandled");
        if (obj16 instanceof Boolean) {
            eventInternal.updateSeverityReasonInternal$bugsnag_android_core_release(deserializeSeverityReason$bugsnag_android_core_release(map, ((Boolean) obj16).booleanValue(), fromDescriptor$bugsnag_android_core_release));
            eventInternal.normalizeStackframeErrorTypes$bugsnag_android_core_release();
            eventInternal.setInternalMetrics(new InternalMetricsImpl(TypeIntrinsics.asMutableMap(map.get("usage"))));
            return eventInternal;
        }
        if (obj16 == null) {
            throw new IllegalStateException("cannot find json property 'unhandled'");
        }
        throw new IllegalArgumentException("json property 'unhandled' not of expected type, found " + obj16.getClass().getName());
    }

    public final Error convertError$bugsnag_android_core_release(Map<? super String, ? extends Object> error) {
        kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(error, "error");
        return new Error(convertErrorInternal$bugsnag_android_core_release(error), this.logger);
    }

    public final ErrorInternal convertErrorInternal$bugsnag_android_core_release(Map<? super String, ? extends Object> error) {
        kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(error, "error");
        Object obj = error.get("errorClass");
        if (!(obj instanceof String)) {
            if (obj == null) {
                throw new IllegalStateException("cannot find json property 'errorClass'");
            }
            throw new IllegalArgumentException("json property 'errorClass' not of expected type, found " + obj.getClass().getName());
        }
        String str = (String) obj;
        Object obj2 = error.get("message");
        if (!(obj2 instanceof String)) {
            obj2 = null;
        }
        String str2 = (String) obj2;
        Object obj3 = error.get("type");
        if (!(obj3 instanceof String)) {
            if (obj3 == null) {
                throw new IllegalStateException("cannot find json property 'type'");
            }
            throw new IllegalArgumentException("json property 'type' not of expected type, found " + obj3.getClass().getName());
        }
        String str3 = (String) obj3;
        ErrorType fromDescriptor = ErrorType.INSTANCE.fromDescriptor(str3);
        if (fromDescriptor == null) {
            throw new IllegalArgumentException("unknown ErrorType: '" + str3 + '\'');
        }
        Object obj4 = error.get("stacktrace");
        if (obj4 instanceof List) {
            return new ErrorInternal(str, str2, convertStacktrace$bugsnag_android_core_release((List) obj4), fromDescriptor);
        }
        if (obj4 == null) {
            throw new IllegalStateException("cannot find json property 'stacktrace'");
        }
        throw new IllegalArgumentException("json property 'stacktrace' not of expected type, found " + obj4.getClass().getName());
    }

    public final User convertUser$bugsnag_android_core_release(Map<String, ? extends Object> user) {
        kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(user, "user");
        Object obj = user.get("id");
        if (!(obj instanceof String)) {
            obj = null;
        }
        String str = (String) obj;
        Object obj2 = user.get("email");
        if (!(obj2 instanceof String)) {
            obj2 = null;
        }
        String str2 = (String) obj2;
        Object obj3 = user.get("name");
        return new User(str, str2, (String) (obj3 instanceof String ? obj3 : null));
    }

    public final BreadcrumbInternal convertBreadcrumbInternal$bugsnag_android_core_release(Map<String, ? extends Object> breadcrumb) {
        kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(breadcrumb, "breadcrumb");
        Object obj = breadcrumb.get("name");
        if (!(obj instanceof String)) {
            if (obj == null) {
                throw new IllegalStateException("cannot find json property 'name'");
            }
            throw new IllegalArgumentException("json property 'name' not of expected type, found " + obj.getClass().getName());
        }
        String str = (String) obj;
        Object obj2 = breadcrumb.get("type");
        if (!(obj2 instanceof String)) {
            if (obj2 == null) {
                throw new IllegalStateException("cannot find json property 'type'");
            }
            throw new IllegalArgumentException("json property 'type' not of expected type, found " + obj2.getClass().getName());
        }
        BreadcrumbType fromDescriptor$bugsnag_android_core_release = BreadcrumbType.INSTANCE.fromDescriptor$bugsnag_android_core_release((String) obj2);
        if (fromDescriptor$bugsnag_android_core_release == null) {
            fromDescriptor$bugsnag_android_core_release = BreadcrumbType.MANUAL;
        }
        Object obj3 = breadcrumb.get("metaData");
        if (!TypeIntrinsics.isMutableMap(obj3)) {
            obj3 = null;
        }
        Map map = (Map) obj3;
        Object obj4 = breadcrumb.get("timestamp");
        if (obj4 instanceof String) {
            return new BreadcrumbInternal(str, fromDescriptor$bugsnag_android_core_release, map, toDate((String) obj4));
        }
        if (obj4 == null) {
            throw new IllegalStateException("cannot find json property 'timestamp'");
        }
        throw new IllegalArgumentException("json property 'timestamp' not of expected type, found " + obj4.getClass().getName());
    }

    public final AppWithState convertAppWithState$bugsnag_android_core_release(Map<String, ? extends Object> app) {
        kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(app, "app");
        Object obj = app.get("binaryArch");
        if (!(obj instanceof String)) {
            obj = null;
        }
        String str = (String) obj;
        Object obj2 = app.get("id");
        if (!(obj2 instanceof String)) {
            obj2 = null;
        }
        String str2 = (String) obj2;
        Object obj3 = app.get("releaseStage");
        if (!(obj3 instanceof String)) {
            obj3 = null;
        }
        String str3 = (String) obj3;
        Object obj4 = app.get("version");
        if (!(obj4 instanceof String)) {
            obj4 = null;
        }
        String str4 = (String) obj4;
        Object obj5 = app.get("codeBundleId");
        if (!(obj5 instanceof String)) {
            obj5 = null;
        }
        String str5 = (String) obj5;
        Object obj6 = app.get("buildUUID");
        if (!(obj6 instanceof String)) {
            obj6 = null;
        }
        String str6 = (String) obj6;
        Object obj7 = app.get("type");
        if (!(obj7 instanceof String)) {
            obj7 = null;
        }
        String str7 = (String) obj7;
        Object obj8 = app.get("versionCode");
        if (!(obj8 instanceof Number)) {
            obj8 = null;
        }
        Number number = (Number) obj8;
        Integer valueOf = number != null ? Integer.valueOf(number.intValue()) : null;
        Object obj9 = app.get(TypedValues.TransitionType.S_DURATION);
        if (!(obj9 instanceof Number)) {
            obj9 = null;
        }
        Number number2 = (Number) obj9;
        Long valueOf2 = number2 != null ? Long.valueOf(number2.longValue()) : null;
        Object obj10 = app.get("durationInForeground");
        if (!(obj10 instanceof Number)) {
            obj10 = null;
        }
        Number number3 = (Number) obj10;
        Long valueOf3 = number3 != null ? Long.valueOf(number3.longValue()) : null;
        Object obj11 = app.get("inForeground");
        if (!(obj11 instanceof Boolean)) {
            obj11 = null;
        }
        Boolean bool = (Boolean) obj11;
        Object obj12 = app.get("isLaunching");
        return new AppWithState(str, str2, str3, str4, str5, str6, str7, valueOf, valueOf2, valueOf3, bool, (Boolean) (obj12 instanceof Boolean ? obj12 : null));
    }

    public final DeviceWithState convertDeviceWithState$bugsnag_android_core_release(Map<String, ? extends Object> device) {
        String[] strArr;
        LinkedHashMap linkedHashMap;
        kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(device, "device");
        Object obj = device.get(com.freshchat.consumer.sdk.beans.User.DEVICE_META_MANUFACTURER);
        if (!(obj instanceof String)) {
            obj = null;
        }
        String str = (String) obj;
        Object obj2 = device.get("model");
        if (!(obj2 instanceof String)) {
            obj2 = null;
        }
        String str2 = (String) obj2;
        Object obj3 = device.get("osVersion");
        if (!(obj3 instanceof String)) {
            obj3 = null;
        }
        String str3 = (String) obj3;
        Object obj4 = device.get("cpuAbi");
        if (!(obj4 instanceof List)) {
            obj4 = null;
        }
        List list = (List) obj4;
        if (list != null) {
            Object[] array = list.toArray(new String[0]);
            if (array == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
            }
            strArr = (String[]) array;
        } else {
            strArr = null;
        }
        DeviceBuildInfo deviceBuildInfo = new DeviceBuildInfo(str, str2, str3, null, null, null, null, null, strArr);
        Object obj5 = device.get("jailbroken");
        if (!(obj5 instanceof Boolean)) {
            obj5 = null;
        }
        Boolean bool = (Boolean) obj5;
        Object obj6 = device.get("id");
        if (!(obj6 instanceof String)) {
            obj6 = null;
        }
        String str4 = (String) obj6;
        Object obj7 = device.get("locale");
        if (!(obj7 instanceof String)) {
            obj7 = null;
        }
        String str5 = (String) obj7;
        Object obj8 = device.get("totalMemory");
        if (!(obj8 instanceof Number)) {
            obj8 = null;
        }
        Number number = (Number) obj8;
        Long valueOf = number != null ? Long.valueOf(number.longValue()) : null;
        Object obj9 = device.get("runtimeVersions");
        if (!(obj9 instanceof Map)) {
            obj9 = null;
        }
        Map map = (Map) obj9;
        if (map == null || (linkedHashMap = MapsKt.toMutableMap(map)) == null) {
            linkedHashMap = new LinkedHashMap();
        }
        Map map2 = linkedHashMap;
        Object obj10 = device.get("freeDisk");
        if (!(obj10 instanceof Number)) {
            obj10 = null;
        }
        Number number2 = (Number) obj10;
        Long valueOf2 = number2 != null ? Long.valueOf(number2.longValue()) : null;
        Object obj11 = device.get("freeMemory");
        if (!(obj11 instanceof Number)) {
            obj11 = null;
        }
        Number number3 = (Number) obj11;
        Long valueOf3 = number3 != null ? Long.valueOf(number3.longValue()) : null;
        Object obj12 = device.get("orientation");
        if (!(obj12 instanceof String)) {
            obj12 = null;
        }
        String str6 = (String) obj12;
        Object obj13 = device.get("time");
        if (!(obj13 instanceof String)) {
            obj13 = null;
        }
        String str7 = (String) obj13;
        return new DeviceWithState(deviceBuildInfo, bool, str4, str5, valueOf, map2, valueOf2, valueOf3, str6, str7 != null ? toDate(str7) : null);
    }

    public final ThreadInternal convertThread$bugsnag_android_core_release(Map<String, ? extends Object> thread) {
        Stacktrace stacktrace;
        kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(thread, "thread");
        Object obj = thread.get("id");
        if (!(obj instanceof Number)) {
            obj = null;
        }
        Number number = (Number) obj;
        long longValue = number != null ? number.longValue() : 0L;
        Object obj2 = thread.get("name");
        if (!(obj2 instanceof String)) {
            if (obj2 == null) {
                throw new IllegalStateException("cannot find json property 'name'");
            }
            throw new IllegalArgumentException("json property 'name' not of expected type, found " + obj2.getClass().getName());
        }
        String str = (String) obj2;
        ThreadType.Companion companion = ThreadType.INSTANCE;
        Object obj3 = thread.get("type");
        if (!(obj3 instanceof String)) {
            if (obj3 == null) {
                throw new IllegalStateException("cannot find json property 'type'");
            }
            throw new IllegalArgumentException("json property 'type' not of expected type, found " + obj3.getClass().getName());
        }
        ThreadType fromDescriptor$bugsnag_android_core_release = companion.fromDescriptor$bugsnag_android_core_release((String) obj3);
        if (fromDescriptor$bugsnag_android_core_release == null) {
            fromDescriptor$bugsnag_android_core_release = ThreadType.ANDROID;
        }
        ThreadType threadType = fromDescriptor$bugsnag_android_core_release;
        boolean areEqual = kotlin.jvm.internal.Intrinsics.areEqual(thread.get("errorReportingThread"), (Object) true);
        Object obj4 = thread.get(ServerProtocol.DIALOG_PARAM_STATE);
        if (!(obj4 instanceof String)) {
            if (obj4 == null) {
                throw new IllegalStateException("cannot find json property 'state'");
            }
            throw new IllegalArgumentException("json property 'state' not of expected type, found " + obj4.getClass().getName());
        }
        String str2 = (String) obj4;
        Object obj5 = thread.get("stacktrace");
        List<? extends Map<String, ? extends Object>> list = (List) (obj5 instanceof List ? obj5 : null);
        if (list == null || (stacktrace = convertStacktrace$bugsnag_android_core_release(list)) == null) {
            stacktrace = new Stacktrace(CollectionsKt.emptyList());
        }
        return new ThreadInternal(longValue, str, threadType, areEqual, str2, stacktrace);
    }

    public final Stacktrace convertStacktrace$bugsnag_android_core_release(List<? extends Map<String, ? extends Object>> trace) {
        kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(trace, "trace");
        List<? extends Map<String, ? extends Object>> list = trace;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new Stackframe((Map<String, ? extends Object>) it.next()));
        }
        return new Stacktrace(arrayList);
    }

    public final SeverityReason deserializeSeverityReason$bugsnag_android_core_release(Map<? super String, ? extends Object> map, boolean unhandled, Severity severity) {
        Set entrySet;
        kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(map, "map");
        Object obj = map.get("severityReason");
        if (!(obj instanceof Map)) {
            if (obj == null) {
                throw new IllegalStateException("cannot find json property 'severityReason'");
            }
            throw new IllegalArgumentException("json property 'severityReason' not of expected type, found " + obj.getClass().getName());
        }
        Map map2 = (Map) obj;
        Object obj2 = map2.get("unhandledOverridden");
        if (!(obj2 instanceof Boolean)) {
            if (obj2 == null) {
                throw new IllegalStateException("cannot find json property 'unhandledOverridden'");
            }
            throw new IllegalArgumentException("json property 'unhandledOverridden' not of expected type, found " + obj2.getClass().getName());
        }
        boolean booleanValue = ((Boolean) obj2).booleanValue();
        Object obj3 = map2.get("type");
        if (!(obj3 instanceof String)) {
            if (obj3 == null) {
                throw new IllegalStateException("cannot find json property 'type'");
            }
            throw new IllegalArgumentException("json property 'type' not of expected type, found " + obj3.getClass().getName());
        }
        String str = (String) obj3;
        boolean z = booleanValue ? !unhandled : unhandled;
        Object obj4 = map2.get("attributes");
        if (obj4 != null ? obj4 instanceof Map : true) {
            Map map3 = (Map) obj4;
            Map.Entry entry = (map3 == null || (entrySet = map3.entrySet()) == null) ? null : (Map.Entry) CollectionsKt.singleOrNull(entrySet);
            return new SeverityReason(str, severity, unhandled, z, entry != null ? (String) entry.getValue() : null, entry != null ? (String) entry.getKey() : null);
        }
        if (obj4 == null) {
            throw new IllegalStateException("cannot find json property 'attributes'");
        }
        throw new IllegalArgumentException("json property 'attributes' not of expected type, found " + obj4.getClass().getName());
    }

    private final /* synthetic */ <T> T readEntry(Map<?, ?> map, String str) {
        T t = (T) map.get(str);
        kotlin.jvm.internal.Intrinsics.reifiedOperationMarker(3, ExifInterface.GPS_DIRECTION_TRUE);
        if (t instanceof Object) {
            return t;
        }
        if (t == null) {
            throw new IllegalStateException("cannot find json property '" + str + '\'');
        }
        throw new IllegalArgumentException("json property '" + str + "' not of expected type, found " + t.getClass().getName());
    }

    private final Date toDate(String str) {
        try {
            return DateUtils.fromIso8601(str);
        } catch (IllegalArgumentException unused) {
            DateFormat dateFormat = get();
            if (dateFormat == null) {
                kotlin.jvm.internal.Intrinsics.throwNpe();
            }
            Date parse = dateFormat.parse(str);
            if (parse != null) {
                return parse;
            }
            throw new IllegalArgumentException("cannot parse date " + str);
        }
    }
}
