package Z2;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: ResponseHandlersProcessor.java */
/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List<a> f10162a;

    public b() {
        this.f10162a = new ArrayList();
    }

    public b(List<a> list) {
        p051d3.b.b(list, "ResponseHandlers must not be null!");
        this.f10162a = list;
    }
}
