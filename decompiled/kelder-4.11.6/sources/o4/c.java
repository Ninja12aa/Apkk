package o4;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class c {

    /* renamed from: S, reason: collision with root package name */
    public static final c f11436S;

    /* renamed from: T, reason: collision with root package name */
    public static final c f11437T;

    /* renamed from: U, reason: collision with root package name */
    public static final c f11438U;

    /* renamed from: V, reason: collision with root package name */
    public static final /* synthetic */ c[] f11439V;

    static {
        c cVar = new c("InstallApp", 0);
        f11436S = cVar;
        c cVar2 = new c("SecondDayRetention", 1);
        f11437T = cVar2;
        c cVar3 = new c("LaunchAPP", 2);
        f11438U = cVar3;
        f11439V = new c[]{cVar, cVar2, cVar3};
    }

    public static c valueOf(String str) {
        return (c) Enum.valueOf(c.class, str);
    }

    public static c[] values() {
        return (c[]) f11439V.clone();
    }
}
