package androidx.camera.core.impl;

import O.AbstractC0961l;
import O.InterfaceC0963n;
import O.K;
import O.Z;
import O.b0;
import O.q0;
import android.util.ArrayMap;
import android.util.Range;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: CaptureConfig.java */
/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final d f13732h = Config.a.a(Integer.TYPE, "camerax.core.captureConfig.rotation");

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final d f13733i = Config.a.a(Integer.class, "camerax.core.captureConfig.jpegQuality");

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final d f13734j = Config.a.a(Range.class, "camerax.core.captureConfig.resolvedFrameRate");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List<K> f13735a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Config f13736b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f13737c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f13738d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final List<AbstractC0961l> f13739e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f13740f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final q0 f13741g;

    /* JADX INFO: compiled from: CaptureConfig.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final HashSet f13742a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public q f13743b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f13744c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f13745d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final ArrayList f13746e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public boolean f13747f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final b0 f13748g;

        public a() {
            this.f13742a = new HashSet();
            this.f13743b = q.W();
            this.f13744c = -1;
            this.f13745d = false;
            this.f13746e = new ArrayList();
            this.f13747f = false;
            this.f13748g = b0.a();
        }

        private a(i iVar) {
            HashSet hashSet = new HashSet();
            this.f13742a = hashSet;
            this.f13743b = q.W();
            this.f13744c = -1;
            this.f13745d = false;
            ArrayList arrayList = new ArrayList();
            this.f13746e = arrayList;
            this.f13747f = false;
            this.f13748g = b0.a();
            hashSet.addAll(iVar.f13735a);
            this.f13743b = q.X(iVar.f13736b);
            this.f13744c = iVar.f13737c;
            arrayList.addAll(iVar.f13739e);
            this.f13747f = iVar.f13740f;
            this.f13748g = b0.b(iVar.f13741g);
            this.f13745d = iVar.f13738d;
        }

        public final void a(Collection<AbstractC0961l> collection) {
            Iterator<AbstractC0961l> it = collection.iterator();
            while (it.hasNext()) {
                b(it.next());
            }
        }

        public final void b(AbstractC0961l abstractC0961l) {
            ArrayList arrayList = this.f13746e;
            if (arrayList.contains(abstractC0961l)) {
                return;
            }
            arrayList.add(abstractC0961l);
        }

        public final void c(Config config) {
            for (Config.a<?> aVar : config.d()) {
                Object objE = this.f13743b.e(aVar, null);
                Object objA = config.a(aVar);
                if (objE instanceof Z) {
                    Z z10 = (Z) objA;
                    z10.getClass();
                    ((Z) objE).f5320a.addAll(Collections.unmodifiableList(new ArrayList(z10.f5320a)));
                } else {
                    if (objA instanceof Z) {
                        objA = ((Z) objA).clone();
                    }
                    this.f13743b.Y(aVar, config.f(aVar), objA);
                }
            }
        }

        public final i d() {
            ArrayList arrayList = new ArrayList(this.f13742a);
            r rVarV = r.V(this.f13743b);
            int i10 = this.f13744c;
            boolean z10 = this.f13745d;
            ArrayList arrayList2 = new ArrayList(this.f13746e);
            boolean z11 = this.f13747f;
            q0 q0Var = q0.f5404b;
            ArrayMap arrayMap = new ArrayMap();
            b0 b0Var = this.f13748g;
            for (String str : b0Var.f5405a.keySet()) {
                arrayMap.put(str, b0Var.f5405a.get(str));
            }
            return new i(arrayList, rVarV, i10, z10, arrayList2, z11, new q0(arrayMap), null);
        }
    }

    /* JADX INFO: compiled from: CaptureConfig.java */
    public interface b {
        void a(m mVar, a aVar);
    }

    public i(List<K> list, Config config, int i10, boolean z10, List<AbstractC0961l> list2, boolean z11, q0 q0Var, InterfaceC0963n interfaceC0963n) {
        this.f13735a = list;
        this.f13736b = config;
        this.f13737c = i10;
        this.f13739e = Collections.unmodifiableList(list2);
        this.f13740f = z11;
        this.f13741g = q0Var;
        this.f13738d = z10;
    }

    public final Range<Integer> a() {
        Range<Integer> range = (Range) this.f13736b.e(f13734j, u.f13788a);
        Objects.requireNonNull(range);
        return range;
    }
}
