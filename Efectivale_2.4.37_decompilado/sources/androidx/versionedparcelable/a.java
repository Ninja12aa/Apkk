package androidx.versionedparcelable;

import android.os.Parcelable;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    protected final k.a f4769a;

    /* renamed from: b, reason: collision with root package name */
    protected final k.a f4770b;

    /* renamed from: c, reason: collision with root package name */
    protected final k.a f4771c;

    public a(k.a aVar, k.a aVar2, k.a aVar3) {
        this.f4769a = aVar;
        this.f4770b = aVar2;
        this.f4771c = aVar3;
    }

    private void N(VersionedParcelable versionedParcelable) {
        try {
            I(c(versionedParcelable.getClass()).getName());
        } catch (ClassNotFoundException e6) {
            throw new RuntimeException(versionedParcelable.getClass().getSimpleName() + " does not have a Parcelizer", e6);
        }
    }

    private Class c(Class cls) {
        Class cls2 = (Class) this.f4771c.get(cls.getName());
        if (cls2 == null) {
            Class<?> cls3 = Class.forName(String.format("%s.%sParcelizer", cls.getPackage().getName(), cls.getSimpleName()), false, cls.getClassLoader());
            this.f4771c.put(cls.getName(), cls3);
            return cls3;
        }
        return cls2;
    }

    private Method d(String str) {
        Method method = (Method) this.f4769a.get(str);
        if (method == null) {
            System.currentTimeMillis();
            Method declaredMethod = Class.forName(str, true, a.class.getClassLoader()).getDeclaredMethod("read", a.class);
            this.f4769a.put(str, declaredMethod);
            return declaredMethod;
        }
        return method;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private Method e(Class cls) {
        Method method = (Method) this.f4770b.get(cls.getName());
        if (method == null) {
            Class c7 = c(cls);
            System.currentTimeMillis();
            Method declaredMethod = c7.getDeclaredMethod("write", cls, a.class);
            this.f4770b.put(cls.getName(), declaredMethod);
            return declaredMethod;
        }
        return method;
    }

    protected abstract void A(byte[] bArr);

    public void B(byte[] bArr, int i6) {
        w(i6);
        A(bArr);
    }

    protected abstract void C(CharSequence charSequence);

    public void D(CharSequence charSequence, int i6) {
        w(i6);
        C(charSequence);
    }

    protected abstract void E(int i6);

    public void F(int i6, int i7) {
        w(i7);
        E(i6);
    }

    protected abstract void G(Parcelable parcelable);

    public void H(Parcelable parcelable, int i6) {
        w(i6);
        G(parcelable);
    }

    protected abstract void I(String str);

    public void J(String str, int i6) {
        w(i6);
        I(str);
    }

    protected void K(VersionedParcelable versionedParcelable, a aVar) {
        try {
            e(versionedParcelable.getClass()).invoke(null, versionedParcelable, aVar);
        } catch (ClassNotFoundException e6) {
            throw new RuntimeException("VersionedParcel encountered ClassNotFoundException", e6);
        } catch (IllegalAccessException e7) {
            throw new RuntimeException("VersionedParcel encountered IllegalAccessException", e7);
        } catch (NoSuchMethodException e8) {
            throw new RuntimeException("VersionedParcel encountered NoSuchMethodException", e8);
        } catch (InvocationTargetException e9) {
            if (e9.getCause() instanceof RuntimeException) {
                throw ((RuntimeException) e9.getCause());
            }
            throw new RuntimeException("VersionedParcel encountered InvocationTargetException", e9);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void L(VersionedParcelable versionedParcelable) {
        if (versionedParcelable == null) {
            I(null);
            return;
        }
        N(versionedParcelable);
        a b7 = b();
        K(versionedParcelable, b7);
        b7.a();
    }

    public void M(VersionedParcelable versionedParcelable, int i6) {
        w(i6);
        L(versionedParcelable);
    }

    protected abstract void a();

    protected abstract a b();

    public boolean f() {
        return false;
    }

    protected abstract boolean g();

    public boolean h(boolean z6, int i6) {
        if (!m(i6)) {
            return z6;
        }
        return g();
    }

    protected abstract byte[] i();

    public byte[] j(byte[] bArr, int i6) {
        if (!m(i6)) {
            return bArr;
        }
        return i();
    }

    protected abstract CharSequence k();

    public CharSequence l(CharSequence charSequence, int i6) {
        if (!m(i6)) {
            return charSequence;
        }
        return k();
    }

    protected abstract boolean m(int i6);

    protected VersionedParcelable n(String str, a aVar) {
        try {
            return (VersionedParcelable) d(str).invoke(null, aVar);
        } catch (ClassNotFoundException e6) {
            throw new RuntimeException("VersionedParcel encountered ClassNotFoundException", e6);
        } catch (IllegalAccessException e7) {
            throw new RuntimeException("VersionedParcel encountered IllegalAccessException", e7);
        } catch (NoSuchMethodException e8) {
            throw new RuntimeException("VersionedParcel encountered NoSuchMethodException", e8);
        } catch (InvocationTargetException e9) {
            if (e9.getCause() instanceof RuntimeException) {
                throw ((RuntimeException) e9.getCause());
            }
            throw new RuntimeException("VersionedParcel encountered InvocationTargetException", e9);
        }
    }

    protected abstract int o();

    public int p(int i6, int i7) {
        if (!m(i7)) {
            return i6;
        }
        return o();
    }

    protected abstract Parcelable q();

    public Parcelable r(Parcelable parcelable, int i6) {
        if (!m(i6)) {
            return parcelable;
        }
        return q();
    }

    protected abstract String s();

    public String t(String str, int i6) {
        if (!m(i6)) {
            return str;
        }
        return s();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public VersionedParcelable u() {
        String s6 = s();
        if (s6 == null) {
            return null;
        }
        return n(s6, b());
    }

    public VersionedParcelable v(VersionedParcelable versionedParcelable, int i6) {
        if (!m(i6)) {
            return versionedParcelable;
        }
        return u();
    }

    protected abstract void w(int i6);

    protected abstract void y(boolean z6);

    public void z(boolean z6, int i6) {
        w(i6);
        y(z6);
    }

    public void x(boolean z6, boolean z7) {
    }
}
