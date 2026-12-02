package P2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: P2.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC0438c {
    public static final EnumC0438c zza;
    public static final EnumC0438c zzb;
    public static final EnumC0438c zzc;
    private static final /* synthetic */ EnumC0438c[] zzd;

    /* JADX WARN: Type inference failed for: r0v0, types: [P2.c, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r1v1, types: [P2.c, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r2v2, types: [P2.c, java.lang.Enum] */
    static {
        ?? r02 = new Enum("DEFAULT", 0);
        zza = r02;
        ?? r12 = new Enum("SIGNED", 1);
        zzb = r12;
        ?? r22 = new Enum("FIXED", 2);
        zzc = r22;
        zzd = new EnumC0438c[]{r02, r12, r22};
    }

    public static EnumC0438c[] values() {
        return (EnumC0438c[]) zzd.clone();
    }
}
