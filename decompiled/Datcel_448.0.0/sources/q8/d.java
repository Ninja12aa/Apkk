package q8;

import B.j;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.net.URL;
import java.security.AccessController;
import java.security.PrivilegedAction;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.ServiceConfigurationError;
import java.util.ServiceLoader;
import java.util.concurrent.LinkedBlockingQueue;
import q.C1124m;
import s8.e;
import s8.g;
import s8.h;
import s8.i;
import s8.k;

/* loaded from: classes.dex */
public abstract class d {

    /* renamed from: a, reason: collision with root package name */
    public static volatile int f15645a;

    /* renamed from: b, reason: collision with root package name */
    public static final e f15646b = new e(1);

    /* renamed from: c, reason: collision with root package name */
    public static final e f15647c = new e(0);

    /* renamed from: d, reason: collision with root package name */
    public static final boolean f15648d;

    /* renamed from: e, reason: collision with root package name */
    public static volatile e f15649e;

    /* renamed from: f, reason: collision with root package name */
    public static final String[] f15650f;

    static {
        String str;
        try {
            str = System.getProperty("slf4j.detectLoggerNameMismatch");
        } catch (SecurityException unused) {
            str = null;
        }
        f15648d = str == null ? false : str.equalsIgnoreCase("true");
        f15650f = new String[]{"2.0"};
    }

    public static ArrayList a() {
        ArrayList arrayList = new ArrayList();
        final ClassLoader classLoader = d.class.getClassLoader();
        String property = System.getProperty("slf4j.provider");
        e eVar = null;
        if (property != null && !property.isEmpty()) {
            try {
                String str = "Attempting to load provider \"" + property + "\" specified via \"slf4j.provider\" system property";
                int i9 = g.f16056a;
                if (j.d(2) >= j.d(g.f16057b)) {
                    g.b().println("SLF4J(I): " + str);
                }
                eVar = (e) classLoader.loadClass(property).getConstructor(new Class[0]).newInstance(new Object[0]);
            } catch (ClassCastException e9) {
                g.a("Specified SLF4JServiceProvider (" + property + ") does not implement SLF4JServiceProvider interface", e9);
            } catch (ClassNotFoundException e10) {
                e = e10;
                g.a("Failed to instantiate the specified SLF4JServiceProvider (" + property + ")", e);
            } catch (IllegalAccessException e11) {
                e = e11;
                g.a("Failed to instantiate the specified SLF4JServiceProvider (" + property + ")", e);
            } catch (InstantiationException e12) {
                e = e12;
                g.a("Failed to instantiate the specified SLF4JServiceProvider (" + property + ")", e);
            } catch (NoSuchMethodException e13) {
                e = e13;
                g.a("Failed to instantiate the specified SLF4JServiceProvider (" + property + ")", e);
            } catch (InvocationTargetException e14) {
                e = e14;
                g.a("Failed to instantiate the specified SLF4JServiceProvider (" + property + ")", e);
            }
        }
        if (eVar != null) {
            arrayList.add(eVar);
            return arrayList;
        }
        Iterator it = (System.getSecurityManager() == null ? ServiceLoader.load(e.class, classLoader) : (ServiceLoader) AccessController.doPrivileged(new PrivilegedAction() { // from class: q8.c
            @Override // java.security.PrivilegedAction
            public final Object run() {
                return ServiceLoader.load(e.class, classLoader);
            }
        })).iterator();
        while (it.hasNext()) {
            try {
                arrayList.add((e) it.next());
            } catch (ServiceConfigurationError e15) {
                String str2 = "A service provider failed to instantiate:\n" + e15.getMessage();
                g.b().println("SLF4J(E): " + str2);
            }
        }
        return arrayList;
    }

