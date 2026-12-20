package N1;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.work.ExistingWorkPolicy;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WorkContinuationImpl.java */
/* JADX INFO: loaded from: classes.dex */
public class w extends androidx.work.q {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final String f4962j = androidx.work.l.g("WorkContinuationImpl");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C f4963a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f4964b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ExistingWorkPolicy f4965c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List<? extends androidx.work.r> f4966d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ArrayList f4967e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ArrayList f4968f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final List<w> f4969g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f4970h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public o f4971i;

    public w(@NonNull C c10, String str, @NonNull ExistingWorkPolicy existingWorkPolicy, @NonNull List<? extends androidx.work.r> list) {
        this(c10, str, existingWorkPolicy, list, null);
    }

    public w(@NonNull C c10, String str, @NonNull ExistingWorkPolicy existingWorkPolicy, @NonNull List<? extends androidx.work.r> list, List<w> list2) {
        this.f4963a = c10;
        this.f4964b = str;
        this.f4965c = existingWorkPolicy;
        this.f4966d = list;
        this.f4969g = list2;
        this.f4967e = new ArrayList(list.size());
        this.f4968f = new ArrayList();
        if (list2 != null) {
            Iterator<w> it = list2.iterator();
            while (it.hasNext()) {
                this.f4968f.addAll(it.next().f4968f);
            }
        }
        for (int i10 = 0; i10 < list.size(); i10++) {
            String string = list.get(i10).f16171a.toString();
            Intrinsics.checkNotNullExpressionValue(string, "id.toString()");
            this.f4967e.add(string);
            this.f4968f.add(string);
        }
    }

    public w(@NonNull C c10, @NonNull List<? extends androidx.work.r> list) {
        this(c10, null, ExistingWorkPolicy.KEEP, list, null);
    }

    public static boolean b(@NonNull w wVar, @NonNull HashSet hashSet) {
        hashSet.addAll(wVar.f4967e);
        HashSet hashSetC = c(wVar);
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            if (hashSetC.contains((String) it.next())) {
                return true;
            }
        }
        List<w> list = wVar.f4969g;
        if (list != null && !list.isEmpty()) {
            Iterator<w> it2 = list.iterator();
            while (it2.hasNext()) {
                if (b(it2.next(), hashSet)) {
                    return true;
                }
            }
        }
        hashSet.removeAll(wVar.f4967e);
        return false;
    }

    @NonNull
    public static HashSet c(@NonNull w wVar) {
        HashSet hashSet = new HashSet();
        List<w> list = wVar.f4969g;
        if (list != null && !list.isEmpty()) {
            Iterator<w> it = list.iterator();
            while (it.hasNext()) {
                hashSet.addAll(it.next().f4967e);
            }
        }
        return hashSet;
    }

    @NonNull
    public final androidx.work.n a() {
        if (this.f4970h) {
            androidx.work.l.e().h(f4962j, "Already enqueued work ids (" + TextUtils.join(", ", this.f4967e) + ")");
        } else {
            W1.f fVar = new W1.f(this);
            this.f4963a.f4884d.a(fVar);
            this.f4971i = fVar.f8756b;
        }
        return this.f4971i;
    }
}
