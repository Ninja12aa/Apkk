package Y2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class I {

    /* renamed from: S, reason: collision with root package name */
    public static final I f4501S;

    /* renamed from: T, reason: collision with root package name */
    public static final /* synthetic */ I[] f4502T;

    static {
        I i5 = new I("DEFAULT", 0);
        f4501S = i5;
        f4502T = new I[]{i5, new I("SIGNED", 1), new I("FIXED", 2)};
    }

    public static I[] values() {
        return (I[]) f4502T.clone();
    }
}
