package t6;

import java.io.IOException;
import java.io.InputStream;
import java.net.InetAddress;
import l6.v;

/* loaded from: classes.dex */
public class b implements t6.a {

    class a implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ InputStream f34245a;

        a(InputStream inputStream) {
            this.f34245a = inputStream;
        }

        @Override // java.lang.Runnable
        public void run() {
            while (true) {
                try {
                    this.f34245a.read();
                } catch (IOException unused) {
                }
            }
        }
    }

    /* renamed from: t6.b$b, reason: collision with other inner class name */
    class RunnableC0290b implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ InputStream f34247a;

        RunnableC0290b(InputStream inputStream) {
            this.f34247a = inputStream;
        }

        @Override // java.lang.Runnable
        public void run() {
            while (true) {
                try {
                    this.f34247a.read();
                } catch (IOException unused) {
                }
            }
        }
    }

    @Override // t6.a
    public String a() {
        return Thread.currentThread().toString();
    }

    @Override // t6.a
    public void b(Runnable runnable, int i10) {
        runnable.run();
    }

    @Override // t6.a
    public int c(String str, String str2) {
        return 0;
    }

    @Override // t6.a
    public int d(String str, int i10) {
        v.f30554b.p(str);
        return 1;
    }

    @Override // t6.a
    public String e() {
        try {
            return InetAddress.getLocalHost().getHostName().toUpperCase();
        } catch (Exception e10) {
            e10.printStackTrace();
            return "";
        }
    }

    @Override // t6.a
    public boolean f(String str, boolean z10) {
        try {
            Process exec = Runtime.getRuntime().exec(str);
            InputStream inputStream = exec.getInputStream();
            InputStream errorStream = exec.getErrorStream();
            Thread thread = new Thread(new a(inputStream));
            thread.setPriority(1);
            thread.start();
            Thread thread2 = new Thread(new RunnableC0290b(errorStream));
            thread2.setPriority(1);
            thread2.start();
            while (true) {
                try {
                    exec.waitFor();
                    thread.stop();
                    thread2.stop();
                    return true;
                } catch (InterruptedException unused) {
                }
            }
        } catch (IOException unused2) {
            return false;
        }
    }
}
