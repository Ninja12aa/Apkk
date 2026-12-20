package androidx.camera.camera2.pipe;

import E.C;
import E.C0560a;
import E.C0564e;
import E.C0568i;
import E.C0575p;
import E.G;
import E.InterfaceC0563d;
import E.InterfaceC0571l;
import E.N;
import E.z;
import android.hardware.camera2.params.MeteringRectangle;
import android.os.Build;
import androidx.camera.camera2.pipe.compat.C1410z0;
import com.medallia.digital.mobilesdk.C2606t1;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.collections.EmptyList;
import p174kotlin.collections.I;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p316te.C3304t;

/* JADX INFO: compiled from: CameraGraph.kt */
/* JADX INFO: loaded from: classes.dex */
public interface CameraGraph extends androidx.camera.camera2.pipe.d<e>, InterfaceC0571l {

    /* JADX INFO: compiled from: CameraGraph.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001\bB\u001b\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Landroidx/camera/camera2/pipe/CameraGraph$RepeatingRequestRequirementsBeforeCapture;", "", "LZc/x;", "repeatingFramesToComplete", "Landroidx/camera/camera2/pipe/CameraGraph$RepeatingRequestRequirementsBeforeCapture$CompletionBehavior;", "completionBehavior", "<init>", "(ILandroidx/camera/camera2/pipe/CameraGraph$RepeatingRequestRequirementsBeforeCapture$CompletionBehavior;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "CompletionBehavior", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class RepeatingRequestRequirementsBeforeCapture {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f12440a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        public final CompletionBehavior f12441b;

        /* JADX INFO: compiled from: CameraGraph.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Landroidx/camera/camera2/pipe/CameraGraph$RepeatingRequestRequirementsBeforeCapture$CompletionBehavior;", "", "<init>", "(Ljava/lang/String;I)V", "AT_LEAST", "EXACT", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public enum CompletionBehavior {
            AT_LEAST,
            EXACT;

            private static final /* synthetic */ p092fd.a $ENTRIES = p092fd.b.a(values());

