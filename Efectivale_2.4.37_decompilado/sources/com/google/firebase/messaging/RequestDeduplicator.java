package com.google.firebase.messaging;

import android.util.Log;
import com.google.android.gms.tasks.Continuation;
import java.util.Map;
import java.util.concurrent.Executor;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class RequestDeduplicator {

    /* renamed from: a, reason: collision with root package name */
    private final Executor f11003a;

    /* renamed from: b, reason: collision with root package name */
    private final Map f11004b = new k.a();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public interface GetTokenRequest {
        com.google.android.gms.tasks.c start();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public RequestDeduplicator(Executor executor) {
        this.f11003a = executor;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized com.google.android.gms.tasks.c a(final String str, GetTokenRequest getTokenRequest) {
        com.google.android.gms.tasks.c cVar = (com.google.android.gms.tasks.c) this.f11004b.get(str);
        if (cVar != null) {
            if (Log.isLoggable("FirebaseMessaging", 3)) {
                String valueOf = String.valueOf(str);
                if (valueOf.length() != 0) {
                    "Joining ongoing request for: ".concat(valueOf);
                }
            }
            return cVar;
        }
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            String valueOf2 = String.valueOf(str);
            if (valueOf2.length() != 0) {
                "Making new request for: ".concat(valueOf2);
            }
        }
        com.google.android.gms.tasks.c h6 = getTokenRequest.start().h(this.f11003a, new Continuation() { // from class: com.google.firebase.messaging.p0
            @Override // com.google.android.gms.tasks.Continuation
            public final Object a(com.google.android.gms.tasks.c cVar2) {
                RequestDeduplicator.this.b(str, cVar2);
                return cVar2;
            }
        });
        this.f11004b.put(str, h6);
        return h6;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public /* synthetic */ com.google.android.gms.tasks.c b(String str, com.google.android.gms.tasks.c cVar) {
        synchronized (this) {
            this.f11004b.remove(str);
        }
        return cVar;
    }
}
