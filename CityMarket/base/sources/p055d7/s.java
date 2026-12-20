package p055d7;

import V6.m;
import java.security.GeneralSecurityException;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: MutableParametersRegistry.java */
/* JADX INFO: loaded from: classes.dex */
public final class s {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final s f26550b = new s();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f26551a = new HashMap();

    public final synchronized void a(String str, m mVar) {
        try {
            if (!this.f26551a.containsKey(str)) {
                this.f26551a.put(str, mVar);
                return;
            }
            if (((m) this.f26551a.get(str)).equals(mVar)) {
                return;
            }
            throw new GeneralSecurityException("Parameters object with name " + str + " already exists (" + String.valueOf(this.f26551a.get(str)) + "), cannot insert " + String.valueOf(mVar));
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void b(Map<String, m> map) {
        for (Map.Entry<String, m> entry : map.entrySet()) {
            a(entry.getKey(), entry.getValue());
        }
    }
}
