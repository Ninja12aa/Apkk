package g1;

import android.os.Parcel;
import android.os.Parcelable;
import h0.C1434e;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* renamed from: g1.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1343a {

    /* renamed from: a, reason: collision with root package name */
    public final C1434e f8951a;

    /* renamed from: b, reason: collision with root package name */
    public final C1434e f8952b;

    /* renamed from: c, reason: collision with root package name */
    public final C1434e f8953c;

    public AbstractC1343a(C1434e c1434e, C1434e c1434e2, C1434e c1434e3) {
        this.f8951a = c1434e;
        this.f8952b = c1434e2;
        this.f8953c = c1434e3;
    }

    public abstract C1344b a();

    public final Class b(Class cls) {
        String name = cls.getName();
        C1434e c1434e = this.f8953c;
        Class cls2 = (Class) c1434e.get(name);
        if (cls2 != null) {
            return cls2;
        }
        Class<?> cls3 = Class.forName(cls.getPackage().getName() + "." + cls.getSimpleName() + "Parcelizer", false, cls.getClassLoader());
        c1434e.put(cls.getName(), cls3);
        return cls3;
    }

    public final Method c(String str) {
        C1434e c1434e = this.f8951a;
        Method method = (Method) c1434e.get(str);
        if (method != null) {
            return method;
        }
        System.currentTimeMillis();
        Method declaredMethod = Class.forName(str, true, AbstractC1343a.class.getClassLoader()).getDeclaredMethod("read", AbstractC1343a.class);
        c1434e.put(str, declaredMethod);
        return declaredMethod;
    }

    public final Method d(Class cls) {
        String name = cls.getName();
        C1434e c1434e = this.f8952b;
        Method method = (Method) c1434e.get(name);
        if (method != null) {
            return method;
        }
        Class b2 = b(cls);
        System.currentTimeMillis();
        Method declaredMethod = b2.getDeclaredMethod("write", cls, AbstractC1343a.class);
        c1434e.put(cls.getName(), declaredMethod);
        return declaredMethod;
    }

    public abstract boolean e(int i5);

    public final int f(int i5, int i6) {
        return !e(i6) ? i5 : ((C1344b) this).f8955e.readInt();
    }

    public final Parcelable g(Parcelable parcelable, int i5) {
        if (!e(i5)) {
            return parcelable;
        }
        return ((C1344b) this).f8955e.readParcelable(C1344b.class.getClassLoader());
    }

    public final InterfaceC1345c h() {
        String readString = ((C1344b) this).f8955e.readString();
        if (readString == null) {
            return null;
        }
        try {
            return (InterfaceC1345c) c(readString).invoke(null, a());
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

    public abstract void i(int i5);

    public final void j(int i5, int i6) {
        i(i6);
        ((C1344b) this).f8955e.writeInt(i5);
    }

    public final void k(Parcelable parcelable, int i5) {
        i(i5);
        ((C1344b) this).f8955e.writeParcelable(parcelable, 0);
    }

    public final void l(InterfaceC1345c interfaceC1345c) {
        if (interfaceC1345c == null) {
            ((C1344b) this).f8955e.writeString(null);
            return;
        }
        try {
            ((C1344b) this).f8955e.writeString(b(interfaceC1345c.getClass()).getName());
            C1344b a3 = a();
            try {
                d(interfaceC1345c.getClass()).invoke(null, interfaceC1345c, a3);
                int i5 = a3.f8959i;
                if (i5 >= 0) {
                    int i6 = a3.f8954d.get(i5);
                    Parcel parcel = a3.f8955e;
                    int dataPosition = parcel.dataPosition();
                    parcel.setDataPosition(i6);
                    parcel.writeInt(dataPosition - i6);
                    parcel.setDataPosition(dataPosition);
                }
            } catch (ClassNotFoundException e6) {
                throw new RuntimeException("VersionedParcel encountered ClassNotFoundException", e6);
            } catch (IllegalAccessException e7) {
                throw new RuntimeException("VersionedParcel encountered IllegalAccessException", e7);
            } catch (NoSuchMethodException e8) {
                throw new RuntimeException("VersionedParcel encountered NoSuchMethodException", e8);
            } catch (InvocationTargetException e9) {
                if (!(e9.getCause() instanceof RuntimeException)) {
                    throw new RuntimeException("VersionedParcel encountered InvocationTargetException", e9);
                }
                throw ((RuntimeException) e9.getCause());
            }
        } catch (ClassNotFoundException e10) {
            throw new RuntimeException(interfaceC1345c.getClass().getSimpleName().concat(" does not have a Parcelizer"), e10);
        }
    }
}
