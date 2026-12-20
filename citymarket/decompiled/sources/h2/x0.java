package h2;

import java.io.BufferedInputStream;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.PrintStream;
import java.io.PrintWriter;
import java.io.PushbackInputStream;
import java.lang.reflect.Field;
import java.net.URLEncoder;
import java.util.Date;
import java.util.Properties;
import java.util.Random;
import java.util.zip.DeflaterOutputStream;
import java.util.zip.InflaterInputStream;
import org.locationtech.spatial4j.io.PolyshapeWriter;

/* loaded from: classes.dex */
public final class x0 {

    /* renamed from: a, reason: collision with root package name */
    static Random f28597a = new Random(System.currentTimeMillis());

    private static File a(File file) {
        String parent = file.getParent();
        return parent == null ? file.isAbsolute() ? new File(File.separator) : new File(System.getProperty("user.dir")) : new File(parent);
    }

    public static String addExtension(String str, String str2) {
        if (str.indexOf(46) >= 0) {
            return str;
        }
        return str + "." + str2;
    }

    public static String addLastChar(String str, String str2) {
        return g.k(str, str2);
    }

    public static String addLastPathSeparator(String str) {
        return g.l(str);
    }

    public static void copyFile(File file, File file2) {
        FileOutputStream fileOutputStream;
        String[] list;
        if (!file.exists()) {
            throw new IOException("source not found: " + file);
        }
        if (!file.canRead()) {
            throw new IOException("source is unreadable: " + file);
        }
        if (file.isFile()) {
            if (!file2.exists()) {
                File a10 = a(file2);
                if (!a10.exists()) {
                    a10.mkdir();
                }
            } else if (file2.isDirectory()) {
                file2 = new File(file2 + File.separator + file);
            }
        } else if (file.isDirectory()) {
            if (file2.isFile()) {
                throw new IOException("cannot copy directory " + file + " to file " + file2);
            }
            if (!file2.exists()) {
                file2.mkdir();
            }
        }
        FileInputStream fileInputStream = null;
        if (!file.isFile()) {
            if (!file.isDirectory() || (list = file.list()) == null) {
                return;
            }
            FileOutputStream fileOutputStream2 = null;
            for (String str : list) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(file);
                String str2 = File.separator;
                sb2.append(str2);
                sb2.append(str);
                String sb3 = sb2.toString();
                String str3 = file2 + str2 + str;
                if (new File(sb3).isDirectory()) {
                    copyFile(new File(sb3), new File(str3));
                } else {
                    try {
                        FileInputStream fileInputStream2 = new FileInputStream(sb3);
                        try {
                            FileOutputStream fileOutputStream3 = new FileOutputStream(str3);
                            try {
                                byte[] bArr = new byte[1024];
                                while (true) {
                                    int read = fileInputStream2.read(bArr);
                                    if (read == -1) {
                                        try {
                                            break;
                                        } catch (IOException unused) {
                                        }
                                    } else {
                                        fileOutputStream3.write(bArr, 0, read);
                                    }
                                }
                                fileInputStream2.close();
                                try {
                                    fileOutputStream3.close();
                                } catch (IOException unused2) {
                                }
                                fileOutputStream2 = fileOutputStream3;
                                fileInputStream = fileInputStream2;
                            } catch (Throwable th) {
                                th = th;
                                fileOutputStream2 = fileOutputStream3;
                                fileInputStream = fileInputStream2;
                                if (fileInputStream != null) {
                                    try {
                                        fileInputStream.close();
                                    } catch (IOException unused3) {
                                    }
                                }
                                if (fileOutputStream2 == null) {
                                    throw th;
                                }
                                try {
                                    fileOutputStream2.close();
                                    throw th;
                                } catch (IOException unused4) {
                                    throw th;
                                }
                            }
                        } catch (Throwable th2) {
                            th = th2;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                    }
                }
            }
            return;
        }
        try {
            FileInputStream fileInputStream3 = new FileInputStream(file);
            try {
                fileOutputStream = new FileOutputStream(file2);
                try {
                    byte[] bArr2 = new byte[1024];
                    while (true) {
                        int read2 = fileInputStream3.read(bArr2);
                        if (read2 == -1) {
                            try {
                                break;
                            } catch (IOException unused5) {
                            }
                        } else {
                            fileOutputStream.write(bArr2, 0, read2);
                        }
                    }
                    fileInputStream3.close();
                    try {
                        fileOutputStream.close();
                    } catch (IOException unused6) {
                    }
                } catch (Throwable th4) {
                    th = th4;
                    fileInputStream = fileInputStream3;
                    if (fileInputStream != null) {
                        try {
                            fileInputStream.close();
                        } catch (IOException unused7) {
                        }
                    }
                    if (fileOutputStream == null) {
                        throw th;
                    }
                    try {
                        fileOutputStream.close();
                        throw th;
                    } catch (IOException unused8) {
                        throw th;
                    }
                }
            } catch (Throwable th5) {
                th = th5;
                fileOutputStream = null;
            }
        } catch (Throwable th6) {
            th = th6;
            fileOutputStream = null;
        }
    }

