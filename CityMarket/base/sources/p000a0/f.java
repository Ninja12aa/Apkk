package p000a0;

import S.p;
import androidx.camera.core.impl.Config;
import androidx.camera.core.impl.d;
import androidx.camera.core.impl.o;
import androidx.camera.core.impl.r;
import androidx.camera.core.impl.v;
import java.util.List;

/* JADX INFO: compiled from: StreamSharingConfig.java */
/* JADX INFO: loaded from: classes.dex */
public class f implements v<d>, o, p {

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public static final d f10471Q = Config.a.a(List.class, "camerax.core.streamSharing.captureTypes");

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    public final r f10472P;

    public f(r rVar) {
        this.f10472P = rVar;
    }

    @Override // androidx.camera.core.impl.t
    /* JADX INFO: renamed from: l */
    public final Config getF1124P() {
        return this.f10472P;
    }
}
