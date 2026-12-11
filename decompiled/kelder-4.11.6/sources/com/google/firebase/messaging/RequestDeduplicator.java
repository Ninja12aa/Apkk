package com.google.firebase.messaging;

import android.util.Log;
import h0.C1434e;
import java.util.Map;
import java.util.concurrent.Executor;
import k3.AbstractC1497j;
import k3.C1504q;

/* loaded from: classes.dex */
class RequestDeduplicator {
    private final Executor executor;
    private final Map<String, AbstractC1497j> getTokenRequests = new C1434e(0);

    public interface GetTokenRequest {
        AbstractC1497j start();
    }

    public RequestDeduplicator(Executor executor) {
        this.executor = executor;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ AbstractC1497j lambda$getOrStartGetTokenRequest$0(String str, AbstractC1497j abstractC1497j) {
        synchronized (this) {
            this.getTokenRequests.remove(str);
        }
        return abstractC1497j;
    }

    public synchronized AbstractC1497j getOrStartGetTokenRequest(String str, GetTokenRequest getTokenRequest) {
        AbstractC1497j abstractC1497j = this.getTokenRequests.get(str);
        if (abstractC1497j != null) {
            if (Log.isLoggable(Constants.TAG, 3)) {
                Log.d(Constants.TAG, "Joining ongoing request for: " + str);
            }
            return abstractC1497j;
        }
        if (Log.isLoggable(Constants.TAG, 3)) {
            Log.d(Constants.TAG, "Making new request for: " + str);
        }
        C1504q g2 = getTokenRequest.start().g(this.executor, new o(this, str));
        this.getTokenRequests.put(str, g2);
        return g2;
    }
}
