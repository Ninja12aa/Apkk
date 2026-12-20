package be;

import java.lang.reflect.Constructor;

/* loaded from: classes3.dex */
class e1 {

    /* renamed from: a, reason: collision with root package name */
    private final ge.a f5391a = new ge.b();

    private class a implements d1 {

        /* renamed from: a, reason: collision with root package name */
        private Object f5392a;

        /* renamed from: b, reason: collision with root package name */
        private Class f5393b;

        public a(Class cls) {
            this.f5393b = cls;
        }

        @Override // be.d1
        public boolean a() {
            return false;
        }

        @Override // be.d1
        public Object b(Object obj) {
            this.f5392a = obj;
            return obj;
        }

        @Override // be.d1
        public Object getInstance() {
            if (this.f5392a == null) {
                this.f5392a = e1.this.b(this.f5393b);
            }
            return this.f5392a;
        }

        @Override // be.d1
        public Class getType() {
            return this.f5393b;
        }
    }

    public d1 a(Class cls) {
        return new a(cls);
    }

    protected Object b(Class cls) {
        Constructor constructor = (Constructor) this.f5391a.a(cls);
        if (constructor == null) {
            constructor = cls.getDeclaredConstructor(new Class[0]);
            if (!constructor.isAccessible()) {
                constructor.setAccessible(true);
            }
            this.f5391a.b(cls, constructor);
        }
        return constructor.newInstance(new Object[0]);
    }
}
