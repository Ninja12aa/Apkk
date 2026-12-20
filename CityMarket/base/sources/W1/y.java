package W1;

import androidx.annotation.NonNull;
import androidx.work.impl.WorkDatabase;

/* JADX INFO: compiled from: WorkProgressUpdater.java */
/* JADX INFO: loaded from: classes.dex */
public class y implements androidx.work.o {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String f8800c = androidx.work.l.g("WorkProgressUpdater");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WorkDatabase f8801a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final X1.a f8802b;

    public y(@NonNull WorkDatabase workDatabase, @NonNull X1.a aVar) {
        this.f8801a = workDatabase;
        this.f8802b = aVar;
    }
}