            @NotNull
            public static p092fd.a<CompletionBehavior> getEntries() {
                return $ENTRIES;
            }
        }

        private RepeatingRequestRequirementsBeforeCapture(int i10, CompletionBehavior completionBehavior) {
            Intrinsics.checkNotNullParameter(completionBehavior, "completionBehavior");
            this.f12440a = i10;
            this.f12441b = completionBehavior;
        }

        public /* synthetic */ RepeatingRequestRequirementsBeforeCapture(int i10, CompletionBehavior completionBehavior, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this((i11 & 1) != 0 ? 0 : i10, (i11 & 2) != 0 ? CompletionBehavior.AT_LEAST : completionBehavior, null);
        }

        public /* synthetic */ RepeatingRequestRequirementsBeforeCapture(int i10, CompletionBehavior completionBehavior, DefaultConstructorMarker defaultConstructorMarker) {
            this(i10, completionBehavior);
        }
    }

    /* JADX INFO: compiled from: CameraGraph.kt */
    @Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B\u0089\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0004\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0004\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\u0014\b\u0002\u0010\u000e\u001a\u000e\u0012\u0002\b\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00010\r\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u000b\u0012\u0014\b\u0002\u0010\u0012\u001a\u000e\u0012\u0002\b\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00010\r\u0012\u000e\b\u0002\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0004\u0012\u000e\b\u0002\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u0004\u0012\u0014\b\u0002\u0010\u0017\u001a\u000e\u0012\u0002\b\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00010\r\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0018\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001a\u0012\b\b\u0002\u0010\u001d\u001a\u00020\u001c\u0012\b\b\u0002\u0010\u001f\u001a\u00020\u001e\u0012\n\b\u0002\u0010!\u001a\u0004\u0018\u00010 ¢\u0006\u0004\b\"\u0010#¨\u0006$"}, d2 = {"Landroidx/camera/camera2/pipe/CameraGraph$a;", "", "LE/p;", "camera", "", "Landroidx/camera/camera2/pipe/k$a;", "streams", "exclusiveStreamGroups", "Landroidx/camera/camera2/pipe/p$a;", "input", "postviewStream", "LE/N;", "sessionTemplate", "", "sessionParameters", "Landroidx/camera/camera2/pipe/CameraGraph$d;", "sessionMode", "defaultTemplate", "defaultParameters", "Landroidx/camera/camera2/pipe/t$a;", "defaultListeners", "LE/C;", "graphStateListeners", "requiredParameters", "LE/e;", "cameraBackendId", "LE/d;", "customCameraBackend", "Landroidx/camera/camera2/pipe/r;", "metadataTransform", "Landroidx/camera/camera2/pipe/CameraGraph$c;", "flags", "LE/i;", "sessionColorSpace", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/List;Landroidx/camera/camera2/pipe/k$a;ILjava/util/Map;IILjava/util/Map;Ljava/util/List;Ljava/util/List;Ljava/util/Map;Ljava/lang/String;LE/d;Landroidx/camera/camera2/pipe/r;Landroidx/camera/camera2/pipe/CameraGraph$c;Ljava/lang/String;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final String f12442a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        public final List<k.a> f12443b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @NotNull
        public final List<List<k.a>> f12444c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @Nullable
        public final List<p.a> f12445d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @Nullable
        public final k.a f12446e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f12447f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        @NotNull
        public final Map<?, Object> f12448g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final int f12449h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final int f12450i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        @NotNull
        public final Map<?, Object> f12451j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        @NotNull
        public final List<t.a> f12452k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        @NotNull
        public final List<C> f12453l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        @NotNull
        public final Map<?, Object> f12454m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        @Nullable
        public final String f12455n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        @Nullable
        public final InterfaceC0563d f12456o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        @NotNull
        public final r f12457p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        @NotNull
        public final c f12458q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        @Nullable
        public final String f12459r;

        /* JADX WARN: Multi-variable type inference failed */
        private a(String camera, List<k.a> streams, List<? extends List<k.a>> exclusiveStreamGroups, List<p.a> list, k.a aVar, int i10, Map<?, ? extends Object> sessionParameters, int i11, int i12, Map<?, ? extends Object> defaultParameters, List<? extends t.a> defaultListeners, List<? extends C> graphStateListeners, Map<?, ? extends Object> requiredParameters, String str, InterfaceC0563d interfaceC0563d, r metadataTransform, c flags, String str2) {
            Intrinsics.checkNotNullParameter(camera, "camera");
            Intrinsics.checkNotNullParameter(streams, "streams");
            Intrinsics.checkNotNullParameter(exclusiveStreamGroups, "exclusiveStreamGroups");
            Intrinsics.checkNotNullParameter(sessionParameters, "sessionParameters");
            Intrinsics.checkNotNullParameter(defaultParameters, "defaultParameters");
            Intrinsics.checkNotNullParameter(defaultListeners, "defaultListeners");
            Intrinsics.checkNotNullParameter(graphStateListeners, "graphStateListeners");
            Intrinsics.checkNotNullParameter(requiredParameters, "requiredParameters");
            Intrinsics.checkNotNullParameter(metadataTransform, "metadataTransform");
            Intrinsics.checkNotNullParameter(flags, "flags");
            this.f12442a = camera;
            this.f12443b = streams;
            this.f12444c = exclusiveStreamGroups;
            this.f12445d = list;
            this.f12446e = aVar;
            this.f12447f = i10;
            this.f12448g = sessionParameters;
            this.f12449h = i11;
            this.f12450i = i12;
            this.f12451j = defaultParameters;
            this.f12452k = defaultListeners;
            this.f12453l = graphStateListeners;
            this.f12454m = requiredParameters;
            this.f12455n = str;
            this.f12456o = interfaceC0563d;
            this.f12457p = metadataTransform;
            this.f12458q = flags;
            this.f12459r = str2;
            if (str != null && interfaceC0563d != null) {
                throw new IllegalStateException("Setting both cameraBackendId and customCameraBackend is not supported.");
            }
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public a(String str, List list, List list2, List list3, k.a aVar, int i10, Map map, int i11, int i12, Map map2, List list4, List list5, Map map3, String str2, InterfaceC0563d interfaceC0563d, r rVar, c cVar, String str3, int i13, DefaultConstructorMarker defaultConstructorMarker) {
            int i14;
            List list6 = (i13 & 4) != 0 ? EmptyList.f31207a : list2;
            List list7 = (i13 & 8) != 0 ? null : list3;
            k.a aVar2 = (i13 & 16) != 0 ? null : aVar;
            int i15 = (i13 & 32) != 0 ? 1 : i10;
            Map mapF = (i13 & 64) != 0 ? I.f() : map;
            if ((i13 & 128) != 0) {
                d.f12474b.getClass();
                i14 = 0;
            } else {
                i14 = i11;
            }
            this(str, list, list6, list7, aVar2, i15, mapF, i14, (i13 & 256) != 0 ? 1 : i12, (i13 & 512) != 0 ? I.f() : map2, (i13 & 1024) != 0 ? EmptyList.f31207a : list4, (i13 & 2048) != 0 ? EmptyList.f31207a : list5, (i13 & 4096) != 0 ? I.f() : map3, (i13 & Segment.SIZE) != 0 ? null : str2, (i13 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? null : interfaceC0563d, (32768 & i13) != 0 ? new r(0, 0, null, 7, null) : rVar, (65536 & i13) != 0 ? new c(false, false, null, null, 0, false, false, false, C2606t1.f25309c, null) : cVar, (i13 & 131072) != 0 ? null : str3, null);
        }

        public /* synthetic */ a(String str, List list, List list2, List list3, k.a aVar, int i10, Map map, int i11, int i12, Map map2, List list4, List list5, Map map3, String str2, InterfaceC0563d interfaceC0563d, r rVar, c cVar, String str3, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, list, list2, list3, aVar, i10, map, i11, i12, map2, list4, list5, map3, str2, interfaceC0563d, rVar, cVar, str3);
        }

        /* JADX WARN: Code duplicated, block: B:49:0x009d  */
        /* JADX WARN: Code duplicated, block: B:68:0x00d4  */
        public final boolean equals(@Nullable Object obj) {
            boolean zEquals;
            boolean zEquals2;
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            String str = aVar.f12442a;
            int i10 = C0575p.f1441b;
            if (!Intrinsics.a(this.f12442a, str) || !Intrinsics.a(this.f12443b, aVar.f12443b) || !Intrinsics.a(this.f12444c, aVar.f12444c) || !Intrinsics.a(this.f12445d, aVar.f12445d) || !Intrinsics.a(this.f12446e, aVar.f12446e) || this.f12447f != aVar.f12447f || !Intrinsics.a(this.f12448g, aVar.f12448g) || !d.a(this.f12449h, aVar.f12449h) || this.f12450i != aVar.f12450i || !Intrinsics.a(this.f12451j, aVar.f12451j) || !Intrinsics.a(this.f12452k, aVar.f12452k) || !Intrinsics.a(this.f12453l, aVar.f12453l) || !Intrinsics.a(this.f12454m, aVar.f12454m)) {
                return false;
            }
            String str2 = this.f12455n;
            String str3 = aVar.f12455n;
            if (str2 == null) {
                if (str3 == null) {
                    zEquals = true;
                } else {
                    zEquals = false;
                }
            } else if (str3 == null) {
                zEquals = false;
            } else {
                zEquals = str2.equals(str3);
            }
            if (!zEquals || !Intrinsics.a(this.f12456o, aVar.f12456o) || !Intrinsics.a(this.f12457p, aVar.f12457p) || !Intrinsics.a(this.f12458q, aVar.f12458q)) {
                return false;
            }
            String str4 = this.f12459r;
            String str5 = aVar.f12459r;
            if (str4 == null) {
                if (str5 == null) {
                    zEquals2 = true;
                } else {
                    zEquals2 = false;
                }
            } else if (str5 == null) {
                zEquals2 = false;
            } else {
                String str6 = C0568i.f1399b;
                zEquals2 = str4.equals(str5);
            }
            return zEquals2;
        }

        public final int hashCode() {
            int i10 = C0575p.f1441b;
            int iH = Dc.a.h(Dc.a.h(this.f12442a.hashCode() * 31, 31, this.f12443b), 31, this.f12444c);
            int iHashCode = 0;
            List<p.a> list = this.f12445d;
            int iHashCode2 = (iH + (list == null ? 0 : list.hashCode())) * 31;
            k.a aVar = this.f12446e;
            int iC = z.c(this.f12448g, p183l7.h.e(this.f12447f, (iHashCode2 + (aVar == null ? 0 : aVar.hashCode())) * 31, 31), 31);
            d.a aVar2 = d.f12474b;
            int iC2 = z.c(this.f12454m, Dc.a.h(Dc.a.h(z.c(this.f12451j, p183l7.h.e(this.f12450i, p183l7.h.e(this.f12449h, iC, 31), 31), 31), 31, this.f12452k), 31, this.f12453l), 31);
            String str = this.f12455n;
            int iHashCode3 = (iC2 + (str == null ? 0 : str.hashCode())) * 31;
            InterfaceC0563d interfaceC0563d = this.f12456o;
            int iHashCode4 = (this.f12458q.hashCode() + ((this.f12457p.hashCode() + ((iHashCode3 + (interfaceC0563d == null ? 0 : interfaceC0563d.hashCode())) * 31)) * 31)) * 31;
            String str2 = this.f12459r;
            if (str2 != null) {
                String str3 = C0568i.f1399b;
                iHashCode = str2.hashCode();
            }
            return iHashCode4 + iHashCode;
        }

        @NotNull
        public final String toString() {
            StringBuilder sb2 = new StringBuilder("Config(camera=");
            sb2.append((Object) C0575p.c(this.f12442a));
            sb2.append(", streams=");
            sb2.append(this.f12443b);
            sb2.append(", exclusiveStreamGroups=");
            sb2.append(this.f12444c);
            sb2.append(", input=");
            sb2.append(this.f12445d);
            sb2.append(", postviewStream=");
            sb2.append(this.f12446e);
            sb2.append(", sessionTemplate=");
            sb2.append((Object) N.c(this.f12447f));
            sb2.append(", sessionParameters=");
            sb2.append(this.f12448g);
            sb2.append(", sessionMode=");
            sb2.append((Object) d.b(this.f12449h));
            sb2.append(", defaultTemplate=");
            sb2.append((Object) N.c(this.f12450i));
            sb2.append(", defaultParameters=");
            sb2.append(this.f12451j);
            sb2.append(", defaultListeners=");
            sb2.append(this.f12452k);
            sb2.append(", graphStateListeners=");
            sb2.append(this.f12453l);
            sb2.append(", requiredParameters=");
            sb2.append(this.f12454m);
            sb2.append(", cameraBackendId=");
            String str = this.f12455n;
            sb2.append((Object) (str == null ? "null" : C0564e.b(str)));
            sb2.append(", customCameraBackend=");
            sb2.append(this.f12456o);
            sb2.append(", metadataTransform=");
            sb2.append(this.f12457p);
            sb2.append(", flags=");
            sb2.append(this.f12458q);
            sb2.append(", sessionColorSpace=");
            String str2 = this.f12459r;
            sb2.append((Object) (str2 != null ? C0568i.b(str2) : "null"));
            sb2.append(')');
            return sb2.toString();
        }
    }

    /* JADX INFO: compiled from: CameraGraph.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/camera/camera2/pipe/CameraGraph$b;", "", "<init>", "()V", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public static final b f12460a = new b();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        public static final MeteringRectangle[] f12461b = {new MeteringRectangle(0, 0, 0, 0, 0)};

        private b() {
        }
    }

    /* JADX INFO: compiled from: CameraGraph.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u000fBY\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0002\u0012\b\b\u0002\u0010\f\u001a\u00020\u0002¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u0010"}, d2 = {"Landroidx/camera/camera2/pipe/CameraGraph$c;", "", "", "configureBlankSessionOnStop", "abortCapturesOnStop", "Landroidx/camera/camera2/pipe/CameraGraph$RepeatingRequestRequirementsBeforeCapture;", "awaitRepeatingRequestBeforeCapture", "awaitRepeatingRequestOnDisconnect", "Landroidx/camera/camera2/pipe/CameraGraph$c$a;", "finalizeSessionOnCloseBehavior", "closeCaptureSessionOnDisconnect", "closeCameraDeviceOnClose", "enableRestartDelays", "<init>", "(ZZLandroidx/camera/camera2/pipe/CameraGraph$RepeatingRequestRequirementsBeforeCapture;Ljava/lang/Boolean;IZZZLkotlin/jvm/internal/DefaultConstructorMarker;)V", "a", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final boolean f12462a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f12463b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @NotNull
        public final RepeatingRequestRequirementsBeforeCapture f12464c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @Nullable
        public final Boolean f12465d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f12466e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final boolean f12467f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final boolean f12468g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final boolean f12469h;

        /* JADX INFO: compiled from: CameraGraph.kt */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0087@\u0018\u00002\u00020\u0001:\u0001\u0002\u0088\u0001\u0003\u0092\u0001\u00020\u0004¨\u0006\u0005"}, d2 = {"Landroidx/camera/camera2/pipe/CameraGraph$c$a;", "", "a", "value", "", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class a {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            @NotNull
            public static final C0163a f12470b = new C0163a(null);

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public static final int f12471c = 1;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public static final int f12472d = 2;

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final int f12473a;

            /* JADX INFO: renamed from: androidx.camera.camera2.pipe.CameraGraph$c$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: CameraGraph.kt */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/camera/camera2/pipe/CameraGraph$c$a$a;", "", "<init>", "()V", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
            public static final class C0163a {
                private C0163a() {
                }

                public /* synthetic */ C0163a(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }
            }

            public final boolean equals(Object obj) {
                if (obj instanceof a) {
                    return this.f12473a == ((a) obj).f12473a;
                }
                return false;
            }

            public final int hashCode() {
                return Integer.hashCode(this.f12473a);
            }

            public final String toString() {
                return androidx.camera.camera2.pipe.internal.j.o(new StringBuilder("FinalizeSessionOnCloseBehavior(value="), this.f12473a, ')');
            }
        }

        private c(boolean z10, boolean z11, RepeatingRequestRequirementsBeforeCapture awaitRepeatingRequestBeforeCapture, Boolean bool, int i10, boolean z12, boolean z13, boolean z14) {
            Intrinsics.checkNotNullParameter(awaitRepeatingRequestBeforeCapture, "awaitRepeatingRequestBeforeCapture");
            this.f12462a = z10;
            this.f12463b = z11;
            this.f12464c = awaitRepeatingRequestBeforeCapture;
            this.f12465d = bool;
            this.f12466e = i10;
            this.f12467f = z12;
            this.f12468g = z13;
            this.f12469h = z14;
        }

        /* JADX WARN: Code duplicated, block: B:42:0x0094  */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r8v7, types: [java.lang.Object, java.util.Map] */
        public c(boolean z10, boolean z11, RepeatingRequestRequirementsBeforeCapture repeatingRequestRequirementsBeforeCapture, Boolean bool, int i10, boolean z12, boolean z13, boolean z14, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            boolean z15;
            RepeatingRequestRequirementsBeforeCapture repeatingRequestRequirementsBeforeCapture2;
            int i12;
            Object[] objArr = 0;
            boolean z16 = (i11 & 1) != 0 ? false : z10;
            boolean z17 = true;
            if ((i11 & 2) != 0) {
                z15 = Build.VERSION.SDK_INT >= 30;
            } else {
                z15 = z11;
            }
            Object[] objArr2 = 0;
            Object[] objArr3 = 0;
            if ((i11 & 4) != 0) {
                repeatingRequestRequirementsBeforeCapture2 = new RepeatingRequestRequirementsBeforeCapture(objArr == true ? 1 : 0, objArr3 == true ? 1 : 0, 3, objArr2 == true ? 1 : 0);
            } else {
                repeatingRequestRequirementsBeforeCapture2 = repeatingRequestRequirementsBeforeCapture;
            }
            Boolean bool2 = (i11 & 8) == 0 ? bool : null;
            if ((i11 & 16) != 0) {
                a.f12470b.getClass();
                i12 = 0;
            } else {
                i12 = i10;
            }
            if ((i11 & 32) != 0) {
                C1410z0.f13118c.getClass();
                int i13 = Build.VERSION.SDK_INT;
                if (i13 > 27) {
                    String str = Build.HARDWARE;
                    if (!Intrinsics.a(str, "samsungexynos7870") && (!p174kotlin.text.n.j(str, "qcom", true) || i13 > 31)) {
                        ?? r10 = C1410z0.f13120e;
                        String BRAND = Build.BRAND;
                        Intrinsics.checkNotNullExpressionValue(BRAND, "BRAND");
                        Locale locale = Locale.ROOT;
                        String lowerCase = BRAND.toLowerCase(locale);
                        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                        Set set = (Set) r10.get(lowerCase);
                        if (set != null) {
                            String MODEL = Build.MODEL;
                            Intrinsics.checkNotNullExpressionValue(MODEL, "MODEL");
                            String lowerCase2 = MODEL.toLowerCase(locale);
                            Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                            if (!set.contains(lowerCase2)) {
                                z17 = false;
                            }
                        } else {
                            z17 = false;
                        }
                    }
                }
            } else {
                z17 = z12;
            }
            this(z16, z15, repeatingRequestRequirementsBeforeCapture2, bool2, i12, z17, (i11 & 64) != 0 ? false : z13, (i11 & 128) == 0 ? z14 : false, null);
        }

        public /* synthetic */ c(boolean z10, boolean z11, RepeatingRequestRequirementsBeforeCapture repeatingRequestRequirementsBeforeCapture, Boolean bool, int i10, boolean z12, boolean z13, boolean z14, DefaultConstructorMarker defaultConstructorMarker) {
            this(z10, z11, repeatingRequestRequirementsBeforeCapture, bool, i10, z12, z13, z14);
        }

        public final boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            if (this.f12462a != cVar.f12462a || this.f12463b != cVar.f12463b || !Intrinsics.a(this.f12464c, cVar.f12464c) || !Intrinsics.a(this.f12465d, cVar.f12465d)) {
                return false;
            }
            a.C0163a c0163a = a.f12470b;
            return this.f12466e == cVar.f12466e && this.f12467f == cVar.f12467f && this.f12468g == cVar.f12468g && this.f12469h == cVar.f12469h;
        }

        public final int hashCode() {
            int iHashCode = (this.f12464c.hashCode() + p183l7.h.f(Boolean.hashCode(this.f12462a) * 31, 31, this.f12463b)) * 31;
            Boolean bool = this.f12465d;
            int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
            a.C0163a c0163a = a.f12470b;
            return Boolean.hashCode(this.f12469h) + p183l7.h.f(p183l7.h.f(p183l7.h.e(this.f12466e, iHashCode2, 31), 31, this.f12467f), 31, this.f12468g);
        }

        @NotNull
        public final String toString() {
            StringBuilder sb2 = new StringBuilder("Flags(configureBlankSessionOnStop=");
            sb2.append(this.f12462a);
            sb2.append(", abortCapturesOnStop=");
            sb2.append(this.f12463b);
            sb2.append(", awaitRepeatingRequestBeforeCapture=");
            sb2.append(this.f12464c);
            sb2.append(", awaitRepeatingRequestOnDisconnect=");
            sb2.append(this.f12465d);
            sb2.append(", finalizeSessionOnCloseBehavior=");
            a.C0163a c0163a = a.f12470b;
            sb2.append((Object) ("FinalizeSessionOnCloseBehavior(value=" + this.f12466e + ')'));
            sb2.append(", closeCaptureSessionOnDisconnect=");
            sb2.append(this.f12467f);
            sb2.append(", closeCameraDeviceOnClose=");
            sb2.append(this.f12468g);
            sb2.append(", enableRestartDelays=");
            return p183l7.i.j(sb2, this.f12469h, ')');
        }
    }

    /* JADX INFO: compiled from: CameraGraph.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0087@\u0018\u00002\u00020\u0001:\u0001\u0002\u0088\u0001\u0003\u0092\u0001\u00020\u0004¨\u0006\u0005"}, d2 = {"Landroidx/camera/camera2/pipe/CameraGraph$d;", "", "a", "mode", "", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class d {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        public static final a f12474b = new a(null);

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final int f12475c = 1;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final int f12476d = 2;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f12477a;

        /* JADX INFO: compiled from: CameraGraph.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/camera/camera2/pipe/CameraGraph$d$a;", "", "<init>", "()V", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class a {
            private a() {
            }

            public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        public static final boolean a(int i10, int i11) {
            return i10 == i11;
        }

        public static String b(int i10) {
            return "OperatingMode(mode=" + i10 + ')';
        }

        public final boolean equals(Object obj) {
            if (obj instanceof d) {
                return this.f12477a == ((d) obj).f12477a;
            }
            return false;
        }

        public final int hashCode() {
            return Integer.hashCode(this.f12477a);
        }

        public final String toString() {
            return b(this.f12477a);
        }
    }

    /* JADX INFO: compiled from: CameraGraph.kt */
    public interface e extends InterfaceC0571l, AutoCloseable {
        static /* synthetic */ Object S0(e eVar, Boolean bool, Boolean bool2, long j10, p077ed.c cVar, int i10) {
            Boolean bool3 = Boolean.TRUE;
            Boolean bool4 = (i10 & 1) != 0 ? null : bool;
            Boolean bool5 = (i10 & 4) != 0 ? null : bool2;
            if ((i10 & 32) != 0) {
                j10 = 3000000000L;
            }
            return eVar.P(bool4, bool3, bool5, null, 60, j10);
        }

        @Nullable
        C3304t E0(boolean z10, boolean z11, int i10, long j10);

        void I0(@NotNull t tVar);

        @Nullable
        C3304t P(@Nullable Boolean bool, @Nullable Boolean bool2, @Nullable Boolean bool3, @Nullable Function1 function1, int i10, long j10);

        @Nullable
        C3304t U(boolean z10);

        @Nullable
        Object c1(@Nullable List list, @Nullable List list2, @Nullable List list3, @Nullable G g10, @Nullable G g11, @Nullable G g12, @Nullable C0560a c0560a, @Nullable Function1 function1, @Nullable Function1 function2, int i10, long j10, long j11, @NotNull p077ed.c cVar);

        void q(@NotNull List<t> list);

        void stopRepeating();
    }
}
