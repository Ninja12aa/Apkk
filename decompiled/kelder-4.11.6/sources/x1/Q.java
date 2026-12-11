package x1;

import X2.E2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class Q {

    /* renamed from: S, reason: collision with root package name */
    public static final Q f12466S;

    /* renamed from: T, reason: collision with root package name */
    public static final Q f12467T;

    /* renamed from: U, reason: collision with root package name */
    public static final Q f12468U;

    /* renamed from: V, reason: collision with root package name */
    public static final Q f12469V;

    /* renamed from: W, reason: collision with root package name */
    public static final /* synthetic */ Q[] f12470W;

    static {
        Q q2 = new Q("JPEG", 0);
        f12466S = q2;
        Q q6 = new Q("YUV_420_888", 1);
        f12467T = q6;
        Q q7 = new Q("NV21", 2);
        f12468U = q7;
        Q q8 = new Q("RGBA_8888", 3);
        f12469V = q8;
        Q[] qArr = {q2, q6, q7, q8};
        f12470W = qArr;
        E2.a(qArr);
    }

    public static Q valueOf(String str) {
        return (Q) Enum.valueOf(Q.class, str);
    }

    public static Q[] values() {
        return (Q[]) f12470W.clone();
    }
}
