package f8;

import java.util.Set;
import p056d8.b;

/* JADX INFO: compiled from: ClusterRenderer.java */
/* JADX INFO: loaded from: classes.dex */
public interface a<T extends p056d8.b> {
    void onAdd();

    void onClustersChanged(Set<? extends p056d8.a<T>> set);

    void onRemove();

    void setOnClusterClickListener(d8.c.b<T> bVar);

    void setOnClusterInfoWindowClickListener(p056d8.c.InterfaceC0311c<T> interfaceC0311c);

    void setOnClusterInfoWindowLongClickListener(d8.c.d<T> dVar);

    void setOnClusterItemClickListener(d8.c.e<T> eVar);

    void setOnClusterItemInfoWindowClickListener(d8.c.f<T> fVar);

    void setOnClusterItemInfoWindowLongClickListener(d8.c.g<T> gVar);
}
