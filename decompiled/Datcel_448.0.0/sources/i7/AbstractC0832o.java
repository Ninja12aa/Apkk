package i7;

import android.content.ComponentName;
import android.content.Intent;

/* renamed from: i7.o, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0832o {

    /* renamed from: a, reason: collision with root package name */
    public final ComponentName f12639a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f12640b;

    /* renamed from: c, reason: collision with root package name */
    public int f12641c;

    public AbstractC0832o(ComponentName componentName) {
        this.f12639a = componentName;
    }

    public abstract void a(Intent intent);

    public final void b(int i9) {
        if (!this.f12640b) {
            this.f12640b = true;
            this.f12641c = i9;
        } else {
            if (this.f12641c == i9) {
                return;
            }
            StringBuilder k2 = U4.e.k("Given job ID ", i9, " is different than previous ");
            k2.append(this.f12641c);
            throw new IllegalArgumentException(k2.toString());
        }
    }

    public void c() {
    }

    public void d() {
    }

    public void e() {
    }
}
