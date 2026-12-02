package m5;

import B.AbstractC0025m0;
import android.content.ComponentName;
import android.content.Intent;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract class n {

    /* renamed from: a, reason: collision with root package name */
    public final ComponentName f11795a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f11796b;

    /* renamed from: c, reason: collision with root package name */
    public int f11797c;

    public n(ComponentName componentName) {
        this.f11795a = componentName;
    }

    public abstract void a(Intent intent);

    public final void b(int i6) {
        if (!this.f11796b) {
            this.f11796b = true;
            this.f11797c = i6;
        } else {
            if (this.f11797c == i6) {
                return;
            }
            StringBuilder p6 = AbstractC0025m0.p("Given job ID ", i6, " is different than previous ");
            p6.append(this.f11797c);
            throw new IllegalArgumentException(p6.toString());
        }
    }

    public void c() {
    }

    public void d() {
    }

    public void e() {
    }
}
