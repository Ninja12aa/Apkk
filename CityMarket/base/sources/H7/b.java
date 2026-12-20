package H7;

import G7.d;
import H7.b;
import androidx.annotation.NonNull;

/* JADX INFO: compiled from: EncoderConfig.java */
/* JADX INFO: loaded from: classes.dex */
public interface b<T extends b<T>> {
    @NonNull
    <U> T registerEncoder(@NonNull Class<U> cls, @NonNull d<? super U> dVar);
}
