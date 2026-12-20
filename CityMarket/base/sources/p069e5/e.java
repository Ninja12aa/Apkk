package p069e5;

import androidx.camera.camera2.pipe.internal.j;
import com.google.mlkit.common.MlKitException;

/* JADX INFO: compiled from: EventStoreConfig.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p069e5.a f26702a;

    /* JADX INFO: compiled from: EventStoreConfig.java */
    public static abstract class a {
    }

    static {
        e5.a.b bVar = new e5.a.b();
        bVar.f26694a = 10485760L;
        bVar.f26695b = Integer.valueOf(MlKitException.CODE_SCANNER_UNAVAILABLE);
        bVar.f26696c = 10000;
        bVar.f26697d = 604800000L;
        bVar.f26698e = 81920;
        String strL = bVar.f26694a == null ? " maxStorageSizeInBytes" : "";
        if (bVar.f26695b == null) {
            strL = strL.concat(" loadBatchSize");
        }
        if (bVar.f26696c == null) {
            strL = j.l(strL, " criticalSectionEnterTimeoutMs");
        }
        if (bVar.f26697d == null) {
            strL = j.l(strL, " eventCleanUpAge");
        }
        if (bVar.f26698e == null) {
            strL = j.l(strL, " maxBlobByteSizePerRow");
        }
        if (!strL.isEmpty()) {
            throw new IllegalStateException("Missing required properties:".concat(strL));
        }
        f26702a = new p069e5.a(bVar.f26694a.longValue(), bVar.f26695b.intValue(), bVar.f26696c.intValue(), bVar.f26697d.longValue(), bVar.f26698e.intValue());
    }

    public abstract int a();

    public abstract long b();

    public abstract int c();

    public abstract int d();

    public abstract long e();
}
