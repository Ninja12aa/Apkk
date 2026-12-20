package p096g1;

import android.content.Context;
import androidx.annotation.NonNull;
import p081f1.b;
import p183l7.h;

/* JADX INFO: compiled from: Loader.java */
/* JADX INFO: loaded from: classes.dex */
public class a<D> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f27431a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public b.a f27432b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f27433c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f27434d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f27435e = true;

    public a(@NonNull Context context) {
        context.getApplicationContext();
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder(64);
        D0.b.a(sb2, this);
        sb2.append(" id=");
        return h.g(sb2, this.f27431a, "}");
    }
}
