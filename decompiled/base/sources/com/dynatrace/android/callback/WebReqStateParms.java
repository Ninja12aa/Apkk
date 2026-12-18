package com.dynatrace.android.callback;

import com.dynatrace.agent.events.enrichment.WebContext;
import java.net.URL;
import java.util.List;
import java.util.Map;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public abstract class WebReqStateParms {
    protected String desc;
    int respCode;
    CbConstants$WrStates state;
    CbConstants$WrMethod trackingMethod;
    String reason = null;
    String reasonPhrase = null;
    long requestLength = -1;
    long responseLength = -1;
    boolean canFinalize = true;
    String serverTimingValue = null;
    Throwable exception = null;
    Map requestHeaders = null;
    Map responseHeaders = null;

    abstract String getRequestClassName();

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract String getRequestDesc();

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract String getRequestHost();

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract String getRequestMethod();

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract URL getUrl();

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract WebContext getWebContext();

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract boolean isSupportedByGrail();

    /* JADX INFO: Access modifiers changed from: package-private */
    public WebReqStateParms(CbConstants$WrMethod cbConstants$WrMethod, CbConstants$WrStates cbConstants$WrStates, int i) {
        this.trackingMethod = cbConstants$WrMethod;
        this.state = cbConstants$WrStates;
        this.respCode = i;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public String getRequestClassName(Object obj) {
        if (obj != null) {
            return obj.getClass().getSimpleName();
        }
        return "NA";
    }

    public String toString() {
        return String.format("%s of %s.%s to %s", this.state, getRequestClassName(), this.trackingMethod, getRequestDesc());
    }

    public void evaluateServerTiming(List list) {
        this.serverTimingValue = new ServerTimingAnalyzer().analyze(list);
    }
}
