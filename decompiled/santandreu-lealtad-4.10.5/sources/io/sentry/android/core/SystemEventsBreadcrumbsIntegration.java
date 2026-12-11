package io.sentry.android.core;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import io.sentry.Breadcrumb;
import io.sentry.Hint;
import io.sentry.IScopes;
import io.sentry.ISentryLifecycleToken;
import io.sentry.Integration;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.TypeCheckHint;
import io.sentry.android.core.AppState;
import io.sentry.android.core.internal.util.AndroidCurrentDateProvider;
import io.sentry.android.core.internal.util.Debouncer;
import io.sentry.protocol.Device;
import io.sentry.util.AutoClosableReentrantLock;
import io.sentry.util.Objects;
import io.sentry.util.StringUtils;
import java.io.Closeable;
import java.io.IOException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes4.dex */
public final class SystemEventsBreadcrumbsIntegration implements Integration, Closeable, AppState.AppStateListener {
    private final String[] actions;
    private final Context context;
    Handler customHandler;
    private volatile IntentFilter filter;
    private volatile HandlerThread handlerThread;
    private volatile boolean isClosed;
    private final AtomicBoolean isReceiverRegistered;
    private volatile boolean isStopped;
    private SentryAndroidOptions options;
    private BatteryState previousBatteryState;
    volatile SystemEventsBroadcastReceiver receiver;
    private final AutoClosableReentrantLock receiverLock;
    private IScopes scopes;

    public SystemEventsBreadcrumbsIntegration(Context context) {
        this(context, getDefaultActionsInternal(), null);
    }

    public SystemEventsBreadcrumbsIntegration(Context context, Handler handler) {
        this(context, getDefaultActionsInternal(), handler);
    }

    SystemEventsBreadcrumbsIntegration(Context context, String[] strArr, Handler handler) {
        this.isClosed = false;
        this.isStopped = false;
        this.filter = null;
        this.handlerThread = null;
        this.isReceiverRegistered = new AtomicBoolean(false);
        this.receiverLock = new AutoClosableReentrantLock();
        this.customHandler = null;
        this.context = ContextUtils.getApplicationContext(context);
        this.actions = strArr;
        this.customHandler = handler;
    }

    public SystemEventsBreadcrumbsIntegration(Context context, List<String> list) {
        this.isClosed = false;
        this.isStopped = false;
        this.filter = null;
        this.handlerThread = null;
        this.isReceiverRegistered = new AtomicBoolean(false);
        this.receiverLock = new AutoClosableReentrantLock();
        this.customHandler = null;
        this.context = ContextUtils.getApplicationContext(context);
        String[] strArr = new String[list.size()];
        this.actions = strArr;
        list.toArray(strArr);
    }

    @Override // io.sentry.Integration
    public void register(IScopes iScopes, SentryOptions sentryOptions) {
        Objects.requireNonNull(iScopes, "Scopes are required");
        SentryAndroidOptions sentryAndroidOptions = (SentryAndroidOptions) Objects.requireNonNull(sentryOptions instanceof SentryAndroidOptions ? (SentryAndroidOptions) sentryOptions : null, "SentryAndroidOptions is required");
        this.options = sentryAndroidOptions;
        this.scopes = iScopes;
        sentryAndroidOptions.getLogger().log(SentryLevel.DEBUG, "SystemEventsBreadcrumbsIntegration enabled: %s", Boolean.valueOf(this.options.isEnableSystemEventBreadcrumbs()));
        if (this.options.isEnableSystemEventBreadcrumbs()) {
            AppState.getInstance().addAppStateListener(this);
            if (ContextUtils.isForegroundImportance()) {
                registerReceiver(this.scopes, this.options);
            }
        }
    }

