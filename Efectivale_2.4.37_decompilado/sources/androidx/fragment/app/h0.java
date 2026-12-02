package androidx.fragment.app;

import android.view.ViewGroup;
import androidx.fragment.app.strictmode.FragmentStrictMode;
import androidx.lifecycle.e;
import java.lang.reflect.Modifier;
import java.util.ArrayList;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class h0 {

    /* renamed from: a, reason: collision with root package name */
    private final u f3539a;

    /* renamed from: b, reason: collision with root package name */
    private final ClassLoader f3540b;

    /* renamed from: d, reason: collision with root package name */
    int f3542d;

    /* renamed from: e, reason: collision with root package name */
    int f3543e;

    /* renamed from: f, reason: collision with root package name */
    int f3544f;

    /* renamed from: g, reason: collision with root package name */
    int f3545g;

    /* renamed from: h, reason: collision with root package name */
    int f3546h;

    /* renamed from: i, reason: collision with root package name */
    boolean f3547i;

    /* renamed from: k, reason: collision with root package name */
    String f3549k;

    /* renamed from: l, reason: collision with root package name */
    int f3550l;

    /* renamed from: m, reason: collision with root package name */
    CharSequence f3551m;

    /* renamed from: n, reason: collision with root package name */
    int f3552n;

    /* renamed from: o, reason: collision with root package name */
    CharSequence f3553o;

    /* renamed from: p, reason: collision with root package name */
    ArrayList f3554p;

    /* renamed from: q, reason: collision with root package name */
    ArrayList f3555q;

    /* renamed from: s, reason: collision with root package name */
    ArrayList f3557s;

    /* renamed from: c, reason: collision with root package name */
    ArrayList f3541c = new ArrayList();

    /* renamed from: j, reason: collision with root package name */
    boolean f3548j = true;

    /* renamed from: r, reason: collision with root package name */
    boolean f3556r = false;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        int f3558a;

        /* renamed from: b, reason: collision with root package name */
        Fragment f3559b;

        /* renamed from: c, reason: collision with root package name */
        boolean f3560c;

        /* renamed from: d, reason: collision with root package name */
        int f3561d;

        /* renamed from: e, reason: collision with root package name */
        int f3562e;

        /* renamed from: f, reason: collision with root package name */
        int f3563f;

        /* renamed from: g, reason: collision with root package name */
        int f3564g;

        /* renamed from: h, reason: collision with root package name */
        e.b f3565h;

        /* renamed from: i, reason: collision with root package name */
        e.b f3566i;

        /* JADX INFO: Access modifiers changed from: package-private */
        public a() {
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public a(int i6, Fragment fragment) {
            this.f3558a = i6;
            this.f3559b = fragment;
            this.f3560c = false;
            e.b bVar = e.b.RESUMED;
            this.f3565h = bVar;
            this.f3566i = bVar;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public a(int i6, Fragment fragment, boolean z6) {
            this.f3558a = i6;
            this.f3559b = fragment;
            this.f3560c = z6;
            e.b bVar = e.b.RESUMED;
            this.f3565h = bVar;
            this.f3566i = bVar;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public h0(u uVar, ClassLoader classLoader) {
        this.f3539a = uVar;
        this.f3540b = classLoader;
    }

    public h0 b(int i6, Fragment fragment) {
        m(i6, fragment, null, 1);
        return this;
    }

    public h0 c(int i6, Fragment fragment, String str) {
        m(i6, fragment, str, 1);
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public h0 d(ViewGroup viewGroup, Fragment fragment, String str) {
        fragment.mContainer = viewGroup;
        return c(viewGroup.getId(), fragment, str);
    }

    public h0 e(Fragment fragment, String str) {
        m(0, fragment, str, 1);
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void f(a aVar) {
        this.f3541c.add(aVar);
        aVar.f3561d = this.f3542d;
        aVar.f3562e = this.f3543e;
        aVar.f3563f = this.f3544f;
        aVar.f3564g = this.f3545g;
    }

    public h0 g(String str) {
        if (this.f3548j) {
            this.f3547i = true;
            this.f3549k = str;
            return this;
        }
        throw new IllegalStateException("This FragmentTransaction is not allowed to be added to the back stack.");
    }

    public abstract int h();

    public abstract int i();

    public abstract void j();

    public abstract void k();

    public h0 l() {
        if (!this.f3547i) {
            this.f3548j = false;
            return this;
        }
        throw new IllegalStateException("This transaction is already being added to the back stack");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void m(int i6, Fragment fragment, String str, int i7) {
        String str2 = fragment.mPreviousWho;
        if (str2 != null) {
            FragmentStrictMode.h(fragment, str2);
        }
        Class<?> cls = fragment.getClass();
        int modifiers = cls.getModifiers();
        if (!cls.isAnonymousClass() && Modifier.isPublic(modifiers) && (!cls.isMemberClass() || Modifier.isStatic(modifiers))) {
            if (str != null) {
                String str3 = fragment.mTag;
                if (str3 != null && !str.equals(str3)) {
                    throw new IllegalStateException("Can't change tag of fragment " + fragment + ": was " + fragment.mTag + " now " + str);
                }
                fragment.mTag = str;
            }
            if (i6 != 0) {
                if (i6 != -1) {
                    int i8 = fragment.mFragmentId;
                    if (i8 != 0 && i8 != i6) {
                        throw new IllegalStateException("Can't change container ID of fragment " + fragment + ": was " + fragment.mFragmentId + " now " + i6);
                    }
                    fragment.mFragmentId = i6;
                    fragment.mContainerId = i6;
                } else {
                    throw new IllegalArgumentException("Can't add fragment " + fragment + " with tag " + str + " to container view with no id");
                }
            }
            f(new a(i7, fragment));
            return;
        }
        throw new IllegalStateException("Fragment " + cls.getCanonicalName() + " must be a public static class to be  properly recreated from instance state.");
    }

    public h0 n(Fragment fragment) {
        f(new a(3, fragment));
        return this;
    }

    public h0 o(int i6, Fragment fragment) {
        return p(i6, fragment, null);
    }

    public h0 p(int i6, Fragment fragment, String str) {
        if (i6 != 0) {
            m(i6, fragment, str, 2);
            return this;
        }
        throw new IllegalArgumentException("Must use non-zero containerViewId");
    }

    public h0 q(boolean z6) {
        this.f3556r = z6;
        return this;
    }

    public h0 r(int i6) {
        this.f3546h = i6;
        return this;
    }
}
