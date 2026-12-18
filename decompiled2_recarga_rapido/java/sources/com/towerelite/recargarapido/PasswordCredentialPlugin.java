package com.towerelite.recargarapido;

import android.os.CancellationSignal;
import androidx.appcompat.app.AppCompatActivity;
import androidx.credentials.CreateCredentialResponse;
import androidx.credentials.CreatePasswordRequest;
import androidx.credentials.CredentialManager;
import androidx.credentials.CredentialManagerCallback;
import androidx.credentials.GetCredentialRequest;
import androidx.credentials.GetCredentialResponse;
import androidx.credentials.GetPasswordOption;
import androidx.credentials.PasswordCredential;
import androidx.credentials.exceptions.CreateCredentialException;
import androidx.credentials.exceptions.GetCredentialCancellationException;
import androidx.credentials.exceptions.GetCredentialException;
import androidx.credentials.exceptions.NoCredentialException;
import com.getcapacitor.JSObject;
import com.getcapacitor.Plugin;
import com.getcapacitor.PluginCall;
import com.getcapacitor.PluginMethod;
import com.getcapacitor.annotation.CapacitorPlugin;
import java.util.concurrent.Executor;

@CapacitorPlugin(name = "PasswordCredential")
/* loaded from: classes3.dex */
public class PasswordCredentialPlugin extends Plugin {
    @PluginMethod
    public void get(final PluginCall pluginCall) {
        Executor mainExecutor;
        AppCompatActivity activity = getActivity();
        if (activity == null) {
            pluginCall.reject("Activity unavailable");
            return;
        }
        CredentialManager create = CredentialManager.CC.create(getContext());
        GetCredentialRequest build = new GetCredentialRequest.Builder().addCredentialOption(new GetPasswordOption()).setPreferImmediatelyAvailableCredentials(true).build();
        mainExecutor = activity.getMainExecutor();
        create.getCredentialAsync(activity, build, (CancellationSignal) null, mainExecutor, new CredentialManagerCallback<GetCredentialResponse, GetCredentialException>() { // from class: com.towerelite.recargarapido.PasswordCredentialPlugin.1
            @Override // androidx.credentials.CredentialManagerCallback
            public void onResult(GetCredentialResponse getCredentialResponse) {
                if (getCredentialResponse.getCredential() instanceof PasswordCredential) {
                    PasswordCredential passwordCredential = (PasswordCredential) getCredentialResponse.getCredential();
                    JSObject jSObject = new JSObject();
                    jSObject.put("username", passwordCredential.getId());
                    jSObject.put("password", passwordCredential.getPassword());
                    pluginCall.resolve(jSObject);
                    return;
                }
                pluginCall.reject("Unsupported credential type");
            }

            @Override // androidx.credentials.CredentialManagerCallback
            public void onError(GetCredentialException getCredentialException) {
                if (getCredentialException instanceof GetCredentialCancellationException) {
                    JSObject jSObject = new JSObject();
                    jSObject.put("status", "canceled");
                    pluginCall.resolve(jSObject);
                } else {
                    if (getCredentialException instanceof NoCredentialException) {
                        JSObject jSObject2 = new JSObject();
                        jSObject2.put("status", "none");
                        pluginCall.resolve(jSObject2);
                        return;
                    }
                    pluginCall.reject(getCredentialException.getMessage(), getCredentialException.getType());
                }
            }
        });
    }

    @PluginMethod
    public void save(final PluginCall pluginCall) {
        Executor mainExecutor;
        String string = pluginCall.getString("username");
        String string2 = pluginCall.getString("password");
        if (string == null || string.trim().isEmpty()) {
            pluginCall.reject("Missing username");
            return;
        }
        if (string2 == null || string2.isEmpty()) {
            pluginCall.reject("Missing password");
            return;
        }
        AppCompatActivity activity = getActivity();
        if (activity == null) {
            pluginCall.reject("Activity unavailable");
            return;
        }
        CredentialManager create = CredentialManager.CC.create(getContext());
        CreatePasswordRequest createPasswordRequest = new CreatePasswordRequest(string, string2, null, "com.google.android.gms/com.google.android.gms.auth.api.credentials.CredentialProviderService", false, false);
        mainExecutor = activity.getMainExecutor();
        create.createCredentialAsync(activity, createPasswordRequest, null, mainExecutor, new CredentialManagerCallback<CreateCredentialResponse, CreateCredentialException>() { // from class: com.towerelite.recargarapido.PasswordCredentialPlugin.2
            @Override // androidx.credentials.CredentialManagerCallback
            public void onResult(CreateCredentialResponse createCredentialResponse) {
                JSObject jSObject = new JSObject();
                jSObject.put("status", "saved");
                pluginCall.resolve(jSObject);
            }

            @Override // androidx.credentials.CredentialManagerCallback
            public void onError(CreateCredentialException createCredentialException) {
                pluginCall.reject(createCredentialException.getMessage(), createCredentialException.getType());
            }
        });
    }
}
