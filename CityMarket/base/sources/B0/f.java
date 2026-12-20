package B0;

import android.content.Context;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: FontRequestWorker.java */
/* JADX INFO: loaded from: classes.dex */
public class f implements Callable<j.a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f326a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f327b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ e f328c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f329d;

    public f(String str, Context context, e eVar, int i10) {
        this.f326a = str;
        this.f327b = context;
        this.f328c = eVar;
        this.f329d = i10;
    }

    @Override // java.util.concurrent.Callable
    public final j.a call() {
        return j.a(this.f326a, this.f327b, this.f328c, this.f329d);
    }
}
