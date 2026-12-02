package f;

import android.content.Context;
import f3.p;
import java.util.concurrent.CopyOnWriteArraySet;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: f.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0927a {

    /* renamed from: a, reason: collision with root package name */
    public volatile Object f7363a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f7364b;

    public C0927a(p pVar) {
        this.f7363a = null;
        this.f7364b = pVar;
    }

    public Object a(Context context) {
        if (this.f7363a == null) {
            synchronized (this) {
                try {
                    if (this.f7363a == null) {
                        this.f7363a = ((p) this.f7364b).d(context);
                    }
                } finally {
                }
            }
        }
        return this.f7363a;
    }

    public C0927a() {
        this.f7364b = new CopyOnWriteArraySet();
    }
}
