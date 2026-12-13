package s4;

import android.os.Process;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import u7.AbstractC1330t;

/* loaded from: classes.dex */
public abstract class g {

    /* renamed from: a, reason: collision with root package name */
    public static final HashMap f16037a;

    static {
        new HashSet(Arrays.asList("native", "unity"));
        f16037a = new HashMap();
        AbstractC1330t.b("UID: [", Process.myUid(), "]  PID: [", Process.myPid(), "] ").concat("PlayCoreVersion");
    }
}
