package p091fc;

import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import java.io.Serializable;
import java.util.HashMap;

/* JADX INFO: compiled from: MethodCallOperation.java */
/* JADX INFO: loaded from: classes3.dex */
public class d extends p091fc.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f27396a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final MethodCall f27397b;

    /* JADX INFO: compiled from: MethodCallOperation.java */
    public static class a implements f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final MethodChannel.Result f27398a;

        public a(MethodChannel.Result result) {
            this.f27398a = result;
        }

        @Override // p091fc.f
        public final void c(Serializable serializable) {
            this.f27398a.success(serializable);
        }

        @Override // p091fc.f
        public final void f(String str, HashMap map) {
            this.f27398a.error("sqlite_error", str, map);
        }
    }

    public d(MethodCall methodCall, MethodChannel.Result result) {
        this.f27397b = methodCall;
        this.f27396a = new a(result);
    }

    @Override // p091fc.e
    public final <T> T a(String str) {
        return (T) this.f27397b.argument(str);
    }

    @Override // p091fc.e
    public final String d() {
        return this.f27397b.method;
    }

    @Override // p091fc.e
    public final boolean e() {
        return this.f27397b.hasArgument("transactionId");
    }

    @Override // p091fc.a
    public final f g() {
        return this.f27396a;
    }
}
