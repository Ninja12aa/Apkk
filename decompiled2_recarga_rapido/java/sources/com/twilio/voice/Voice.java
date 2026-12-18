package com.twilio.voice;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.util.Pair;
import com.getkeepsafe.relinker.ReLinker;
import com.twilio.voice.Call;
import com.twilio.voice.ConnectOptions;
import com.twilio.voice.Constants;
import com.twilio.voice.PreflightOptions;
import com.twilio.voice.PreflightTest;
import java.util.Collections;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes3.dex */
public abstract class Voice {
    static AudioDevice audioDevice;
    static final Map<String, CallInviteProxy> callInviteProxyMap;
    static Pair<String, String> callSidBridgeTokenPair;
    static final Set<Call> calls;
    private static final LogLevel defaultLogLevel;
    static String edge;
    static boolean enableInsights;
    static boolean isLibraryLoaded;
    static LogLevel level;
    static LoggerInterface logger;
    static Constants.LoggerType loggerType;
    private static long nativeLoggerHandle;
    static String region;
    static final Set<Call> rejects;
    static AtomicInteger networkChangedCount = new AtomicInteger(0);
    static Map<LogModule, LogLevel> moduleLogLevel = new EnumMap(LogModule.class);

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes3.dex */
    public enum NetworkChangeEvent {
        CONNECTION_LOST,
        CONNECTION_CHANGED
    }

    private static native void nativeEnableInsights(boolean z);

    /* JADX INFO: Access modifiers changed from: private */
    public static native boolean nativeHandleMessage(String[] strArr, String[] strArr2, CallInvite callInvite, CancelledCallInvite cancelledCallInvite, Call.CallMessageListener callMessageListener, CallInviteProxy callInviteProxy, long j);

    private static native void nativeReleaseLogger(long j);

    private static native void nativeSetEdge(String str);

    private static native long nativeSetLogger(LoggerInterface loggerInterface);

    private static native void nativeSetModuleLevel(int i, int i2);

    private static native void nativeSetRegion(String str);

    static {
        LogLevel logLevel = LogLevel.ERROR;
        defaultLogLevel = logLevel;
        level = logLevel;
        logger = new DefaultLogger();
        loggerType = Constants.LoggerType.DEFAULT;
        enableInsights = true;
        region = Constants.GLOBAL_LOW_LATENCY_REGION;
        edge = Constants.EDGE_ROAMING;
        isLibraryLoaded = false;
        calls = new HashSet();
        callInviteProxyMap = new HashMap();
        rejects = new HashSet();
    }

    /* loaded from: classes3.dex */
    public enum RegistrationChannel {
        FCM,
        GCM;

        @Override // java.lang.Enum
        public String toString() {
            return name().toLowerCase();
        }
    }

    Voice() {
    }

    public static void register(String str, RegistrationChannel registrationChannel, String str2, RegistrationListener registrationListener) {
        Preconditions.checkNotNull(str, "accessToken must not be null");
        Preconditions.checkNotNull(registrationChannel, "registrationChannel must not be null");
        Preconditions.checkNotNull(str2, "registrationToken must not be null");
        Preconditions.checkNotNull(registrationListener, "listener must not be null");
        new Registrar(str, registrationChannel.toString(), str2).register(registrationListener);
    }

    public static void unregister(String str, RegistrationChannel registrationChannel, String str2, UnregistrationListener unregistrationListener) {
        Preconditions.checkNotNull(str, "accessToken must not be null");
        Preconditions.checkNotNull(registrationChannel, "registrationChannel must not be null");
        Preconditions.checkNotNull(str2, "registrationToken must not be null");
        Preconditions.checkNotNull(unregistrationListener, "listener must not be null");
        new Registrar(str, registrationChannel.toString(), str2).unregister(unregistrationListener);
    }

