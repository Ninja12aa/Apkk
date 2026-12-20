package J7;

import androidx.annotation.NonNull;
import java.io.ByteArrayOutputStream;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: ProtobufEncoder.java */
/* JADX INFO: loaded from: classes.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map<Class<?>, G7.d<?>> f3819a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Map<Class<?>, G7.f<?>> f3820b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final G7.d<Object> f3821c;

    /* JADX INFO: compiled from: ProtobufEncoder.java */
    public static final class a implements H7.b<a> {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final d f3822d = new d();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final HashMap f3823a = new HashMap();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final HashMap f3824b = new HashMap();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final d f3825c = f3822d;

        @Override // H7.b
        @NonNull
        public final H7.b registerEncoder(@NonNull Class cls, @NonNull G7.d dVar) {
            this.f3823a.put(cls, dVar);
            this.f3824b.remove(cls);
            return this;
        }
    }

    public e(Map<Class<?>, G7.d<?>> map, Map<Class<?>, G7.f<?>> map2, G7.d<Object> dVar) {
        this.f3819a = map;
        this.f3820b = map2;
        this.f3821c = dVar;
    }

    public final void a(@NonNull ByteArrayOutputStream byteArrayOutputStream, @NonNull Object obj) {
        com.google.firebase.encoders.proto.b bVar = new com.google.firebase.encoders.proto.b(byteArrayOutputStream, this.f3819a, this.f3820b, this.f3821c);
        if (obj == null) {
            return;
        }
        G7.d<?> dVar = bVar.f22142b.get(obj.getClass());
        if (dVar != null) {
            dVar.encode(obj, bVar);
        } else {
            throw new G7.b("No encoder for " + obj.getClass());
        }
    }
}
