package p275r5;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.9.0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f35511a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f35512b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ AbstractC3234c f35513c;

    public a0(AbstractC3234c abstractC3234c, Object obj) {
        Objects.requireNonNull(abstractC3234c);
        this.f35513c = abstractC3234c;
        this.f35511a = obj;
        this.f35512b = false;
    }

    public abstract void a(Object obj);
}
