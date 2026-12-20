package W1;

import androidx.annotation.NonNull;
import androidx.work.impl.WorkDatabase;

/* JADX INFO: compiled from: WorkForegroundUpdater.java */
/* JADX INFO: loaded from: classes.dex */
public class w implements androidx.work.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final X1.a f8793a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final U1.a f8794b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final V1.s f8795c;

    static {
        androidx.work.l.g("WMFgUpdater");
    }

    public w(@NonNull WorkDatabase workDatabase, @NonNull U1.a aVar, @NonNull X1.a aVar2) {
        this.f8794b = aVar;
        this.f8793a = aVar2;
        this.f8795c = workDatabase.v();
    }
}
