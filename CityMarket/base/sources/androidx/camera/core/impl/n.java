package androidx.camera.core.impl;

import androidx.camera.core.F;

/* JADX INFO: compiled from: ImageInputConfig.java */
/* JADX INFO: loaded from: classes.dex */
public interface n extends t {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final d f13770l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final d f13771m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final d f13772n;

    static {
        Class cls = Integer.TYPE;
        f13770l = Config.a.a(cls, "camerax.core.imageInput.inputFormat");
        f13771m = Config.a.a(cls, "camerax.core.imageInput.secondaryInputFormat");
        f13772n = Config.a.a(F.class, "camerax.core.imageInput.inputDynamicRange");
    }

    default F i() {
        F f10 = (F) e(f13772n, F.f13461c);
        f10.getClass();
        return f10;
    }

    default int m() {
        return ((Integer) a(f13770l)).intValue();
    }

    default boolean p() {
        return b(f13772n);
    }
}
