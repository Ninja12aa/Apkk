package b2;

import O6.r;
import android.content.Context;
import c2.InterfaceC0519a;
import e0.C0665b;
import java.io.File;
import x7.C1502k;

/* renamed from: b2.i, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0430i extends kotlin.jvm.internal.l implements I7.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9381a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f9382b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f9383c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0430i(int i9, Object obj, Object obj2) {
        super(0);
        this.f9381a = i9;
        this.f9382b = obj;
        this.f9383c = obj2;
    }

    @Override // I7.a
    public final Object invoke() {
        switch (this.f9381a) {
            case 0:
                ((InterfaceC0519a) ((C0423b) this.f9382b).f9368b).a((r) this.f9383c);
                return C1502k.f17666a;
            default:
                Context context = (Context) this.f9382b;
                ((C0665b) this.f9383c).getClass();
                String fileName = "FlutterSharedPreferences".concat(".preferences_pb");
                kotlin.jvm.internal.k.f(fileName, "fileName");
                return new File(context.getApplicationContext().getFilesDir(), "datastore/".concat(fileName));
        }
    }
}
