package S5;

/* JADX INFO: renamed from: S5.u2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1191u2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f7642a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final InterfaceC1079f0 f7643b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f7644c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public volatile Object f7645d = null;

    public /* synthetic */ C1191u2(String str, Object obj, Object obj2, InterfaceC1079f0 interfaceC1079f0, byte[] bArr) {
        this.f7642a = str;
        this.f7644c = obj;
        this.f7643b = interfaceC1079f0;
    }

    public final Object a(Object obj) {
        if (obj != null) {
            return obj;
        }
        if (C1043a4.f7213e != null) {
            if (!C1078f.a()) {
                try {
                    for (C1191u2 c1191u2 : C1198v2.f7714a) {
                        if (C1078f.a()) {
                            throw new IllegalStateException("Refreshing flag cache must be done on a worker thread.");
                        }
                        Object objZza = null;
                        try {
                            InterfaceC1079f0 interfaceC1079f0 = c1191u2.f7643b;
                            if (interfaceC1079f0 != null) {
                                objZza = interfaceC1079f0.zza();
                            }
                        } catch (IllegalStateException unused) {
                        }
                        c1191u2.f7645d = objZza;
                    }
                } catch (SecurityException unused2) {
                }
                InterfaceC1079f0 interfaceC1079f1 = this.f7643b;
                if (interfaceC1079f1 == null) {
                    return this.f7644c;
                }
                try {
                    return interfaceC1079f1.zza();
                } catch (IllegalStateException | SecurityException unused3) {
                    return this.f7644c;
                }
            }
            Object obj2 = this.f7645d;
            if (obj2 != null) {
                return obj2;
            }
        }
        return this.f7644c;
    }
}
