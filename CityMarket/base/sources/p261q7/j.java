package p261q7;

import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: DependencyCycleException.java */
/* JADX INFO: loaded from: classes.dex */
public class j extends k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List<a<?>> f35244a;

    public j(List<a<?>> list) {
        super("Dependency cycle detected: " + Arrays.toString(list.toArray()));
        this.f35244a = list;
    }
}
