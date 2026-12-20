package A7;

import java.io.File;
import java.io.FilenameFilter;
import java.nio.charset.Charset;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b implements FilenameFilter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f148a;

    @Override // java.io.FilenameFilter
    public final boolean accept(File file, String str) {
        switch (this.f148a) {
            case 0:
                Charset charset = g.f152e;
                return str.startsWith("event");
            default:
                return str.toLowerCase().endsWith(".hprof") || str.toLowerCase().endsWith(".perfetto-java-heap-dump");
        }
    }
}
