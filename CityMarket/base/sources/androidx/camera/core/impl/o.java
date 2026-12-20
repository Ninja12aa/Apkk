package androidx.camera.core.impl;

import android.util.Size;
import androidx.camera.core.C1417d;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: ImageOutputConfig.java */
/* JADX INFO: loaded from: classes.dex */
public interface o extends t {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final d f13773o = Config.a.a(C1417d.class, "camerax.core.imageOutput.targetAspectRatio");

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final d f13774p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final d f13775q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final d f13776r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final d f13777s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final d f13778t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final d f13779u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final d f13780v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final d f13781w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final d f13782x;

    /* JADX INFO: compiled from: ImageOutputConfig.java */
    public interface a<B> {
        B a(Size size);

        B d(int i10);
    }

    static {
        Class cls = Integer.TYPE;
        f13774p = Config.a.a(cls, "camerax.core.imageOutput.targetRotation");
        f13775q = Config.a.a(cls, "camerax.core.imageOutput.appTargetRotation");
        f13776r = Config.a.a(cls, "camerax.core.imageOutput.mirrorMode");
        f13777s = Config.a.a(Size.class, "camerax.core.imageOutput.targetResolution");
        f13778t = Config.a.a(Size.class, "camerax.core.imageOutput.defaultResolution");
        f13779u = Config.a.a(Size.class, "camerax.core.imageOutput.maxResolution");
        f13780v = Config.a.a(List.class, "camerax.core.imageOutput.supportedResolutions");
        f13781w = Config.a.a(Z.c.class, "camerax.core.imageOutput.resolutionSelector");
        f13782x = Config.a.a(List.class, "camerax.core.imageOutput.customOrderedResolutions");
    }

    static void A(o oVar) {
        boolean zL = oVar.L();
        boolean z10 = oVar.C() != null;
        if (zL && z10) {
            throw new IllegalArgumentException("Cannot use both setTargetResolution and setTargetAspectRatio on the same config.");
        }
        if (oVar.k() != null) {
            if (zL || z10) {
                throw new IllegalArgumentException("Cannot use setTargetResolution or setTargetAspectRatio with setResolutionSelector on the same config.");
            }
        }
    }

    default Size C() {
        return (Size) e(f13777s, null);
    }

    default boolean L() {
        return b(f13773o);
    }

    default int M() {
        return ((Integer) a(f13773o)).intValue();
    }

    default Size Q() {
        return (Size) e(f13779u, null);
    }

    default int S(int i10) {
        return ((Integer) e(f13774p, Integer.valueOf(i10))).intValue();
    }

    default int U() {
        return ((Integer) e(f13775q, -1)).intValue();
    }

    default List j() {
        return (List) e(f13780v, null);
    }

    default Z.c k() {
        return (Z.c) e(f13781w, null);
    }

    default int n() {
        return ((Integer) e(f13776r, -1)).intValue();
    }

    default ArrayList v() {
        List list = (List) e(f13782x, null);
        if (list != null) {
            return new ArrayList(list);
        }
        return null;
    }

    default Z.c w() {
        return (Z.c) a(f13781w);
    }

    default Size z() {
        return (Size) e(f13778t, null);
    }
}
