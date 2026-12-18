package com.twilio.voice;

import android.content.Context;
import android.content.IntentFilter;
import android.os.Handler;
import android.util.Pair;
import com.twilio.voice.Call;
import com.twilio.voice.CallInviteProxy;
import com.twilio.voice.Constants;
import com.twilio.voice.EventPayload;
import com.twilio.voice.EventPublisher;
import com.twilio.voice.ThreadUtils;
import com.twilio.voice.Voice;
import java.util.Map;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes3.dex */
public class CallInviteProxy implements MessageListener {
    private static final Logger logger = Logger.getLogger(CallInviteProxy.class);
    private Call call;
    private CallInvite callInvite;
    String codecParams;
    private final Context context;
    private Call.EventListener eventListener;
    private String gateway;
    private final Handler handler;
    private final MediaFactory mediaFactory;
    private final MessageListener messageListener;
    long nativeCallInviteProxy;
    private EventPublisher publisher;
    private String region;
    String selectedCodec;
    private String tempCallSid;
    private final ThreadUtils.ThreadChecker threadChecker;
    private boolean released = false;
    private ConnectivityReceiver connectivityReceiver = null;
    private String selectedRegion = Voice.region;
    private final Call.EventListener eventListenerProxy = new AnonymousClass1();

    private native void nativeNetworkChange(long j, Voice.NetworkChangeEvent networkChangeEvent);

    private native void nativeRelease(long j);

    private native String nativeSendMessage(long j, CallMessage callMessage);

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.twilio.voice.CallInviteProxy$1, reason: invalid class name */
    /* loaded from: classes3.dex */
    public class AnonymousClass1 implements Call.EventListener {
        AnonymousClass1() {
        }

