package com.twilio.voice;

import android.content.Context;
import android.os.Handler;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.google.common.net.HttpHeaders;
import com.twilio.voice.Constants;
import com.twilio.voice.Event;
import com.twilio.voice.MetricEvent;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;
import javax.net.ssl.HttpsURLConnection;
import org.apache.commons.io.IOUtils;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes3.dex */
public class EventPublisher {
    private String accessToken;
    private Context context;
    List<Integer> errorCodeList;
    private EventPublisherStatus eventPublisherStatus;
    private String homeRegion;
    private Map<EventPublisherListener, Handler> listenerMap;
    private String publisherName;
    private EventPublisherEventListener publisherPublishEventListener;
    int result;
    String twilioProdSdkEventGatewayURL;
    String twilioProdSdkMetricsGatewayURL;
    private static final Logger logger = Logger.getLogger(EventPublisher.class);
    private static final String TAG = "EventPublisher";

    /* loaded from: classes3.dex */
    interface EventPublisherEventListener {
        void onEventPublished(Constants.SeverityLevel severityLevel, String str, String str2);

        void onMetricEventPublished(MetricEvent metricEvent);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes3.dex */
    public interface EventPublisherListener {
        void onError(VoiceException voiceException);
    }

    /* loaded from: classes3.dex */
    class EventPublisherStatus {
        private String explanation;
        private volatile boolean invalidatePublishing = false;
        private int errorCode = 0;
        private String responseMessage = "";

        EventPublisherStatus() {
        }

        public boolean isPublishingInvalidated() {
            return this.invalidatePublishing;
        }

        public void invalidatePublishing(boolean z) {
            this.invalidatePublishing = z;
        }

        public int getErrorCode() {
            return this.errorCode;
        }

        public String getResponseMessage() {
            return this.responseMessage;
        }

        public void setErrorDetails(int i, String str, String str2) {
            this.errorCode = i;
            this.responseMessage = str;
            this.explanation = str2;
        }

