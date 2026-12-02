package U2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class g {
    public static final g LATEST;

    @Deprecated
    public static final g LEGACY;
    private static final /* synthetic */ g[] zza;

    /* JADX WARN: Type inference failed for: r0v0, types: [U2.g, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r1v1, types: [U2.g, java.lang.Enum] */
    static {
        ?? r02 = new Enum("LEGACY", 0);
        LEGACY = r02;
        ?? r12 = new Enum("LATEST", 1);
        LATEST = r12;
        zza = new g[]{r02, r12};
    }

    public static g valueOf(String str) {
        return (g) Enum.valueOf(g.class, str);
    }

    public static g[] values() {
        return (g[]) zza.clone();
    }
}
