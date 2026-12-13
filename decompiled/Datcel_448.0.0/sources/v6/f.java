package v6;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import org.apache.tika.utils.StringUtils;
import w6.AbstractC1422b;

/* loaded from: classes.dex */
public final class f extends Thread {

    /* renamed from: a, reason: collision with root package name */
    public boolean f17160a = true;

    /* renamed from: b, reason: collision with root package name */
    public Process f17161b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ g f17162c;

    public f(g gVar) {
        this.f17162c = gVar;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        Process process;
        g gVar = this.f17162c;
        while (this.f17160a) {
            try {
                try {
                    Thread.sleep(1000L);
                    AbstractC1422b.b("g", 5, "PingReader thread run...");
                    Process exec = Runtime.getRuntime().exec("ping -c 2 -w 2 " + ((String) null));
                    this.f17161b = exec;
                    InputStream inputStream = exec.getInputStream();
                    BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
                    StringBuffer stringBuffer = new StringBuffer();
                    while (true) {
                        String readLine = bufferedReader.readLine();
                        if (readLine == null) {
                            break;
                        } else {
                            stringBuffer.append(readLine);
                        }
                    }
                    inputStream.close();
                    bufferedReader.close();
                    String stringBuffer2 = stringBuffer.toString();
                    if (stringBuffer2.contains("100%") || StringUtils.EMPTY.equals(stringBuffer2)) {
                        gVar.e();
                    }
                    process = this.f17161b;
                } catch (Exception e9) {
                    e9.printStackTrace();
                    process = this.f17161b;
                    if (process != null) {
                    }
                }
                if (process != null) {
                    process.destroy();
                }
            } catch (Throwable th) {
                Process process2 = this.f17161b;
                if (process2 != null) {
                    process2.destroy();
                }
                throw th;
            }
        }
    }
}
