package p005a5;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: ClientMetrics.java */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ int f10510e = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f10511a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List<c> f10512b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b f10513c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f10514d;

    /* JADX INFO: renamed from: a5.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ClientMetrics.java */
    public static final class C0145a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public e f10515a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final ArrayList f10516b = new ArrayList();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public b f10517c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public String f10518d = "";
    }

    static {
        C0145a c0145a = new C0145a();
        new a(c0145a.f10515a, Collections.unmodifiableList(c0145a.f10516b), c0145a.f10517c, c0145a.f10518d);
    }

    public a(e eVar, List<c> list, b bVar, String str) {
        this.f10511a = eVar;
        this.f10512b = list;
        this.f10513c = bVar;
        this.f10514d = str;
    }
}
