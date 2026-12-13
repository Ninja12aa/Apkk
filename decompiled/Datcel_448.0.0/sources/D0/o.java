package D0;

import android.media.metrics.LogSessionId;
import android.os.Build;
import java.util.Objects;
import org.apache.tika.utils.StringUtils;

/* loaded from: classes.dex */
public final class o {

    /* renamed from: a, reason: collision with root package name */
    public final String f1315a;

    /* renamed from: b, reason: collision with root package name */
    public final n f1316b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f1317c;

    static {
        new o(StringUtils.EMPTY);
    }

    public o(String str) {
        n nVar;
        LogSessionId logSessionId;
        this.f1315a = str;
        if (Build.VERSION.SDK_INT >= 31) {
            nVar = new n(0, false);
            logSessionId = LogSessionId.LOG_SESSION_ID_NONE;
            nVar.f1314b = logSessionId;
        } else {
            nVar = null;
        }
        this.f1316b = nVar;
        this.f1317c = new Object();
    }

    public final synchronized LogSessionId a() {
        n nVar;
        nVar = this.f1316b;
        nVar.getClass();
        return (LogSessionId) nVar.f1314b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        return Objects.equals(this.f1315a, oVar.f1315a) && Objects.equals(this.f1316b, oVar.f1316b) && Objects.equals(this.f1317c, oVar.f1317c);
    }

    public final int hashCode() {
        return Objects.hash(this.f1315a, this.f1316b, this.f1317c);
    }
}
