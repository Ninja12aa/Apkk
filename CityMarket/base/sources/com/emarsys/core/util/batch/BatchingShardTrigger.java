package com.emarsys.core.util.batch;

import C2.c;
import C2.d;
import java.util.ArrayList;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import p019b3.a;
import p114h3.b;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BatchingShardTrigger.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u001aB\u008f\u0001\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u0012\u0012\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\b0\u0007\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012$\u0010\n\u001a \u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\b\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\b0\b0\u000b\u0012\u0018\u0010\f\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\b\u0012\u0004\u0012\u00020\r0\u000b\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0013¢\u0006\u0004\b\u0014\u0010\u0015J\b\u0010\u0016\u001a\u00020\u0017H\u0016J\u0010\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\rH\u0002R\u001a\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R,\u0010\n\u001a \u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\b\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\b0\b0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\f\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\b\u0012\u0004\u0012\u00020\r0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/emarsys/core/util/batch/BatchingShardTrigger;", "Ljava/lang/Runnable;", "repository", "Lcom/emarsys/core/database/repository/Repository;", "Lcom/emarsys/core/shard/ShardModel;", "Lcom/emarsys/core/database/repository/SqlSpecification;", "predicate", "Lcom/emarsys/core/util/predicate/Predicate;", "", "querySpecification", "chunker", "Lcom/emarsys/core/Mapper;", "merger", "Lcom/emarsys/core/request/model/RequestModel;", "requestManager", "Lcom/emarsys/core/request/RequestManager;", "requestStrategy", "Lcom/emarsys/core/util/batch/BatchingShardTrigger$RequestStrategy;", "connectionWatchDog", "Lcom/emarsys/core/connection/ConnectionWatchDog;", "<init>", "(Lcom/emarsys/core/database/repository/Repository;Lcom/emarsys/core/util/predicate/Predicate;Lcom/emarsys/core/database/repository/SqlSpecification;Lcom/emarsys/core/Mapper;Lcom/emarsys/core/Mapper;Lcom/emarsys/core/request/RequestManager;Lcom/emarsys/core/util/batch/BatchingShardTrigger$RequestStrategy;Lcom/emarsys/core/connection/ConnectionWatchDog;)V", "run", "", "submit", "requestModel", "RequestStrategy", "core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class BatchingShardTrigger implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final c<a, d> f16993a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final b<List<a>> f16994b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final d f16995c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final p224o2.c<List<a>, List<List<a>>> f16996d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final p224o2.c<List<a>, W2.b> f16997e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final U2.b f16998f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public final RequestStrategy f16999g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    public final p352w2.b f17000h;

    /* JADX INFO: compiled from: BatchingShardTrigger.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/emarsys/core/util/batch/BatchingShardTrigger$RequestStrategy;", "", "<init>", "(Ljava/lang/String;I)V", "PERSISTENT", "TRANSIENT", "core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum RequestStrategy {
        PERSISTENT,
        TRANSIENT;

        private static final /* synthetic */ p092fd.a $ENTRIES = p092fd.b.a(values());

        @NotNull
        public static p092fd.a<RequestStrategy> getEntries() {
            return $ENTRIES;
        }
    }

    public BatchingShardTrigger(@NotNull c<a, d> repository, @NotNull b<List<a>> predicate, @NotNull d querySpecification, @NotNull p224o2.c<List<a>, List<List<a>>> chunker, @NotNull p224o2.c<List<a>, W2.b> merger, @NotNull U2.b requestManager, @NotNull RequestStrategy requestStrategy, @NotNull p352w2.b connectionWatchDog) {
        Intrinsics.checkNotNullParameter(repository, "repository");
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        Intrinsics.checkNotNullParameter(querySpecification, "querySpecification");
        Intrinsics.checkNotNullParameter(chunker, "chunker");
        Intrinsics.checkNotNullParameter(merger, "merger");
        Intrinsics.checkNotNullParameter(requestManager, "requestManager");
        Intrinsics.checkNotNullParameter(requestStrategy, "requestStrategy");
        Intrinsics.checkNotNullParameter(connectionWatchDog, "connectionWatchDog");
        this.f16993a = repository;
        this.f16994b = predicate;
        this.f16995c = querySpecification;
        this.f16996d = chunker;
        this.f16997e = merger;
        this.f16998f = requestManager;
        this.f16999g = requestStrategy;
        this.f17000h = connectionWatchDog;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f17000h.a()) {
            c<a, d> cVar = this.f16993a;
            ArrayList arrayListC = cVar.c(this.f16995c);
            if (this.f16994b.a(arrayListC)) {
                for (List<a> list : this.f16996d.a(arrayListC)) {
                    W2.b requestModel = this.f16997e.a(list);
                    RequestStrategy requestStrategy = RequestStrategy.PERSISTENT;
                    U2.b bVar = this.f16998f;
                    RequestStrategy requestStrategy2 = this.f16999g;
                    if (requestStrategy2 == requestStrategy) {
                        bVar.a(requestModel, null);
                    } else if (requestStrategy2 == RequestStrategy.TRANSIENT) {
                        bVar.getClass();
                        Intrinsics.checkNotNullParameter(requestModel, "requestModel");
                        bVar.c(requestModel, bVar.f8288h.a(null, bVar.f8287g));
                    }
                    cVar.b(new p035c3.a(list));
                }
            }
        }
    }
}
