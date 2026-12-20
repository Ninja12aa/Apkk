package r0;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.channels.FileChannel;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* loaded from: classes.dex */
public class a {

    /* renamed from: e, reason: collision with root package name */
    private static final Map f33162e = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    private final File f33163a;

    /* renamed from: b, reason: collision with root package name */
    private final Lock f33164b;

    /* renamed from: c, reason: collision with root package name */
    private final boolean f33165c;

    /* renamed from: d, reason: collision with root package name */
    private FileChannel f33166d;

    public a(String str, File file, boolean z10) {
        File file2 = new File(file, str + ".lck");
        this.f33163a = file2;
        this.f33164b = a(file2.getAbsolutePath());
        this.f33165c = z10;
    }

    private static Lock a(String str) {
        Lock lock;
        Map map = f33162e;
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
        this.f33164b.lock();
        if (this.f33165c) {
            try {
                FileChannel channel = new FileOutputStream(this.f33163a).getChannel();
                this.f33166d = channel;
                channel.lock();
            } catch (IOException e10) {
                throw new IllegalStateException("Unable to grab copy lock.", e10);
            }
        }
    }

    public void c() {
        FileChannel fileChannel = this.f33166d;
        if (fileChannel != null) {
            try {
                fileChannel.close();
            } catch (IOException unused) {
            }
        }
        this.f33164b.unlock();
    }
}
