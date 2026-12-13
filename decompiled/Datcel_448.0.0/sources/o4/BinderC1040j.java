package o4;

import V7.v;
import android.app.PendingIntent;
import android.os.Bundle;
import com.google.android.gms.common.api.r;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;

/* renamed from: o4.j, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class BinderC1040j extends AbstractBinderC1038h {

    /* renamed from: e, reason: collision with root package name */
    public final String f14648e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ C1041k f14649f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BinderC1040j(C1041k c1041k, TaskCompletionSource taskCompletionSource, String str) {
        super(c1041k, new v("OnRequestInstallCallback"), taskCompletionSource);
        this.f14649f = c1041k;
        this.f14648e = str;
    }

    @Override // o4.AbstractBinderC1038h, p4.i
    public final void a(Bundle bundle) {
        super.a(bundle);
        int i9 = bundle.getInt("error.code", -2);
        TaskCompletionSource taskCompletionSource = this.f14646c;
        if (i9 != 0) {
            taskCompletionSource.trySetException(new r(bundle.getInt("error.code", -2)));
            return;
        }
        int i10 = bundle.getInt("version.code", -1);
        int i11 = bundle.getInt("update.availability");
        int i12 = bundle.getInt("install.status", 0);
        Integer valueOf = bundle.getInt("client.version.staleness", -1) == -1 ? null : Integer.valueOf(bundle.getInt("client.version.staleness"));
        int i13 = bundle.getInt("in.app.update.priority", 0);
        bundle.getLong("bytes.downloaded");
        bundle.getLong("total.bytes.to.download");
        long j9 = bundle.getLong("additional.size.required");
        C1042l c1042l = this.f14649f.f14655d;
        c1042l.getClass();
        long a2 = C1042l.a(new File(c1042l.f14656a.getFilesDir(), "assetpacks"));
        PendingIntent pendingIntent = (PendingIntent) bundle.getParcelable("blocking.intent");
        PendingIntent pendingIntent2 = (PendingIntent) bundle.getParcelable("nonblocking.intent");
        PendingIntent pendingIntent3 = (PendingIntent) bundle.getParcelable("blocking.destructive.intent");
        PendingIntent pendingIntent4 = (PendingIntent) bundle.getParcelable("nonblocking.destructive.intent");
        HashMap hashMap = new HashMap();
        ArrayList<Integer> integerArrayList = bundle.getIntegerArrayList("update.precondition.failures:blocking.destructive.intent");
        HashSet hashSet = new HashSet();
        if (integerArrayList != null) {
            hashSet.addAll(integerArrayList);
        }
        hashMap.put("blocking.destructive.intent", hashSet);
        ArrayList<Integer> integerArrayList2 = bundle.getIntegerArrayList("update.precondition.failures:nonblocking.destructive.intent");
        HashSet hashSet2 = new HashSet();
        if (integerArrayList2 != null) {
            hashSet2.addAll(integerArrayList2);
        }
        hashMap.put("nonblocking.destructive.intent", hashSet2);
        ArrayList<Integer> integerArrayList3 = bundle.getIntegerArrayList("update.precondition.failures:blocking.intent");
        HashSet hashSet3 = new HashSet();
        if (integerArrayList3 != null) {
            hashSet3.addAll(integerArrayList3);
        }
        hashMap.put("blocking.intent", hashSet3);
        ArrayList<Integer> integerArrayList4 = bundle.getIntegerArrayList("update.precondition.failures:nonblocking.intent");
        HashSet hashSet4 = new HashSet();
        if (integerArrayList4 != null) {
            hashSet4.addAll(integerArrayList4);
        }
        hashMap.put("nonblocking.intent", hashSet4);
        taskCompletionSource.trySetResult(new C1031a(this.f14648e, i10, i11, i12, valueOf, i13, j9, a2, pendingIntent, pendingIntent2, pendingIntent3, pendingIntent4, hashMap));
    }
}
