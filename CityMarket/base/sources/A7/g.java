package A7;

import android.os.Build;
import androidx.annotation.NonNull;
import com.google.firebase.crashlytics.internal.common.C2444l;
import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;
import com.google.firebase.crashlytics.internal.model.n;
import com.google.firebase.crashlytics.internal.model.o;
import com.google.firebase.crashlytics.internal.model.p;
import com.huawei.hms.framework.common.BundleUtil;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.NavigableSet;
import java.util.Optional;
import java.util.TreeSet;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Function;
import okio.Segment;

/* JADX INFO: compiled from: CrashlyticsReportPersistence.java */
/* JADX INFO: loaded from: classes.dex */
public class g {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Charset f152e = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f153f = 15;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final p388y7.a f154g = new p388y7.a();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final a f155h = new a(0);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final b f156i = new b(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicInteger f157a = new AtomicInteger(0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final i f158b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.google.firebase.crashlytics.internal.settings.i f159c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C2444l f160d;

    public g(i iVar, com.google.firebase.crashlytics.internal.settings.i iVar2, C2444l c2444l) {
        this.f158b = iVar;
        this.f159c = iVar2;
        this.f160d = c2444l;
    }

    public static void b(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((File) it.next()).delete();
        }
    }

    @NonNull
    public static String f(@NonNull File file) throws IOException {
        byte[] bArr = new byte[Segment.SIZE];
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        FileInputStream fileInputStream = new FileInputStream(file);
        while (true) {
            try {
                int i10 = fileInputStream.read(bArr);
                if (i10 <= 0) {
                    String str = new String(byteArrayOutputStream.toByteArray(), f152e);
                    fileInputStream.close();
                    return str;
                }
                byteArrayOutputStream.write(bArr, 0, i10);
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

    public static void g(File file, String str) throws IOException {
        OutputStreamWriter outputStreamWriter = new OutputStreamWriter(new FileOutputStream(file), f152e);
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

    public final CrashlyticsReport.f.d a(String str, final CrashlyticsReport.f.d dVar) {
        return (Build.VERSION.SDK_INT < 37 || !(dVar.f().equals(CrashHianalyticsData.EVENT_ID_CRASH) || dVar.f().equals("ndk-crash"))) ? dVar : (CrashlyticsReport.f.d) Optional.of(this.f158b.c(str, "profiling-manager-info")).filter(new d(0)).flatMap(new e()).map(new Function() { // from class: A7.f
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                Charset charset = g.f152e;
                CrashlyticsReport.f.d dVar2 = dVar;
                n.b bVarG = dVar2.g();
                o.b bVarH = dVar2.a().h();
                p.b bVarG2 = dVar2.a().e().g();
                bVarG2.f21977d = (CrashlyticsReport.e) obj;
                bVarH.f21960a = bVarG2.a();
                bVarG.f21948c = bVarH.a();
                return bVarG.a();
            }
        }).orElse(dVar);
    }

    public final ArrayList c() {
        ArrayList arrayList = new ArrayList();
        i iVar = this.f158b;
        arrayList.addAll(i.f(iVar.f167f.listFiles()));
        arrayList.addAll(i.f(iVar.f168g.listFiles()));
        a aVar = f155h;
        Collections.sort(arrayList, aVar);
        List listF = i.f(iVar.f166e.listFiles());
        Collections.sort(listF, aVar);
        arrayList.addAll(listF);
        return arrayList;
    }

    public final NavigableSet d() {
        return new TreeSet(i.f(this.f158b.f165d.list())).descendingSet();
    }

    public final void e(@NonNull CrashlyticsReport.f.d dVar, @NonNull String str, boolean z10) {
        i iVar = this.f158b;
        int i10 = ((com.google.firebase.crashlytics.internal.settings.f) this.f159c).b().f22066a.f22077a;
        f154g.getClass();
        try {
            g(iVar.c(str, android.support.v4.media.session.c.k("event", String.format(Locale.US, "%010d", Integer.valueOf(this.f157a.getAndIncrement())), z10 ? BundleUtil.UNDERLINE_TAG : "")), p388y7.a.f37852a.a(dVar));
        } catch (IOException e10) {
            p293s7.f.f35828b.g("Could not persist event for session " + str, e10);
        }
        c cVar = new c(0);
        iVar.getClass();
        File file = new File(iVar.f165d, str);
        file.mkdirs();
        List<File> listF = i.f(file.listFiles(cVar));
        Collections.sort(listF, new a(1));
        int size = listF.size();
        for (File file2 : listF) {
            if (size <= i10) {
                return;
            }
            i.e(file2);
            size--;
        }
    }
}
