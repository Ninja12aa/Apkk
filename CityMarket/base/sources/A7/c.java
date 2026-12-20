package A7;

import com.google.firebase.crashlytics.internal.common.C2449q;
import com.huawei.hms.framework.common.BundleUtil;
import java.io.File;
import java.io.FilenameFilter;
import java.nio.charset.Charset;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c implements FilenameFilter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f149a;

    @Override // java.io.FilenameFilter
    public final boolean accept(File file, String str) {
        switch (this.f149a) {
            case 0:
                Charset charset = g.f152e;
                return str.startsWith("event") && !str.endsWith(BundleUtil.UNDERLINE_TAG);
            default:
                c cVar = C2449q.f21596t;
                return str.startsWith(".ae");
        }
    }
}
