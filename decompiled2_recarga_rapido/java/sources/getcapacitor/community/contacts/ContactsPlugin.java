package getcapacitor.community.contacts;

import android.content.Intent;
import android.provider.ContactsContract;
import androidx.activity.result.ActivityResult;
import com.getcapacitor.JSArray;
import com.getcapacitor.JSObject;
import com.getcapacitor.Logger;
import com.getcapacitor.PermissionState;
import com.getcapacitor.Plugin;
import com.getcapacitor.PluginCall;
import com.getcapacitor.PluginMethod;
import com.getcapacitor.annotation.ActivityCallback;
import com.getcapacitor.annotation.CapacitorPlugin;
import com.getcapacitor.annotation.Permission;
import com.getcapacitor.annotation.PermissionCallback;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

@CapacitorPlugin(name = ContactsPlugin.TAG, permissions = {@Permission(alias = "contacts", strings = {"android.permission.READ_CONTACTS", "android.permission.WRITE_CONTACTS"})})
/* loaded from: classes3.dex */
public class ContactsPlugin extends Plugin {
    public static final String TAG = "Contacts";
    private Contacts implementation;

    @Override // com.getcapacitor.Plugin
    public void load() {
        this.implementation = new Contacts(getActivity());
    }

    private void requestContactsPermission(PluginCall pluginCall) {
        requestPermissionForAlias("contacts", pluginCall, "permissionCallback");
    }

    private boolean isContactsPermissionGranted() {
        return getPermissionState("contacts") == PermissionState.GRANTED;
    }

