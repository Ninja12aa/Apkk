package p107gc;

import java.security.PrivilegedAction;
import java.util.Map;

/* JADX INFO: renamed from: gc.z0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public class C2850z0 implements PrivilegedAction {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f28541a;

    public C2850z0(String str) {
        this.f28541a = str;
    }

    @Override // java.security.PrivilegedAction
    public final Object run() {
        Map map = (Map) A0.f27615a.get();
        String str = this.f28541a;
        return map != null ? map.get(str) : System.getProperty(str);
    }
}
