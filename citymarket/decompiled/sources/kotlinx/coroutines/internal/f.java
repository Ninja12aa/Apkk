package kotlinx.coroutines.internal;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.URL;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ServiceLoader;
import java.util.Set;
import java.util.jar.JarFile;
import java.util.zip.ZipEntry;

/* loaded from: classes3.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    public static final f f30348a = new f();

    private f() {
    }

    private final Object a(String str, ClassLoader classLoader, Class cls) {
        Class<?> cls2 = Class.forName(str, false, classLoader);
        if (cls.isAssignableFrom(cls2)) {
            return cls.cast(cls2.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]));
        }
        throw new IllegalArgumentException(("Expected service of class " + cls + ", but found " + cls2).toString());
    }

    private final List b(Class cls, ClassLoader classLoader) {
        try {
            return d(cls, classLoader);
        } catch (Throwable unused) {
            return o9.w.U(ServiceLoader.load(cls, classLoader));
        }
    }

    private final List e(URL url) {
        BufferedReader bufferedReader;
        String x02;
        String C0;
        String x03;
        String url2 = url.toString();
        if (!ha.q.B(url2, "jar", false, 2, null)) {
            bufferedReader = new BufferedReader(new InputStreamReader(url.openStream()));
            try {
                List f10 = f30348a.f(bufferedReader);
                x9.c.a(bufferedReader, null);
                return f10;
            } catch (Throwable th) {
                try {
                    throw th;
                } finally {
                }
            }
        }
        x02 = ha.r.x0(url2, "jar:file:", null, 2, null);
        C0 = ha.r.C0(x02, '!', null, 2, null);
        x03 = ha.r.x0(url2, "!/", null, 2, null);
        JarFile jarFile = new JarFile(C0, false);
        try {
            bufferedReader = new BufferedReader(new InputStreamReader(jarFile.getInputStream(new ZipEntry(x03)), "UTF-8"));
            try {
                List f11 = f30348a.f(bufferedReader);
                x9.c.a(bufferedReader, null);
                jarFile.close();
                return f11;
            } finally {
            }
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                try {
                    jarFile.close();
                    throw th3;
                } catch (Throwable th4) {
                    n9.b.a(th2, th4);
                    throw th2;
                }
            }
        }
    }

    private final List f(BufferedReader bufferedReader) {
        String D0;
        CharSequence G0;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        while (true) {
            String readLine = bufferedReader.readLine();
            if (readLine == null) {
                return o9.w.U(linkedHashSet);
            }
            D0 = ha.r.D0(readLine, "#", null, 2, null);
            G0 = ha.r.G0(D0);
            String obj = G0.toString();
            for (int i10 = 0; i10 < obj.length(); i10++) {
                char charAt = obj.charAt(i10);
                if (charAt != '.' && !Character.isJavaIdentifierPart(charAt)) {
                    throw new IllegalArgumentException(("Illegal service provider class name: " + obj).toString());
                }
            }
            if (obj.length() > 0) {
                linkedHashSet.add(obj);
            }
        }
    }

    public final List c() {
        o oVar;
        if (!g.a()) {
            return b(o.class, o.class.getClassLoader());
        }
        try {
            ArrayList arrayList = new ArrayList(2);
            o oVar2 = null;
            try {
                oVar = (o) o.class.cast(Class.forName("ja.a", true, o.class.getClassLoader()).getDeclaredConstructor(new Class[0]).newInstance(new Object[0]));
            } catch (ClassNotFoundException unused) {
                oVar = null;
            }
            if (oVar != null) {
                arrayList.add(oVar);
            }
            try {
                oVar2 = (o) o.class.cast(Class.forName("kotlinx.coroutines.test.internal.TestMainDispatcherFactory", true, o.class.getClassLoader()).getDeclaredConstructor(new Class[0]).newInstance(new Object[0]));
            } catch (ClassNotFoundException unused2) {
            }
            if (oVar2 == null) {
                return arrayList;
            }
            arrayList.add(oVar2);
            return arrayList;
        } catch (Throwable unused3) {
            return b(o.class, o.class.getClassLoader());
        }
    }

    public final List d(Class cls, ClassLoader classLoader) {
        Set X;
        ArrayList list = Collections.list(classLoader.getResources("META-INF/services/" + cls.getName()));
        aa.k.e(list, "list(this)");
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            o9.t.s(arrayList, f30348a.e((URL) it.next()));
        }
        X = o9.w.X(arrayList);
        if (!(!X.isEmpty())) {
            throw new IllegalArgumentException("No providers were loaded with FastServiceLoader".toString());
        }
        ArrayList arrayList2 = new ArrayList(o9.p.p(X, 10));
        Iterator it2 = X.iterator();
        while (it2.hasNext()) {
            arrayList2.add(f30348a.a((String) it2.next(), classLoader, cls));
        }
        return arrayList2;
    }
}
