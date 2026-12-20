package androidx.work;

import android.os.Build;
import androidx.work.w;

/* loaded from: classes.dex */
public final class n extends w {

    public static final class a extends w.a {
        public a(Class cls) {
            super(cls);
            this.f5213c.f28362d = OverwritingInputMerger.class.getName();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // androidx.work.w.a
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public n c() {
            if (this.f5211a && Build.VERSION.SDK_INT >= 23 && this.f5213c.f28368j.h()) {
                throw new IllegalArgumentException("Cannot set backoff criteria on an idle mode job");
            }
            return new n(this);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // androidx.work.w.a
        /* renamed from: j, reason: merged with bridge method [inline-methods] */
        public a d() {
            return this;
        }
    }

    n(a aVar) {
        super(aVar.f5212b, aVar.f5213c, aVar.f5214d);
    }

    public static n e(Class cls) {
        return (n) new a(cls).b();
    }
}
