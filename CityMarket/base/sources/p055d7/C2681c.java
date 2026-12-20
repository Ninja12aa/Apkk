package p055d7;

import com.google.crypto.tink.proto.HashType;
import java.lang.Enum;
import java.util.HashMap;
import java.util.Map;
import p071e7.h;

/* JADX INFO: renamed from: d7.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: EnumTypeProtoConverter.java */
/* JADX INFO: loaded from: classes.dex */
public final class C2681c<E extends Enum<E>, O> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map<E, O> f26520a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Map<O, E> f26521b;

    /* JADX INFO: renamed from: d7.c$a */
    /* JADX INFO: compiled from: EnumTypeProtoConverter.java */
    public static final class a<E extends Enum<E>, O> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final HashMap f26522a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final HashMap f26523b;

        private a() {
            this.f26522a = new HashMap();
            this.f26523b = new HashMap();
        }

        public /* synthetic */ a(int i10) {
            this();
        }

        public final void a(HashType hashType, h.b bVar) {
            this.f26522a.put(hashType, bVar);
            this.f26523b.put(bVar, hashType);
        }
    }

    private C2681c(Map<E, O> map, Map<O, E> map2) {
        this.f26520a = map;
        this.f26521b = map2;
    }

    public /* synthetic */ C2681c(Map map, Map map2, int i10) {
        this(map, map2);
    }
}
