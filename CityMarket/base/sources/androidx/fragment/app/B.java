package androidx.fragment.app;

import androidx.annotation.NonNull;
import androidx.fragment.app.strictmode.FragmentStrictMode;
import androidx.lifecycle.Lifecycle;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: FragmentTransaction.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class B {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList<a> f14900a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f14901b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f14902c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f14903d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f14904e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f14905f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f14906g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f14907h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f14908i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public CharSequence f14909j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f14910k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public CharSequence f14911l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public ArrayList<String> f14912m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public ArrayList<String> f14913n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f14914o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public ArrayList<Runnable> f14915p;

    /* JADX INFO: compiled from: FragmentTransaction.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f14916a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public ComponentCallbacksC1470g f14917b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f14918c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f14919d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f14920e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f14921f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f14922g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public Lifecycle.State f14923h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public Lifecycle.State f14924i;

        public a() {
        }

        public a(int i10, ComponentCallbacksC1470g componentCallbacksC1470g) {
            this.f14916a = i10;
            this.f14917b = componentCallbacksC1470g;
            this.f14918c = false;
            Lifecycle.State state = Lifecycle.State.RESUMED;
            this.f14923h = state;
            this.f14924i = state;
        }

        public a(int i10, @NonNull ComponentCallbacksC1470g componentCallbacksC1470g, Lifecycle.State state) {
            this.f14916a = i10;
            this.f14917b = componentCallbacksC1470g;
            this.f14918c = false;
            this.f14923h = componentCallbacksC1470g.mMaxState;
            this.f14924i = state;
        }

        public a(int i10, ComponentCallbacksC1470g componentCallbacksC1470g, boolean z10) {
            this.f14916a = i10;
            this.f14917b = componentCallbacksC1470g;
            this.f14918c = z10;
            Lifecycle.State state = Lifecycle.State.RESUMED;
            this.f14923h = state;
            this.f14924i = state;
        }

        public a(a aVar) {
            this.f14916a = aVar.f14916a;
            this.f14917b = aVar.f14917b;
            this.f14918c = aVar.f14918c;
            this.f14919d = aVar.f14919d;
            this.f14920e = aVar.f14920e;
            this.f14921f = aVar.f14921f;
            this.f14922g = aVar.f14922g;
            this.f14923h = aVar.f14923h;
            this.f14924i = aVar.f14924i;
        }
    }

    @Deprecated
    public B() {
        this.f14900a = new ArrayList<>();
        this.f14914o = false;
    }

    public B(@NonNull C1477n c1477n, ClassLoader classLoader) {
        this.f14900a = new ArrayList<>();
        this.f14914o = false;
    }

    public B(@NonNull C1477n c1477n, ClassLoader classLoader, @NonNull B b10) {
        this(c1477n, classLoader);
        Iterator<a> it = b10.f14900a.iterator();
        while (it.hasNext()) {
            this.f14900a.add(new a(it.next()));
        }
        this.f14901b = b10.f14901b;
        this.f14902c = b10.f14902c;
        this.f14903d = b10.f14903d;
        this.f14904e = b10.f14904e;
        this.f14905f = b10.f14905f;
        this.f14906g = b10.f14906g;
        this.f14907h = b10.f14907h;
        this.f14910k = b10.f14910k;
        this.f14911l = b10.f14911l;
        this.f14908i = b10.f14908i;
        this.f14909j = b10.f14909j;
        if (b10.f14912m != null) {
            ArrayList<String> arrayList = new ArrayList<>();
            this.f14912m = arrayList;
            arrayList.addAll(b10.f14912m);
        }
        if (b10.f14913n != null) {
            ArrayList<String> arrayList2 = new ArrayList<>();
            this.f14913n = arrayList2;
            arrayList2.addAll(b10.f14913n);
        }
        this.f14914o = b10.f14914o;
    }

    public final void b(a aVar) {
        this.f14900a.add(aVar);
        aVar.f14919d = this.f14901b;
        aVar.f14920e = this.f14902c;
        aVar.f14921f = this.f14903d;
        aVar.f14922g = this.f14904e;
    }

    public void c(int i10, ComponentCallbacksC1470g componentCallbacksC1470g, String str, int i11) {
        String str2 = componentCallbacksC1470g.mPreviousWho;
        if (str2 != null) {
            FragmentStrictMode.d(componentCallbacksC1470g, str2);
        }
        Class<?> cls = componentCallbacksC1470g.getClass();
        int modifiers = cls.getModifiers();
        if (cls.isAnonymousClass() || !Modifier.isPublic(modifiers) || (cls.isMemberClass() && !Modifier.isStatic(modifiers))) {
            throw new IllegalStateException("Fragment " + cls.getCanonicalName() + " must be a public static class to be  properly recreated from instance state.");
        }
        if (str != null) {
            String str3 = componentCallbacksC1470g.mTag;
            if (str3 != null && !str.equals(str3)) {
                StringBuilder sb2 = new StringBuilder("Can't change tag of fragment ");
                sb2.append(componentCallbacksC1470g);
                sb2.append(": was ");
                throw new IllegalStateException(Dc.a.m(sb2, componentCallbacksC1470g.mTag, " now ", str));
            }
            componentCallbacksC1470g.mTag = str;
        }
        if (i10 != 0) {
            if (i10 == -1) {
                throw new IllegalArgumentException("Can't add fragment " + componentCallbacksC1470g + " with tag " + str + " to container view with no id");
            }
            int i12 = componentCallbacksC1470g.mFragmentId;
            if (i12 != 0 && i12 != i10) {
                throw new IllegalStateException("Can't change container ID of fragment " + componentCallbacksC1470g + ": was " + componentCallbacksC1470g.mFragmentId + " now " + i10);
            }
            componentCallbacksC1470g.mFragmentId = i10;
            componentCallbacksC1470g.mContainerId = i10;
        }
        b(new a(i11, componentCallbacksC1470g));
    }
}
