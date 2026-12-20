package N;

import O.AbstractC0961l;
import android.graphics.Matrix;
import android.graphics.Rect;
import androidx.camera.core.U;
import androidx.camera.core.h0;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: TakePictureRequest.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class S {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f4772a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashMap f4773b;

    /* JADX INFO: compiled from: TakePictureRequest.java */
    public interface a {
    }

    public S() {
        this.f4772a = new U.a().f8237a == null ? 0 : 1;
        this.f4773b = new HashMap();
    }

    public abstract Executor a();

    public abstract int b();

    public abstract Rect c();

    public abstract U.f d();

    public abstract int e();

    public abstract U.g f();

    public abstract U.h g();

    public abstract int h();

    public abstract U.h i();

    public abstract Matrix j();

    public abstract List<AbstractC0961l> k();

    public final boolean l() {
        Iterator it = this.f4773b.entrySet().iterator();
        while (it.hasNext()) {
            if (!((Boolean) ((Map.Entry) it.next()).getValue()).booleanValue()) {
                return false;
            }
        }
        return true;
    }

    public abstract boolean m();

    public final void n(int i10) {
        HashMap map = this.f4773b;
        if (map.containsKey(Integer.valueOf(i10))) {
            map.put(Integer.valueOf(i10), Boolean.TRUE);
        } else {
            h0.b("TakePictureRequest", "The format is not supported in simultaneous capture");
        }
    }
}
