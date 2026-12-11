package s2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class d {

    /* renamed from: S, reason: collision with root package name */
    public static final d f11723S;

    /* renamed from: T, reason: collision with root package name */
    public static final d f11724T;

    /* renamed from: U, reason: collision with root package name */
    public static final d f11725U;

    /* renamed from: V, reason: collision with root package name */
    public static final /* synthetic */ d[] f11726V;

    static {
        d dVar = new d("NETWORK_UNMETERED", 0);
        f11723S = dVar;
        d dVar2 = new d("DEVICE_IDLE", 1);
        f11724T = dVar2;
        d dVar3 = new d("DEVICE_CHARGING", 2);
        f11725U = dVar3;
        f11726V = new d[]{dVar, dVar2, dVar3};
    }

    public static d valueOf(String str) {
        return (d) Enum.valueOf(d.class, str);
    }

    public static d[] values() {
        return (d[]) f11726V.clone();
    }
}
