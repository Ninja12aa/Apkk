package androidx.work;

import android.net.Network;
import androidx.work.impl.utils.taskexecutor.TaskExecutor;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class WorkerParameters {

    /* renamed from: a, reason: collision with root package name */
    private UUID f4936a;

    /* renamed from: b, reason: collision with root package name */
    private d f4937b;

    /* renamed from: c, reason: collision with root package name */
    private Set f4938c;

    /* renamed from: d, reason: collision with root package name */
    private a f4939d;

    /* renamed from: e, reason: collision with root package name */
    private int f4940e;

    /* renamed from: f, reason: collision with root package name */
    private Executor f4941f;

    /* renamed from: g, reason: collision with root package name */
    private TaskExecutor f4942g;

    /* renamed from: h, reason: collision with root package name */
    private r f4943h;

    /* renamed from: i, reason: collision with root package name */
    private ProgressUpdater f4944i;

    /* renamed from: j, reason: collision with root package name */
    private ForegroundUpdater f4945j;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a, reason: collision with root package name */
        public List f4946a;

        /* renamed from: b, reason: collision with root package name */
        public List f4947b;

        /* renamed from: c, reason: collision with root package name */
        public Network f4948c;

        public a() {
            List list = Collections.EMPTY_LIST;
            this.f4946a = list;
            this.f4947b = list;
        }
    }

    public WorkerParameters(UUID uuid, d dVar, Collection collection, a aVar, int i6, Executor executor, TaskExecutor taskExecutor, r rVar, ProgressUpdater progressUpdater, ForegroundUpdater foregroundUpdater) {
        this.f4936a = uuid;
        this.f4937b = dVar;
        this.f4938c = new HashSet(collection);
        this.f4939d = aVar;
        this.f4940e = i6;
        this.f4941f = executor;
        this.f4942g = taskExecutor;
        this.f4943h = rVar;
        this.f4944i = progressUpdater;
        this.f4945j = foregroundUpdater;
    }

    public Executor a() {
        return this.f4941f;
    }

    public ForegroundUpdater b() {
        return this.f4945j;
    }

    public UUID c() {
        return this.f4936a;
    }

    public d d() {
        return this.f4937b;
    }

    public Network e() {
        return this.f4939d.f4948c;
    }

    public ProgressUpdater f() {
        return this.f4944i;
    }

    public int g() {
        return this.f4940e;
    }

    public Set h() {
        return this.f4938c;
    }

    public TaskExecutor i() {
        return this.f4942g;
    }

    public List j() {
        return this.f4939d.f4946a;
    }

    public List k() {
        return this.f4939d.f4947b;
    }

    public r l() {
        return this.f4943h;
    }
}
