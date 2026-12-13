package I;

import android.app.Notification;
import android.app.Person;
import androidx.core.graphics.drawable.IconCompat;

/* loaded from: classes.dex */
public abstract class L {
    public static void a(Notification.Builder builder, Person person) {
        builder.addPerson(person);
    }

    public static U b(Person person) {
        CharSequence name = person.getName();
        IconCompat d4 = person.getIcon() != null ? IconCompat.d(person.getIcon()) : null;
        String uri = person.getUri();
        String key = person.getKey();
        boolean isBot = person.isBot();
        boolean isImportant = person.isImportant();
        U u6 = new U();
        u6.f2917a = name;
        u6.f2918b = d4;
        u6.f2919c = uri;
        u6.f2920d = key;
        u6.f2921e = isBot;
        u6.f2922f = isImportant;
        return u6;
    }

    public static void c(Notification.Action.Builder builder) {
        builder.setSemanticAction(0);
    }

    public static Person d(U u6) {
        Person.Builder name = new Person.Builder().setName(u6.f2917a);
        IconCompat iconCompat = u6.f2918b;
        return name.setIcon(iconCompat != null ? iconCompat.j(null) : null).setUri(u6.f2919c).setKey(u6.f2920d).setBot(u6.f2921e).setImportant(u6.f2922f).build();
    }
}
