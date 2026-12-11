package x1;

import X2.E2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class I {

    /* renamed from: T, reason: collision with root package name */
    public static final C1870q f12441T;

    /* renamed from: U, reason: collision with root package name */
    public static final /* synthetic */ I[] f12442U;

    /* renamed from: S, reason: collision with root package name */
    public final int f12443S;

    static {
        I[] iArr = {new I("H264", 0, 0), new I("HEVC", 1, 1), new I("HEVCWITHALPHA", 2, 2), new I("JPEG", 3, 3), new I("APPLEPRORES4444", 4, 4), new I("APPLEPRORES422", 5, 5), new I("APPLEPRORES422HQ", 6, 6), new I("APPLEPRORES422LT", 7, 7), new I("APPLEPRORES422PROXY", 8, 8)};
        f12442U = iArr;
        E2.a(iArr);
        f12441T = new C1870q();
    }

    public I(String str, int i5, int i6) {
        this.f12443S = i6;
    }

    public static I valueOf(String str) {
        return (I) Enum.valueOf(I.class, str);
    }

    public static I[] values() {
        return (I[]) f12442U.clone();
    }
}
