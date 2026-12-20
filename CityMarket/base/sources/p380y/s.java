package p380y;

import android.graphics.Rect;
import androidx.camera.camera2.impl.UseCaseCameraRequestControl;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p316te.M;

/* JADX INFO: compiled from: ZoomCompat.kt */
/* JADX INFO: loaded from: classes.dex */
public interface s {

    /* JADX INFO: compiled from: ZoomCompat.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b'\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Ly/s$a;", "", "<init>", "()V", "a", "camera-camera2"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static abstract class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public static final C0497a f37630a = new C0497a(null);

        /* JADX INFO: renamed from: y.s$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ZoomCompat.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Ly/s$a$a;", "", "<init>", "()V", "camera-camera2"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class C0497a {
            private C0497a() {
            }

            public /* synthetic */ C0497a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }
    }

    float a();

    float b();

    @NotNull
    M<Unit> c(float f10, @NotNull UseCaseCameraRequestControl useCaseCameraRequestControl);

    @NotNull
    Rect d();

    @NotNull
    M<Unit> e(@NotNull UseCaseCameraRequestControl useCaseCameraRequestControl);
}
