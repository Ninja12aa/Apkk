package HTTPClient;

/* loaded from: classes.dex */
class a0 {

    /* renamed from: a, reason: collision with root package name */
    private z f26a = null;

    /* renamed from: b, reason: collision with root package name */
    private z f27b = null;

    /* renamed from: c, reason: collision with root package name */
    private z f28c = null;

    a0() {
    }

    public synchronized void a(Object obj) {
        try {
            if (this.f26a == null) {
                z zVar = new z(obj, null);
                this.f27b = zVar;
                this.f26a = zVar;
            } else {
                z zVar2 = this.f27b;
                z zVar3 = new z(obj, null);
                zVar2.f308b = zVar3;
                this.f27b = zVar3;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized Object b() {
        z zVar = this.f26a;
        if (zVar == null) {
            return null;
        }
        this.f28c = zVar.f308b;
        return zVar.f307a;
    }

    public synchronized Object c() {
        z zVar = this.f26a;
        if (zVar == null) {
            return null;
        }
        return zVar.f307a;
    }

    public synchronized Object d() {
        z zVar = this.f28c;
        if (zVar == null) {
            return null;
        }
        Object obj = zVar.f307a;
        this.f28c = zVar.f308b;
        return obj;
    }

    public synchronized void e(Object obj) {
        z zVar = this.f26a;
        if (zVar == null) {
            return;
        }
        if (zVar.f307a == obj) {
            this.f26a = zVar.f308b;
            return;
        }
        while (true) {
            z zVar2 = zVar.f308b;
            if (zVar2 == null) {
                return;
            }
            if (zVar2.f307a == obj) {
                if (zVar2 == this.f27b) {
                    this.f27b = zVar;
                }
                zVar.f308b = zVar2.f308b;
                return;
            }
            zVar = zVar2;
        }
    }
}
