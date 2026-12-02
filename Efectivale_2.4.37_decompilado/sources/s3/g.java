package s3;

import com.google.firebase.crashlytics.internal.common.o;
import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;
import com.google.firebase.crashlytics.internal.model.serialization.CrashlyticsReportJsonTransform;
import com.google.firebase.crashlytics.internal.settings.SettingsDataProvider;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileFilter;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FilenameFilter;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class g {

    /* renamed from: g, reason: collision with root package name */
    private static final Charset f14579g = Charset.forName("UTF-8");

    /* renamed from: h, reason: collision with root package name */
    private static final int f14580h = 15;

    /* renamed from: i, reason: collision with root package name */
    private static final CrashlyticsReportJsonTransform f14581i = new CrashlyticsReportJsonTransform();

    /* renamed from: j, reason: collision with root package name */
    private static final Comparator f14582j = new Comparator() { // from class: s3.a
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            int compareTo;
            compareTo = ((File) obj2).getName().compareTo(((File) obj).getName());
            return compareTo;
        }
    };

    /* renamed from: k, reason: collision with root package name */
    private static final FilenameFilter f14583k = new FilenameFilter() { // from class: s3.b
        @Override // java.io.FilenameFilter
        public final boolean accept(File file, String str) {
            boolean startsWith;
            startsWith = str.startsWith("event");
            return startsWith;
        }
    };

    /* renamed from: a, reason: collision with root package name */
    private final AtomicInteger f14584a = new AtomicInteger(0);

    /* renamed from: b, reason: collision with root package name */
    private final File f14585b;

    /* renamed from: c, reason: collision with root package name */
    private final File f14586c;

    /* renamed from: d, reason: collision with root package name */
    private final File f14587d;

    /* renamed from: e, reason: collision with root package name */
    private final File f14588e;

    /* renamed from: f, reason: collision with root package name */
    private final SettingsDataProvider f14589f;

    public g(File file, SettingsDataProvider settingsDataProvider) {
        File file2 = new File(file, "report-persistence");
        this.f14585b = new File(file2, "sessions");
        this.f14586c = new File(file2, "priority-reports");
        this.f14587d = new File(file2, "reports");
        this.f14588e = new File(file2, "native-reports");
        this.f14589f = settingsDataProvider;
    }

    private static boolean C(File file) {
        if (!file.exists() && !file.mkdirs()) {
            return false;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int D(File file, File file2) {
        return s(file.getName()).compareTo(s(file2.getName()));
    }

    private static File G(File file) {
        if (C(file)) {
            return file;
        }
        throw new IOException("Could not create directory " + file);
    }

    private static String H(File file) {
        byte[] bArr = new byte[8192];
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        FileInputStream fileInputStream = new FileInputStream(file);
        while (true) {
            try {
                int read = fileInputStream.read(bArr);
                if (read > 0) {
                    byteArrayOutputStream.write(bArr, 0, read);
                } else {
                    String str = new String(byteArrayOutputStream.toByteArray(), f14579g);
                    fileInputStream.close();
                    return str;
                }
            } catch (Throwable th) {
                try {
                    fileInputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
    }

    private static void I(File file) {
        if (file == null) {
            return;
        }
        if (file.isDirectory()) {
            for (File file2 : file.listFiles()) {
                I(file2);
            }
        }
        file.delete();
    }

    private static List J(List... listArr) {
        for (List list : listArr) {
            Collections.sort(list, f14582j);
        }
        return j(listArr);
    }

    private static void K(File file, File file2, CrashlyticsReport.d dVar, String str) {
        try {
            CrashlyticsReportJsonTransform crashlyticsReportJsonTransform = f14581i;
            O(new File(G(file2), str), crashlyticsReportJsonTransform.E(crashlyticsReportJsonTransform.D(H(file)).m(dVar)));
        } catch (IOException e6) {
            n3.e.f().l("Could not synthesize final native report file for " + file, e6);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00e4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void L(File file, long j6) {
        boolean z6;
        String H;
        File file2;
        List<File> u6 = u(file, f14583k);
        if (u6.isEmpty()) {
            n3.e.f().i("Session " + file.getName() + " has no events.");
            return;
        }
        Collections.sort(u6);
        ArrayList arrayList = new ArrayList();
        loop0: while (true) {
            z6 = false;
            for (File file3 : u6) {
                try {
                    arrayList.add(f14581i.g(H(file3)));
                } catch (IOException e6) {
                    n3.e.f().l("Could not add event to report for " + file3, e6);
                }
                if (z6 || y(file3.getName())) {
                    z6 = true;
                }
            }
        }
        if (arrayList.isEmpty()) {
            n3.e.f().k("Could not parse event files for session " + file.getName());
            return;
        }
        File file4 = new File(file, "user");
        if (file4.isFile()) {
            try {
                H = H(file4);
            } catch (IOException e7) {
                n3.e.f().l("Could not read user ID file in " + file.getName(), e7);
            }
            String str = H;
            File file5 = new File(file, "report");
            if (!z6) {
                file2 = this.f14586c;
            } else {
                file2 = this.f14587d;
            }
            M(file5, file2, arrayList, j6, z6, str);
        }
        H = null;
        String str2 = H;
        File file52 = new File(file, "report");
        if (!z6) {
        }
        M(file52, file2, arrayList, j6, z6, str2);
    }

    private static void M(File file, File file2, List list, long j6, boolean z6, String str) {
        try {
            CrashlyticsReportJsonTransform crashlyticsReportJsonTransform = f14581i;
            CrashlyticsReport l6 = crashlyticsReportJsonTransform.D(H(file)).n(j6, z6, str).l(q3.e.a(list));
            CrashlyticsReport.e j7 = l6.j();
            if (j7 == null) {
                return;
            }
            O(new File(G(file2), j7.h()), crashlyticsReportJsonTransform.E(l6));
        } catch (IOException e6) {
            n3.e.f().l("Could not synthesize final report file for " + file, e6);
        }
    }

    private static int N(File file, int i6) {
        List u6 = u(file, new FilenameFilter() { // from class: s3.c
            @Override // java.io.FilenameFilter
            public final boolean accept(File file2, String str) {
                boolean z6;
                z6 = g.z(file2, str);
                return z6;
            }
        });
        Collections.sort(u6, new Comparator() { // from class: s3.d
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                int D;
                D = g.D((File) obj, (File) obj2);
                return D;
            }
        });
        return h(u6, i6);
    }

    private static void O(File file, String str) {
        OutputStreamWriter outputStreamWriter = new OutputStreamWriter(new FileOutputStream(file), f14579g);
        try {
            outputStreamWriter.write(str);
            outputStreamWriter.close();
        } catch (Throwable th) {
            try {
                outputStreamWriter.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    private static void P(File file, String str, long j6) {
        OutputStreamWriter outputStreamWriter = new OutputStreamWriter(new FileOutputStream(file), f14579g);
        try {
            outputStreamWriter.write(str);
            file.setLastModified(k(j6));
            outputStreamWriter.close();
        } catch (Throwable th) {
            try {
                outputStreamWriter.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public static /* synthetic */ boolean b(String str, File file) {
        if (file.isDirectory() && !file.getName().equals(str)) {
            return true;
        }
        return false;
    }

    private List g(final String str) {
        List t6 = t(this.f14585b, new FileFilter() { // from class: s3.e
            @Override // java.io.FileFilter
            public final boolean accept(File file) {
                return g.b(str, file);
            }
        });
        Collections.sort(t6, f14582j);
        if (t6.size() <= 8) {
            return t6;
        }
        Iterator it = t6.subList(8, t6.size()).iterator();
        while (it.hasNext()) {
            I((File) it.next());
        }
        return t6.subList(0, 8);
    }

    private static int h(List list, int i6) {
        int size = list.size();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            File file = (File) it.next();
            if (size <= i6) {
                break;
            }
            I(file);
            size--;
        }
        return size;
    }

    private void i() {
        int i6 = this.f14589f.b().b().f15272b;
        List r6 = r();
        int size = r6.size();
        if (size > i6) {
            Iterator it = r6.subList(i6, size).iterator();
            while (it.hasNext()) {
                ((File) it.next()).delete();
            }
        }
    }

    private static List j(List... listArr) {
        ArrayList arrayList = new ArrayList();
        int i6 = 0;
        for (List list : listArr) {
            i6 += list.size();
        }
        arrayList.ensureCapacity(i6);
        for (List list2 : listArr) {
            arrayList.addAll(list2);
        }
        return arrayList;
    }

    private static long k(long j6) {
        return j6 * 1000;
    }

    private static String p(int i6, boolean z6) {
        String str;
        String format = String.format(Locale.US, "%010d", Integer.valueOf(i6));
        if (z6) {
            str = "_";
        } else {
            str = "";
        }
        return "event" + format + str;
    }

    private static List q(File file) {
        return t(file, null);
    }

    private List r() {
        return J(j(q(this.f14586c), q(this.f14588e)), q(this.f14587d));
    }

    private static String s(String str) {
        return str.substring(0, f14580h);
    }

    private static List t(File file, FileFilter fileFilter) {
        File[] listFiles;
        if (!file.isDirectory()) {
            return Collections.EMPTY_LIST;
        }
        if (fileFilter == null) {
            listFiles = file.listFiles();
        } else {
            listFiles = file.listFiles(fileFilter);
        }
        if (listFiles != null) {
            return Arrays.asList(listFiles);
        }
        return Collections.EMPTY_LIST;
    }

    private static List u(File file, FilenameFilter filenameFilter) {
        File[] listFiles;
        if (!file.isDirectory()) {
            return Collections.EMPTY_LIST;
        }
        if (filenameFilter == null) {
            listFiles = file.listFiles();
        } else {
            listFiles = file.listFiles(filenameFilter);
        }
        if (listFiles != null) {
            return Arrays.asList(listFiles);
        }
        return Collections.EMPTY_LIST;
    }

    private File v(String str) {
        return new File(this.f14585b, str);
    }

    private static boolean y(String str) {
        if (str.startsWith("event") && str.endsWith("_")) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean z(File file, String str) {
        if (str.startsWith("event") && !str.endsWith("_")) {
            return true;
        }
        return false;
    }

    public List A() {
        List q6 = q(this.f14585b);
        Collections.sort(q6, f14582j);
        ArrayList arrayList = new ArrayList();
        Iterator it = q6.iterator();
        while (it.hasNext()) {
            arrayList.add(((File) it.next()).getName());
        }
        return arrayList;
    }

    public List B() {
        List r6 = r();
        ArrayList arrayList = new ArrayList();
        arrayList.ensureCapacity(r6.size());
        for (File file : r()) {
            try {
                arrayList.add(o.a(f14581i.D(H(file)), file.getName()));
            } catch (IOException e6) {
                n3.e.f().l("Could not load report file " + file + "; deleting", e6);
                file.delete();
            }
        }
        return arrayList;
    }

    public void E(CrashlyticsReport.e.d dVar, String str, boolean z6) {
        int i6 = this.f14589f.b().b().f15271a;
        File v6 = v(str);
        try {
            O(new File(v6, p(this.f14584a.getAndIncrement(), z6)), f14581i.h(dVar));
        } catch (IOException e6) {
            n3.e.f().l("Could not persist event for session " + str, e6);
        }
        N(v6, i6);
    }

    public void F(CrashlyticsReport crashlyticsReport) {
        CrashlyticsReport.e j6 = crashlyticsReport.j();
        if (j6 == null) {
            n3.e.f().b("Could not get session for report");
            return;
        }
        String h6 = j6.h();
        try {
            File G = G(v(h6));
            O(new File(G, "report"), f14581i.E(crashlyticsReport));
            P(new File(G, "start-time"), "", j6.k());
        } catch (IOException e6) {
            n3.e.f().c("Could not persist report for session " + h6, e6);
        }
    }

    public void l() {
        Iterator it = r().iterator();
        while (it.hasNext()) {
            ((File) it.next()).delete();
        }
    }

    public void m(final String str) {
        FilenameFilter filenameFilter = new FilenameFilter() { // from class: s3.f
            @Override // java.io.FilenameFilter
            public final boolean accept(File file, String str2) {
                boolean startsWith;
                startsWith = str2.startsWith(str);
                return startsWith;
            }
        };
        Iterator it = j(u(this.f14586c, filenameFilter), u(this.f14588e, filenameFilter), u(this.f14587d, filenameFilter)).iterator();
        while (it.hasNext()) {
            ((File) it.next()).delete();
        }
    }

    public void n(String str, long j6) {
        for (File file : g(str)) {
            n3.e.f().i("Finalizing report for session " + file.getName());
            L(file, j6);
            I(file);
        }
        i();
    }

    public void o(String str, CrashlyticsReport.d dVar) {
        K(new File(v(str), "report"), this.f14588e, dVar, str);
    }

    public long w(String str) {
        return new File(v(str), "start-time").lastModified();
    }

    public boolean x() {
        return !r().isEmpty();
    }
}
