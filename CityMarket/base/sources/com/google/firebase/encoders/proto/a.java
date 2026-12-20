package com.google.firebase.encoders.proto;

import java.lang.annotation.Annotation;

/* JADX INFO: compiled from: AtProtobuf.java */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f22133a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Protobuf.IntEncoding f22134b = Protobuf.IntEncoding.DEFAULT;

    /* JADX INFO: renamed from: com.google.firebase.encoders.proto.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AtProtobuf.java */
    public static final class C0270a implements Protobuf {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f22135b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Protobuf.IntEncoding f22136c;

        public C0270a(int i10, Protobuf.IntEncoding intEncoding) {
            this.f22135b = i10;
            this.f22136c = intEncoding;
        }

        @Override // java.lang.annotation.Annotation
        public final Class<? extends Annotation> annotationType() {
            return Protobuf.class;
        }

        @Override // java.lang.annotation.Annotation
        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Protobuf)) {
                return false;
            }
            Protobuf protobuf = (Protobuf) obj;
            return this.f22135b == ((C0270a) protobuf).f22135b && this.f22136c.equals(((C0270a) protobuf).f22136c);
        }

        @Override // java.lang.annotation.Annotation
        public final int hashCode() {
            return (14552422 ^ this.f22135b) + (this.f22136c.hashCode() ^ 2041407134);
        }

        @Override // java.lang.annotation.Annotation
        public final String toString() {
            return "@com.google.firebase.encoders.proto.Protobuf(tag=" + this.f22135b + "intEncoding=" + this.f22136c + ')';
        }
    }
}
