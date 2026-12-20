package org.apache.xerces.impl.dv;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.UnsupportedEncodingException;
import java.util.Properties;

/* loaded from: classes3.dex */
final class ObjectFactory {
    private static final int DEFAULT_LINE_LENGTH = 80;
    private static final String DEFAULT_PROPERTIES_FILENAME = "xerces.properties";
    private static final boolean DEBUG = isDebugEnabled();
    private static Properties fXercesProperties = null;
    private static long fLastModified = -1;

    static final class a extends Error {

        /* renamed from: a, reason: collision with root package name */
        private Exception f32440a;

        a(String str, Exception exc) {
            super(str);
            this.f32440a = exc;
        }
    }

    ObjectFactory() {
    }

    static Object createObject(String str, String str2) {
        return createObject(str, null, str2);
    }

    private static void debugPrintln(String str) {
        if (DEBUG) {
            System.err.println("XERCES: " + str);
        }
    }

    static ClassLoader findClassLoader() {
        ClassLoader a10 = g.a();
        ClassLoader g10 = g.g();
        for (ClassLoader classLoader = g10; a10 != classLoader; classLoader = g.e(classLoader)) {
            if (classLoader == null) {
                return a10;
            }
        }
        ClassLoader classLoader2 = ObjectFactory.class.getClassLoader();
        for (ClassLoader classLoader3 = g10; classLoader2 != classLoader3; classLoader3 = g.e(classLoader3)) {
            if (classLoader3 == null) {
                return classLoader2;
            }
        }
        return g10;
    }

    private static Object findJarServiceProvider(String str) {
        BufferedReader bufferedReader;
        ClassLoader classLoader;
        String str2 = "META-INF/services/" + str;
        ClassLoader findClassLoader = findClassLoader();
        InputStream f10 = g.f(findClassLoader, str2);
        if (f10 == null && findClassLoader != (classLoader = ObjectFactory.class.getClassLoader())) {
            f10 = g.f(classLoader, str2);
            findClassLoader = classLoader;
        }
        if (f10 == null) {
            return null;
        }
        if (DEBUG) {
            debugPrintln("found jar resource=" + str2 + " using ClassLoader: " + findClassLoader);
        }
        try {
            bufferedReader = new BufferedReader(new InputStreamReader(f10, "UTF-8"), 80);
        } catch (UnsupportedEncodingException unused) {
            bufferedReader = new BufferedReader(new InputStreamReader(f10), 80);
        }
        try {
            try {
                String readLine = bufferedReader.readLine();
                try {
                    bufferedReader.close();
                } catch (IOException unused2) {
                }
                if (readLine == null || "".equals(readLine)) {
                    return null;
                }
                if (DEBUG) {
                    debugPrintln("found in resource, value=" + readLine);
                }
                return newInstance(readLine, findClassLoader, false);
            } catch (IOException unused3) {
                return null;
            }
        } catch (IOException unused4) {
            bufferedReader.close();
            return null;
        } catch (Throwable th) {
            try {
                bufferedReader.close();
            } catch (IOException unused5) {
            }
            throw th;
        }
    }

    static Class findProviderClass(String str, ClassLoader classLoader, boolean z10) {
        SecurityManager securityManager = System.getSecurityManager();
        if (securityManager != null) {
            int lastIndexOf = str.lastIndexOf(46);
            securityManager.checkPackageAccess(lastIndexOf != -1 ? str.substring(0, lastIndexOf) : str);
        }
        if (classLoader != null) {
            try {
                return classLoader.loadClass(str);
            } catch (ClassNotFoundException e10) {
                if (!z10) {
                    throw e10;
                }
                ClassLoader classLoader2 = ObjectFactory.class.getClassLoader();
                if (classLoader2 != null) {
                    if (classLoader != classLoader2) {
                        return classLoader2.loadClass(str);
                    }
                    throw e10;
                }
            }
        }
        return Class.forName(str);
    }

    private static boolean isDebugEnabled() {
        try {
            String h10 = g.h("xerces.debug");
            if (h10 != null) {
                return !"false".equals(h10);
            }
            return false;
        } catch (SecurityException unused) {
            return false;
        }
    }

