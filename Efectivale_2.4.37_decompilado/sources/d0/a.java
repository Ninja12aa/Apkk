package d0;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.channels.FileChannel;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class a {

    /* renamed from: e, reason: collision with root package name */
    private static final Map f11403e = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    private final File f11404a;

    /* renamed from: b, reason: collision with root package name */
    private final Lock f11405b;

    /* renamed from: c, reason: collision with root package name */
    private final boolean f11406c;

    /* renamed from: d, reason: collision with root package name */
    private FileChannel f11407d;

    public a(String str, File file, boolean z6) {
        File file2 = new File(file, str + ".lck");
        this.f11404a = file2;
        this.f11405b = a(file2.getAbsolutePath());
        this.f11406c = z6;
    }

    private static Lock a(String str) {
        Lock lock;
        Map map = f11403e;
        synchronized (map) {
            try {
                lock = (Lock) map.get(str);
                if (lock == null) {
                    lock = new ReentrantLock();
                    map.put(str, lock);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return lock;
    }

    public void b() {
        this.f11405b.lock();
        if (this.f11406c) {
            try {
                FileChannel channel = new FileOutputStream(this.f11404a).getChannel();
                this.f11407d = channel;
                channel.lock();
            } catch (IOException e6) {
                throw new IllegalStateException("Unable to grab copy lock.", e6);
            }
        }
    }

    public void c() {
        FileChannel fileChannel = this.f11407d;
        if (fileChannel != null) {
            try {
                fileChannel.close();
            } catch (IOException unused) {
            }
        }
        this.f11405b.unlock();
    }
}
