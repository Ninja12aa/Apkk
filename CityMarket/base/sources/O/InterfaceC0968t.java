package O;

import android.annotation.SuppressLint;
import android.content.Context;
import androidx.camera.core.C1435w;
import androidx.camera.core.impl.CameraInternal;
import java.util.List;
import java.util.Set;
import p364x.C3349d;
import p364x.C3351f;

/* JADX INFO: renamed from: O.t, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CameraFactory.java */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC0968t extends InterfaceC0970v {

    /* JADX INFO: renamed from: O.t$a */
    /* JADX INFO: compiled from: CameraFactory.java */
    public interface a {
        List<String> c(List<String> list);
    }

    /* JADX INFO: renamed from: O.t$b */
    /* JADX INFO: compiled from: CameraFactory.java */
    public interface b {
        @SuppressLint({"LambdaLast"})
        C3351f a(Context context, C0954e c0954e, C1435w c1435w, long j10, androidx.camera.core.B b10, S.l lVar);
    }

    /* JADX INFO: renamed from: a */
    p364x.z getF37201f();

    Set<String> b();

    CameraInternal d(String str);

    B.a f();

    /* JADX INFO: renamed from: g */
    C3349d getF37200e();

    default void shutdown() {
    }
}
