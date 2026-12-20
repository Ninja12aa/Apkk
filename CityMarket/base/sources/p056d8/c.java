package p056d8;

import O5.C0977c;
import Q5.C1029q;
import android.content.Context;
import android.os.AsyncTask;
import androidx.annotation.NonNull;
import com.google.android.gms.maps.model.CameraPosition;
import g8.b.a;
import java.util.Set;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import p056d8.b;

/* JADX INFO: compiled from: ClusterManager.java */
/* JADX INFO: loaded from: classes.dex */
public class c<T extends p056d8.b> implements C0977c.InterfaceC0073c, C0977c.l, C0977c.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p103g8.b f26561a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final g8.b.a f26562b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final g8.b.a f26563c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p072e8.e f26564d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public f8.a<T> f26565e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final C0977c f26566f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public CameraPosition f26567g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public c<T>.a f26568h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ReentrantReadWriteLock f26569i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public e<T> f26570j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public f<T> f26571k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public b<T> f26572l;

    /* JADX INFO: compiled from: ClusterManager.java */
    public class a extends AsyncTask<Float, Void, Set<? extends p056d8.a<T>>> {
        private a() {
        }

        public /* synthetic */ a(c cVar, int i10) {
            this();
        }

        @Override // android.os.AsyncTask
        public final Object doInBackground(Float[] fArr) {
            Float[] fArr2 = fArr;
            p072e8.e eVar = c.this.f26564d;
            eVar.h();
            try {
                return eVar.f26828b.b(fArr2[0].floatValue());
            } finally {
                eVar.i();
            }
        }

        @Override // android.os.AsyncTask
        public final void onPostExecute(Object obj) {
            c.this.f26565e.onClustersChanged((Set) obj);
        }
    }

    /* JADX INFO: compiled from: ClusterManager.java */
    public interface b<T extends p056d8.b> {
        boolean onClusterClick(p056d8.a<T> aVar);
    }

    /* JADX INFO: renamed from: d8.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ClusterManager.java */
    public interface InterfaceC0311c<T extends p056d8.b> {
    }

    /* JADX INFO: compiled from: ClusterManager.java */
    public interface d<T extends p056d8.b> {
    }

    /* JADX INFO: compiled from: ClusterManager.java */
    public interface e<T extends p056d8.b> {
        boolean onClusterItemClick(T t10);
    }

    /* JADX INFO: compiled from: ClusterManager.java */
    public interface f<T extends p056d8.b> {
        void onClusterItemInfoWindowClick(T t10);
    }

    /* JADX INFO: compiled from: ClusterManager.java */
    public interface g<T extends p056d8.b> {
    }

    public c(Context context, C0977c c0977c) {
        this(context, c0977c, new p103g8.b(c0977c));
    }

    public c(Context context, C0977c c0977c, p103g8.b bVar) {
        this.f26569i = new ReentrantReadWriteLock();
        this.f26566f = c0977c;
        this.f26561a = bVar;
        bVar.getClass();
        this.f26563c = bVar.new a();
        this.f26562b = bVar.new a();
        this.f26565e = new f8.g(context, c0977c, this);
        this.f26564d = new p072e8.e(new p072e8.d(new p072e8.c()));
        this.f26568h = new a(this, 0);
        this.f26565e.onAdd();
    }

    public final void a() {
        ReentrantReadWriteLock reentrantReadWriteLock = this.f26569i;
        reentrantReadWriteLock.writeLock().lock();
        try {
            this.f26568h.cancel(true);
            c<T>.a aVar = new a(this, 0);
            this.f26568h = aVar;
            aVar.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, Float.valueOf(this.f26566f.c().f19441b));
        } finally {
            reentrantReadWriteLock.writeLock().unlock();
        }
    }

    @Override // O5.C0977c.InterfaceC0073c
    public final void onCameraIdle() {
        f8.a<T> aVar = this.f26565e;
        if (aVar instanceof C0977c.InterfaceC0073c) {
            ((C0977c.InterfaceC0073c) aVar).onCameraIdle();
        }
        C0977c c0977c = this.f26566f;
        c0977c.c();
        p072e8.e eVar = this.f26564d;
        eVar.getClass();
        eVar.getClass();
        CameraPosition cameraPosition = this.f26567g;
        if (cameraPosition == null || cameraPosition.f19441b != c0977c.c().f19441b) {
            this.f26567g = c0977c.c();
            a();
        }
    }

    @Override // O5.C0977c.h
    public final void onInfoWindowClick(@NonNull C1029q c1029q) {
        this.f26561a.onInfoWindowClick(c1029q);
    }

    @Override // O5.C0977c.l
    public final boolean onMarkerClick(@NonNull C1029q c1029q) {
        return this.f26561a.onMarkerClick(c1029q);
    }
}
