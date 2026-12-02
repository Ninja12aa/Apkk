package O2;

import java.util.concurrent.Executor;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: O2.g0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC0215g0 implements Executor {
    public static final EnumC0215g0 zza;
    private static final /* synthetic */ EnumC0215g0[] zzb;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, O2.g0] */
    static {
        ?? r02 = new Enum("INSTANCE", 0);
        zza = r02;
        zzb = new EnumC0215g0[]{r02};
    }

    public static EnumC0215g0[] values() {
        return (EnumC0215g0[]) zzb.clone();
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        runnable.run();
    }

    @Override // java.lang.Enum
    public final String toString() {
        return "MoreExecutors.directExecutor()";
    }
}
