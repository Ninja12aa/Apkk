package p005a5;

import com.google.android.datatransport.runtime.firebase.transport.LogEventDropped;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: LogSourceMetrics.java */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f10522c = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f10523a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List<LogEventDropped> f10524b;

    /* JADX INFO: compiled from: LogSourceMetrics.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f10525a = "";

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public List<LogEventDropped> f10526b = new ArrayList();
    }

    static {
        a aVar = new a();
        new c(aVar.f10525a, Collections.unmodifiableList(aVar.f10526b));
    }

    public c(String str, List<LogEventDropped> list) {
        this.f10523a = str;
        this.f10524b = list;
    }
}
