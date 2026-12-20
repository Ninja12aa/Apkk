package c9;

import com.google.android.gms.measurement.api.AppMeasurementSdk;

/* loaded from: classes3.dex */
public abstract class m {

    static final class a extends m {
        private a(String str) {
            b9.b.b(str, AppMeasurementSdk.ConditionalUserProperty.NAME);
        }

        static a c(String str, l lVar) {
            return new a(str);
        }

        @Override // c9.m
        public m a(boolean z10) {
            return this;
        }

        @Override // c9.m
        public l b() {
            return h.f5812e;
        }
    }

    public abstract m a(boolean z10);

    public abstract l b();
}
