package androidx.work;

import android.net.Network;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public final class WorkerParameters {

    /* renamed from: a, reason: collision with root package name */
    private UUID f4966a;

    /* renamed from: b, reason: collision with root package name */
    private e f4967b;

    /* renamed from: c, reason: collision with root package name */
    private Set f4968c;

    /* renamed from: d, reason: collision with root package name */
    private a f4969d;

    /* renamed from: e, reason: collision with root package name */
    private int f4970e;

    /* renamed from: f, reason: collision with root package name */
    private Executor f4971f;

    /* renamed from: g, reason: collision with root package name */
    private j1.a f4972g;

    /* renamed from: h, reason: collision with root package name */
    private x f4973h;

    /* renamed from: i, reason: collision with root package name */
    private q f4974i;

    /* renamed from: j, reason: collision with root package name */
    private h f4975j;

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        public List f4976a = Collections.emptyList();

        /* renamed from: b, reason: collision with root package name */
        public List f4977b = Collections.emptyList();

        /* renamed from: c, reason: collision with root package name */
        public Network f4978c;
    }

    public WorkerParameters(UUID uuid, e eVar, Collection collection, a aVar, int i10, Executor executor, j1.a aVar2, x xVar, q qVar, h hVar) {
        this.f4966a = uuid;
        this.f4967b = eVar;
        this.f4968c = new HashSet(collection);
        this.f4969d = aVar;
        this.f4970e = i10;
        this.f4971f = executor;
        this.f4972g = aVar2;
        this.f4973h = xVar;
        this.f4974i = qVar;
        this.f4975j = hVar;
    }

    public Executor a() {
        return this.f4971f;
    }

    public h b() {
        return this.f4975j;
    }

    public UUID c() {
        return this.f4966a;
    }

    public e d() {
        return this.f4967b;
    }

    public Network e() {
        return this.f4969d.f4978c;
    }

    public q f() {
        return this.f4974i;
    }

    public int g() {
        return this.f4970e;
    }

    public Set h() {
        return this.f4968c;
    }

    public j1.a i() {
        return this.f4972g;
    }

    public List j() {
        return this.f4969d.f4976a;
    }

    public List k() {
        return this.f4969d.f4977b;
    }

    public x l() {
        return this.f4973h;
    }
}
