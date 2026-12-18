package com.twilio.voice;

import android.os.Handler;
import com.twilio.voice.Call;
import com.twilio.voice.Constants;
import com.twilio.voice.EventPayload;

/* loaded from: classes3.dex */
public class CallMessageListenerProxy implements Call.CallMessageListener {
    private final Call.CallMessageListener callMessageListener;
    private Handler handler = Utils.createHandler();
    private final EventPublisher publisher;

    public CallMessageListenerProxy(EventPublisher eventPublisher, Call.CallMessageListener callMessageListener) {
        this.publisher = eventPublisher;
        this.callMessageListener = callMessageListener;
    }

    @Override // com.twilio.voice.Call.CallMessageListener
    public void onMessageReceived(final String str, final CallMessage callMessage) {
        InsightsUtils.publishCallMessageReceivedEvent(this.publisher, new EventPayload.Builder().productName(Constants.getClientSdkProductName()).callSid(str).payLoadType(Constants.APP_JSON_PAYLOAD_TYPE).callMessageEventType(Constants.CallMessageEventType.RECEIVED).voiceEventSid(callMessage.getVoiceEventSID()).build());
        if (this.callMessageListener != null) {
            this.handler.post(new Runnable() { // from class: com.twilio.voice.CallMessageListenerProxy$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    CallMessageListenerProxy.this.m700x576dd4b5(str, callMessage);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: lambda$onMessageReceived$0$com-twilio-voice-CallMessageListenerProxy, reason: not valid java name */
    public /* synthetic */ void m700x576dd4b5(String str, CallMessage callMessage) {
        this.callMessageListener.onMessageReceived(str, callMessage);
    }

    @Override // com.twilio.voice.Call.CallMessageListener
    public void onMessageSent(final String str, final String str2) {
        InsightsUtils.publishCallMessageSentEvent(this.publisher, new EventPayload.Builder().productName(Constants.getClientSdkProductName()).callSid(str).payLoadType(Constants.APP_JSON_PAYLOAD_TYPE).callMessageEventType(Constants.CallMessageEventType.SENT).voiceEventSid(str2).build());
        if (this.callMessageListener != null) {
            this.handler.post(new Runnable() { // from class: com.twilio.voice.CallMessageListenerProxy$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    CallMessageListenerProxy.this.m701lambda$onMessageSent$1$comtwiliovoiceCallMessageListenerProxy(str, str2);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: lambda$onMessageSent$1$com-twilio-voice-CallMessageListenerProxy, reason: not valid java name */
    public /* synthetic */ void m701lambda$onMessageSent$1$comtwiliovoiceCallMessageListenerProxy(String str, String str2) {
        this.callMessageListener.onMessageSent(str, str2);
    }

    @Override // com.twilio.voice.Call.CallMessageListener
    public void onMessageFailure(final String str, final String str2, final VoiceException voiceException) {
        InsightsUtils.publishCallMessageSendFailedEvent(this.publisher, new EventPayload.Builder().productName(Constants.getClientSdkProductName()).callSid(str).payLoadType(Constants.APP_JSON_PAYLOAD_TYPE).voiceEventSid(str2).errorCode(Long.valueOf(voiceException.getErrorCode())).errorMessage(voiceException.getLocalizedMessage()).build());
        if (this.callMessageListener != null) {
            this.handler.post(new Runnable() { // from class: com.twilio.voice.CallMessageListenerProxy$$ExternalSyntheticLambda2
                @Override // java.lang.Runnable
                public final void run() {
                    CallMessageListenerProxy.this.m699x62b704aa(str, str2, voiceException);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: lambda$onMessageFailure$2$com-twilio-voice-CallMessageListenerProxy, reason: not valid java name */
    public /* synthetic */ void m699x62b704aa(String str, String str2, VoiceException voiceException) {
        this.callMessageListener.onMessageFailure(str, str2, voiceException);
    }
}