    public static void copyFileRetry(String str, String str2) {
        FileOutputStream fileOutputStream;
        FileInputStream fileInputStream;
        while (true) {
            try {
                fileOutputStream = new FileOutputStream(str2);
                break;
            } catch (IOException unused) {
                try {
                    Thread.sleep(500L);
                } catch (InterruptedException unused2) {
                }
                System.out.println("Retrying copy of " + str2);
            }
        }
        FileInputStream fileInputStream2 = null;
        try {
            try {
                try {
                    fileInputStream = new FileInputStream(str);
                } catch (IOException unused3) {
                }
            } catch (IOException e10) {
                e = e10;
            }
        } catch (Throwable th) {
            th = th;
        }
        try {
            try {
                byte[] bArr = new byte[4096];
                while (true) {
                    int read = fileInputStream.read(bArr);
                    if (read == -1) {
                        break;
                    } else {
                        fileOutputStream.write(bArr, 0, read);
                    }
                }
                fileInputStream.close();
            } catch (IOException e11) {
                e = e11;
                fileInputStream2 = fileInputStream;
                System.out.println("Error " + e.getMessage());
                if (fileInputStream2 != null) {
                    fileInputStream2.close();
                }
                fileOutputStream.close();
            } catch (Throwable th2) {
                th = th2;
                fileInputStream2 = fileInputStream;
                if (fileInputStream2 != null) {
                    try {
                        fileInputStream2.close();
                    } catch (IOException unused4) {
                    }
                }
                try {
                    fileOutputStream.close();
                    throw th;
                } catch (IOException unused5) {
                    throw th;
                }
            }
            fileOutputStream.close();
        } catch (IOException unused6) {
        }
    }

    public static String decodeString(String str) {
        try {
            InflaterInputStream inflaterInputStream = new InflaterInputStream(new ByteArrayInputStream(v6.c.a(str.getBytes())));
            String str2 = new String(g.M1(inflaterInputStream), "UTF8");
            inflaterInputStream.close();
            return str2;
        } catch (Exception e10) {
            System.err.println("[Decode String]: " + e10.toString());
            return "";
        }
    }

    public static void delTree(String str) {
        File file = new File(str);
        String[] list = file.list();
        if (list != null) {
            for (int i10 = 0; i10 < list.length; i10++) {
                File file2 = new File(str + "\\" + list[i10]);
                if (file2.isDirectory()) {
                    delTree(str + "\\" + list[i10]);
                } else if (!file2.delete()) {
                    throw new IOException("Can't delete " + file2.getName());
                }
            }
            if (file.delete()) {
                return;
            }
            throw new IOException("Can't delete " + file.getName());
        }
    }

