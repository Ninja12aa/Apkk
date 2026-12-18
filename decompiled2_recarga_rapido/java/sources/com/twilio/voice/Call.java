package com.twilio.voice;

import android.content.Context;
import android.content.IntentFilter;
import android.os.Handler;
import android.util.Pair;
import com.twilio.voice.Call;
import com.twilio.voice.Constants;
import com.twilio.voice.ThreadUtils;
import com.twilio.voice.Voice;
import java.lang.reflect.Field;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.ConcurrentLinkedQueue;
import tvo.webrtc.voiceengine.WebRtcAudioManager;

/* loaded from: classes3.dex */
public class Call extends InternalCall {
    private static final Field blacklistDeviceForOpenSLESUsageField;
    private static final Field blacklistDeviceForOpenSLESUsageIsOverriddenField;
    private static final Logger logger;
    private final CallInvite callInvite;
    private CallMessageListener callMessageListener;
    private CallMessageListenerProxy callMessageListenerProxy;
    private Set<CallQualityWarning> currentCallQualityWarning;
    EventListener eventListenerProxy;
    private Listener listener;
    private MediaFactory mediaFactory;
    private long nativeCallDelegate;
    private Queue<Pair<Handler, StatsListener>> statsListenersQueue;
    private final ThreadUtils.ThreadChecker threadChecker;
    private List<LocalAudioTrack> localAudioTracks = Collections.emptyList();
    private ConnectivityReceiver connectivityReceiver = null;
    private final Listener callListenerProxy = new AnonymousClass1();
    private final StatsListener statsListenerProxy = new StatsListener() { // from class: com.twilio.voice.Call$$ExternalSyntheticLambda1
        @Override // com.twilio.voice.StatsListener
        public final void onStats(List list) {
            Call.this.m681lambda$new$1$comtwiliovoiceCall(list);
        }
    };

    /* loaded from: classes3.dex */
    public interface CallMessageListener {
        void onMessageFailure(String str, String str2, VoiceException voiceException);

        void onMessageReceived(String str, CallMessage callMessage);

