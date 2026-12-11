package x1;

import X2.E2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class c0 {

    /* renamed from: T, reason: collision with root package name */
    public static final C1870q f12515T;

    /* renamed from: U, reason: collision with root package name */
    public static final /* synthetic */ c0[] f12516U;

    /* renamed from: S, reason: collision with root package name */
    public final int f12517S;

    static {
        c0[] c0VarArr = {new c0("LOWEST", 0, 0), new c0("SD", 1, 1), new c0("HD", 2, 2), new c0("FHD", 3, 3), new c0("UHD", 4, 4), new c0("HIGHEST", 5, 5)};
        f12516U = c0VarArr;
        E2.a(c0VarArr);
        f12515T = new C1870q();
    }

    public c0(String str, int i5, int i6) {
        this.f12517S = i6;
    }

    public static c0 valueOf(String str) {
        return (c0) Enum.valueOf(c0.class, str);
    }

    public static c0[] values() {
        return (c0[]) f12516U.clone();
    }
}
