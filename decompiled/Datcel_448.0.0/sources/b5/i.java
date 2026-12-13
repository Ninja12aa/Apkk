package b5;

import B2.v;
import L0.w;
import android.text.TextUtils;
import com.google.android.gms.common.internal.D;
import g5.C0762e;
import g5.C0771n;
import j5.AbstractC0876n;
import j5.C0871i;
import org.apache.tika.metadata.TikaCoreProperties;

/* loaded from: classes.dex */
public final class i {

    /* renamed from: a, reason: collision with root package name */
    public final g5.o f9439a;

    /* renamed from: b, reason: collision with root package name */
    public final C0762e f9440b;

    /* renamed from: c, reason: collision with root package name */
    public w f9441c;

    /* renamed from: d, reason: collision with root package name */
    public C0771n f9442d;

    public i(C0762e c0762e, g5.o oVar) {
        this.f9439a = oVar;
        this.f9440b = c0762e;
    }

    public static synchronized i c(Q4.i iVar, String str) {
        i a2;
        synchronized (i.class) {
            if (TextUtils.isEmpty(str)) {
                throw new d("Failed to get FirebaseDatabase instance: Specify DatabaseURL within FirebaseApp or from your getInstance() call.");
            }
            j jVar = (j) iVar.d(j.class);
            D.h(jVar, "Firebase Database component is not present.");
            C0871i d4 = AbstractC0876n.d(str);
            if (!d4.f13398b.isEmpty()) {
                throw new d("Specified Database URL '" + str + "' is invalid. It should point to the root of a Firebase Database but it includes a path: " + d4.f13398b.toString());
            }
            a2 = jVar.a(d4.f13397a);
        }
        return a2;
    }

    public final void a(String str) {
        if (this.f9442d != null) {
            throw new d(v.k("Calls to ", str, "() must be made before any other usage of FirebaseDatabase instance."));
        }
    }

    public final synchronized void b() {
        if (this.f9442d == null) {
            g5.o oVar = this.f9439a;
            w wVar = this.f9441c;
            oVar.getClass();
            if (wVar != null) {
                oVar.f12241a = ((String) wVar.f4274b) + TikaCoreProperties.NAMESPACE_PREFIX_DELIMITER + wVar.f4273a;
                oVar.f12242b = false;
            }
            this.f9442d = g5.p.a(this.f9440b, this.f9439a);
        }
    }

    public final synchronized void d(long j9) {
        a("setPersistenceCacheSizeBytes");
        C0762e c0762e = this.f9440b;
        synchronized (c0762e) {
            c0762e.a();
            if (j9 < 1048576) {
                throw new d("The minimum cache size must be at least 1MB");
            }
            if (j9 > 104857600) {
                throw new d("Firebase Database currently doesn't support a cache size larger than 100MB");
            }
            c0762e.f12187j = j9;
        }
    }
}
