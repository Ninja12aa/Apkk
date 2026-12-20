package androidx.camera.camera2.impl;

import E.C0560a;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.params.MeteringRectangle;
import androidx.camera.core.impl.Config;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.Unit;

/* JADX INFO: compiled from: UseCaseCameraRequestControl.kt */
/* JADX INFO: loaded from: classes.dex */
public interface UseCaseCameraRequestControl {

    /* JADX INFO: compiled from: UseCaseCameraRequestControl.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Landroidx/camera/camera2/impl/UseCaseCameraRequestControl$Type;", "", "<init>", "(Ljava/lang/String;I)V", "SESSION_CONFIG", "DEFAULT", "CAMERA2_CAMERA_CONTROL", "camera-camera2"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum Type {
        SESSION_CONFIG,
        DEFAULT,
        CAMERA2_CAMERA_CONTROL;

        private static final /* synthetic */ p092fd.a $ENTRIES = p092fd.b.a(values());

        @NotNull
        public static p092fd.a<Type> getEntries() {
            return $ENTRIES;
        }
    }

    static p316te.M i(UseCaseCameraRequestControl useCaseCameraRequestControl, Map map) {
        return useCaseCameraRequestControl.d(map, Type.DEFAULT, V0.f11921b);
    }

    @NotNull
    p316te.M<E.O> a();

    @NotNull
    p316te.M<E.O> b(@Nullable List<MeteringRectangle> list, @Nullable List<MeteringRectangle> list2, @Nullable List<MeteringRectangle> list3);

    @NotNull
    p316te.M c(@NotNull Collection collection, boolean z10);

    void close();

    @NotNull
    p316te.M<Unit> d(@NotNull Map<CaptureRequest.Key<?>, ? extends Object> map, @NotNull Type type, @NotNull Config.OptionPriority optionPriority);

    @NotNull
    p316te.M<Unit> e(@NotNull List<? extends CaptureRequest.Key<?>> list, @NotNull Type type);

    @NotNull
    p316te.M<E.O> f(int i10);

    @NotNull
    p316te.M<E.O> g(@Nullable List<MeteringRectangle> list, @Nullable List<MeteringRectangle> list2, @Nullable List<MeteringRectangle> list3, @Nullable E.G g10, @Nullable E.G g11, @Nullable E.G g12, @Nullable C0560a c0560a, long j10);

    @NotNull
    List<p316te.M<Void>> h(@NotNull List<androidx.camera.core.impl.i> list, int i10, int i11, int i12);

    @NotNull
    p316te.M<Unit> j(@NotNull Map<CaptureRequest.Key<?>, ? extends Object> map, @NotNull Type type, @NotNull Config.OptionPriority optionPriority);

    @NotNull
    p316te.M<E.O> k();

    @NotNull
    p316te.M<Unit> l(@NotNull Config config, @NotNull Map<String, ? extends Object> map);

    @Nullable
    Object m(@NotNull p077ed.i iVar);
}