        void onMessageSent(String str, String str2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes3.dex */
    public interface EventListener {
        void onEvent(Map<String, Pair<String, Class>> map);

        void onMetric(Map<String, Pair<String, Class>> map);
    }

    /* loaded from: classes3.dex */
    public interface Listener {

        /* renamed from: com.twilio.voice.Call$Listener$-CC, reason: invalid class name */
        /* loaded from: classes3.dex */
        public final /* synthetic */ class CC {
            public static void $default$onCallQualityWarningsChanged(Listener _this, Call call, Set set, Set set2) {
            }
        }

        void onCallQualityWarningsChanged(Call call, Set<CallQualityWarning> set, Set<CallQualityWarning> set2);

        void onConnectFailure(Call call, CallException callException);

        void onConnected(Call call);

        void onDisconnected(Call call, CallException callException);

        void onReconnected(Call call);

        void onReconnecting(Call call, CallException callException);

        void onRinging(Call call);
    }

    /* loaded from: classes3.dex */
    public enum State {
        CONNECTING,
        RINGING,
        CONNECTED,
        RECONNECTING,
        DISCONNECTED
    }

    private native long nativeAccept(AcceptOptions acceptOptions, Listener listener, StatsListener statsListener, EventListener eventListener, CallMessageListener callMessageListener, Handler handler, long j);

    private native long nativeConnect(ConnectOptions connectOptions, Listener listener, StatsListener statsListener, EventListener eventListener, CallMessageListener callMessageListener, long j, Handler handler);

    private native void nativeDisconnect(long j);

    /* JADX INFO: Access modifiers changed from: private */
    public native String nativeGetSid(long j);

    private native void nativeGetStats(long j);

    private native void nativeHold(long j, boolean z);

    private native void nativeMute(long j, boolean z);

    private native void nativeNetworkChange(long j, Voice.NetworkChangeEvent networkChangeEvent);

    private native long nativeReject(AcceptOptions acceptOptions, Listener listener, EventListener eventListener, CallMessageListener callMessageListener, Handler handler, long j);

    private native void nativeRelease(long j);

    private native void nativeReleaseCall(long j);

    private native String nativeSendCallMessage(long j, CallMessage callMessage);

    private native void nativeSendDigits(long j, String str);

    @Override // com.twilio.voice.InternalCall, com.twilio.voice.EventPublisher.EventPublisherListener
    public /* bridge */ /* synthetic */ void onError(VoiceException voiceException) {
        super.onError(voiceException);
    }

    static {
        try {
            Field declaredField = WebRtcAudioManager.class.getDeclaredField("blacklistDeviceForOpenSLESUsage");
            blacklistDeviceForOpenSLESUsageField = declaredField;
            Field declaredField2 = WebRtcAudioManager.class.getDeclaredField("blacklistDeviceForOpenSLESUsageIsOverridden");
            blacklistDeviceForOpenSLESUsageIsOverriddenField = declaredField2;
            declaredField.setAccessible(true);
            declaredField2.setAccessible(true);
            logger = Logger.getLogger(Call.class);
        } catch (NoSuchFieldException e) {
            throw new RuntimeException(e.getMessage());
        }
    }

    /* loaded from: classes3.dex */
    public enum Score {
        NOT_REPORTED(0),
        ONE(1),
        TWO(2),
        THREE(3),
        FOUR(4),
        FIVE(5);

        private final int score;

        Score(int i) {
            this.score = i;
        }

        public int getValue() {
            return this.score;
        }
    }

    /* loaded from: classes3.dex */
    public enum Issue {
        NOT_REPORTED("not-reported"),
        DROPPED_CALL("dropped-call"),
        AUDIO_LATENCY("audio-latency"),
        ONE_WAY_AUDIO("one-way-audio"),
        CHOPPY_AUDIO("choppy-audio"),
        NOISY_CALL("noisy-call"),
        ECHO("echo");

        private final String issueName;

        Issue(String str) {
            this.issueName = str;
        }

        @Override // java.lang.Enum
        public String toString() {
            return this.issueName;
        }
    }

    /* loaded from: classes3.dex */
    public enum CallQualityWarning {
        WARN_HIGH_RTT("high-rtt"),
        WARN_HIGH_JITTER("high-jitter"),
        WARN_HIGH_PACKET_LOSS("high-packet-loss"),
        WARN_LOW_MOS("low-mos"),
        WARN_CONSTANT_AUDIO_IN_LEVEL("constant-audio-input-level"),
        WARN_CONSTANT_AUDIO_OUTPUT_LEVEL("constant-audio-output-level");

        private final String warningName;

        CallQualityWarning(String str) {
            this.warningName = str;
        }

        @Override // java.lang.Enum
        public String toString() {
            return this.warningName;
        }

        public static CallQualityWarning fromString(String str) {
            CallQualityWarning callQualityWarning = WARN_HIGH_RTT;
            if (str.equals(callQualityWarning.warningName)) {
                return callQualityWarning;
            }
            CallQualityWarning callQualityWarning2 = WARN_HIGH_JITTER;
            if (str.equals(callQualityWarning2.warningName)) {
                return callQualityWarning2;
            }
            CallQualityWarning callQualityWarning3 = WARN_HIGH_PACKET_LOSS;
            if (str.equals(callQualityWarning3.warningName)) {
                return callQualityWarning3;
            }
            CallQualityWarning callQualityWarning4 = WARN_LOW_MOS;
            if (str.equals(callQualityWarning4.warningName)) {
                return callQualityWarning4;
            }
            CallQualityWarning callQualityWarning5 = WARN_CONSTANT_AUDIO_IN_LEVEL;
            if (str.equals(callQualityWarning5.warningName)) {
                return callQualityWarning5;
            }
            CallQualityWarning callQualityWarning6 = WARN_CONSTANT_AUDIO_OUTPUT_LEVEL;
            if (str.equals(callQualityWarning6.warningName)) {
                return callQualityWarning6;
            }
            throw new RuntimeException("Unsupported warning name string -> " + str);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.twilio.voice.Call$1, reason: invalid class name */
    /* loaded from: classes3.dex */
    public class AnonymousClass1 implements Listener {
        AnonymousClass1() {
        }

        @Override // com.twilio.voice.Call.Listener
        public void onRinging(final Call call) {
            Call.this.handler.post(new Runnable() { // from class: com.twilio.voice.Call$1$$ExternalSyntheticLambda2
                @Override // java.lang.Runnable
                public final void run() {
                    Call.AnonymousClass1.this.m688lambda$onRinging$0$comtwiliovoiceCall$1(call);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: lambda$onRinging$0$com-twilio-voice-Call$1, reason: not valid java name */
        public /* synthetic */ void m688lambda$onRinging$0$comtwiliovoiceCall$1(Call call) {
            Call.this.threadChecker.checkIsOnValidThread();
            Call.logger.d("Call::callListenerProxy::onRinging(): {" + Call.this + "}");
            Call.this.state = State.RINGING;
            Call call2 = Call.this;
            call.sid = call2.nativeGetSid(call2.nativeCallDelegate);
            Call.this.listener.onRinging(call);
        }

        @Override // com.twilio.voice.Call.Listener
        public void onConnected(final Call call) {
            Call.this.handler.post(new Runnable() { // from class: com.twilio.voice.Call$1$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    Call.AnonymousClass1.this.m684lambda$onConnected$1$comtwiliovoiceCall$1(call);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: lambda$onConnected$1$com-twilio-voice-Call$1, reason: not valid java name */
        public /* synthetic */ void m684lambda$onConnected$1$comtwiliovoiceCall$1(Call call) {
            Call.this.threadChecker.checkIsOnValidThread();
            Call.logger.d("Call::callListenerProxy::onConnected(): {" + Call.this + "}");
            Call.this.state = State.CONNECTED;
            Call call2 = Call.this;
            call.sid = call2.nativeGetSid(call2.nativeCallDelegate);
            Call.this.listener.onConnected(call);
        }

        @Override // com.twilio.voice.Call.Listener
        public void onReconnecting(final Call call, final CallException callException) {
            Call.this.handler.post(new Runnable() { // from class: com.twilio.voice.Call$1$$ExternalSyntheticLambda6
                @Override // java.lang.Runnable
                public final void run() {
                    Call.AnonymousClass1.this.m687lambda$onReconnecting$2$comtwiliovoiceCall$1(call, callException);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: lambda$onReconnecting$2$com-twilio-voice-Call$1, reason: not valid java name */
        public /* synthetic */ void m687lambda$onReconnecting$2$comtwiliovoiceCall$1(Call call, CallException callException) {
            Call.this.threadChecker.checkIsOnValidThread();
            Call.logger.d("Call::callListenerProxy::onReconnecting(): {" + Call.this + "}");
            Call.this.state = State.RECONNECTING;
            Call.this.listener.onReconnecting(call, callException);
        }

        @Override // com.twilio.voice.Call.Listener
        public void onReconnected(final Call call) {
            Call.this.handler.post(new Runnable() { // from class: com.twilio.voice.Call$1$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    Call.AnonymousClass1.this.m686lambda$onReconnected$3$comtwiliovoiceCall$1(call);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: lambda$onReconnected$3$com-twilio-voice-Call$1, reason: not valid java name */
        public /* synthetic */ void m686lambda$onReconnected$3$comtwiliovoiceCall$1(Call call) {
            Call.this.threadChecker.checkIsOnValidThread();
            Call.logger.d("Call::callListenerProxy::onConnectFailure(): {" + Call.this + "}");
            Call.this.state = State.CONNECTED;
            Call.this.listener.onReconnected(call);
        }

        @Override // com.twilio.voice.Call.Listener
        public void onConnectFailure(final Call call, final CallException callException) {
            Call.this.handler.post(new Runnable() { // from class: com.twilio.voice.Call$1$$ExternalSyntheticLambda3
                @Override // java.lang.Runnable
                public final void run() {
                    Call.AnonymousClass1.this.m683lambda$onConnectFailure$4$comtwiliovoiceCall$1(call, callException);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: lambda$onConnectFailure$4$com-twilio-voice-Call$1, reason: not valid java name */
        public /* synthetic */ void m683lambda$onConnectFailure$4$comtwiliovoiceCall$1(Call call, CallException callException) {
            Call.logger.d("Call::callListenerProxy::onConnectFailure(): {" + Call.this + "}");
            Call.this.threadChecker.checkIsOnValidThread();
            Call.this.releaseCall();
            Call call2 = Call.this;
            call2.unregisterConnectivityBroadcastReceiver(call2.context);
            Voice.calls.remove(Call.this);
            Voice.rejects.remove(Call.this);
            Call.this.state = State.DISCONNECTED;
            Call.this.release();
            Call.this.listener.onConnectFailure(call, callException);
        }

        @Override // com.twilio.voice.Call.Listener
        public void onDisconnected(final Call call, final CallException callException) {
            Call.this.handler.post(new Runnable() { // from class: com.twilio.voice.Call$1$$ExternalSyntheticLambda4
                @Override // java.lang.Runnable
                public final void run() {
                    Call.AnonymousClass1.this.m685lambda$onDisconnected$5$comtwiliovoiceCall$1(call, callException);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: lambda$onDisconnected$5$com-twilio-voice-Call$1, reason: not valid java name */
        public /* synthetic */ void m685lambda$onDisconnected$5$comtwiliovoiceCall$1(Call call, CallException callException) {
            Call.logger.d("Call::callListenerProxy::onDisconnected(): {" + Call.this + "}");
            Call.this.threadChecker.checkIsOnValidThread();
            Call.this.releaseCall();
            Call call2 = Call.this;
            call2.unregisterConnectivityBroadcastReceiver(call2.context);
            Voice.calls.remove(Call.this);
            Voice.rejects.remove(Call.this);
            Call.this.state = State.DISCONNECTED;
            Call.this.release();
            Call.this.listener.onDisconnected(call, callException);
        }

        @Override // com.twilio.voice.Call.Listener
        public void onCallQualityWarningsChanged(final Call call, final Set<CallQualityWarning> set, final Set<CallQualityWarning> set2) {
            Call.this.handler.post(new Runnable() { // from class: com.twilio.voice.Call$1$$ExternalSyntheticLambda5
                @Override // java.lang.Runnable
                public final void run() {
                    Call.AnonymousClass1.this.m682lambda$onCallQualityWarningsChanged$6$comtwiliovoiceCall$1(set, call, set2);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: lambda$onCallQualityWarningsChanged$6$com-twilio-voice-Call$1, reason: not valid java name */
        public /* synthetic */ void m682lambda$onCallQualityWarningsChanged$6$comtwiliovoiceCall$1(Set set, Call call, Set set2) {
            Call.this.threadChecker.checkIsOnValidThread();
            Call.logger.d("Call::callListenerProxy::onCallQualityWarningsChanged(): {" + Call.this + "}");
            Call.this.currentCallQualityWarning = set;
            Call.this.listener.onCallQualityWarningsChanged(call, set, set2);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: lambda$new$1$com-twilio-voice-Call, reason: not valid java name */
    public /* synthetic */ void m681lambda$new$1$comtwiliovoiceCall(final List list) {
        final Pair<Handler, StatsListener> poll = this.statsListenersQueue.poll();
        if (poll != null) {
            ((Handler) poll.first).post(new Runnable() { // from class: com.twilio.voice.Call$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    ((StatsListener) poll.second).onStats(list);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Call(Context context, CallInvite callInvite, Listener listener) {
        Preconditions.checkApplicationContext(context, "must create Call with application context");
        this.context = context;
        this.listener = listener;
        this.from = callInvite.getFrom();
        this.to = callInvite.getTo();
        this.sid = callInvite.getCallSid();
        this.bridgeToken = callInvite.getBridgeToken();
        this.callInvite = callInvite;
        this.disconnectCalled = false;
        this.direction = Constants.Direction.INCOMING;
        this.handler = Utils.createHandler();
        this.threadChecker = new ThreadUtils.ThreadChecker(this.handler.getLooper().getThread());
        this.state = State.CONNECTING;
        this.publisher = new EventPublisher(context, Constants.getClientSdkProductName(), this.bridgeToken);
        this.publisher.addListener(this);
        this.statsListenersQueue = new ConcurrentLinkedQueue();
        configureOpenSLES();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Call(Context context, String str, Listener listener) {
        Preconditions.checkApplicationContext(context, "must create Call with application context");
        this.context = context;
        this.listener = listener;
        this.callInvite = null;
        this.state = State.CONNECTING;
        this.direction = Constants.Direction.OUTGOING;
        this.handler = Utils.createHandler();
        this.threadChecker = new ThreadUtils.ThreadChecker(this.handler.getLooper().getThread());
        this.publisher = new EventPublisher(context, Constants.getClientSdkProductName(), str);
        this.publisher.addListener(this);
        this.statsListenersQueue = new ConcurrentLinkedQueue();
        configureOpenSLES();
    }

    public String getFrom() {
        return this.from;
    }

    public String getTo() {
        return this.to;
    }

    @Override // com.twilio.voice.InternalCall
    public String getSid() {
        return this.sid;
    }

    @Override // com.twilio.voice.InternalCall
    public State getState() {
        return this.state;
    }

    public synchronized void getStats(StatsListener statsListener) {
        this.threadChecker.checkIsOnValidThread();
        Preconditions.checkNotNull(statsListener, "statsListener must not be null");
        if (this.state == State.DISCONNECTED) {
            return;
        }
        this.statsListenersQueue.offer(new Pair<>(Utils.createHandler(), statsListener));
        nativeGetStats(this.nativeCallDelegate);
    }

    public Set<CallQualityWarning> getCallQualityWarnings() {
        return this.currentCallQualityWarning;
    }

    public void postFeedback(Score score, Issue issue) {
        Preconditions.checkNotNull(score, "score must not be null");
        Preconditions.checkNotNull(issue, "issue must not be null");
        publishFeedbackEvent(score, issue);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void connect(ConnectOptions connectOptions) {
        logger.d("Call::connect(): {" + this + "}");
        this.threadChecker.checkIsOnValidThread();
        registerConnectivityBroadcastReceiver(this.context);
        Voice.calls.add(this);
        publishLoggerEventToInsights();
        ConnectOptions.checkAudioTracksReleased(connectOptions.getAudioTracks());
        this.localAudioTracks = connectOptions.getAudioTracks();
        this.callMessageListener = connectOptions.getCallMessageListener();
        this.callMessageListenerProxy = new CallMessageListenerProxy(this.publisher, this.callMessageListener);
        this.eventListenerProxy = new EventListenerProxy(this.tempCallSid, false, connectOptions.getEventListener(), this.handler, this.publisher);
        synchronized (this.callListenerProxy) {
            Voice.loadLibrary(this.context);
            MediaFactory instance = MediaFactory.instance(this, this.context);
            this.mediaFactory = instance;
            this.nativeCallDelegate = nativeConnect(connectOptions, this.callListenerProxy, this.statsListenerProxy, this.eventListenerProxy, this.callMessageListenerProxy, instance.getNativeMediaFactoryHandle(), this.handler);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void accept(AcceptOptions acceptOptions, long j) {
        logger.d("Call::accept(): {" + this + "}");
        this.threadChecker.checkIsOnValidThread();
        registerConnectivityBroadcastReceiver(this.context);
        Voice.calls.add(this);
        publishLoggerEventToInsights();
        AcceptOptions.checkAudioTracksReleased(acceptOptions.getAudioTracks());
        this.localAudioTracks = acceptOptions.getAudioTracks();
        this.callMessageListener = acceptOptions.getCallMessageListener();
        this.callMessageListenerProxy = new CallMessageListenerProxy(this.publisher, this.callMessageListener);
        this.eventListenerProxy = new EventListenerProxy((EventListener) null, this.handler, this.publisher, this.callInvite);
        synchronized (this.callListenerProxy) {
            Voice.loadLibrary(this.context);
            this.mediaFactory = MediaFactory.instance(this, this.context);
            this.nativeCallDelegate = nativeAccept(acceptOptions, this.callListenerProxy, this.statsListenerProxy, this.eventListenerProxy, this.callMessageListenerProxy, this.handler, j);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void reject(AcceptOptions acceptOptions, CallInviteProxy callInviteProxy) {
        logger.d("Call::reject(): {" + this + "}");
        this.threadChecker.checkIsOnValidThread();
        registerConnectivityBroadcastReceiver(this.context);
        Voice.rejects.add(this);
        Iterator<LocalAudioTrack> it = acceptOptions.getAudioTracks().iterator();
        while (it.hasNext()) {
            it.next().release();
        }
        this.callMessageListener = acceptOptions.getCallMessageListener();
        this.callMessageListenerProxy = new CallMessageListenerProxy(this.publisher, this.callMessageListener);
        this.eventListenerProxy = new EventListenerProxy((EventListener) null, this.handler, this.publisher, this.callInvite);
        synchronized (this.callListenerProxy) {
            Voice.loadLibrary(this.context);
            this.nativeCallDelegate = nativeReject(acceptOptions, this.callListenerProxy, this.eventListenerProxy, this.callMessageListenerProxy, this.handler, callInviteProxy.nativeCallInviteProxy);
        }
    }

    @Override // com.twilio.voice.InternalCall
    public synchronized void mute(boolean z) {
        this.threadChecker.checkIsOnValidThread();
        if (isValidState()) {
            this.isMuted = z;
            nativeMute(this.nativeCallDelegate, z);
        }
    }

    @Override // com.twilio.voice.InternalCall
    public synchronized void sendDigits(String str) {
        this.threadChecker.checkIsOnValidThread();
        Preconditions.checkNotNull(str, "digits must not be null");
        if (!str.matches("^[0-9\\*\\#w]+$")) {
            throw new IllegalArgumentException("digits string must not be null and should only contains 0-9, *, #, or w characters");
        }
        if (isValidState()) {
            nativeSendDigits(this.nativeCallDelegate, str);
        }
    }

    public synchronized void hold(boolean z) {
        this.threadChecker.checkIsOnValidThread();
        if (isValidState()) {
            this.isOnHold = z;
            nativeHold(this.nativeCallDelegate, z);
        }
    }

    @Override // com.twilio.voice.InternalCall
    public boolean isMuted() {
        return this.isMuted;
    }

    public boolean isOnHold() {
        return this.isOnHold;
    }

    @Override // com.twilio.voice.InternalCall
    public synchronized void disconnect() {
        logger.d("Call::disconnect(): {" + this + "}");
        this.threadChecker.checkIsOnValidThread();
        if (!this.disconnectCalled && isValidState() && this.nativeCallDelegate != 0) {
            this.disconnectCalled = true;
            nativeDisconnect(this.nativeCallDelegate);
        }
    }

    public String sendMessage(CallMessage callMessage) {
        logger.d("Call::sendMessage(): {" + this + "}");
        return nativeSendCallMessage(this.nativeCallDelegate, callMessage);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void networkChange(Voice.NetworkChangeEvent networkChangeEvent) {
        this.threadChecker.checkIsOnValidThread();
        if (isValidState() && isPermittedNetworkChangeEvent(networkChangeEvent)) {
            nativeNetworkChange(this.nativeCallDelegate, networkChangeEvent);
            return;
        }
        logger.d("Ignoring networkChangeEvent: " + networkChangeEvent.name() + " in Call.State: " + this.state);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void publishLoggerEventToInsights() {
        InsightsUtils.publishLoggerEvent(this.publisher, createEventPayloadBuilder().build());
    }

    public synchronized void release() {
        logger.d("Call::release(): {" + this + "}");
        this.threadChecker.checkIsOnValidThread();
        Iterator<LocalAudioTrack> it = this.localAudioTracks.iterator();
        while (it.hasNext()) {
            it.next().release();
        }
        long j = this.nativeCallDelegate;
        if (j != 0) {
            nativeRelease(j);
            this.nativeCallDelegate = 0L;
        }
        MediaFactory mediaFactory = this.mediaFactory;
        if (mediaFactory != null) {
            mediaFactory.release(this);
            this.mediaFactory = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void configureOpenSLES() {
        if (openSLESEnabled()) {
            return;
        }
        WebRtcAudioManager.setBlacklistDeviceForOpenSLESUsage(true);
    }

    static boolean openSLESEnabled() {
        try {
            if (!((Boolean) blacklistDeviceForOpenSLESUsageField.get(null)).booleanValue()) {
                if (((Boolean) blacklistDeviceForOpenSLESUsageIsOverriddenField.get(null)).booleanValue()) {
                    return true;
                }
            }
            return false;
        } catch (Exception unused) {
            throw new RuntimeException("Failed to determine if OpenSLES is enabled.");
        }
    }

    private void registerConnectivityBroadcastReceiver(Context context) {
        ConnectivityReceiver connectivityReceiver = new ConnectivityReceiver();
        this.connectivityReceiver = connectivityReceiver;
        context.registerReceiver(connectivityReceiver, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
    }

    private boolean isPermittedNetworkChangeEvent(Voice.NetworkChangeEvent networkChangeEvent) {
        return (networkChangeEvent == Voice.NetworkChangeEvent.CONNECTION_CHANGED && (this.state == State.CONNECTING || this.state == State.RINGING)) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void unregisterConnectivityBroadcastReceiver(Context context) {
        context.unregisterReceiver(this.connectivityReceiver);
        this.connectivityReceiver = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void releaseCall() {
        long j = this.nativeCallDelegate;
        if (j != 0) {
            nativeReleaseCall(j);
        }
    }
}
