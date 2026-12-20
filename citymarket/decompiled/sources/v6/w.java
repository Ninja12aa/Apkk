package v6;

import h2.y0;
import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes.dex */
public class w {

    /* renamed from: m, reason: collision with root package name */
    private static ConcurrentHashMap f34754m;

    /* renamed from: a, reason: collision with root package name */
    private File f34756a;

    /* renamed from: c, reason: collision with root package name */
    private BufferedReader f34758c;

    /* renamed from: h, reason: collision with root package name */
    private String f34763h;

    /* renamed from: i, reason: collision with root package name */
    private String f34764i;

    /* renamed from: j, reason: collision with root package name */
    private InputStream f34765j;

    /* renamed from: l, reason: collision with root package name */
    public static final p6.a f34753l = p6.b.a(w.class);

    /* renamed from: n, reason: collision with root package name */
    private static String f34755n = "confmapping.json";

    /* renamed from: b, reason: collision with root package name */
    private Hashtable f34757b = new Hashtable();

    /* renamed from: d, reason: collision with root package name */
    private boolean f34759d = false;

    /* renamed from: e, reason: collision with root package name */
    private long f34760e = 0;

    /* renamed from: f, reason: collision with root package name */
    private String f34761f = "7E2E22D26FF2989E2444852A85E57867";

    /* renamed from: g, reason: collision with root package name */
    private String f34762g = "7E2E22D26FF2989E2444852A85E57867";

    /* renamed from: k, reason: collision with root package name */
    private Object f34766k = new Object();

    class a {

        /* renamed from: a, reason: collision with root package name */
        int f34767a;

        /* renamed from: b, reason: collision with root package name */
        String f34768b;

        /* renamed from: c, reason: collision with root package name */
        String f34769c;

        /* renamed from: d, reason: collision with root package name */
        String f34770d;

        /* renamed from: e, reason: collision with root package name */
        String f34771e;

        a() {
        }

        public void a(String str) {
            this.f34768b = "";
            this.f34769c = "";
            this.f34770d = "";
            this.f34767a = 2;
            if (str.indexOf(61) >= 0) {
                this.f34769c = str.substring(0, str.indexOf(61)).trim();
                this.f34770d = str.substring(str.indexOf(61) + 1, str.length()).trim();
                return;
            }
            int indexOf = str.indexOf(91);
            if (indexOf == 0) {
                this.f34768b = str.substring(indexOf + 1, str.indexOf(93)).trim();
                this.f34767a = 1;
                return;
            }
            if (str.trim().indexOf(59) == 0) {
                this.f34771e = str.trim();
                this.f34767a = 3;
            } else {
                if (str.trim().equals("")) {
                    this.f34767a = 4;
                    return;
                }
                System.err.println("Unrecognized line " + str);
            }
        }
    }

    class b {

        /* renamed from: a, reason: collision with root package name */
        String f34773a;

        /* renamed from: b, reason: collision with root package name */
        Hashtable f34774b;

        public b(String str, Hashtable hashtable) {
            this.f34773a = str;
            this.f34774b = hashtable;
        }
    }

    class c {

        /* renamed from: a, reason: collision with root package name */
        int f34776a;

        /* renamed from: b, reason: collision with root package name */
        String f34777b;

        /* renamed from: c, reason: collision with root package name */
        String f34778c;

        public c(int i10, String str, String str2) {
            this.f34776a = i10;
            this.f34777b = str;
            this.f34778c = str2;
        }
    }

    public w(InputStream inputStream) {
        if (inputStream == null) {
            throw new IOException("Null inputStream");
        }
        this.f34758c = new BufferedReader(new InputStreamReader(inputStream));
        o();
    }

    private void a() {
        String d10 = d(0);
        this.f34764i = d10;
        if (d10 != null) {
            return;
        }
        InputStream inputStream = this.f34765j;
        if (inputStream == null) {
            this.f34764i = this.f34762g;
            return;
        }
        try {
            this.f34764i = new w(inputStream).i("Encryption", "ServerKey", null);
        } catch (Exception e10) {
            f34753l.f("Could not read ServerKey from InputStream", e10);
        }
        String str = this.f34764i;
        if (str == null) {
            str = this.f34762g;
        }
        this.f34764i = str;
    }

    private void b() {
        String d10 = d(1);
        this.f34763h = d10;
        if (d10 != null) {
            return;
        }
        InputStream inputStream = this.f34765j;
        if (inputStream == null) {
            this.f34763h = this.f34761f;
            return;
        }
        try {
            this.f34763h = new w(inputStream).i("Encryption", "SiteKey", null);
        } catch (Exception unused) {
        }
        String str = this.f34763h;
        if (str == null) {
            str = this.f34761f;
        }
        this.f34763h = str;
    }

    static ConcurrentHashMap c() {
        ConcurrentHashMap concurrentHashMap;
        if (f34754m == null) {
            File file = new File(h2.c.b().d() + File.separatorChar + "WEB-INF", f34755n);
            if (!file.exists()) {
                file = new File(f34755n);
            }
            if (file.isFile()) {
                try {
                    m9.e eVar = new m9.e(new m(file).a(""));
                    f34754m = new ConcurrentHashMap();
                    Iterator g10 = eVar.g();
                    while (g10.hasNext()) {
                        String str = (String) g10.next();
                        f34754m.put(str, eVar.e(str));
                    }
                } catch (Exception unused) {
                    concurrentHashMap = new ConcurrentHashMap();
                }
            } else {
                concurrentHashMap = new ConcurrentHashMap();
            }
            f34754m = concurrentHashMap;
        }
        return f34754m;
    }