    static Object newInstance(String str, ClassLoader classLoader, boolean z10) {
        try {
            Class findProviderClass = findProviderClass(str, classLoader, z10);
            Object newInstance = findProviderClass.newInstance();
            if (DEBUG) {
                debugPrintln("created new instance of " + findProviderClass + " using ClassLoader: " + classLoader);
            }
            return newInstance;
        } catch (ClassNotFoundException e10) {
            throw new a("Provider " + str + " not found", e10);
        } catch (Exception e11) {
            throw new a("Provider " + str + " could not be instantiated: " + e11, e11);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x00b1, code lost:
    
        if (r5 != null) goto L120;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x00b3, code lost:
    
        r5.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x00bd, code lost:
    
        if (r5 == null) goto L52;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0074 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00cc A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v15 */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.io.File] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    static Object createObject(String str, String str2, String str3) {
        FileInputStream fileInputStream;
        String str4;
        File file;
        boolean z10;
        ?? r52;
        FileInputStream fileInputStream2;
        Properties properties;
        boolean z11 = DEBUG;
        if (z11) {
            debugPrintln("debug is on");
        }
        ClassLoader findClassLoader = findClassLoader();
        try {
            String h10 = g.h(str);
            if (h10 != null && h10.length() > 0) {
                if (z11) {
                    debugPrintln("found system property, value=" + h10);
                }
                return newInstance(h10, findClassLoader, true);
            }
        } catch (SecurityException unused) {
        }
        FileInputStream fileInputStream3 = null;
        if (str2 == null) {
            try {
                String h11 = g.h("java.home");
                StringBuilder sb2 = new StringBuilder();
                sb2.append(h11);
                String str5 = File.separator;
                sb2.append(str5);
                sb2.append("lib");
                sb2.append(str5);
                sb2.append(DEFAULT_PROPERTIES_FILENAME);
                str2 = sb2.toString();
                file = new File(str2);
            } catch (SecurityException unused2) {
                file = null;
            }
            try {
                z10 = g.b(file);
                r52 = file;
            } catch (SecurityException unused3) {
                fLastModified = -1L;
                fXercesProperties = null;
                z10 = false;
                r52 = file;
                synchronized (ObjectFactory.class) {
                }
            }
            synchronized (ObjectFactory.class) {
                try {
                    try {
                        long j10 = fLastModified;
                        if (j10 >= 0) {
                            if (z10) {
                                long d10 = g.d(r52);
                                fLastModified = d10;
                                if (j10 < d10) {
                                    fXercesProperties = new Properties();
                                    fileInputStream2 = g.c(r52);
                                    try {
                                        fXercesProperties.load(fileInputStream2);
                                    } catch (Exception unused4) {
                                        fXercesProperties = null;
                                        fLastModified = -1L;
                                    }
                                }
                            }
                            if (!z10) {
                                fLastModified = -1L;
                                fXercesProperties = null;
                            }
                            fileInputStream2 = null;
                        } else {
                            if (z10) {
                                fLastModified = g.d(r52);
                                fXercesProperties = new Properties();
                                fileInputStream2 = g.c(r52);
                                fXercesProperties.load(fileInputStream2);
                            }
                            fileInputStream2 = null;
                        }
                    } catch (Throwable th) {
                        th = th;
                        fileInputStream3 = r52;
                        if (fileInputStream3 != null) {
                            try {
                                fileInputStream3.close();
                            } catch (IOException unused5) {
                            }
                        }
                        throw th;
                    }
                } catch (Exception unused6) {
                    fileInputStream2 = null;
                } catch (Throwable th2) {
                    th = th2;
                    if (fileInputStream3 != null) {
                    }
                    throw th;
                }
            }
            properties = fXercesProperties;
            if (properties != null) {
                str4 = properties.getProperty(str);
            }
            str4 = null;
        } else {
            try {
                fileInputStream = g.c(new File(str2));
            } catch (Exception unused7) {
                fileInputStream = null;
            } catch (Throwable th3) {
                th = th3;
            }
            try {
                Properties properties2 = new Properties();
                properties2.load(fileInputStream);
                String property = properties2.getProperty(str);
                if (fileInputStream != null) {
                    try {
                        fileInputStream.close();
                    } catch (IOException unused8) {
                    }
                }
                str4 = property;
            } catch (Exception unused9) {
                if (fileInputStream != null) {
                    try {
                        fileInputStream.close();
                    } catch (IOException unused10) {
                    }
                }
                str4 = null;
                if (str4 != null) {
                }
            } catch (Throwable th4) {
                th = th4;
                fileInputStream3 = fileInputStream;
                if (fileInputStream3 != null) {
                    try {
                        fileInputStream3.close();
                    } catch (IOException unused11) {
                    }
                }
                throw th;
            }
        }
        if (str4 != null) {
            if (DEBUG) {
                debugPrintln("found in " + str2 + ", value=" + str4);
            }
            return newInstance(str4, findClassLoader, true);
        }
        Object findJarServiceProvider = findJarServiceProvider(str);
        if (findJarServiceProvider != null) {
            return findJarServiceProvider;
        }
        if (str3 == null) {
            throw new a("Provider for " + str + " cannot be found", null);
        }
        if (DEBUG) {
            debugPrintln("using fallback, value=" + str3);
        }
        return newInstance(str3, findClassLoader, true);
        properties = fXercesProperties;
        if (properties != null) {
        }
        str4 = null;
        if (str4 != null) {
        }
    }
}
