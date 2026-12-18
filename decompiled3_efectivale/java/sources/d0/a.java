package d0;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.channels.FileChannel;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public class a {

    /* renamed from: e, reason: collision with root package name */
    private static final Map f11400e = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    private final File f11401a;

    /* renamed from: b, reason: collision with root package name */
    private final Lock f11402b;

    /* renamed from: c, reason: collision with root package name */
    private final boolean f11403c;

    /* renamed from: d, reason: collision with root package name */
    private FileChannel f11404d;

    public a(String str, File file, boolean z6) {
        File file2 = new File(file, str + ".lck");
        this.f11401a = file2;
        this.f11402b = a(file2.getAbsolutePath());
        this.f11403c = z6;
    }

    private static Lock a(String str) {
        Lock lock;
        Map map = f11400e;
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
        this.f11402b.lock();
        if (this.f11403c) {
            try {
                FileChannel channel = new FileOutputStream(this.f11401a).getChannel();
                this.f11404d = channel;
                channel.lock();
            } catch (IOException e6) {
                throw new IllegalStateException("Unable to grab copy lock.", e6);
            }
        }
    }

    public void c() {
        FileChannel fileChannel = this.f11404d;
        if (fileChannel != null) {
            try {
                fileChannel.close();
            } catch (IOException unused) {
            }
        }
        this.f11402b.unlock();
    }
}
