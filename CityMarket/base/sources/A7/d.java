package A7;

import com.google.firebase.crashlytics.internal.common.C2449q;
import java.io.File;
import java.util.function.Predicate;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d implements Predicate {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f150a;

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        File file = (File) obj;
        switch (this.f150a) {
            case 0:
                return file.exists();
            default:
                c cVar = C2449q.f21596t;
                return file.getName().contains("trigger-heap-dump-collection-enabled");
        }
    }
}
