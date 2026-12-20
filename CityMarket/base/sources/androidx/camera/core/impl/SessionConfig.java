package androidx.camera.core.impl;

import O.AbstractC0961l;
import O.K;
import O.q0;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.params.InputConfiguration;
import android.media.MediaCodec;
import android.util.Range;
import android.util.Size;
import androidx.camera.core.F;
import androidx.camera.core.h0;
import androidx.camera.core.impl.SessionConfig;
import androidx.camera.core.l0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class SessionConfig {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final List<Integer> f13645j = Arrays.asList(1, 5, 3);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List<f> f13646a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final f f13647b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List<CameraDevice.StateCallback> f13648c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List<CameraCaptureSession.StateCallback> f13649d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final List<AbstractC0961l> f13650e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final d f13651f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final i f13652g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f13653h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final InputConfiguration f13654i;

    public enum SessionError {
        SESSION_ERROR_SURFACE_NEEDS_RESET,
        SESSION_ERROR_UNKNOWN
    }

    public static class a {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public c f13660f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public InputConfiguration f13661g;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public f f13663i;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final LinkedHashSet f13655a = new LinkedHashSet();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final i.a f13656b = new i.a();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final ArrayList f13657c = new ArrayList();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final ArrayList f13658d = new ArrayList();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final ArrayList f13659e = new ArrayList();

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f13662h = 0;
    }

    public static class b extends a {
        public static b d(v<?> vVar, Size size) {
            e eVarT = vVar.t();
            if (eVarT != null) {
                b bVar = new b();
                eVarT.a(size, vVar, bVar);
                return bVar;
            }
            throw new IllegalStateException("Implementation is missing option unpacker for " + vVar.y(vVar.toString()));
        }

        public final void a(Config config) {
            this.f13656b.c(config);
        }

        public final void b(K k10, F f10, int i10) {
            androidx.camera.core.impl.e.b bVarA = f.a(k10);
            if (f10 == null) {
                throw new NullPointerException("Null dynamicRange");
            }
            bVarA.f13709e = f10;
            bVarA.f13707c = Integer.valueOf(i10);
            this.f13655a.add(bVarA.a());
            this.f13656b.f13742a.add(k10);
        }

        public final SessionConfig c() {
            return new SessionConfig(new ArrayList(this.f13655a), new ArrayList(this.f13657c), new ArrayList(this.f13658d), new ArrayList(this.f13659e), this.f13656b.d(), this.f13660f, this.f13661g, this.f13662h, this.f13663i);
        }
    }

    public static final class c implements d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final AtomicBoolean f13664a = new AtomicBoolean(false);

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final d f13665b;

        public c(d dVar) {
            this.f13665b = dVar;
        }

        @Override // androidx.camera.core.impl.SessionConfig.d
        public final void a(SessionConfig sessionConfig, SessionError sessionError) {
            if (this.f13664a.get()) {
                return;
            }
            this.f13665b.a(sessionConfig, sessionError);
        }

        public final void b() {
            this.f13664a.set(true);
        }
    }

    public interface d {
        void a(SessionConfig sessionConfig, SessionError sessionError);
    }

    public interface e {
        void a(Size size, v<?> vVar, b bVar);
    }

    public static abstract class f {

        public static abstract class a {
        }

        public static androidx.camera.core.impl.e.b a(K k10) {
            androidx.camera.core.impl.e.b bVar = new androidx.camera.core.impl.e.b();
            if (k10 == null) {
                throw new NullPointerException("Null surface");
            }
            bVar.f13705a = k10;
            List<K> listEmptyList = Collections.emptyList();
            if (listEmptyList == null) {
                throw new NullPointerException("Null sharedSurfaces");
            }
            bVar.f13706b = listEmptyList;
            bVar.f13707c = -1;
            bVar.f13708d = -1;
            F f10 = F.f13462d;
            if (f10 == null) {
                throw new NullPointerException("Null dynamicRange");
            }
            bVar.f13709e = f10;
            return bVar;
        }

        public abstract F b();

        public abstract int c();

        public abstract String d();

        public abstract List<K> e();

        public abstract K f();

        public abstract int g();
    }

    public static final class g extends a {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final U.g f13666j = new U.g();

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public boolean f13667k = true;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public final StringBuilder f13668l = new StringBuilder();

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public boolean f13669m = false;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public final ArrayList f13670n = new ArrayList();

        public final void a(SessionConfig sessionConfig) {
            Map<String, Object> map;
            i iVar = sessionConfig.f13652g;
            int i10 = iVar.f13737c;
            i.a aVar = this.f13656b;
            if (i10 != -1) {
                this.f13669m = true;
                int i11 = aVar.f13744c;
                Integer numValueOf = Integer.valueOf(i10);
                List<Integer> list = SessionConfig.f13645j;
                if (list.indexOf(numValueOf) < list.indexOf(Integer.valueOf(i11))) {
                    i10 = i11;
                }
                aVar.f13744c = i10;
            }
            Range<Integer> rangeA = iVar.a();
            Range<Integer> range = u.f13788a;
            boolean zEquals = rangeA.equals(range);
            StringBuilder sb2 = this.f13668l;
            if (!zEquals) {
                q qVar = aVar.f13743b;
                androidx.camera.core.impl.d dVar = i.f13734j;
                if (((Range) qVar.e(dVar, range)).equals(range)) {
                    aVar.f13743b.s(dVar, rangeA);
                } else if (!((Range) aVar.f13743b.e(dVar, range)).equals(rangeA)) {
                    this.f13667k = false;
                    String str = "Different ExpectedFrameRateRange values; current = " + ((Range) aVar.f13743b.e(dVar, range)) + ", new = " + rangeA;
                    h0.b("ValidatingBuilder", str);
                    sb2.append(str);
                }
            }
            androidx.camera.core.impl.d dVar2 = v.f13846K;
            Config config = iVar.f13736b;
            Integer num = (Integer) config.e(dVar2, 0);
            Objects.requireNonNull(num);
            int iIntValue = num.intValue();
            if (iIntValue != 0) {
                aVar.getClass();
                if (iIntValue != 0) {
                    aVar.f13743b.s(dVar2, num);
                }
            }
            androidx.camera.core.impl.d dVar3 = v.f13847L;
            Integer num2 = (Integer) config.e(dVar3, 0);
            Objects.requireNonNull(num2);
            int iIntValue2 = num2.intValue();
            if (iIntValue2 != 0) {
                aVar.getClass();
                if (iIntValue2 != 0) {
                    aVar.f13743b.s(dVar3, num2);
                }
            }
            i iVar2 = sessionConfig.f13652g;
            q0 q0Var = iVar2.f13741g;
            Map<String, Object> map2 = aVar.f13748g.f5405a;
            if (map2 != null && (map = q0Var.f5405a) != null) {
                map2.putAll(map);
            }
            this.f13657c.addAll(sessionConfig.f13648c);
            this.f13658d.addAll(sessionConfig.f13649d);
            aVar.a(iVar2.f13739e);
            this.f13659e.addAll(sessionConfig.f13650e);
            d dVar4 = sessionConfig.f13651f;
            if (dVar4 != null) {
                this.f13670n.add(dVar4);
            }
            InputConfiguration inputConfiguration = sessionConfig.f13654i;
            if (inputConfiguration != null) {
                this.f13661g = inputConfiguration;
            }
            LinkedHashSet<f> linkedHashSet = this.f13655a;
            linkedHashSet.addAll(sessionConfig.f13646a);
            HashSet hashSet = aVar.f13742a;
            hashSet.addAll(Collections.unmodifiableList(iVar.f13735a));
            ArrayList arrayList = new ArrayList();
            for (f fVar : linkedHashSet) {
                arrayList.add(fVar.f());
                Iterator<K> it = fVar.e().iterator();
                while (it.hasNext()) {
                    arrayList.add(it.next());
                }
            }
            if (!arrayList.containsAll(hashSet)) {
                h0.a("ValidatingBuilder", "Invalid configuration due to capture request surfaces are not a subset of surfaces");
                this.f13667k = false;
                sb2.append("Invalid configuration due to capture request surfaces are not a subset of surfaces");
            }
            int i12 = this.f13662h;
            int i13 = sessionConfig.f13653h;
            if (i13 != i12 && i13 != 0 && i12 != 0) {
                h0.a("ValidatingBuilder", "Invalid configuration due to that two non-default session types are set");
                this.f13667k = false;
                sb2.append("Invalid configuration due to that two non-default session types are set");
            } else if (i13 != 0) {
                this.f13662h = i13;
            }
            f fVar2 = sessionConfig.f13647b;
            if (fVar2 != null) {
                f fVar3 = this.f13663i;
                if (fVar3 == fVar2 || fVar3 == null) {
                    this.f13663i = fVar2;
                } else {
                    h0.a("ValidatingBuilder", "Invalid configuration due to that two different postview output configs are set");
                    this.f13667k = false;
                    sb2.append("Invalid configuration due to that two different postview output configs are set");
                }
            }
            aVar.c(config);
        }

        /* JADX WARN: Code duplicated, block: B:33:0x009d  */
        /* JADX WARN: Code duplicated, block: B:38:0x00ba  */
        /* JADX WARN: Code duplicated, block: B:40:0x00bd A[EDGE_INSN: B:40:0x00bd->B:41:0x00ec BREAK  A[LOOP:0: B:16:0x0044->B:51:?]] */
        /* JADX WARN: Instruction removed from duplicated block: B:40:0x00bd, please report this as an issue */
        public final SessionConfig b() {
            androidx.camera.core.impl.d dVar;
            Range range;
            if (!this.f13667k) {
                throw new IllegalArgumentException("Unsupported session configuration combination");
            }
            ArrayList outputConfigs = new ArrayList(this.f13655a);
            final U.g gVar = this.f13666j;
            if (gVar.f8243a) {
                Collections.sort(outputConfigs, new Comparator() { // from class: U.f
                    @Override // java.util.Comparator
                    public final int compare(Object obj, Object obj2) {
                        int i10;
                        SessionConfig.f fVar = (SessionConfig.f) obj2;
                        gVar.getClass();
                        Class<?> cls = ((SessionConfig.f) obj).f().f5303j;
                        int i11 = 0;
                        if (cls == MediaCodec.class) {
                            i10 = 2;
                        } else {
                            i10 = (cls == l0.class || cls == p000a0.d.class) ? 0 : 1;
                        }
                        Class<?> cls2 = fVar.f().f5303j;
                        if (cls2 == MediaCodec.class) {
                            i11 = 2;
                        } else if (cls2 != l0.class && cls2 != p000a0.d.class) {
                            i11 = 1;
                        }
                        return i10 - i11;
                    }
                });
            }
            int i10 = this.f13662h;
            i.a repeatingConfigBuilder = this.f13656b;
            if (i10 == 1) {
                new S.e();
                Intrinsics.checkNotNullParameter(outputConfigs, "outputConfigs");
                Intrinsics.checkNotNullParameter(repeatingConfigBuilder, "repeatingConfigBuilder");
                if (outputConfigs.size() == 2 && !outputConfigs.isEmpty()) {
                    Iterator it = outputConfigs.iterator();
                    while (it.hasNext()) {
                        K kF = ((f) it.next()).f();
                        Intrinsics.checkNotNullExpressionValue(kF, "getSurface(...)");
                        if (Intrinsics.a(kF.f5303j, MediaCodec.class)) {
                            HashSet hashSet = repeatingConfigBuilder.f13742a;
                            Intrinsics.checkNotNullExpressionValue(hashSet, "getSurfaces(...)");
                            if (hashSet != null && hashSet.isEmpty()) {
                                q qVar = repeatingConfigBuilder.f13743b;
                                dVar = i.f13734j;
                                range = (Range) qVar.e(dVar, u.f13788a);
                                if (range != null) {
                                    break;
                                }
                                if (((Number) range.getUpper()).intValue() >= 120) {
                                    range = null;
                                } else {
                                    range = null;
                                }
                                if (range != null) {
                                    break;
                                }
                                Range range2 = new Range(30, range.getUpper());
                                h0.a("HighSpeedFpsModifier", "Modified high-speed FPS range from " + range + " to " + range2);
                                repeatingConfigBuilder.f13743b.s(dVar, range2);
                                break;
                            }
                            Iterator it2 = hashSet.iterator();
                            while (true) {
                                if (!it2.hasNext()) {
                                    q qVar2 = repeatingConfigBuilder.f13743b;
                                    dVar = i.f13734j;
                                    range = (Range) qVar2.e(dVar, u.f13788a);
                                    if (range != null) {
                                        break;
                                    }
                                    if (((Number) range.getUpper()).intValue() >= 120 || !Intrinsics.a(range.getLower(), range.getUpper())) {
                                        range = null;
                                    }
                                    if (range != null) {
                                        break;
                                    }
                                    Range range3 = new Range(30, range.getUpper());
                                    h0.a("HighSpeedFpsModifier", "Modified high-speed FPS range from " + range + " to " + range3);
                                    repeatingConfigBuilder.f13743b.s(dVar, range3);
                                    break;
                                }
                                K k10 = (K) it2.next();
                                Intrinsics.c(k10);
                                if (Intrinsics.a(k10.f5303j, MediaCodec.class)) {
                                    break;
                                }
                            }
                        }
                    }
                }
            }
            return new SessionConfig(outputConfigs, new ArrayList(this.f13657c), new ArrayList(this.f13658d), new ArrayList(this.f13659e), repeatingConfigBuilder.d(), !this.f13670n.isEmpty() ? new d() { // from class: O.k0
                @Override // androidx.camera.core.impl.SessionConfig.d
                public final void a(SessionConfig sessionConfig, SessionConfig.SessionError sessionError) {
                    Iterator it3 = this.f5382a.f13670n.iterator();
                    while (it3.hasNext()) {
                        ((SessionConfig.d) it3.next()).a(sessionConfig, sessionError);
                    }
                }
            } : null, this.f13661g, this.f13662h, this.f13663i);
        }

        public final boolean c() {
            return this.f13669m && this.f13667k;
        }
    }

    public SessionConfig(List<f> list, List<CameraDevice.StateCallback> list2, List<CameraCaptureSession.StateCallback> list3, List<AbstractC0961l> list4, i iVar, d dVar, InputConfiguration inputConfiguration, int i10, f fVar) {
        this.f13646a = list;
        this.f13648c = Collections.unmodifiableList(list2);
        this.f13649d = Collections.unmodifiableList(list3);
        this.f13650e = Collections.unmodifiableList(list4);
        this.f13651f = dVar;
        this.f13652g = iVar;
        this.f13654i = inputConfiguration;
        this.f13653h = i10;
        this.f13647b = fVar;
    }

    public static SessionConfig a() {
        return new SessionConfig(new ArrayList(), new ArrayList(0), new ArrayList(0), new ArrayList(0), new i.a().d(), null, null, 0, null);
    }

    public final List<K> b() {
        ArrayList arrayList = new ArrayList();
        for (f fVar : this.f13646a) {
            arrayList.add(fVar.f());
            Iterator<K> it = fVar.e().iterator();
            while (it.hasNext()) {
                arrayList.add(it.next());
            }
        }
        return Collections.unmodifiableList(arrayList);
    }
}
