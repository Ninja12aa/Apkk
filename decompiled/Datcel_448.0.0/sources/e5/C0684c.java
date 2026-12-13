package e5;

import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.Map;

/* renamed from: e5.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C0684c implements l {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ TaskCompletionSource f11578a;

    @Override // e5.l
    public final void a(Map map) {
        boolean equals = ((String) map.get("s")).equals("ok");
        TaskCompletionSource taskCompletionSource = this.f11578a;
        if (equals) {
            taskCompletionSource.setResult(map.get("d"));
        } else {
            taskCompletionSource.setException(new Exception((String) map.get("d")));
        }
    }
}
