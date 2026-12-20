package h2;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.UnsupportedEncodingException;
import java.util.HashSet;
import java.util.Hashtable;
import org.apache.commons.io.IOUtils;

/* loaded from: classes.dex */
public abstract class r0 {

    /* renamed from: a, reason: collision with root package name */
    static Hashtable f28523a = new Hashtable();

    /* renamed from: b, reason: collision with root package name */
    static Hashtable f28524b = new Hashtable();

    /* renamed from: c, reason: collision with root package name */
    static Hashtable f28525c = new Hashtable();

    /* renamed from: d, reason: collision with root package name */
    static Hashtable f28526d = null;

    /* renamed from: e, reason: collision with root package name */
    private static boolean f28527e = false;

    private static String a(String str, String str2, p0 p0Var) {
        return str + "=" + p0Var.getLanguage() + "," + str2;
    }

    public static String b(String str, String str2, String str3, p0 p0Var) {
        if (f28524b.get(str3) == null) {
            c(str3);
            f28524b.put(str3, str3);
        }
        String str4 = (String) f28523a.get(str);
        if (str4 != null) {
            str = str4;
        }
        return (String) f28526d.get(str3 + a(str, str2.replace(IOUtils.DIR_SEPARATOR_WINDOWS, '.'), p0Var));
    }

    private static void c(String str) {
        if (f28526d == null) {
            f28526d = new Hashtable();
        }
        try {
            InputStream a10 = l6.v.f30564l.a(str);
            if (a10 == null) {
                return;
            }
            f28527e = false;
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(a10, "UTF8"));
            while (true) {
                try {
                    String readLine = bufferedReader.readLine();
                    if (readLine == null) {
                        bufferedReader.close();
                        return;
                    }
                    d(readLine, str);
                } finally {
                }
            }
        } catch (FileNotFoundException | UnsupportedEncodingException | IOException e10) {
            System.err.println(e10.toString());
        }
    }

    private static void d(String str, String str2) {
        HashSet hashSet;
        if (str.trim().length() == 0) {
            return;
        }
        if (str.equals("[IdName]")) {
            f28527e = false;
            return;
        }
        if (str.equals("[Location]")) {
            f28527e = true;
            return;
        }
        if (!f28527e) {
            int lastIndexOf = str.lastIndexOf("=");
            if (lastIndexOf > 0) {
                f28523a.put(str.substring(lastIndexOf + 1, str.length()), str.substring(0, lastIndexOf));
                return;
            }
            return;
        }
        String[] split = str.split(",");
        if (split.length >= 4) {
            String str3 = split[0] + "," + split[1];
            String str4 = split[2].equals("I") ? str2 + "Resources/" + split[3] : split[3];
            f28526d.put(str2 + str3, str4);
            if (split.length <= 4 || split[4].trim().length() <= 0) {
                return;
            }
            for (String str5 : split[4].split("\\|")) {
                if (str5.trim().length() > 0) {
                    if (f28525c.containsKey(str4)) {
                        hashSet = (HashSet) f28525c.get(str4);
                    } else {
                        hashSet = new HashSet();
                        f28525c.put(str4, hashSet);
                    }
                    hashSet.add(str5.substring(1));
                }
            }
        }
    }
}
