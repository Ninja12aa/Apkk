package com.genexus.android.core.externalobjects;

import android.content.Intent;
import android.provider.ContactsContract;
import com.genexus.android.core.externalapi.h;
import java.util.List;

/* loaded from: classes.dex */
public class ContactsAPI extends com.genexus.android.core.externalapi.h {
    private static final String METHOD_ADD_CONTACT = "AddContact";
    private static final String METHOD_GET_ALL_CONTACTS = "GetAllContacts";
    private static final String METHOD_PICK_CONTACT = "PickContact";
    private static final String METHOD_PICK_CONTACTS = "PickContacts";
    private static final String METHOD_REMOVE_CONTACT = "RemoveContact";
    private static final String METHOD_VIEW_CONTACT = "ViewContact";
    public static final String OBJECT_NAME = "GeneXus.SD.Contacts";
    private static final String[] PERMISSIONS = {"android.permission.READ_CONTACTS", "android.permission.WRITE_CONTACTS"};
    static final int REQUEST_SELECT_CONTACT = 451;
    static final int REQUEST_SELECT_CONTACTS = 452;
    private final h.e mAddContactHandler;
    private final h.d mGetAllContactHandler;
    private final h.e mPickContactHandler;
    private final h.e mPickContactsHandler;
    private final h.d mRemoveContactHandler;
    private final h.d mViewContactHandler;

    class a implements h.e {
        a() {
        }

        @Override // com.genexus.android.core.externalapi.h.e
        public com.genexus.android.core.externalapi.m a(int i10, int i11, Intent intent) {
            return com.genexus.android.core.externalapi.m.i(Boolean.valueOf(i11 == -1));
        }

        @Override // com.genexus.android.core.externalapi.h.d
        public com.genexus.android.core.externalapi.m invoke(List list) {
            return !u5.b(ContactsAPI.this.getActivity(), com.genexus.android.core.externalapi.h.toString(list)) ? com.genexus.android.core.externalapi.m.a(f5.f7247a) : com.genexus.android.core.externalapi.m.f7137g;
        }
    }

    class b implements h.e {
        b() {
        }

        @Override // com.genexus.android.core.externalapi.h.e
        public com.genexus.android.core.externalapi.m a(int i10, int i11, Intent intent) {
            return com.genexus.android.core.externalapi.m.f7136f;
        }

        @Override // com.genexus.android.core.externalapi.h.d
        public com.genexus.android.core.externalapi.m invoke(List list) {
            try {
                if (u5.i(ContactsAPI.this.getActivity(), com.genexus.android.core.externalapi.h.toString(list))) {
                    return com.genexus.android.core.externalapi.m.f7137g;
                }
                u3.g0.f34465j.g("Contact not found in method ViewContact");
                return com.genexus.android.core.externalapi.m.f7136f;
            } catch (NullPointerException unused) {
                return com.genexus.android.core.externalapi.m.f7136f;
            }
        }
    }

    class c implements h.e {
        c() {
        }

        @Override // com.genexus.android.core.externalapi.h.e
        public com.genexus.android.core.externalapi.m a(int i10, int i11, Intent intent) {
            if (i10 == ContactsAPI.REQUEST_SELECT_CONTACT && i11 == -1) {
                r3.b b10 = new s(ContactsAPI.this.getContext()).b(intent.getData());
                if (b10 != null) {
                    return com.genexus.android.core.externalapi.m.i(b10);
                }
            }
            return com.genexus.android.core.externalapi.m.f7138h;
        }

        @Override // com.genexus.android.core.externalapi.h.d
        public com.genexus.android.core.externalapi.m invoke(List list) {
            Intent intent = new Intent("android.intent.action.PICK", ContactsContract.Contacts.CONTENT_URI);
            intent.setType("vnd.android.cursor.dir/phone_v2");
            if (intent.resolveActivity(ContactsAPI.this.getActivity().getPackageManager()) == null) {
                return com.genexus.android.core.externalapi.m.f7138h;
            }
            ContactsAPI.this.startActivityForResult(intent, ContactsAPI.REQUEST_SELECT_CONTACT);
            return com.genexus.android.core.externalapi.m.f7137g;
        }
    }

