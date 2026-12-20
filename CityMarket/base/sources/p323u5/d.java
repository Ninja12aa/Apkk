package p323u5;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;
import p275r5.C3247p;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f36521a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p323u5.a f36522b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Executor f36523c;

    /* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ArrayList f36524a = new ArrayList();
    }

    public /* synthetic */ d(List list, p323u5.a aVar, Executor executor, boolean z10, byte[] bArr) {
        C3247p.i(list, "APIs must not be null.");
        C3247p.a("APIs must not be empty.", !list.isEmpty());
        if (executor != null) {
            C3247p.i(aVar, "Listener must not be null when listener executor is set.");
        }
        this.f36521a = list;
        this.f36522b = aVar;
        this.f36523c = executor;
    }
}
