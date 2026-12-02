package o4;

import java.util.concurrent.Executor;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class l implements Executor {
    public static final l zza;
    private static final /* synthetic */ l[] zzb;

    /* JADX WARN: Type inference failed for: r0v0, types: [o4.l, java.lang.Enum] */
    static {
        ?? r02 = new Enum("INSTANCE", 0);
        zza = r02;
        zzb = new l[]{r02};
    }

    public static l[] values() {
        return (l[]) zzb.clone();
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        e.a().f12200a.post(runnable);
    }
}
