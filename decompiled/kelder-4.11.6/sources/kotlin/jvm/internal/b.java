package kotlin.jvm.internal;

import java.io.Serializable;

/* loaded from: classes.dex */
public final class b implements Serializable {

    /* renamed from: S, reason: collision with root package name */
    public static final b f10551S = new b();

    private Object readResolve() {
        return f10551S;
    }
}
