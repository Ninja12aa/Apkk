package E1;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import p174kotlin.Metadata;

/* JADX INFO: compiled from: ConsumerAdapter.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"LE1/e;", "LE1/d$b;", "window_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class e implements d.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Method f1628a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f1629b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f1630c;

    public e(Method method, Object obj, Object obj2) {
        this.f1628a = method;
        this.f1629b = obj;
        this.f1630c = obj2;
    }

    @Override // E1.d.b
    public final void dispose() throws IllegalAccessException, InvocationTargetException {
        this.f1628a.invoke(this.f1629b, this.f1630c);
    }
}
