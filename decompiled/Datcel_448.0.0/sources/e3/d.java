package e3;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public static final d f11543a;

    /* renamed from: b, reason: collision with root package name */
    public static final d f11544b;

    /* renamed from: c, reason: collision with root package name */
    public static final d f11545c;

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ d[] f11546d;

    static {
        d dVar = new d("NETWORK_UNMETERED", 0);
        f11543a = dVar;
        d dVar2 = new d("DEVICE_IDLE", 1);
        f11544b = dVar2;
        d dVar3 = new d("DEVICE_CHARGING", 2);
        f11545c = dVar3;
        f11546d = new d[]{dVar, dVar2, dVar3};
    }

    public static d valueOf(String str) {
        return (d) Enum.valueOf(d.class, str);
    }

    public static d[] values() {
        return (d[]) f11546d.clone();
    }
}
