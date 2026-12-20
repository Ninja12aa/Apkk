package O;

import android.content.Context;
import androidx.camera.core.C1435w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CameraValidator.kt */
/* JADX INFO: loaded from: classes.dex */
public interface G {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final b f5278a = b.f5280a;

    /* JADX INFO: compiled from: CameraValidator.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0004\u0018\u00002\u00060\u0001j\u0002`\u0002B#\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"LO/G$a;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "", "message", "", "availableCameraCount", "", "cause", "<init>", "(Ljava/lang/String;ILjava/lang/Throwable;)V", "camera-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a extends Exception {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f5279a;

        public a(@Nullable String str, int i10, @Nullable Throwable th) {
            super(str, th);
            this.f5279a = i10;
        }
    }

    /* JADX INFO: compiled from: CameraValidator.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"LO/G$b;", "", "<init>", "()V", "camera-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ b f5280a = new b();

        private b() {
        }
    }

    @NotNull
    static H a(@NotNull Context context, @Nullable C1435w c1435w) {
        f5278a.getClass();
        Intrinsics.checkNotNullParameter(context, "context");
        return new H(context, c1435w);
    }
}
