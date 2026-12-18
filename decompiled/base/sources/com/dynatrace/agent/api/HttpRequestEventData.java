package com.dynatrace.agent.api;

import com.dynatrace.agent.events.EventContent;
import com.dynatrace.agent.events.HttpRequestEventDataInternal;
import com.dynatrace.android.agent.util.Utility;

/* loaded from: classes.dex */
public final class HttpRequestEventData {
    private final HttpRequestEventDataInternal internalBuilder;

    public HttpRequestEventData(String str, String str2) {
        this.internalBuilder = new HttpRequestEventDataInternal(str == null ? "" : str, str2 == null ? "" : str2);
    }

    public HttpRequestEventData withDuration(long j) {
        this.internalBuilder.withDuration(j);
        return this;
    }

    public HttpRequestEventData withStatusCode(int i) {
        this.internalBuilder.withStatusCode(i);
        return this;
    }

    public HttpRequestEventData withReasonPhrase(String str) {
        this.internalBuilder.withReasonPhrase(str);
        return this;
    }

    public HttpRequestEventData withThrowable(Throwable th) {
        if (th != null) {
            this.internalBuilder.withThrowable(th);
            return this;
        }
        Utility.devLog("dtxEventGeneration", "Passing a Throwable with value 'null' is not allowed and thus ignored");
        return this;
    }

    public HttpRequestEventData withBytesSent(int i) {
        this.internalBuilder.withBytesSent(i);
        return this;
    }

    public HttpRequestEventData withBytesReceived(int i) {
        this.internalBuilder.withBytesReceived(i);
        return this;
    }

    public HttpRequestEventData addEventProperty(String str, String str2) {
        if (str != null) {
            this.internalBuilder.addEventProperty(str, str2);
            return this;
        }
        Utility.devLog("dtxEventGeneration", "Event property with key 'null' is not allowed and thus ignored");
        return this;
    }

    public HttpRequestEventData addEventProperty(String str, int i) {
        if (str != null) {
            this.internalBuilder.addEventProperty(str, i);
            return this;
        }
        Utility.devLog("dtxEventGeneration", "Event property with key 'null' is not allowed and thus ignored");
        return this;
    }

    public HttpRequestEventData addEventProperty(String str, long j) {
        if (str != null) {
            this.internalBuilder.addEventProperty(str, j);
            return this;
        }
        Utility.devLog("dtxEventGeneration", "Event property with key 'null' is not allowed and thus ignored");
        return this;
    }

    public HttpRequestEventData addEventProperty(String str, double d) {
        if (str != null) {
            this.internalBuilder.addEventProperty(str, d);
            return this;
        }
        Utility.devLog("dtxEventGeneration", "Event property with key 'null' is not allowed and thus ignored");
        return this;
    }

    public HttpRequestEventData addEventProperty(String str, boolean z) {
        if (str != null) {
            this.internalBuilder.addEventProperty(str, z);
            return this;
        }
        Utility.devLog("dtxEventGeneration", "Event property with key 'null' is not allowed and thus ignored");
        return this;
    }

    public HttpRequestEventData withTraceparentHeader(String str) {
        if (str != null) {
            this.internalBuilder.withTraceparentHeader(str);
            return this;
        }
        Utility.devLog("dtxEventGeneration", "Traceparent header with value 'null' is not allowed and thus ignored");
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public EventContent build() {
        return this.internalBuilder.build();
    }
}
