package p277r7;

import androidx.annotation.NonNull;
import java.util.ArrayList;
import p155jc.h;
import p261q7.q;
import p309t7.a;
import p309t7.f;
import p325u7.c;

/* JADX INFO: compiled from: AnalyticsDeferredProxy.java */
/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile a f35662a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile p325u7.b f35663b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f35664c;

    public b(N7.a<p213n7.a> aVar) {
        this(aVar, new c(), new f());
    }

    public b(N7.a<p213n7.a> aVar, @NonNull p325u7.b bVar, @NonNull a aVar2) {
        this.f35663b = bVar;
        this.f35664c = new ArrayList();
        this.f35662a = aVar2;
        ((q) aVar).c(new h(this, 6));
    }
}