    class d implements h.e {
        d() {
        }

        @Override // com.genexus.android.core.externalapi.h.e
        public com.genexus.android.core.externalapi.m a(int i10, int i11, Intent intent) {
            if (i10 != ContactsAPI.REQUEST_SELECT_CONTACTS || i11 != -1) {
                return com.genexus.android.core.externalapi.m.f7138h;
            }
            return com.genexus.android.core.externalapi.m.i(new s(ContactsAPI.this.getContext()).c(intent.getData()));
        }

        @Override // com.genexus.android.core.externalapi.h.d
        public com.genexus.android.core.externalapi.m invoke(List list) {
            Intent intent = new Intent("android.intent.action.PICK", ContactsContract.Contacts.CONTENT_URI);
            intent.setType("vnd.android.cursor.dir/phone_v2");
            if (intent.resolveActivity(ContactsAPI.this.getActivity().getPackageManager()) == null) {
                return com.genexus.android.core.externalapi.m.f7138h;
            }
            ContactsAPI.this.startActivityForResult(intent, ContactsAPI.REQUEST_SELECT_CONTACTS);
            return com.genexus.android.core.externalapi.m.f7137g;
        }
    }

    public ContactsAPI(x2.m mVar) {
        super(mVar);
        h.d dVar = new h.d() { // from class: com.genexus.android.core.externalobjects.t
            @Override // com.genexus.android.core.externalapi.h.d
            public final com.genexus.android.core.externalapi.m invoke(List list) {
                com.genexus.android.core.externalapi.m lambda$new$0;
                lambda$new$0 = ContactsAPI.this.lambda$new$0(list);
                return lambda$new$0;
            }
        };
        this.mGetAllContactHandler = dVar;
        a aVar = new a();
        this.mAddContactHandler = aVar;
        h.d dVar2 = new h.d() { // from class: com.genexus.android.core.externalobjects.u
            @Override // com.genexus.android.core.externalapi.h.d
            public final com.genexus.android.core.externalapi.m invoke(List list) {
                com.genexus.android.core.externalapi.m lambda$new$1;
                lambda$new$1 = ContactsAPI.this.lambda$new$1(list);
                return lambda$new$1;
            }
        };
        this.mRemoveContactHandler = dVar2;
        h.d bVar = new b();
        this.mViewContactHandler = bVar;
        c cVar = new c();
        this.mPickContactHandler = cVar;
        d dVar3 = new d();
        this.mPickContactsHandler = dVar3;
        addMethodHandler(METHOD_ADD_CONTACT, 7, aVar);
        String[] strArr = PERMISSIONS;
        addMethodHandlerRequestingPermissions(METHOD_VIEW_CONTACT, 4, strArr, bVar);
        addMethodHandlerRequestingPermissions(METHOD_PICK_CONTACT, 0, strArr, cVar);
        addMethodHandlerRequestingPermissions(METHOD_PICK_CONTACTS, 0, strArr, dVar3);
        addMethodHandlerRequestingPermissions(METHOD_REMOVE_CONTACT, 5, strArr, dVar2);
        addMethodHandlerRequestingPermissions(METHOD_GET_ALL_CONTACTS, 0, strArr, dVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ com.genexus.android.core.externalapi.m lambda$new$0(List list) {
        return com.genexus.android.core.externalapi.m.i(new s(getContext()).a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ com.genexus.android.core.externalapi.m lambda$new$1(List list) {
        return com.genexus.android.core.externalapi.m.i(Boolean.valueOf(new s(getContext()).j((String) list.get(3), ((String) list.get(0)) + " " + ((String) list.get(1)))));
    }
}