    private String e(String str, String str2) {
        return (str == null || str.isEmpty() || str == "Client") ? str2 : String.format("%s:%s", str, str2);
    }

    private String g(String str, String str2) {
        String e10 = e(str, str2);
        if (n(e10)) {
            return (String) c().get(e10);
        }
        return null;
    }

    private String l(String str, String str2) {
        c cVar;
        String a10 = g.a(str, str2, g(str, str2));
        if (a10 != null) {
            return a10;
        }
        b bVar = (b) this.f34757b.get(str.toUpperCase());
        Hashtable hashtable = bVar != null ? bVar.f34774b : null;
        if (hashtable == null || (cVar = (c) hashtable.get(str2.toUpperCase())) == null) {
            return null;
        }
        return cVar.f34778c;
    }

    private boolean n(String str) {
        return c() != null && c().containsKey(str);
    }

    private void p() {
        synchronized (this.f34766k) {
            try {
                o();
            } catch (IOException unused) {
                System.err.println("Error reloading " + this.f34756a.getName());
            }
            this.f34760e = System.currentTimeMillis();
        }
    }

    String d(int i10) {
        BufferedReader bufferedReader;
        BufferedReader bufferedReader2 = null;
        try {
            h2.c.b().d();
            bufferedReader = new BufferedReader(new InputStreamReader(y0.a("application.key")));
            for (int i11 = 0; i11 < i10; i11++) {
                try {
                    bufferedReader.readLine();
                } catch (Exception unused) {
                    if (bufferedReader != null) {
                        try {
                            bufferedReader.close();
                        } catch (IOException unused2) {
                            System.err.println("getFromKeyFile: Error closing reader");
                        }
                    }
                    return null;
                } catch (Throwable th) {
                    th = th;
                    bufferedReader2 = bufferedReader;
                    if (bufferedReader2 != null) {
                        try {
                            bufferedReader2.close();
                        } catch (IOException unused3) {
                            System.err.println("getFromKeyFile: Error closing reader");
                        }
                    }
                    throw th;
                }
            }
            String readLine = bufferedReader.readLine();
            try {
                bufferedReader.close();
            } catch (IOException unused4) {
                System.err.println("getFromKeyFile: Error closing reader");
            }
            return readLine;
        } catch (Exception unused5) {
            bufferedReader = null;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public int f(String str, String str2, String str3) {
        return (int) h2.g.J2(i(str, str2, str3));
    }

    public String h(String str, String str2) {
        File file;
        synchronized (this.f34766k) {
            try {
                if (this.f34759d && this.f34760e + 5000 < System.currentTimeMillis() && (file = this.f34756a) != null && file.lastModified() > this.f34760e) {
                    p();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return l(str, str2);
    }

    public String i(String str, String str2, String str3) {
        String l10 = l(str, str2);
        return l10 == null ? str3 : l10;
    }

    public String j(String str, String str2) {
        int j10;
        String h10 = h(str, str2);
        if (h10 != null && h10.length() > (j10 = f.j())) {
            String m10 = m();
            if (str2.equals("USER_PASSWORD")) {
                m10 = f.k(m10);
            }
            String e10 = f.e(h10, m10);
            if (e10.length() >= j10) {
                String W1 = h2.g.W1(e10, j10);
                String e12 = h2.g.e1(e10, e10.length() - j10);
                if (W1.equals(f.b(e12, f.j()))) {
                    return e12;
                }
            }
        }
        return h10;
    }

    public String k(String str, String str2, String str3) {
        String j10 = j(str, str2);
        return j10 == null ? str3 : j10;
    }

    public String m() {
        String str = this.f34764i;
        if (str != null) {
            return str;
        }
        a();
        return this.f34764i;
    }

    public void o() {
        this.f34757b = new Hashtable();
        Hashtable hashtable = new Hashtable();
        a aVar = new a();
        int i10 = 0;
        String str = "";
        while (true) {
            String readLine = this.f34758c.readLine();
            if (readLine == null) {
                this.f34758c.close();
                return;
            }
            aVar.a(readLine);
            int i11 = aVar.f34767a;
            if (i11 == 1) {
                str = aVar.f34768b.toUpperCase();
                hashtable = new Hashtable();
                this.f34757b.put(str, new b(aVar.f34768b, hashtable));
            } else if (i11 == 2) {
                String a10 = g.a(str, aVar.f34769c, g(str, aVar.f34769c));
                if (a10 != null) {
                    aVar.f34770d = a10;
                }
                hashtable.put(aVar.f34769c.toUpperCase(), new c(2, aVar.f34769c, aVar.f34770d));
            } else if (i11 == 3) {
                i10++;
                hashtable.put("Comment;" + i10, new c(3, aVar.f34771e, ""));
                this.f34757b.put(str, hashtable);
            }
        }
    }

    public boolean q(String str) {
        return this.f34757b.get(str.toUpperCase()) != null;
    }

    public void r(InputStream inputStream) {
        this.f34765j = inputStream;
        a();
        b();
    }

    public String toString() {
        return "IniFile" + hashCode() + " : " + this.f34756a.getName();
    }
}