        public String getExplanation() {
            return this.explanation;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public EventPublisher(String str, String str2) {
        this(null, str, str2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public EventPublisher(Context context, String str, String str2) {
        this.listenerMap = new HashMap();
        this.result = 0;
        this.eventPublisherStatus = new EventPublisherStatus();
        this.errorCodeList = Arrays.asList(Integer.valueOf(TypedValues.CycleType.TYPE_ALPHA));
        if (str2 == null) {
            throw new NullPointerException("accessToken must not be null.");
        }
        if (str == null) {
            throw new NullPointerException("publisherName must not be null.");
        }
        this.context = context;
        this.accessToken = str2;
        this.publisherName = str;
        this.twilioProdSdkMetricsGatewayURL = Constants.getKeyKibanaMetricsHostUrl();
        this.twilioProdSdkEventGatewayURL = Constants.getKeyKibanaEventGatewayHostUrl();
        try {
            this.homeRegion = new AccessTokenParser(str2).getHomeRegion();
        } catch (AccessTokenParseException e) {
            e.printStackTrace();
        }
        String str3 = this.homeRegion;
        if (str3 != null) {
            updateServiceHostUrlsWithHomeRegion(str3);
        }
    }

    private void updateServiceHostUrlsWithHomeRegion(String str) {
        this.twilioProdSdkMetricsGatewayURL = String.format("https://eventgw.%s.twilio.com/v4/EndpointMetrics", str);
        this.twilioProdSdkEventGatewayURL = String.format("https://eventgw.%s.twilio.com/v4/EndpointEvents", str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void addListener(EventPublisherListener eventPublisherListener) {
        this.listenerMap.put(eventPublisherListener, Utils.createHandler());
    }

    void addEventPublisherEventListener(EventPublisherEventListener eventPublisherEventListener) {
        this.publisherPublishEventListener = eventPublisherEventListener;
    }

    void removeListener(EventPublisherListener eventPublisherListener) {
        this.listenerMap.remove(eventPublisherListener);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void publishMetrics(MetricEvent metricEvent) throws Exception {
        if (metricEvent != null) {
            publish(metricEvent.toJSONObject(this.context).toString(), this.twilioProdSdkMetricsGatewayURL);
            EventPublisherEventListener eventPublisherEventListener = this.publisherPublishEventListener;
            if (eventPublisherEventListener != null) {
                eventPublisherEventListener.onMetricEventPublished(metricEvent);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public MetricEvent createMetricEvent(String str, String str2, JSONArray jSONArray) {
        return new MetricEvent.Builder().productName(this.publisherName).eventName(str2).groupName(str).level(Constants.SeverityLevel.INFO).payLoadType(Constants.APP_JSON_PAYLOAD_TYPE).payLoad(jSONArray).build();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void publish(Constants.SeverityLevel severityLevel, String str, String str2, Event event) throws Exception {
        if (this.publisherPublishEventListener != null && !this.eventPublisherStatus.isPublishingInvalidated()) {
            this.publisherPublishEventListener.onEventPublished(severityLevel, str, str2);
        }
        publish(event.toJSONObject(this.context).toString(), this.twilioProdSdkEventGatewayURL);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Event createEvent(Constants.SeverityLevel severityLevel, String str, String str2, JSONObject jSONObject) {
        return new Event.Builder().productName(this.publisherName).eventName(str2).groupName(str).level(severityLevel).payLoadType(Constants.APP_JSON_PAYLOAD_TYPE).payLoad(jSONObject).build();
    }

    private void publish(final String str, final String str2) {
        ExecutorService newCachedThreadPool = Executors.newCachedThreadPool();
        newCachedThreadPool.submit(new Callable() { // from class: com.twilio.voice.EventPublisher$$ExternalSyntheticLambda0
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return EventPublisher.this.m766lambda$publish$0$comtwiliovoiceEventPublisher(str2, str);
            }
        });
        newCachedThreadPool.shutdown();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: lambda$publish$0$com-twilio-voice-EventPublisher, reason: not valid java name */
    public /* synthetic */ Object m766lambda$publish$0$comtwiliovoiceEventPublisher(String str, String str2) throws Exception {
        HttpsURLConnection httpsURLConnection;
        HttpsURLConnection httpsURLConnection2 = 0;
        if (!this.eventPublisherStatus.isPublishingInvalidated()) {
            Logger logger2 = logger;
            logger2.d("Start publishing events to : " + str + IOUtils.LINE_SEPARATOR_UNIX + str2);
            try {
                try {
                    httpsURLConnection = VoiceURLConnection.create(this.accessToken, str, "POST");
                    try {
                        httpsURLConnection.setRequestProperty(HttpHeaders.CONTENT_ENCODING, "gzip");
                        httpsURLConnection.setRequestProperty(HttpHeaders.ACCEPT_ENCODING, "gzip");
                        GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(httpsURLConnection.getOutputStream());
                        gZIPOutputStream.write(str2.getBytes());
                        gZIPOutputStream.close();
                        this.result = httpsURLConnection.getResponseCode();
                        String responseMessage = httpsURLConnection.getResponseMessage();
                        int i = this.result;
                        if (i == 200) {
                            logger2.d("Response: " + this.result + " - " + responseMessage);
                        } else {
                            if (this.errorCodeList.contains(Integer.valueOf(i))) {
                                logger2.e(String.format(Locale.getDefault(), "Invalidating further publishing : %d - %s", Integer.valueOf(this.result), responseMessage));
                                this.eventPublisherStatus.invalidatePublishing(true);
                            }
                            char[] cArr = new char[1024];
                            StringBuilder sb = new StringBuilder();
                            InputStreamReader inputStreamReader = new InputStreamReader(new GZIPInputStream(httpsURLConnection.getErrorStream()), StandardCharsets.UTF_8);
                            while (true) {
                                int read = inputStreamReader.read(cArr);
                                if (read <= 0) {
                                    break;
                                }
                                sb.append(cArr, 0, read);
                            }
                            String format = String.format(Locale.getDefault(), "%d-%s-%s", Integer.valueOf(this.result), responseMessage, sb.toString());
                            logger.d("Response: " + format);
                            this.eventPublisherStatus.setErrorDetails(this.result, responseMessage, format);
                            notifyListeners(this.result, responseMessage, format);
                        }
                    } catch (Exception e) {
                        e = e;
                        logger.e(e.toString());
                        VoiceURLConnection.release(httpsURLConnection);
                        return null;
                    }
                } catch (Throwable th) {
                    th = th;
                    httpsURLConnection2 = str;
                    VoiceURLConnection.release(httpsURLConnection2);
                    throw th;
                }
            } catch (Exception e2) {
                e = e2;
                httpsURLConnection = null;
            } catch (Throwable th2) {
                th = th2;
                VoiceURLConnection.release(httpsURLConnection2);
                throw th;
            }
            VoiceURLConnection.release(httpsURLConnection);
        } else {
            notifyListeners(this.result, this.eventPublisherStatus.getResponseMessage(), this.eventPublisherStatus.getExplanation());
        }
        return null;
    }

    private void notifyListeners(final int i, final String str, final String str2) {
        for (Map.Entry<EventPublisherListener, Handler> entry : this.listenerMap.entrySet()) {
            final EventPublisherListener key = entry.getKey();
            Handler value = entry.getValue();
            if (value != null) {
                value.post(new Runnable() { // from class: com.twilio.voice.EventPublisher.1
                    @Override // java.lang.Runnable
                    public void run() {
                        EventPublisherListener eventPublisherListener = key;
                        if (eventPublisherListener != null) {
                            eventPublisherListener.onError(new VoiceException(i, str, str2) { // from class: com.twilio.voice.EventPublisher.1.1
                            });
                        }
                    }
                });
            }
        }
    }
}
