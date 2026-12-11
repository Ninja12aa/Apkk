package x1;

import X2.E2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class V {

    /* renamed from: T, reason: collision with root package name */
    public static final C1870q f12482T;

    /* renamed from: U, reason: collision with root package name */
    public static final /* synthetic */ V[] f12483U;

    /* renamed from: S, reason: collision with root package name */
    public final int f12484S;

    static {
        V[] vArr = {new V("WIDEANGLE", 0, 0), new V("ULTRAWIDEANGLE", 1, 1), new V("TELEPHOTO", 2, 2), new V("TRUEDEPTH", 3, 3), new V("UNKNOWN", 4, 4)};
        f12483U = vArr;
        E2.a(vArr);
        f12482T = new C1870q();
    }

    public V(String str, int i5, int i6) {
        this.f12484S = i6;
    }

    public static V valueOf(String str) {
        return (V) Enum.valueOf(V.class, str);
    }

    public static V[] values() {
        return (V[]) f12483U.clone();
    }
}
