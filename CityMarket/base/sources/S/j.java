package S;

import O.InterfaceC0969u;
import android.util.Range;
import java.util.ArrayList;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StreamSpecsCalculator.kt */
/* JADX INFO: loaded from: classes.dex */
public interface j {

    /* JADX INFO: compiled from: StreamSpecsCalculator.kt */
    @Metadata(d1 = {"\u0000\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"S/j$a", "LS/j;", "camera-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a implements j {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // S.j
        public final i a(int i10, InterfaceC0969u cameraInfoInternal, ArrayList newUseCases, ArrayList attachedUseCases, androidx.camera.core.impl.g cameraConfig, Range targetFrameRate, boolean z10) {
            Intrinsics.checkNotNullParameter(cameraInfoInternal, "cameraInfoInternal");
            Intrinsics.checkNotNullParameter(newUseCases, "newUseCases");
            Intrinsics.checkNotNullParameter(attachedUseCases, "attachedUseCases");
            Intrinsics.checkNotNullParameter(cameraConfig, "cameraConfig");
            Intrinsics.checkNotNullParameter(targetFrameRate, "targetFrameRate");
            return new i(null, 0, 3, 0 == true ? 1 : 0);
        }
    }

    /* JADX INFO: compiled from: StreamSpecsCalculator.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0001¨\u0006\u0007"}, d2 = {"LS/j$b;", "", "<init>", "()V", "LS/j;", "NO_OP_STREAM_SPECS_CALCULATOR", "LS/j;", "camera-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int f6701a = 0;

        static {
            new b();
        }

        private b() {
        }
    }

    static {
        int i10 = b.f6701a;
        new a();
    }

    @NotNull
    i a(int i10, @NotNull InterfaceC0969u interfaceC0969u, @NotNull ArrayList arrayList, @NotNull ArrayList arrayList2, @NotNull androidx.camera.core.impl.g gVar, @NotNull Range range, boolean z10);
}
