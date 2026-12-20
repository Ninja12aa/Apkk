package p243p5;

import T5.e;
import android.content.Context;
import android.os.Looper;
import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.locks.ReentrantLock;
import p227o5.C3125b;
import p227o5.C3128e;
import p259q5.C3197i;
import p259q5.InterfaceC3189e;
import p259q5.InterfaceC3207n;
import p259q5.T;
import p259q5.U0;
import p275r5.C3236e;
import p275r5.C3247p;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
/* JADX INFO: loaded from: classes.dex */
@Deprecated
public abstract class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Set f34436a = Collections.newSetFromMap(new WeakHashMap());

    /* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
    @Deprecated
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final HashSet f34437a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final HashSet f34438b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f34439c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final String f34440d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final p080f0.a f34441e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final Context f34442f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final p080f0.a f34443g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final int f34444h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public Looper f34445i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final C3128e f34446j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final T5.b f34447k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public final ArrayList f34448l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public final ArrayList f34449m;

        public a(@NonNull Context context) {
            this.f34437a = new HashSet();
            this.f34438b = new HashSet();
            this.f34441e = new p080f0.a();
            this.f34443g = new p080f0.a();
            this.f34444h = -1;
            this.f34446j = C3128e.f33900e;
            this.f34447k = e.f7951a;
            this.f34448l = new ArrayList();
            this.f34449m = new ArrayList();
            this.f34442f = context;
            this.f34445i = context.getMainLooper();
            this.f34439c = context.getPackageName();
            this.f34440d = context.getClass().getName();
        }

        public a(@NonNull Context context, @NonNull b bVar, @NonNull c cVar) {
            this(context);
            C3247p.i(bVar, "Must provide a connected listener");
            this.f34448l.add(bVar);
            C3247p.i(cVar, "Must provide a connection failed listener");
            this.f34449m.add(cVar);
        }

        @NonNull
        public final void a(@NonNull p243p5.a aVar) {
            C3247p.i(aVar, "Api must not be null");
            this.f34443g.put(aVar, null);
            C3247p.i(aVar.f34404a, "Base client builder must not be null");
            List listEmptyList = Collections.emptyList();
            this.f34438b.addAll(listEmptyList);
            this.f34437a.addAll(listEmptyList);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @NonNull
        public final T b() {
            p080f0.a aVar = this.f34443g;
            boolean z10 = true;
            C3247p.a("must call addApi() to add at least one API", !aVar.isEmpty());
            T5.a aVar2 = T5.a.f7950b;
            p080f0.a aVar3 = this.f34443g;
            p243p5.a aVar4 = e.f7952b;
            if (aVar3.containsKey(aVar4)) {
                aVar2 = (T5.a) aVar3.get(aVar4);
            }
            C3236e c3236e = new C3236e(null, this.f34437a, this.f34441e, 0, null, this.f34439c, this.f34440d, aVar2, false);
            Map map = c3236e.f35556d;
            p080f0.a aVar5 = new p080f0.a();
            p080f0.a aVar6 = new p080f0.a();
            ArrayList arrayList = new ArrayList();
            for (p243p5.a aVar7 : (f0.a.c) aVar.keySet()) {
                V v10 = aVar.get(aVar7);
                boolean z11 = map.get(aVar7) != null ? z10 : false;
                aVar5.put(aVar7, Boolean.valueOf(z11));
                U0 u10 = new U0(aVar7, z11);
                arrayList.add(u10);
                p243p5.a.AbstractC0435a abstractC0435a = aVar7.f34404a;
                C3247p.h(abstractC0435a);
                p5.a.f fVarB = abstractC0435a.b(this.f34442f, this.f34445i, c3236e, v10, u10, u10);
                aVar6.put(aVar7.f34405b, fVarB);
                fVarB.getClass();
                z10 = true;
            }
            T t10 = new T(this.f34442f, new ReentrantLock(), this.f34445i, c3236e, this.f34446j, this.f34447k, aVar5, this.f34448l, this.f34449m, aVar6, this.f34444h, T.k(aVar6.values(), true), arrayList);
            Set set = h.f34436a;
            synchronized (set) {
                set.add(t10);
            }
            if (this.f34444h < 0) {
                return t10;
            }
            C3197i.c(null);
            throw null;
        }
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
    @Deprecated
    public interface b extends InterfaceC3189e {
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
    @Deprecated
    public interface c extends InterfaceC3207n {
    }

    @NonNull
    public abstract C3125b blockingConnect();

    public abstract void connect();

    @NonNull
    public <A extends p5.a.b, T extends com.google.android.gms.common.api.internal.a<? extends o, A>> T d(@NonNull T t10) {
        throw new UnsupportedOperationException();
    }

    public abstract void disconnect();

    @NonNull
    public p5.a.f e(@NonNull p5.a.g gVar) {
        throw new UnsupportedOperationException();
    }

    @NonNull
    public Looper f() {
        throw new UnsupportedOperationException();
    }

    public abstract boolean g();
}
