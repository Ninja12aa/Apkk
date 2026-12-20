package androidx.camera.camera2.pipe;

import E.C0564e;
import E.C0575p;
import E.C0577s;
import E.InterfaceC0563d;
import E.InterfaceC0572m;
import E.J;
import android.content.Context;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraDevice;
import android.os.Handler;
import androidx.camera.camera2.impl.C1319i0;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.collections.EmptySet;
import p174kotlin.collections.I;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p316te.G;

/* JADX INFO: compiled from: CameraPipe.kt */
/* JADX INFO: loaded from: classes.dex */
public interface h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final d f13134a = d.f13143a;

    /* JADX INFO: compiled from: CameraPipe.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B5\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0014\b\u0002\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Landroidx/camera/camera2/pipe/h$a;", "", "Landroidx/camera/camera2/pipe/b;", "internalBackend", "LE/e;", "defaultBackend", "", "LE/d;", "cameraBackends", "<init>", "(Landroidx/camera/camera2/pipe/b;Ljava/lang/String;Ljava/util/Map;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @Nullable
        public final androidx.camera.camera2.pipe.b f13135a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Nullable
        public final String f13136b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @NotNull
        public final Map<C0564e, InterfaceC0563d> f13137c;

        /* JADX WARN: Multi-variable type inference failed */
        private a(androidx.camera.camera2.pipe.b bVar, String str, Map<C0564e, ? extends InterfaceC0563d> cameraBackends) {
            Intrinsics.checkNotNullParameter(cameraBackends, "cameraBackends");
            this.f13135a = bVar;
            this.f13136b = str;
            this.f13137c = cameraBackends;
            if (str != null) {
                if (cameraBackends.containsKey(str != null ? C0564e.a(str) : null)) {
                    return;
                }
                StringBuilder sb2 = new StringBuilder();
                sb2.append((Object) (str == null ? "null" : C0564e.b(str)));
                sb2.append(" does not exist in cameraBackends! Available backends are: ");
                sb2.append(cameraBackends.keySet());
                throw new IllegalStateException(sb2.toString().toString());
            }
        }

        public /* synthetic */ a(androidx.camera.camera2.pipe.b bVar, String str, Map map, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this((i10 & 1) != 0 ? null : bVar, (i10 & 2) != 0 ? null : str, (i10 & 4) != 0 ? I.f() : map, null);
        }

        public /* synthetic */ a(androidx.camera.camera2.pipe.b bVar, String str, Map map, DefaultConstructorMarker defaultConstructorMarker) {
            this(bVar, str, map);
        }
    }

    /* JADX INFO: compiled from: CameraPipe.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Landroidx/camera/camera2/pipe/h$b;", "", "Landroid/hardware/camera2/CameraDevice$StateCallback;", "cameraDeviceStateCallback", "Landroidx/camera/camera2/pipe/f$a;", "cameraCaptureSessionListener", "LG/g;", "cameraOpenRetryMaxTimeoutNs", "<init>", "(Landroid/hardware/camera2/CameraDevice$StateCallback;Landroidx/camera/camera2/pipe/f$a;LG/g;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @Nullable
        public final CameraDevice.StateCallback f13138a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Nullable
        public final androidx.camera.camera2.pipe.f.a f13139b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @Nullable
        public final G.g f13140c;

        private b(CameraDevice.StateCallback stateCallback, androidx.camera.camera2.pipe.f.a aVar, G.g gVar) {
            this.f13138a = stateCallback;
            this.f13139b = aVar;
            this.f13140c = gVar;
        }

        public /* synthetic */ b(CameraDevice.StateCallback stateCallback, androidx.camera.camera2.pipe.f.a aVar, G.g gVar, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this((i10 & 1) != 0 ? null : stateCallback, (i10 & 2) != 0 ? null : aVar, (i10 & 4) != 0 ? null : gVar, null);
        }

        public /* synthetic */ b(CameraDevice.StateCallback stateCallback, androidx.camera.camera2.pipe.f.a aVar, G.g gVar, DefaultConstructorMarker defaultConstructorMarker) {
            this(stateCallback, aVar, gVar);
        }

        public final boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return Intrinsics.a(this.f13138a, bVar.f13138a) && Intrinsics.a(this.f13139b, bVar.f13139b) && Intrinsics.a(this.f13140c, bVar.f13140c);
        }

        public final int hashCode() {
            CameraDevice.StateCallback stateCallback = this.f13138a;
            int iHashCode = (stateCallback == null ? 0 : stateCallback.hashCode()) * 31;
            androidx.camera.camera2.pipe.f.a aVar = this.f13139b;
            int iHashCode2 = (iHashCode + (aVar == null ? 0 : aVar.hashCode())) * 31;
            G.g gVar = this.f13140c;
            return iHashCode2 + (gVar != null ? Long.hashCode(gVar.f2337a) : 0);
        }

        @NotNull
        public final String toString() {
            return "CameraInteropConfig(cameraDeviceStateCallback=" + this.f13138a + ", cameraCaptureSessionListener=" + this.f13139b + ", cameraOpenRetryMaxTimeoutNs=" + this.f13140c + ')';
        }
    }

    /* JADX INFO: compiled from: CameraPipe.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B;\u0012\u0012\b\u0002\u0010\u0004\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00030\u0002\u0012\u001e\b\u0002\u0010\u0007\u001a\u0018\u0012\u0004\u0012\u00020\u0006\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00030\u00020\u0005¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Landroidx/camera/camera2/pipe/h$c;", "", "", "Landroid/hardware/camera2/CameraCharacteristics$Key;", "cacheBlocklist", "", "LE/p;", "cameraCacheBlocklist", "<init>", "(Ljava/util/Set;Ljava/util/Map;)V", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final Set<CameraCharacteristics.Key<?>> f13141a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        public final Map<C0575p, Set<CameraCharacteristics.Key<?>>> f13142b;

        public c() {
            this(null, null, 3, null);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public c(@NotNull Set<? extends CameraCharacteristics.Key<?>> cacheBlocklist, @NotNull Map<C0575p, ? extends Set<? extends CameraCharacteristics.Key<?>>> cameraCacheBlocklist) {
            Intrinsics.checkNotNullParameter(cacheBlocklist, "cacheBlocklist");
            Intrinsics.checkNotNullParameter(cameraCacheBlocklist, "cameraCacheBlocklist");
            this.f13141a = cacheBlocklist;
            this.f13142b = cameraCacheBlocklist;
        }

        public c(Set set, Map map, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this((i10 & 1) != 0 ? EmptySet.f31178a : set, (i10 & 2) != 0 ? I.f() : map);
        }
    }

    /* JADX INFO: compiled from: CameraPipe.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/camera/camera2/pipe/h$d;", "", "<init>", "()V", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ d f13143a = new d();

        private d() {
        }
    }

    /* JADX INFO: compiled from: CameraPipe.kt */
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001BY\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Landroidx/camera/camera2/pipe/h$e;", "", "Landroid/content/Context;", "appContext", "Landroidx/camera/camera2/pipe/h$g;", "threadConfig", "Landroidx/camera/camera2/pipe/h$c;", "cameraMetadataConfig", "Landroidx/camera/camera2/pipe/h$a;", "cameraBackendConfig", "Landroidx/camera/camera2/pipe/h$b;", "cameraInteropConfig", "Landroidx/camera/camera2/pipe/media/n;", "imageSources", "Landroidx/camera/camera2/pipe/h$f;", "flags", "LE/J;", "platformApiCompat", "<init>", "(Landroid/content/Context;Landroidx/camera/camera2/pipe/h$g;Landroidx/camera/camera2/pipe/h$c;Landroidx/camera/camera2/pipe/h$a;Landroidx/camera/camera2/pipe/h$b;Landroidx/camera/camera2/pipe/media/n;Landroidx/camera/camera2/pipe/h$f;LE/J;)V", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final Context f13144a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        public final g f13145b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @NotNull
        public final c f13146c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @NotNull
        public final a f13147d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @NotNull
        public final b f13148e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @Nullable
        public final androidx.camera.camera2.pipe.media.n f13149f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        @NotNull
        public final f f13150g;

        public e(@NotNull Context appContext, @NotNull g threadConfig, @NotNull c cameraMetadataConfig, @NotNull a cameraBackendConfig, @NotNull b cameraInteropConfig, @Nullable androidx.camera.camera2.pipe.media.n nVar, @NotNull f flags, @Nullable J j10) {
            Intrinsics.checkNotNullParameter(appContext, "appContext");
            Intrinsics.checkNotNullParameter(threadConfig, "threadConfig");
            Intrinsics.checkNotNullParameter(cameraMetadataConfig, "cameraMetadataConfig");
            Intrinsics.checkNotNullParameter(cameraBackendConfig, "cameraBackendConfig");
            Intrinsics.checkNotNullParameter(cameraInteropConfig, "cameraInteropConfig");
            Intrinsics.checkNotNullParameter(flags, "flags");
            this.f13144a = appContext;
            this.f13145b = threadConfig;
            this.f13146c = cameraMetadataConfig;
            this.f13147d = cameraBackendConfig;
            this.f13148e = cameraInteropConfig;
            this.f13149f = nVar;
            this.f13150g = flags;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public /* synthetic */ e(Context context, g gVar, c cVar, a aVar, b bVar, androidx.camera.camera2.pipe.media.n nVar, f fVar, J j10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            g gVar2;
            a aVar2;
            b bVar2;
            if ((i10 & 2) != 0) {
                gVar2 = new g(null, null, null, null, null, null, null, 127, null);
            } else {
                gVar2 = gVar;
            }
            Object[] objArr = 0;
            c cVar2 = (i10 & 4) != 0 ? new c(null, null, 3, null) : cVar;
            if ((i10 & 8) != 0) {
                aVar2 = new a(null, null, null, 7, null);
            } else {
                aVar2 = aVar;
            }
            if ((i10 & 16) != 0) {
                bVar2 = new b(null, null, null, 7, null);
            } else {
                bVar2 = bVar;
            }
            this(context, gVar2, cVar2, aVar2, bVar2, (i10 & 32) != 0 ? null : nVar, (i10 & 64) != 0 ? new f(false, 1, objArr == true ? 1 : 0) : fVar, (i10 & 128) == 0 ? j10 : null);
        }

        public final boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof e)) {
                return false;
            }
            e eVar = (e) obj;
            return Intrinsics.a(this.f13144a, eVar.f13144a) && Intrinsics.a(this.f13145b, eVar.f13145b) && Intrinsics.a(this.f13146c, eVar.f13146c) && Intrinsics.a(this.f13147d, eVar.f13147d) && Intrinsics.a(this.f13148e, eVar.f13148e) && Intrinsics.a(this.f13149f, eVar.f13149f) && Intrinsics.a(this.f13150g, eVar.f13150g) && Intrinsics.a(null, null);
        }

        public final int hashCode() {
            int iHashCode = (this.f13148e.hashCode() + ((this.f13147d.hashCode() + ((this.f13146c.hashCode() + ((this.f13145b.hashCode() + (this.f13144a.hashCode() * 31)) * 31)) * 31)) * 31)) * 31;
            androidx.camera.camera2.pipe.media.n nVar = this.f13149f;
            return p183l7.h.f((iHashCode + (nVar == null ? 0 : nVar.hashCode())) * 31, 31, this.f13150g.f13151a);
        }

        @NotNull
        public final String toString() {
            return "Config(appContext=" + this.f13144a + ", threadConfig=" + this.f13145b + ", cameraMetadataConfig=" + this.f13146c + ", cameraBackendConfig=" + this.f13147d + ", cameraInteropConfig=" + this.f13148e + ", imageSources=" + this.f13149f + ", flags=" + this.f13150g + ", platformApiCompat=null)";
        }
    }

    /* JADX INFO: compiled from: CameraPipe.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Landroidx/camera/camera2/pipe/h$f;", "", "", "strictModeEnabled", "<init>", "(Z)V", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final boolean f13151a;

        public f() {
            this(false, 1, null);
        }

        public f(boolean z10) {
            this.f13151a = z10;
        }

        public /* synthetic */ f(boolean z10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this((i10 & 1) != 0 ? false : z10);
        }

        public final boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof f) && this.f13151a == ((f) obj).f13151a;
        }

        public final int hashCode() {
            return Boolean.hashCode(this.f13151a);
        }

        @NotNull
        public final String toString() {
            return p183l7.i.j(new StringBuilder("Flags(strictModeEnabled="), this.f13151a, ')');
        }
    }

    /* JADX INFO: compiled from: CameraPipe.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001Ba\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Landroidx/camera/camera2/pipe/h$g;", "", "Ljava/util/concurrent/Executor;", "defaultLightweightExecutor", "defaultBackgroundExecutor", "defaultBlockingExecutor", "defaultCameraExecutor", "Landroid/os/Handler;", "defaultCameraHandler", "Lkotlin/Function0;", "defaultCameraHandlerFn", "Lte/G;", "testOnlyScope", "<init>", "(Ljava/util/concurrent/Executor;Ljava/util/concurrent/Executor;Ljava/util/concurrent/Executor;Ljava/util/concurrent/Executor;Landroid/os/Handler;Lkotlin/jvm/functions/Function0;Lte/G;)V", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @Nullable
        public final Executor f13152a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Nullable
        public final Executor f13153b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @Nullable
        public final Executor f13154c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @Nullable
        public final Executor f13155d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @Nullable
        public final Handler f13156e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @Nullable
        public final Function0<Handler> f13157f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        @Nullable
        public final G f13158g;

        public g() {
            this(null, null, null, null, null, null, null, 127, null);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public g(@Nullable Executor executor, @Nullable Executor executor2, @Nullable Executor executor3, @Nullable Executor executor4, @Nullable Handler handler, @Nullable Function0<? extends Handler> function0, @Nullable G g10) {
            this.f13152a = executor;
            this.f13153b = executor2;
            this.f13154c = executor3;
            this.f13155d = executor4;
            this.f13156e = handler;
            this.f13157f = function0;
            this.f13158g = g10;
        }

        public /* synthetic */ g(Executor executor, Executor executor2, Executor executor3, Executor executor4, Handler handler, Function0 function0, G g10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this((i10 & 1) != 0 ? null : executor, (i10 & 2) != 0 ? null : executor2, (i10 & 4) != 0 ? null : executor3, (i10 & 8) != 0 ? null : executor4, (i10 & 16) != 0 ? null : handler, (i10 & 32) != 0 ? null : function0, (i10 & 64) != 0 ? null : g10);
        }

        public final boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof g)) {
                return false;
            }
            g gVar = (g) obj;
            return Intrinsics.a(this.f13152a, gVar.f13152a) && Intrinsics.a(this.f13153b, gVar.f13153b) && Intrinsics.a(this.f13154c, gVar.f13154c) && Intrinsics.a(this.f13155d, gVar.f13155d) && Intrinsics.a(this.f13156e, gVar.f13156e) && Intrinsics.a(this.f13157f, gVar.f13157f) && Intrinsics.a(this.f13158g, gVar.f13158g);
        }

        public final int hashCode() {
            Executor executor = this.f13152a;
            int iHashCode = (executor == null ? 0 : executor.hashCode()) * 31;
            Executor executor2 = this.f13153b;
            int iHashCode2 = (iHashCode + (executor2 == null ? 0 : executor2.hashCode())) * 31;
            Executor executor3 = this.f13154c;
            int iHashCode3 = (iHashCode2 + (executor3 == null ? 0 : executor3.hashCode())) * 31;
            Executor executor4 = this.f13155d;
            int iHashCode4 = (iHashCode3 + (executor4 == null ? 0 : executor4.hashCode())) * 31;
            Handler handler = this.f13156e;
            int iHashCode5 = (iHashCode4 + (handler == null ? 0 : handler.hashCode())) * 31;
            Function0<Handler> function0 = this.f13157f;
            int iHashCode6 = (iHashCode5 + (function0 == null ? 0 : function0.hashCode())) * 31;
            G g10 = this.f13158g;
            return iHashCode6 + (g10 != null ? g10.hashCode() : 0);
        }

        @NotNull
        public final String toString() {
            return "ThreadConfig(defaultLightweightExecutor=" + this.f13152a + ", defaultBackgroundExecutor=" + this.f13153b + ", defaultBlockingExecutor=" + this.f13154c + ", defaultCameraExecutor=" + this.f13155d + ", defaultCameraHandler=" + this.f13156e + ", defaultCameraHandlerFn=" + this.f13157f + ", testOnlyScope=" + this.f13158g + ')';
        }
    }

    @NotNull
    InterfaceC0572m a();

    @NotNull
    CameraGraph b(@NotNull CameraGraph.a aVar);

    @Nullable
    Object c(@NotNull CameraGraph.a aVar, @NotNull C1319i0.a aVar2);

    @NotNull
    C0577s d();

    void shutdown();
}