    public static Call connect(Context context, ConnectOptions connectOptions, Call.Listener listener) {
        Preconditions.checkNotNull(context, "context must not be null");
        Preconditions.checkNotNull(connectOptions, "connectOptions must not be null");
        Preconditions.checkNotNull(listener, "listener must not be null");
        if (!Utils.isAudioPermissionGranted(context)) {
            throw new SecurityException("Requires the RECORD_AUDIO permission");
        }
        ConnectOptions.Builder builder = new ConnectOptions.Builder(connectOptions.getAccessToken());
        builder.params(connectOptions.getParams());
        if (connectOptions.getIceOptions() != null) {
            builder.iceOptions(connectOptions.getIceOptions());
        }
        if (connectOptions.getPreferredAudioCodecs() != null) {
            builder.preferAudioCodecs(connectOptions.getPreferredAudioCodecs());
        }
        builder.enableDscp(connectOptions.enableDscp);
        builder.enableIceGatheringOnAnyAddressPorts(connectOptions.enableIceGatheringOnAnyAddressPorts);
        builder.audioTracks(Collections.singletonList(LocalAudioTrack.create(context, true, connectOptions.getAudioOptions())));
        builder.eventListener(connectOptions.getEventListener());
        builder.callMessageListener(connectOptions.getCallMessageListener());
        builder.audioOptions(connectOptions.getAudioOptions());
        ConnectOptions build = builder.build();
        Call call = new Call(context.getApplicationContext(), build.getAccessToken(), listener);
        call.connect(build);
        return call;
    }

    public static Call connect(Context context, String str, Call.Listener listener) {
        return connect(context, new ConnectOptions.Builder(str).build(), listener);
    }

    public static synchronized boolean handleMessage(Context context, Map<String, String> map, MessageListener messageListener) {
        boolean handleMessage;
        synchronized (Voice.class) {
            handleMessage = handleMessage(context, map, messageListener, null, null);
        }
        return handleMessage;
    }

    public static synchronized boolean handleMessage(Context context, Map<String, String> map, MessageListener messageListener, Call.CallMessageListener callMessageListener) {
        boolean handleMessage;
        synchronized (Voice.class) {
            handleMessage = handleMessage(context, map, messageListener, null, callMessageListener);
        }
        return handleMessage;
    }

    public static boolean handleMessage(Context context, Bundle bundle, MessageListener messageListener) {
        Preconditions.checkNotNull(context, "context must not be null");
        Preconditions.checkNotNull(bundle, "data must not be null");
        Preconditions.checkNotNull(messageListener, "listener must not be null");
        return handleMessage(context, Utils.bundleToMap(bundle), messageListener, (Call.CallMessageListener) null);
    }

    public static boolean handleMessage(Context context, Bundle bundle, MessageListener messageListener, Call.CallMessageListener callMessageListener) {
        Preconditions.checkNotNull(context, "context must not be null");
        Preconditions.checkNotNull(bundle, "data must not be null");
        Preconditions.checkNotNull(messageListener, "listener must not be null");
        return handleMessage(context, Utils.bundleToMap(bundle), messageListener, callMessageListener);
    }

    public static String getVersion() {
        return BuildConfig.VERSION_NAME;
    }

    public static LogLevel getLogLevel() {
        return level;
    }

    public static LogLevel getModuleLogLevel(LogModule logModule) {
        if (moduleLogLevel.containsKey(logModule)) {
            return moduleLogLevel.get(logModule);
        }
        return defaultLogLevel;
    }

    public static synchronized LoggerInterface getLogger() {
        LoggerInterface loggerInterface;
        synchronized (Voice.class) {
            loggerInterface = logger;
        }
        return loggerInterface;
    }

    public static boolean isInsightsEnabled() {
        return enableInsights;
    }

    @Deprecated
    public static String getRegion() {
        return region;
    }

    public static String getEdge() {
        return edge;
    }

    public static AudioDevice getAudioDevice() {
        if (audioDevice == null) {
            audioDevice = new DefaultAudioDevice();
        }
        return audioDevice;
    }

    public static void setLogLevel(LogLevel logLevel) {
        setSDKLogLevel(logLevel);
        if (isLibraryLoaded) {
            nativeSetModuleLevel(LogModule.CORE.ordinal(), logLevel.ordinal());
        }
        level = logLevel;
    }

