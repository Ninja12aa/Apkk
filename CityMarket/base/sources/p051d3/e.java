package p051d3;

import android.content.Context;
import android.webkit.URLUtil;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p156jd.c;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.I;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.text.Charsets;

/* JADX INFO: compiled from: FileDownloader.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0017\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\nH\u0016J\u0012\u0010\u000b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0012J\b\u0010\f\u001a\u00020\rH\u0012J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\b\u001a\u00020\u0007H\u0016J\u0010\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u0007H\u0016J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0013\u001a\u00020\u0007H\u0016J\f\u0010\u0014\u001a\u00020\u0007*\u00020\u0015H\u0012J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u00172\u0006\u0010\b\u001a\u00020\u0007H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0092\u0004¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/emarsys/core/util/FileDownloader;", "", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "download", "", "path", "retryCount", "", "downLoadFromInputStream", "createCacheFile", "Ljava/io/File;", "delete", "", "readFileIntoString", "fileUrl", "readURLIntoString", "url", "readToString", "Ljava/io/BufferedReader;", "inputStreamFromUrl", "Ljava/io/InputStream;", "Companion", "core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f26442b = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final Context f26443a;

    /* JADX INFO: compiled from: FileDownloader.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/emarsys/core/util/FileDownloader$Companion;", "", "<init>", "()V", "BUFFER_SIZE", "", "DELAY_TIME", "", "core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        new a(null);
    }

    public e(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f26443a = context;
    }

    @Nullable
    public static InputStream b(@NotNull String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        try {
            URLConnection uRLConnectionOpenConnection = new URL(path).openConnection();
            Intrinsics.d(uRLConnectionOpenConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
            HttpURLConnection httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
            httpURLConnection.setDoInput(true);
            httpURLConnection.connect();
            return httpURLConnection.getInputStream();
        } catch (IOException unused) {
            return null;
        }
    }

    public static String c(BufferedReader bufferedReader) throws IOException {
        StringBuilder sb2 = new StringBuilder();
        String property = System.getProperty("line.separator");
        while (true) {
            String line = bufferedReader.readLine();
            if (line == null) {
                sb2.deleteCharAt(sb2.length() - 1);
                String string = sb2.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                return string;
            }
            sb2.append(line);
            sb2.append(property);
        }
    }

    @Nullable
    public static String d(@NotNull String url) {
        String strC;
        Intrinsics.checkNotNullParameter(url, "url");
        InputStream inputStreamB = b(url);
        BufferedReader bufferedReader = inputStreamB != null ? new BufferedReader(new InputStreamReader(inputStreamB, Charsets.UTF_8), Segment.SIZE) : null;
        if (bufferedReader != null) {
            try {
                strC = c(bufferedReader);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    c.a(bufferedReader, th);
                    throw th2;
                }
            }
        } else {
            strC = null;
        }
        c.a(bufferedReader, null);
        return strC;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Nullable
    public final String a(int i10, @NotNull String path) throws InterruptedException {
        Intrinsics.checkNotNullParameter(path, "path");
        I i11 = new I();
        if (URLUtil.isHttpsUrl(path)) {
            j jVar = j.f26446a;
            d dVar = new d(i11, this, path);
            jVar.getClass();
            j.a(i10, dVar);
        }
        return (String) i11.f31220a;
    }
}
