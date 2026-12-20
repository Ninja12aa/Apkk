package S;

import androidx.camera.core.impl.Config;
import androidx.camera.core.impl.t;

/* JADX INFO: compiled from: TargetConfig.java */
/* JADX INFO: loaded from: classes.dex */
public interface o<T> extends t {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final androidx.camera.core.impl.d f6715b = Config.a.a(String.class, "camerax.core.target.name");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final androidx.camera.core.impl.d f6716c = Config.a.a(Class.class, "camerax.core.target.class");

    default String K() {
        return (String) a(f6715b);
    }

    default String y(String str) {
        return (String) e(f6715b, str);
    }
}
