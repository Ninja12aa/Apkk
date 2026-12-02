package zendesk.messaging;

import android.content.Context;
import android.content.res.Resources;
import com.squareup.picasso.Picasso;
import dagger.Module;
import dagger.Provides;
import zendesk.belvedere.Belvedere;

@Module
/* loaded from: classes3.dex */
abstract class MessagingModule {
    MessagingModule() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Provides
    @MessagingScope
    public static Picasso picasso(Context context) {
        return new Picasso.Builder(context).build();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Provides
    @MessagingScope
    public static Resources resources(Context context) {
        return context.getResources();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Provides
    @MessagingScope
    public static Belvedere belvedere(Context context) {
        return Belvedere.from(context);
    }
}
