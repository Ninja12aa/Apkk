package e5;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class m {

    /* renamed from: a, reason: collision with root package name */
    public static final m f11601a;

    /* renamed from: b, reason: collision with root package name */
    public static final m f11602b;

    /* renamed from: c, reason: collision with root package name */
    public static final m f11603c;

    /* renamed from: d, reason: collision with root package name */
    public static final m f11604d;

    /* renamed from: e, reason: collision with root package name */
    public static final m f11605e;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ m[] f11606f;

    static {
        m mVar = new m("Disconnected", 0);
        f11601a = mVar;
        m mVar2 = new m("GettingToken", 1);
        f11602b = mVar2;
        m mVar3 = new m("Connecting", 2);
        f11603c = mVar3;
        m mVar4 = new m("Authenticating", 3);
        f11604d = mVar4;
        m mVar5 = new m("Connected", 4);
        f11605e = mVar5;
        f11606f = new m[]{mVar, mVar2, mVar3, mVar4, mVar5};
    }

    public static m valueOf(String str) {
        return (m) Enum.valueOf(m.class, str);
    }

    public static m[] values() {
        return (m[]) f11606f.clone();
    }
}