    public static void setModuleLogLevel(LogModule logModule, LogLevel logLevel) {
        if (logModule == LogModule.PLATFORM) {
            setSDKLogLevel(logLevel);
        }
        if (isLibraryLoaded) {
            nativeSetModuleLevel(logModule.ordinal(), logLevel.ordinal());
        }
        moduleLogLevel.put(logModule, logLevel);
    }

    public static synchronized void setLogger(LoggerInterface loggerInterface) {
        Constants.LoggerType loggerType2;
        synchronized (Voice.class) {
            Preconditions.checkNotNull(loggerInterface, "Logger must not be null");
            if (isLibraryLoaded) {
                long j = nativeLoggerHandle;
                if (j != 0) {
                    nativeReleaseLogger(j);
                    nativeLoggerHandle = 0L;
                }
                nativeLoggerHandle = nativeSetLogger(loggerInterface);
            }
            logger = loggerInterface;
            if (loggerInterface instanceof DefaultLogger) {
                loggerType2 = Constants.LoggerType.DEFAULT;
            } else {
                loggerType2 = Constants.LoggerType.CUSTOM;
            }
            loggerType = loggerType2;
            Iterator<Call> it = calls.iterator();
            while (it.hasNext()) {
                it.next().publishLoggerEventToInsights();
            }
        }
    }

    public static void enableInsights(boolean z) {
        if (isLibraryLoaded) {
            nativeEnableInsights(z);
        }
        enableInsights = z;
    }

    @Deprecated
    public static void setRegion(String str) {
        Preconditions.checkNotNull(str, "region must not be null");
        Preconditions.checkArgument(edge.equals(Constants.EDGE_ROAMING), String.format("Non default edge value %s has already been specified. Please use Voice.edge or Voice.region to specify the Twilio Region that the SDK connects to.", getEdge()));
        if (isLibraryLoaded) {
            nativeSetRegion(str);
        }
        region = str;
    }

    public static void setEdge(String str) {
        Preconditions.checkNotNull(str, "edge must not be null");
        Preconditions.checkArgument(region.equals(Constants.GLOBAL_LOW_LATENCY_REGION), String.format("Non default region value %s has already been specified. Please use Voice.edge or Voice.region to specify the Twilio Region that the SDK connects to.", getRegion()));
        if (isLibraryLoaded) {
            nativeSetEdge(str);
        }
        edge = str;
    }

