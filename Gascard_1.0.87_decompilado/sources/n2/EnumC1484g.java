package n2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: n2.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC1484g {
    public static final EnumC1484g zza;
    public static final EnumC1484g zzb;
    public static final EnumC1484g zzc;
    private static final /* synthetic */ EnumC1484g[] zzd;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, n2.g] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, n2.g] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, n2.g] */
    static {
        ?? r02 = new Enum("LEGACY", 0);
        zza = r02;
        ?? r12 = new Enum("AUTH_INSTANTIATION", 1);
        zzb = r12;
        ?? r22 = new Enum("CALLER_INSTANTIATION", 2);
        zzc = r22;
        zzd = new EnumC1484g[]{r02, r12, r22};
    }

    public static EnumC1484g[] values() {
        return (EnumC1484g[]) zzd.clone();
    }
}
