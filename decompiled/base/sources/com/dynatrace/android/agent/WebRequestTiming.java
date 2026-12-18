package com.dynatrace.android.agent;

import com.dynatrace.agent.RumEventDispatcher;
import com.dynatrace.android.agent.GuardedEventDispatcher;
import com.dynatrace.android.agent.WebRequestUtils;
import com.dynatrace.android.agent.conf.PrivacyRules;
import com.dynatrace.android.agent.data.Session;
import com.dynatrace.android.agent.mixed.ManualWebRequestEventGenerator;
import com.dynatrace.android.agent.mixed.SessionInformationGenerator;
import com.dynatrace.android.agent.util.Utility;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class WebRequestTiming {
    private static final String LOGTAG = Global.LOG_PREFIX + "WebRequestTiming";
    private final boolean forwardToGrail;
    private long mEventEndTime;
    private long mEventStartTime;
    private boolean mFinalized;
    private HttpURLConnection userConnection;
    private final WebReqTag webReqTag;

    /* JADX INFO: Access modifiers changed from: protected */
    public WebRequestTiming(String str) {
        this(str, true);
    }

    protected WebRequestTiming(String str, boolean z) {
        this.mFinalized = false;
        this.mEventStartTime = -1L;
        this.mEventEndTime = -1L;
        this.userConnection = null;
        if (Global.DEBUG) {
            Utility.zlogD(LOGTAG, "Creating new web request timing for tag " + str);
        }
        this.webReqTag = WebReqTag.parseTag(str, Session.currentSession());
        this.forwardToGrail = z;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Deprecated
    public WebRequestTiming(HttpURLConnection httpURLConnection) {
        this(getTag(httpURLConnection));
        this.userConnection = httpURLConnection;
    }

    private static String getTag(HttpURLConnection httpURLConnection) {
        if (httpURLConnection == null) {
            return null;
        }
        if (httpURLConnection.getRequestProperty(Dynatrace.getRequestTagHeader()) == null) {
            Dynatrace.tagRequest(httpURLConnection);
        }
        return httpURLConnection.getRequestProperty(Dynatrace.getRequestTagHeader());
    }

    public void startWebRequestTiming() {
        if (this.webReqTag == null || isFinalized()) {
            return;
        }
        this.mEventStartTime = this.webReqTag.getSession().getRunningTime();
    }

    public void stopWebRequestTiming(String str, int i, String str2) {
        if (str == null) {
            if (Global.DEBUG) {
                Utility.zlogE(LOGTAG, "Invalid usage of stopWebRequestTiming(). The argument \"requestUrl\" must not be null");
                return;
            }
            return;
        }
        stopWebRequestTiming(URI.create(str), i, str2);
    }

    public void stopWebRequestTiming(URL url, int i, String str) {
        if (url == null) {
            if (Global.DEBUG) {
                Utility.zlogE(LOGTAG, "Invalid usage of stopWebRequestTiming(). The argument \"requestUrl\" must not be null");
            }
        } else {
            try {
                stopWebRequestTiming(url.toURI(), i, str);
            } catch (URISyntaxException e) {
                if (Global.DEBUG) {
                    Utility.zlogE(LOGTAG, "Invalid usage of stopWebRequestTiming(). The argument \"requestUrl\" is not formatted strictly according to to RFC2396", e);
                }
            }
        }
    }

    public void stopWebRequestTiming(URI uri, int i, String str) {
        stopWebRequest(uri, i, str, -1L, -1L);
    }

    public void stopWebRequestTiming(URI uri, int i, String str, long j, long j2) {
        stopWebRequest(uri, i, str, j, j2);
    }

    private void stopWebRequest(final URI uri, final int i, final String str, long j, long j2) {
        WebReqTag webReqTag;
        if (uri == null) {
            if (Global.DEBUG) {
                Utility.zlogE(LOGTAG, "Invalid usage of stopWebRequestTiming(). The argument \"requestUri\" must not be null");
                return;
            }
            return;
        }
        if (!isSchemeExists(uri)) {
            if (Global.DEBUG) {
                Utility.zlogE(LOGTAG, "Invalid usage of stopWebRequestTiming(). The URI scheme is empty");
                return;
            }
            return;
        }
        if (this.mEventStartTime == -1 || (webReqTag = this.webReqTag) == null) {
            return;
        }
        final Session session = webReqTag.getSession();
        if (isFinalized()) {
            return;
        }
        if (!Dynatrace.getCaptureStatus()) {
            this.mFinalized = true;
            return;
        }
        if (Global.DEBUG) {
            Utility.zlogD(LOGTAG, "Creating web timing event for " + this.webReqTag);
        }
        updateEndTime(session.getRunningTime());
        final WebRequestUtils.FormattedUrl removeUrlCredentials = WebRequestUtils.removeUrlCredentials(uri.toString());
        Core.saveSegment(new WebReqSegment(this.webReqTag.getParentTagId(), this.webReqTag.getSeqNumber(), this.mEventStartTime, this.mEventEndTime, i, str, Utility.truncateWebRequest(removeUrlCredentials.legacyAgentUrl), j, j2, session, this.webReqTag.getServerId(), null, !session.isGrailEventsShouldBeCaptured()));
        if (this.forwardToGrail) {
            Core.GUARDED_EVENT_DISPATCHER.executeWithVerification(session, new GuardedEventDispatcher.GuardedOperation() { // from class: com.dynatrace.android.agent.WebRequestTiming$$ExternalSyntheticLambda0
                @Override // com.dynatrace.android.agent.GuardedEventDispatcher.GuardedOperation
                public final void execute(RumEventDispatcher rumEventDispatcher) {
                    WebRequestTiming.$r8$lambda$9X0RefZ5SJL_blE5ZlG9ooaSS4Q(WebRequestTiming.this, session, removeUrlCredentials, uri, i, str, rumEventDispatcher);
                }
            });
        }
    }

    public static /* synthetic */ void $r8$lambda$9X0RefZ5SJL_blE5ZlG9ooaSS4Q(WebRequestTiming webRequestTiming, Session session, WebRequestUtils.FormattedUrl formattedUrl, URI uri, int i, String str, RumEventDispatcher rumEventDispatcher) {
        webRequestTiming.getClass();
        PrivacyRules privacyRules = session.getPrivacyRules();
        EventType eventType = EventType.EVENT_API;
        if (!privacyRules.shouldCollectEvent(eventType)) {
            Utility.devLog("dtxEventGeneration", "stopWebRequest eventType shouldn't be collected, because of data collection level: " + eventType);
            return;
        }
        ManualWebRequestEventGenerator manualWebRequestEventGenerator = new ManualWebRequestEventGenerator();
        manualWebRequestEventGenerator.setUrl(formattedUrl.oneAgentUrl);
        manualWebRequestEventGenerator.setNetworkProtocolName(uri.getScheme());
        manualWebRequestEventGenerator.setStatusCode(i);
        manualWebRequestEventGenerator.setReasonPhrase(str);
        JSONObject generateRumRequestEvent = manualWebRequestEventGenerator.generateRumRequestEvent();
        if (generateRumRequestEvent == null) {
            Utility.devLog("dtxEventGeneration", "manual web request event is invalid " + uri);
            return;
        }
        try {
            generateRumRequestEvent.put("dt.support.is_legacy_api_reported", true);
        } catch (JSONException unused) {
            Utility.devLog("dtxEventGeneration", "manual web request event is invalid " + uri);
        }
        Utility.devLog("dtxEventGeneration", "manual web request event is generated: " + generateRumRequestEvent);
        long sessionStartTime = session.getSessionStartTime();
        long j = webRequestTiming.mEventStartTime;
        rumEventDispatcher.dispatchEvent(generateRumRequestEvent, sessionStartTime + j, webRequestTiming.mEventEndTime - j, SessionInformationGenerator.generate(session), true);
    }

    boolean isSchemeExists(URI uri) {
        return uri.getScheme() != null;
    }

    private void updateEndTime(long j) {
        if (this.mFinalized) {
            return;
        }
        this.mEventEndTime = j;
        this.mFinalized = true;
    }

    public boolean isFinalized() {
        return this.mFinalized;
    }

    @Deprecated
    public void stopWebRequestTiming() {
        HttpURLConnection httpURLConnection = this.userConnection;
        if (httpURLConnection == null) {
            if (Global.DEBUG) {
                Utility.zlogE(LOGTAG, "Invalid usage of stopWebRequestTiming().");
            }
        } else {
            try {
                stopWebRequestTiming(httpURLConnection.getURL(), this.userConnection.getResponseCode(), this.userConnection.getResponseMessage());
            } catch (IOException e) {
                if (Global.DEBUG) {
                    Utility.zlogE(LOGTAG, "Unable to retrieve status information for web timing request.", e);
                }
                stopWebRequestTiming(this.userConnection.getURL(), 0, e.getMessage());
            }
        }
    }
}