    public static void setAudioDevice(AudioDevice audioDevice2) throws UnsupportedOperationException {
        Preconditions.checkNotNull(audioDevice2, "audioDevice must not be null");
        if (calls.isEmpty()) {
            audioDevice = audioDevice2;
            return;
        }
        throw new UnsupportedOperationException("Changing the audio device during a call is not allowed");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.twilio.voice.Voice$2, reason: invalid class name */
    /* loaded from: classes3.dex */
    public static /* synthetic */ class AnonymousClass2 {
        static final /* synthetic */ int[] $SwitchMap$com$twilio$voice$LogLevel;

        static {
            int[] iArr = new int[LogLevel.values().length];
            $SwitchMap$com$twilio$voice$LogLevel = iArr;
            try {
                iArr[LogLevel.OFF.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$twilio$voice$LogLevel[LogLevel.ERROR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$twilio$voice$LogLevel[LogLevel.WARNING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$twilio$voice$LogLevel[LogLevel.INFO.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$twilio$voice$LogLevel[LogLevel.DEBUG.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$twilio$voice$LogLevel[LogLevel.TRACE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$twilio$voice$LogLevel[LogLevel.ALL.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    private static void setSDKLogLevel(LogLevel logLevel) {
        switch (AnonymousClass2.$SwitchMap$com$twilio$voice$LogLevel[logLevel.ordinal()]) {
            case 1:
                Logger.setLogLevel(7);
                return;
            case 2:
                Logger.setLogLevel(6);
                return;
            case 3:
                Logger.setLogLevel(5);
                return;
            case 4:
                Logger.setLogLevel(4);
                return;
            case 5:
                Logger.setLogLevel(3);
                return;
            case 6:
                Logger.setLogLevel(2);
                return;
            case 7:
                Logger.setLogLevel(2);
                return;
            default:
                Logger.setLogLevel(7);
                return;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void onNetworkChanged(NetworkChangeEvent networkChangeEvent) {
        networkChangedCount.incrementAndGet();
        Iterator<Call> it = calls.iterator();
        while (it.hasNext()) {
            it.next().networkChange(networkChangeEvent);
        }
        Iterator<CallInviteProxy> it2 = callInviteProxyMap.values().iterator();
        while (it2.hasNext()) {
            it2.next().networkChange(networkChangeEvent);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void loadLibrary(Context context) {
        if (isLibraryLoaded) {
            return;
        }
        ReLinker.loadLibrary(context, BuildConfig.TWILIO_VOICE_ANDROID_LIBRARY);
        isLibraryLoaded = true;
        setLogger(getLogger());
        setLogLevel(level);
        if (!edge.equals(Constants.EDGE_ROAMING)) {
            nativeSetEdge(edge);
        }
        if (!region.equals(Constants.GLOBAL_LOW_LATENCY_REGION)) {
            nativeSetRegion(region);
        }
        enableInsights(enableInsights);
        for (LogModule logModule : moduleLogLevel.keySet()) {
            setModuleLogLevel(logModule, moduleLogLevel.get(logModule));
        }
    }

    static synchronized boolean handleMessage(Context context, Map<String, String> map, MessageListener messageListener, Call.EventListener eventListener, Call.CallMessageListener callMessageListener) {
        boolean isValid;
        synchronized (Voice.class) {
            Preconditions.checkNotNull(context, "context must not be null");
            Preconditions.checkNotNull(map, "data must not be null");
            Preconditions.checkNotNull(messageListener, "messageListener must not be null");
            isValid = CallInvite.isValid(context, map);
            if (isValid || (CancelledCallInvite.isValid(map) && isInsightsEnabled())) {
                callNativeHandleMessage(context, map, messageListener, eventListener, callMessageListener);
            }
        }
        return isValid;
    }

    private static void callNativeHandleMessage(final Context context, final Map<String, String> map, final MessageListener messageListener, final Call.EventListener eventListener, final Call.CallMessageListener callMessageListener) {
        loadLibrary(context);
        final Handler createHandler = Utils.createHandler();
        createHandler.post(new Runnable() { // from class: com.twilio.voice.Voice.1
            @Override // java.lang.Runnable
            public void run() {
                CallInvite create = CallInvite.create(map);
                CancelledCallInvite create2 = CancelledCallInvite.create(map);
                if (create.getBridgeToken() != null) {
                    Voice.callSidBridgeTokenPair = Pair.create(create.getCallSid(), create.getBridgeToken());
                }
                Pair<String[], String[]> mapToArrays = Utils.mapToArrays(map);
                MediaFactory instance = MediaFactory.instance(this, context.getApplicationContext());
                CallInviteProxy callInviteProxy = new CallInviteProxy(context.getApplicationContext(), createHandler, messageListener, eventListener, create);
                Voice.nativeHandleMessage((String[]) mapToArrays.first, (String[]) mapToArrays.second, create, create2, new CallMessageListenerProxy(callInviteProxy.getPublisher(), callMessageListener), callInviteProxy, instance.getNativeMediaFactoryHandle());
                instance.release(this);
            }
        });
    }

    public static PreflightTest runPreflight(Context context, String str, PreflightTest.Listener listener) {
        return runPreflight(context, new PreflightOptions.Builder(str).build(), listener);
    }

    public static PreflightTest runPreflight(Context context, PreflightOptions preflightOptions, PreflightTest.Listener listener) {
        Preconditions.checkNotNull(context, "Context must not be null");
        Preconditions.checkNotNull(preflightOptions, "preflightOptions must not be null");
        Preconditions.checkNotNull(listener, "listener must not be null");
        Call.configureOpenSLES();
        return new PreflightTest(context, preflightOptions, listener);
    }
}
