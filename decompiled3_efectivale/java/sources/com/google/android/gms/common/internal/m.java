package com.google.android.gms.common.internal;

import android.util.Log;
import java.util.ArrayList;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public abstract class m {

    /* renamed from: a, reason: collision with root package name */
    private Object f7449a;

    /* renamed from: b, reason: collision with root package name */
    private boolean f7450b = false;

    /* renamed from: c, reason: collision with root package name */
    final /* synthetic */ BaseGmsClient f7451c;

    public m(BaseGmsClient baseGmsClient, Object obj) {
        this.f7451c = baseGmsClient;
        this.f7449a = obj;
    }

    protected abstract void a(Object obj);

    /* JADX INFO: Access modifiers changed from: protected */
    public abstract void b();

    public final void c() {
        Object obj;
        synchronized (this) {
            try {
                obj = this.f7449a;
                if (this.f7450b) {
                    Log.w("GmsClient", "Callback proxy " + toString() + " being reused. This is not safe.");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (obj != null) {
            a(obj);
        }
        synchronized (this) {
            this.f7450b = true;
        }
        e();
    }

    public final void d() {
        synchronized (this) {
            this.f7449a = null;
        }
    }

    public final void e() {
        ArrayList arrayList;
        ArrayList arrayList2;
        d();
        arrayList = this.f7451c.f7385r;
        synchronized (arrayList) {
            arrayList2 = this.f7451c.f7385r;
            arrayList2.remove(this);
        }
    }
}