    public static void displayURL(String str) {
        String str2 = null;
        try {
            if (isWindowsPlatform()) {
                str2 = "rundll32 url.dll,FileProtocolHandler " + str;
                Runtime.getRuntime().exec(str2);
            } else {
                str2 = "netscape -remote openURL(" + str + ")";
                try {
                    if (Runtime.getRuntime().exec(str2).waitFor() != 0) {
                        str2 = "netscape " + str;
                        Runtime.getRuntime().exec(str2);
                    }
                } catch (InterruptedException e10) {
                    PrintStream printStream = System.err;
                    printStream.println("Error bringing up browser, cmd='" + str2 + "'");
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("Caught: ");
                    sb2.append(e10);
                    printStream.println(sb2.toString());
                }
            }
        } catch (IOException e11) {
            PrintStream printStream2 = System.err;
            printStream2.println("Could not invoke browser, command=" + str2);
            printStream2.println("Caught: " + e11);
        }
    }

    public static void dumpStack() {
        new Throwable().printStackTrace();
    }

    public static String encodeJSConstant(String str) {
        String str2;
        StringBuffer stringBuffer = new StringBuffer();
        for (int i10 = 0; i10 < str.length(); i10++) {
            char charAt = str.charAt(i10);
            if (charAt == '\r') {
                str2 = "\\015";
            } else if (charAt == '\"') {
                str2 = "\\042";
            } else if (charAt == '\'') {
                str2 = "\\047";
            } else if (charAt != '\\') {
                switch (charAt) {
                    case '\b':
                        str2 = "\\010";
                        break;
                    case '\t':
                        str2 = "\\011";
                        break;
                    case '\n':
                        str2 = "\\012";
                        break;
                    case 11:
                        str2 = "\\013";
                        break;
                    default:
                        stringBuffer.append(charAt);
                        continue;
                }
            } else {
                str2 = "\\134";
            }
            stringBuffer.append(str2);
        }
        return stringBuffer.toString();
    }

    public static String encodeParm(String str) {
        return URLEncoder.encode(str);
    }

    public static String encodeStaticParm(String str) {
        return encodeParm(str);
    }