    public static b b(Class cls) {
        int i9;
        b c3 = c(cls.getName());
        if (f15648d) {
            s8.j jVar = k.f16068b;
            Class cls2 = null;
            if (jVar == null) {
                if (k.f16069c) {
                    jVar = null;
                } else {
                    try {
                        jVar = new s8.j();
                    } catch (SecurityException unused) {
                        jVar = null;
                    }
                    k.f16068b = jVar;
                    k.f16069c = true;
                }
            }
            if (jVar != null) {
                Class[] classContext = jVar.getClassContext();
                String name = k.class.getName();
                int i10 = 0;
                while (i10 < classContext.length && !name.equals(classContext[i10].getName())) {
                    i10++;
                }
                if (i10 >= classContext.length || (i9 = i10 + 2) >= classContext.length) {
                    throw new IllegalStateException("Failed to find org.slf4j.helpers.Util or its caller in the stack; this should not happen");
                }
                cls2 = classContext[i9];
            }
            if (cls2 != null && !cls2.isAssignableFrom(cls)) {
                g.c("Detected logger name mismatch. Given name: \"" + c3.getName() + "\"; computed name: \"" + cls2.getName() + "\".");
                g.c("See https://www.slf4j.org/codes.html#loggerNameMismatch for an explanation");
            }
        }
        return c3;
    }

    public static b c(String str) {
        e eVar;
        a aVar;
        if (f15645a == 0) {
            synchronized (d.class) {
                try {
                    if (f15645a == 0) {
                        f15645a = 1;
                        d();
                    }
                } finally {
                }
            }
        }
        int i9 = f15645a;
        if (i9 == 1) {
            eVar = f15646b;
        } else {
            if (i9 == 2) {
                throw new IllegalStateException("org.slf4j.LoggerFactory in failed state. Original exception was thrown EARLIER. See also https://www.slf4j.org/codes.html#unsuccessfulInit");
            }
            if (i9 == 3) {
                eVar = f15649e;
            } else {
                if (i9 != 4) {
                    throw new IllegalStateException("Unreachable code");
                }
                eVar = f15647c;
            }
        }
        switch (eVar.f16054a) {
            case 0:
                aVar = (C1124m) eVar.f16055b;
                break;
            default:
                aVar = (i) eVar.f16055b;
                break;
        }
        return aVar.b(str);
    }

    public static final void d() {
        try {
            ArrayList a2 = a();
            h(a2);
            if (a2.isEmpty()) {
                f15645a = 4;
                g.c("No SLF4J providers were found.");
                g.c("Defaulting to no-operation (NOP) logger implementation");
                g.c("See https://www.slf4j.org/codes.html#noProviders for further details.");
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                try {
                    ClassLoader classLoader = d.class.getClassLoader();
                    Enumeration<URL> systemResources = classLoader == null ? ClassLoader.getSystemResources("org/slf4j/impl/StaticLoggerBinder.class") : classLoader.getResources("org/slf4j/impl/StaticLoggerBinder.class");
                    while (systemResources.hasMoreElements()) {
                        linkedHashSet.add(systemResources.nextElement());
                    }
                } catch (IOException e9) {
                    g.a("Error getting resources from path", e9);
                }
                g(linkedHashSet);
            } else {
                f15649e = (e) a2.get(0);
                f15649e.getClass();
                f15649e.getClass();
                f15645a = 3;
                f(a2);
            }
            e();
            if (f15645a == 3) {
                try {
                    switch (f15649e.f16054a) {
                        case 0:
                            boolean z8 = false;
                            for (String str : f15650f) {
                                if ("2.0.99".startsWith(str)) {
                                    z8 = true;
                                }
                            }
                            if (z8) {
                                return;
                            }
                            g.c("The requested version 2.0.99 by your slf4j provider is not compatible with " + Arrays.asList(f15650f).toString());
                            g.c("See https://www.slf4j.org/codes.html#version_mismatch for further details.");
                            return;
                        default:
                            throw new UnsupportedOperationException();
                    }
                } catch (Throwable th) {
                    g.a("Unexpected problem occurred during version sanity check", th);
                }
            }
        } catch (Exception e10) {
            f15645a = 2;
            g.a("Failed to instantiate SLF4J LoggerFactory", e10);
            throw new IllegalStateException("Unexpected initialization failure", e10);
        }
    }

