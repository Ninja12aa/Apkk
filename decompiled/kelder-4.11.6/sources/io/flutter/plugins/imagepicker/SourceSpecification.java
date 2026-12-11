package io.flutter.plugins.imagepicker;

import java.util.List;
import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public final class SourceSpecification {
    public static final Companion Companion = new Companion(null);
    private final SourceCamera camera;
    private final SourceType type;

    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final SourceSpecification fromList(List<? extends Object> list) {
            return new SourceSpecification((SourceType) android.support.v4.media.session.a.j(list, "pigeonVar_list", 0, "null cannot be cast to non-null type io.flutter.plugins.imagepicker.SourceType"), (SourceCamera) list.get(1));
        }

        private Companion() {
        }
    }

    public SourceSpecification(SourceType type, SourceCamera sourceCamera) {
        l.f(type, "type");
        this.type = type;
        this.camera = sourceCamera;
    }

    public static /* synthetic */ SourceSpecification copy$default(SourceSpecification sourceSpecification, SourceType sourceType, SourceCamera sourceCamera, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            sourceType = sourceSpecification.type;
        }
        if ((i5 & 2) != 0) {
            sourceCamera = sourceSpecification.camera;
        }
        return sourceSpecification.copy(sourceType, sourceCamera);
    }

    public final SourceType component1() {
        return this.type;
    }

    public final SourceCamera component2() {
        return this.camera;
    }

    public final SourceSpecification copy(SourceType type, SourceCamera sourceCamera) {
        l.f(type, "type");
        return new SourceSpecification(type, sourceCamera);
    }

    public boolean equals(Object obj) {
        if (obj != null && obj.getClass().equals(SourceSpecification.class)) {
            if (this == obj) {
                return true;
            }
            SourceSpecification sourceSpecification = (SourceSpecification) obj;
            MessagesPigeonUtils messagesPigeonUtils = MessagesPigeonUtils.INSTANCE;
            if (messagesPigeonUtils.deepEquals(this.type, sourceSpecification.type) && messagesPigeonUtils.deepEquals(this.camera, sourceSpecification.camera)) {
                return true;
            }
        }
        return false;
    }

    public final SourceCamera getCamera() {
        return this.camera;
    }

    public final SourceType getType() {
        return this.type;
    }

    public int hashCode() {
        int hashCode = SourceSpecification.class.hashCode() * 31;
        MessagesPigeonUtils messagesPigeonUtils = MessagesPigeonUtils.INSTANCE;
        return ((hashCode + messagesPigeonUtils.deepHash(this.type)) * 31) + messagesPigeonUtils.deepHash(this.camera);
    }

    public final List<Object> toList() {
        return G4.l.f(this.type, this.camera);
    }

    public String toString() {
        return "SourceSpecification(type=" + this.type + ", camera=" + this.camera + ")";
    }

    public /* synthetic */ SourceSpecification(SourceType sourceType, SourceCamera sourceCamera, int i5, kotlin.jvm.internal.f fVar) {
        this(sourceType, (i5 & 2) != 0 ? null : sourceCamera);
    }
}
