package x1;

import X2.E2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class U {

    /* renamed from: T, reason: collision with root package name */
    public static final C1870q f12477T;

    /* renamed from: U, reason: collision with root package name */
    public static final U f12478U;

    /* renamed from: V, reason: collision with root package name */
    public static final U f12479V;

    /* renamed from: W, reason: collision with root package name */
    public static final /* synthetic */ U[] f12480W;

    /* renamed from: S, reason: collision with root package name */
    public final int f12481S;

    static {
        U u3 = new U("BACK", 0, 0);
        f12478U = u3;
        U u5 = new U("FRONT", 1, 1);
        f12479V = u5;
        U[] uArr = {u3, u5, new U("UNKNOWN", 2, 2)};
        f12480W = uArr;
        E2.a(uArr);
        f12477T = new C1870q();
    }

    public U(String str, int i5, int i6) {
        this.f12481S = i6;
    }

    public static U valueOf(String str) {
        return (U) Enum.valueOf(U.class, str);
    }

    public static U[] values() {
        return (U[]) f12480W.clone();
    }
}
