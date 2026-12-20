package androidx.camera.core.impl;

import O.C0964o;
import O.Q;
import O.l0;
import java.util.ArrayList;

/* JADX INFO: compiled from: CameraConfig.java */
/* JADX INFO: loaded from: classes.dex */
public interface g extends t {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final d f13724e = Config.a.a(UseCaseConfigFactory.class, "camerax.core.camera.useCaseConfigFactory");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final d f13725f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final d f13726g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final d f13727h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final d f13728i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final d f13729j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final C0964o f13730k;

    /* JADX INFO: compiled from: CameraConfig.java */
    public interface a {
        int a(ArrayList arrayList);
    }

    static {
        Config.a.a(Q.class, "camerax.core.camera.compatibilityId");
        f13725f = Config.a.a(Integer.class, "camerax.core.camera.useCaseCombinationRequiredRule");
        f13726g = Config.a.a(l0.class, "camerax.core.camera.SessionProcessor");
        Config.a.a(Boolean.class, "camerax.core.camera.isZslDisabled");
        f13727h = Config.a.a(Boolean.class, "camerax.core.camera.isPostviewSupported");
        f13728i = Config.a.a(a.class, "camerax.core.camera.PostviewFormatSelector");
        f13729j = Config.a.a(Boolean.class, "camerax.core.camera.isCaptureProcessProgressSupported");
        f13730k = new C0964o();
    }

    default l0 F() {
        return (l0) e(f13726g, null);
    }
}
