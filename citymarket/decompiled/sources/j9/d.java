package j9;

import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.PrintStream;
import java.io.UnsupportedEncodingException;
import java.util.Properties;

/* loaded from: classes3.dex */
abstract class d {

    /* renamed from: a, reason: collision with root package name */
    private static boolean f29758a = false;

    /* renamed from: b, reason: collision with root package name */
    private static Properties f29759b = new Properties();

    /* renamed from: c, reason: collision with root package name */
    private static boolean f29760c = true;

    /* renamed from: d, reason: collision with root package name */
    static /* synthetic */ Class f29761d;

    static class a extends Error {

        /* renamed from: a, reason: collision with root package name */
        private Exception f29762a;

        a(String str, Exception exc) {
            super(str);
            this.f29762a = exc;
        }

        Exception a() {
            return this.f29762a;
        }
    }

    static {
        boolean z10 = true;
        try {
            String e10 = m.e("jaxp.debug");
            if (e10 == null || "false".equals(e10)) {
                z10 = false;
            }
            f29758a = z10;
        } catch (SecurityException unused) {
            f29758a = false;
        }
    }

    static /* synthetic */ Class a(String str) {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException e10) {
            throw new NoClassDefFoundError(e10.getMessage());
        }
    }

    private static void b(String str) {
        if (f29758a) {
            PrintStream printStream = System.err;
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("JAXP: ");
            stringBuffer.append(str);
            printStream.println(stringBuffer.toString());
        }
    }

    static Object c(String str, String str2) {
        ClassLoader b10 = m.b();
        if (b10 == null) {
            Class cls = f29761d;
            if (cls == null) {
                cls = a("javax.xml.parsers.FactoryFinder");
                f29761d = cls;
            }
            b10 = cls.getClassLoader();
        }
        if (f29758a) {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("find factoryId =");
            stringBuffer.append(str);
            b(stringBuffer.toString());
        }
        try {
            String e10 = m.e(str);
            if (e10 != null && e10.length() > 0) {
                if (f29758a) {
                    StringBuffer stringBuffer2 = new StringBuffer();
                    stringBuffer2.append("found system property, value=");
                    stringBuffer2.append(e10);
                    b(stringBuffer2.toString());
                }
                return e(e10, b10, true);
            }
        } catch (SecurityException unused) {
        }
        try {
            String e11 = m.e("java.home");
            StringBuffer stringBuffer3 = new StringBuffer();
            stringBuffer3.append(e11);
            String str3 = File.separator;
            stringBuffer3.append(str3);
            stringBuffer3.append("lib");
            stringBuffer3.append(str3);
            stringBuffer3.append("jaxp.properties");
            String stringBuffer4 = stringBuffer3.toString();
            if (f29760c) {
                synchronized (f29759b) {
                    try {
                        if (f29760c) {
                            File file = new File(stringBuffer4);
                            f29760c = false;
                            if (m.a(file)) {
                                if (f29758a) {
                                    StringBuffer stringBuffer5 = new StringBuffer();
                                    stringBuffer5.append("Read properties file ");
                                    stringBuffer5.append(file);
                                    b(stringBuffer5.toString());
                                }
                                f29759b.load(m.c(file));
                            }
                        }
                    } finally {
                    }
                }
            }
            String property = f29759b.getProperty(str);
            if (property != null) {
                if (f29758a) {
                    StringBuffer stringBuffer6 = new StringBuffer();
                    stringBuffer6.append("found in $java.home/jaxp.properties, value=");
                    stringBuffer6.append(property);
                    b(stringBuffer6.toString());
                }
                return e(property, b10, true);
            }
        } catch (Exception e12) {
            if (f29758a) {
                e12.printStackTrace();
            }
        }
        Object d10 = d(str);
        if (d10 != null) {
            return d10;
        }
        if (str2 == null) {
            StringBuffer stringBuffer7 = new StringBuffer();
            stringBuffer7.append("Provider for ");
            stringBuffer7.append(str);
            stringBuffer7.append(" cannot be found");
            throw new a(stringBuffer7.toString(), null);
        }
        if (f29758a) {
            StringBuffer stringBuffer8 = new StringBuffer();
            stringBuffer8.append("loaded from fallback value: ");
            stringBuffer8.append(str2);
            b(stringBuffer8.toString());
        }
        return e(str2, b10, true);
    }

    /* JADX WARN: Code restructure failed: missing block: B:48:0x0034, code lost:
    
        if (r0 == null) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x0021, code lost:
    
        if (r0 == null) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0023, code lost:
    
        r0 = a("javax.xml.parsers.FactoryFinder");
        j9.d.f29761d = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0029, code lost:
    
        r0 = r0.getClassLoader();
        r2 = j9.m.d(r0, r6);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static Object d(String str) {
        Class cls;
        InputStream inputStream;
        BufferedReader bufferedReader;
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("META-INF/services/");
        stringBuffer.append(str);
        String stringBuffer2 = stringBuffer.toString();
        ClassLoader b10 = m.b();
        if (b10 != null) {
            inputStream = m.d(b10, stringBuffer2);
            if (inputStream == null) {
                cls = f29761d;
            }
        } else {
            cls = f29761d;
        }
        if (inputStream == null) {
            return null;
        }
        if (f29758a) {
            StringBuffer stringBuffer3 = new StringBuffer();
            stringBuffer3.append("found jar resource=");
            stringBuffer3.append(stringBuffer2);
            stringBuffer3.append(" using ClassLoader: ");
            stringBuffer3.append(b10);
            b(stringBuffer3.toString());
        }
        try {
            bufferedReader = new BufferedReader(new InputStreamReader(inputStream, "UTF-8"), 80);
        } catch (UnsupportedEncodingException unused) {
            bufferedReader = new BufferedReader(new InputStreamReader(inputStream), 80);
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
                if (f29758a) {
                    StringBuffer stringBuffer4 = new StringBuffer();
                    stringBuffer4.append("found in resource, value=");
                    stringBuffer4.append(readLine);
                    b(stringBuffer4.toString());
                }
                return e(readLine, b10, false);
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

    /* JADX WARN: Removed duplicated region for block: B:7:0x0033 A[Catch: Exception -> 0x0009, ClassNotFoundException -> 0x000b, TryCatch #1 {Exception -> 0x0009, blocks: (B:4:0x0004, B:5:0x002b, B:7:0x0033, B:11:0x000d, B:15:0x0015, B:17:0x0019, B:18:0x0021, B:20:0x0027, B:21:0x0050), top: B:10:0x000d }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    static Object e(String str, ClassLoader classLoader, boolean z10) {
        Class<?> loadClass;
        try {
            if (classLoader != null) {
                try {
                    try {
                        loadClass = classLoader.loadClass(str);
                    } catch (ClassNotFoundException e10) {
                        if (!z10) {
                            throw e10;
                        }
                        Class cls = f29761d;
                        if (cls == null) {
                            cls = a("javax.xml.parsers.FactoryFinder");
                            f29761d = cls;
                        }
                        classLoader = cls.getClassLoader();
                        if (classLoader != null) {
                            loadClass = classLoader.loadClass(str);
                        }
                    }
                    Object newInstance = loadClass.newInstance();
                    if (f29758a) {
                        StringBuffer stringBuffer = new StringBuffer();
                        stringBuffer.append("created new instance of ");
                        stringBuffer.append(loadClass);
                        stringBuffer.append(" using ClassLoader: ");
                        stringBuffer.append(classLoader);
                        b(stringBuffer.toString());
                    }
                    return newInstance;
                } catch (Exception e11) {
                    StringBuffer stringBuffer2 = new StringBuffer();
                    stringBuffer2.append("Provider ");
                    stringBuffer2.append(str);
                    stringBuffer2.append(" could not be instantiated: ");
                    stringBuffer2.append(e11);
                    throw new a(stringBuffer2.toString(), e11);
                }
            }
            loadClass = Class.forName(str);
            Object newInstance2 = loadClass.newInstance();
            if (f29758a) {
            }
            return newInstance2;
        } catch (ClassNotFoundException e12) {
            StringBuffer stringBuffer3 = new StringBuffer();
            stringBuffer3.append("Provider ");
            stringBuffer3.append(str);
            stringBuffer3.append(" not found");
            throw new a(stringBuffer3.toString(), e12);
        }
    }
}
