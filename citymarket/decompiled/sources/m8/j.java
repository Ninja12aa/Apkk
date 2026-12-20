package m8;

import aa.k;
import java.util.List;
import org.locationtech.spatial4j.io.PolyshapeWriter;

/* loaded from: classes3.dex */
public abstract class j {

    public static final class a extends j {

        /* renamed from: a, reason: collision with root package name */
        public static final a f31283a = new a();

        private a() {
            super(null);
        }

        public String toString() {
            return "Zoom.FixedZoom";
        }
    }

    public static final class b extends j {

        /* renamed from: a, reason: collision with root package name */
        private final int f31284a;

        /* renamed from: b, reason: collision with root package name */
        private final List f31285b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(int i10, List list) {
            super(null);
            k.g(list, "zoomRatios");
            this.f31284a = i10;
            this.f31285b = list;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return this.f31284a == bVar.f31284a && k.a(this.f31285b, bVar.f31285b);
        }

        public int hashCode() {
            int i10 = this.f31284a * 31;
            List list = this.f31285b;
            return i10 + (list != null ? list.hashCode() : 0);
        }

        public String toString() {
            return "Zoom.VariableZoom(maxZoom=" + this.f31284a + ", zoomRatios=" + this.f31285b + PolyshapeWriter.KEY_ARG_END;
        }
    }

    private j() {
    }

    public /* synthetic */ j(aa.g gVar) {
        this();
    }
}
