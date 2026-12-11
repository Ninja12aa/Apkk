package io.flutter.plugins.imagepicker;

import java.util.List;
import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public final class GeneralOptions {
    public static final Companion Companion = new Companion(null);
    private final boolean allowMultiple;
    private final Long limit;
    private final boolean usePhotoPicker;

    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final GeneralOptions fromList(List<? extends Object> list) {
            boolean booleanValue = ((Boolean) android.support.v4.media.session.a.j(list, "pigeonVar_list", 0, "null cannot be cast to non-null type kotlin.Boolean")).booleanValue();
            Object obj = list.get(1);
            l.d(obj, "null cannot be cast to non-null type kotlin.Boolean");
            return new GeneralOptions(booleanValue, ((Boolean) obj).booleanValue(), (Long) list.get(2));
        }

        private Companion() {
        }
    }

    public GeneralOptions(boolean z2, boolean z6, Long l6) {
        this.allowMultiple = z2;
        this.usePhotoPicker = z6;
        this.limit = l6;
    }

    public static /* synthetic */ GeneralOptions copy$default(GeneralOptions generalOptions, boolean z2, boolean z6, Long l6, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            z2 = generalOptions.allowMultiple;
        }
        if ((i5 & 2) != 0) {
            z6 = generalOptions.usePhotoPicker;
        }
        if ((i5 & 4) != 0) {
            l6 = generalOptions.limit;
        }
        return generalOptions.copy(z2, z6, l6);
    }

    public final boolean component1() {
        return this.allowMultiple;
    }

    public final boolean component2() {
        return this.usePhotoPicker;
    }

    public final Long component3() {
        return this.limit;
    }

    public final GeneralOptions copy(boolean z2, boolean z6, Long l6) {
        return new GeneralOptions(z2, z6, l6);
    }

    public boolean equals(Object obj) {
        if (obj != null && obj.getClass().equals(GeneralOptions.class)) {
            if (this == obj) {
                return true;
            }
            GeneralOptions generalOptions = (GeneralOptions) obj;
            MessagesPigeonUtils messagesPigeonUtils = MessagesPigeonUtils.INSTANCE;
            if (messagesPigeonUtils.deepEquals(Boolean.valueOf(this.allowMultiple), Boolean.valueOf(generalOptions.allowMultiple)) && messagesPigeonUtils.deepEquals(Boolean.valueOf(this.usePhotoPicker), Boolean.valueOf(generalOptions.usePhotoPicker)) && messagesPigeonUtils.deepEquals(this.limit, generalOptions.limit)) {
                return true;
            }
        }
        return false;
    }

    public final boolean getAllowMultiple() {
        return this.allowMultiple;
    }

    public final Long getLimit() {
        return this.limit;
    }

    public final boolean getUsePhotoPicker() {
        return this.usePhotoPicker;
    }

    public int hashCode() {
        int hashCode = GeneralOptions.class.hashCode() * 31;
        MessagesPigeonUtils messagesPigeonUtils = MessagesPigeonUtils.INSTANCE;
        return ((((hashCode + messagesPigeonUtils.deepHash(Boolean.valueOf(this.allowMultiple))) * 31) + messagesPigeonUtils.deepHash(Boolean.valueOf(this.usePhotoPicker))) * 31) + messagesPigeonUtils.deepHash(this.limit);
    }

    public final List<Object> toList() {
        return G4.l.f(Boolean.valueOf(this.allowMultiple), Boolean.valueOf(this.usePhotoPicker), this.limit);
    }

    public String toString() {
        return "GeneralOptions(allowMultiple=" + this.allowMultiple + ", usePhotoPicker=" + this.usePhotoPicker + ", limit=" + this.limit + ")";
    }

    public /* synthetic */ GeneralOptions(boolean z2, boolean z6, Long l6, int i5, kotlin.jvm.internal.f fVar) {
        this(z2, z6, (i5 & 4) != 0 ? null : l6);
    }
}
