package p3;

import aa.x;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class i {

    /* renamed from: d, reason: collision with root package name */
    public static final a f32572d = new a(null);

    /* renamed from: a, reason: collision with root package name */
    private final String f32573a;

    /* renamed from: b, reason: collision with root package name */
    private final e3.u f32574b;

    /* renamed from: c, reason: collision with root package name */
    private final e3.u f32575c;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(aa.g gVar) {
            this();
        }
    }

    public i(String str, e3.u uVar, e3.u uVar2) {
        aa.k.f(str, AppMeasurementSdk.ConditionalUserProperty.NAME);
        this.f32573a = str;
        this.f32574b = uVar;
        this.f32575c = uVar2;
    }

    public final e3.u a() {
        return this.f32575c;
    }

    public final e3.u b() {
        return this.f32574b;
    }

    public final String c() {
        return this.f32573a;
    }

    public String toString() {
        x xVar = x.f550a;
        String format = String.format("%s (%s * %s)", Arrays.copyOf(new Object[]{this.f32573a, this.f32574b, this.f32575c}, 3));
        aa.k.e(format, "format(format, *args)");
        return format;
    }
}
