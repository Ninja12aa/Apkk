package androidx.camera.camera2.pipe;

import E.C0575p;
import E.P;
import android.hardware.camera2.params.OutputConfiguration;
import android.os.Build;
import android.util.Size;
import androidx.camera.camera2.pipe.compat.A;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.collections.EmptyList;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Streams.kt */
/* JADX INFO: loaded from: classes.dex */
public interface s {

    /* JADX INFO: compiled from: Streams.kt */
    @Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0017\u0018\u0019\u001aBc\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012¢\u0006\u0004\b\u0015\u0010\u0016\u0082\u0001\u0003\u001b\u001c\u001d¨\u0006\u001e"}, d2 = {"Landroidx/camera/camera2/pipe/s$a;", "", "Landroid/util/Size;", "size", "LE/P;", "format", "LE/p;", "camera", "Landroidx/camera/camera2/pipe/s$c;", "mirrorMode", "Landroidx/camera/camera2/pipe/s$h;", "timestampBase", "Landroidx/camera/camera2/pipe/s$b;", "dynamicRangeProfile", "Landroidx/camera/camera2/pipe/s$f;", "streamUseCase", "Landroidx/camera/camera2/pipe/s$g;", "streamUseHint", "", "Landroidx/camera/camera2/pipe/s$e;", "sensorPixelModes", "<init>", "(Landroid/util/Size;ILjava/lang/String;Landroidx/camera/camera2/pipe/s$c;Landroidx/camera/camera2/pipe/s$h;Landroidx/camera/camera2/pipe/s$b;Landroidx/camera/camera2/pipe/s$f;Landroidx/camera/camera2/pipe/s$g;Ljava/util/List;)V", "a", "d", "c", "b", "Landroidx/camera/camera2/pipe/s$a$b;", "Landroidx/camera/camera2/pipe/s$a$c;", "Landroidx/camera/camera2/pipe/s$a$d;", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static abstract class a {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        @NotNull
        public static final C0177a f13366j = new C0177a(null);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final Size f13367a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f13368b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @Nullable
        public final String f13369c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @Nullable
        public final c f13370d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @Nullable
        public final h f13371e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @Nullable
        public final b f13372f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        @Nullable
        public final f f13373g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        @Nullable
        public final g f13374h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        @NotNull
        public final List<e> f13375i;

