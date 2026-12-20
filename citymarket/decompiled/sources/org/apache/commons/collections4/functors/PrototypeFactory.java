package org.apache.commons.collections4.functors;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import org.apache.commons.collections4.Factory;
import org.apache.commons.collections4.FunctorException;

/* loaded from: classes3.dex */
public class PrototypeFactory {

    static class PrototypeCloneFactory<T> implements Factory<T> {
        private transient Method iCloneMethod;
        private final T iPrototype;

        private PrototypeCloneFactory(T t10, Method method) {
            this.iPrototype = t10;
            this.iCloneMethod = method;
        }

        private void findCloneMethod() {
            try {
                this.iCloneMethod = this.iPrototype.getClass().getMethod("clone", null);
            } catch (NoSuchMethodException unused) {
                throw new IllegalArgumentException("PrototypeCloneFactory: The clone method must exist and be public ");
            }
        }

        @Override // org.apache.commons.collections4.Factory
        public T create() {
            if (this.iCloneMethod == null) {
                findCloneMethod();
            }
            try {
                return (T) this.iCloneMethod.invoke(this.iPrototype, null);
            } catch (IllegalAccessException e10) {
                throw new FunctorException("PrototypeCloneFactory: Clone method must be public", e10);
            } catch (InvocationTargetException e11) {
                throw new FunctorException("PrototypeCloneFactory: Clone method threw an exception", e11);
            }
        }
    }

    static class PrototypeSerializationFactory<T extends Serializable> implements Factory<T> {
        private final T iPrototype;

        private PrototypeSerializationFactory(T t10) {
            this.iPrototype = t10;
        }

        /* JADX WARN: Removed duplicated region for block: B:32:0x0050 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        @Override // org.apache.commons.collections4.Factory
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public T create() {
            Throwable th;
            ClassNotFoundException e10;
            IOException e11;
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(512);
            ByteArrayInputStream byteArrayInputStream = null;
            try {
                try {
                    new ObjectOutputStream(byteArrayOutputStream).writeObject(this.iPrototype);
                    ByteArrayInputStream byteArrayInputStream2 = new ByteArrayInputStream(byteArrayOutputStream.toByteArray());
                    try {
                        T t10 = (T) new ObjectInputStream(byteArrayInputStream2).readObject();
                        try {
                            byteArrayInputStream2.close();
                        } catch (IOException unused) {
                        }
                        try {
                            byteArrayOutputStream.close();
                        } catch (IOException unused2) {
                        }
                        return t10;
                    } catch (IOException e12) {
                        e11 = e12;
                        throw new FunctorException(e11);
                    } catch (ClassNotFoundException e13) {
                        e10 = e13;
                        throw new FunctorException(e10);
                    }
                } catch (Throwable th2) {
                    th = th2;
                    if (0 != 0) {
                        try {
                            byteArrayInputStream.close();
                        } catch (IOException unused3) {
                        }
                    }
                    try {
                        byteArrayOutputStream.close();
                        throw th;
                    } catch (IOException unused4) {
                        throw th;
                    }
                }
            } catch (IOException e14) {
                e11 = e14;
            } catch (ClassNotFoundException e15) {
                e10 = e15;
            } catch (Throwable th3) {
                th = th3;
                if (0 != 0) {
                }
                byteArrayOutputStream.close();
                throw th;
            }
        }
    }

    private PrototypeFactory() {
    }

    public static <T> Factory<T> prototypeFactory(T t10) {
        if (t10 == null) {
            return ConstantFactory.constantFactory(null);
        }
        try {
            try {
                return new PrototypeCloneFactory(t10, t10.getClass().getMethod("clone", null));
            } catch (NoSuchMethodException unused) {
                t10.getClass().getConstructor(t10.getClass());
                return new InstantiateFactory(t10.getClass(), new Class[]{t10.getClass()}, new Object[]{t10});
            }
        } catch (NoSuchMethodException unused2) {
            if (t10 instanceof Serializable) {
                return new PrototypeSerializationFactory((Serializable) t10);
            }
            throw new IllegalArgumentException("The prototype must be cloneable via a public clone method");
        }
    }
}