    public static void e() {
        e eVar = f15646b;
        synchronized (eVar) {
            try {
                ((i) eVar.f16055b).f16065a = true;
                i iVar = (i) eVar.f16055b;
                iVar.getClass();
                Iterator it = new ArrayList(iVar.f16066b.values()).iterator();
                while (it.hasNext()) {
                    h hVar = (h) it.next();
                    hVar.f16059b = c(hVar.f16058a);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        LinkedBlockingQueue linkedBlockingQueue = ((i) f15646b.f16055b).f16067c;
        int size = linkedBlockingQueue.size();
        ArrayList arrayList = new ArrayList(128);
        int i9 = 0;
        while (linkedBlockingQueue.drainTo(arrayList, 128) != 0) {
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                r8.b bVar = (r8.b) it2.next();
                if (bVar != null) {
                    h hVar2 = bVar.f15826b;
                    String str = hVar2.f16058a;
                    if (hVar2.f16059b == null) {
                        throw new IllegalStateException("Delegate logger cannot be null at this state.");
                    }
                    if (!(hVar2.f16059b instanceof s8.d)) {
                        if (!hVar2.B()) {
                            g.c(str);
                        } else if (hVar2.p(bVar.f15825a) && hVar2.B()) {
                            try {
                                hVar2.f16061d.invoke(hVar2.f16059b, bVar);
                            } catch (IllegalAccessException | IllegalArgumentException | InvocationTargetException unused) {
                            }
                        }
                    }
                }
                int i10 = i9 + 1;
                if (i9 == 0) {
                    if (bVar.f15826b.B()) {
                        g.c("A number (" + size + ") of logging calls during the initialization phase have been intercepted and are");
                        g.c("now being replayed. These are subject to the filtering rules of the underlying logging system.");
                        g.c("See also https://www.slf4j.org/codes.html#replay");
                    } else if (!(bVar.f15826b.f16059b instanceof s8.d)) {
                        g.c("The following set of substitute loggers may have been accessed");
                        g.c("during the initialization phase. Logging calls during this");
                        g.c("phase were not honored. However, subsequent logging calls to these");
                        g.c("loggers will work as normally expected.");
                        g.c("See also https://www.slf4j.org/codes.html#substituteLogger");
                    }
                }
                i9 = i10;
            }
            arrayList.clear();
        }
        i iVar2 = (i) f15646b.f16055b;
        iVar2.f16066b.clear();
        iVar2.f16067c.clear();
    }

    public static void f(ArrayList arrayList) {
        if (arrayList.isEmpty()) {
            throw new IllegalStateException("No providers were found which is impossible after successful initialization.");
        }
        if (arrayList.size() > 1) {
            String str = "Actual provider is of type [" + arrayList.get(0) + "]";
            int i9 = g.f16056a;
            if (j.d(2) >= j.d(g.f16057b)) {
                g.b().println("SLF4J(I): " + str);
                return;
            }
            return;
        }
        String str2 = "Connected with provider of type [" + ((e) arrayList.get(0)).getClass().getName() + "]";
        int i10 = g.f16056a;
        if (j.d(1) >= j.d(g.f16057b)) {
            g.b().println("SLF4J(D): " + str2);
        }
    }

    public static void g(LinkedHashSet linkedHashSet) {
        if (linkedHashSet.isEmpty()) {
            return;
        }
        g.c("Class path contains SLF4J bindings targeting slf4j-api versions 1.7.x or earlier.");
        Iterator it = linkedHashSet.iterator();
        while (it.hasNext()) {
            g.c("Ignoring binding found at [" + ((URL) it.next()) + "]");
        }
        g.c("See https://www.slf4j.org/codes.html#ignoredBindings for an explanation.");
    }

    public static void h(ArrayList arrayList) {
        if (arrayList.size() > 1) {
            g.c("Class path contains multiple SLF4J providers.");
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                g.c("Found provider [" + ((e) it.next()) + "]");
            }
            g.c("See https://www.slf4j.org/codes.html#multiple_bindings for an explanation.");
        }
    }
}
