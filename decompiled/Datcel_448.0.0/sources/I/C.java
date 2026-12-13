package I;

import android.app.Notification;
import android.app.Person;
import android.os.Parcelable;

/* loaded from: classes.dex */
public abstract class C {
    public static Notification.MessagingStyle.Message b(CharSequence charSequence, long j9, Person person) {
        return new Notification.MessagingStyle.Message(charSequence, j9, person);
    }

    public static Parcelable a(Person person) {
        return person;
    }
}
