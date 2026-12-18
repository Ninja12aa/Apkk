package com.twilio.voice;

import android.content.Context;
import android.os.Handler;
import com.twilio.voice.Call;
import com.twilio.voice.Constants;
import com.twilio.voice.EventPayload;
import com.twilio.voice.EventPublisher;
import java.util.UUID;
import org.json.JSONArray;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes3.dex */
public abstract class InternalCall implements EventPublisher.EventPublisherListener {
    private static final Logger logger = Logger.getLogger(InternalCall.class);
    String bridgeToken;
    String codecParams;
    Context context;
    Constants.Direction direction;
    boolean disconnectCalled;
    String from;
    String gateway;
    Handler handler;
    boolean isMuted;
    boolean isOnHold;
    private JSONArray payload;
    EventPublisher publisher;
    String region;
    String selectedCodec;
    String selectedRegion = Voice.region;
    String sid;
    Call.State state;
    final String tempCallSid;
    String to;
    private final UUID uuid;

    public abstract void disconnect();

    public abstract String getSid();

    public abstract Call.State getState();

    public abstract boolean isMuted();

    public abstract void mute(boolean z);

    public abstract void sendDigits(String str);

    /* JADX INFO: Access modifiers changed from: package-private */
    public InternalCall() {
        UUID randomUUID = UUID.randomUUID();
        this.uuid = randomUUID;
        this.tempCallSid = "TSID" + randomUUID;
    }

    void setSid(String str) {
        this.sid = str;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean isValidState() {
        return this.state != Call.State.DISCONNECTED;
    }

    @Override // com.twilio.voice.EventPublisher.EventPublisherListener
    public void onError(VoiceException voiceException) {
        logger.e("Error publishing data : " + voiceException.getMessage() + ":" + voiceException.getErrorCode());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void onSample(RTCStatsSample rTCStatsSample) {
        this.payload = InsightsUtils.publishMetrics(rTCStatsSample, this.sid, this.direction, this.payload, this.publisher);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void publishFeedbackEvent(Call.Score score, Call.Issue issue) {
        EventPayload build;
        String str;
        logger.d("Publishing event feedback event");
        if (score == Call.Score.NOT_REPORTED && issue == Call.Issue.NOT_REPORTED) {
            build = createEventPayloadBuilder().build();
            str = "received-none";
        } else {
            build = createEventPayloadBuilder().score(score).issue(issue).build();
            str = "received";
        }
        try {
            this.publisher.publish(Constants.SeverityLevel.INFO, EventGroupType.FEEDBACK_EVENT_GROUP, str, this.publisher.createEvent(Constants.SeverityLevel.INFO, EventGroupType.FEEDBACK_EVENT_GROUP, str, build.getPayload()));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public EventPayload.Builder createEventPayloadBuilder() {
        return new EventPayload.Builder().callSid(this.sid).tempCallSid(this.tempCallSid).direction(this.direction).selectedRegion(this.selectedRegion).gateway(this.gateway).region(this.region).productName(Constants.getClientSdkProductName()).clientName(Utils.parseClientIdentity(this.to)).payLoadType(Constants.APP_JSON_PAYLOAD_TYPE).preflight(false);
    }

    EventPayload.Builder createEventPayloadBuilderForSettingsEvent() {
        return createEventPayloadBuilder().codecParams(this.codecParams).selectedCodec(this.selectedCodec);
    }

    EventPublisher getPublisher() {
        return this.publisher;
    }
}
