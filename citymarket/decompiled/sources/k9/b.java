package k9;

import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.PrintStream;
import java.io.UnsupportedEncodingException;
import java.util.Properties;

/* loaded from: classes3.dex */
abstract class b {

    /* renamed from: a, reason: collision with root package name */
    private static boolean f30191a = false;

    /* renamed from: b, reason: collision with root package name */
    private static Properties f30192b = new Properties();

    /* renamed from: c, reason: collision with root package name */
    private static boolean f30193c = true;

    /* renamed from: d, reason: collision with root package name */
    static /* synthetic */ Class f30194d;

    static class a extends Error {

        /* renamed from: a, reason: collision with root package name */
        private Exception f30195a;

        a(String str, Exception exc) {
            super(str);
            this.f30195a = exc;
        }

        Exception a() {
            return this.f30195a;
        }
    }

    static {
        boolean z10 = true;
        try {
            String e10 = h.e("jaxp.debug");
            if (e10 == null || "false".equals(e10)) {
                z10 = false;
            }
            f30191a = z10;
        } catch (SecurityException unused) {
            f30191a = false;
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
        if (f30191a) {
            PrintStream printStream = System.err;
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("JAXP: ");
            stringBuffer.append(str);
            printStream.println(stringBuffer.toString());
        }
    }

    static Object c(String str, ClassLoader classLoader, String str2) {
        if (f30191a) {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("find factoryId =");
            stringBuffer.append(str);
            b(stringBuffer.toString());
        }
        try {
            String e10 = h.e(str);
            if (e10 != null && e10.length() > 0) {
                if (f30191a) {
                    StringBuffer stringBuffer2 = new StringBuffer();
                    stringBuffer2.append("found system property, value=");
                    stringBuffer2.append(e10);
                    b(stringBuffer2.toString());
                }
                return f(e10, classLoader, true);
            }
        } catch (SecurityException unused) {
        }
        try {
            String e11 = h.e("java.home");
            StringBuffer stringBuffer3 = new StringBuffer();
            stringBuffer3.append(e11);
            String str3 = File.separator;
            stringBuffer3.append(str3);
            stringBuffer3.append("lib");
            stringBuffer3.append(str3);
            stringBuffer3.append("stax.properties");
            String stringBuffer4 = stringBuffer3.toString();
            if (f30193c) {
                synchronized (f30192b) {
                    try {
                        if (f30193c) {
                            File file = new File(stringBuffer4);
                            f30193c = false;
                            if (h.a(file)) {
                                if (f30191a) {
                                    StringBuffer stringBuffer5 = new StringBuffer();
                                    stringBuffer5.append("Read properties file ");
                                    stringBuffer5.append(file);
                                    b(stringBuffer5.toString());
                                }
                                f30192b.load(h.c(file));
                            }
                        }
                    } finally {
                    }
                }
            }
            String property = f30192b.getProperty(str);
            if (property != null) {
                if (f30191a) {
                    StringBuffer stringBuffer6 = new StringBuffer();
                    stringBuffer6.append("found in $java.home/stax.properties, value=");
                    stringBuffer6.append(property);
                    b(stringBuffer6.toString());
                }
                return f(property, classLoader, true);
            }
        } catch (Exception e12) {
            if (f30191a) {
                e12.printStackTrace();
            }
        }
        Object e13 = e(str);
        if (e13 != null) {
            return e13;
        }
        if (str2 == null) {
            StringBuffer stringBuffer7 = new StringBuffer();
            stringBuffer7.append("Provider for ");
            stringBuffer7.append(str);
            stringBuffer7.append(" cannot be found");
            throw new a(stringBuffer7.toString(), null);
        }
        if (f30191a) {
            StringBuffer stringBuffer8 = new StringBuffer();
            stringBuffer8.append("loaded from fallback value: ");
            stringBuffer8.append(str2);
            b(stringBuffer8.toString());
        }
        return f(str2, classLoader, true);
    }

    static Object d(String str, String str2) {
        ClassLoader b10 = h.b();
        if (b10 == null) {
            Class cls = f30194d;
            if (cls == null) {
                cls = a("javax.xml.stream.FactoryFinder");
                f30194d = cls;
            }
            b10 = cls.getClassLoader();
        }
        return c(str, b10, str2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:48:0x0034, code lost:
    
        if (r0 == null) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x0021, code lost:
    
        if (r0 == null) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0023, code lost:
    
        r0 = a("javax.xml.stream.FactoryFinder");
        k9.b.f30194d = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0029, code lost:
    
        r0 = r0.getClassLoader();
        r2 = k9.h.d(r0, r6);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static Object e(String str) {
        Class cls;
        InputStream inputStream;
        BufferedReader bufferedReader;
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("META-INF/services/");
        stringBuffer.append(str);
        String stringBuffer2 = stringBuffer.toString();
        ClassLoader b10 = h.b();
        if (b10 != null) {
            inputStream = h.d(b10, stringBuffer2);
            if (inputStream == null) {
                cls = f30194d;
            }
        } else {
            cls = f30194d;
        }
        if (inputStream == null) {
            return null;
        }
        if (f30191a) {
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
                if (f30191a) {
                    StringBuffer stringBuffer4 = new StringBuffer();
                    stringBuffer4.append("found in resource, value=");
                    stringBuffer4.append(readLine);
                    b(stringBuffer4.toString());
                }
                return f(readLine, b10, false);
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
    private static Object f(String str, ClassLoader classLoader, boolean z10) {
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
                        Class cls = f30194d;
                        if (cls == null) {
                            cls = a("javax.xml.stream.FactoryFinder");
                            f30194d = cls;
                        }
                        classLoader = cls.getClassLoader();
                        if (classLoader != null) {
                            loadClass = classLoader.loadClass(str);
                        }
                    }
                    Object newInstance = loadClass.newInstance();
                    if (f30191a) {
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
            if (f30191a) {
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