        @Override // com.twilio.voice.Call.EventListener
        public void onEvent(final Map<String, Pair<String, Class>> map) {
            CallInviteProxy.this.handler.post(new Runnable() { // from class: com.twilio.voice.CallInviteProxy$1$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    CallInviteProxy.AnonymousClass1.this.m697lambda$onEvent$0$comtwiliovoiceCallInviteProxy$1(map);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: lambda$onEvent$0$com-twilio-voice-CallInviteProxy$1, reason: not valid java name */
        public /* synthetic */ void m697lambda$onEvent$0$comtwiliovoiceCallInviteProxy$1(Map map) {
            CallInviteProxy.this.threadChecker.checkIsOnValidThread();
            CallInviteProxy.logger.d("CallInviteProxy::eventListenerProxy::onEvent(...)");
            if (((String) ((Pair) map.get(EventKeys.EVENT_GROUP)).first).equals(EventGroupType.REGISTRATION_EVENT_GROUP) && ((String) ((Pair) map.get("name")).first).equals("unsupported-cancel-message-error")) {
                CallInviteProxy.this.release((String) ((Pair) map.get(EventKeys.CALL_SID_KEY)).first);
            }
            if (CallInviteProxy.this.eventListener != null) {
                CallInviteProxy.this.eventListener.onEvent(map);
            }
            CallInviteProxy.this.publishEvent(map);
        }

        @Override // com.twilio.voice.Call.EventListener
        public void onMetric(final Map<String, Pair<String, Class>> map) {
            CallInviteProxy.this.handler.post(new Runnable() { // from class: com.twilio.voice.CallInviteProxy$1$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    CallInviteProxy.AnonymousClass1.this.m698lambda$onMetric$1$comtwiliovoiceCallInviteProxy$1(map);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: lambda$onMetric$1$com-twilio-voice-CallInviteProxy$1, reason: not valid java name */
        public /* synthetic */ void m698lambda$onMetric$1$comtwiliovoiceCallInviteProxy$1(Map map) {
            CallInviteProxy.this.threadChecker.checkIsOnValidThread();
            CallInviteProxy.logger.d("onMetric");
            if (CallInviteProxy.this.eventListener != null) {
                CallInviteProxy.this.eventListener.onMetric(map);
            }
            if (((String) ((Pair) map.get(EventKeys.EVENT_GROUP)).first).equals(EventGroupType.CALL_QUALITY_STATS_GROUP)) {
                CallInviteProxy.this.call.onSample(InsightsUtils.createRtcSample(map));
            }
        }
    }

    @Override // com.twilio.voice.MessageListener
    public void onCallInvite(final CallInvite callInvite) {
        this.handler.post(new Runnable() { // from class: com.twilio.voice.CallInviteProxy$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                CallInviteProxy.this.m695lambda$onCallInvite$0$comtwiliovoiceCallInviteProxy(callInvite);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: lambda$onCallInvite$0$com-twilio-voice-CallInviteProxy, reason: not valid java name */
    public /* synthetic */ void m695lambda$onCallInvite$0$comtwiliovoiceCallInviteProxy(CallInvite callInvite) {
        this.threadChecker.checkIsOnValidThread();
        this.threadChecker.checkIsOnValidThread();
        logger.d("onCallInvite");
        Voice.callInviteProxyMap.put(callInvite.getCallSid(), this);
        registerConnectivityBroadcastReceiver();
        this.messageListener.onCallInvite(callInvite);
    }

    @Override // com.twilio.voice.MessageListener
    public void onCancelledCallInvite(final CancelledCallInvite cancelledCallInvite, final CallException callException) {
        this.handler.post(new Runnable() { // from class: com.twilio.voice.CallInviteProxy$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                CallInviteProxy.this.m696lambda$onCancelledCallInvite$1$comtwiliovoiceCallInviteProxy(callException, cancelledCallInvite);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: lambda$onCancelledCallInvite$1$com-twilio-voice-CallInviteProxy, reason: not valid java name */
    public /* synthetic */ void m696lambda$onCancelledCallInvite$1$comtwiliovoiceCallInviteProxy(CallException callException, CancelledCallInvite cancelledCallInvite) {
        Object valueOf;
        this.threadChecker.checkIsOnValidThread();
        Logger logger2 = logger;
        StringBuilder sb = new StringBuilder("onCancelledCallInvite: CallException code: ");
        if (callException == null) {
            valueOf = "null";
        } else {
            valueOf = Integer.valueOf(callException.getErrorCode());
        }
        sb.append(valueOf);
        logger2.d(sb.toString());
        boolean z = this.released;
        release(cancelledCallInvite.getCallSid());
        if (z) {
            return;
        }
        this.messageListener.onCancelledCallInvite(cancelledCallInvite, callException);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized void setEventListener(Call.EventListener eventListener) {
        this.threadChecker.checkIsOnValidThread();
        this.eventListener = eventListener;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized void setCall(Call call) {
        this.threadChecker.checkIsOnValidThread();
        this.call = call;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized void setTempCallSid(String str) {
        this.threadChecker.checkIsOnValidThread();
        this.tempCallSid = str;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized EventPublisher getPublisher() {
        this.threadChecker.checkIsOnValidThread();
        return this.publisher;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void networkChange(Voice.NetworkChangeEvent networkChangeEvent) {
        this.threadChecker.checkIsOnValidThread();
        if (!this.released) {
            long j = this.nativeCallInviteProxy;
            if (j != 0) {
                nativeNetworkChange(j, networkChangeEvent);
                return;
            }
        }
        logger.d("Ignoring networkChangeEvent: " + networkChangeEvent.name() + " because CallInviteProxy is either released or is not set.");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized void release(String str) {
        logger.d("CallInviteProxy::release");
        this.threadChecker.checkIsOnValidThread();
        if (!this.released) {
            unregisterConnectivityBroadcastReceiver();
            Voice.callInviteProxyMap.remove(str);
            long j = this.nativeCallInviteProxy;
            if (j != 0) {
                nativeRelease(j);
                this.nativeCallInviteProxy = 0L;
            }
            this.mediaFactory.release(this);
            this.released = true;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public String sendMessage(CallMessage callMessage) {
        if (!this.released) {
            long j = this.nativeCallInviteProxy;
            if (j != 0) {
                return nativeSendMessage(j, callMessage);
            }
        }
        logger.d("Ignoring sendMessage:" + callMessage.getContent() + " because CallInviteProxy is either released or is not set.");
        return "";
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public CallInviteProxy(Context context, Handler handler, MessageListener messageListener, Call.EventListener eventListener, CallInvite callInvite) {
        String str = null;
        Preconditions.checkApplicationContext(context, "must create Call with application context");
        this.context = context;
        this.handler = handler;
        this.threadChecker = new ThreadUtils.ThreadChecker(handler.getLooper().getThread());
        this.messageListener = messageListener;
        this.eventListener = eventListener;
        this.mediaFactory = MediaFactory.instance(this, context);
        this.callInvite = callInvite;
        if (Voice.callSidBridgeTokenPair != null && ((String) Voice.callSidBridgeTokenPair.first).equals(callInvite.getCallSid())) {
            str = (String) Voice.callSidBridgeTokenPair.second;
        }
        if (str != null) {
            EventPublisher eventPublisher = new EventPublisher(context, Constants.getClientSdkProductName(), str);
            this.publisher = eventPublisher;
            eventPublisher.addListener(new EventPublisher.EventPublisherListener() { // from class: com.twilio.voice.CallInviteProxy$$ExternalSyntheticLambda1
                @Override // com.twilio.voice.EventPublisher.EventPublisherListener
                public final void onError(VoiceException voiceException) {
                    CallInviteProxy.logger.e("Error publishing data : " + voiceException.getMessage() + ":" + voiceException.getErrorCode());
                }
            });
        }
    }

    private void registerConnectivityBroadcastReceiver() {
        ConnectivityReceiver connectivityReceiver = new ConnectivityReceiver();
        this.connectivityReceiver = connectivityReceiver;
        this.context.registerReceiver(connectivityReceiver, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
    }

    private void unregisterConnectivityBroadcastReceiver() {
        ConnectivityReceiver connectivityReceiver = this.connectivityReceiver;
        if (connectivityReceiver != null) {
            this.context.unregisterReceiver(connectivityReceiver);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void publishEvent(Map<String, Pair<String, Class>> map) {
        if (((String) map.get(EventKeys.EVENT_GROUP).first).equals(EventGroupType.SETTINGS_GROUP)) {
            if (((String) map.get("name").first).equals("codec")) {
                this.codecParams = (String) map.get(EventKeys.CODEC_PARAMS).first;
                this.selectedCodec = (String) map.get(EventKeys.SELECTED_CODEC).first;
            } else if (((String) map.get("name").first).equals("edge")) {
                this.gateway = (String) map.get(EventKeys.EDGE_HOST_NAME).first;
                this.region = (String) map.get("edge").first;
            }
            InsightsUtils.processEvent(map, createEventPayloadBuilderForSettingsEvent(), this.publisher, Constants.Direction.INCOMING);
            return;
        }
        InsightsUtils.processEvent(map, createEventPayloadBuilder(), this.publisher, Constants.Direction.INCOMING);
    }

    private EventPayload.Builder createEventPayloadBuilder() {
        return new EventPayload.Builder().callSid(this.callInvite.getCallSid()).tempCallSid(this.tempCallSid).messageSid(this.callInvite.getMessageSid()).direction(Constants.Direction.INCOMING).selectedRegion(this.selectedRegion).gateway(this.gateway).region(this.region).productName(Constants.getClientSdkProductName()).clientName(Utils.parseClientIdentity(this.callInvite.getTo())).payLoadType(Constants.APP_JSON_PAYLOAD_TYPE).preflight(false);
    }

    EventPayload.Builder createEventPayloadBuilderForSettingsEvent() {
        return createEventPayloadBuilder().codecParams(this.codecParams).selectedCodec(this.selectedCodec);
    }
}
