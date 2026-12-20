package p364x;

import Je.j;
import Je.l;
import O.n0;
import androidx.camera.core.impl.SurfaceConfig;
import java.util.ArrayList;
import kotlin.SynchronizedLazyImpl;
import kotlin.m;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p246p8.a;

/* JADX INFO: compiled from: GuaranteedConfigurationsUtil.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lx/x;", "", "<init>", "()V", "camera-camera2"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final x f37291a = new x();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final SynchronizedLazyImpl f37292b = m.b(new l(17));

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public static final SynchronizedLazyImpl f37293c = m.b(new j(22));

    private x() {
    }

    public static ArrayList a(SurfaceConfig.ConfigSize configSize, SurfaceConfig.ConfigSize configSize2) {
        ArrayList arrayList = new ArrayList();
        n0 n0Var = new n0();
        SurfaceConfig.a aVar = SurfaceConfig.f13671e;
        SurfaceConfig.ConfigType configType = SurfaceConfig.ConfigType.PRIV;
        n0Var.a(SurfaceConfig.a.b(aVar, configType, configSize));
        n0 n0VarG = a.g(n0Var, SurfaceConfig.a.b(aVar, SurfaceConfig.ConfigType.JPEG, configSize2), arrayList, n0Var);
        n0VarG.a(SurfaceConfig.a.b(aVar, configType, configSize));
        n0VarG.a(SurfaceConfig.a.b(aVar, SurfaceConfig.ConfigType.JPEG_R, configSize2));
        arrayList.add(n0VarG);
        return arrayList;
    }
}
