package fe;

/* loaded from: classes3.dex */
class k implements g0 {
    k() {
    }

    private ClassLoader b() {
        return getClass().getClassLoader();
    }

    private static ClassLoader c() {
        return Thread.currentThread().getContextClassLoader();
    }

    private Class e(String str) {
        if (str.equals("byte")) {
            return Byte.TYPE;
        }
        if (str.equals("short")) {
            return Short.TYPE;
        }
        if (str.equals("int")) {
            return Integer.TYPE;
        }
        if (str.equals("long")) {
            return Long.TYPE;
        }
        if (str.equals("char")) {
            return Character.TYPE;
        }
        if (str.equals("float")) {
            return Float.TYPE;
        }
        if (str.equals("double")) {
            return Double.TYPE;
        }
        if (str.equals("boolean")) {
            return Boolean.TYPE;
        }
        if (str.equals("void")) {
            return Void.TYPE;
        }
        return null;
    }

    @Override // fe.g0
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public Class a(String str) {
        Class e10 = e(str);
        if (e10 != null) {
            return e10;
        }
        ClassLoader c10 = c();
        if (c10 == null) {
            c10 = b();
        }
        return c10.loadClass(str);
    }
}
