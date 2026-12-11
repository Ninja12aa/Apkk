package t0;

import android.content.Context;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Objects;
import java.util.concurrent.Callable;

/* loaded from: classes.dex */
public final class d implements Callable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11791a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f11792b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Context f11793c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f11794d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f11795e;

    public /* synthetic */ d(String str, Context context, Object obj, int i5, int i6) {
        this.f11791a = i6;
        this.f11792b = str;
        this.f11793c = context;
        this.f11795e = obj;
        this.f11794d = i5;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.f11791a) {
            case 0:
                Object[] objArr = {(c) this.f11795e};
                ArrayList arrayList = new ArrayList(1);
                Object obj = objArr[0];
                Objects.requireNonNull(obj);
                arrayList.add(obj);
                return f.b(this.f11792b, this.f11793c, Collections.unmodifiableList(arrayList), this.f11794d);
            default:
                try {
                    return f.b(this.f11792b, this.f11793c, (ArrayList) this.f11795e, this.f11794d);
                } catch (Throwable unused) {
                    return new e(-3);
                }
        }
    }
}
