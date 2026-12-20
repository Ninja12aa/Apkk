package androidx.camera.camera2.pipe.compat;

import android.graphics.SurfaceTexture;
import android.hardware.camera2.params.OutputConfiguration;
import android.media.MediaCodec;
import android.media.MediaRecorder;
import android.os.Build;
import android.util.Log;
import android.util.Size;
import android.view.Surface;
import android.view.SurfaceHolder;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: androidx.camera.camera2.pipe.compat.s, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Configuration.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u0001:\u0001\fB)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000b¨\u0006\r"}, d2 = {"Landroidx/camera/camera2/pipe/compat/s;", "Landroidx/camera/camera2/pipe/compat/f1;", "Landroid/hardware/camera2/params/OutputConfiguration;", "output", "", "surfaceSharing", "", "maxSharedSurfaceCount", "LE/p;", "physicalCameraId", "<init>", "(Landroid/hardware/camera2/params/OutputConfiguration;ZILjava/lang/String;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "a", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C1395s implements InterfaceC1370f1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final a f13051b = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final OutputConfiguration f13052a;

    /* JADX INFO: renamed from: androidx.camera.camera2.pipe.compat.s$a */
    /* JADX INFO: compiled from: Configuration.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/camera/camera2/pipe/compat/s$a;", "", "<init>", "()V", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static C1395s a(a aVar, Surface surface, Integer num, androidx.camera.camera2.pipe.s.d dVar, androidx.camera.camera2.pipe.s.c cVar, androidx.camera.camera2.pipe.s.h hVar, androidx.camera.camera2.pipe.s.b bVar, androidx.camera.camera2.pipe.s.f fVar, List sensorPixelModes, Size size, boolean z10, int i10, String str, int i11) {
            androidx.camera.camera2.pipe.s.d outputType;
            Class klass;
            OutputConfiguration outputConfig;
            int maxSharedSurfaceCount;
            Integer num2 = (i11 & 2) != 0 ? null : num;
            if ((i11 & 4) != 0) {
                androidx.camera.camera2.pipe.s.d.f13383a.getClass();
                outputType = androidx.camera.camera2.pipe.s.d.f13384b;
            } else {
                outputType = dVar;
            }
            boolean z11 = (i11 & 512) != 0 ? false : z10;
            int i12 = (i11 & 1024) != 0 ? -1 : i10;
            aVar.getClass();
            Intrinsics.checkNotNullParameter(outputType, "outputType");
            Intrinsics.checkNotNullParameter(sensorPixelModes, "sensorPixelModes");
            androidx.camera.camera2.pipe.s.d.f13383a.getClass();
            if (!Intrinsics.a(outputType, androidx.camera.camera2.pipe.s.d.f13387e) || Build.VERSION.SDK_INT < 35) {
                androidx.camera.camera2.pipe.s.d dVar2 = androidx.camera.camera2.pipe.s.d.f13384b;
                if (!Intrinsics.a(outputType, dVar2)) {
                    int i13 = Build.VERSION.SDK_INT;
                    if (size == null) {
                        throw new IllegalStateException("Size must defined when creating a deferred OutputConfiguration.");
                    }
                    if (Intrinsics.a(outputType, androidx.camera.camera2.pipe.s.d.f13386d)) {
                        klass = SurfaceTexture.class;
                    } else if (Intrinsics.a(outputType, androidx.camera.camera2.pipe.s.d.f13385c)) {
                        klass = SurfaceHolder.class;
                    } else if (Intrinsics.a(outputType, androidx.camera.camera2.pipe.s.d.f13388f)) {
                        if (i13 < 35) {
                            throw new IllegalStateException("OutputType.MEDIA_CODEC requires API 35 or higher.");
                        }
                        klass = MediaCodec.class;
                    } else {
                        if (!Intrinsics.a(outputType, androidx.camera.camera2.pipe.s.d.f13389g)) {
                            throw new IllegalStateException("Unsupported OutputType: " + outputType);
                        }
                        if (i13 < 35) {
                            throw new IllegalStateException("OutputType.MEDIA_RECORDER requires API 35 or higher.");
                        }
                        klass = MediaRecorder.class;
                    }
                    int i14 = C1401v.f13074a;
                    Intrinsics.checkNotNullParameter(size, "size");
                    Intrinsics.checkNotNullParameter(klass, "klass");
                    outputConfig = new OutputConfiguration(size, klass);
                } else {
                    if (surface == null) {
                        Objects.toString(dVar2);
                        throw new IllegalStateException("non-null surface!");
                    }
                    try {
                        outputConfig = i12 != -1 ? new OutputConfiguration(i12, surface) : new OutputConfiguration(surface);
                    } catch (Throwable th) {
                        G.i.f2339a.getClass();
                        if (G.i.f2342d) {
                            Log.w("CXCP", "Failed to create an OutputConfiguration for " + surface + '!', th);
                        }
                        return null;
                    }
                }
            } else {
                if (num2 == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                if (size == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                int iIntValue = num2.intValue();
                int i15 = E.f12543a;
                Intrinsics.checkNotNullParameter(size, "surfaceSize");
                outputConfig = Bc.a.e(size, iIntValue);
            }
            if (z11) {
                int i16 = C1401v.f13074a;
                Intrinsics.checkNotNullParameter(outputConfig, "outputConfig");
                outputConfig.enableSurfaceSharing();
            }
            if (str != null) {
                int i17 = Build.VERSION.SDK_INT;
                if (i17 < 28) {
                    throw new IllegalStateException(p183l7.i.h("physicalCameraId is not supported on API ", i17, " (requires API 28)").toString());
                }
                if (i17 >= 28) {
                    int i18 = C1403w.f13083a;
                    Intrinsics.checkNotNullParameter(outputConfig, "outputConfig");
                    outputConfig.setPhysicalCameraId(str);
                }
            }
            if (cVar != null) {
                int i19 = Build.VERSION.SDK_INT;
                int i20 = cVar.f13382a;
                if (i19 >= 33) {
                    A a10 = A.f12482a;
                    Intrinsics.checkNotNullParameter(outputConfig, "outputConfig");
                    outputConfig.setMirrorMode(i20);
                } else {
                    androidx.camera.camera2.pipe.s.c.f13381b.getClass();
                    if (i20 != 0) {
                        G.i.f2339a.getClass();
                        if (G.i.f2342d) {
                            StringBuilder sbK = E.z.k(i19, "Cannot set mirrorMode to a non-default value on API ", ". This may result in unexpected behavior. Requested ");
                            sbK.append((Object) androidx.camera.camera2.pipe.s.c.b(i20));
                            Log.w("CXCP", sbK.toString());
                        }
                    }
                }
            }
            if (hVar != null) {
                int i21 = Build.VERSION.SDK_INT;
                int i22 = hVar.f13401a;
                if (i21 >= 33) {
                    A a11 = A.f12482a;
                    Intrinsics.checkNotNullParameter(outputConfig, "outputConfig");
                    outputConfig.setTimestampBase(i22);
                } else {
                    androidx.camera.camera2.pipe.s.h.f13398b.getClass();
                    if (i22 != 0) {
                        G.i.f2339a.getClass();
                        if (G.i.f2341c) {
                            StringBuilder sbK2 = E.z.k(i21, "The timestamp base on API ", " will default to TIMESTAMP_BASE_DEFAULT, with which the camera device adjusts timestamps based on the output target. Requested ");
                            sbK2.append((Object) androidx.camera.camera2.pipe.s.h.b(i22));
                            Log.i("CXCP", sbK2.toString());
                        }
                    }
                }
            }
            if (bVar != null) {
                int i23 = Build.VERSION.SDK_INT;
                long j10 = bVar.f13380a;
                if (i23 >= 33) {
                    A a12 = A.f12482a;
                    Intrinsics.checkNotNullParameter(outputConfig, "outputConfig");
                    outputConfig.setDynamicRangeProfile(j10);
                } else {
                    androidx.camera.camera2.pipe.s.b.f13378b.getClass();
                    if (j10 != androidx.camera.camera2.pipe.s.b.f13379c) {
                        G.i.f2339a.getClass();
                        if (G.i.f2342d) {
                            StringBuilder sbK3 = E.z.k(i23, "Cannot set dynamicRangeProfile to a non-default value on API ", ". This may result in unexpected behavior. Requested ");
                            sbK3.append((Object) androidx.camera.camera2.pipe.s.b.b(j10));
                            Log.w("CXCP", sbK3.toString());
                        }
                    }
                }
            }
            if (fVar != null && Build.VERSION.SDK_INT >= 33) {
                A a13 = A.f12482a;
                Intrinsics.checkNotNullParameter(outputConfig, "outputConfig");
                outputConfig.setStreamUseCase(fVar.f13394a);
            }
            if (!sensorPixelModes.isEmpty()) {
                int i24 = Build.VERSION.SDK_INT;
                if (i24 >= 31) {
                    Iterator it = sensorPixelModes.iterator();
                    while (it.hasNext()) {
                        int i25 = ((androidx.camera.camera2.pipe.s.e) it.next()).f13390a;
                        int i26 = C1409z.f13117a;
                        Intrinsics.checkNotNullParameter(outputConfig, "outputConfiguration");
                        outputConfig.addSensorPixelModeUsed(i25);
                    }
                } else {
                    G.i.f2339a.getClass();
                    if (G.i.f2342d) {
                        Log.w("CXCP", "Cannot add sensorPixelModeUsed value on API " + i24 + ". This may result in unexpected behavior. Requested " + sensorPixelModes);
                    }
                }
            }
            if (Build.VERSION.SDK_INT >= 28) {
                int i27 = C1403w.f13083a;
                Intrinsics.checkNotNullParameter(outputConfig, "outputConfig");
                maxSharedSurfaceCount = outputConfig.getMaxSharedSurfaceCount();
            } else {
                maxSharedSurfaceCount = 1;
            }
            return new C1395s(outputConfig, z11, maxSharedSurfaceCount, str, null);
        }
    }

    private C1395s(OutputConfiguration output, boolean z10, int i10, String str) {
        Intrinsics.checkNotNullParameter(output, "output");
        this.f13052a = output;
        output.getSurface();
    }

    public /* synthetic */ C1395s(OutputConfiguration outputConfiguration, boolean z10, int i10, String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(outputConfiguration, z10, i10, str);
    }

    @Override // E.U
    @Nullable
    public final <T> T l(@NotNull p174kotlin.reflect.c<T> type) {
        Intrinsics.checkNotNullParameter(type, "type");
        if (!Intrinsics.a(type, p174kotlin.jvm.internal.J.f31221a.b(OutputConfiguration.class))) {
            return null;
        }
        T t10 = (T) this.f13052a;
        Intrinsics.d(t10, "null cannot be cast to non-null type T of androidx.camera.camera2.pipe.compat.AndroidOutputConfiguration.unwrapAs");
        return t10;
    }

    @Override // androidx.camera.camera2.pipe.compat.InterfaceC1370f1
    public final void n(@NotNull Surface surface) {
        Intrinsics.checkNotNullParameter(surface, "surface");
        int i10 = C1401v.f13074a;
        OutputConfiguration outputConfig = this.f13052a;
        Intrinsics.checkNotNullParameter(outputConfig, "outputConfig");
        Intrinsics.checkNotNullParameter(surface, "surface");
        outputConfig.addSurface(surface);
    }

    @NotNull
    public final String toString() {
        return this.f13052a.toString();
    }
}
