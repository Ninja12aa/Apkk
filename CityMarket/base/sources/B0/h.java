package B0;

import android.content.Context;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: FontRequestWorker.java */
/* JADX INFO: loaded from: classes.dex */
public class h implements Callable<j.a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f331a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f332b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ e f333c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f334d;

    public h(String str, Context context, e eVar, int i10) {
        this.f331a = str;
        this.f332b = context;
        this.f333c = eVar;
        this.f334d = i10;
    }

    @Override // java.util.concurrent.Callable
    public final j.a call() {
        try {
            return j.a(this.f331a, this.f332b, this.f333c, this.f334d);
        } catch (Throwable unused) {
            return new j.a(-3);
        }
    }
}
