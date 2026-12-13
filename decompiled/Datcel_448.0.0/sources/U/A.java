package U;

import android.os.Build;
import android.view.View;
import java.nio.ByteBuffer;

/* loaded from: classes.dex */
public abstract class A {

    /* renamed from: a, reason: collision with root package name */
    public int f6613a;

    /* renamed from: b, reason: collision with root package name */
    public int f6614b;

    /* renamed from: c, reason: collision with root package name */
    public int f6615c;

    /* renamed from: d, reason: collision with root package name */
    public Object f6616d;

    public A() {
        if (Y7.b.f8096b == null) {
            Y7.b.f8096b = new Y7.b(17);
        }
    }

    public int a(int i9) {
        if (i9 < this.f6615c) {
            return ((ByteBuffer) this.f6616d).getShort(this.f6614b + i9);
        }
        return 0;
    }

    public abstract Object b(View view);

    public abstract void c(View view, Object obj);

    public void d(View view, Object obj) {
        Object tag;
        if (Build.VERSION.SDK_INT >= this.f6614b) {
            c(view, obj);
            return;
        }
        if (Build.VERSION.SDK_INT >= this.f6614b) {
            tag = b(view);
        } else {
            tag = view.getTag(this.f6613a);
            if (!((Class) this.f6616d).isInstance(tag)) {
                tag = null;
            }
        }
        if (e(tag, obj)) {
            View.AccessibilityDelegate d4 = L.d(view);
            C0277b c0277b = d4 == null ? null : d4 instanceof C0276a ? ((C0276a) d4).f6662a : new C0277b(d4);
            if (c0277b == null) {
                c0277b = new C0277b();
            }
            L.m(view, c0277b);
            view.setTag(this.f6613a, obj);
            L.h(view, this.f6615c);
        }
    }

    public abstract boolean e(Object obj, Object obj2);
}
