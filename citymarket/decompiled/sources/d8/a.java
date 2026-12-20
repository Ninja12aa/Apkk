package d8;

import aa.g;
import aa.k;
import aa.l;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import o9.t;

/* loaded from: classes3.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    private final LinkedList f26193a;

    /* renamed from: b, reason: collision with root package name */
    private final ExecutorService f26194b;

    /* renamed from: d8.a$a, reason: collision with other inner class name */
    public static final class C0189a {

        /* renamed from: a, reason: collision with root package name */
        private final boolean f26195a;

        /* renamed from: b, reason: collision with root package name */
        private final z9.a f26196b;

        public C0189a(boolean z10, z9.a aVar) {
            k.g(aVar, "function");
            this.f26195a = z10;
            this.f26196b = aVar;
        }

        public final boolean a() {
            return this.f26195a;
        }

        public final z9.a b() {
            return this.f26196b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C0189a)) {
                return false;
            }
            C0189a c0189a = (C0189a) obj;
            return this.f26195a == c0189a.f26195a && k.a(this.f26196b, c0189a.f26196b);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v1, types: [int] */
        /* JADX WARN: Type inference failed for: r0v4 */
        /* JADX WARN: Type inference failed for: r0v5 */
        public int hashCode() {
            boolean z10 = this.f26195a;
            ?? r02 = z10;
            if (z10) {
                r02 = 1;
            }
            int i10 = r02 * 31;
            z9.a aVar = this.f26196b;
            return i10 + (aVar != null ? aVar.hashCode() : 0);
        }

        public String toString() {
            return "Operation(cancellable=" + this.f26195a + ", function=" + this.f26196b + ")";
        }

        public /* synthetic */ C0189a(boolean z10, z9.a aVar, int i10, g gVar) {
            this((i10 & 1) != 0 ? false : z10, aVar);
        }
    }

    static final class b extends l implements z9.l {
        b() {
            super(1);
        }

        public final boolean a(Future future) {
            k.g(future, "it");
            return !a.this.e(future);
        }

        @Override // z9.l
        public /* bridge */ /* synthetic */ Object j(Object obj) {
            return Boolean.valueOf(a((Future) obj));
        }
    }

    static final class c implements Callable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ C0189a f26198a;

        c(C0189a c0189a) {
            this.f26198a = c0189a;
        }

        @Override // java.util.concurrent.Callable
        public final Object call() {
            return this.f26198a.b().b();
        }
    }

    public a(ExecutorService executorService) {
        k.g(executorService, "executor");
        this.f26194b = executorService;
        this.f26193a = new LinkedList();
    }

    private final void c() {
        t.w(this.f26193a, new b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean e(Future future) {
        return (future.isCancelled() || future.isDone()) ? false : true;
    }

    public final void b() {
        LinkedList linkedList = this.f26193a;
        ArrayList arrayList = new ArrayList();
        for (Object obj : linkedList) {
            if (e((Future) obj)) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((Future) it.next()).cancel(true);
        }
        this.f26193a.clear();
    }

    public final Future d(C0189a c0189a) {
        k.g(c0189a, "operation");
        Future submit = this.f26194b.submit(new c(c0189a));
        if (c0189a.a()) {
            this.f26193a.add(submit);
        }
        c();
        k.b(submit, "future");
        return submit;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* synthetic */ a(ExecutorService executorService, int i10, g gVar) {
        this(executorService);
        if ((i10 & 1) != 0) {
            executorService = Executors.newSingleThreadExecutor();
            k.b(executorService, "Executors.newSingleThreadExecutor()");
        }
    }
}
