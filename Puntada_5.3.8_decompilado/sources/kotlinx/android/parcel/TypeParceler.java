package kotlinx.android.parcel;

import java.lang.annotation.ElementType;
import java.lang.annotation.Repeatable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import kotlinx.android.parcel.Parceler;

@Target({ElementType.TYPE})
@Repeatable(Container.class)
@Retention(RetentionPolicy.SOURCE)
/* loaded from: classes2.dex */
public @interface TypeParceler<T, P extends Parceler<? super T>> {

    @Target({ElementType.TYPE})
    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes2.dex */
    public @interface Container {
    }
}
