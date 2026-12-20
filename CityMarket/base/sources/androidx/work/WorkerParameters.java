package androidx.work;

import android.net.Network;
import android.net.Uri;
import androidx.annotation.NonNull;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class WorkerParameters {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final UUID f16029a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final d f16030b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final HashSet f16031c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final a f16032d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f16033e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final Executor f16034f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final X1.a f16035g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NonNull
    public final t f16036h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final o f16037i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NonNull
    public final f f16038j;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NonNull
        public List<String> f16039a = Collections.emptyList();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NonNull
        public List<Uri> f16040b = Collections.emptyList();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Network f16041c;
    }

    public WorkerParameters(@NonNull UUID uuid, @NonNull d dVar, @NonNull Collection<String> collection, @NonNull a aVar, int i10, int i11, @NonNull Executor executor, @NonNull X1.a aVar2, @NonNull t tVar, @NonNull o oVar, @NonNull f fVar) {
        this.f16029a = uuid;
        this.f16030b = dVar;
        this.f16031c = new HashSet(collection);
        this.f16032d = aVar;
        this.f16033e = i10;
        this.f16034f = executor;
        this.f16035g = aVar2;
        this.f16036h = tVar;
        this.f16037i = oVar;
        this.f16038j = fVar;
    }
}