    private void registerReceiver(final IScopes iScopes, final SentryAndroidOptions sentryAndroidOptions) {
        if (sentryAndroidOptions.isEnableSystemEventBreadcrumbs() && !this.isClosed && !this.isStopped && this.receiver == null) {
            try {
                sentryAndroidOptions.getExecutorService().submit(new Runnable() { // from class: io.sentry.android.core.SystemEventsBreadcrumbsIntegration$$ExternalSyntheticLambda1
                    @Override // java.lang.Runnable
                    public final void run() {
                        SystemEventsBreadcrumbsIntegration.this.m1794xce8519cc(iScopes, sentryAndroidOptions);
                    }
                });
            } catch (Throwable unused) {
                sentryAndroidOptions.getLogger().log(SentryLevel.WARNING, "Failed to start SystemEventsBreadcrumbsIntegration on executor thread.", new Object[0]);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:39:0x009b, code lost:
    
        r0.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x009e, code lost:
    
        return;
     */
    /* renamed from: lambda$registerReceiver$0$io-sentry-android-core-SystemEventsBreadcrumbsIntegration, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    /* synthetic */ void m1794xce8519cc(io.sentry.IScopes r7, io.sentry.android.core.SentryAndroidOptions r8) {
        /*
            r6 = this;
            io.sentry.util.AutoClosableReentrantLock r0 = r6.receiverLock
            io.sentry.ISentryLifecycleToken r0 = r0.acquire()
            boolean r1 = r6.isClosed     // Catch: java.lang.Throwable -> L9f
            if (r1 != 0) goto L99
            boolean r1 = r6.isStopped     // Catch: java.lang.Throwable -> L9f
            if (r1 != 0) goto L99
            io.sentry.android.core.SystemEventsBreadcrumbsIntegration$SystemEventsBroadcastReceiver r1 = r6.receiver     // Catch: java.lang.Throwable -> L9f
            if (r1 == 0) goto L14
            goto L99
        L14:
            io.sentry.android.core.SystemEventsBreadcrumbsIntegration$SystemEventsBroadcastReceiver r1 = new io.sentry.android.core.SystemEventsBreadcrumbsIntegration$SystemEventsBroadcastReceiver     // Catch: java.lang.Throwable -> L9f
            r1.<init>(r7, r8)     // Catch: java.lang.Throwable -> L9f
            r6.receiver = r1     // Catch: java.lang.Throwable -> L9f
            android.content.IntentFilter r7 = r6.filter     // Catch: java.lang.Throwable -> L9f
            r1 = 0
            if (r7 != 0) goto L37
            android.content.IntentFilter r7 = new android.content.IntentFilter     // Catch: java.lang.Throwable -> L9f
            r7.<init>()     // Catch: java.lang.Throwable -> L9f
            r6.filter = r7     // Catch: java.lang.Throwable -> L9f
            java.lang.String[] r7 = r6.actions     // Catch: java.lang.Throwable -> L9f
            int r2 = r7.length     // Catch: java.lang.Throwable -> L9f
            r3 = r1
        L2b:
            if (r3 >= r2) goto L37
            r4 = r7[r3]     // Catch: java.lang.Throwable -> L9f
            android.content.IntentFilter r5 = r6.filter     // Catch: java.lang.Throwable -> L9f
            r5.addAction(r4)     // Catch: java.lang.Throwable -> L9f
            int r3 = r3 + 1
            goto L2b
        L37:
            android.os.Handler r7 = r6.customHandler     // Catch: java.lang.Throwable -> L9f
            if (r7 != 0) goto L4f
            android.os.HandlerThread r7 = r6.handlerThread     // Catch: java.lang.Throwable -> L9f
            if (r7 != 0) goto L4f
            android.os.HandlerThread r7 = new android.os.HandlerThread     // Catch: java.lang.Throwable -> L9f
            java.lang.String r2 = "SystemEventsReceiver"
            r3 = 10
            r7.<init>(r2, r3)     // Catch: java.lang.Throwable -> L9f
            r6.handlerThread = r7     // Catch: java.lang.Throwable -> L9f
            android.os.HandlerThread r7 = r6.handlerThread     // Catch: java.lang.Throwable -> L9f
            r7.start()     // Catch: java.lang.Throwable -> L9f
        L4f:
            android.os.Handler r7 = r6.customHandler     // Catch: java.lang.Throwable -> L84
            if (r7 == 0) goto L54
            goto L5f
        L54:
            android.os.Handler r7 = new android.os.Handler     // Catch: java.lang.Throwable -> L84
            android.os.HandlerThread r2 = r6.handlerThread     // Catch: java.lang.Throwable -> L84
            android.os.Looper r2 = r2.getLooper()     // Catch: java.lang.Throwable -> L84
            r7.<init>(r2)     // Catch: java.lang.Throwable -> L84
        L5f:
            android.content.Context r2 = r6.context     // Catch: java.lang.Throwable -> L84
            io.sentry.android.core.SystemEventsBreadcrumbsIntegration$SystemEventsBroadcastReceiver r3 = r6.receiver     // Catch: java.lang.Throwable -> L84
            android.content.IntentFilter r4 = r6.filter     // Catch: java.lang.Throwable -> L84
            io.sentry.android.core.ContextUtils.registerReceiver(r2, r8, r3, r4, r7)     // Catch: java.lang.Throwable -> L84
            java.util.concurrent.atomic.AtomicBoolean r7 = r6.isReceiverRegistered     // Catch: java.lang.Throwable -> L84
            r2 = 1
            boolean r7 = r7.getAndSet(r2)     // Catch: java.lang.Throwable -> L84
            if (r7 != 0) goto L93
            io.sentry.ILogger r7 = r8.getLogger()     // Catch: java.lang.Throwable -> L84
            io.sentry.SentryLevel r2 = io.sentry.SentryLevel.DEBUG     // Catch: java.lang.Throwable -> L84
            java.lang.String r3 = "SystemEventsBreadcrumbsIntegration installed."
            java.lang.Object[] r4 = new java.lang.Object[r1]     // Catch: java.lang.Throwable -> L84
            r7.log(r2, r3, r4)     // Catch: java.lang.Throwable -> L84
            java.lang.String r7 = "SystemEventsBreadcrumbs"
            io.sentry.util.IntegrationUtils.addIntegrationToSdkVersion(r7)     // Catch: java.lang.Throwable -> L84
            goto L93
        L84:
            r7 = move-exception
            r8.setEnableSystemEventBreadcrumbs(r1)     // Catch: java.lang.Throwable -> L9f
            io.sentry.ILogger r8 = r8.getLogger()     // Catch: java.lang.Throwable -> L9f
            io.sentry.SentryLevel r1 = io.sentry.SentryLevel.ERROR     // Catch: java.lang.Throwable -> L9f
            java.lang.String r2 = "Failed to initialize SystemEventsBreadcrumbsIntegration."
            r8.log(r1, r2, r7)     // Catch: java.lang.Throwable -> L9f
        L93:
            if (r0 == 0) goto L9e
            r0.close()
            goto L9e
        L99:
            if (r0 == 0) goto L9e
            r0.close()
        L9e:
            return
        L9f:
            r7 = move-exception
            if (r0 == 0) goto Laa
            r0.close()     // Catch: java.lang.Throwable -> La6
            goto Laa
        La6:
            r8 = move-exception
            r7.addSuppressed(r8)
        Laa:
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: io.sentry.android.core.SystemEventsBreadcrumbsIntegration.m1794xce8519cc(io.sentry.IScopes, io.sentry.android.core.SentryAndroidOptions):void");
    }

    private void scheduleUnregisterReceiver() {
        SentryAndroidOptions sentryAndroidOptions = this.options;
        if (sentryAndroidOptions == null) {
            return;
        }
        try {
            sentryAndroidOptions.getExecutorService().submit(new Runnable() { // from class: io.sentry.android.core.SystemEventsBreadcrumbsIntegration$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    SystemEventsBreadcrumbsIntegration.this.m1795x776299dd();
                }
            });
        } catch (RejectedExecutionException unused) {
            unregisterReceiver(this.options);
        }
    }

    /* renamed from: lambda$scheduleUnregisterReceiver$1$io-sentry-android-core-SystemEventsBreadcrumbsIntegration, reason: not valid java name */
    /* synthetic */ void m1795x776299dd() {
        unregisterReceiver(this.options);
    }

    private void unregisterReceiver(SentryAndroidOptions sentryAndroidOptions) {
        ISentryLifecycleToken acquire = this.receiverLock.acquire();
        try {
            this.isStopped = true;
            SystemEventsBroadcastReceiver systemEventsBroadcastReceiver = this.receiver;
            this.receiver = null;
            if (acquire != null) {
                acquire.close();
            }
            if (systemEventsBroadcastReceiver != null) {
                try {
                    this.context.unregisterReceiver(systemEventsBroadcastReceiver);
                } catch (Throwable th) {
                    sentryAndroidOptions.getLogger().log(SentryLevel.ERROR, th, "Failed to unregister SystemEventsBroadcastReceiver", new Object[0]);
                }
            }
        } catch (Throwable th2) {
            if (acquire != null) {
                try {
                    acquire.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
            }
            throw th2;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        ISentryLifecycleToken acquire = this.receiverLock.acquire();
        try {
            this.isClosed = true;
            this.filter = null;
            if (this.handlerThread != null) {
                this.handlerThread.quit();
            }
            this.handlerThread = null;
            if (acquire != null) {
                acquire.close();
            }
            AppState.getInstance().removeAppStateListener(this);
            scheduleUnregisterReceiver();
            SentryAndroidOptions sentryAndroidOptions = this.options;
            if (sentryAndroidOptions != null) {
                sentryAndroidOptions.getLogger().log(SentryLevel.DEBUG, "SystemEventsBreadcrumbsIntegration removed.", new Object[0]);
            }
        } catch (Throwable th) {
            if (acquire != null) {
                try {
                    acquire.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    public static List<String> getDefaultActions() {
        return Arrays.asList(getDefaultActionsInternal());
    }

    private static String[] getDefaultActionsInternal() {
        return new String[]{"android.intent.action.ACTION_SHUTDOWN", "android.intent.action.AIRPLANE_MODE", "android.intent.action.BATTERY_CHANGED", "android.intent.action.CAMERA_BUTTON", "android.intent.action.CONFIGURATION_CHANGED", "android.intent.action.DATE_CHANGED", "android.intent.action.DEVICE_STORAGE_LOW", "android.intent.action.DEVICE_STORAGE_OK", "android.intent.action.DOCK_EVENT", "android.intent.action.DREAMING_STARTED", "android.intent.action.DREAMING_STOPPED", "android.intent.action.INPUT_METHOD_CHANGED", "android.intent.action.LOCALE_CHANGED", "android.intent.action.SCREEN_OFF", "android.intent.action.SCREEN_ON", "android.intent.action.TIMEZONE_CHANGED", "android.intent.action.TIME_SET", "android.os.action.DEVICE_IDLE_MODE_CHANGED", "android.os.action.POWER_SAVE_MODE_CHANGED"};
    }

    @Override // io.sentry.android.core.AppState.AppStateListener
    public void onForeground() {
        if (this.scopes == null || this.options == null) {
            return;
        }
        this.isStopped = false;
        registerReceiver(this.scopes, this.options);
    }

    @Override // io.sentry.android.core.AppState.AppStateListener
    public void onBackground() {
        scheduleUnregisterReceiver();
    }

    final class SystemEventsBroadcastReceiver extends BroadcastReceiver {
        private static final long DEBOUNCE_WAIT_TIME_MS = 60000;
        private final Debouncer batteryChangedDebouncer = new Debouncer(AndroidCurrentDateProvider.getInstance(), 60000, 0);
        private final char[] buf = new char[64];
        private final SentryAndroidOptions options;
        private final IScopes scopes;

        SystemEventsBroadcastReceiver(IScopes iScopes, SentryAndroidOptions sentryAndroidOptions) {
            this.scopes = iScopes;
            this.options = sentryAndroidOptions;
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            BatteryState batteryState;
            String action = intent.getAction();
            if (!"android.intent.action.BATTERY_CHANGED".equals(action)) {
                batteryState = null;
            } else {
                if (this.batteryChangedDebouncer.checkForDebounce()) {
                    return;
                }
                Float batteryLevel = DeviceInfoUtil.getBatteryLevel(intent, this.options);
                BatteryState batteryState2 = new BatteryState(batteryLevel != null ? Integer.valueOf(batteryLevel.intValue()) : null, DeviceInfoUtil.isCharging(intent, this.options));
                if (batteryState2.equals(SystemEventsBreadcrumbsIntegration.this.previousBatteryState)) {
                    return;
                }
                SystemEventsBreadcrumbsIntegration.this.previousBatteryState = batteryState2;
                batteryState = batteryState2;
            }
            Breadcrumb createBreadcrumb = createBreadcrumb(System.currentTimeMillis(), intent, action, batteryState);
            Hint hint = new Hint();
            hint.set(TypeCheckHint.ANDROID_INTENT, intent);
            this.scopes.addBreadcrumb(createBreadcrumb, hint);
        }

        String getStringAfterDotFast(String str) {
            if (str == null) {
                return null;
            }
            int length = str.length();
            int length2 = this.buf.length;
            for (int i = length - 1; i >= 0; i--) {
                char charAt = str.charAt(i);
                if (charAt == '.') {
                    char[] cArr = this.buf;
                    return new String(cArr, length2, cArr.length - length2);
                }
                if (length2 == 0) {
                    return StringUtils.getStringAfterDot(str);
                }
                length2--;
                this.buf[length2] = charAt;
            }
            return str;
        }

        private Breadcrumb createBreadcrumb(long j, Intent intent, String str, BatteryState batteryState) {
            Bundle extras;
            Breadcrumb breadcrumb = new Breadcrumb(j);
            breadcrumb.setType("system");
            breadcrumb.setCategory("device.event");
            String stringAfterDotFast = getStringAfterDotFast(str);
            if (stringAfterDotFast != null) {
                breadcrumb.setData("action", stringAfterDotFast);
            }
            if (batteryState == null) {
                if (this.options.isEnableSystemEventBreadcrumbsExtras() && (extras = intent.getExtras()) != null && !extras.isEmpty()) {
                    HashMap hashMap = new HashMap(extras.size());
                    for (String str2 : extras.keySet()) {
                        try {
                            Object obj = extras.get(str2);
                            if (obj != null) {
                                hashMap.put(str2, obj.toString());
                            }
                        } catch (Throwable th) {
                            this.options.getLogger().log(SentryLevel.ERROR, th, "%s key of the %s action threw an error.", str2, str);
                        }
                    }
                    breadcrumb.setData("extras", hashMap);
                }
            } else {
                if (batteryState.level != null) {
                    breadcrumb.setData("level", batteryState.level);
                }
                if (batteryState.charging != null) {
                    breadcrumb.setData(Device.JsonKeys.CHARGING, batteryState.charging);
                }
            }
            breadcrumb.setLevel(SentryLevel.INFO);
            return breadcrumb;
        }
    }

    static final class BatteryState {
        private final Boolean charging;
        private final Integer level;

        BatteryState(Integer num, Boolean bool) {
            this.level = num;
            this.charging = bool;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof BatteryState)) {
                return false;
            }
            BatteryState batteryState = (BatteryState) obj;
            return Objects.equals(this.level, batteryState.level) && Objects.equals(this.charging, batteryState.charging);
        }

        public int hashCode() {
            return Objects.hash(this.level, this.charging);
        }
    }
}