        /* JADX INFO: renamed from: androidx.camera.camera2.pipe.s$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Streams.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/camera/camera2/pipe/s$a$a;", "", "<init>", "()V", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class C0177a {
            private C0177a() {
            }

            public /* synthetic */ C0177a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public static a a(C0177a c0177a, Size size, int i10, String str, d dVar, c cVar, b bVar, f fVar, g gVar, int i11) {
                d outputType;
                if ((i11 & 8) != 0) {
                    d.f13383a.getClass();
                    outputType = d.f13384b;
                } else {
                    outputType = dVar;
                }
                b bVar2 = (i11 & 64) != 0 ? null : bVar;
                f fVar2 = (i11 & 128) != 0 ? null : fVar;
                g gVar2 = (i11 & 256) != 0 ? null : gVar;
                EmptyList sensorPixelModes = EmptyList.f31207a;
                c0177a.getClass();
                Intrinsics.checkNotNullParameter(size, "size");
                Intrinsics.checkNotNullParameter(outputType, "outputType");
                Intrinsics.checkNotNullParameter(sensorPixelModes, "sensorPixelModes");
                d.f13383a.getClass();
                h hVar = null;
                if (Intrinsics.a(outputType, d.f13386d) || Intrinsics.a(outputType, d.f13385c) || ((Intrinsics.a(outputType, d.f13388f) || Intrinsics.a(outputType, d.f13389g)) && Build.VERSION.SDK_INT >= 35)) {
                    return new c(size, i10, str, outputType, cVar, hVar, bVar2, fVar2, gVar2, sensorPixelModes, null);
                }
                if (Intrinsics.a(outputType, d.f13384b)) {
                    return new d(size, i10, str, cVar, hVar, bVar2, fVar2, gVar2, sensorPixelModes, null);
                }
                throw new IllegalStateException("Check failed.");
            }
        }

        /* JADX INFO: compiled from: Streams.kt */
        @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001BA\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Landroidx/camera/camera2/pipe/s$a$b;", "Landroidx/camera/camera2/pipe/s$a;", "Landroid/util/Size;", "size", "LE/P;", "format", "LE/p;", "camera", "Landroid/hardware/camera2/params/OutputConfiguration;", "output", "Landroidx/camera/camera2/pipe/s$g;", "streamUseHint", "", "Landroidx/camera/camera2/pipe/s$e;", "sensorPixelModes", "<init>", "(Landroid/util/Size;ILjava/lang/String;Landroid/hardware/camera2/params/OutputConfiguration;Landroidx/camera/camera2/pipe/s$g;Ljava/util/List;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class b extends a {

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            @NotNull
            public final OutputConfiguration f13376k;

            /* JADX WARN: Illegal instructions before constructor call */
            private b(Size size, int i10, String str, OutputConfiguration outputConfig, g gVar, List<e> sensorPixelModes) {
                Intrinsics.checkNotNullParameter(size, "size");
                Intrinsics.checkNotNullParameter(outputConfig, "output");
                Intrinsics.checkNotNullParameter(sensorPixelModes, "sensorPixelModes");
                A a10 = A.f12482a;
                Intrinsics.checkNotNullParameter(outputConfig, "outputConfig");
                c cVarA = c.a(outputConfig.getMirrorMode());
                Intrinsics.checkNotNullParameter(outputConfig, "outputConfig");
                h hVarA = h.a(outputConfig.getTimestampBase());
                Intrinsics.checkNotNullParameter(outputConfig, "outputConfig");
                b bVarA = b.a(outputConfig.getDynamicRangeProfile());
                Intrinsics.checkNotNullParameter(outputConfig, "outputConfig");
                super(size, i10, str, cVarA, hVarA, bVarA, f.a(outputConfig.getStreamUseCase()), gVar, sensorPixelModes, null);
                this.f13376k = outputConfig;
            }

            public /* synthetic */ b(Size size, int i10, String str, OutputConfiguration outputConfiguration, g gVar, List list, DefaultConstructorMarker defaultConstructorMarker) {
                this(size, i10, str, outputConfiguration, gVar, list);
            }
        }

        /* JADX INFO: compiled from: Streams.kt */
        @Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001Bi\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014¢\u0006\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Landroidx/camera/camera2/pipe/s$a$c;", "Landroidx/camera/camera2/pipe/s$a;", "Landroid/util/Size;", "size", "LE/P;", "format", "LE/p;", "camera", "Landroidx/camera/camera2/pipe/s$d;", "outputType", "Landroidx/camera/camera2/pipe/s$c;", "mirrorMode", "Landroidx/camera/camera2/pipe/s$h;", "timestampBase", "Landroidx/camera/camera2/pipe/s$b;", "dynamicRangeProfile", "Landroidx/camera/camera2/pipe/s$f;", "streamUseCase", "Landroidx/camera/camera2/pipe/s$g;", "streamUseHint", "", "Landroidx/camera/camera2/pipe/s$e;", "sensorPixelModes", "<init>", "(Landroid/util/Size;ILjava/lang/String;Landroidx/camera/camera2/pipe/s$d;Landroidx/camera/camera2/pipe/s$c;Landroidx/camera/camera2/pipe/s$h;Landroidx/camera/camera2/pipe/s$b;Landroidx/camera/camera2/pipe/s$f;Landroidx/camera/camera2/pipe/s$g;Ljava/util/List;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class c extends a {

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            @NotNull
            public final d f13377k;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            private c(Size size, int i10, String str, d outputType, c cVar, h hVar, b bVar, f fVar, g gVar, List<e> sensorPixelModes) {
                super(size, i10, str, cVar, hVar, bVar, fVar, gVar, sensorPixelModes, null);
                Intrinsics.checkNotNullParameter(size, "size");
                Intrinsics.checkNotNullParameter(outputType, "outputType");
                Intrinsics.checkNotNullParameter(sensorPixelModes, "sensorPixelModes");
                this.f13377k = outputType;
            }

            public /* synthetic */ c(Size size, int i10, String str, d dVar, c cVar, h hVar, b bVar, f fVar, g gVar, List list, DefaultConstructorMarker defaultConstructorMarker) {
                this(size, i10, str, dVar, cVar, hVar, bVar, fVar, gVar, list);
            }
        }

        /* JADX INFO: compiled from: Streams.kt */
        @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001Ba\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Landroidx/camera/camera2/pipe/s$a$d;", "Landroidx/camera/camera2/pipe/s$a;", "Landroid/util/Size;", "size", "LE/P;", "format", "LE/p;", "camera", "Landroidx/camera/camera2/pipe/s$c;", "mirrorMode", "Landroidx/camera/camera2/pipe/s$h;", "timestampBase", "Landroidx/camera/camera2/pipe/s$b;", "dynamicRangeProfile", "Landroidx/camera/camera2/pipe/s$f;", "streamUseCase", "Landroidx/camera/camera2/pipe/s$g;", "streamUseHint", "", "Landroidx/camera/camera2/pipe/s$e;", "sensorPixelModes", "<init>", "(Landroid/util/Size;ILjava/lang/String;Landroidx/camera/camera2/pipe/s$c;Landroidx/camera/camera2/pipe/s$h;Landroidx/camera/camera2/pipe/s$b;Landroidx/camera/camera2/pipe/s$f;Landroidx/camera/camera2/pipe/s$g;Ljava/util/List;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class d extends a {
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            private d(Size size, int i10, String str, c cVar, h hVar, b bVar, f fVar, g gVar, List<e> sensorPixelModes) {
                super(size, i10, str, cVar, hVar, bVar, fVar, gVar, sensorPixelModes, null);
                Intrinsics.checkNotNullParameter(size, "size");
                Intrinsics.checkNotNullParameter(sensorPixelModes, "sensorPixelModes");
            }

            public /* synthetic */ d(Size size, int i10, String str, c cVar, h hVar, b bVar, f fVar, g gVar, List list, DefaultConstructorMarker defaultConstructorMarker) {
                this(size, i10, str, cVar, hVar, bVar, fVar, gVar, list);
            }
        }

        private a(Size size, int i10, String str, c cVar, h hVar, b bVar, f fVar, g gVar, List<e> sensorPixelModes) {
            Intrinsics.checkNotNullParameter(size, "size");
            Intrinsics.checkNotNullParameter(sensorPixelModes, "sensorPixelModes");
            this.f13367a = size;
            this.f13368b = i10;
            this.f13369c = str;
            this.f13370d = cVar;
            this.f13371e = hVar;
            this.f13372f = bVar;
            this.f13373g = fVar;
            this.f13374h = gVar;
            this.f13375i = sensorPixelModes;
        }

        public /* synthetic */ a(Size size, int i10, String str, c cVar, h hVar, b bVar, f fVar, g gVar, List list, DefaultConstructorMarker defaultConstructorMarker) {
            this(size, i10, str, cVar, hVar, bVar, fVar, gVar, list);
        }

        @NotNull
        public final String toString() {
            StringBuilder sb2 = new StringBuilder("Config(size=");
            sb2.append(this.f13367a);
            sb2.append(", format=");
            sb2.append((Object) P.d(this.f13368b));
            sb2.append(", camera=");
            String str = this.f13369c;
            sb2.append((Object) (str == null ? "null" : C0575p.c(str)));
            sb2.append(", mirrorMode=");
            sb2.append(this.f13370d);
            sb2.append(", timestampBase=");
            sb2.append(this.f13371e);
            sb2.append(", dynamicRangeProfile=");
            sb2.append(this.f13372f);
            sb2.append(", streamUseCase=");
            sb2.append(this.f13373g);
            sb2.append(", streamUseHint=");
            sb2.append(this.f13374h);
            sb2.append(", sensorPixelModes=");
            sb2.append(this.f13375i);
            sb2.append(')');
            return sb2.toString();
        }
    }

    /* JADX INFO: compiled from: Streams.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\b\u0087@\u0018\u00002\u00020\u0001:\u0001\u0002\u0088\u0001\u0003\u0092\u0001\u00020\u0004¨\u0006\u0005"}, d2 = {"Landroidx/camera/camera2/pipe/s$b;", "", "a", "value", "", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        public static final a f13378b = new a(null);

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final long f13379c = 1;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f13380a;

        /* JADX INFO: compiled from: Streams.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/camera/camera2/pipe/s$b$a;", "", "<init>", "()V", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class a {
            private a() {
            }

            public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        private /* synthetic */ b(long j10) {
            this.f13380a = j10;
        }

        public static final /* synthetic */ b a(long j10) {
            return new b(j10);
        }

        public static String b(long j10) {
            return "DynamicRangeProfile(value=" + j10 + ')';
        }

        public final boolean equals(Object obj) {
            if (obj instanceof b) {
                return this.f13380a == ((b) obj).f13380a;
            }
            return false;
        }

        public final int hashCode() {
            return Long.hashCode(this.f13380a);
        }

        public final String toString() {
            return b(this.f13380a);
        }
    }

    /* JADX INFO: compiled from: Streams.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0087@\u0018\u00002\u00020\u0001:\u0001\u0002\u0088\u0001\u0003\u0092\u0001\u00020\u0004¨\u0006\u0005"}, d2 = {"Landroidx/camera/camera2/pipe/s$c;", "", "a", "value", "", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class c {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        public static final a f13381b = new a(null);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f13382a;

        /* JADX INFO: compiled from: Streams.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/camera/camera2/pipe/s$c$a;", "", "<init>", "()V", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class a {
            private a() {
            }

            public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        private /* synthetic */ c(int i10) {
            this.f13382a = i10;
        }

        public static final /* synthetic */ c a(int i10) {
            return new c(i10);
        }

        public static String b(int i10) {
            return "MirrorMode(value=" + i10 + ')';
        }

        public final boolean equals(Object obj) {
            if (obj instanceof c) {
                return this.f13382a == ((c) obj).f13382a;
            }
            return false;
        }

        public final int hashCode() {
            return Integer.hashCode(this.f13382a);
        }

        public final String toString() {
            return b(this.f13382a);
        }
    }

    /* JADX INFO: compiled from: Streams.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Landroidx/camera/camera2/pipe/s$d;", "", "<init>", "()V", "a", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public static final a f13383a = new a(null);

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        public static final d f13384b = new d();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @NotNull
        public static final d f13385c = new d();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @NotNull
        public static final d f13386d = new d();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @NotNull
        public static final d f13387e = new d();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @NotNull
        public static final d f13388f = new d();

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        @NotNull
        public static final d f13389g = new d();

        /* JADX INFO: compiled from: Streams.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/camera/camera2/pipe/s$d$a;", "", "<init>", "()V", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class a {
            private a() {
            }

            public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        private d() {
        }
    }

    /* JADX INFO: compiled from: Streams.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0087@\u0018\u00002\u00020\u0001:\u0001\u0002\u0088\u0001\u0003\u0092\u0001\u00020\u0004¨\u0006\u0005"}, d2 = {"Landroidx/camera/camera2/pipe/s$e;", "", "a", "value", "", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f13390a;

        /* JADX INFO: compiled from: Streams.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/camera/camera2/pipe/s$e$a;", "", "<init>", "()V", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class a {
            private a() {
            }

            public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        static {
            new a(null);
        }

        public final boolean equals(Object obj) {
            if (obj instanceof e) {
                return this.f13390a == ((e) obj).f13390a;
            }
            return false;
        }

        public final int hashCode() {
            return Integer.hashCode(this.f13390a);
        }

        public final String toString() {
            return androidx.camera.camera2.pipe.internal.j.o(new StringBuilder("SensorPixelMode(value="), this.f13390a, ')');
        }
    }

    /* JADX INFO: compiled from: Streams.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\b\u0087@\u0018\u00002\u00020\u0001:\u0001\u0002\u0088\u0001\u0003\u0092\u0001\u00020\u0004¨\u0006\u0005"}, d2 = {"Landroidx/camera/camera2/pipe/s$f;", "", "a", "value", "", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class f {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        public static final a f13391b = new a(null);

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final long f13392c = 1;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final long f13393d = 3;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f13394a;

        /* JADX INFO: compiled from: Streams.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/camera/camera2/pipe/s$f$a;", "", "<init>", "()V", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class a {
            private a() {
            }

            public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        private /* synthetic */ f(long j10) {
            this.f13394a = j10;
        }

        public static final /* synthetic */ f a(long j10) {
            return new f(j10);
        }

        public static final boolean b(long j10, long j11) {
            return j10 == j11;
        }

        public final boolean equals(Object obj) {
            if (obj instanceof f) {
                return this.f13394a == ((f) obj).f13394a;
            }
            return false;
        }

        public final int hashCode() {
            return Long.hashCode(this.f13394a);
        }

        public final String toString() {
            return "StreamUseCase(value=" + this.f13394a + ')';
        }
    }

    /* JADX INFO: compiled from: Streams.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\b\u0087@\u0018\u00002\u00020\u0001:\u0001\u0002\u0088\u0001\u0003\u0092\u0001\u00020\u0004¨\u0006\u0005"}, d2 = {"Landroidx/camera/camera2/pipe/s$g;", "", "a", "value", "", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class g {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        public static final a f13395b = new a(null);

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final long f13396c = 1;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f13397a;

        /* JADX INFO: compiled from: Streams.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/camera/camera2/pipe/s$g$a;", "", "<init>", "()V", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class a {
            private a() {
            }

            public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        private /* synthetic */ g(long j10) {
            this.f13397a = j10;
        }

        public static final /* synthetic */ g a(long j10) {
            return new g(j10);
        }

        public static final boolean b(long j10, long j11) {
            return j10 == j11;
        }

        public final boolean equals(Object obj) {
            if (obj instanceof g) {
                return this.f13397a == ((g) obj).f13397a;
            }
            return false;
        }

        public final int hashCode() {
            return Long.hashCode(this.f13397a);
        }

        public final String toString() {
            return "StreamUseHint(value=" + this.f13397a + ')';
        }
    }

    /* JADX INFO: compiled from: Streams.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0087@\u0018\u00002\u00020\u0001:\u0001\u0002\u0088\u0001\u0003\u0092\u0001\u00020\u0004¨\u0006\u0005"}, d2 = {"Landroidx/camera/camera2/pipe/s$h;", "", "a", "value", "", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class h {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        public static final a f13398b = new a(null);

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final int f13399c = 1;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final int f13400d = 3;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f13401a;

        /* JADX INFO: compiled from: Streams.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/camera/camera2/pipe/s$h$a;", "", "<init>", "()V", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class a {
            private a() {
            }

            public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        private /* synthetic */ h(int i10) {
            this.f13401a = i10;
        }

        public static final /* synthetic */ h a(int i10) {
            return new h(i10);
        }

        public static String b(int i10) {
            return "TimestampBase(value=" + i10 + ')';
        }

        public final boolean equals(Object obj) {
            if (obj instanceof h) {
                return this.f13401a == ((h) obj).f13401a;
            }
            return false;
        }

        public final int hashCode() {
            return Integer.hashCode(this.f13401a);
        }

        public final String toString() {
            return b(this.f13401a);
        }
    }

    int a();

    @NotNull
    String c();

    @NotNull
    Size g();

    @NotNull
    k h();

    @Nullable
    f i();

    @Nullable
    c j();

    @Nullable
    g k();

    @Nullable
    b l();

    @Nullable
    h m();

    @Nullable
    d n();

    default boolean o() {
        if (i() != null) {
            f fVarI = i();
            f.f13391b.getClass();
            if (!(fVarI == null ? false : f.b(fVarI.f13394a, 0L))) {
                f fVarI2 = i();
                if (!(fVarI2 == null ? false : f.b(fVarI2.f13394a, f.f13392c))) {
                    f fVarI3 = i();
                    if (!(fVarI3 == null ? false : f.b(fVarI3.f13394a, f.f13393d)) && k() != null) {
                        g gVarK = k();
                        g.f13395b.getClass();
                        if (!(gVarK == null ? false : g.b(gVarK.f13397a, 0L))) {
                            g gVarK2 = k();
                            if (!(gVarK2 == null ? false : g.b(gVarK2.f13397a, g.f13396c))) {
                                return false;
                            }
                        }
                    }
                }
            }
        }
        return true;
    }

    int p();
}
