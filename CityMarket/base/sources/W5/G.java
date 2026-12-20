package W5;

import androidx.annotation.NonNull;
import com.google.android.gms.tasks.Task;
import java.util.ArrayDeque;

/* JADX INFO: compiled from: com.google.android.gms:play-services-tasks@@18.4.0 */
/* JADX INFO: loaded from: classes.dex */
public final class G {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f8906a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ArrayDeque f8907b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f8908c;

    public final void a(@NonNull F f10) {
        synchronized (this.f8906a) {
            try {
                if (this.f8907b == null) {
                    this.f8907b = new ArrayDeque();
                }
                this.f8907b.add(f10);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void b(@NonNull Task task) {
        F f10;
        synchronized (this.f8906a) {
            if (this.f8907b != null && !this.f8908c) {
                this.f8908c = true;
                while (true) {
                    synchronized (this.f8906a) {
                        try {
                            f10 = (F) this.f8907b.poll();
                            if (f10 == null) {
                                this.f8908c = false;
                                return;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    f10.a(task);
                }
            }
        }
    }
}
