package androidx.fragment.app;

import android.view.ViewGroup;
import androidx.lifecycle.i;
import java.lang.reflect.Modifier;
import java.util.ArrayList;

/* loaded from: classes.dex */
public abstract class w {

    /* renamed from: a, reason: collision with root package name */
    private final j f3718a;

    /* renamed from: b, reason: collision with root package name */
    private final ClassLoader f3719b;

    /* renamed from: d, reason: collision with root package name */
    int f3721d;

    /* renamed from: e, reason: collision with root package name */
    int f3722e;

    /* renamed from: f, reason: collision with root package name */
    int f3723f;

    /* renamed from: g, reason: collision with root package name */
    int f3724g;

    /* renamed from: h, reason: collision with root package name */
    int f3725h;

    /* renamed from: i, reason: collision with root package name */
    boolean f3726i;

    /* renamed from: k, reason: collision with root package name */
    String f3728k;

    /* renamed from: l, reason: collision with root package name */
    int f3729l;

    /* renamed from: m, reason: collision with root package name */
    CharSequence f3730m;

    /* renamed from: n, reason: collision with root package name */
    int f3731n;

    /* renamed from: o, reason: collision with root package name */
    CharSequence f3732o;

    /* renamed from: p, reason: collision with root package name */
    ArrayList f3733p;

    /* renamed from: q, reason: collision with root package name */
    ArrayList f3734q;

    /* renamed from: s, reason: collision with root package name */
    ArrayList f3736s;

    /* renamed from: c, reason: collision with root package name */
    ArrayList f3720c = new ArrayList();

    /* renamed from: j, reason: collision with root package name */
    boolean f3727j = true;

    /* renamed from: r, reason: collision with root package name */
    boolean f3735r = false;

    static final class a {

        /* renamed from: a, reason: collision with root package name */
        int f3737a;

        /* renamed from: b, reason: collision with root package name */
        Fragment f3738b;

        /* renamed from: c, reason: collision with root package name */
        int f3739c;

        /* renamed from: d, reason: collision with root package name */
        int f3740d;

        /* renamed from: e, reason: collision with root package name */
        int f3741e;

        /* renamed from: f, reason: collision with root package name */
        int f3742f;

        /* renamed from: g, reason: collision with root package name */
        i.b f3743g;

        /* renamed from: h, reason: collision with root package name */
        i.b f3744h;

        a() {
        }

        a(int i10, Fragment fragment) {
            this.f3737a = i10;
            this.f3738b = fragment;
            i.b bVar = i.b.RESUMED;
            this.f3743g = bVar;
            this.f3744h = bVar;
        }

        a(int i10, Fragment fragment, i.b bVar) {
            this.f3737a = i10;
            this.f3738b = fragment;
            this.f3743g = fragment.mMaxState;
            this.f3744h = bVar;
        }
    }

    w(j jVar, ClassLoader classLoader) {
        this.f3718a = jVar;
        this.f3719b = classLoader;
    }

    public w b(int i10, Fragment fragment) {
        n(i10, fragment, null, 1);
        return this;
    }

    public w c(int i10, Fragment fragment, String str) {
        n(i10, fragment, str, 1);
        return this;
    }

    w d(ViewGroup viewGroup, Fragment fragment, String str) {
        fragment.mContainer = viewGroup;
        return c(viewGroup.getId(), fragment, str);
    }

    public w e(Fragment fragment, String str) {
        n(0, fragment, str, 1);
        return this;
    }

    void f(a aVar) {
        this.f3720c.add(aVar);
        aVar.f3739c = this.f3721d;
        aVar.f3740d = this.f3722e;
        aVar.f3741e = this.f3723f;
        aVar.f3742f = this.f3724g;
    }

    public w g(Fragment fragment) {
        f(new a(7, fragment));
        return this;
    }

    public abstract int h();

    public abstract int i();

    public abstract void j();

    public abstract void k();

    public w l(Fragment fragment) {
        f(new a(6, fragment));
        return this;
    }

    public w m() {
        if (this.f3726i) {
            throw new IllegalStateException("This transaction is already being added to the back stack");
        }
        this.f3727j = false;
        return this;
    }

    void n(int i10, Fragment fragment, String str, int i11) {
        Class<?> cls = fragment.getClass();
        int modifiers = cls.getModifiers();
        if (cls.isAnonymousClass() || !Modifier.isPublic(modifiers) || (cls.isMemberClass() && !Modifier.isStatic(modifiers))) {
            throw new IllegalStateException("Fragment " + cls.getCanonicalName() + " must be a public static class to be  properly recreated from instance state.");
        }
        if (str != null) {
            String str2 = fragment.mTag;
            if (str2 != null && !str.equals(str2)) {
                throw new IllegalStateException("Can't change tag of fragment " + fragment + ": was " + fragment.mTag + " now " + str);
            }
            fragment.mTag = str;
        }
        if (i10 != 0) {
            if (i10 == -1) {
                throw new IllegalArgumentException("Can't add fragment " + fragment + " with tag " + str + " to container view with no id");
            }
            int i12 = fragment.mFragmentId;
            if (i12 != 0 && i12 != i10) {
                throw new IllegalStateException("Can't change container ID of fragment " + fragment + ": was " + fragment.mFragmentId + " now " + i10);
            }
            fragment.mFragmentId = i10;
            fragment.mContainerId = i10;
        }
        f(new a(i11, fragment));
    }

    public w o(Fragment fragment) {
        f(new a(3, fragment));
        return this;
    }

    public w p(int i10, Fragment fragment) {
        return q(i10, fragment, null);
    }

    public w q(int i10, Fragment fragment, String str) {
        if (i10 == 0) {
            throw new IllegalArgumentException("Must use non-zero containerViewId");
        }
        n(i10, fragment, str, 2);
        return this;
    }

    public w r(int i10, int i11) {
        return s(i10, i11, 0, 0);
    }

    public w s(int i10, int i11, int i12, int i13) {
        this.f3721d = i10;
        this.f3722e = i11;
        this.f3723f = i12;
        this.f3724g = i13;
        return this;
    }

    public w t(Fragment fragment, i.b bVar) {
        f(new a(10, fragment, bVar));
        return this;
    }

    public w u(boolean z10) {
        this.f3735r = z10;
        return this;
    }
}
