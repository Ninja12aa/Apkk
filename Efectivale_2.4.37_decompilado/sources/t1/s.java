package t1;

import android.content.Context;
import android.util.SparseIntArray;
import com.google.android.gms.common.api.Api;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class s {

    /* renamed from: a, reason: collision with root package name */
    private final SparseIntArray f14699a = new SparseIntArray();

    /* renamed from: b, reason: collision with root package name */
    private com.google.android.gms.common.b f14700b;

    public s(com.google.android.gms.common.b bVar) {
        e.m(bVar);
        this.f14700b = bVar;
    }

    public final int a(Context context, int i6) {
        return this.f14699a.get(i6, -1);
    }

    public final int b(Context context, Api.Client client) {
        e.m(context);
        e.m(client);
        int i6 = 0;
        if (!client.m()) {
            return 0;
        }
        int o6 = client.o();
        int a7 = a(context, o6);
        if (a7 != -1) {
            return a7;
        }
        int i7 = 0;
        while (true) {
            if (i7 < this.f14699a.size()) {
                int keyAt = this.f14699a.keyAt(i7);
                if (keyAt > o6 && this.f14699a.get(keyAt) == 0) {
                    break;
                }
                i7++;
            } else {
                i6 = -1;
                break;
            }
        }
        if (i6 == -1) {
            i6 = this.f14700b.j(context, o6);
        }
        this.f14699a.put(o6, i6);
        return i6;
    }

    public final void c() {
        this.f14699a.clear();
    }
}
