package com.facebook.appevents;

import H1.C0144a;
import H1.P;
import H1.w;
import android.content.Context;
import android.os.Bundle;
import com.facebook.appevents.AppEventsLogger;
import java.math.BigDecimal;
import java.util.Currency;
import java.util.Map;
import java.util.concurrent.Executor;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public final class InternalAppEventsLogger {
    public static final Companion Companion = new Companion(null);
    private final AppEventsLoggerImpl loggerImpl;

    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public static /* synthetic */ InternalAppEventsLogger createInstance$default(Companion companion, Context context, String str, int i5, Object obj) {
            if ((i5 & 2) != 0) {
                str = null;
            }
            return companion.createInstance(context, str);
        }

        public final InternalAppEventsLogger createInstance(Context context) {
            return createInstance$default(this, context, null, 2, null);
        }

        public final Executor getAnalyticsExecutor() {
            return AppEventsLoggerImpl.Companion.getAnalyticsExecutor();
        }

        public final AppEventsLogger.FlushBehavior getFlushBehavior() {
            return AppEventsLoggerImpl.Companion.getFlushBehavior();
        }

        public final String getPushNotificationsRegistrationId() {
            return AppEventsLoggerImpl.Companion.getPushNotificationsRegistrationId();
        }

        public final void setInternalUserData(Map<String, String> ud) {
            l.f(ud, "ud");
            UserDataStore.setInternalUd(ud);
        }

        public final void setUserData(Bundle bundle) {
            UserDataStore.setUserDataAndHash(bundle);
        }

        private Companion() {
        }

        public final InternalAppEventsLogger createInstance(Context context, String str) {
            return new InternalAppEventsLogger(context, str);
        }

        public final InternalAppEventsLogger createInstance(String activityName, String str, C0144a c0144a) {
            l.f(activityName, "activityName");
            return new InternalAppEventsLogger(activityName, str, c0144a);
        }
    }

    public InternalAppEventsLogger(AppEventsLoggerImpl loggerImpl) {
        l.f(loggerImpl, "loggerImpl");
        this.loggerImpl = loggerImpl;
    }

    public static final InternalAppEventsLogger createInstance(Context context) {
        return Companion.createInstance(context);
    }

    public static final Executor getAnalyticsExecutor() {
        return Companion.getAnalyticsExecutor();
    }

    public static final AppEventsLogger.FlushBehavior getFlushBehavior() {
        return Companion.getFlushBehavior();
    }

    public static final String getPushNotificationsRegistrationId() {
        return Companion.getPushNotificationsRegistrationId();
    }

    public static /* synthetic */ void logEventImplicitly$default(InternalAppEventsLogger internalAppEventsLogger, String str, BigDecimal bigDecimal, Currency currency, Bundle bundle, OperationalData operationalData, int i5, Object obj) {
        if ((i5 & 16) != 0) {
            operationalData = null;
        }
        internalAppEventsLogger.logEventImplicitly(str, bigDecimal, currency, bundle, operationalData);
    }

    public static /* synthetic */ void logPurchaseImplicitly$default(InternalAppEventsLogger internalAppEventsLogger, BigDecimal bigDecimal, Currency currency, Bundle bundle, OperationalData operationalData, int i5, Object obj) {
        if ((i5 & 8) != 0) {
            operationalData = null;
        }
        internalAppEventsLogger.logPurchaseImplicitly(bigDecimal, currency, bundle, operationalData);
    }

    public static final void setInternalUserData(Map<String, String> map) {
        Companion.setInternalUserData(map);
    }

    public static final void setUserData(Bundle bundle) {
        Companion.setUserData(bundle);
    }

    public final void flush() {
        this.loggerImpl.flush();
    }

    public final void logChangedSettingsEvent(Bundle parameters) {
        l.f(parameters, "parameters");
        if (!((parameters.getInt("previous") & 2) != 0)) {
            w wVar = w.f1987a;
            if (!P.c()) {
                return;
            }
        }
        this.loggerImpl.logEventImplicitly("fb_sdk_settings_changed", null, parameters);
    }

    public final void logEvent(String str, Bundle bundle) {
        w wVar = w.f1987a;
        if (P.c()) {
            this.loggerImpl.logEvent(str, bundle);
        }
    }

    public final void logEventFromSE(String str, String str2) {
        this.loggerImpl.logEventFromSE(str, str2);
    }

    public final void logEventImplicitly(String str, BigDecimal bigDecimal, Currency currency, Bundle bundle, OperationalData operationalData) {
        w wVar = w.f1987a;
        if (P.c()) {
            this.loggerImpl.logEventImplicitly(str, bigDecimal, currency, bundle, operationalData);
        }
    }

    public final void logPurchaseImplicitly(BigDecimal bigDecimal, Currency currency, Bundle bundle, OperationalData operationalData) {
        w wVar = w.f1987a;
        if (P.c()) {
            this.loggerImpl.logPurchaseImplicitly(bigDecimal, currency, bundle, operationalData);
        }
    }

    public static final InternalAppEventsLogger createInstance(Context context, String str) {
        return Companion.createInstance(context, str);
    }

    public InternalAppEventsLogger(Context context) {
        this(new AppEventsLoggerImpl(context, (String) null, (C0144a) null));
    }

    public static final InternalAppEventsLogger createInstance(String str, String str2, C0144a c0144a) {
        return Companion.createInstance(str, str2, c0144a);
    }

    public InternalAppEventsLogger(Context context, String str) {
        this(new AppEventsLoggerImpl(context, str, (C0144a) null));
    }

    public final void logEvent(String str, double d4, Bundle bundle) {
        w wVar = w.f1987a;
        if (P.c()) {
            this.loggerImpl.logEvent(str, d4, bundle);
        }
    }

    public final void logEventImplicitly(String str) {
        w wVar = w.f1987a;
        if (P.c()) {
            this.loggerImpl.logEventImplicitly(str, null, null);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public InternalAppEventsLogger(String activityName, String str, C0144a c0144a) {
        this(new AppEventsLoggerImpl(activityName, str, c0144a));
        l.f(activityName, "activityName");
    }

    public final void logEventImplicitly(String str, Double d4, Bundle bundle) {
        w wVar = w.f1987a;
        if (P.c()) {
            this.loggerImpl.logEventImplicitly(str, d4, bundle);
        }
    }

    public final void logEventImplicitly(String str, Bundle bundle) {
        w wVar = w.f1987a;
        if (P.c()) {
            this.loggerImpl.logEventImplicitly(str, null, bundle);
        }
    }
}
