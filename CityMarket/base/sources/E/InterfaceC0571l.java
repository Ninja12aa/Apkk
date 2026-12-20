package E;

import android.hardware.camera2.params.MeteringRectangle;
import androidx.camera.camera2.pipe.CameraGraph;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p316te.C3304t;

/* JADX INFO: renamed from: E.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CameraControls3A.kt */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC0571l {
    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ p316te.M a(CameraGraph.e eVar, C0560a c0560a, C0561b c0561b, C0562c c0562c, List list, List list2, List list3, int i10) {
        if ((i10 & 1) != 0) {
            c0560a = null;
        }
        if ((i10 & 2) != 0) {
            c0561b = null;
        }
        if ((i10 & 4) != 0) {
            c0562c = null;
        }
        if ((i10 & 8) != 0) {
            list = null;
        }
        if ((i10 & 16) != 0) {
            list2 = null;
        }
        if ((i10 & 32) != 0) {
            list3 = null;
        }
        return eVar.b(c0560a, c0561b, c0562c, list, list2, list3);
    }

    @NotNull
    p316te.M<O> b(@Nullable C0560a c0560a, @Nullable C0561b c0561b, @Nullable C0562c c0562c, @Nullable List<MeteringRectangle> list, @Nullable List<MeteringRectangle> list2, @Nullable List<MeteringRectangle> list3);

    @NotNull
    C3304t c();

    @NotNull
    C3304t e(@Nullable C0560a c0560a);
}