    @PermissionCallback
    private void permissionCallback(PluginCall pluginCall) {
        if (!isContactsPermissionGranted()) {
            pluginCall.reject("Permission is required to access contacts.");
            return;
        }
        String methodName = pluginCall.getMethodName();
        methodName.hashCode();
        char c = 65535;
        switch (methodName.hashCode()) {
            case -1280179009:
                if (methodName.equals("pickContact")) {
                    c = 0;
                    break;
                }
                break;
            case -1096923260:
                if (methodName.equals("createContact")) {
                    c = 1;
                    break;
                }
                break;
            case 746754037:
                if (methodName.equals("deleteContact")) {
                    c = 2;
                    break;
                }
                break;
            case 1510448585:
                if (methodName.equals("getContacts")) {
                    c = 3;
                    break;
                }
                break;
            case 1988386794:
                if (methodName.equals("getContact")) {
                    c = 4;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                pickContact(pluginCall);
                return;
            case 1:
                createContact(pluginCall);
                return;
            case 2:
                deleteContact(pluginCall);
                return;
            case 3:
                getContacts(pluginCall);
                return;
            case 4:
                getContact(pluginCall);
                return;
            default:
                return;
        }
    }

    @PluginMethod
    public void getContact(PluginCall pluginCall) {
        try {
            if (!isContactsPermissionGranted()) {
                requestContactsPermission(pluginCall);
                return;
            }
            String string = pluginCall.getString("contactId");
            if (string == null) {
                pluginCall.reject("Parameter `contactId` not provided.");
                return;
            }
            ContactPayload contact = this.implementation.getContact(string, new GetContactsProjectionInput(pluginCall.getObject("projection")));
            if (contact == null) {
                pluginCall.reject("Contact not found.");
                return;
            }
            JSObject jSObject = new JSObject();
            jSObject.put("contact", (Object) contact.getJSObject());
            pluginCall.resolve(jSObject);
        } catch (Exception e) {
            rejectCall(pluginCall, e);
        }
    }

    @PluginMethod
    public void getContacts(final PluginCall pluginCall) {
        try {
            if (!isContactsPermissionGranted()) {
                requestContactsPermission(pluginCall);
            } else {
                ExecutorService newSingleThreadExecutor = Executors.newSingleThreadExecutor();
                newSingleThreadExecutor.execute(new Runnable() { // from class: getcapacitor.community.contacts.ContactsPlugin.1
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            HashMap<String, ContactPayload> contacts = ContactsPlugin.this.implementation.getContacts(new GetContactsProjectionInput(pluginCall.getObject("projection")));
                            JSArray jSArray = new JSArray();
                            Iterator<Map.Entry<String, ContactPayload>> it = contacts.entrySet().iterator();
                            while (it.hasNext()) {
                                jSArray.put(it.next().getValue().getJSObject());
                            }
                            final JSObject jSObject = new JSObject();
                            jSObject.put("contacts", (Object) jSArray);
                            ContactsPlugin.this.bridge.getActivity().runOnUiThread(new Runnable() { // from class: getcapacitor.community.contacts.ContactsPlugin.1.1
                                @Override // java.lang.Runnable
                                public void run() {
                                    pluginCall.resolve(jSObject);
                                }
                            });
                        } catch (Exception e) {
                            ContactsPlugin.this.rejectCall(pluginCall, e);
                        }
                    }
                });
                newSingleThreadExecutor.shutdown();
            }
        } catch (Exception e) {
            rejectCall(pluginCall, e);
        }
    }

    @PluginMethod
    public void createContact(PluginCall pluginCall) {
        try {
            if (!isContactsPermissionGranted()) {
                requestContactsPermission(pluginCall);
                return;
            }
            String createContact = this.implementation.createContact(new CreateContactInput(pluginCall.getObject("contact")));
            if (createContact == null) {
                pluginCall.reject("Something went wrong.");
                return;
            }
            JSObject jSObject = new JSObject();
            jSObject.put("contactId", createContact);
            pluginCall.resolve(jSObject);
        } catch (Exception e) {
            rejectCall(pluginCall, e);
        }
    }

    @PluginMethod
    public void deleteContact(PluginCall pluginCall) {
        try {
            if (!isContactsPermissionGranted()) {
                requestContactsPermission(pluginCall);
                return;
            }
            String string = pluginCall.getString("contactId");
            if (string == null) {
                pluginCall.reject("Parameter `contactId` not provided.");
            } else if (!this.implementation.deleteContact(string)) {
                pluginCall.reject("Something went wrong.");
            } else {
                pluginCall.resolve();
            }
        } catch (Exception e) {
            rejectCall(pluginCall, e);
        }
    }

    @PluginMethod
    public void pickContact(PluginCall pluginCall) {
        try {
            if (!isContactsPermissionGranted()) {
                requestContactsPermission(pluginCall);
            } else {
                startActivityForResult(pluginCall, new Intent("android.intent.action.PICK", ContactsContract.Contacts.CONTENT_URI), "pickContactResult");
            }
        } catch (Exception e) {
            rejectCall(pluginCall, e);
        }
    }

    @ActivityCallback
    private void pickContactResult(PluginCall pluginCall, ActivityResult activityResult) {
        if (pluginCall == null || activityResult.getResultCode() != -1 || activityResult.getData() == null) {
            return;
        }
        String idFromUri = Contacts.getIdFromUri(activityResult.getData().getData());
        if (idFromUri == null) {
            pluginCall.reject("Parameter `contactId` not returned from pick. Please raise an issue in GitHub if this problem persists.");
            return;
        }
        ContactPayload contact = this.implementation.getContact(idFromUri, new GetContactsProjectionInput(pluginCall.getObject("projection")));
        if (contact == null) {
            pluginCall.reject("Contact not found.");
            return;
        }
        JSObject jSObject = new JSObject();
        jSObject.put("contact", (Object) contact.getJSObject());
        pluginCall.resolve(jSObject);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void rejectCall(PluginCall pluginCall, Exception exc) {
        String message = exc.getMessage();
        if (message == null) {
            message = "An error occurred.";
        }
        Logger.error(TAG, message, exc);
        pluginCall.reject(message);
    }
}
