package x1;

import X2.E2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class J {

    /* renamed from: T, reason: collision with root package name */
    public static final C1870q f12444T;

    /* renamed from: U, reason: collision with root package name */
    public static final /* synthetic */ J[] f12445U;

    /* renamed from: S, reason: collision with root package name */
    public final int f12446S;

    static {
        J[] jArr = {new J("QUICKTIMEMOVIE", 0, 0), new J("MPEG4", 1, 1), new J("APPLEM4V", 2, 2), new J("TYPE3GPP", 3, 3), new J("TYPE3GPP2", 4, 4)};
        f12445U = jArr;
        E2.a(jArr);
        f12444T = new C1870q();
    }

    public J(String str, int i5, int i6) {
        this.f12446S = i6;
    }

    public static J valueOf(String str) {
        return (J) Enum.valueOf(J.class, str);
    }

    public static J[] values() {
        return (J[]) f12445U.clone();
    }
}