    public static String encodeString(String str) {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            DeflaterOutputStream deflaterOutputStream = new DeflaterOutputStream(byteArrayOutputStream);
            deflaterOutputStream.write(str.getBytes("UTF8"));
            deflaterOutputStream.close();
            return new String(v6.c.b(byteArrayOutputStream.toByteArray()));
        } catch (Exception e10) {
            System.err.println("[Encode String]: " + e10.toString());
            return "";
        }
    }

    public static String encodeURL(String str) {
        return v6.e.a(str);
    }

    public static void error(Object obj, String str) {
        System.err.println(str);
    }

    public static void errorHandler(String str, Exception exc) {
        System.err.println(Thread.currentThread() + ": " + getStackTraceAsString(exc));
        msg(Thread.currentThread() + " - " + str + " : " + exc.getMessage());
    }

    public static String fromBase64(String str) {
        try {
            return new String(v6.c.a(str.getBytes("UTF8")), "UTF8");
        } catch (Exception e10) {
            System.err.println("[fromBase64 String]: " + e10.toString());
            return "";
        }
    }

    public static String getCurrentThreadId() {
        return t6.c.a().a();
    }

    public static String getExtension(String str) {
        int lastIndexOf;
        if (str == null || (lastIndexOf = str.lastIndexOf(46)) < 0) {
            return null;
        }
        return str.substring(lastIndexOf + 1);
    }

    public static Field getField(Object obj, String str) {
        for (Class<?> cls = obj.getClass(); cls != null; cls = cls.getSuperclass()) {
            Field[] declaredFields = cls.getDeclaredFields();
            for (int i10 = 0; i10 < declaredFields.length; i10++) {
                if (declaredFields[i10].getName().equals(str)) {
                    return declaredFields[i10];
                }
            }
        }
        return null;
    }

    public static Object getFieldValue(Object obj, String str) {
        try {
            Field field = getField(obj, str);
            if (field == null) {
                return null;
            }
            return field.get(obj);
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    public static String getJDBC_DRIVER(v6.w wVar, String str) {
        String i10 = wVar.i(str, "JDBC_DRIVER", "");
        return i10.equals("CUSTOM") ? wVar.i(str, "JDBC_CUSTOM_DRIVER", "") : i10;
    }

    public static char getMnemonic(String str) {
        int lastIndexOf = str.lastIndexOf("&");
        return (lastIndexOf < 0 || lastIndexOf >= str.length() + (-1)) ? PolyshapeWriter.KEY_SEPERATOR : str.charAt(lastIndexOf + 1);
    }

    public static String getPackageName(String str) {
        return str.indexOf(46) < 0 ? "" : str.substring(0, str.lastIndexOf(46));
    }

    public static String getStackTraceAsString(Throwable th) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        th.printStackTrace(new PrintWriter((OutputStream) byteArrayOutputStream, true));
        return byteArrayOutputStream.toString();
    }

    public static String getSystemProperty(String str, String str2) {
        String property = System.getProperty(str);
        return property == null ? str2 : property;
    }

    public static String getTempFileName(String str) {
        String str2;
        if (str.trim().length() != 0) {
            str = "." + str;
        }
        do {
            str2 = ((int) (f28597a.nextDouble() * 1.0E7d)) + str;
        } while (new File(str2).exists());
        return str2;
    }

    public static boolean hasExtension(String str, String str2) {
        return str.toLowerCase().endsWith(str2.toLowerCase());
    }

    public static boolean isClassPresent(String str) {
        try {
            Class.forName(str);
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    public static boolean isNullDate(Date date, Date date2) {
        long time = date.getTime() - date2.getTime();
        if (time < 0) {
            time = -time;
        }
        return time < 86400000;
    }

    public static boolean isWindowsPlatform() {
        String property = System.getProperty("os.name");
        return property != null && property.startsWith("Windows");
    }

    public static boolean loadModelProperties(String str, Properties properties) {
        try {
            InputStream d10 = y0.d(str);
            if (d10 == null) {
                return loadProperties(str, properties);
            }
            properties.load(d10);
            d10.close();
            return true;
        } catch (IOException unused) {
            System.err.println("Can't read " + str);
            return false;
        }
    }

    public static boolean loadProperties(String str, Properties properties) {
        try {
            FileInputStream fileInputStream = new FileInputStream(str);
            properties.load(new BufferedInputStream(fileInputStream));
            fileInputStream.close();
            return true;
        } catch (IOException unused) {
            if (str.equals("developer.properties")) {
                return false;
            }
            System.err.println("error opening " + str);
            return false;
        }
    }

    public static void msg(Object obj, String str) {
        System.out.println(str);
    }

    public static void msgBox(String str) {
    }

    public static void printStackTrace(String str, int i10) {
        try {
            throw new Error(str);
        } catch (Throwable th) {
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                th.printStackTrace(new PrintStream((OutputStream) byteArrayOutputStream, true));
                byteArrayOutputStream.close();
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new ByteArrayInputStream(byteArrayOutputStream.toByteArray())));
                bufferedReader.readLine();
                bufferedReader.readLine();
                System.err.println("*** Showing " + i10 + " lines of trace [" + str + "]");
                for (int i11 = 0; i11 < i10; i11++) {
                    String readLine = bufferedReader.readLine();
                    if (readLine == null) {
                        break;
                    }
                    System.err.println(readLine);
                }
                bufferedReader.close();
            } catch (Throwable unused) {
            }
        }
    }

    public static void printTrace() {
        try {
            throw new Exception();
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    public static String quoteString(String str) {
        return quoteString(str, false);
    }

    public static final String readLine(InputStream inputStream) {
        int read;
        char[] cArr = new char[128];
        int length = cArr.length;
        int i10 = 0;
        char[] cArr2 = cArr;
        while (true) {
            read = inputStream.read();
            if (read == -1 || read == 10) {
                break;
            }
            if (read != 13) {
                length--;
                if (length < 0) {
                    int i11 = i10 + 128;
                    char[] cArr3 = new char[i11];
                    System.arraycopy(cArr, 0, cArr3, 0, i10);
                    cArr = cArr3;
                    length = (i11 - i10) - 1;
                    cArr2 = cArr;
                }
                cArr2[i10] = (char) read;
                i10++;
            } else {
                int read2 = inputStream.read();
                if (read2 != 10) {
                    if (!(inputStream instanceof PushbackInputStream)) {
                        inputStream = new PushbackInputStream(inputStream);
                    }
                    ((PushbackInputStream) inputStream).unread(read2);
                }
            }
        }
        if (read == -1 && i10 == 0) {
            return null;
        }
        return String.copyValueOf(cArr2, 0, i10);
    }

    public static String removeExtension(String str) {
        return str.indexOf(46) == -1 ? str : str.substring(0, str.indexOf(46));
    }

    public static String removeMnemonicKey(String str) {
        int lastIndexOf = str.lastIndexOf(38);
        if (lastIndexOf < 0 || lastIndexOf >= str.length() - 1) {
            return str;
        }
        if (lastIndexOf == 0) {
            return str.substring(1);
        }
        return str.substring(0, lastIndexOf) + str.substring(lastIndexOf + 1, str.length());
    }

    public static String replaceString(String str, String str2, String str3) {
        String str4 = "";
        int i10 = 0;
        while (true) {
            int indexOf = str.indexOf(str2, i10);
            if (indexOf == -1) {
                return str4 + str.substring(i10);
            }
            str4 = str4 + str.substring(i10, indexOf) + str3;
            i10 = str2.length() + indexOf;
        }
    }

    public static String setExtension(String str, String str2) {
        int lastIndexOf = str.lastIndexOf(46);
        if (lastIndexOf >= 0) {
            str = str.substring(0, lastIndexOf);
        }
        if (str.charAt(str.length() - 1) != '.') {
            str = str + ".";
        }
        return str + str2;
    }

    public static boolean setFieldValue(Object obj, String str, Object obj2) {
        try {
            Field field = getField(obj, str);
            if (field == null) {
                return false;
            }
            try {
                field.getClass().getMethod("setAccessible", Boolean.TYPE).invoke(field, new Boolean(true));
            } catch (Exception unused) {
            }
            field.set(obj, obj2);
            return true;
        } catch (Throwable th) {
            th.printStackTrace();
            return false;
        }
    }

    public static byte setSystemProperty(String str, String str2) {
        System.getProperties().put(str, str2);
        return (byte) 0;
    }

    public static String toBase64(String str) {
        try {
            return new String(v6.c.b(str.getBytes("UTF8")));
        } catch (Exception e10) {
            System.err.println("[toBase64 String]: " + e10.toString());
            return "";
        }
    }

    public static String trimSpaces(String str) {
        return g.F2(str);
    }

    public static void waitKey() {
        try {
            InputStream inputStream = System.in;
            do {
                inputStream.read();
                inputStream = System.in;
            } while (inputStream.available() != 0);
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    public static String encodeParm(String str, String str2) {
        try {
            return (String) Class.forName("java.net.URLEncoder").getMethod("encode", String.class, String.class).invoke(null, str, str2);
        } catch (Exception unused) {
            System.out.println("ERROR");
            return encodeParm(str);
        }
    }

    public static String getTempFileName(String str, String str2, String str3) {
        String trim = str2.trim();
        String trim2 = str3.trim();
        if (!str.equals("")) {
            String str4 = File.separator;
            if (!str.endsWith(str4)) {
                str = str + str4;
            }
        }
        return str + trim + getTempFileName(trim2);
    }

    public static void msg(String str) {
        System.err.println(str);
    }

    public static String quoteString(String str, boolean z10) {
        return g.H1(str, z10, true);
    }

    public static String quoteString(String str, boolean z10, boolean z11) {
        return g.H1(str, z10, z11);
    }
}
